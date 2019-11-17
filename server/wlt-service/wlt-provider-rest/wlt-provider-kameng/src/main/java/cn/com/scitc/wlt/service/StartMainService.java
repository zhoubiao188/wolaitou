/**
 * @program server
 * @description:
 * @author: zhoubiao
 * @create: 2019/10/01 14:10
 */

package cn.com.scitc.wlt.service;

import cn.com.scitc.wlt.mapper.WltProductMapper;
import cn.com.scitc.wlt.utils.HTTPUtils;
import cn.com.scitc.wlt.client.URLHandle;
import cn.com.scitc.wlt.model.WltProduct;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class StartMainService {
    private  static Logger log = LoggerFactory.getLogger(StartMainService.class);

    @Autowired
    private URLHandle urlHandle;

    @Autowired
    private WltProductMapper productMapper;
    public  void  start() {

        log.info("开始爬取");
        boolean splider = true;
        while (splider) {
            for(int i = 1; i <= 993; i++ ) {
                String url = "https://www.kameng98.com/finance/licai_bank/p" + i;
                log.info("正在爬取:" + i + "页的数据");
                List<WltProduct> ProductList = null;
                HttpClient client  = HttpClientBuilder.create().build();
                try {
                    Thread.sleep(200);
                    ProductList = urlHandle.urlParser(client, url);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }

            }

            splider = false;
        }
    }

    public  void  start2() {
        boolean splider = true;
            while (splider) {

            List<WltProduct> product = productMapper.findListByProductId();
                product.stream().forEach(e -> {
                String url = "https://www.kameng98.com/financedetail/" + e.getProductId();
                HttpClient client  = HttpClientBuilder.create().build();
                    HttpResponse response = HTTPUtils.getHtml(client,url);

                    int statusCode = response.getStatusLine().getStatusCode();
                    String entity = null;
                    try {
                        entity = EntityUtils.toString(response.getEntity(),"gbk");
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                    if(statusCode == 200) {
                        System.out.println("开始抓取网页数据:" + url);
                        Document doc = Jsoup.parse( entity );
                        Elements elements = doc.select(".view-l-des");
                        Elements img =  elements.select(".t").select(".img");
                        String imgSrc =  img.attr("src");
                        String productImage = "https://www.kameng98.com" + imgSrc;
                        Elements dizeng = elements.select(".d").select("p").select("span");

                        if (dizeng.size() == 5) {
                            String start_dizeng = dizeng.get(4).text();
                            e.setDiZeng(start_dizeng);
                        }


                        if (dizeng.size() == 4) {
                            String start_dizeng = dizeng.get(3).text();
                            e.setDiZeng(start_dizeng);
                        }

                        if (dizeng.size() == 3) {
                            String start_dizeng = dizeng.get(2).text();
                            e.setDiZeng(start_dizeng);

                        }

                        if (dizeng.size() == 2) {
                            String start_dizeng = dizeng.get(1).text();
                            e.setDiZeng(start_dizeng);
                        }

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

                            e.setProductImage(productImage);
                            e.setPublishCity(publishCity);
                            e.setBankBreak(bankBreak);
                            e.setCustomRansom(customRansom);
                            e.setRansomTime(ransomTime);
                            e.setPublishObj(publishObj);
                            e.setRiskEvaluation(riskEvaluation);
                            e.setShenGouTime(shenGouTime);
                            e.setEarnTime(earnTime);
                            e.setSellEndTime(sellEndTime);
                            e.setProductExpireTime(productExpireTime);
                            e.setAttention(attention);
                            productMapper.updateByPrimaryKeySelective(e);
                        }
            });

            //循环完成后更新
            splider = false;
            System.exit(0);
        }
    }

}
