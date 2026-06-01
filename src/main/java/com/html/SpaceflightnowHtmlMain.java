package com.html;

import com.google.gson.Gson;
import com.html.entity.HtmlVO;
import com.html.utils.HttpUtil;
import com.html.utils.ReadOrWriteUtil;
import com.html.utils.SqlUtil;
import com.sun.org.slf4j.internal.Logger;
import com.sun.org.slf4j.internal.LoggerFactory;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SpaceflightnowHtmlMain {
    private static final Logger logger = LoggerFactory.getLogger(SpaceflightnowHtmlMain.class);
    public static Gson gson = new Gson();
    public static String agentStr = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.99 Safari/537.36";
    public static String cookie = "FOWUhqdITJ=IHC0DvquGT*XS9; N-iWQqGLyZvcM=luNLRn2qGOkFwY; aPJVEXK=TkPMr1w; _ga=GA1.2.446110364.1650333151; _gid=GA1.2.39071775.1650333151; _gat_gtag_UA_932490_1=1; __gads=ID=444114d490aee0aa:T=1650333152:S=ALNI_MbEZEaM8vpaE-45xLq_2Aoelrbt4Q; __gpi=UID=000004eaf8ebdcc0:T=1650333152:RT=1650333152:S=ALNI_MZ6ee2Z6UxFIg-CBI4srwa-qGZEkA; bfp_sn_rf_8b2087b102c9e3e5ffed1c1478ed8b78=Direct; session_depth=spaceflightnow.com=3|414879600=3; bafp=61fa7e30-bf83-11ec-9696-d333d699e11b; bfp_sn_rt_8b2087b102c9e3e5ffed1c1478ed8b78=1650333154413; bfp_sn_pl=1650333152|3_753124964945";
    public static void main(String[] args) {
//        List<HtmlVO> list = SqlUtil.getHtmlList2();
//        for(HtmlVO vo:list){
//            System.out.println(vo.getHref());
//        }
//        for(HtmlVO vo:list){
//            getChildHtml(vo,"D://html/spaceflightnow.com/", "https://spaceflightnow.com/", vo.getHref(), "UTF-8", vo.getNum(), vo.getHtmlname(),vo.getPnum());
//        }
//        getOneHtml("D://html/spaceflightnow.com/","https://spaceflightnow.com/","UTF-8");
    }



    public static void getOneHtmlUrl(String gpath,String gurl,String charset){
        for(int i=1;i<=1;i++) {
            Document doc = null;
            try {
                String htmlUrl = "https://spaceflightnow.com/category/news-archive/";
                if (i != 1) {
                    htmlUrl = htmlUrl + "page/" + i + "/";
                }
                String html = HttpUtil.getAddCookie(htmlUrl, charset, cookie, agentStr);
                doc = Jsoup.parse(html);
                Elements ahrefs = doc.select("a[href]"); // 具有 href 属性的链接
                int num = 0;
                System.out.println("a[href]数量：" + ahrefs.size());
                List<HtmlVO> htmllist = new ArrayList<>();
                Map<String,String> urlMap = new HashMap<>();
                for (Element element : ahrefs) {
                    String href = element.attributes().get("href");
                    if(href.equals("https://spaceflightnow.com/category/soyuz/")
                            || href.equals("https://spaceflightnow.com/category/antares/")
                            || href.equals("http://facebook.com/spaceflightnow")
                            || href.equals("http://twitter.com/spaceflightnow")
                            || href.equals("https://www.youtube.com/channel/UCoLdERT4-TJ82PJOHSrsZLQ")
                            || href.equals("https://spaceflightnow.com/?memberful_endpoint=auth")){
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/")){
                        urlMap.put(href,"../Spaceflight Now – The leading source for online space news.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/news-archive/")){
                        urlMap.put(href, "page1.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/launch-schedule/")){
                        urlMap.put(href, "../commonpages/4.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/mission-reports/")){
                        urlMap.put(href, "../commonpages/5.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/mission-reports/ariane-5/")){
                        urlMap.put(href, "../commonpages/7.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/atlas5/")){
                        urlMap.put(href, "../commonpages/8.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/delta-4/")){
                        urlMap.put(href, "../commonpages/9.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/falcon-9/")){
                        urlMap.put(href, "../commonpages/9.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/falcon-heavy/")){
                        urlMap.put(href, "../commonpages/11.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/h-2a/")){
                        urlMap.put(href, "../commonpages/12.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/space-station/")){
                        urlMap.put(href, "../commonpages/14.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/members/")){
                        urlMap.put(href, "../commonpages/15.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/subscribe-to-spaceflight-now/")){
                        urlMap.put(href, "../commonpages/17.html");
                        continue;
                    }
                    if(href.equals("https://astronomynow.com")){
                        urlMap.put(href, "../commonpages/Astronomy Now – The UK's biggest & best stargazing magazine.html");
                        continue;
                    }
                    if(href.equals("https://astronomynow.com/store/")){
                        urlMap.put(href, "../commonpages/Astronomy Now _ Spaceflight Now Store – Space and astronomy goods for customers in the US.html");
                        continue;
                    }
                    if(href.contains("https://www.arianespace.com&amp")){
                        urlMap.put(href, "../commonpages/Arianespace - Mission to success.html");
                        continue;
                    }
                    if(href.contains("https://shop.astronomynow.com/product/saturn-exploring-the-ringed-planet/")){
                        urlMap.put(href, "../commonpages/Saturn_ Exploring the Ringed Planet – Astronomy Now Shop.html");
                        continue;
                    }
                    if(!href.contains("https://spaceflightnow.com/category/news-archive/page/")) {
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
                            } else {
                                htmlname = num + ".html";
                                urlMap.put(href, i + "/" + num + ".html");
                            }
                            String title = element.attributes().get("title");
                            String style = element.attributes().get("style");
                            if((title != null && "Spaceflight Now".equals(title))
                                    || (style != null && !style.equals(""))){
                                continue;
                            }
                            if(!href.equals("http://astronomynow.com") && !href.equals("https://spaceflightnow.com/#")){
                                System.out.println(href+"-==============================="+num);
//                                HtmlVO vo = new HtmlVO();
//                                vo.setCharset(charset);
//                                vo.setGpath(gpath);
//                                vo.setGurl(gurl);
//                                vo.setHref(href);
//                                vo.setHtmlname(htmlname);
//                                vo.setNum(num);
//                                vo.setPnum(i);
//                                htmllist.add(vo);
//                                getChildHtml(gpath, gurl, href, charset, num, htmlname, i);
                            }
                        }
                    }else{
                        String page = href.replace("https://spaceflightnow.com/category/news-archive/page/","").replace("/","");
                        urlMap.put(href, "page"+page+ ".html");
                    }
                }
//                System.out.println(i+"页面需下载的子页面数量："+htmllist.size());
//                for(HtmlVO vo : htmllist){
//                    getChildHtml(gpath, gurl, vo.getHref(), charset, vo.getNum(), vo.getHtmlname(), vo.getPnum());
//                    System.out.println(i+"页面下载完成页面："+vo.getNum());
//                }
            } catch (Exception e) {
                logger.error(i+"个页面获取url异常：",e);
            }
        }
    }

    public static void getOneHtml(String gpath,String gurl,String charset){
//565
        for(int i=568;i<=568;i++) {
            Document doc = null;
            String htmlUrl = "https://spaceflightnow.com/category/news-archive/";
            if(i!=1){
                htmlUrl = htmlUrl+"page/"+i+"/";
            }
            try {
                String html = HttpUtil.getAddCookieProxy(htmlUrl, charset,cookie,agentStr);
                doc = Jsoup.parse(html);
                Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
                for (Element element : imgs) {
                    String image = element.attributes().get("src");
                    String imageLazy = element.attributes().get("data-lazy-src");
                    if(!image.substring(image.lastIndexOf("/")).contains(".") && imageLazy.substring(image.lastIndexOf("/")).contains(".")){
                        image = imageLazy;
                    }
                    if (!image.contains("http")) {
                        if (image.contains("//")) {
                            image = "https:" + image;
                        } else {
                            image = gurl + image;
                        }
                    }
                    image = image.replace("http://spaceflightnow.com/wp-content/","https://spaceflightnow.com/wp-content/");
                    if(!image.substring(image.lastIndexOf("/")).contains(".")){
                        ReadOrWriteUtil.downloadProxy(image, gpath + "spaceflightnow/"+i + image.substring(image.lastIndexOf("/")),".jpg",cookie,agentStr);
                        element.attr("src", i + image.substring(image.lastIndexOf("/"))+".jpg");
                        element.attr("data-lazy-src", i + image.substring(image.lastIndexOf("/"))+".jpg");
                    }else {
                        ReadOrWriteUtil.downloadProxy(image, gpath + "spaceflightnow/"+i + image.substring(image.lastIndexOf("/")),null,cookie,agentStr);
                        element.attr("src", i + image.substring(image.lastIndexOf("/")));
                        element.attr("data-lazy-src", i + image.substring(image.lastIndexOf("/")));
                    }
                    element.attr("srcset","");
                    element.attr("data-lazy-srcset","");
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
                    if (link.substring(link.lastIndexOf("/")).split("\\.").length > 1) {
                        houzhui = link.substring(link.lastIndexOf("/")).split("\\.")[1];
                        if (houzhui.contains("?")) {
                            houzhui = houzhui.split("\\?")[0];
                        }
                    }
                    ReadOrWriteUtil.downloadProxy(link, gpath + "spaceflightnow/"+i+"/link" + lnum + "." + houzhui,null,cookie,agentStr);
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
                    if (script.substring(script.lastIndexOf("/")).split("\\.").length > 1) {
                        houzhui = script.substring(script.lastIndexOf("/")).split("\\.")[1];
                        if (houzhui.contains("?")) {
                            houzhui = houzhui.split("\\?")[0];
                        }
                    }
                    ReadOrWriteUtil.downloadProxy(script, gpath + "spaceflightnow/"+i+"/script" + snum + "." + houzhui,null,cookie,agentStr);
                    element.attr("src", i+"/script" + snum + "." + houzhui);
                }
                Elements ahrefs = doc.select("a[href]"); // 具有 href 属性的链接
                int num = 0;
                System.out.println("a[href]数量：" + ahrefs.size());
                List<HtmlVO> htmllist = new ArrayList<>();
                Map<String,String> urlMap = new HashMap<>();
                for (Element element : ahrefs) {
                    String href = element.attributes().get("href");
                    if(href.equals("https://spaceflightnow.com/category/soyuz/")
                            || href.equals("https://spaceflightnow.com/category/antares/")
                            || href.equals("http://facebook.com/spaceflightnow")
                            || href.equals("http://twitter.com/spaceflightnow")
                            || href.equals("https://www.youtube.com/channel/UCoLdERT4-TJ82PJOHSrsZLQ")
                            || href.equals("https://spaceflightnow.com/?memberful_endpoint=auth")){
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/")){
                        urlMap.put(href,"../Spaceflight Now – The leading source for online space news.html");
                        element.attr("href", "../Spaceflight Now – The leading source for online space news.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/news-archive/")){
                        urlMap.put(href, "page1.html");
                        element.attr("href", "page1.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/launch-schedule/")){
                        urlMap.put(href, "../commonpages/4.html");
                        element.attr("href", "../commonpages/4.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/mission-reports/")){
                        urlMap.put(href, "../commonpages/5.html");
                        element.attr("href", "../commonpages/5.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/mission-reports/ariane-5/")){
                        urlMap.put(href, "../commonpages/7.html");
                        element.attr("href", "../commonpages/7.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/atlas5/")){
                        urlMap.put(href, "../commonpages/8.html");
                        element.attr("href", "../commonpages/8.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/delta-4/")){
                        urlMap.put(href, "../commonpages/9.html");
                        element.attr("href", "../commonpages/9.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/falcon-9/")){
                        urlMap.put(href, "../commonpages/9.html");
                        element.attr("href", "../commonpages/9.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/falcon-heavy/")){
                        urlMap.put(href, "../commonpages/11.html");
                        element.attr("href", "../commonpages/11.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/h-2a/")){
                        urlMap.put(href, "../commonpages/12.html");
                        element.attr("href", "../commonpages/12.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/space-station/")){
                        urlMap.put(href, "../commonpages/14.html");
                        element.attr("href", "../commonpages/14.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/category/members/")){
                        urlMap.put(href, "../commonpages/15.html");
                        element.attr("href", "../commonpages/15.html");
                        continue;
                    }
                    if(href.equals("https://spaceflightnow.com/subscribe-to-spaceflight-now/")){
                        urlMap.put(href, "../commonpages/17.html");
                        element.attr("href", "../commonpages/17.html");
                        continue;
                    }
                    if(href.equals("https://astronomynow.com")){
                        urlMap.put(href, "../commonpages/Astronomy Now – The UK's biggest & best stargazing magazine.html");
                        element.attr("href", "../commonpages/Astronomy Now – The UK's biggest & best stargazing magazine.html");
                        continue;
                    }
                    if(href.equals("https://astronomynow.com/store/")){
                        urlMap.put(href, "../commonpages/Astronomy Now _ Spaceflight Now Store – Space and astronomy goods for customers in the US.html");
                        element.attr("href", "../commonpages/Astronomy Now _ Spaceflight Now Store – Space and astronomy goods for customers in the US.html");
                        continue;
                    }
                    if(href.contains("https://www.arianespace.com&amp")){
                        urlMap.put(href, "../commonpages/Arianespace - Mission to success.html");
                        element.attr("href", "../commonpages/Arianespace - Mission to success.html");
                        continue;
                    }
                    if(href.contains("https://shop.astronomynow.com/product/saturn-exploring-the-ringed-planet/")){
                        urlMap.put(href, "../commonpages/Saturn_ Exploring the Ringed Planet – Astronomy Now Shop.html");
                        element.attr("href", "../commonpages/Saturn_ Exploring the Ringed Planet – Astronomy Now Shop.html");
                        continue;
                    }
                    if(!href.contains("https://spaceflightnow.com/category/news-archive/page/")) {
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
                            String title = element.attributes().get("title");
                            String style = element.attributes().get("style");
                            if((title != null && "Spaceflight Now".equals(title))
                                    || (style != null && !style.equals(""))){
                                continue;
                            }
                            if(!href.equals("http://astronomynow.com") && !href.equals("https://spaceflightnow.com/#")){
                                System.out.println(href+"-==============================="+num);
                                HtmlVO vo = new HtmlVO();
                                vo.setCharset(charset);
                                vo.setGpath(gpath);
                                vo.setGurl(gurl);
                                vo.setHref(href);
                                vo.setHtmlname(htmlname);
                                vo.setNum(num);
                                vo.setPnum(i);
                                SqlUtil.addHtml2(vo);
//                                htmllist.add(vo);
//                                getChildHtml(gpath, gurl, href, charset, num, htmlname, i);
                            }
                        }else{
                            element.attr("href", urlMap.get(href));
                        }
                    }else{
                        String page = href.replace("https://spaceflightnow.com/category/news-archive/page/","").replace("/","");
                        urlMap.put(href, "page"+page+ ".html");
                        element.attr("href", "page"+page+ ".html");
                    }
                }
                ReadOrWriteUtil.writeTxtFile(doc.html(), gpath + "spaceflightnow/page"+i+".html", charset);
            } catch (Exception e) {
                HtmlVO vo = new HtmlVO();
                vo.setHref(htmlUrl);
                SqlUtil.addHtml(vo);
                logger.error("一级页面异常：",e);
            }
        }
    }

    public static void getChildHtml(HtmlVO vo,String gpath,String gurl,String url,String charset,int num,String htmlname,int childPathName){
        Document doc = null;
        try{
            System.out.println(gpath+"spaceflightnow/"+childPathName+","+url);
            ReadOrWriteUtil.mkdirPath(gpath+"spaceflightnow/"+childPathName);
            String html = HttpUtil.getAddCookieProxy(url,charset,cookie,agentStr);
            doc = Jsoup.parse(html);
            Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
            for (Element element : imgs) {
                String image = element.attributes().get("src");
                String imageLazy = element.attributes().get("data-lazy-src");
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
                imageurl = imageurl.replace("http://spaceflightnow.com/wp-content/","https://spaceflightnow.com/wp-content/");
                if(!image.substring(image.lastIndexOf("/")).contains(".")) {
                    ReadOrWriteUtil.downloadProxy(imageurl, gpath + "spaceflightnow/" + childPathName + "/" + num + image.substring(image.lastIndexOf("/")),".jpg",cookie,agentStr);
                    element.attr("src", num + image.substring(image.lastIndexOf("/"))+".jpg");
                    element.attr("data-lazy-src", num + image.substring(image.lastIndexOf("/"))+".jpg");
                }else{
                    ReadOrWriteUtil.downloadProxy(imageurl, gpath + "spaceflightnow/" + childPathName + "/" + num + image.substring(image.lastIndexOf("/")),null,cookie,agentStr);
                    element.attr("src", num + image.substring(image.lastIndexOf("/")));
                    element.attr("data-lazy-src", num + image.substring(image.lastIndexOf("/")));
                }
                element.attr("srcset","");
                element.attr("data-lazy-srcset","");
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
                if(link.substring(link.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = link.substring(link.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.downloadProxy(linkurl, gpath + "spaceflightnow/"+childPathName+"/"+num+"/link"+lnum+"."+houzhui,null,cookie,agentStr);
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
                if(script.substring(script.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = script.substring(script.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.downloadProxy(linkurl, gpath + "spaceflightnow/"+childPathName+"/"+num+"/script"+snum+"."+houzhui,null,cookie,agentStr);
                element.attr("src", num+"/script"+snum+"."+houzhui);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),gpath + "spaceflightnow/" +childPathName+"/"+htmlname,charset);
            SqlUtil.delHtml2(vo);
        }catch (Exception e){
            logger.error("二级页面异常：",e);
        }
    }
}
