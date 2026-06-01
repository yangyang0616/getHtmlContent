package com.html;

import com.alibaba.fastjson.JSONArray;
import com.google.gson.Gson;
import com.html.entity.HtmlVO;
import com.html.utils.HttpUtil;
import com.html.utils.ReadOrWriteUtil;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.List;

public class IsroHtmlMain {
    public static List<String> notList = new ArrayList();
    public static List<HtmlVO> threeList = new ArrayList();
    public static Gson gson = new Gson();
    public static String agentStr = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/100.0.4896.60 Safari/537.36";
    public static String cookie = "jreject-close=true; cf_clearance=klYfGTTxDpx7rMRbRR3ztdKJc3v9UOrzTUD7KQPdz90-1649392679-0-150";
    public static void main(String[] args) {
        notList.add("https://india.gov.in/");
        notList.add("https://www.isro.gov.in/capacity-building/yuvika-yuva-vigyani-karyakram-young-scientist-programme");
        notList.add("https://www.facebook.com/ISRO");
        notList.add("https://www.twitter.com/isro");
        notList.add("https://www.youtube.com/channel/UCw5hEVOTfz_AfzsNFWyNlNg");
        notList.add("https://www.instagram.com/isro.dos/");
        getOneHtmlUrl("D://html/www.isro.gov.in/","https://www.isro.gov.in/","UTF-8");
//        String content = "[{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/#block-md-megamenu-1\",\"charset\":\"UTF-8\",\"htmlname\":\"1.html\",\"num\":1,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/#\",\"charset\":\"UTF-8\",\"htmlname\":\"2.html\",\"num\":2,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/#\",\"charset\":\"UTF-8\",\"htmlname\":\"3.html\",\"num\":3,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/#\",\"charset\":\"UTF-8\",\"htmlname\":\"4.html\",\"num\":4,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/\",\"charset\":\"UTF-8\",\"htmlname\":\"5.html\",\"num\":5,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/\",\"charset\":\"UTF-8\",\"htmlname\":\"6.html\",\"num\":6,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/\",\"charset\":\"UTF-8\",\"htmlname\":\"7.html\",\"num\":7,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/\",\"charset\":\"UTF-8\",\"htmlname\":\"8.html\",\"num\":8,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/sites/default/files/nrsc_controller_advt_1.pdf\",\"charset\":\"UTF-8\",\"htmlname\":\"9nrsc_controller_advt_1.pdf\",\"num\":9,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/hi/%E0%A4%AA%E0%A5%8D%E0%A4%B0%E0%A4%AE%E0%A5%8B%E0%A4%9A%E0%A4%95%E0%A4%AF%E0%A4%BE%E0%A4%A8\",\"charset\":\"UTF-8\",\"htmlname\":\"10.html\",\"num\":10,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/\",\"charset\":\"UTF-8\",\"htmlname\":\"11.html\",\"num\":11,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/slv\",\"charset\":\"UTF-8\",\"htmlname\":\"12.html\",\"num\":12,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/aslv\",\"charset\":\"UTF-8\",\"htmlname\":\"13.html\",\"num\":13,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/pslv\",\"charset\":\"UTF-8\",\"htmlname\":\"14.html\",\"num\":14,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/gslv\",\"charset\":\"UTF-8\",\"htmlname\":\"15.html\",\"num\":15,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/gslv-mk-iii\",\"charset\":\"UTF-8\",\"htmlname\":\"16.html\",\"num\":16,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/sounding-rockets\",\"charset\":\"UTF-8\",\"htmlname\":\"17.html\",\"num\":17,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launcher/rlv-td\",\"charset\":\"UTF-8\",\"htmlname\":\"18.html\",\"num\":18,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launcher/scramjet-engine-td\",\"charset\":\"UTF-8\",\"htmlname\":\"19.html\",\"num\":19,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/pslv\",\"charset\":\"UTF-8\",\"htmlname\":\"20.html\",\"num\":20,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/pslv\",\"charset\":\"UTF-8\",\"htmlname\":\"21.html\",\"num\":21,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/pslv\",\"charset\":\"UTF-8\",\"htmlname\":\"22.html\",\"num\":22,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/gslv\",\"charset\":\"UTF-8\",\"htmlname\":\"23.html\",\"num\":23,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/gslv\",\"charset\":\"UTF-8\",\"htmlname\":\"24.html\",\"num\":24,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/gslv\",\"charset\":\"UTF-8\",\"htmlname\":\"25.html\",\"num\":25,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/sounding-rockets\",\"charset\":\"UTF-8\",\"htmlname\":\"26.html\",\"num\":26,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/sounding-rockets\",\"charset\":\"UTF-8\",\"htmlname\":\"27.html\",\"num\":27,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/sounding-rockets\",\"charset\":\"UTF-8\",\"htmlname\":\"28.html\",\"num\":28,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/slv\",\"charset\":\"UTF-8\",\"htmlname\":\"29.html\",\"num\":29,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/aslv\",\"charset\":\"UTF-8\",\"htmlname\":\"30.html\",\"num\":30,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/sounding-rockets\",\"charset\":\"UTF-8\",\"htmlname\":\"31.html\",\"num\":31,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/slv\",\"charset\":\"UTF-8\",\"htmlname\":\"32.html\",\"num\":32,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/aslv\",\"charset\":\"UTF-8\",\"htmlname\":\"33.html\",\"num\":33,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/pslv\",\"charset\":\"UTF-8\",\"htmlname\":\"34.html\",\"num\":34,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/gslv\",\"charset\":\"UTF-8\",\"htmlname\":\"35.html\",\"num\":35,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launchers/gslv-mk-iii\",\"charset\":\"UTF-8\",\"htmlname\":\"36.html\",\"num\":36,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launcher/rlv-td\",\"charset\":\"UTF-8\",\"htmlname\":\"37.html\",\"num\":37,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/launcher/scramjet-engine-td\",\"charset\":\"UTF-8\",\"htmlname\":\"38.html\",\"num\":38,\"pnum\":0},{\"cookie\":\"cf_clearance\\u003dvWdT4D5a3NIrC_ObX32mbkHimbS8tVaC_SsZsLaLUas-1649259501-0-150\",\"gpath\":\"D://html/www.isro.gov.in/\",\"gurl\":\"https://www.isro.gov.in/\",\"href\":\"https://www.isro.gov.in/update/20-feb-2020/public-notice\",\"charset\":\"UTF-8\",\"htmlname\":\"39.html\",\"num\":39,\"pnum\":0}]";
//        JSONArray array = JSONArray.parseArray(content);
//        for(int i=0;i<array.size();i++){
//            String str = array.getString(i);
//            HtmlVO vo = gson.fromJson(str,HtmlVO.class);
//            getChildHtml(cookie,vo.getGpath(),vo.getGurl(), vo.getHref(), vo.getCharset(), vo.getNum(),vo.getHtmlname());
//        }
    }

