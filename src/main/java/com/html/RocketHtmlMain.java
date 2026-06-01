package com.html;

import com.html.utils.HttpUtil;
import com.html.utils.ReadOrWriteUtil;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class RocketHtmlMain {
    public static void main(String[] args) {
        getOneHtml("E://html/www.rocket.jaxa.jp/","https://www.rocket.jaxa.jp/","UTF-8");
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
                ReadOrWriteUtil.download(image, gpath + "jaxa"+image.substring(image.lastIndexOf("/")));
                element.attr("src", "jaxa" + image.substring(image.lastIndexOf("/")));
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
                ReadOrWriteUtil.download(link, gpath + "jaxa/link"+lnum+"."+houzhui);
                element.attr("href", "jaxa/link" +lnum+"."+houzhui);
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
                ReadOrWriteUtil.download(script, gpath + "jaxa/script"+snum+"."+houzhui);
                element.attr("src", "jaxa/script" + snum+"."+houzhui);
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
                    element.attr("href", "jaxa/" +num + href.substring(href.lastIndexOf("/")).replace("/",""));
                }else {
                    htmlname = num+".html";
                    element.attr("href", "jaxa/" +  num + ".html");
                }
                getChildHtml(gpath,gurl, href, charset, num,htmlname);

            }
            ReadOrWriteUtil.writeTxtFile(doc.html(), gpath+ "jaxa.html", charset);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getChildHtml(String gpath,String gurl,String url,String charset,int num,String htmlname){
        if(url.contains("www.jaxa.jp")){
            gurl = "https://www.jaxa.jp/";
        }else if(url.contains("fanfun.jaxa.jp")){
            gurl = "https://fanfun.jaxa.jp/";
        }
        Document doc = null;
        try{
            System.out.println(gpath+"jaxa/,"+url);
            ReadOrWriteUtil.mkdirPath(gpath+"jaxa/");
            String html = HttpUtil.get(url,charset);
            doc = Jsoup.parse(html);
            Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
            for (Element element : imgs) {
                String image = element.attributes().get("src");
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
                }
                ReadOrWriteUtil.download(imageurl, gpath + "jaxa/"+num+image.substring(image.lastIndexOf("/")));
                element.attr("src", num+ image.substring(image.lastIndexOf("/")));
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
                }
                String houzhui = "";
                if(link.substring(link.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = link.substring(link.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.download(linkurl, gpath + "jaxa/"+num+"/link"+lnum+"."+houzhui);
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
                }
                String houzhui = "";
                if(script.substring(script.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = script.substring(script.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.download(linkurl, gpath + "jaxa/"+num+"/script"+snum+"."+houzhui);
                element.attr("src", num+"/script"+snum+"."+houzhui);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),gpath + "jaxa/" +htmlname,charset);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
