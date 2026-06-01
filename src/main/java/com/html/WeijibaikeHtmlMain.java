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

public class WeijibaikeHtmlMain {
    private static final Logger logger = LoggerFactory.getLogger(SpaceflightnowHtmlMain.class);
    public static String agentStr = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.99 Safari/537.36";
    public static String cookie = "__gads=ID=aaf00b0719d8b3b8-2245704bfad100d6:T=1650010963:RT=1650010963:S=ALNI_MZ16ZH4MmDybWm2b-e-aAu4I3MCKA; WMF-Last-Access=17-Apr-2022; zhwikimwuser-sessionId=e59b0ba366e9926c5c56; zhwikiwmE-sessionTickLastTickTime=1650195234927; zhwikiwmE-sessionTickTickCount=1; zhwikiel-sessionId=eaa7d44b95c5fea653cf; zhwikiBlockID=306859!ec31880964843511e9a4ce94eab181b86966041c857874345b319a8bf23d35e393dc90c372bc175cde4f91def28ebe4cbb3ef99d69ee03d10d7d25970ba559af";
    public static void main(String[] args) {
//        getOneHtml("D://html/ww.wiki.fallingwaterdesignbuild.com/","https://ww.wiki.fallingwaterdesignbuild.com/","UTF-8");
        getOneHtml("D://html/zh.wikipedia.org/","https://zh.wikipedia.org/","UTF-8");
    }

