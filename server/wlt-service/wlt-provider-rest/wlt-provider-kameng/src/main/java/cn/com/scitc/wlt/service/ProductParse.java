/**
 * @program server
 * @description:
 * @author: zhoubiao
 * @create: 2019/10/01 14:02
 */

package cn.com.scitc.wlt.service;

import cn.com.scitc.wlt.mapper.WltProductMapper;
import cn.com.scitc.wlt.model.WltProduct;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class ProductParse {
    private Logger log = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private WltProductMapper wltProductMapper;
    public  List<WltProduct> getData(String entity){
        List<WltProduct> data = new ArrayList<WltProduct>();
        WltProduct product = new WltProduct();
        String regEx="[`~!@#$%^&*()+=|{}':;',\\[\\].<>/?~！@#￥%……&*（）——+|{}【】‘；：”“’。，、？]";
        Document doc = Jsoup.parse(entity);
        Element elements =  doc.getElementById("proListWrap");
        Elements title = elements.select("tr");
        title.stream().forEach(element -> {
            String product_id = element.child(0).select("a").attr("href");
            Pattern p =  Pattern.compile("[^0-9]");
            Pattern p2 =  Pattern.compile(regEx);
            Matcher m = p.matcher(product_id);
            String tilte = element.child(0).text();
            Matcher m2 = p2.matcher(tilte);
            String blank  = element.child(1).text();
            String shouyi = element.child(2).text();
            Pattern p3 = Pattern.compile("[^\\d+]");
            String startMoney = element.child(3).text();
            Matcher m3 = p3.matcher(startMoney);
            String qixian = element.child(4).text();
            String shouyiType = element.child(5).text();
            String moneyType = element.child(6).text();
            String showBtn = element.child(7).text();
            String money = m3.replaceAll("").trim() + "00000";
            BigDecimal bigDecimal=BigDecimal.valueOf(Long.parseLong(money));
            Integer productId = Integer.valueOf( m.replaceAll("").trim());
            Date now = new Date();
            product.setProductId( productId);
            product.setCreateTime(now);
            product.setUpdateTime(now);
            product.setProductName(m2.replaceAll("").trim());
            product.setPublishBank(blank);
            product.setMoneyRoa(shouyi);
            product.setStartMoney(startMoney);
            product.setDeadLine(qixian);
            product.setMoneyRoaType(shouyiType);
            product.setMoneyType(moneyType);
            product.setShowBtn(showBtn);
            product.setPrice(bigDecimal);
            if (showBtn.equals("立即购买")) {
                product.setStatus(1);
            }
            if (showBtn.equals("已结束")) {
                product.setStatus(2);
            }
            if (showBtn.equals("预售")) {
                product.setStatus(3);
            }
            if (!productId.equals("") && wltProductMapper.findByProductId(productId) == null) {
                wltProductMapper.insert(product);
            }else  {
               System.exit(0);
            }
        });

        return data;
    }

    public  List<WltProduct> getData2(String entity) {
        List<WltProduct> data = new ArrayList<WltProduct>();
        List<WltProduct> product2= wltProductMapper.findListByProductId();

        Document doc = Jsoup.parse( entity );
        Elements elements = doc.select(".view-l-des");
        Elements img =  elements.select(".t").select(".img");
        String imgSrc =  img.attr("src");
        String productImage = "https://www.kameng98.com" + imgSrc;
        Elements dizeng = elements.select(".d").select("p").select("span");
        String start_dizeng = dizeng.get(3).text();
        Elements tableResult = doc.getElementsByClass("td2");
        String publishCity = tableResult.get(1).text();
        String bankBreak = tableResult.get(2).text();
        String customRansom = tableResult.get(4).text();
        String ransomTime = tableResult.get(5).text();
        String publishObj = tableResult.get(6).text();
        String riskEvaluation = tableResult.get(8).text();
        Elements shengou = doc.getElementsByClass("shengou").select("time");
        String shenGouTime = shengou.text();
        Elements jiezhi = doc.getElementsByClass("jiezhi").select("time");
        String sellEndTime = jiezhi.text();
        Elements shouyi = doc.getElementsByClass("shouyi").select("time");
        String earnTime = shouyi.text();
        Elements daoqi = doc.getElementsByClass("daoqi").select("time");
        String productExpireTime  = daoqi.text();
        Elements goumai =  doc.getElementsByClass("c").select("div");
        String regx = goumai.get(6).select("span").text();
        Pattern p = Pattern.compile("[^\\d+]");
        Matcher m = p.matcher(regx);
        String attention = m.replaceAll("").trim();

//            product.setProductImage(imgAddr);
//            product.setDiZeng(start_dizeng);
//            product.setPublishCity(publishCity);
//            product.setBankBreak(bankBreak);
//            product.setCustomRansom(customRansom);
//            product.setRansomTime(ransomTime);
//            product.setPublishObj(publishObj);
//            product.setRiskEvaluation(riskEvaluation);
//            product.setShenGouTime(shenGouTime);
//            product.setEarnTime(earnTime);
//            product.setSellEndTime(sellEndTime);
//            product.setProductExpireTime(productExpireTime);
//            product.setAttention(attention);
        return data;
    }
}
