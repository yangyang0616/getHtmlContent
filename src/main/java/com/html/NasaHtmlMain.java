package com.html;

import com.html.utils.HttpUtil;
import com.html.utils.ReadOrWriteUtil;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.File;
import java.io.FileNotFoundException;

public class NasaHtmlMain {
    public static void main(String[] args) {
        getOneHtml("E://html/blogs.nasa.gov/","https://blogs.nasa.gov/artemis/","UTF-8");
//        for(int i=2;i<=221;i++){
//            File file = new File("D://html/blogs.nasa.gov/artemis/"+i+".html");
//            if(file.exists()){
//                try {
//                    String html = ReadOrWriteUtil.readTxtFile(file);
//                    Document doc = Jsoup.parse(html);
//                    Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
//                    for (Element element : imgs) {
//                        element.attr("srcset","");
//                    }
//                    ReadOrWriteUtil.writeTxtFile(doc.html(), "D://html/blogs.nasa.gov/artemis/"+i+".html", "UTF-8");
//                } catch (FileNotFoundException e) {
//                    System.out.println(i+"失败");
//                }
//            }
//        }
    }

    public static void getOneHtml(String gpath,String gurl,String charset){
        Document doc = null;
        try {
            String html = HttpUtil.get(gurl,charset);
            doc = Jsoup.parse(html);
            Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
            for (Element element : imgs) {
                String image = element.attributes().get("src");
                if(!image.contains("http")){
                    if(image.contains("//")){
                        image = "https:"+image;
                    }else{
                        image = gurl+image;
                    }
                }
                ReadOrWriteUtil.download(image, gpath + "artemis"+image.substring(image.lastIndexOf("/")));
                element.attr("src", "artemis" + image.substring(image.lastIndexOf("/")));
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
                ReadOrWriteUtil.download(link, gpath + "artemis/link"+lnum+"."+houzhui);
                element.attr("href", "artemis/link" +lnum+"."+houzhui);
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
                ReadOrWriteUtil.download(script, gpath + "artemis/script"+snum+"."+houzhui);
                element.attr("src", "artemis/script" + snum+"."+houzhui);
            }
            Elements ahrefs = doc.select("a[href]"); // 具有 href 属性的链接
            int num = 0;
            System.out.println("a[href]数量："+ahrefs.size());
            for (Element element : ahrefs) {
                num++;
                String href = element.attributes().get("href");
                if(!href.contains("http")){
                    href = gurl+href;
                }
                if( href.substring(href.lastIndexOf("/")).split("\\.").length>1){
                    element.attr("href", "artemis/" + href.substring(href.lastIndexOf("/")));
                }else {
                    element.attr("href", "artemis/" +  num + ".html");
                }
                getChildHtml(gpath,gurl, href, charset, num);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(), gpath+ "artemis.html", charset);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getChildHtml(String gpath,String gurl,String url,String charset,int num){
        Document doc = null;
        try{
            System.out.println(gpath+"artemis/,"+url);
            ReadOrWriteUtil.mkdirPath(gpath+"artemis/");
            String html = HttpUtil.get(url,charset);
            doc = Jsoup.parse(html);
            Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
            for (Element element : imgs) {
                String image = element.attributes().get("src");
                if(!image.contains("http")){
                    if(image.contains("//")){
                        image = "https:"+image;
                    }else{
                        image = gurl+image;
                    }
                }
                ReadOrWriteUtil.download(image, gpath + "artemis/"+num+image.substring(image.lastIndexOf("/")));
                element.attr("src", num+ image.substring(image.lastIndexOf("/")));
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
                ReadOrWriteUtil.download(link, gpath + "artemis/"+num+"/link"+lnum+"."+houzhui);
                element.attr("href", num+"/link" + lnum+"."+houzhui);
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
                ReadOrWriteUtil.download(script, gpath + "artemis/"+num+"/script"+snum+"."+houzhui);
                element.attr("src", num+"/script"+snum+"."+houzhui);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),gpath + "artemis/" +num+".html",charset);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
