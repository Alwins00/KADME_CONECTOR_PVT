/* Decompiler 248ms, total 605ms, lines 344 */
package com.wavecomm.PVT;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class WhereoilConexion {
   String url;
   String userName;
   String secToken;
   String password;
   boolean connection;
   String connAnswer;
   static OutputStream ouputStream = null;
   static BufferedReader reader = null;
   static HttpURLConnection urlConn = null;

   public WhereoilConexion(String url, String userName, String password, String secToken) {
      this.url = url;
      this.userName = userName;
      this.password = password;
      this.secToken = secToken;
   }

   public void printConectionParameters() {
      if (PvtApplication.isDebugFlag()) {
         System.out.println(PvtApplication.getLineNumber() + " printConectionParameters");
      }

      System.out.println("la url es:      " + this.url);
      System.out.println("el userName es: " + this.userName);
      System.out.println("el password es: " + this.password);
      System.out.println("el token es:    " + this.secToken);
   }

   public static OutputStream connectorPost(String urlLink, String knowToken, String newTicket) {
      try {
         URL urlObjConnMet = new URL(urlLink);
         urlConn = (HttpURLConnection)urlObjConnMet.openConnection();
         urlConn.setDoOutput(true);
         urlConn.setRequestMethod("POST");
         urlConn.setRequestProperty("Content-Type", "application/json");
         urlConn.setRequestProperty("kadme.security.token", knowToken);
         urlConn.setRequestProperty("Accept", "application/json");
         if (newTicket != null && !newTicket.equals("")) {
            urlConn.setRequestProperty("ticket", newTicket);
            urlConn.setDoOutput(true);
         }

         urlConn.setConnectTimeout(30000);
         urlConn.setReadTimeout(30000);
         ouputStream = urlConn.getOutputStream();
         return ouputStream;
      } catch (Exception var4) {
         System.out.println(PvtApplication.getLineNumber() + "Se ha presentado un error en com.wavecomm.OW.WhereoilConexion.connectorPost()");
         System.out.println(var4);
         return null;
      }
   }

   public OutputStream connectorGet(String urlLink, String knowToken, String newTicket) {
      try {
         URL urlObjConnMet = new URL(urlLink);
         urlConn = (HttpURLConnection)urlObjConnMet.openConnection();
         urlConn.setDoOutput(true);
         urlConn.setRequestMethod("POST");
         urlConn.setRequestProperty("User-Agent", "Mozilla/5.0");
         urlConn.setRequestProperty("Content-Type", "application/json");
         urlConn.setRequestProperty("kadme.security.token", knowToken);
         urlConn.setRequestProperty("Accept", "application/json");
         urlConn.setRequestProperty("ticket", newTicket);
         urlConn.setDoOutput(true);
         urlConn.setConnectTimeout(30000);
         urlConn.setReadTimeout(30000);
         ouputStream = urlConn.getOutputStream();
         return ouputStream;
      } catch (Exception var5) {
         System.out.println(PvtApplication.getLineNumber() + "Se ha presentado un error en com.wavecomm.OW.WhereoilConexion.connectorGet()");
         System.out.println(var5);
         return null;
      }
   }

   public OutputStream connectorDelete(String urlLink, String knowToken, String newTicket) {
      try {
         URL urlObjConnMet = new URL(urlLink);
         urlConn = (HttpURLConnection)urlObjConnMet.openConnection();
         urlConn.setDoOutput(true);
         urlConn.setRequestMethod("DELETE");
         urlConn.setRequestProperty("User-Agent", "Mozilla/5.0");
         urlConn.setRequestProperty("Content-Type", "application/json");
         urlConn.setRequestProperty("kadme.security.token", knowToken);
         urlConn.setRequestProperty("Accept", "application/json");
         urlConn.setRequestProperty("ticket", newTicket);
         urlConn.setDoOutput(true);
         urlConn.setConnectTimeout(30000);
         urlConn.setReadTimeout(30000);
         ouputStream = urlConn.getOutputStream();
         return ouputStream;
      } catch (Exception var5) {
         System.out.println(PvtApplication.getLineNumber() + " Se ha presentado un error en com.wavecomm.OW.WhereoilConexion.connectorDelete()");
         System.out.println(var5);
         return null;
      }
   }

   public static String getTicket(String url, String secToken, String userName, String password) {
      String tempVar = "";
      if (PvtApplication.isDebugFlag()) {
         System.out.println(PvtApplication.getLineNumber() + " getTicket.");
      }

      try {
         ouputStream = connectorPost(url, secToken, "");
         String jsonInput = "{\"userName\":\"" + userName + "\", \"password\":\"" + password + "\"}";
         ouputStream.write(jsonInput.getBytes());
         ouputStream.flush();
         if (urlConn.getResponseCode() != 200) {
            System.err.println(PvtApplication.getLineNumber() + " Unable to connect to the URL...!");
            return "false 1 " + url + " " + secToken + " " + jsonInput + " ";
         } else if (urlConn.getResponseCode() != 200) {
            return "false 3  en getTicket";
         } else {
            tempVar = "Si supero el else if";
            if (PvtApplication.isDebugFlag()) {
               System.out.println("Appear the conection was suscessfull...!! ");
            }

            InputStream is = urlConn.getInputStream();
            reader = new BufferedReader(new InputStreamReader(is));
            String tmpStr = null;

            String connAnswer;
            for(connAnswer = ""; (tmpStr = reader.readLine()) != null; connAnswer = tmpStr) {
            }

            if (PvtApplication.isDebugFlag()) {
               System.out.println(PvtApplication.getLineNumber() + " The var var2ret contains: " + connAnswer);
            }

            ouputStream.close();
            return connAnswer;
         }
      } catch (Exception var9) {
         System.err.println("Se ha presentado un error indeterminado al intentar obtener un ticket");
         return PvtApplication.getLineNumber() + "false 2 200";
      }
   }

   public String writeConnector(String[] json2post, String eventName, String newTicket) {
      if (PvtApplication.isDebugFlag()) {
         System.out.println(PvtApplication.getLineNumber() + " writeConnector.");
      }

      String url_proc = "";

      try {
         String var6;
         try {
            int sizeLength = json2post.length;
            byte var7 = -1;
            switch(eventName.hashCode()) {
            case 1609625161:
               if (eventName.equals("pvt_event")) {
                  var7 = 0;
               }
            default:
               switch(var7) {
               case 0:
                  url_proc = PvtEventProcedure.getWHEREOIL_URL_SPEVENT();
               default:
                  for(int i = 0; i < sizeLength; ++i) {
                     OutputStream ouputStream = connectorPost(url_proc, this.secToken, newTicket);

                     try {
                        byte[] arrayBytes = json2post[i].getBytes();
                        ouputStream.write(arrayBytes);
                     } catch (Exception var23) {
                        System.err.println("Unable to POST the data to WhereOil, The system answer: " + urlConn.getResponseCode());
                        var23.printStackTrace();
                        String var9 = url_proc + " " + this.secToken + " " + newTicket;
                        return var9;
                     }

                     if (urlConn.getResponseCode() != 200) {
                        System.err.println("Unable to connect to the URL, The system answer: " + urlConn.getResponseCode());
                        System.err.println("Maybe some field data have some error, like decimal data from insert in a int field.");
                        System.out.println(PvtApplication.getLineNumber() + " the json data is :  " + json2post[i].toString());
                        System.out.println();
                     } else {
                        InputStream is2 = urlConn.getInputStream();
                        reader = new BufferedReader(new InputStreamReader(is2));
                     }

                     ouputStream.close();
                  }

                  this.connection = true;
                  var6 = this.connAnswer;
                  return var6;
               }
            }
         } catch (MalformedURLException var24) {
            System.err.println(PvtApplication.getLineNumber() + " Some Error enconted when the system trying to send the report to WhereOil.");
            var24.printStackTrace();
            this.connection = false;
            var6 = PvtApplication.getLineNumber() + "false 1";
            return var6;
         } catch (IOException var25) {
            System.err.println(PvtApplication.getLineNumber() + " Some Error enconted when the system trying to send the report to WhereOil.");
            System.err.println(json2post);
            var25.printStackTrace();
            this.connection = false;
            var6 = "false 2 ";
            return var6;
         }
      } finally {
         try {
            if (reader != null) {
               reader.close();
            }

            if (urlConn != null) {
               urlConn.disconnect();
            }
         } catch (Exception var22) {
            this.connection = false;
            return "false 3";
         }

      }
   }

   public String queryConnector(String json2query, String eventName) {
      if (PvtApplication.isDebugFlag()) {
         System.out.println(PvtApplication.getLineNumber() + " queryConnector.");
      }

      String url_proc = "";
      byte var5 = -1;
      switch(eventName.hashCode()) {
      case -955367053:
         if (eventName.equals("WhereoilEvents_EDM")) {
            var5 = 0;
         }
      }

      switch(var5) {
      case 0:
         url_proc = PvtEventProcedure.getWHEREOIL_SEARCH_URL();
      default:
         try {
            this.connAnswer = getTicket(this.url, this.secToken, this.userName, this.password);
            String[] tiktok = DataOperators.conversor_tandus(this.connAnswer);
            if (PvtApplication.isDebugFlag()) {
               System.out.println(PvtApplication.getLineNumber() + " the url_proc :  " + url_proc);
               System.out.println(PvtApplication.getLineNumber() + " the secToken :  " + this.secToken);
               System.out.println(PvtApplication.getLineNumber() + " the tiktok[1] :  " + tiktok[1]);
            }

            ouputStream = this.connectorGet(url_proc, this.secToken, tiktok[1]);
            ouputStream.write(json2query.getBytes());
            if (urlConn.getResponseCode() != 200) {
               System.err.println("Unable to connect to the URL, The system answer: " + urlConn.getResponseCode());
               System.out.println(PvtApplication.getLineNumber() + " the json data is :  " + json2query);
               System.out.println();
            } else if (PvtApplication.isDebugFlag()) {
               System.out.println(PvtApplication.getLineNumber() + " the json data is :  " + json2query);
            }

            InputStream is2 = urlConn.getInputStream();
            reader = new BufferedReader(new InputStreamReader(is2));

            for(String tmpStr = null; (tmpStr = reader.readLine()) != null; this.connAnswer = tmpStr) {
            }

            if (PvtApplication.isDebugFlag()) {
               System.out.println(PvtApplication.getLineNumber() + " The var var2ret contains: " + this.connAnswer);
            }

            ouputStream.close();
            return this.connAnswer;
         } catch (Exception var7) {
            return "false";
         }
      }
   }

   public String getValidTiket() {
      try {
         this.connAnswer = getTicket(this.url, this.secToken, this.userName, this.password);
         String[] tiktok = DataOperators.conversor_tandus(this.connAnswer);
         return tiktok[1];
      } catch (Exception var2) {
         return "error";
      }
   }

   public String deleteRegisters(String json2query, String eventName, String validTicket) {
      String url_proc = "";
      byte var6 = -1;
      switch(eventName.hashCode()) {
      case -955367053:
         if (eventName.equals("WhereoilEvents_EDM")) {
            var6 = 0;
         }
      default:
         switch(var6) {
         case 0:
            url_proc = PvtEventProcedure.getWHEREOIL_URL_SPEVENT();
         }

         try {
            ouputStream = this.connectorDelete(url_proc, this.secToken, validTicket);
            ouputStream.write(json2query.getBytes());
            if (urlConn.getResponseCode() != 200) {
               System.err.println("Unable to connect to the URL, The system answer: " + urlConn.getResponseCode());
               System.out.println(PvtApplication.getLineNumber() + " the json data is :  " + json2query);
               System.out.println();
            } else {
               InputStream is2 = urlConn.getInputStream();
               reader = new BufferedReader(new InputStreamReader(is2));

               for(String tmpStr = null; (tmpStr = reader.readLine()) != null; this.connAnswer = tmpStr) {
               }

               ouputStream.close();
            }

            return this.connAnswer;
         } catch (Exception var7) {
            System.err.println(PvtApplication.getLineNumber() + " Se presento un error en \"deleteRegisters\" detectado con la excepcion.");
            System.err.println(json2query);
            return "0";
         }
      }
   }
}
