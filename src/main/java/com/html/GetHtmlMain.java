package com.html;

import com.html.utils.GetHtmlContentUtil;
import com.html.utils.HttpUtil;
import com.html.utils.ReadOrWriteUtil;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class GetHtmlMain {
    public static void main(String[] args) {
        getOneHtml("de","E://html/www.b14643.de/","http://www.b14643.de/","windows-1252");
    }

    public static void getOneHtml(String gname,String gpath,String url,String charset){
        Document doc = null;
        String gethtmlurls = "http://www.b14643.de/Spacerockets_1/East_Europe_2/East_Europe_2.htm;" +
                "http://www.b14643.de/Spacerockets_1/West_Europe/West_Europe.htm";
        try{
            String html = HttpUtil.get(url,charset);
            doc = Jsoup.parse(html);
            Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
            Elements ahrefs = doc.select("a[href]"); // 具有 href 属性的链接
            for(Element element:imgs){
                String image = element.attributes().get("src");
                ReadOrWriteUtil.download(url+image,gpath+gname+"/"+image);
                element.attr("src",gname+"/"+element.attributes().get("src"));
            }
//            Elements links = doc.select("link[href]"); // 获取css或图标
//            Elements scripts = doc.select("script[src]");// 获取js
            int num=1;
            for(Element element:ahrefs){
                num++;
                String href = element.attributes().get("href");
                if(gethtmlurls.contains(href)){
                    element.attr("href","child/"+gname+"_"+num+".html");
                    getChildHtml(gname,gpath,href,charset,num,url);
                }
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),gpath+gname+".html",charset);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void getChildHtml(String name,String path,String url,String charset,int num,String phref){
        Document doc = null;
        String gethtmlurls = "Ariane-6/Description/Frame.htm;" +
                "Energiya/Description/Frame.htm;"+
                "Energiya-M/Description/Frame.htm;"+
                "Proton/Description/Frame.htm;"+
                "Proton-M/Description/Frame.htm;"+
                "Proton-KL/Description/Frame.htm;"+
                "Angara/Description/Frame.htm;"+
                "VEGA/Description/Frame.htm;";
        try{
            System.out.println(path+"child/"+name+"_"+num+"/,"+url);
            ReadOrWriteUtil.mkdirPath(path+"child/");
            String hurl = "";
            if(!url.contains("http")){
                int count = ReadOrWriteUtil.searchCount("../",url);
                if(count>0){
                    hurl = phref;
                    for(int i=0;i<count;i++){
                        hurl = hurl.substring(0,hurl.lastIndexOf("/"));
                    }
                    hurl += "/"+url.replace("../","");
                }else{
                    hurl = phref.substring(0,phref.lastIndexOf("/"))+"/"+url;
                }
            }else{
                hurl = url;
            }
            String html = HttpUtil.get(hurl,charset);
            doc = Jsoup.parse(html);
            Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
            for(Element element:imgs){
                String image = element.attributes().get("src");
                int count = ReadOrWriteUtil.searchCount("../",image);
                String imageurl = "";
                if(count>0){
                    imageurl= phref;
                    for(int i=0;i<count;i++){
                        imageurl = imageurl.substring(0,imageurl.lastIndexOf("/"));
                    }
                    imageurl += "/"+image.replace("../","");
                }else{
                    imageurl = url.substring(0,url.lastIndexOf("/"))+"/"+image;
                }
                ReadOrWriteUtil.download(imageurl,path+"child/"+name+"_"+num+"/"+image.replace("../",""));
                element.attr("src",name+"_"+num+"/"+image.replace("../",""));
            }
            Elements ahrefs = doc.select("a[href]"); // 具有 href 属性的链接
            int tnum = 1;
            for(Element element:ahrefs){
                tnum++;
                String href = element.attributes().get("href");
                if(gethtmlurls.contains(href)) {
                    element.attr("href", name + "_" + num + "/" + name + "_" + num + "_" + tnum + ".html");
                    getChildThreeHtml(name, path, href, charset, num, tnum, url);
                }
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),path+"child/"+name+"_"+num+".html",charset);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void getChildThreeHtml(String name,String path,String url,String charset,int num,int tnum,String phref){
        Document doc = null;
        try{
            System.out.println(path+"child/"+name+"_"+num+"/"+name+"_"+num+"_"+tnum+"/,"+url);
            ReadOrWriteUtil.mkdirPath(path+"child/"+name+"_"+num+"/");
            String hurl = "";
            if(!url.contains("http")){
                int count = ReadOrWriteUtil.searchCount("../",url);
                if(count>0){
                    hurl = phref;
                    for(int i=0;i<count;i++){
                        hurl = hurl.substring(0,hurl.lastIndexOf("/"));
                    }
                    hurl += "/"+url.replace("../","");
                }else{
                    hurl = phref.substring(0,phref.lastIndexOf("/"))+"/"+url;
                }
            }else{
                hurl = url;
            }
            String html = HttpUtil.get(hurl,charset);
            doc = Jsoup.parse(html);
            Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
            for(Element element:imgs){
                String image = element.attributes().get("src");
                int count = ReadOrWriteUtil.searchCount("../",image);
                String imageurl = "";
                if(count>0){
                    imageurl = phref;
                    for(int i=0;i<count;i++){
                        imageurl = imageurl.substring(0,imageurl.lastIndexOf("/"));
                    }
                    imageurl += "/"+image.replace("../","");
                }else{
                    imageurl = url.substring(0,url.lastIndexOf("/"))+"/"+image;
                }
                ReadOrWriteUtil.download(imageurl,path+"child/"+name+"_"+num+"/"+name+"_"+num+"_"+tnum+"/"+image.replace("../",""));
                element.attr("src",name+"_"+num+"_"+tnum+"/"+image.replace("../",""));
            }
            Elements framesrcs = doc.select("frame[src]"); // 获取frame src
            int fsnum = 1;
            for(Element element:framesrcs){
                fsnum++;
                String src = element.attributes().get("src");
                element.attr("src",  name+"_"+num+"_"+tnum+"/"+name+"_"+num+"_"+tnum+"_"+fsnum+".html");
                getChildFourHtml(name, path, src, charset, num, tnum,fsnum, hurl);
            }
//            Elements links = doc.select("link[href]"); // 获取css或图标s
//            Elements scripts = doc.select("script[src]");// 获取js
            Elements ahrefs = doc.select("a[href]"); // 具有 href 属性的链接
            int fnum = 1;
            for(Element element:ahrefs){
                fnum++;
                String href = element.attributes().get("href");
                element.attr("href", name + "_" + num + "/" + name + "_" + num + "_" + tnum+ "_" + fnum + ".html");
                getChildFourHtml(name, path, href, charset, num, tnum,fnum, hurl);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),path+"child/"+name+"_"+num+"/"+name+"_"+num+"_"+tnum+".html",charset);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void getChildFourHtml(String name,String path,String url,String charset,int num,int tnum,int fnum,String phref){
        Document doc = null;
        try{
            System.out.println(path+"child/"+name+"_"+num+"/"+name+"_"+num+"_"+tnum+"/"+name+"_"+num+"_"+tnum+"_"+fnum+"/,"+url);
            ReadOrWriteUtil.mkdirPath(path+"child/"+name+"_"+num+"/"+name+"_"+num+"_"+tnum+"/");
            String hurl = "";
            if(!url.contains("http")){
                int count = ReadOrWriteUtil.searchCount("../",url);
                if(count>0){
                    hurl = phref;
                    for(int i=0;i<count;i++){
                        hurl = hurl.substring(0,hurl.lastIndexOf("/"));
                    }
                    hurl += "/"+url.replace("../","");
                }else{
                    hurl = phref.substring(0,phref.lastIndexOf("/"))+"/"+url;
                }
            }else{
                hurl = url;
            }
            String html = HttpUtil.get(hurl,charset);
            doc = Jsoup.parse(html);
            Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
            for(Element element:imgs){
                String image = element.attributes().get("src");
                int count = ReadOrWriteUtil.searchCount("../",image);
                String imageurl = "";
                if(count>0){
                    imageurl = phref.substring(0,phref.lastIndexOf("/"));
                    for(int i=0;i<count;i++){
                        imageurl = imageurl.substring(0,imageurl.lastIndexOf("/"));
                    }
                    imageurl += "/"+image.replace("../","");
                }else{
                    imageurl = url.substring(0,url.lastIndexOf("/"))+"/"+image;
                }
                ReadOrWriteUtil.download(imageurl,path+"child/"+name+"_"+num+"/"+name+"_"+num+"_"+tnum+"/"+name+"_"+num+"_"+tnum+"_"+fnum+"/"+image.replace("../",""));
                element.attr("src",name+"_"+num+"_"+tnum+"_"+fnum+"/"+image.replace("../",""));
            }
            Elements ahrefs = doc.select("a[href]"); // 具有 href 属性的链接
            String htmlPath = path+"child/"+name+"_"+num+"/"+name+"_"+num+"_"+tnum+"/"+name+"_"+num+"_"+tnum+"_"+fnum;
            String wjPath = name+"_"+num+"_"+tnum+"_"+fnum;
            int fiveNum = 1;
            for(Element element:ahrefs){
                String htmlname = name+"_"+num+"_"+tnum+"_"+fnum+"_"+fiveNum;
                fiveNum++;
                String href = element.attributes().get("href");
                element.attr("href",  name+"_"+num+"_"+tnum+"_"+fnum+"/"+htmlname + ".html");
                GetHtmlContentUtil.getHtmlContent(htmlPath, wjPath, href,phref, htmlname,charset);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),path+"child/"+name+"_"+num+"/"+name+"_"+num+"_"+tnum+"/"+name+"_"+num+"_"+tnum+"_"+fnum+".html",charset);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
