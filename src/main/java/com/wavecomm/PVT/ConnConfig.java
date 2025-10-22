/* Decompiler 82ms, total 1190ms, lines 132 */
package com.wavecomm.PVT;

import com.kadme.rest.webtool.tool.annotation.PropertyDefinition;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConnConfig {
   @PropertyDefinition(
      propertyName = "PVT.URL...IN.Properties",
      required = true,
      description = "PVT Connector"
   )
   private static String WHEREOIL_URL;
   private static String WHEREOIL_TOKEN;
   private static String WHEREOIL_USERNAME;
   private static String WHEREOIL_PASSWORD;
   private static String WHEREOIL_URL_SPEVENT;
   private static String OPENWELLS_HOST;
   private static int OPENWELLS_PORT;
   private static String OPENWELLS_VDB;
   private static String OPENWELLS_USERNAME;
   private static String OPENWELLS_PASSWORD;
   private static boolean OPENWELLS_SHOWPLAN;
   private static boolean OPENWELLS_USE_DATASOURCE;

   static void readProperties() throws IOException {
      if (PvtApplication.isDebugFlag()) {
         System.out.println(PvtApplication.getLineNumber() + " connConfig.readProperties");
      }

      new Properties();
      InputStream propertiesStream = ClassLoader.getSystemResourceAsStream("classes/application.properties");
   }

   public static String getWHEREOIL_USERNAME() {
      return WHEREOIL_USERNAME;
   }

   public static void setWHEREOIL_USERNAME(String wHEREOIL_USERNAME) {
      WHEREOIL_USERNAME = wHEREOIL_USERNAME;
   }

   public static void setWHEREOIL_URL_SPEVENT(String wHEREOIL_URL_SPEVENT) {
      WHEREOIL_URL_SPEVENT = wHEREOIL_URL_SPEVENT;
   }

   public static String getWHEREOIL_URL_SPEVENT() {
      return WHEREOIL_URL_SPEVENT;
   }

   public static void setWHEREOIL_PASSWORD(String wHEREOIL_PASSWORD) {
      WHEREOIL_PASSWORD = wHEREOIL_PASSWORD;
   }

   public static String getWHEREOIL_URL() {
      return WHEREOIL_URL;
   }

   public static void setWHEREOIL_URL(String wHEREOIL_URL) {
      WHEREOIL_URL = wHEREOIL_URL;
   }

   public static String getWHEREOIL_TOKEN() {
      return WHEREOIL_TOKEN;
   }

   public static void setWHEREOIL_TOKEN(String wHEREOIL_TOKEN) {
      WHEREOIL_TOKEN = wHEREOIL_TOKEN;
   }

   public static String getUSERNAME_WHEREOIL() {
      return WHEREOIL_USERNAME;
   }

   public static void setUSERNAME_WHEREOIL(String wHEREOIL_USERNAME) {
      WHEREOIL_USERNAME = wHEREOIL_USERNAME;
   }

   public static String getWHEREOIL_PASSWORD() {
      return WHEREOIL_PASSWORD;
   }

   public static void setPASSWORD_WHEREOIL(String wHEREOIL_PASSWORD) {
      WHEREOIL_PASSWORD = wHEREOIL_PASSWORD;
   }

   public static String getPvtHost() {
      return OPENWELLS_HOST;
   }

   public static void setOPENWELLS_HOST(String oPENWELLS_HOST) {
      OPENWELLS_HOST = oPENWELLS_HOST;
   }

   public static int getOPENWELLS_PORT() {
      return OPENWELLS_PORT;
   }

   public static void setOPENWELLS_PORT(int oPENWELLS_PORT) {
      OPENWELLS_PORT = oPENWELLS_PORT;
   }

   public static String getOPENWELLS_VDB() {
      return OPENWELLS_VDB;
   }

   public static void setOPENWELLS_VDB(String oPENWELLS_VDB) {
      OPENWELLS_VDB = oPENWELLS_VDB;
   }

   public static String getOPENWELLS_USERNAME() {
      return OPENWELLS_USERNAME;
   }

   public static void setOPENWELLS_USERNAME(String oPENWELLS_USERNAME) {
      OPENWELLS_USERNAME = oPENWELLS_USERNAME;
   }

   public static String getOPENWELLS_PASSWORD() {
      return OPENWELLS_PASSWORD;
   }

   public static boolean getOPENWELLS_SHOWPLAN() {
      return OPENWELLS_SHOWPLAN;
   }

   public static boolean getOPENWELLS_USE_DATASOURCE() {
      return OPENWELLS_USE_DATASOURCE;
   }
}
