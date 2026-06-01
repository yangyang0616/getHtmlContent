package com.html;

import com.html.utils.HttpUtil;
import com.html.utils.ReadOrWriteUtil;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class RussianspacewebHtmlMain {
    public static void main(String[] args) {
        getOneHtml("E://html/www.russianspaceweb.com/","http://www.russianspaceweb.com/","windows-1252");
    }

    public static void getOneHtml(String gpath,String gurl,String charset){
        Document doc = null;
        try {
            String html = HttpUtil.get("http://www.russianspaceweb.com/spacecraft.html",charset);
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
                ReadOrWriteUtil.download(image, gpath + "russianspaceweb"+image.substring(image.lastIndexOf("/")));
                element.attr("src", "russianspaceweb" + image.substring(image.lastIndexOf("/")));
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
                ReadOrWriteUtil.download(link, gpath + "russianspaceweb/link"+lnum+"."+houzhui);
                element.attr("href", "russianspaceweb/link" +lnum+"."+houzhui);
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
                ReadOrWriteUtil.download(script, gpath + "russianspaceweb/script"+snum+"."+houzhui);
                element.attr("src", "russianspaceweb/script" + snum+"."+houzhui);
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
                    element.attr("href", "russianspaceweb/" +num + href.substring(href.lastIndexOf("/")).replace("/",""));
                }else {
                    htmlname = num+".html";
                    element.attr("href", "russianspaceweb/" +  num + ".html");
                }
                getChildHtml(gpath,gurl, href, charset, num,htmlname);

            }
            ReadOrWriteUtil.writeTxtFile(doc.html(), gpath+ "russianspaceweb.html", charset);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getChildHtml(String gpath,String gurl,String url,String charset,int num,String htmlname){
        Document doc = null;
        try{
            System.out.println(gpath+"russianspaceweb/,"+url);
            ReadOrWriteUtil.mkdirPath(gpath+"russianspaceweb/");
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
                ReadOrWriteUtil.download(imageurl, gpath + "russianspaceweb/"+num+image.substring(image.lastIndexOf("/")));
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
                ReadOrWriteUtil.download(linkurl, gpath + "russianspaceweb/"+num+"/link"+lnum+"."+houzhui);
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
                ReadOrWriteUtil.download(linkurl, gpath + "russianspaceweb/"+num+"/script"+snum+"."+houzhui);
                element.attr("src", num+"/script"+snum+"."+houzhui);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),gpath + "russianspaceweb/" +htmlname,charset);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
