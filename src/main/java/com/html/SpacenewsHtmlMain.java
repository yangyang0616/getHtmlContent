package com.html;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.html.utils.HttpUtil;
import com.html.utils.ReadOrWriteUtil;
import com.sun.org.slf4j.internal.Logger;
import com.sun.org.slf4j.internal.LoggerFactory;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.File;
import java.io.FileNotFoundException;

public class SpacenewsHtmlMain {
    private static final Logger logger = LoggerFactory.getLogger(SpacenewsHtmlMain.class);
    public static void main(String[] args) {
//        String html = HttpUtil.get("https://spacenews.com/wp-admin/admin-ajax.php?action=get_posts&paged=1&segment=news&lazy_load_term_meta=true&posts_per_page=2200&taxonomy=segment&term=news&order=DESC&templatePart=posts-taxonomy","UTF-8");
//        JSONObject json = JSONObject.parseObject(html);
//        JSONArray arr = json.getJSONArray("posts");
//        System.out.println("共："+arr.size());
//        for(int i=0;i<arr.size();i++){
//            JSONObject t = JSONObject.parseObject(arr.getString(i));
//            System.out.println(t.getString("permalink"));
//            getChildHtml("D://html/spacenews.com/","https://spacenews.com/", t.getString("permalink"), "UTF-8", i+1,"news"+(i+1)+".html");
//            System.out.println("完成："+"news"+(i+1));
//        }
        getOneHtml("D://html/spacenews.com/","https://spacenews.com/","UTF-8");
    }

