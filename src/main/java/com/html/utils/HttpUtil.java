package com.html.utils;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpMethod;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.http.HttpEntity;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpStatus;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.CookieStore;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.HttpClientUtils;
import org.apache.http.conn.ssl.AllowAllHostnameVerifier;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.cookie.BasicClientCookie;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.http.util.EntityUtils;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import org.apache.commons.httpclient.cookie.CookiePolicy;
import javax.net.ssl.TrustManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.*;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;

/**
 * Created by XieTiansheng on 2018/3/7.
 */

public class HttpUtil {
    public static void main(String[] args) {
        String s = getAddCookie("https://www.isro.gov.in/launchers/sounding-rockets","UTF-8","cf_clearance=6wz8RNywm1DJF.n70Fdgsgy46gj_YIIluU8c_FDcdFs-1649254723-0-150","");
//        Document doc = Jsoup.parse(s);
//        Elements ahrefs = doc.select("a[href]");
        System.out.println(s);
    }


    public static String getProxy(String path,String charset) throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("页面地址："+path);
        //1.生成httpclient，相当于该打开一个浏览器
        CookieStore cookieStore = new BasicCookieStore();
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
        //2.创建get请求，相当于在浏览器地址栏输入 网址
        HttpGet request = new HttpGet(path);
        try {
            request.setHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.99 Safari/537.36");
            //3.执行get请求，相当于在输入地址栏后敲回车键
            response = httpClient.execute(request);

            //4.判断响应状态为200，进行处理
            if(response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                //5.获取响应内容
                HttpEntity httpEntity = response.getEntity();
                String html = EntityUtils.toString(httpEntity,charset);
                return html;
            } else {
                //如果返回状态不是200，比如404（页面不存在）等，根据情况做处理，这里略
                System.out.println("返回状态不是200,是："+response.getStatusLine().getStatusCode());
                System.out.println(EntityUtils.toString(response.getEntity(), charset));
                return null;
            }
        } catch (ClientProtocolException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //6.关闭
            HttpClientUtils.closeQuietly(response);
            HttpClientUtils.closeQuietly(httpClient);
        }
        return null;
    }
    public static String getAddCookie(String path,String charset,String cookie,String agentStr){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("页面地址："+path);
        //1.生成httpclient，相当于该打开一个浏览器
        CookieStore cookieStore = new BasicCookieStore();
        CloseableHttpClient httpClient = HttpClients.custom()
                .setDefaultCookieStore(cookieStore)
                .build();
        CloseableHttpResponse response = null;
        //2.创建get请求，相当于在浏览器地址栏输入 网址
        HttpGet request = new HttpGet(path);
        try {
            request.setHeader("User-Agent", agentStr);
            request.setHeader("cookie",cookie);
            //3.执行get请求，相当于在输入地址栏后敲回车键
            response = httpClient.execute(request);

            //4.判断响应状态为200，进行处理
            if(response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                //5.获取响应内容
                HttpEntity httpEntity = response.getEntity();
                String html = EntityUtils.toString(httpEntity, charset);
                return html;
            } else {
                //如果返回状态不是200，比如404（页面不存在）等，根据情况做处理，这里略
                System.out.println("返回状态不是200,是："+response.getStatusLine().getStatusCode());
                System.out.println(EntityUtils.toString(response.getEntity(), charset));
                return null;
            }
        } catch (ClientProtocolException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //6.关闭
            HttpClientUtils.closeQuietly(response);
            HttpClientUtils.closeQuietly(httpClient);
        }
        return null;
    }

    public static String getAddCookieProxy(String path,String charset,String cookie,String agentStr) throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("页面地址："+path);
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
        //2.创建get请求，相当于在浏览器地址栏输入 网址
        HttpGet request = new HttpGet(path);
        try {
            request.setHeader("User-Agent", agentStr);
            request.setHeader("cookie",cookie);
            //3.执行get请求，相当于在输入地址栏后敲回车键
            response = httpClient.execute(request);

            //4.判断响应状态为200，进行处理
            if(response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                //5.获取响应内容
                HttpEntity httpEntity = response.getEntity();
                String html = EntityUtils.toString(httpEntity, charset);
                return html;
            } else {
                //如果返回状态不是200，比如404（页面不存在）等，根据情况做处理，这里略
                System.out.println("返回状态不是200,是："+response.getStatusLine().getStatusCode());
                System.out.println(EntityUtils.toString(response.getEntity(), charset));
                return null;
            }
        } catch (ClientProtocolException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //6.关闭
            HttpClientUtils.closeQuietly(response);
            HttpClientUtils.closeQuietly(httpClient);
        }
        return null;
    }

    public static String postAddCookie(String path,String charset,String cookie,String agentStr){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("页面地址："+path);
        //1.生成httpclient，相当于该打开一个浏览器
        CookieStore cookieStore = new BasicCookieStore();
        CloseableHttpClient httpClient = HttpClients.custom()
                .setDefaultCookieStore(cookieStore)
                .build();
        CloseableHttpResponse response = null;
        //2.创建get请求，相当于在浏览器地址栏输入 网址
        HttpPost request = new HttpPost(path);
        try {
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
                String html = EntityUtils.toString(httpEntity, charset);
                return html;
            } else {
                //如果返回状态不是200，比如404（页面不存在）等，根据情况做处理，这里略
                System.out.println("返回状态不是200,是："+response.getStatusLine().getStatusCode());
                System.out.println(EntityUtils.toString(response.getEntity(), charset));
                return null;
            }
        } catch (ClientProtocolException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //6.关闭
            HttpClientUtils.closeQuietly(response);
            HttpClientUtils.closeQuietly(httpClient);
        }
        return null;
    }

    public static String get(String path,String charset){
        System.out.println("页面地址："+path);
        //1.生成httpclient，相当于该打开一个浏览器
        CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;
        //2.创建get请求，相当于在浏览器地址栏输入 网址
        HttpGet request = new HttpGet(path);
        try {
            //3.执行get请求，相当于在输入地址栏后敲回车键
            response = httpClient.execute(request);

            //4.判断响应状态为200，进行处理
            if(response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                //5.获取响应内容
                HttpEntity httpEntity = response.getEntity();
                String html = EntityUtils.toString(httpEntity, charset);
                return html;
            } else {
                //如果返回状态不是200，比如404（页面不存在）等，根据情况做处理，这里略
                System.out.println("返回状态不是200,是："+response.getStatusLine().getStatusCode());
                System.out.println(EntityUtils.toString(response.getEntity(), charset));
                return null;
            }
        } catch (ClientProtocolException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            //6.关闭
            HttpClientUtils.closeQuietly(response);
            HttpClientUtils.closeQuietly(httpClient);
        }
        return null;
    }

    /**
     * 返回一个网站的源代码,需要传入一个网站的网址
     * @param webUrl
     * @return
     */
    public static String getWebContent(String webUrl) {
        URL url;
        HttpURLConnection conn;
        InputStream stream;
        StringBuffer text = new StringBuffer();
        String temp = "";
        try {
            url = new URL(webUrl);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty("User-Agent","Mozilla/4.0 (compatible; MSIE 7.0; Windows NT 5.1; GTB5; .NET CLR 2.0.50727; CIBA)");
//            conn.setRequestProperty("User-Agent", "Mozilla/4.0 (compatible; MSIE 5.0; Windows NT; DigExt)");
//            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/61.0.3163.100 Safari/537.36)");
            conn.connect();
            stream = conn.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
            while ((temp = reader.readLine()) != null) {
                text.append(temp + "/n");
            }
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return text.toString();
    }

}
