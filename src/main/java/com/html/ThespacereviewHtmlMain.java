package com.html;

import com.html.utils.GetHtmlContentUtil;
import com.html.utils.HttpUtil;
import com.html.utils.ReadOrWriteUtil;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class ThespacereviewHtmlMain {
    public static void main(String[] args) {
        getOneHtml("E://html/www.thespacereview.com/","https://www.thespacereview.com","windows-1252");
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
                ReadOrWriteUtil.download(image, gpath + "thespacereview"+image.substring(image.lastIndexOf("/")));
                element.attr("src", "thespacereview" + image.substring(image.lastIndexOf("/")));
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
                String houzhui = link.substring(link.lastIndexOf("/")).split("\\.")[1];
                ReadOrWriteUtil.download(link, gpath + "thespacereview/"+lnum+"."+houzhui);
                element.attr("href", "thespacereview/" +lnum+"."+houzhui);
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
                String houzhui = script.substring(script.lastIndexOf("/")).split("\\.")[1];
                if(houzhui.contains("?")){
                    houzhui = houzhui.split("\\?")[0];
                }
                ReadOrWriteUtil.download(script, gpath + "thespacereview/"+snum+"."+houzhui);
                element.attr("src", "thespacereview/" + snum+"."+houzhui);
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
                    element.attr("href", "thespacereview/" + href.substring(href.lastIndexOf("/")));
                }else {
                    element.attr("href", "thespacereview/" +  num + ".html");
                }
                getChildHtml(gpath,gurl, href, charset, num);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(), gpath+ "index.html", charset);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getChildHtml(String gpath,String gurl,String url,String charset,int num){
        Document doc = null;
        try{
            System.out.println(gpath+"thespacereview/,"+url);
            ReadOrWriteUtil.mkdirPath(gpath+"thespacereview/");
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
                ReadOrWriteUtil.download(image, gpath + "thespacereview/"+num+image.substring(image.lastIndexOf("/")));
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
                String houzhui = link.substring(link.lastIndexOf("/")).split("\\.")[1];
                ReadOrWriteUtil.download(link, gpath + "thespacereview/"+num+"/"+lnum+"."+houzhui);
                element.attr("href", num+"/" + lnum+"."+houzhui);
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
                String houzhui = script.substring(script.lastIndexOf("/")).split("\\.")[1];
                if(houzhui.contains("?")){
                    houzhui = houzhui.split("\\?")[0];
                }
                ReadOrWriteUtil.download(script, gpath + "thespacereview/"+num+"/"+snum+"."+houzhui);
                element.attr("src", num+"/"+snum+"."+houzhui);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),gpath + "thespacereview/" +num+".html",charset);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
