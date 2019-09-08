/**
 * @program server
 * @description: 用户rest服务
 * @author: zhoubiao
 * @create: 2019/08/23 00:59
 */

package cn.com.scitc.wlt.controller;

import cn.com.scitc.wlt.mapper.WltUserMapper;
import cn.com.scitc.wlt.mapper.WltUserRoleMapper;
import cn.com.scitc.wlt.model.WltUser;
import cn.com.scitc.wlt.service.SmsService;
import cn.com.scitc.wlt.service.UserService;
import cn.com.scitc.wlt.util.JwtUtils;
import cn.com.scitc.wlt.util.LoginUserUtil;
import cn.com.scitc.wlt.util.RedisUtil;
import cn.com.scitc.wlt.utils.RetCode;
import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.ServiceResult;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@Slf4j
public class UserController {

    public final PasswordEncoder passwordEncoder;

    private final UserDetailsService userDetailsService;

    private final WltUserMapper wltUserMapper;

    private  final AuthenticationManager authenticationManager;

    private final RedisUtil redisUtil;

    private final WltUserRoleMapper wltUserRoleMapper;

    private final JwtUtils jwtTokenUtil;

    private final UserService userService;

    private final SmsService smsService;

    @Value("${jwt.header}")
    private String tokenHeader;

    public UserController(PasswordEncoder passwordEncoder,
                          @Qualifier("CustomUserDetailsService") UserDetailsService userDetailsService,
                          AuthenticationManager authenticationManager,
                          RedisUtil redisUtil,
                          WltUserMapper wltUserMapper,
                          WltUserRoleMapper wltUserRoleMapper,
                          JwtUtils jwtTokenUtil,
                          UserService userService,
                          SmsService smsService) {
        this.passwordEncoder = passwordEncoder;
        this.userDetailsService = userDetailsService;
        this.authenticationManager = authenticationManager;
        this.redisUtil = redisUtil;
        this.wltUserRoleMapper = wltUserRoleMapper;
        this.jwtTokenUtil = jwtTokenUtil;
        this.userService = userService;
        this.smsService = smsService;
        this.wltUserMapper = wltUserMapper;
    }