    public static void getOneHtml(String gpath,String gurl,String charset){
        String[] strarrs = {"长征系列运载火箭"};
//        String[] strarrs = {"wiki/RD-0120","wiki/RD-56","wiki/RD-0146","wiki/RS-68","wiki/航天飞机主发动机","wiki/J-2","wiki/J-2X","wiki/BE-3","wiki/BE-3U","wiki/RL10火箭发动机","wiki/Vulcain","wiki/Vinci","wiki/HM-7","wiki/LE-5",
//        "wiki/LE-7","wiki/LE-9","wiki/CE-20","wiki/CE-7.5","wiki/Raptor","wiki/Aeon R","wiki/Aeon 1","wiki/JD-2","wiki/TQ-11","wiki/TQ-12","wiki/Falcon9",
//        "wiki/StarShip","wiki/星舰","wiki/太空發射系統","wiki/三角洲4號運載火箭","wiki/擎天神系列運載火箭","wiki/质子运载火箭","wiki/联盟号宇宙飞船","wiki/能源号",
//        "wiki/天顶号","wiki/长征系列火箭","wiki/朱雀一号运载火箭","wiki/双曲线一号运载火箭","wiki/H3運載火箭","wiki/H-II运载火箭"};
        for(int i=0;i<strarrs.length;i++) {
            String url = gurl+"wiki/%E9%95%BF%E5%BE%81%E7%B3%BB%E5%88%97%E8%BF%90%E8%BD%BD%E7%81%AB%E7%AE%AD";
            Document doc = null;
            try {
//                String html = HttpUtil.getProxy(url, charset);
                String html = HttpUtil.getAddCookieProxy(url, charset,cookie,agentStr);
                doc = Jsoup.parse(html);
                Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
                for (Element element : imgs) {
                    String image = element.attributes().get("src");
                    if (!image.contains("http")) {
                        if (image.contains("//")) {
                            image = "https:" + image;
                        } else {
                            image = gurl + image;
                        }
                    }
                    if(!image.substring(image.lastIndexOf("/")).contains(".")){
                        ReadOrWriteUtil.downloadProxy(image, gpath + strarrs[i] + image.substring(image.lastIndexOf("/")),".jpg",cookie,agentStr);
//                        ReadOrWriteUtil.downloadProxy(image, gpath + strarrs[i] + image.substring(image.lastIndexOf("/")),".jpg");
                        element.attr("src", strarrs[i] + image.substring(image.lastIndexOf("/"))+".jpg");
                    }else {
                        ReadOrWriteUtil.downloadProxy(image, gpath + strarrs[i] + image.substring(image.lastIndexOf("/")),null,cookie,agentStr);
//                        ReadOrWriteUtil.downloadProxy(image, gpath + strarrs[i] + image.substring(image.lastIndexOf("/")),null);
                        element.attr("src", strarrs[i] + image.substring(image.lastIndexOf("/")));
                    }
                    element.attr("srcset","");
                }
                Elements links = doc.select("link[href]"); // 获取css或图标
                int lnum = 0;
                for (Element element : links) {
                    lnum++;
                    String link = element.attributes().get("href");
                    if(link.equals("https://zh.wikipedia.org/w/load.php?lang=zh-cn&modules=startup&only=scripts&raw=1&skin=vector")){
                        element.attr("href", "common/all.js");
                    }
                    if(link.equals("https://zh.wikipedia.org/w/load.php?lang=zh-cn&modules=ext.gadget.AdvancedSiteNotices%2CCollapsibleSidebar%2CDifflink%2CNavFrame%2CReferenceTooltips%2CSpecialWikitext%2CUnihanTooltips%2CWikiMiniAtlas%2CcollapsibleTables%2Cding%2Cedit0%2ChideConversionTab%2CinternalLinkHelper-altcolor%2CnoteTA%2CnoteTAvector%2CnotifyConversion%2Cpseudonamespace-UI%2CscrollUpButton%2CshortURL%2Csite-lib%2Cvariant-link-fix&skin=vector&version=cwpvy")){
                        element.attr("href", "common/all.js");
                    }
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
                    ReadOrWriteUtil.downloadProxy(link, gpath + strarrs[i]+"/link" + lnum + "." + houzhui,null,cookie,agentStr);
//                    ReadOrWriteUtil.downloadProxy(link, gpath + strarrs[i]+"/link" + lnum + "." + houzhui,null);
                    element.attr("href", strarrs[i]+"/link" + lnum + "." + houzhui);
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
                    ReadOrWriteUtil.downloadProxy(script, gpath + strarrs[i]+"/script" + snum + "." + houzhui,null,cookie,agentStr);
//                    ReadOrWriteUtil.downloadProxy(script, gpath + strarrs[i]+"/script" + snum + "." + houzhui,null);
                    element.attr("src", strarrs[i]+"/script" + snum + "." + houzhui);
                }
                Elements ahrefs = doc.select("a[href]"); // 具有 href 属性的链接
                int num = 0;
                System.out.println("a[href]数量：" + ahrefs.size());
                Map<String,String> urlMap = new HashMap<>();
                for (Element element : ahrefs) {
                    String href = element.attributes().get("href");
                    if(href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Wikipedia:%E9%A6%96%E9%A1%B5")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/wiki/Wikipedia:%E5%88%86%E9%A1%9E%E7%B4%A2%E5%BC%95")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Portal:%E7%89%B9%E8%89%B2%E5%85%A7%E5%AE%B9")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Portal:%E6%96%B0%E8%81%9E%E5%8B%95%E6%85%8B")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Special:%E6%9C%80%E8%BF%91%E6%9B%B4%E6%94%B9")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Special:%E9%9A%8F%E6%9C%BA%E9%A1%B5%E9%9D%A2")
                            || href.equals("https://donate.wikimedia.org/?utm_source=donate&utm_medium=sidebar&utm_campaign=spontaneous&uselang=zh-hans")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Help:%E7%9B%AE%E5%BD%95")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Wikipedia:%E7%A4%BE%E7%BE%A4%E9%A6%96%E9%A1%B5")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Wikipedia:%E6%96%B9%E9%87%9D%E8%88%87%E6%8C%87%E5%BC%95")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Wikipedia:%E4%BA%92%E5%8A%A9%E5%AE%A2%E6%A0%88")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Wikipedia:%E7%9F%A5%E8%AF%86%E9%97%AE%E7%AD%94")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Wikipedia:%E5%AD%97%E8%AF%8D%E8%BD%AC%E6%8D%A2")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Wikipedia:IRC%E8%81%8A%E5%A4%A9%E9%A2%91%E9%81%93")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Wikipedia:%E8%81%94%E7%BB%9C%E6%88%91%E4%BB%AC")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Wikipedia:%E5%85%B3%E4%BA%8E")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Special:%E9%93%BE%E5%85%A5%E9%A1%B5%E9%9D%A2/Wikipedia:%E5%88%86%E9%A1%9E%E7%B4%A2%E5%BC%95")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Special:%E9%93%BE%E5%87%BA%E6%9B%B4%E6%94%B9/Wikipedia:%E5%88%86%E9%A1%9E%E7%B4%A2%E5%BC%95")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Project:%E4%B8%8A%E4%BC%A0")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Special:%E7%89%B9%E6%AE%8A%E9%A1%B5%E9%9D%A2")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/w/index.php?title=Wikipedia:%E5%88%86%E9%A1%9E%E7%B4%A2%E5%BC%95&oldid=69503031")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/w/index.php?title=Wikipedia:%E5%88%86%E9%A1%9E%E7%B4%A2%E5%BC%95&action=info")
                            || href.equals("https://www.wikidata.org/wiki/Special:EntityPage/Q5897157")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/w/index.php?title=Special:DownloadAsPdf&page=Wikipedia%3A%E5%88%86%E9%A1%9E%E7%B4%A2%E5%BC%95&action=show-download-screen")
                            || href.equals("javascript:print();")
                            || href.contains("https://ww.wiki.fallingwaterdesignbuild.com/wiki/")
                            || href.contains("https://de.wikipedia.org/wiki/")
                            || href.contains("https://en.wikipedia.org/wiki/")
                            || href.contains("https://es.wikipedia.org/wiki/")
                            || href.contains("https://fr.wikipedia.org/wiki/")
                            || href.contains("https://id.wikipedia.org/wiki/")
                            || href.contains("https://hi.wikipedia.org/wiki/")
                            || href.contains("https://pt.wikipedia.org/wiki/")
                            || href.contains("https://ru.wikipedia.org/wiki/")
                            || href.contains("https://ww.wiki.fallingwaterdesignbuild.com/baike-Talk:")
                            || href.equals("//ww.wiki.fallingwaterdesignbuild.com/wiki/Wikipedia:CC-BY-SA-3.0%E5%8D%8F%E8%AE%AE%E6%96%87%E6%9C%AC")
                            || href.equals("//creativecommons.org/licenses/by-sa/3.0/deed.zh")
                            || href.equals("//foundation.wikimedia.org/wiki/Terms_of_Use")
                            || href.equals("//ww.wiki.fallingwaterdesignbuild.com/")
                            || href.equals("//donate.wikimedia.org/wiki/Tax_deductibility")
                            || href.equals("https://foundation.wikimedia.org/wiki/Privacy_policy")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Wikipedia:%E5%85%B3%E4%BA%8E")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/baike-Wikipedia:%E5%85%8D%E8%B4%A3%E5%A3%B0%E6%98%8E")
                            || href.equals("//ms.wiki.fallingwaterdesignbuild.com/w/index.php?title=RD-0120&mobileaction=toggle_view_mobile")
                            || href.equals("https://ww.wiki.fallingwaterdesignbuild.com/")
                            || href.equals("https://stats.wikimedia.org/#/ww.wiki.fallingwaterdesignbuild.com")
                            || href.equals("https://foundation.wikimedia.org/wiki/Cookie_statement")
                            || href.equals("https://wikimediafoundation.org/")
                            || href.contains("w/index.php?")
                            || href.equals("https://www.mediawiki.org/")){
                        continue;
                    }
                    if(href.substring(0,1).equals("#")){
                        continue;
                    }
                    if (!href.contains("http")) {
                        if (href.substring(0, 1).equals("/")) {
                            href = gurl + href.substring(1);
                        } else {
                            href = gurl + href;
                        }
                    }
                    String path = SqlUtil.getWiki(href);
                    if(path != null){
                        element.attr("href", path);
                    }else {
                        if (urlMap.get(href) == null) {
                            num++;
                            String htmlname = strarrs[i] + num + ".html";
                            urlMap.put(href, "common-page/" + strarrs[i] + num + ".html");
                            element.attr("href", "common-page/" + strarrs[i] + num + ".html");
                            System.out.println(href + "-===============================" + num);
                            getChildHtml(gpath, gurl, href, charset, num, htmlname, "common-page",strarrs[i]);
                        } else {
                            element.attr("href", urlMap.get(href));
                        }
                    }
                }
                doc.append("<script async=\"\" src=\"common/all.js\"></script>");
                doc.append("<script async=\"\" src=\"common/all2.js\"></script>");
                doc.append("<script async=\"\" src=\"common/all3.js\"></script>");
                doc.append("<link rel=\"stylesheet\" href=\"common/all.css\"/>");
                doc.append("<link rel=\"stylesheet\" href=\"common/all2.css\"/>");
                doc.append("<link rel=\"stylesheet\" href=\"common/all3.css\"/>");
                ReadOrWriteUtil.writeTxtFile(doc.html(), gpath + strarrs[i]+".html", charset);
            } catch (Exception e) {
                logger.error("一级页面异常：",e);
            }
        }
    }

    public static void getChildHtml(String gpath,String gurl,String url,String charset,int num,String htmlname,String childPathName,String qianzhui){
//        if(num<262){
//            return;
//        }
            Document doc = null;
            try {
                String html = HttpUtil.getAddCookieProxy(url, charset,cookie,agentStr);
//                String html = HttpUtil.getProxy(url, charset);
                doc = Jsoup.parse(html);
                Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
                for (Element element : imgs) {
                    String image = element.attributes().get("src");
                    if (!image.contains("http")) {
                        if (image.contains("//")) {
                            image = "https:" + image;
                        } else {
                            image = gurl + image;
                        }
                    }
                    if(!image.substring(image.lastIndexOf("/")).contains(".")){
                        ReadOrWriteUtil.downloadProxy(image, gpath + childPathName+"/" +qianzhui+num + image.substring(image.lastIndexOf("/")),".jpg",cookie,agentStr);
//                        ReadOrWriteUtil.downloadProxy(image, gpath + childPathName+"/" +num + image.substring(image.lastIndexOf("/")),".jpg");
                        element.attr("src", qianzhui+num + image.substring(image.lastIndexOf("/"))+".jpg");
                    }else {
                        ReadOrWriteUtil.downloadProxy(image, gpath + childPathName+"/" +qianzhui+num  + image.substring(image.lastIndexOf("/")),null,cookie,agentStr);
//                        ReadOrWriteUtil.downloadProxy(image, gpath + childPathName+"/" +num  + image.substring(image.lastIndexOf("/")),null);
                        element.attr("src", qianzhui+num +  image.substring(image.lastIndexOf("/")));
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
                    if (link.substring(link.lastIndexOf("/")).split("\\.").length > 1) {
                        houzhui = link.substring(link.lastIndexOf("/")).split("\\.")[1];
                        if (houzhui.contains("?")) {
                            houzhui = houzhui.split("\\?")[0];
                        }
                    }
                    ReadOrWriteUtil.downloadProxy(link, gpath + childPathName+"/" +qianzhui+num +"/link" + lnum + "." + houzhui,null,cookie,agentStr);
//                    ReadOrWriteUtil.downloadProxy(link, gpath + childPathName+"/" +num +"/link" + lnum + "." + houzhui,null);
                    element.attr("href", qianzhui+num +"/link" + lnum + "." + houzhui);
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
                    ReadOrWriteUtil.downloadProxy(script, gpath + childPathName+"/" +qianzhui+num +"/script" + snum + "." + houzhui,null,cookie,agentStr);
//                    ReadOrWriteUtil.downloadProxy(script, gpath + childPathName+"/" +num +"/script" + snum + "." + houzhui,null);
                    element.attr("src", qianzhui+num+"/script" + snum + "." + houzhui);
                }
                doc.append("<script async=\"\" src=\"../common/all.js\"></script>");
                doc.append("<script async=\"\" src=\"../common/all2.js\"></script>");
                doc.append("<script async=\"\" src=\"../common/all3.js\"></script>");
                doc.append("<link rel=\"stylesheet\" href=\"../common/all.css\"/>");
                doc.append("<link rel=\"stylesheet\" href=\"../common/all2.css\"/>");
                doc.append("<link rel=\"stylesheet\" href=\"../common/all3.css\"/>");
                ReadOrWriteUtil.writeTxtFile(doc.html(), gpath + childPathName+"/" +htmlname, charset);
                SqlUtil.addWiki(url,childPathName+"/" +htmlname);
            } catch (Exception e) {
                logger.error("二级页面异常：",e);
            }
    }

}