    public static void getOneHtmlUrl(String gpath,String gurl,String charset){
        //网站header中的cookie
        Document doc = null;
        try {
            String html = HttpUtil.getAddCookie("https://www.isro.gov.in/launchers", charset, cookie, agentStr);
            doc = Jsoup.parse(html);
            Elements ahrefs = doc.select("a[href]"); // 具有 href 属性的链接
            int num = 0;
            List<HtmlVO> htmllist = new ArrayList<>();
            for (Element element : ahrefs) {
                String href = element.attributes().get("href");
                if(notList.contains(href)){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/#block-md-megamenu-1")||
                        href.equals("https://www.isro.gov.in/#")||
                        href.equals("#")||
                        href.equals("/")||
                        href.equals("#block-md-megamenu-1")||
                        href.equals("https://www.isro.gov.in/")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/missions-0")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/spacecraft")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/launchers") || href.equals("/launchers")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/applications")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/media")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/about-isro")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/request-transponder-capacity")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/chandrayaan2-home-0")){
                    continue;
                }
                if(href.equals("/sitemap")){
                    continue;
                }
                if(href.equals("/about-isro/isros-timeline-1960s-to-today")){
                    continue;
                }
                if(href.equals("/node/290")){
                    continue;
                }
                if(href.equals("/node/146")){
                    continue;
                }
                if(href.equals("/careers-new")){
                    continue;
                }
                if(href.equals("/feed-back")){
                    continue;
                }
                if(href.equals("/contact-us-1")){
                    continue;
                }
                if(href.equals("/help")){
                    continue;
                }
                if(href.equals("/node/148")){
                    continue;
                }
                if(href.equals("/privacy-policy")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/sites/default/files/cqw_isrowebsite_www_isro_gov_in.pdf")){
                    continue;
                }
                num++;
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
                }else {
                    htmlname = num+".html";
                }
                HtmlVO vo = new HtmlVO();
                vo.setCharset(charset);
                vo.setCookie(cookie);
                vo.setGpath(gpath);
                vo.setGurl(gurl);
                vo.setHref(href);
                vo.setHtmlname(htmlname);
                vo.setNum(num);
                htmllist.add(vo);
            }
            System.out.println("2级页面数量："+htmllist.size());
            for(HtmlVO vo : htmllist){
                if(vo.getNum()!=17){
                    continue;
                }
                getChildHtmlUrl(cookie,gpath,gurl, vo.getHref(), charset, vo.getNum(),vo.getHtmlname());
                System.out.println(vo.getHtmlname()+"的子页面完成下载："+vo.getHref());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void getChildHtmlUrl(String cookie,String gpath,String gurl,String url,String charset,int num,String htmlname){
        if(url.contains("www.isro.jp")){
            gurl = "https://www.isro.jp/";
        }else if(url.contains("fanfun.isro.jp")){
            gurl = "https://fanfun.isro.jp/";
        }
        Document doc = null;
        try {
            System.out.println(gpath + "isro/," + url);
            ReadOrWriteUtil.mkdirPath(gpath + "isro/");
            String html = HttpUtil.getAddCookie(url, charset, cookie, agentStr);
            doc = Jsoup.parse(html);
            Elements ahrefs = doc.select("a[href]"); // 具有 href 属性的链接
            int hnum = 0;
            System.out.println("a[href]数量："+ahrefs.size());
            List<HtmlVO> htmllist = new ArrayList<>();
            for (Element element : ahrefs) {
                String href = element.attributes().get("href");
                if(notList.contains(href)){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/#block-md-megamenu-1") ||
                        href.equals("https://www.isro.gov.in/#")||
                        href.equals("#")||
                        href.equals("/")||
                        href.equals("#block-md-megamenu-1")||
                        href.equals("https://www.isro.gov.in/")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/missions-0")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/spacecraft")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/launchers") || href.equals("/launchers")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/applications")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/media")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/about-isro")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/request-transponder-capacity")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/chandrayaan2-home-0")){
                    continue;
                }
                if(href.equals("/sitemap")){
                    continue;
                }
                if(href.equals("/about-isro/isros-timeline-1960s-to-today")){
                    continue;
                }
                if(href.equals("/node/290")){
                    continue;
                }
                if(href.equals("/node/146")){
                    continue;
                }
                if(href.equals("/careers-new")){
                    continue;
                }
                if(href.equals("/feed-back")){
                    continue;
                }
                if(href.equals("/contact-us-1")){
                    continue;
                }
                if(href.equals("/help")){
                    continue;
                }
                if(href.equals("/node/148")){
                    continue;
                }
                if(href.equals("/privacy-policy")){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/sites/default/files/cqw_isrowebsite_www_isro_gov_in.pdf")){
                    continue;
                }
                hnum++;
                if(!href.contains("http")){
                    if(href.substring(0,1).equals("/")){
                        href = gurl+href.substring(1);
                    }else {
                        href = gurl + href;
                    }
                }
                String chtmlname = "";
                if( href.substring(href.lastIndexOf("/")).split("\\.").length>1){
                    chtmlname = hnum +href.substring(href.lastIndexOf("/")).replace("/","");
                }else {
                    chtmlname = hnum+".html";
                }
                HtmlVO vo = new HtmlVO();
                vo.setCharset(charset);
                vo.setCookie(cookie);
                vo.setGpath(gpath);
                vo.setGurl(gurl);
                vo.setHref(href);
                vo.setHtmlname(chtmlname);
                vo.setNum(hnum);
                vo.setPnum(num);
                htmllist.add(vo);
            }
