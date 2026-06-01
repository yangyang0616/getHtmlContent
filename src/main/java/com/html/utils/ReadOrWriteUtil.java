package com.html.utils;

import com.sun.org.slf4j.internal.Logger;
import com.sun.org.slf4j.internal.LoggerFactory;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpStatus;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.CookieStore;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.utils.HttpClientUtils;
import org.apache.http.conn.ssl.AllowAllHostnameVerifier;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.http.util.EntityUtils;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ReadOrWriteUtil {
    private static final Logger logger = LoggerFactory.getLogger(ReadOrWriteUtil.class);
    public static void main(String[] args) {
        download403("https://spaceflightnow.com/wp-content/uploads/2022/04/ax1crewceit.jpg","D://html/spaceflightnow.com/spaceflightnow/1/1/ax1crewceit.jpg",null);
    }
    /**
     * 读取文件
     * @param file	文件类
     * @return	文件内容
     */
    public static String readTxtFile(File file) throws FileNotFoundException {
        String result = "";		//读取結果
        String thisLine = "";	//每次读取的行
        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            try {
                while((thisLine=reader.readLine())!=null){
                    result += thisLine+"\n";
                }
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * 写入内容
     * @param saveHtmlFile	文件类
     * @param content	要写入的文本
     */
    public static void writeTxtFile(String content,String saveHtmlFile,String charset){
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(saveHtmlFile), charset));
            bufferedWriter.write(content);
            /*
             * * 刷新该流的缓冲。 关键的一行代码。如果没有加这行代码。数据只是保存在缓冲区中。没有写进文件。 加了这行才能将数据写入目的地。
             * *
             */
            bufferedWriter.flush();
            bufferedWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //链接url下载
    public static void download(String downloadUrl,String path) {
        System.out.println("下载地址："+downloadUrl);
        URL url = null;
        try {
            url = new URL(downloadUrl);
            DataInputStream dataInputStream = new DataInputStream(url.openStream());

            mkdirPath(path.substring(0,path.lastIndexOf("/")));

            FileOutputStream fileOutputStream = new FileOutputStream(new File(path));
            ByteArrayOutputStream output = new ByteArrayOutputStream();

            byte[] buffer = new byte[1024];
            int length;

            while ((length = dataInputStream.read(buffer)) > 0) {
                output.write(buffer, 0, length);
            }
//            BASE64Encoder encoder = new BASE64Encoder();
//            String encode = encoder.encode(buffer);//返回Base64编码过的字节数组字符串
            fileOutputStream.write(output.toByteArray());
            dataInputStream.close();
            fileOutputStream.close();
        }  catch (Exception e) {
            logger.error("download异常：",e);
        }
    }

    //链接url下载
    public static void downloadProxy(String downloadUrl,String path,String houzhui,String cookie,String agentStr) throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException {
        if(downloadUrl.equals("https://spaceflightnow.com/xmlrpc.php")
                || downloadUrl.equals("https://spaceflightnow.com/wp-json/")
                || downloadUrl.equals("https://spaceflightnow.com/wp-json/wp/v2/categories/4")
                || downloadUrl.equals("https://spaceflightnow.com/xmlrpc.php?rsd")
                || downloadUrl.equals("https://login.wikimedia.org")
                || downloadUrl.equals("https://meta.wikimedia.org")
                || downloadUrl.equals("https://upload.wikimedia.org")
                || downloadUrl.equals("https://platform.twitter.com/widgets.js")
                || downloadUrl.equals("https://ww.wiki.fallingwaterdesignbuild.com/wiki/Special:CentralAutoLogin/start?type=1x1")
                || downloadUrl.equals("https://www.img.xz95.top/w/load.php?lang=zh&modules=site.styles&only=styles&skin=vector")
                || downloadUrl.equals("https://www.img.xz95.top/w/load.php?lang=zh&modules=startup&only=scripts&raw=1&skin=vector")
                || downloadUrl.equals("https://up.wjbk.site/w/index.php?title=MediaWiki:Filepage.css&action=raw&ctype=text/css")
                || downloadUrl.equals("https://up.wjbk.site/wiki/File:Ambox_spelling.svg")
                || downloadUrl.equals("https://www.img.xz95.top/w/load.php?lang=zh&modules=ext.gadget.large-font&only=styles&skin=vector")
                || downloadUrl.equals("https://www.img.xz95.top/w/load.php?lang=zh&modules=ext.uls.interlanguage%7Cext.visualEditor.desktopArticleTarget.noscript%7Cext.wikimediaBadges%7Cskins.vector.styles.legacy%7Cwikibase.client.init&only=styles&skin=vector")
        ){
            return;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println(sdf.format(new Date())+"下载地址："+downloadUrl);
        //1.生成httpclient，相当于该打开一个浏览器
        HttpHost proxy = new HttpHost("127.0.0.1",1080);
        CloseableHttpClient httpClient = HttpClients.custom()
                .setProxy(proxy)
                .setHostnameVerifier(new AllowAllHostnameVerifier())
                .setSslcontext(new SSLContextBuilder().loadTrustMaterial(null, new TrustStrategy()
                {
                    public boolean isTrusted(X509Certificate[] arg0, String arg1) throws CertificateException
                    {
                        return true;
                    }
                }).build()).build();
        CloseableHttpResponse response = null;
        InputStream stream;
        try {
            //2.创建get请求，相当于在浏览器地址栏输入 网址
            HttpGet request = new HttpGet(downloadUrl);
            request.setHeader("User-Agent", agentStr);
            request.setHeader("cookie",cookie);
            //3.执行get请求，相当于在输入地址栏后敲回车键
            response = httpClient.execute(request);

            //4.判断响应状态为200，进行处理
            if(response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                //5.获取响应内容
                HttpEntity httpEntity = response.getEntity();
                stream = httpEntity.getContent();
                mkdirPath(path.substring(0,path.lastIndexOf("/")));

                if(houzhui != null){
                    path = path+houzhui;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(new File(path));
                ByteArrayOutputStream output = new ByteArrayOutputStream();

                byte[] buffer = new byte[1024];
                int length;

                while ((length = stream.read(buffer)) > 0) {
                    output.write(buffer, 0, length);
                }
                fileOutputStream.write(output.toByteArray());
                stream.close();
                fileOutputStream.close();
            } else {
                //如果返回状态不是200，比如404（页面不存在）等，根据情况做处理，这里略
                System.out.println("返回状态不是200,是："+response.getStatusLine().getStatusCode());
            }
        } catch (Exception e) {
            logger.error("Excetion:",e);
        } finally {
            //6.关闭
            HttpClientUtils.closeQuietly(response);
            HttpClientUtils.closeQuietly(httpClient);
        }
    }

    //链接url下载
    public static void download403(String downloadUrl,String path,String houzhui,String cookie,String agentStr) {
        if(downloadUrl.equals("https://spaceflightnow.com/xmlrpc.php")
                || downloadUrl.equals("https://spaceflightnow.com/wp-json/")
                || downloadUrl.equals("https://spaceflightnow.com/wp-json/wp/v2/categories/4")
                || downloadUrl.equals("https://spaceflightnow.com/xmlrpc.php?rsd")
                || downloadUrl.equals("https://login.wikimedia.org")
                || downloadUrl.equals("https://meta.wikimedia.org")
                || downloadUrl.equals("https://upload.wikimedia.org")
                || downloadUrl.equals("https://platform.twitter.com/widgets.js")
                || downloadUrl.equals("https://ww.wiki.fallingwaterdesignbuild.com/wiki/Special:CentralAutoLogin/start?type=1x1")
                || downloadUrl.equals("https://www.img.xz95.top/w/load.php?lang=zh&modules=site.styles&only=styles&skin=vector")
                || downloadUrl.equals("https://www.img.xz95.top/w/load.php?lang=zh&modules=startup&only=scripts&raw=1&skin=vector")
                || downloadUrl.equals("https://up.wjbk.site/w/index.php?title=MediaWiki:Filepage.css&action=raw&ctype=text/css")
                || downloadUrl.equals("https://up.wjbk.site/wiki/File:Ambox_spelling.svg")
                || downloadUrl.equals("https://www.img.xz95.top/w/load.php?lang=zh&modules=ext.gadget.large-font&only=styles&skin=vector")
                || downloadUrl.equals("https://www.img.xz95.top/w/load.php?lang=zh&modules=ext.uls.interlanguage%7Cext.visualEditor.desktopArticleTarget.noscript%7Cext.wikimediaBadges%7Cskins.vector.styles.legacy%7Cwikibase.client.init&only=styles&skin=vector")
        ){
            return;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println(sdf.format(new Date())+"下载地址："+downloadUrl);
        //1.生成httpclient，相当于该打开一个浏览器
        CookieStore cookieStore = new BasicCookieStore();
        CloseableHttpClient httpClient = HttpClients.custom()
                .setDefaultCookieStore(cookieStore)
                .build();
        CloseableHttpResponse response = null;
        InputStream stream;
        try {
            //2.创建get请求，相当于在浏览器地址栏输入 网址
            HttpGet request = new HttpGet(downloadUrl);
//            BasicClientCookie cookie = new BasicClientCookie("cf_clearance", ".VvNo3OvHqLX.7mx8SndKJvXYCRybNPw7EkDG_T8w7w-1649234935-0-150");
//            cookie.setVersion(0);
//            cookie.setExpiryDate(sdf.parse("2023-01-01 00:00:00"));
//            cookie.setDomain(".isro.gov.in");   //设置范围
//            cookie.setPath("/");
//            cookieStore.addCookie(cookie);
//            BasicClientCookie cookie2 = new BasicClientCookie("jreject-close", "true");
//            cookie2.setVersion(0);
//            cookie2.setExpiryDate(sdf.parse("2023-01-01 00:00:00"));
//            cookie2.setDomain("www.isro.gov.in");   //设置范围
//            cookie2.setPath("/");
//            cookieStore.addCookie(cookie2);
//            BasicClientCookie cookie3 = new BasicClientCookie("cf_chl_2", "f85fa7e030e8cc1");
//            cookie3.setVersion(0);
//            cookie3.setExpiryDate(sdf.parse("2023-01-01 00:00:00"));
//            cookie3.setDomain("www.isro.gov.in");   //设置范围
//            cookie3.setPath("/");
//            cookieStore.addCookie(cookie2);
            request.setHeader("User-Agent", agentStr);
            request.setHeader("cookie",cookie);
            //3.执行get请求，相当于在输入地址栏后敲回车键
            response = httpClient.execute(request);

            //4.判断响应状态为200，进行处理
            if(response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                //5.获取响应内容
                HttpEntity httpEntity = response.getEntity();
                stream = httpEntity.getContent();
                mkdirPath(path.substring(0,path.lastIndexOf("/")));

                if(houzhui != null){
                    path = path+houzhui;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(new File(path));
                ByteArrayOutputStream output = new ByteArrayOutputStream();

                byte[] buffer = new byte[1024];
                int length;

                while ((length = stream.read(buffer)) > 0) {
                    output.write(buffer, 0, length);
                }
//            BASE64Encoder encoder = new BASE64Encoder();
//            String encode = encoder.encode(buffer);//返回Base64编码过的字节数组字符串
                fileOutputStream.write(output.toByteArray());
                stream.close();
                fileOutputStream.close();
            } else {
                //如果返回状态不是200，比如404（页面不存在）等，根据情况做处理，这里略
                System.out.println("返回状态不是200,是："+response.getStatusLine().getStatusCode());
            }
        } catch (Exception e) {
            logger.error("Excetion:",e);
        } finally {
            //6.关闭
            HttpClientUtils.closeQuietly(response);
            HttpClientUtils.closeQuietly(httpClient);
        }
    }

    //链接url下载
    public static void download403(String downloadUrl,String path,String houzhui) {
        if(downloadUrl.equals("https://spaceflightnow.com/xmlrpc.php")
                || downloadUrl.equals("https://spaceflightnow.com/wp-json/")
                || downloadUrl.equals("https://spaceflightnow.com/wp-json/wp/v2/categories/4")
                || downloadUrl.equals("https://spaceflightnow.com/xmlrpc.php?rsd")
        ){
            return;
        }
        System.out.println("下载地址："+downloadUrl);
        URL url = null;
        HttpURLConnection conn;
        InputStream stream;
        try {
            url = new URL(downloadUrl);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty("User-Agent","Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.99 Safari/537.36");
            conn.connect();
            stream = conn.getInputStream();

            mkdirPath(path.substring(0,path.lastIndexOf("/")));

            if(houzhui != null){
                path = path+houzhui;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new File(path));
            ByteArrayOutputStream output = new ByteArrayOutputStream();

            byte[] buffer = new byte[1024];
            int length;

            while ((length = stream.read(buffer)) > 0) {
                output.write(buffer, 0, length);
            }
//            BASE64Encoder encoder = new BASE64Encoder();
//            String encode = encoder.encode(buffer);//返回Base64编码过的字节数组字符串
            fileOutputStream.write(output.toByteArray());
            stream.close();
            fileOutputStream.close();
        }  catch (Exception e) {
            logger.error("download403异常：",e);
        }
    }

    //链接url下载
    public static void downloadProxy(String downloadUrl,String path,String houzhui) throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException {
        if(downloadUrl.equals("https://www.nasaspaceflight.com/xmlrpc.php")
                || downloadUrl.equals("https://fonts.gstatic.com")
                || downloadUrl.equals("https://s.gravatar.com")
                || downloadUrl.equals("https://www.google-analytics.com")
                || downloadUrl.equals("https://forum.nasaspaceflight.com//wp-content/themes/soledad-nsf/img/favicon.ico")
                || downloadUrl.equals("https://up.wjbk.site/wiki/File:Ambox_spelling.svg")
                || downloadUrl.equals("https://www.nasaspaceflight.com/wp-content/uploads/2021/08/apple_-_nasaspaceflight_2021-08.gif")
                || downloadUrl.equals("https://groups.tapatalk-cdn.com/static/manifest/manifest.json")
                || downloadUrl.equals("https:android-app://com.quoord.tapatalkpro.activity/tapatalk/forum.nasaspaceflight.com/?location=index&channel=google-indexing")
                || downloadUrl.equals("https://www.img.xz95.top/w/load.php?lang=zh&modules=ext.gadget.large-font&only=styles&skin=vector")
                || downloadUrl.equals("https://www.img.xz95.top/w/load.php?lang=zh&modules=ext.uls.interlanguage%7Cext.visualEditor.desktopArticleTarget.noscript%7Cext.wikimediaBadges%7Cskins.vector.styles.legacy%7Cwikibase.client.init&only=styles&skin=vector")
                || downloadUrl.equals("https://login.wikimedia.org")
                || downloadUrl.equals("https://meta.wikimedia.org")
                || downloadUrl.equals("https://upload.wikimedia.org")
                || downloadUrl.equals("https://platform.twitter.com/widgets.js")
                || downloadUrl.equals("https://ww.wiki.fallingwaterdesignbuild.com/wiki/Special:CentralAutoLogin/start?type=1x1")
                || downloadUrl.equals("https://www.img.xz95.top/w/load.php?lang=zh&modules=site.styles&only=styles&skin=vector")
                || downloadUrl.equals("https://www.img.xz95.top/w/load.php?lang=zh&modules=startup&only=scripts&raw=1&skin=vector")
                || downloadUrl.equals("https://up.wjbk.site/w/index.php?title=MediaWiki:Filepage.css&action=raw&ctype=text/css")
        ){
            return;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println(sdf.format(new Date())+"下载地址："+downloadUrl);
        //1.生成httpclient，相当于该打开一个浏览器
        HttpHost proxy = new HttpHost("127.0.0.1",1080);
        CloseableHttpClient httpClient = HttpClients.custom()
                .setProxy(proxy)
                .setHostnameVerifier(new AllowAllHostnameVerifier())
                .setSslcontext(new SSLContextBuilder().loadTrustMaterial(null, new TrustStrategy()
                {
                    public boolean isTrusted(X509Certificate[] arg0, String arg1) throws CertificateException
                    {
                        return true;
                    }
                }).build()).build();
        CloseableHttpResponse response = null;
        InputStream stream;
        try {
            //2.创建get请求，相当于在浏览器地址栏输入 网址
            HttpGet request = new HttpGet(downloadUrl);
            request.setHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.99 Safari/537.36");
            //3.执行get请求，相当于在输入地址栏后敲回车键
            response = httpClient.execute(request);

            //4.判断响应状态为200，进行处理
            if(response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                //5.获取响应内容
                HttpEntity httpEntity = response.getEntity();
                stream = httpEntity.getContent();
                mkdirPath(path.substring(0,path.lastIndexOf("/")));

                if(houzhui != null){
                    path = path+houzhui;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(new File(path));
                ByteArrayOutputStream output = new ByteArrayOutputStream();

                byte[] buffer = new byte[1024];
                int length;

                while ((length = stream.read(buffer)) > 0) {
                    output.write(buffer, 0, length);
                }
                fileOutputStream.write(output.toByteArray());
                stream.close();
                fileOutputStream.close();
            } else {
                //如果返回状态不是200，比如404（页面不存在）等，根据情况做处理，这里略
                System.out.println("返回状态不是200,是："+response.getStatusLine().getStatusCode());
            }
        } catch (Exception e) {
            logger.error("Excetion:",e);
        } finally {
            //6.关闭
            HttpClientUtils.closeQuietly(response);
            HttpClientUtils.closeQuietly(httpClient);
        }
    }

    public static void mkdirPath(String path){
        File file = new File(path);
        if(!file.exists()){
            file.mkdirs();
        }
    }

    // 定义searchCount方法，来返回字符串出现的个数
    public static int searchCount(String shortStr, String longStr) {
        // 定义一个count来存放字符串出现的次数
        int count = 0;
        // 调用String类的indexOf(String str)方法，返回第一个相同字符串出现的下标
        while (longStr.indexOf(shortStr) != -1) {
            // 如果存在相同字符串则次数加1
            count++;
            // 调用String类的substring(int beginIndex)方法，获得第一个相同字符出现后的字符串
            longStr = longStr.substring(longStr.indexOf(shortStr)
                    + shortStr.length());

        }
        // 返回次数
        return count;
    }
}
