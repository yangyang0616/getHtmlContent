package com.html;

import com.html.utils.HttpUtil;
import com.html.utils.ReadOrWriteUtil;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class EsaHtmlMain {
    public static void main(String[] args) {
        getOneHtml("E://html/www.esa.int/","https://www.esa.int/","UTF-8");
    }

    public static void getOneHtml(String gpath,String gurl,String charset){
        Document doc = null;
        try {
            String html = HttpUtil.get("https://www.esa.int/Science_Exploration",charset);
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
                ReadOrWriteUtil.download(image, gpath + "esa"+image.substring(image.lastIndexOf("/")));
                element.attr("src", "esa" + image.substring(image.lastIndexOf("/")));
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
                ReadOrWriteUtil.download(link, gpath + "esa/link"+lnum+"."+houzhui);
                element.attr("href", "esa/link" +lnum+"."+houzhui);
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
                ReadOrWriteUtil.download(script, gpath + "esa/script"+snum+"."+houzhui);
                element.attr("src", "esa/script" + snum+"."+houzhui);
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
                    element.attr("href", "esa/" + href.substring(href.lastIndexOf("/")));
                }else {
                    element.attr("href", "esa/" +  num + ".html");
                }
                getChildHtml(gpath,gurl, href, charset, num);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(), gpath+ "Science_Exploration.html", charset);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getChildHtml(String gpath,String gurl,String url,String charset,int num){
        Document doc = null;
        try{
            System.out.println(gpath+"esa/,"+url);
            ReadOrWriteUtil.mkdirPath(gpath+"esa/");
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
                ReadOrWriteUtil.download(image, gpath + "esa/"+num+image.substring(image.lastIndexOf("/")));
                element.attr("src", num+ image.substring(image.lastIndexOf("/")));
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
                ReadOrWriteUtil.download(link, gpath + "esa/"+num+"/link"+lnum+"."+houzhui);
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
                ReadOrWriteUtil.download(script, gpath + "esa/"+num+"/script"+snum+"."+houzhui);
                element.attr("src", num+"/script"+snum+"."+houzhui);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),gpath + "esa/" +num+".html",charset);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