    public static void getOneHtml(String gpath,String gurl,String charset){
        Document doc = null;
        try {
            String html = HttpUtil.get("https://spacenews.com/segment/news/",charset);
            doc = Jsoup.parse(html);
            Elements imgs = doc.select("img");// 所有引用 png 图片的元素
            for (Element element : imgs) {
                String image = element.attributes().get("src");
                if(image == null || image.equals("")){
                    image = element.attributes().get("data-src");
                }
                if(!image.contains("http")){
                    if(image.contains("//")){
                        image = "https:"+image;
                    }else{
                        image = gurl+image;
                    }
                }
                ReadOrWriteUtil.download(image, gpath + "spacenews"+image.substring(image.lastIndexOf("/")));
                element.attr("src", "spacenews" + image.substring(image.lastIndexOf("/")));
                if(element.attributes().get("data-src") != null && !element.attributes().get("data-src").equals("")){
                    element.attr("data-src", "spacenews" + image.substring(image.lastIndexOf("/")));
                }
                element.attr("srcset","");
            }
            Elements links = doc.select("link[href]"); // 获取css或图标
            int lnum = 0;
            for (Element element : links) {
                lnum++;
                String link = element.attributes().get("href");
                if(!link.contains("http")){
                    if(link.contains("//")){
                        link = "https:"+link;
                    }else{
                        link = gurl+link;
                    }
                }
                String houzhui = "";
                if(link.substring(link.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = link.substring(link.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.download(link, gpath + "spacenews/link"+lnum+"."+houzhui);
                element.attr("href", "spacenews/link" +lnum+"."+houzhui);
            }
            Elements scripts = doc.select("script[src]");// 获取js
            int snum = 0;
            for (Element element : scripts) {
                snum++;
                String script = element.attributes().get("src");
                if(!script.contains("http")){
                    if(script.contains("//")){
                        script = "https:"+script;
                    }else{
                        script = gurl+script;
                    }
                }
                String houzhui = "";
                if(script.substring(script.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = script.substring(script.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.download(script, gpath + "spacenews/script"+snum+"."+houzhui);
                element.attr("src", "spacenews/script" + snum+"."+houzhui);
            }
            Elements ahrefs = doc.select("a[href]"); // 具有 href 属性的链接
            int num = 0;
            System.out.println("a[href]数量："+ahrefs.size());
            for (Element element : ahrefs) {
                num++;
                String href = element.attributes().get("href");
                if(!href.contains("http")){
                    if(href.substring(0,1).equals("/")){
                        href = gurl+href.substring(1);
                    }else {
                        href = gurl + href;
                    }
                }
                String htmlname = "";
                if( href.substring(href.lastIndexOf("/")).split("\\.").length>1){
                    htmlname = num +href.substring(href.lastIndexOf("/")).replace("/","");
                    element.attr("href", "spacenews/" +num + href.substring(href.lastIndexOf("/")).replace("/",""));
                }else {
                    htmlname = num+".html";
                    element.attr("href", "spacenews/" +  num + ".html");
                }
                getChildHtml(gpath,gurl, href, charset, num,htmlname);

            }
            ReadOrWriteUtil.writeTxtFile(doc.html(), gpath+ "news.html", charset);
        } catch (Exception e) {
            logger.error("Exception:",e);
        }
    }

    public static void getChildHtml(String gpath,String gurl,String url,String charset,int num,String htmlname){
        Document doc = null;
        try{
            System.out.println(gpath+"spacenews/,"+url);
            ReadOrWriteUtil.mkdirPath(gpath+"spacenews/");
            String html = HttpUtil.get(url,charset);
            doc = Jsoup.parse(html);
            Elements imgs = doc.select("img");// 所有引用 png 图片的元素
            for (Element element : imgs) {
                String image = element.attributes().get("src");
                if(image == null || image.equals("")){
                    image = element.attributes().get("data-src");
                }
                if(image == null || image.equals("")){
                    continue;
                }
                String imageurl = "";
                if(!image.contains("http")){
                    if(image.contains("//")){
                        imageurl = "https:"+image;
                    }else{
                        int count = ReadOrWriteUtil.searchCount("../",image);
                        if(count>0){
                            imageurl = url.substring(0,url.lastIndexOf("/"));
                            for(int i=0;i<count;i++){
                                imageurl = imageurl.substring(0,imageurl.lastIndexOf("/"));
                            }
                            imageurl += "/"+image.replace("../","");
                        }else{
                            imageurl = gurl+image;
                        }
                    }
                }else{
                    imageurl = image;
                }
                ReadOrWriteUtil.download(imageurl, gpath + "spacenews/"+num+image.substring(image.lastIndexOf("/")));
                element.attr("src", num+ image.substring(image.lastIndexOf("/")));
                if(element.attributes().get("data-src") != null && !element.attributes().get("data-src").equals("")){
                    element.attr("data-src", num+ image.substring(image.lastIndexOf("/")));
                }
                element.attr("srcset","");
            }
            Elements links = doc.select("link[href]"); // 获取css或图标
            int lnum = 0;
            for (Element element : links) {
                lnum++;
                String link = element.attributes().get("href");
                String linkurl = "";
                if(!link.contains("http")){
                    if(link.contains("//")){
                        linkurl = "https:"+link;
                    }else{
                        int count = ReadOrWriteUtil.searchCount("../",link);
                        if(count>0){
                            linkurl = url.substring(0,url.lastIndexOf("/"));
                            for(int i=0;i<count;i++){
                                linkurl = linkurl.substring(0,linkurl.lastIndexOf("/"));
                            }
                            linkurl += "/"+link.replace("../","");
                        }else{
                            linkurl = gurl+link;
                        }
                    }
                }else{
                    linkurl = link;
                }
                String houzhui = "";
                if(link.substring(link.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = link.substring(link.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.download(linkurl, gpath + "spacenews/"+num+"/link"+lnum+"."+houzhui);
                element.attr("href", num+"/link" + lnum+"."+houzhui);
            }
            Elements scripts = doc.select("script[src]");// 获取js
            int snum = 0;
            for (Element element : scripts) {
                snum++;
                String script = element.attributes().get("src");
                String linkurl = "";
                if(!script.contains("http")){
                    if(script.contains("//")){
                        linkurl = "https:"+script;
                    }else{
                        int count = ReadOrWriteUtil.searchCount("../",script);
                        if(count>0){
                            linkurl = url.substring(0,url.lastIndexOf("/"));
                            for(int i=0;i<count;i++){
                                linkurl = linkurl.substring(0,linkurl.lastIndexOf("/"));
                            }
                            linkurl += "/"+script.replace("../","");
                        }else{
                            linkurl = gurl+script;
                        }
                    }
                }else {
                    linkurl = script;
                }
                String houzhui = "";
                if(script.substring(script.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = script.substring(script.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.download(linkurl, gpath + "spacenews/"+num+"/script"+snum+"."+houzhui);
                element.attr("src", num+"/script"+snum+"."+houzhui);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),gpath + "spacenews/" +htmlname,charset);
        }catch (Exception e){
            logger.error("Exception:",e);
        }
    }
}
