/* Decompiler 114ms, total 505ms, lines 154 */
package com.wavecomm.PVT;

import com.google.common.base.Predicate;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class PvtConnection {
   private BufferedReader reader = null;
   String host;

   public PvtConnection(String host) {
      this.host = host;
   }

   public JSONObject pvtPostQuery(int minRowNum, int maxRowNum) throws IOException {
      try {
         URL url = new URL(this.host);
         Map<String, Object> params = new LinkedHashMap();
         params.put("minRowNum", minRowNum);
         params.put("maxRowNum", maxRowNum);
         params.put("f", "json");
         StringBuilder postData = new StringBuilder();
         Iterator var6 = params.entrySet().iterator();

         while(var6.hasNext()) {
            Entry<String, Object> param = (Entry)var6.next();
            if (postData.length() != 0) {
               postData.append('&');
            }

            postData.append(URLEncoder.encode((String)param.getKey(), "UTF-8"));
            postData.append('=');
            postData.append(URLEncoder.encode(String.valueOf(param.getValue()), "UTF-8"));
         }

         byte[] postDataBytes = postData.toString().getBytes("UTF-8");
         HttpURLConnection conn = (HttpURLConnection)url.openConnection();
         conn.setRequestMethod("POST");
         conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
         conn.setRequestProperty("Content-Length", String.valueOf(postDataBytes.length));
         conn.setDoOutput(true);
         conn.getOutputStream().write(postDataBytes);
         conn.setConnectTimeout(30000);
         conn.setReadTimeout(30000);
         if (conn.getResponseCode() != 200) {
            System.err.println(PvtApplication.getLineNumber() + " Unable to connect to the URL...!");
            System.out.println("the error code is:" + conn.getResponseCode());
         } else if (conn.getResponseCode() == 200) {
            InputStream is = conn.getInputStream();
            this.reader = new BufferedReader(new InputStreamReader(is));
            String tmpStr = null;

            String connAnswer;
            for(connAnswer = ""; (tmpStr = this.reader.readLine()) != null; connAnswer = tmpStr) {
            }

            JSONParser parser = new JSONParser();
            JSONObject json = (JSONObject)parser.parse(connAnswer);
            is.close();
            return json;
         }

         return null;
      } catch (Exception var13) {
         System.out.println(PvtApplication.getLineNumber() + "Se ha presentado un error en com.wavecomm.OW.WhereoilConexion.connectorPost()");
         System.out.println(var13);
         return null;
      }
   }

   public HttpURLConnection getPvtConnection() throws ClassNotFoundException, SQLException, MalformedURLException, IOException {
      if (PvtApplication.isDebugFlag()) {
         System.out.println(PvtApplication.getLineNumber() + " getDriverOpenwellsConnection");
      }

      URL url = new URL(this.host);
      HttpURLConnection conn = (HttpURLConnection)url.openConnection();
      conn.setDoOutput(true);
      conn.setRequestMethod("POST");
      conn.setRequestProperty("Content-Type", "application/json");
      return conn;
   }

   public static String[][] execute4(Connection connection, String sql, String[] ticketuser, String eventName) throws Exception {
      if (PvtApplication.isDebugFlag()) {
         System.out.println(PvtApplication.getLineNumber() + " execute4.");
      }

      String[][] matriz = (String[][])null;
      boolean hasRs = true;
      if (connection == null) {
         System.err.println(PvtApplication.getLineNumber() + " The connection was NULL, please review this error.");
      }

      String[][] var8;
      try {
         Statement statement = connection.createStatement();
         statement = connection.createStatement(1004, 1007);
         if (PvtApplication.isDebugFlag()) {
            System.out.println(PvtApplication.getLineNumber() + " The query will be: " + sql);
         }

         hasRs = statement.execute(sql);
         if (PvtApplication.isDebugFlag()) {
            System.out.println(PvtApplication.getLineNumber() + " Ya se ha ejecutado la consulta.");
         }

         if (!hasRs) {
            System.out.println("No se encontraron resultados y eso es una anomalia, favor revisar.");
            statement.close();
            return matriz;
         }

         if (PvtApplication.isDebugFlag()) {
            System.out.println(PvtApplication.getLineNumber() + " Si se han encontrado resultados para la consulta y se continuará con el proceso.");
         }

         ResultSet results = statement.getResultSet();
         matriz = DataOperators.rs2matrix(results);
         var8 = matriz;
      } catch (SQLException var12) {
         var12.printStackTrace();
         return matriz;
      } finally {
         if (connection != null) {
            connection.close();
         }

      }

      return var8;
   }

   private void assertThat(int statusCode, Predicate<Integer> equalTo) {
      throw new UnsupportedOperationException("Not supported yet.");
   }
}
