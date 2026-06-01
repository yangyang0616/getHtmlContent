package com.html.service;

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

import java.util.List;

public class GetHtmlContentService {
    private static final Logger logger = LoggerFactory.getLogger(GetHtmlContentService.class);

    /**
     * 下载一级页面文件 图片 css  js等
     * @param pathName 存放网页的文件夹  如果直接存到根目录下，传“”即可，也可传spacex/格式以及 spacex格式
     * @param rootpath 存放网页的根目录
     * @param rooturl 网站地址  一般用于下载页面图片，css时拼接下载地址
     * @param url 网页地址
     * @param cookie 网站cook
     * @param agentStr 模拟浏览器的agent
     * @param charset 网页编码
     * @param pageIndex 查询页码  如果不是分页的网页  则为0
     * @param isProxy 网站是否走代理
     * @param notDownloadList 不下载的文件网址集合
     */
    public static void getOneHtmlFile(String pathName,String rootpath,String rooturl,
                                  String url,String cookie,String agentStr,String charset,int pageIndex,boolean isProxy,
                                  List<String> notDownloadList){
        if(pageIndex != 0){
            if (pageIndex != 1) {
                url = url + "page/" + pageIndex + "/";
            }
        }
        Document doc = null;
        try {
            String html = isProxy?HttpUtil.getAddCookieProxy(url, charset,cookie,agentStr):HttpUtil.getAddCookie(url, charset,cookie,agentStr);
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
                        image = rooturl + image;
                    }
                }
                String downloadPath = "";
                String attrPath = "";
                if(pageIndex == 0){
                    downloadPath = rootpath + pathName + image.substring(image.lastIndexOf("/"));
                    attrPath = pathName + image.substring(image.lastIndexOf("/"));
                }else{
                    downloadPath = rootpath + pathName + pageIndex + image.substring(image.lastIndexOf("/"));
                    attrPath = pathName + pageIndex + image.substring(image.lastIndexOf("/"));
                }
                if(notDownloadList.contains(image)){
                    continue;
                }
                if(!image.substring(image.lastIndexOf("/")).contains(".")){
                    if (isProxy) {
                        ReadOrWriteUtil.downloadProxy(image, downloadPath, ".jpg", cookie, agentStr);
                    } else {
                        ReadOrWriteUtil.download403(image, downloadPath, ".jpg", cookie, agentStr);
                    }
                    element.attr("src", attrPath+".jpg");
                    element.attr("data-lazy-src", attrPath+".jpg");
                }else {
                    if (isProxy) {
                        ReadOrWriteUtil.downloadProxy(image, downloadPath, null, cookie, agentStr);
                    } else {
                        ReadOrWriteUtil.download403(image, downloadPath, null, cookie, agentStr);
                    }
                    element.attr("src", attrPath);
                    element.attr("data-lazy-src", attrPath);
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
                        link = rooturl + link;
                    }
                }
                if(notDownloadList.contains(link)){
                    continue;
                }
                String houzhui = "";
                String[] arr = link.split("\\?");
                if (arr[0].substring(arr[0].lastIndexOf("/")).split("\\.").length > 1) {
                    String[] arr1 = arr[0].substring(arr[0].lastIndexOf("/")).split("\\.");
                    houzhui = arr1[arr1.length-1];
                }else{
                    if(arr[0].substring(arr[0].lastIndexOf("/")).contains("css")){
                        houzhui = "css";
                    }
                }
                String downloadPath = "";
                String attrPath = "";
                if(pageIndex == 0){
                    downloadPath = rootpath + pathName +"/link" + lnum + "." + houzhui;
                    attrPath = pathName +"/link" + lnum + "." + houzhui;
                }else{
                    downloadPath = rootpath + pathName + pageIndex +"/link" + lnum + "." + houzhui;
                    attrPath = pathName + pageIndex +"/link" + lnum + "." + houzhui;
                }
                if (isProxy) {
                    ReadOrWriteUtil.downloadProxy(link, downloadPath, null, cookie, agentStr);
                } else {
                    ReadOrWriteUtil.download403(link, downloadPath, null, cookie, agentStr);
                }
                element.attr("href", attrPath);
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
                        script = rooturl + script;
                    }
                }
                if(notDownloadList.contains(script)){
                    continue;
                }
                String houzhui = "";
                String[] arr = script.split("\\?");
                if (arr[0].substring(arr[0].lastIndexOf("/")).split("\\.").length > 1) {
                    String[] arr1 = arr[0].substring(arr[0].lastIndexOf("/")).split("\\.");
                    houzhui = arr1[arr1.length-1];
                }else{
                    if(arr[0].substring(arr[0].lastIndexOf("/")).contains("js")){
                        houzhui = "js";
                    }
                }
                String downloadPath = "";
                String attrPath = "";
                if(pageIndex == 0){
                    downloadPath = rootpath + pathName +"/script" + snum + "." + houzhui;
                    attrPath = pathName +"/script" + snum + "." + houzhui;
                }else{
                    downloadPath = rootpath + pathName + pageIndex +"/script" + snum + "." + houzhui;
                    attrPath = pathName + pageIndex +"/script" + snum + "." + houzhui;
                }
                if (isProxy) {
                    ReadOrWriteUtil.downloadProxy(script, downloadPath, null, cookie, agentStr);
                } else {
                    ReadOrWriteUtil.download403(script, downloadPath, null, cookie, agentStr);
                }
                element.attr("src", attrPath);
            }
        } catch (Exception e) {
            HtmlVO vo = new HtmlVO();
            vo.setHref(url);
            SqlUtil.addHtml(vo);
            logger.error("一级页面异常：",e);
        }
    }
}
