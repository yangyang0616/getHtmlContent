package com.html;

import com.html.utils.HttpUtil;
import com.html.utils.ReadOrWriteUtil;
import com.sun.org.slf4j.internal.Logger;
import com.sun.org.slf4j.internal.LoggerFactory;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

public class TxtDownload {
    private static final Logger logger = LoggerFactory.getLogger(TxtDownload.class);
    public static String agentStr = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.99 Safari/537.36";
    public static String cookie = "";
    public static void main(String[] args) {
        getTxtContent("F://txt/","http://www.01bz8888.xyz/13/13373/","gbk");
    }
    public static void getTxtContent(String gpath,String gurl,String charset){
        StringBuffer content = new StringBuffer();
        for(int i=283570;i<=283570;i++) {
            String getHtmlUrl = gurl+i;
            for(int j=1;j<=10000;j++){
                String getHtmlUrl2 = getHtmlUrl+"_"+j+".html";
                Document doc = null;
                try {
                    String html = null;
                    if(j>2){
                        html = HttpUtil.postAddCookie(getHtmlUrl2, charset,cookie,agentStr);
                    }else {
                        html = HttpUtil.getAddCookie(getHtmlUrl2, charset,cookie,agentStr);
                    }
                    if(html == null){
                        break;
                    }
                    doc = Jsoup.parse(html);
                    if(j==1){
                        Elements div = doc.select("div#chapterinfo");
                        String text = div.html();
                        if(text == null || text.equals("")){
                            break;
                        }
                        content.append(text.replace("&nbsp;","").replace("<br>",""));
                    }else if(j==2){
//                        Elements div = doc.select("div#neirong");
//                        String text = div.html();
//                        if(text == null || text.equals("")){
//                            break;
//                        }
//                        Elements img = doc.select("div#ad").select("img");
//                        Elements imgsrc = doc.select("div#ad").select("img[src]");
//                        content.append(text.replace("&nbsp;","").replace("<br>",""));
                    }else{

                    }
                }catch (Exception e){
                    logger.error("获取页面异常：",e);
                }
            }
        }
        ReadOrWriteUtil.writeTxtFile(content.toString(), gpath + "/混在豪门泡妞的日子.txt", charset);
    }
}
