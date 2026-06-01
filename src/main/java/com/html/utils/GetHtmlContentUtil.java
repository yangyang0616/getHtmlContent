package com.html.utils;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class GetHtmlContentUtil {
    public static void getHtmlContent(String path,String wjpath,String url,String prentUrl,String htmlname,String charset){
        Document doc = null;
        try{
            System.out.println(path+","+url);
            ReadOrWriteUtil.mkdirPath(path);
            String hurl = "";
            if(!url.contains("http")){
                int count = ReadOrWriteUtil.searchCount("../",url);
                if(count>0){
                    hurl = prentUrl.substring(0,prentUrl.lastIndexOf("/"));
                    for(int i=0;i<count;i++){
                        hurl = hurl.substring(0,hurl.lastIndexOf("/"));
                    }
                    hurl += "/"+url.replace("../","");
                }else{
                    hurl = prentUrl.substring(0,prentUrl.lastIndexOf("/"))+"/"+url;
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
                    imageurl = prentUrl.substring(0,prentUrl.lastIndexOf("/"));
                    for(int i=0;i<count;i++){
                        imageurl = imageurl.substring(0,imageurl.lastIndexOf("/"));
                    }
                    imageurl += "/"+image.replace("../","");
                }else{
                    imageurl = hurl.substring(0,hurl.lastIndexOf("/"))+"/"+image;
                }
                ReadOrWriteUtil.download(imageurl,path+"/"+image.replace("../",""));
                element.attr("src",image.replace("../",""));
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),path+"/"+htmlname+".html",charset);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
