package com.html;

import com.html.entity.HtmlVO;
import com.html.utils.GetHtmlContentUtil;
import com.html.utils.HttpUtil;
import com.html.utils.ReadOrWriteUtil;
import com.html.utils.SqlUtil;
import com.sun.org.slf4j.internal.Logger;
import com.sun.org.slf4j.internal.LoggerFactory;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NasaspaceflightHtmlMain {
    private static final Logger logger = LoggerFactory.getLogger(NasaspaceflightHtmlMain.class);
    public static void main(String[] args) {
        List<HtmlVO> list = SqlUtil.getHtmlList3();
        for(HtmlVO vo:list){
            getChildHtml(vo.getPathname(),vo,vo.getGpath(), vo.getGurl(), vo.getHref(), vo.getCharset(), vo.getNum(), vo.getHtmlname(),vo.getPnum());
        }
//        getOneHtml("spacex/","D://html/forum.nasaspaceflight.com/","https://forum.nasaspaceflight.com/","UTF-8");
    }

    public static void getOneHtml(String pathName,String gpath,String gurl,String charset){
        for(int i=1;i<=24;i++) {
            String gethtmlurls = "https://www.nasaspaceflight.com/news/spacex/";
            if (i != 1) {
                gethtmlurls = gethtmlurls + "page/" + i + "/";
            }
            Document doc = null;
            // "https://www.nasaspaceflight.com/news/spacex/";//2-24 20 https://www.nasaspaceflight.com/news/spacex/page/24/
            try {
                String html = HttpUtil.getProxy(gethtmlurls, charset);
                doc = Jsoup.parse(html);
                Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
                for (Element element : imgs) {
                    String image = element.attributes().get("src");
                    String imageLazy = element.attributes().get("data-lazy-src");
                    String dataimage = element.attributes().get("data-src");
                    if(dataimage != null && !"".equals(dataimage)){
                        image = dataimage;
                    }
                    if(!image.substring(image.lastIndexOf("/")).contains(".") && imageLazy != null && !"".equals(imageLazy) && imageLazy.substring(image.lastIndexOf("/")).contains(".")){
                        image = imageLazy;
                    }
                    if (!image.contains("http")) {
                        if (image.contains("//")) {
                            image = "https:" + image;
                        } else {
                            image = gurl + image;
                        }
                    }
                    if(!image.substring(image.lastIndexOf("/")).contains(".")){
                        ReadOrWriteUtil.downloadProxy(image, gpath + pathName+i + image.substring(image.lastIndexOf("/")),".jpg");
                        element.attr("src", i + image.substring(image.lastIndexOf("/"))+".jpg");
                        element.attr("data-lazy-src", i + image.substring(image.lastIndexOf("/"))+".jpg");
                    }else {
                        ReadOrWriteUtil.downloadProxy(image, gpath + pathName+i + image.substring(image.lastIndexOf("/")),null);
                        element.attr("src", i + image.substring(image.lastIndexOf("/")));
                        element.attr("data-lazy-src", i + image.substring(image.lastIndexOf("/")));
                    }
                    element.attr("srcset","");
                }
                Elements links = doc.select("link[href]"); // 获取css或图标
                int lnum = 0;
                for (Element element : links) {
                    lnum++;
                    String link = element.attributes().get("href");
                    if (!link.contains("http")) {
                        if (link.contains("//")) {
                            link = "https:" + link;
                        } else {
                            link = gurl + link;
                        }
                    }
                    if(link.contains("https://s.w.org")){
                        continue;
                    }
                    if(link.contains("https://fonts.googleapis.com")){
                        continue;
                    }
                    String houzhui = "";
                    String[] arr = link.split("\\?");
                    if (arr[0].substring(arr[0].lastIndexOf("/")).split("\\.").length > 1) {
                        String[] arr1 = arr[0].substring(arr[0].lastIndexOf("/")).split("\\.");
                        houzhui = arr1[arr1.length-1];
//                        if (houzhui.contains("?")) {
//                            houzhui = houzhui.split("\\?")[0];
//                        }
                    }else{
                        if(arr[0].substring(arr[0].lastIndexOf("/")).contains("css")){
                            houzhui = "css";
                        }
                    }
                    ReadOrWriteUtil.downloadProxy(link, gpath + pathName+i+"/link" + lnum + "." + houzhui,null);
                    element.attr("href", i+"/link" + lnum + "." + houzhui);
                }
                Elements scripts = doc.select("script[src]");// 获取js
                int snum = 0;
                for (Element element : scripts) {
                    snum++;
                    String script = element.attributes().get("src");
                    if (!script.contains("http")) {
                        if (script.contains("//")) {
                            script = "https:" + script;
                        } else {
                            script = gurl + script;
                        }
                    }
                    if(script.contains("https://s.w.org")){
                        continue;
                    }
                    if(script.contains("https://fonts.googleapis.com")){
                        continue;
                    }
                    String houzhui = "";
                    String[] arr = script.split("\\?");
                    if (arr[0].substring(arr[0].lastIndexOf("/")).split("\\.").length > 1) {
                        String[] arr1 = arr[0].substring(arr[0].lastIndexOf("/")).split("\\.");
                        houzhui = arr1[arr1.length-1];
//                        if (houzhui.contains("?")) {
//                            houzhui = houzhui.split("\\?")[0];
//                        }
                    }else{
                        if(arr[0].substring(arr[0].lastIndexOf("/")).contains("js")){
                            houzhui = "js";
                        }
                    }
                    ReadOrWriteUtil.downloadProxy(script, gpath + pathName+i+"/script" + snum + "." + houzhui,null);
                    element.attr("src", i+"/script" + snum + "." + houzhui);
                }


                Elements ahrefs = doc.select("div#main").select("a[href]"); // 具有 href 属性的链接
                int num = 0;
                System.out.println("a[href]数量：" + ahrefs.size());
                List<HtmlVO> htmllist = new ArrayList<>();
                Map<String,String> urlMap = new HashMap<>();
                for (Element element : ahrefs) {
                    String href = element.attributes().get("href");
                    String datasrc = element.attributes().get("data-src");
                    if(datasrc != null && !"".equals(datasrc)){
                        ReadOrWriteUtil.downloadProxy(datasrc, gpath + pathName+i + datasrc.substring(datasrc.lastIndexOf("/")),null);
                        element.attr("style", "background-image: url(\""+i + datasrc.substring(datasrc.lastIndexOf("/"))+"\");");
                        element.attr("data-src", i + datasrc.substring(datasrc.lastIndexOf("/")));
                    }
                    if(href.equals("https://www.facebook.com/sharer/sharer.php?u=https://www.nasaspaceflight.com/2021/05/forward-work-artemis-1-launch/")
                            || href.equals("https://twitter.com/intent/tweet?text=Check%20out%20this%20article:%20Ten%20month%20schedule%20to%20ready%20SLS%20for%20Artemis%201%20launch%20after%20Core%20Stage%20arrives%20at%20KSC%20-%20https://www.nasaspaceflight.com/2021/05/forward-work-artemis-1-launch/")
                            || href.equals("https://www.pinterest.com/pin/create/button/?url=https%3A%2F%2Fwww.nasaspaceflight.com%2F2021%2F05%2Fforward-work-artemis-1-launch%2F&media=https%3A%2F%2Fwww.nasaspaceflight.com%2Fwp-content%2Fuploads%2F2021%2F05%2FP1180873.small_.jpg&description=Ten+month+schedule+to+ready+SLS+for+Artemis+1+launch+after+Core+Stage+arrives+at+KSC")
                            || href.equals("mailto:?subject=Ten%20month%20schedule%20to%20ready%20SLS%20for%20Artemis%201%20launch%20after%20Core%20Stage%20arrives%20at%20KSC&BODY=https://www.nasaspaceflight.com/2021/05/forward-work-artemis-1-launch/")
                            || href.equals("https://www.nasaspaceflight.com/l2/")
                            || href.contains("https://www.nasaspaceflight.com/news/commercial/")
                            || href.contains("https://www.nasaspaceflight.com/news/iss/")
                            || href.contains("https://www.nasaspaceflight.com/news/international/")
                            || href.contains("https://www.nasaspaceflight.com/news/other/")
                            || href.contains("https://shop.nasaspaceflight.com/")
                            || href.equals("//forum.nasaspaceflight.com/")){
                        continue;
                    }
                    if(href.equals("https://www.nasaspaceflight.com/news/spacex/")){
                        urlMap.put(href,"../spacex/page1.html");
                        element.attr("href", "../spacex/page1.html");
                        continue;
                    }
                    if(href.equals("https://www.nasaspaceflight.com/news/artemis/")){
                        urlMap.put(href,"../SLSORION/page1.html");
                        element.attr("href", "../SLSORION/page1.html");
                        continue;
                    }
                    if(!href.contains("https://www.nasaspaceflight.com/news/artemis/page/")
                            && !href.contains("https://www.nasaspaceflight.com/news/spacex/page/") ) {
                        if (!href.contains("http")) {
                            if (href.substring(0, 1).equals("/")) {
                                href = gurl + href.substring(1);
                            } else {
                                href = gurl + href;
                            }
                        }
                        if(urlMap.get(href) == null) {
                            num++;
                            String htmlname = "";
                            if (href.substring(href.lastIndexOf("/")).split("\\.").length > 1) {
                                htmlname = num + href.substring(href.lastIndexOf("/")).replace("/", "");
                                urlMap.put(href, i + "/" + num + href.substring(href.lastIndexOf("/")).replace("/", ""));
                                element.attr("href", i + "/" + num + href.substring(href.lastIndexOf("/")).replace("/", ""));
                            } else {
                                htmlname = num + ".html";
                                urlMap.put(href, i + "/" + num + ".html");
                                element.attr("href", i + "/" + num + ".html");
                            }
//                            if(!href.equals("http://astronomynow.com") && !href.equals("https://spaceflightnow.com/#")){
//                                System.out.println(href+"-==============================="+num);
                                HtmlVO vo = new HtmlVO();
                                vo.setCharset(charset);
                                vo.setGpath(gpath);
                                vo.setGurl(gurl);
                                vo.setHref(href);
                                vo.setHtmlname(htmlname);
                                vo.setNum(num);
                                vo.setPnum(i);
                                vo.setPathname(pathName);
                                SqlUtil.addHtml3(vo);
////                                htmllist.add(vo);
//                                getChildHtml(pathName,vo,gpath, gurl, href, charset, num, htmlname, i);
//                            }
                        }else{
                            element.attr("href", urlMap.get(href));
                        }
                    }else{
                        if(href.contains("https://www.nasaspaceflight.com/news/spacex/page/")){
                            String page = href.replace("https://www.nasaspaceflight.com/news/spacex/page/","").replace("/","");
                            urlMap.put(href, "page"+page+ ".html");
                            element.attr("href", "page"+page+ ".html");
                        }
                        if(href.contains("https://www.nasaspaceflight.com/news/artemis/page/")){
                            String page = href.replace("https://www.nasaspaceflight.com/news/artemis/page/","").replace("/","");
                            urlMap.put(href, "page"+page+ ".html");
                            element.attr("href", "page"+page+ ".html");
                        }
                    }
                }
                ReadOrWriteUtil.writeTxtFile(doc.html(), gpath + pathName+"page"+i+".html", charset);
            } catch (Exception e) {
                HtmlVO vo = new HtmlVO();
                vo.setHref(gethtmlurls);
                SqlUtil.addHtml(vo);
                logger.error("一级页面异常：",e);
            }
        }
    }

    public static void getChildHtml(String pathName,HtmlVO vo,String gpath,String gurl,String url,String charset,int num,String htmlname,int childPathName){
        Document doc = null;
        try{
            System.out.println(gpath+pathName+childPathName+","+url);
            ReadOrWriteUtil.mkdirPath(gpath+pathName+childPathName);
            String html = HttpUtil.getProxy(url,charset);
            doc = Jsoup.parse(html);
            Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
            for (Element element : imgs) {
                String image = element.attributes().get("src");
                String imageLazy = element.attributes().get("data-lazy-src");
                String dataimage = element.attributes().get("data-src");
                if(dataimage != null && !"".equals(dataimage)){
                    image = dataimage;
                }
                if(!image.substring(image.lastIndexOf("/")).contains(".") && imageLazy != null && !"".equals(imageLazy) && imageLazy.substring(image.lastIndexOf("/")).contains(".")){
                    image = imageLazy;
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
                if(!image.substring(image.lastIndexOf("/")).contains(".")) {
                    ReadOrWriteUtil.downloadProxy(imageurl, gpath + pathName + childPathName + "/" + num + image.substring(image.lastIndexOf("/")),".jpg");
                    element.attr("src", num + image.substring(image.lastIndexOf("/"))+".jpg");
                    element.attr("data-lazy-src", num + image.substring(image.lastIndexOf("/"))+".jpg");
                }else{
                    ReadOrWriteUtil.downloadProxy(imageurl, gpath + pathName + childPathName + "/" + num + image.substring(image.lastIndexOf("/")),null);
                    element.attr("src", num + image.substring(image.lastIndexOf("/")));
                    element.attr("data-lazy-src", num + image.substring(image.lastIndexOf("/")));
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
                if(linkurl.contains("https://s.w.org")){
                    continue;
                }
                if(linkurl.contains("https://fonts.googleapis.com")){
                    continue;
                }
                String houzhui = "";
                String[] arr = link.split("\\?");
                if (arr[0].substring(arr[0].lastIndexOf("/")).split("\\.").length > 1) {
                    String[] arr1 = arr[0].substring(arr[0].lastIndexOf("/")).split("\\.");
                    houzhui = arr1[arr1.length-1];
//                        if (houzhui.contains("?")) {
//                            houzhui = houzhui.split("\\?")[0];
//                        }
                }else{
                    if(arr[0].substring(arr[0].lastIndexOf("/")).contains("css")){
                        houzhui = "css";
                    }
                }
                ReadOrWriteUtil.downloadProxy(linkurl, gpath + pathName+childPathName+"/"+num+"/link"+lnum+"."+houzhui,null);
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
                if(linkurl.contains("https://s.w.org")){
                    continue;
                }
                if(linkurl.contains("https://fonts.googleapis.com")){
                    continue;
                }
                String houzhui = "";
                String[] arr = script.split("\\?");
                if (arr[0].substring(arr[0].lastIndexOf("/")).split("\\.").length > 1) {
                    String[] arr1 = arr[0].substring(arr[0].lastIndexOf("/")).split("\\.");
                    houzhui = arr1[arr1.length-1];
//                        if (houzhui.contains("?")) {
//                            houzhui = houzhui.split("\\?")[0];
//                        }
                }else{
                    if(arr[0].substring(arr[0].lastIndexOf("/")).contains("js")){
                        houzhui = "js";
                    }
                }
                ReadOrWriteUtil.downloadProxy(linkurl, gpath + pathName+childPathName+"/"+num+"/script"+snum+"."+houzhui,null);
                element.attr("src", num+"/script"+snum+"."+houzhui);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),gpath + pathName +childPathName+"/"+htmlname,charset);
            SqlUtil.delHtml3(vo);
        }catch (Exception e){
            logger.error("二级页面异常：",e);
        }
    }

}
