/**
 * @program server
 * @description:
 * @author: zhoubiao
 * @create: 2019/10/01 13:59
 */

package cn.com.scitc.wlt.client;

import cn.com.scitc.wlt.service.ProductParse;
import cn.com.scitc.wlt.utils.HTTPUtils;
import cn.com.scitc.wlt.model.WltProduct;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class URLHandle {

    @Autowired
    private ProductParse productParse;

    public  List<WltProduct> urlParser(HttpClient client, String url) throws IOException {

        List<WltProduct> data = new ArrayList<WltProduct>();


        //获取响应资源
        HttpResponse response = HTTPUtils.getHtml(client,url);

        //获取响应状态码
        int statusCode = response.getStatusLine().getStatusCode();
        System.out.println(statusCode);
        if(statusCode == 200) {
            //页面编码
            String entity = EntityUtils.toString(response.getEntity(),"gbk");
            System.out.println("开始解析...");
            data = productParse.getData(entity);
            System.out.println("URL解析完成.");
        } else {
            EntityUtils.consume(response.getEntity());//释放资源实体
        }
        System.out.println("返回数据.");
        return data;

    }


    public  List<WltProduct> urlParser2(HttpClient client, String url) throws IOException {

        List<WltProduct> data = new ArrayList<WltProduct>();

        //获取响应资源
        HttpResponse response = HTTPUtils.getHtml(client,url);

        //获取响应状态码
        int statusCode = response.getStatusLine().getStatusCode();
        System.out.println(statusCode);
        if(statusCode == 200) {
            //页面编码
            String entity = EntityUtils.toString(response.getEntity(),"gbk");
            System.out.println("开始解析...");
            data = productParse.getData2(entity);
            System.out.println("URL解析完成.");
        } else {
            EntityUtils.consume(response.getEntity());//释放资源实体
        }
        System.out.println("返回数据.");
        return data;

    }
}
