package com.html;

import com.html.utils.HttpUtil;
import com.html.utils.ReadOrWriteUtil;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class SpacelaunchreportHtmlMain {
    public static void main(String[] args) {
        getOneHtml("E://html/www.spacelaunchreport.com/","http://www.spacelaunchreport.com/","windows-1252");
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
                ReadOrWriteUtil.download(image, gpath + "spacelaunchreport"+image.substring(image.lastIndexOf("/")));
                element.attr("src", "spacelaunchreport" + image.substring(image.lastIndexOf("/")));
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
                ReadOrWriteUtil.download(link, gpath + "spacelaunchreport/link"+lnum+"."+houzhui);
                element.attr("href", "spacelaunchreport/link" +lnum+"."+houzhui);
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
                ReadOrWriteUtil.download(script, gpath + "spacelaunchreport/script"+snum+"."+houzhui);
                element.attr("src", "spacelaunchreport/script" + snum+"."+houzhui);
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
                String htmlname = "";
                if( href.substring(href.lastIndexOf("/")).split("\\.").length>1){
                    htmlname = href.substring(href.lastIndexOf("/"));
                    element.attr("href", "spacelaunchreport/" + href.substring(href.lastIndexOf("/")));
                }else {
                    htmlname = num+".html";
                    element.attr("href", "spacelaunchreport/" +  num + ".html");
                }
                getChildHtml(gpath,gurl, href, charset, num,htmlname);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(), gpath+ "spacelaunchreport.html", charset);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getChildHtml(String gpath,String gurl,String url,String charset,int num,String htmlname){
        Document doc = null;
        try{
            System.out.println(gpath+"spacelaunchreport/,"+url);
            ReadOrWriteUtil.mkdirPath(gpath+"spacelaunchreport/");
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
                ReadOrWriteUtil.download(image, gpath + "spacelaunchreport/"+num+image.substring(image.lastIndexOf("/")));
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
                ReadOrWriteUtil.download(link, gpath + "spacelaunchreport/"+num+"/link"+lnum+"."+houzhui);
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
                ReadOrWriteUtil.download(script, gpath + "spacelaunchreport/"+num+"/script"+snum+"."+houzhui);
                element.attr("src", num+"/script"+snum+"."+houzhui);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),gpath + "spacelaunchreport/" +htmlname,charset);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
