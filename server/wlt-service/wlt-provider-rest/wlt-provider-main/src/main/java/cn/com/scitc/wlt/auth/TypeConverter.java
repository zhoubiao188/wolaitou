package cn.com.scitc.wlt.auth;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/** 根据注册的类型，负责进行数据类型转换工作 */
public class TypeConverter {
  private static Logger logger = LoggerFactory.getLogger(TypeConverter.class);
  /**
   * 转换value为field对应的数据值
   *
   * @param field 类型
   * @param value 需要转换的类型的数据值
   * @return Object  返回对应类型的值
   */
  private static Object convertValue(String field, String value) {
    logger.info("field type:{}     value:{}", field, value);
    Object val = null;
    switch (field) {
      case "int":
        val = Integer.parseInt(value);
        break;
      case "Integer":
        val = Integer.parseInt(value);
        break;
      case "boolean":
        val = Boolean.parseBoolean(value);
        break;
      case "Boolean":
        val = Boolean.parseBoolean(value);
        break;
      case "String":
        val = value;
        break;
      case "Long":
        val = Long.parseLong(value);
        break;
      case "long":
        val = Long.parseLong(value);
        break;
      case "byte":
        val = new Byte(value);
        break;
      case "Byte":
        val = new Byte(value);
        break;
    }
    return val;
  }

  public static <T> List<T> castList(Object obj, Class<T> clazz) {
    List<T> result = new ArrayList<>();
    if (obj instanceof List<?>) {
      for (Object o : (List<?>) obj) {
        result.add(clazz.cast(o));
      }
      return result;
    }
    return null;
  }

  /**
   * 验证指定字段是否为空
   *
   * @param object 需要验证的类
   * @param params 需要验证的字段，如果需要全验证则传入null
   * @return 有为null的字段返回true,
   */
  public static boolean fieldsIsNull(Object object, String... params) {

    if (logger.isDebugEnabled()) {
      logger.debug("object field:{}", object);
    }
    /*
    先判断传入的类是否为空
     */
    if (null == object) {
      return true;
    }
    try {
      /*
      编列所有字段
       */
      for (Field f : object.getClass().getDeclaredFields()) {
        /*
        获得权限
         */
        f.setAccessible(true);

        /*
        处理全部字段
         */
        if (params == null) {
          if (StringUtils.isEmpty((CharSequence) f.get(object))) {
            if (logger.isDebugEnabled()) {
              logger.debug("object field name {} is null", f.getName());
            }
            return true;
          }
        } else {
          /*
          只处理指定字段
           */
          for (String param : params) {
            if (f.getName().equals(param)) {
              if (StringUtils.isEmpty((CharSequence) f.get(object))) {
                if (logger.isDebugEnabled()) {
                  logger.debug("object field name {} is null", f.getName());
                }
                return true;
              }
            }
          }
        }
      }
    } catch (Exception e) {
      return true;
    }

    return false;
  }
}
