package com.techforge.jdbc;

import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public final class DBConnection{

    private static final Properties p = new Properties();

    static{
        try(InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")){
            if(in == null) throw new IllegalStateException("db.properties not found");
            p.load(in);
        }catch (Exception e){ throw new ExceptionInInitializerError(e);}
    }

    private DBConnection(){}
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(p.getProperty("db.url"), p.getProperty("db.username"), p.getProperty("db.password"));
    } 
}