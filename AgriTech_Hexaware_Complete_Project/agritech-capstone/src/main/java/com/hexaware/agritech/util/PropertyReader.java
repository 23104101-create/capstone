package com.hexaware.agritech.util;
import java.io.*; import java.util.Properties;
public final class PropertyReader {
 private static final Properties PROPS=new Properties();
 static { try(InputStream in=PropertyReader.class.getClassLoader().getResourceAsStream("db.properties")) { if(in==null) throw new IllegalStateException("db.properties not found in src/main/resources"); PROPS.load(in); } catch(IOException e){ throw new ExceptionInInitializerError(e); } }
 private PropertyReader(){}
 public static String get(String key){ return PROPS.getProperty(key); }
 public static String jdbcUrl(){ return "jdbc:mysql://"+get("db.host")+":"+get("db.port")+"/"+get("db.name")+"?useSSL=false&serverTimezone=UTC"; }
}
