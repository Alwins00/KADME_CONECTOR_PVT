/* Decompiler 482ms, total 839ms, lines 432 */
package com.wavecomm.PVT;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import org.apache.commons.codec.digest.DigestUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class DataOperators {
   public static String[] conversor_tandus(String entrada) {
      System.out.println(PvtApplication.getLineNumber() + " el campo entrada es: " + entrada);
      String[] salida = new String[3];
      JSONParser parser = new JSONParser();

      try {
         Object obj = parser.parse(entrada);
         JSONObject jsonObject = (JSONObject)obj;
         String ticket = (String)jsonObject.get("ticket");
         salida[1] = ticket;
         String username = (String)jsonObject.get("username");
         salida[2] = username;
         salida[0] = "true";
      } catch (ParseException var7) {
         System.out.println(PvtApplication.getLineNumber() + " Error desconocido en conversor tandus!! ");
         var7.printStackTrace();
      }

      return salida;
   }

   public static String[] shaArray(String[][] input, String eventName, String WHEREOIL_URL, String USERNAME_WHEREOIL, String WHEREOIL_PASSWORD, String WHEREOIL_TOKEN) {
      String[] control = new String[1];

      try {
         if (PvtApplication.isDebugFlag()) {
            System.out.println(PvtApplication.getLineNumber() + " shaArray.");
         }

         String[] sha1Array = new String[input.length];
         String mensajes = "";
         WhereoilConexion connectOW = new WhereoilConexion(WHEREOIL_URL, USERNAME_WHEREOIL, WHEREOIL_PASSWORD, WHEREOIL_TOKEN);
         String newTicket = connectOW.getValidTiket();
         if (newTicket == "error") {
            control[0] = PvtApplication.getLineNumber() + " getValidTicket es: error";
         }

         String bulkDate = "14/10/2020";
         int i = 0;

         while(i < input.length) {
            mensajes = "";
            byte var14 = -1;
            switch(eventName.hashCode()) {
            case -955367053:
               if (eventName.equals("WhereoilEvents_EDM")) {
                  var14 = 0;
               }
            }

            switch(var14) {
            case 0:
               try {
                  //int diff = false;
                  //int diffCutDate = false;
                  int diffCutDate = dateCompare(input[i][13], bulkDate);
                  if (diffCutDate == 2) {
                     String deleteToDo = "{ \"classname\": \"pvtconector:pvt_tabla\", \"eq\": [ { \"pvtconector:WELL_ID\": \"" + input[i][0] + "\"}, {\"well_data:AFE_ID\": \"" + input[i][1] + "\"}, {\"well_data:EVENT_ID\": \"" + input[i][2] + "\"}, {\"well_data:RIG_ID\": \"" + input[i][3] + "\" }] }";
                     String rtaDelete = connectOW.deleteRegisters(deleteToDo, eventName, newTicket);
                     if (Integer.parseInt(rtaDelete) > 0) {
                        System.out.println(PvtApplication.getLineNumber() + " Se han eliminado " + rtaDelete + " registro con base al ID_Event: " + input[i][0] + ", WELL_ID:" + input[i][0] + ", AFE_ID:" + input[i][1] + ", EVENT_ID:" + input[i][2] + ", RIG_ID:" + input[i][2]);
                     }
                  }

                  mensajes = eventName + " " + input[i][0] + " " + input[i][1] + " " + input[i][2] + " " + input[i][3];
               } catch (Exception var19) {
                  System.err.println(PvtApplication.getLineNumber() + " Se presento una excepcion al convertir el formato fecha o construir la sentencia de borrado.");
                  mensajes = eventName + " " + input[i][0] + " " + input[i][1] + " " + input[i][2] + " " + input[i][3];
               }
            default:
               sha1Array[i] = DigestUtils.sha1Hex(mensajes);
               ++i;
            }
         }

         return sha1Array;
      } catch (Exception var20) {
         return control;
      }
   }

   public static String[][] charVerifier(String[][] input) {
      if (PvtApplication.isDebugFlag()) {
         System.out.println(PvtApplication.getLineNumber() + " charVerifier.");
      }

      int rowSize = input.length;

      for(int i = 0; i < rowSize; ++i) {
         int colSize = input[i].length;

         for(int j = 0; j < colSize; ++j) {
            input[i][j] = input[i][j].replaceAll("\\t", "");
            input[i][j] = input[i][j].replaceAll("\\r", "");
            input[i][j] = input[i][j].replaceAll("\\n", "");
            input[i][j] = input[i][j].replaceAll("\"", "");
            if (j == 34) {
               input[i][j] = input[i][j].replaceAll(",", ".");
            }
         }
      }

      return input;
   }

   public static int dateCompare(String date1, String date2) {
      byte diff = 0;

      try {
         if (date1 != "" && date1 != "null" && date2 != "" && date2 != "null") {
            SimpleDateFormat dateFormatWO = new SimpleDateFormat("d/M/yyyy");
            SimpleDateFormat dateFormat2 = new SimpleDateFormat("yyyy-M-d");
            Date formatedDate1;
            if (date1.contains("/")) {
               formatedDate1 = dateFormatWO.parse(date1);
            } else {
               formatedDate1 = dateFormat2.parse(date1);
            }

            Date formatedDate2;
            if (date2.contains("/")) {
               formatedDate2 = dateFormatWO.parse(date2);
            } else {
               formatedDate2 = dateFormat2.parse(date2);
            }

            if (formatedDate2.compareTo(formatedDate1) > 0) {
               diff = 2;
            } else if (formatedDate2.compareTo(formatedDate1) == 0) {
               diff = 2;
            } else if (formatedDate2.compareTo(formatedDate1) < 0) {
               diff = 1;
            }
         }

         return diff;
      } catch (Exception var7) {
         return diff;
      }
   }

   public static int datesOperator(String date1, String date2) {
      int diff = 0;

      try {
         if (date1 != "" && date1 != "null" && date2 != "" && date2 != "null") {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/M/yyyy");
            LocalDate myDate1 = LocalDate.parse(date1, formatter);
            LocalDate myDate2 = LocalDate.parse(date2, formatter);
            diff = (int)ChronoUnit.DAYS.between(myDate1, myDate2);
         }

         if (diff >= 0) {
            ++diff;
         }

         return diff;
      } catch (Exception var6) {
         return -999;
      }
   }

   public static String array2json(String[][] dataIn, String event_name) {
      String[] rtajson = new String[dataIn.length];
      String salida = "";
      int j = 0;

      while(j < dataIn.length) {
         byte var6 = -1;
         switch(event_name.hashCode()) {
         case 1609625161:
            if (event_name.equals("pvt_event")) {
               var6 = 0;
            }
         default:
            switch(var6) {
            case 0:
               rtajson[j] = "{\"uri\": \"" + dataIn[j][0] + "\",\"type\": \"pvtconector:pvt_tabla\", \"properties\": {\"pvtconector:OBJECTID\": \"" + dataIn[j][1] + "\",\"pvtconector:UWI\": \"" + dataIn[j][2] + "\",\"pvtconector:SAMPLEID\": \"" + dataIn[j][3] + "\",\"pvtconector:CYLINDERNUMBER\": \"" + dataIn[j][4] + "\",\"pvtconector:REPORTTYPE\": \"" + dataIn[j][5] + "\",\"pvtconector:SAMPLINGTYPE\": \"" + dataIn[j][6] + "\",\"pvtconector:FLUIDTYPE\": \"" + dataIn[j][7] + "\",\"pvtconector:FORMATION\": \"" + dataIn[j][8] + "\",\"pvtconector:PRODUCERSANDS\": \"" + dataIn[j][9] + "\",\"pvtconector:LABORATORY\": \"" + dataIn[j][10] + "\",\"pvtconector:PVT_DATE\": \"" + dataIn[j][11] + "\",\"pvtconector:PVT_DATE_TYPE\": \"" + dataIn[j][12] + "\",\"pvtconector:PERFORATEDINTERVALFROMMD\": \"" + dataIn[j][13] + "\",\"pvtconector:PERFORATEDINTERVALFROMTVD\": \"" + dataIn[j][14] + "\",\"pvtconector:PERFORATEDINTERVALFROMTVDSS\":\"" + dataIn[j][15] + "\",\"pvtconector:PERFORATEDINTERVALTMD\": \"" + dataIn[j][16] + "\",\"pvtconector:PERFORATEDINTERVALTOTVD\": \"" + dataIn[j][17] + "\",\"pvtconector:PERFORATEDINTERVALTOTVDSS\": \"" + dataIn[j][18] + "\",\"pvtconector:BOTTOMHOLESAMPLINGDEPTHMD\": \"" + dataIn[j][19] + "\",\"pvtconector:BOTTOMHOLESAMPLINGDEPTHTVD\": \"" + dataIn[j][20] + "\",\"pvtconector:BOTTOMHOLESAMPLINGDEPTHTVDSS\": \"" + dataIn[j][21] + "\",\"pvtconector:TESTID\": \"" + dataIn[j][22] + "\",\"pvtconector:TESTNAME\": \"" + dataIn[j][23] + "\",\"pvtconector:TESTTEMPERATURE\": \"" + dataIn[j][24] + "\",\"pvtconector:SATURATIONPRESSURE\": \"" + dataIn[j][25] + "\",\"pvtconector:CUTNAME\": \"" + dataIn[j][26] + "\",\"pvtconector:PROPERTY\":\"" + dataIn[j][27] + "\",\"pvtconector:METHOD\": \"" + dataIn[j][28] + "\",\"pvtconector:UNITS\": \"" + dataIn[j][29] + "\",\"pvtconector:VALUE\": \"" + dataIn[j][30] + "\",\"pvtconector:PROPPARAM\": \"" + dataIn[j][31] + "\",\"pvtconector:UNITSPARAM\": \"" + dataIn[j][32] + "\",\"pvtconector:Y_VALUE\": \"" + dataIn[j][33] + "\",\"pvtconector:PARAMVALUE\": \"" + dataIn[j][34] + "\",\"pvtconector:VARIATION_DESCRIPTION\": \"" + dataIn[j][35] + "\",\"pvtconector:COMPONENT\": \"" + dataIn[j][36] + "\",\"pvtconector:COMPONENTVALUE\": \"" + dataIn[j][37] + "\",\"pvtconector:ANALIZEDSAMPLE\": \"" + dataIn[j][38] + "\"}}";
            default:
               ++j;
            }
         }
      }

      if (rtajson.length >= 1) {
         for(j = 0; j < rtajson.length; ++j) {
            if (j == 0) {
               if (rtajson[j] != null) {
                  salida = rtajson[j];
               }
            } else if (rtajson[j] != null && rtajson[j] != "") {
               if (salida == "") {
                  salida = rtajson[j];
               } else {
                  salida = salida + "," + rtajson[j];
               }
            }
         }

         salida = "[" + salida + "]";
      }

      return salida;
   }

   public static String postDate() {
      Date objDate = new Date();
      String strDateFormat = "yyyy-MM-dd";
      SimpleDateFormat objSDF = new SimpleDateFormat(strDateFormat);
      String formated = objSDF.format(objDate);
      return formated;
   }

   public static String postDateTime() {
      Date objDate = new Date();
      String strDateFormat = "yyyy-MM-dd HH:mm:ss";
      SimpleDateFormat objSDF = new SimpleDateFormat(strDateFormat);
      String formated = objSDF.format(objDate);
      return formated;
   }

   public static Date DateSubs(Date dateIn, int numDays) {
      Calendar cal = Calendar.getInstance();
      cal.setTime(dateIn);
      cal.add(5, -numDays);
      Date finalDate = cal.getTime();
      return finalDate;
   }

   public static String DateFormater(Date objDate) {
      String strDateFormat = "yyyy-MM-dd";
      SimpleDateFormat objSDF = new SimpleDateFormat(strDateFormat);
      String formated = objSDF.format(objDate);
      return formated;
   }

   public static String[][] rs2matrix(ResultSet results) throws SQLException {
      if (PvtApplication.isDebugFlag()) {
         System.out.println(PvtApplication.getLineNumber() + " rs2matrix.");
      }

      ResultSetMetaData metadata = results.getMetaData();
      int columns = metadata.getColumnCount();
      int size = 0;
      String[] datos = new String[columns];
      if (results.last()) {
         size = results.getRow();
         results.beforeFirst();
      }

      if (PvtApplication.isDebugFlag()) {
         System.out.println(PvtApplication.getLineNumber() + " Will be a matrix with " + size + " x " + columns + ".");
      }

      String[][] matriz = new String[size][columns];

      for(int row = 0; results.next(); ++row) {
         for(int i = 0; i < columns; ++i) {
            if (results.getObject(i + 1) == null) {
               datos[i] = "null";
            } else {
               datos[i] = results.getObject(i + 1).toString();
            }

            matriz[row][i] = datos[i];
         }
      }

      if (PvtApplication.isDebugFlag()) {
         System.out.println(PvtApplication.getLineNumber() + " rs2matrix... Done.");
      }

      return matriz;
   }

   public static String[][] fieldsReview(String[][] dataMatrix, String event_name) {
      if (PvtApplication.isDebugFlag()) {
         System.out.println(PvtApplication.getLineNumber() + " fieldsReview.");
      }

      if (event_name == "pvt_event") {
         for(int i = 0; i < dataMatrix.length; ++i) {
            if (dataMatrix[i][3] == "null") {
               dataMatrix[i][3] = "-999.25";
            }
         }
      }

      return dataMatrix;
   }

   public static boolean[] repeatedReg(String[][] dataRows) {
      if (PvtApplication.isDebugFlag()) {
         System.out.println(PvtApplication.getLineNumber() + " repeatedReg.");
      }

      boolean[] answer = new boolean[dataRows.length];

      for(int i = 1; i < dataRows.length; ++i) {
         if (Arrays.equals(dataRows[i], dataRows[i - 1])) {
            answer[i] = true;
         }
      }

      return answer;
   }

   public static double isDouble(String str) {
      try {
         double var1 = 0.0D;
         str = str.replaceAll(",", ".");
         var1 = Double.parseDouble(str);
         return var1;
      } catch (NumberFormatException var3) {
         return 0.0D;
      }
   }

   public static String[][] json2matrix(JSONObject jsonInput) {
      JSONArray primeraraiz = (JSONArray)jsonInput.get("records");
      int qtty = primeraraiz.size();
      String[][] fullPacketArray = new String[qtty][39];

      for(int i = 0; i < qtty; ++i) {
         JSONObject segundaraiz = (JSONObject)primeraraiz.get(i);
         String objectid = segundaraiz.get("OBJECTID").toString();
         String uwi = segundaraiz.get("UWI").toString();
         String sampleid = segundaraiz.get("SAMPLEID").toString();
         String cylindernumber = segundaraiz.get("CYLINDERNUMBER").toString();
         String reporttype = segundaraiz.get("REPORTTYPE").toString();
         String samplingtype = segundaraiz.get("SAMPLINGTYPE").toString();
         String fluidtype = segundaraiz.get("FLUIDTYPE").toString();
         String formation = segundaraiz.get("FORMATION").toString();
         String producersands = segundaraiz.get("PRODUCERSANDS").toString();
         String laboratory = segundaraiz.get("LABORATORY").toString();
         String pvt_date = segundaraiz.get("PVT_DATE").toString();
         String pvt_date_type = segundaraiz.get("PVT_DATE_TYPE").toString();
         String perforatedintervalfrommd = segundaraiz.get("PERFORATEDINTERVALFROMMD").toString();
         String perforatedintervalfromtvd = segundaraiz.get("PERFORATEDINTERVALFROMTVD").toString();
         String perforatedintervalfromtvdss = segundaraiz.get("PERFORATEDINTERVALFROMTVDSS").toString();
         String perforatedintervaltmd = segundaraiz.get("PERFORATEDINTERVALTMD").toString();
         String perforatedintervaltotvd = segundaraiz.get("PERFORATEDINTERVALTOTVD").toString();
         String perforateiintervaltotvdss = segundaraiz.get("PERFORATEIINTERVALTOTVDSS").toString();
         String bottomholesamplingdepthmd = segundaraiz.get("BOTTOMHOLESAMPLINGDEPTHMD").toString();
         String bottomholesamplingdepthtvd = segundaraiz.get("BOTTOMHOLESAMPLINGDEPTHTVD").toString();
         String bottomholesamplingdepthtvdss = segundaraiz.get("BOTTOMHOLESAMPLINGDEPTHTVDSS").toString();
         String testid = segundaraiz.get("TESTID").toString();
         String testname = segundaraiz.get("TESTNAME").toString();
         String testtemperature = segundaraiz.get("TESTTEMPERATURE").toString();
         String saturationpressure = segundaraiz.get("SATURATIONPRESSURE").toString();
         String cutname = segundaraiz.get("CUTNAME").toString();
         String property = segundaraiz.get("PROPERTY").toString();
         String method = segundaraiz.get("METHOD").toString();
         String units = segundaraiz.get("UNITS").toString();
         String value = segundaraiz.get("VALUE").toString();
         String propparam = segundaraiz.get("PROPPARAM").toString();
         String unitsparam = segundaraiz.get("UNITSPARAM").toString();
         String y_value = segundaraiz.get("Y_VALUE").toString();
         String variation_description = segundaraiz.get("VARIATION_DESCRIPTION").toString();
         String paramvalue = segundaraiz.get("PARAMVALUE").toString();
         String component = segundaraiz.get("COMPONENT").toString();
         String componentvalue = segundaraiz.get("COMPONENTVALUE").toString();
         String analizedsample = segundaraiz.get("ANALIZEDSAMPLE").toString();
         fullPacketArray[i][0] = DigestUtils.sha1Hex("pvt_" + objectid);
         fullPacketArray[i][1] = objectid;
         fullPacketArray[i][2] = uwi;
         fullPacketArray[i][3] = sampleid;
         fullPacketArray[i][4] = cylindernumber;
         fullPacketArray[i][5] = reporttype;
         fullPacketArray[i][6] = samplingtype;
         fullPacketArray[i][7] = fluidtype;
         fullPacketArray[i][8] = formation;
         fullPacketArray[i][9] = producersands;
         fullPacketArray[i][10] = laboratory;
         fullPacketArray[i][11] = pvt_date;
         fullPacketArray[i][12] = pvt_date_type;
         fullPacketArray[i][13] = perforatedintervalfrommd;
         fullPacketArray[i][14] = perforatedintervalfromtvd;
         fullPacketArray[i][15] = perforatedintervalfromtvdss;
         fullPacketArray[i][16] = perforatedintervaltmd;
         fullPacketArray[i][17] = perforatedintervaltotvd;
         fullPacketArray[i][18] = perforateiintervaltotvdss;
         fullPacketArray[i][19] = bottomholesamplingdepthmd;
         fullPacketArray[i][20] = bottomholesamplingdepthtvd;
         fullPacketArray[i][21] = bottomholesamplingdepthtvdss;
         fullPacketArray[i][22] = testid;
         fullPacketArray[i][23] = testname;
         fullPacketArray[i][24] = testtemperature;
         fullPacketArray[i][25] = saturationpressure;
         fullPacketArray[i][26] = cutname;
         fullPacketArray[i][27] = property;
         fullPacketArray[i][28] = method;
         fullPacketArray[i][29] = units;
         fullPacketArray[i][30] = value;
         fullPacketArray[i][31] = propparam;
         fullPacketArray[i][32] = unitsparam;
         fullPacketArray[i][33] = y_value;
         if (paramvalue == "") {
            fullPacketArray[i][34] = "";
         } else {
            fullPacketArray[i][34] = Double.toString(isDouble(paramvalue));
         }

         fullPacketArray[i][35] = variation_description;
         fullPacketArray[i][36] = component;
         fullPacketArray[i][37] = componentvalue;
         fullPacketArray[i][38] = analizedsample;
      }

      return fullPacketArray;
   }
}