//            System.out.println("22===============================================================22");
//            for(HtmlVO vo : htmllist){
//                System.out.println(gson.toJson(vo));
//            }
//            System.out.println("22===============================================================22");
            System.out.println(htmlname+"的3级页面数量："+htmllist.size());
            for(HtmlVO vo :htmllist){
                if(vo.getPnum() <= 17 && vo.getNum()<1){
                    continue;
                }
                getChildThreeHtml(cookie,gpath,gurl, vo.getHref(), charset, vo.getNum(),vo.getPnum(),vo.getHtmlname());
                System.out.println(htmlname+"的3级页面"+vo.getHtmlname()+"完成下载！"+vo.getHref());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void getOneHtml(String gpath,String gurl,String charset){
        //网站header中的cookie
        Document doc = null;
        try {
            String html = HttpUtil.getAddCookie("https://www.isro.gov.in/launchers",charset,cookie,agentStr);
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
                ReadOrWriteUtil.download403(image, gpath + "isro"+image.substring(image.lastIndexOf("/")),null,cookie,agentStr);
                element.attr("src", "isro" + image.substring(image.lastIndexOf("/")));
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
                ReadOrWriteUtil.download403(link, gpath + "isro/link"+lnum+"."+houzhui,null,cookie,agentStr);
                element.attr("href", "isro/link" +lnum+"."+houzhui);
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
                ReadOrWriteUtil.download403(script, gpath + "isro/script"+snum+"."+houzhui,null,cookie,agentStr);
                element.attr("src", "isro/script" + snum+"."+houzhui);
            }
            Elements ahrefs = doc.select("a[href]"); // 具有 href 属性的链接
            int num = 0;
            System.out.println("a[href]数量："+ahrefs.size());
            List<HtmlVO> htmllist = new ArrayList<>();
            for (Element element : ahrefs) {
                String href = element.attributes().get("href");
                if(notList.contains(href)){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/#block-md-megamenu-1")||
                        href.equals("https://www.isro.gov.in/#")||
                        href.equals("#")||
                        href.equals("/")||
                        href.equals("#block-md-megamenu-1")||
                        href.equals("https://www.isro.gov.in/")){
                    element.attr("href", "ISRO - Government of India.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/missions-0")){
                    element.attr("href", "commonpages/Missions - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/spacecraft")){
                    element.attr("href", "commonpages/Spacecraft - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/launchers") || href.equals("/launchers")){
                    element.attr("href", "isro.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/applications")){
                    element.attr("href", "commonpages/Applications - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/media")){
                    element.attr("href", "commonpages/Media - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/about-isro")){
                    element.attr("href", "commonpages/About ISRO - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/request-transponder-capacity")){
                    element.attr("href", "commonpages/Request transponder capacity - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/chandrayaan2-home-0")){
                    element.attr("href", "commonpages/Chandrayaan2 Home - ISRO.html");
                    continue;
                }
                if(href.equals("/sitemap")){
                    element.attr("href", "commonpages/Site map - ISRO.html");
                    continue;
                }
                if(href.equals("/about-isro/isros-timeline-1960s-to-today")){
                    element.attr("href", "commonpages/ISRO's Timeline from 1960s to Today - ISRO.html");
                    continue;
                }
                if(href.equals("/node/290")){
                    element.attr("href", "commonpages/Frequently Asked Questions - ISRO.html");
                    continue;
                }
                if(href.equals("/node/146")){
                    element.attr("href", "commonpages/Disclaimer - ISRO.html");
                    continue;
                }
                if(href.equals("/careers-new")){
                    element.attr("href", "commonpages/careers new - ISRO.html");
                    continue;
                }
                if(href.equals("/feed-back")){
                    element.attr("href", "commonpages/Feed back - ISRO.html");
                    continue;
                }
                if(href.equals("/contact-us-1")){
                    element.attr("href", "commonpages/Contact Us - ISRO.html");
                    continue;
                }
                if(href.equals("/help")){
                    element.attr("href", "commonpages/Help - ISRO.html");
                    continue;
                }
                if(href.equals("/node/148")){
                    element.attr("href", "commonpages/Terms of Use - ISRO.html");
                    continue;
                }
                if(href.equals("/privacy-policy")){
                    element.attr("href", "commonpages/Privacy Policy - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/sites/default/files/cqw_isrowebsite_www_isro_gov_in.pdf")){
                    element.attr("href", "commonpages/cqw_isrowebsite_www_isro_gov_in.pdf");
                    continue;
                }
                num++;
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
                    element.attr("href", "isro/" +num + href.substring(href.lastIndexOf("/")).replace("/",""));
                }else {
                    htmlname = num+".html";
                    element.attr("href", "isro/" +  num + ".html");
                }
                HtmlVO vo = new HtmlVO();
                vo.setCharset(charset);
                vo.setCookie(cookie);
                vo.setGpath(gpath);
                vo.setGurl(gurl);
                vo.setHref(href);
                vo.setHtmlname(htmlname);
                vo.setNum(num);
                htmllist.add(vo);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(), gpath+ "isro.html", charset);
            for(HtmlVO vo : htmllist){
                if(vo.getNum()>27){
                    getChildHtml(cookie,gpath,gurl, vo.getHref(), charset, vo.getNum(),vo.getHtmlname());
                }
            }
            System.out.println("===============================================================");
            for(HtmlVO vo : threeList){
                System.out.println(gson.toJson(vo));
            }
            System.out.println("===============================================================");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getChildHtml(String cookie,String gpath,String gurl,String url,String charset,int num,String htmlname){
        if(url.contains("www.isro.jp")){
            gurl = "https://www.isro.jp/";
        }else if(url.contains("fanfun.isro.jp")){
            gurl = "https://fanfun.isro.jp/";
        }
        Document doc = null;
        try{
            System.out.println(gpath+"isro/,"+url);
            ReadOrWriteUtil.mkdirPath(gpath+"isro/");
            String html = HttpUtil.getAddCookie(url,charset,cookie,agentStr);
            doc = Jsoup.parse(html);
            Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
            int inum = 0;
            for (Element element : imgs) {
                inum++;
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
                }else {
                    imageurl=image;
                }
                String houzhui = "";
                if(imageurl.substring(imageurl.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = imageurl.substring(imageurl.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.download403(imageurl, gpath + "isro/"+num+"/"+inum+houzhui,null,cookie,agentStr);
                element.attr("src", num+"/"+inum+houzhui);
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
                }else {
                    linkurl = link;
                }
                String houzhui = "";
                if(link.substring(link.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = link.substring(link.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.download403(linkurl, gpath + "isro/"+num+"/link"+lnum+"."+houzhui,null,cookie,agentStr);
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
                String houzhui = "";
                if(script.substring(script.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = script.substring(script.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.download403(linkurl, gpath + "isro/"+num+"/script"+snum+"."+houzhui,null,cookie,agentStr);
                element.attr("src", num+"/script"+snum+"."+houzhui);
            }

            Elements ahrefs = doc.select("a[href]"); // 具有 href 属性的链接
            int hnum = 0;
            System.out.println("a[href]数量："+ahrefs.size());
            List<HtmlVO> htmllist = new ArrayList<>();
            for (Element element : ahrefs) {
                String href = element.attributes().get("href");
                if(notList.contains(href)){
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/#block-md-megamenu-1") ||
                        href.equals("https://www.isro.gov.in/#")||
                        href.equals("#")||
                        href.equals("/")||
                        href.equals("#block-md-megamenu-1")||
                        href.equals("https://www.isro.gov.in/")){
                    element.attr("href", "../ISRO - Government of India.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/missions-0")){
                    element.attr("href", "../commonpages/Missions - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/spacecraft")){
                    element.attr("href", "../commonpages/Spacecraft - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/launchers") || href.equals("/launchers")){
                    element.attr("href", "../isro.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/applications")){
                    element.attr("href", "../commonpages/Applications - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/media")){
                    element.attr("href", "../commonpages/Media - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/about-isro")){
                    element.attr("href", "../commonpages/About ISRO - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/request-transponder-capacity")){
                    element.attr("href", "../commonpages/Request transponder capacity - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/chandrayaan2-home-0")){
                    element.attr("href", "../commonpages/Chandrayaan2 Home - ISRO.html");
                    continue;
                }
                if(href.equals("/sitemap")){
                    element.attr("href", "../commonpages/Site map - ISRO.html");
                    continue;
                }
                if(href.equals("/about-isro/isros-timeline-1960s-to-today")){
                    element.attr("href", "../commonpages/ISRO's Timeline from 1960s to Today - ISRO.html");
                    continue;
                }
                if(href.equals("/node/290")){
                    element.attr("href", "../commonpages/Frequently Asked Questions - ISRO.html");
                    continue;
                }
                if(href.equals("/node/146")){
                    element.attr("href", "../commonpages/Disclaimer - ISRO.html");
                    continue;
                }
                if(href.equals("/careers-new")){
                    element.attr("href", "../commonpages/careers new - ISRO.html");
                    continue;
                }
                if(href.equals("/feed-back")){
                    element.attr("href", "../commonpages/Feed back - ISRO.html");
                    continue;
                }
                if(href.equals("/contact-us-1")){
                    element.attr("href", "../commonpages/Contact Us - ISRO.html");
                    continue;
                }
                if(href.equals("/help")){
                    element.attr("href", "../commonpages/Help - ISRO.html");
                    continue;
                }
                if(href.equals("/node/148")){
                    element.attr("href", "../commonpages/Terms of Use - ISRO.html");
                    continue;
                }
                if(href.equals("/privacy-policy")){
                    element.attr("href", "../commonpages/Privacy Policy - ISRO.html");
                    continue;
                }
                if(href.equals("https://www.isro.gov.in/sites/default/files/cqw_isrowebsite_www_isro_gov_in.pdf")){
                    element.attr("href", "../commonpages/cqw_isrowebsite_www_isro_gov_in.pdf");
                    continue;
                }
                hnum++;
                System.out.println("----------==============第"+hnum+"个页面开始============================");
                if(!href.contains("http")){
                    if(href.substring(0,1).equals("/")){
                        href = gurl+href.substring(1);
                    }else {
                        href = gurl + href;
                    }
                }
                String chtmlname = "";
                if( href.substring(href.lastIndexOf("/")).split("\\.").length>1){
                    chtmlname = hnum +href.substring(href.lastIndexOf("/")).replace("/","");
                    element.attr("href", num+"/" +hnum + href.substring(href.lastIndexOf("/")).replace("/",""));
                }else {
                    chtmlname = hnum+".html";
                    element.attr("href", num+"/" +  hnum + ".html");
                }
                HtmlVO vo = new HtmlVO();
                vo.setCharset(charset);
                vo.setCookie(cookie);
                vo.setGpath(gpath);
                vo.setGurl(gurl);
                vo.setHref(href);
                vo.setHtmlname(chtmlname);
                vo.setNum(hnum);
                vo.setPnum(num);
                threeList.add(vo);

            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),gpath + "isro/" +htmlname,charset);
//            System.out.println("22===============================================================22");
//            for(HtmlVO vo : htmllist){
//                System.out.println(gson.toJson(vo));
//            }
//            System.out.println("22===============================================================22");
//            for(HtmlVO vo :htmllist){
//                getChildThreeHtml(cookie,gpath,gurl, vo.getHref(), charset, vo.getNum(),vo.getPnum(),vo.getHtmlname());
//            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void getChildThreeHtml(String cookie,String gpath,String gurl,String url,String charset,int num,int pnum,String htmlname){
        if(url.contains("www.isro.jp")){
            gurl = "https://www.isro.jp/";
        }else if(url.contains("fanfun.isro.jp")){
            gurl = "https://fanfun.isro.jp/";
        }
        Document doc = null;
        try{
            System.out.println(gpath+"isro/,"+url);
            ReadOrWriteUtil.mkdirPath(gpath+"isro/");
            String html = HttpUtil.getAddCookie(url,charset,cookie,agentStr);
            doc = Jsoup.parse(html);
            Elements imgs = doc.select("img[src]");// 所有引用 png 图片的元素
            int inum = 0;
            for (Element element : imgs) {
                inum++;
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
                }else{
                    imageurl=image;
                }
                String houzhui = "";
                if(imageurl.substring(imageurl.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = imageurl.substring(imageurl.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.download403(imageurl, gpath + "isro/"+pnum+"/"+num+"/"+inum+"."+houzhui,null,cookie,agentStr);
                element.attr("src", num+ "/"+inum+"."+houzhui);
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
                }else {
                    linkurl = link;
                }
                String houzhui = "";
                if(link.substring(link.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = link.substring(link.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.download403(linkurl, gpath + "isro/"+pnum+"/"+num+"/link"+lnum+"."+houzhui,null,cookie,agentStr);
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
                String houzhui = "";
                if(script.substring(script.lastIndexOf("/")).split("\\.").length>1) {
                    houzhui = script.substring(script.lastIndexOf("/")).split("\\.")[1];
                    if (houzhui.contains("?")) {
                        houzhui = houzhui.split("\\?")[0];
                    }
                }
                ReadOrWriteUtil.download403(linkurl, gpath + "isro/"+pnum+"/"+num+"/script"+snum+"."+houzhui,null,cookie,agentStr);
                element.attr("src", num+"/script"+snum+"."+houzhui);
            }
            ReadOrWriteUtil.writeTxtFile(doc.html(),gpath + "isro/"+pnum+"/" +htmlname,charset);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
