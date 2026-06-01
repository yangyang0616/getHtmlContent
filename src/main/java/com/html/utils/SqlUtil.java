package com.html.utils;

import com.alibaba.fastjson.JSONObject;
import com.google.gson.Gson;
import com.html.entity.HtmlVO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqlUtil {

//    CREATE TABLE `webinfo`  (
//            `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
//            `url` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '页面url或下载文件的url',
//            `rootpath` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '下载页面或文件存放的根路径',
//            `rooturl` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '爬取网站的根url',
//            `path` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '下载页面或文件存放的路径',
//            `cookie` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '网站的cookie',
//            `charset` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '网页的编码',
//            `name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '网页或文件名称',
//            `path_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '网页或文件目录名称',
//            `parent_path_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '网页或文件父级目录名称',
//            `filetype` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '文件类型（html,image,js,css,pdf,other）',
//    PRIMARY KEY (`id`) USING BTREE
//) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

    public static Gson gson = new Gson();
    public static String url="jdbc:mysql://localhost:3306/htmldata";
    public static String userName="root";
    public static String password="root";
    public static String driver="com.mysql.jdbc.Driver";
    public static Connection getConn() {
        try {
            Class.forName(driver);
            return DriverManager.getConnection(url, userName, password);
        } catch (Exception e) {
            throw new RuntimeException("获取数据库连接失败！", e);
        }
    }

    public void modifyData(String sql){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = getConn();
            pstmt = conn.prepareStatement(sql);
            pstmt.execute();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static List<String> getHtmlList(String sql){
        Connection conn = null;
        PreparedStatement pstmt = null;
        List<String> list = new ArrayList<>();
        try {
            conn = getConn();
            pstmt = conn.prepareStatement(sql);
            pstmt.execute();
            java.sql.ResultSet rs = pstmt.getResultSet();
            while (rs.next()) {
                String data = rs.getString(0);
                list.add(data);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    public static void delHtml(HtmlVO vo){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            String htmlurl = gson.toJson(vo);
            conn = getConn();
            pstmt = conn.prepareStatement("delete from htmldata.htmlurlinfo where htmlurl='"+htmlurl+"'");
            pstmt.execute();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static void addHtml(HtmlVO vo){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            String htmlurl = gson.toJson(vo);
            conn = getConn();
            pstmt = conn.prepareStatement("insert into htmldata.htmlurlinfo values('"+htmlurl+"')");
            pstmt.execute();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static List<HtmlVO> getHtmlList(){
        Connection conn = null;
        PreparedStatement pstmt = null;
        List<HtmlVO> list = new ArrayList<>();
        try {
            conn = getConn();
            pstmt = conn.prepareStatement("select htmlurl from htmldata.htmlurlinfo");
            pstmt.execute();
            java.sql.ResultSet rs = pstmt.getResultSet();
            while (rs.next()) {
                JSONObject json = (JSONObject) JSONObject.parse(rs.getString("htmlurl"));
                HtmlVO vo = gson.fromJson(json.toJSONString(), HtmlVO.class);
                list.add(vo);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    public static void delHtml2(HtmlVO vo){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            String htmlurl = gson.toJson(vo);
            conn = getConn();
            pstmt = conn.prepareStatement("delete from htmldata.htmlurlinfo2 where htmlurl='"+htmlurl+"'");
            pstmt.execute();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static void addHtml2(HtmlVO vo){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            String htmlurl = gson.toJson(vo);
            conn = getConn();
            pstmt = conn.prepareStatement("insert into htmldata.htmlurlinfo2 values('"+htmlurl+"')");
            pstmt.execute();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static List<HtmlVO> getHtmlList2(){
        Connection conn = null;
        PreparedStatement pstmt = null;
        List<HtmlVO> list = new ArrayList<>();
        try {
            conn = getConn();
            pstmt = conn.prepareStatement("select htmlurl from htmldata.htmlurlinfo2");
            pstmt.execute();
            java.sql.ResultSet rs = pstmt.getResultSet();
            while (rs.next()) {
                JSONObject json = (JSONObject) JSONObject.parse(rs.getString("htmlurl"));
                HtmlVO vo = gson.fromJson(json.toJSONString(), HtmlVO.class);
                list.add(vo);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    public static void delHtml3(HtmlVO vo){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            String htmlurl = gson.toJson(vo);
            conn = getConn();
            pstmt = conn.prepareStatement("delete from htmldata.htmlurlinfo3 where htmlurl='"+htmlurl+"'");
            pstmt.execute();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static void addHtml3(HtmlVO vo){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            String htmlurl = gson.toJson(vo);
            conn = getConn();
            pstmt = conn.prepareStatement("insert into htmldata.htmlurlinfo3 values('"+htmlurl+"')");
            pstmt.execute();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static List<HtmlVO> getHtmlList3(){
        Connection conn = null;
        PreparedStatement pstmt = null;
        List<HtmlVO> list = new ArrayList<>();
        try {
            conn = getConn();
            pstmt = conn.prepareStatement("select htmlurl from htmldata.htmlurlinfo3");
            pstmt.execute();
            java.sql.ResultSet rs = pstmt.getResultSet();
            while (rs.next()) {
                JSONObject json = (JSONObject) JSONObject.parse(rs.getString("htmlurl"));
                HtmlVO vo = gson.fromJson(json.toJSONString(), HtmlVO.class);
                list.add(vo);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    public static void addWiki(String url,String path){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = getConn();
            pstmt = conn.prepareStatement("insert into htmldata.wiki values('"+url+"','"+path+"')");
            pstmt.execute();
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static String getWiki(String url){
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = getConn();
            pstmt = conn.prepareStatement("select path from htmldata.wiki where url='"+url+"'");
            pstmt.execute();
            java.sql.ResultSet rs = pstmt.getResultSet();
            while (rs.next()) {
                return rs.getString("path");
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                pstmt.close();
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static String nullToSpace(Object content) {
        if (content == null) {
            content = "";
        }
        return content.toString();
    }
    public static void main(String[] args) {
        HtmlVO vo = new HtmlVO();
        vo.setPnum(1);
        delHtml(vo);
//        addHtml(vo);
//        getHtmlList();
    }
}