    /**
     * 登陆
     * @param map
     * @return
     */
    @RequestMapping(value = "/login",method = RequestMethod.POST)
    public ApiResponse login(@RequestBody Map<String,String> map){
        String username = map.get("username");
        String password = map.get("password");
        if (username == null || username.equals("")) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "用户名不能为空");
        }

        if (userService.findUserByName(username) == null) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "用户名不存在");

        }
        if (password == null || password.equals("")) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "密码不能为空");
        }

        if (!passwordEncoder.matches(password, wltUserMapper.selectPasswordByUsername(username))) {

            return  ApiResponse.ofMessage( RetCode.ERROR.getCode(), "密码输入不正确，请重试");

        }

        UsernamePasswordAuthenticationToken upToken = new UsernamePasswordAuthenticationToken(username, password);

        final Authentication authentication = authenticationManager.authenticate(upToken);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        final  WltUser userDetails = (WltUser)authentication.getPrincipal();
        final String token = jwtTokenUtil.generateAccessToken(userDetails);
        jwtTokenUtil.putToken(username, token);


        return ApiResponse.ofSuccess(token,userDetails);
    }


    /**
     * 验证码发送
     * @param map
     * @return
     */
    @RequestMapping(value = "/sms/code", method = RequestMethod.POST)
    public ApiResponse smsCode(@RequestBody Map<String,String> map) {

        String telephone = map.get("telephone");

        if (telephone == null || telephone.equals("")) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "手机号码不能为空");
        }
        if (!LoginUserUtil.checkTelephone( telephone )) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "请输入正确的手机号");

        }
        ServiceResult<String> result = smsService.sendSms(telephone);
        if (result.isSuccess()) {
            return ApiResponse.ofStatus(ApiResponse.Status.SUCCESS);
        } else {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), result.getMessage());
        }

    }


    /**
     * 手机号码注册
     * @param user
     * @param bindingResult
     * @return
     */

    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public ApiResponse register(@Valid @RequestBody WltUser user, BindingResult bindingResult) {

        /**
         * 返回Valid的错误信息
         */
        if (bindingResult.hasErrors()) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), bindingResult.getAllErrors().get(0).getDefaultMessage());
        }

        if (!LoginUserUtil.checkTelephone(user.getPhoneNumber())) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "请输入正确的手机号");
        }
       String result = smsService.getSmsCode(user.getPhoneNumber());

        if (result !=null && result.equals(user.getCode())) {

            if (userService.findUserByName(user.getName()) != null){
                return  ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "该用户名已被使用");
            } else if (userService.findUserByTelephone(user.getPhoneNumber()) != null) {

                return  ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "该手机号码已被使用");
            }
            userService.addUserByPhone(user);
            return  ApiResponse.ofMessage(HttpStatus.OK.value(), "注册成功");
        }else {
            return  ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "验证码错误或者已过期");
        }

    }

    @RequestMapping(value = "/updateUser",method = RequestMethod.PUT)
    public ApiResponse updateUser( @RequestBody Map<String, String> map) {

        Integer userId = LoginUserUtil.getLoginUserId();
        String email = map.get("email");
        String phoneNumber = map.get("phoneNumber");
        if (!StringUtils.isNotEmpty(email)) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "邮箱不能为空");
        }

        if (!StringUtils.isNotEmpty(phoneNumber)) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "手机号码不能为空");
        }

        if (!LoginUserUtil.checkEmail(email)) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "请输入正确的邮箱");

        }
        if (!LoginUserUtil.checkTelephone(phoneNumber)) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "请输入正确的手机号");

        }

        if (userService.findUserByTelephone(phoneNumber) == null) {
            return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "手机号不存在");

        }

        if (userId !=null) {
            userService.updateUser(userId,email,phoneNumber);
            return ApiResponse.ofMessage(HttpStatus.OK.value(), "修改用户信息成功");
        }
        return  ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "修改用户信息异常");
    }


    @RequestMapping(value = "/updatePassword",method = RequestMethod.PUT)
    public ApiResponse updatePassword(@RequestBody Map<String,String> map) {
        String oldPassword = map.get("oldPassword");
        String newPassword = map.get("newPassword");
        Integer userId = LoginUserUtil.getLoginUserId();
        WltUser user = wltUserMapper.selectByPrimaryKey(userId);

        if (!StringUtils.isNotEmpty(oldPassword)) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "旧密码不能为空");
        }

        if (!StringUtils.isNotEmpty(newPassword)) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "新密码不能为空");
        }


        boolean validatePwd = passwordEncoder.matches(oldPassword, user.getPassword());
        if (!validatePwd) {
            return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "旧密码不正确");
        }
        if (passwordEncoder.matches(oldPassword, user.getPassword())) {
            String encodePwd = passwordEncoder.encode(newPassword);
            userService.updatePassword(userId, encodePwd);

            return ApiResponse.ofMessage(HttpStatus.OK.value(), "修改用户密码成功");
        }

        return  ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "修改失败");
    }

    @RequestMapping(value = "/updatePasswordByPhone", method = RequestMethod.PUT)
    public ApiResponse updatePasswordByPhone(@RequestBody Map<String,String> map) {
        String inputPhoneNumber = map.get("phoneNumber");
        String inputPassword = map.get("password");
        String inputCode = map.get("code");

        WltUser user = userService.findUserByTelephone(inputPhoneNumber);

        if (userService.findUserByTelephone(inputPhoneNumber) == null) {
            return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "手机号不存在");
        }

        if (!StringUtils.isNotEmpty(inputPhoneNumber)) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "手机号码不能为空");
        }

        if (!StringUtils.isNotEmpty(inputPassword)) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "密码不能为空");
        }

        if (!StringUtils.isNotEmpty(inputCode)) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "验证码不能为空");

        }

        if (!LoginUserUtil.checkTelephone(inputPhoneNumber)) {
            return ApiResponse.ofMessage(HttpStatus.BAD_REQUEST.value(), "请输入正确的手机号");

        }



        String result = smsService.getSmsCode(user.getPhoneNumber());


        if (result !=null && result.equals(inputCode)) {
            String encodePassword = passwordEncoder.encode(inputPassword);
            userService.updatePassword(user.getId(),encodePassword);

            return ApiResponse.ofMessage(HttpStatus.OK.value(), "修改用户密码成功");
        }

        return  ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "短信验证码不正确或者已过期");

    }


}
