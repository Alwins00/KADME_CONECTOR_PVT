/* Decompiler 65ms, total 236ms, lines 148 */
package com.wavecomm.PVT;

import com.kadme.rest.webtool.tool.AbstractCommand;
import com.kadme.rest.webtool.tool.CommandProperties;
import com.kadme.rest.webtool.tool.ExecutionContext;
import com.kadme.rest.webtool.tool.Tool;
import com.kadme.rest.webtool.tool.annotation.PropertyDefinition;
import com.kadme.tool.log.Reporter;
import java.io.OutputStream;
import org.json.simple.JSONObject;

public class PvtEventProcedure extends AbstractCommand<Tool> {
   @PropertyDefinition(
      propertyName = "packetSizeQuery",
      required = true,
      description = "number of packets to get in each query .",
      defaultValue = "100"
   )
   private static int packetSizeQuery;
   @PropertyDefinition(
      propertyName = "PVT_HOST",
      required = true,
      description = "THE_URL_OFF_PVT_HOST",
      defaultValue = "https://bogesaagavtcv.red.ecopetrol.com.co/server/rest/services/Geovisor_PVT/PVTProperties/MapServer/exts/GeochemistryQueries/getPvt"
   )
   private static String PVT_HOST;
   @PropertyDefinition(
      propertyName = "WHEREOIL_URL",
      required = true,
      description = "WHEREOIL_URL",
      defaultValue = "http://127.0.0.1/whereoil-rest-server/security/auth/login.json"
   )
   private static String WHEREOIL_URL;
   @PropertyDefinition(
      propertyName = "USERNAME_WHEREOIL",
      required = true,
      description = "USERNAME_WHEREOIL",
      defaultValue = "pruebagigante2@ecopetrol.com.co"
   )
   private static String USERNAME_WHEREOIL;
   @PropertyDefinition(
      propertyName = "WHEREOIL_PASSWORD",
      required = true,
      description = "WHEREOIL_PASSWORD",
      defaultValue = "P455w0rd*"
   )
   private static String WHEREOIL_PASSWORD;
   @PropertyDefinition(
      propertyName = "WHEREOIL_TOKEN",
      required = true,
      description = "WHEREOIL_TOKEN",
      defaultValue = "4e54564d596d46684f3245684d5751745a7930774c4464304e574a6b4e44596c59474e745a574d6a4d545a347a57456b"
   )
   private static String WHEREOIL_TOKEN;
   @PropertyDefinition(
      propertyName = "WHEREOIL_SEARCH_URL",
      required = true,
      description = "WHEREOIL_SEARCH_URL",
      defaultValue = "http://127.0.0.1/whereoil-rest-server/data/well_data/_search.json"
   )
   private static String WHEREOIL_SEARCH_URL;
   @PropertyDefinition(
      propertyName = "WHEREOIL.URL.PVT_EVENTS",
      required = true,
      description = "Route of the PVT_EVENTS.",
      defaultValue = "http://127.0.0.1/whereoil-rest-server/data/pvtconector/pvtconector:pvt_tabla.json"
   )
   private static String WHEREOIL_URL_PVT;
   static OutputStream ouputStream = null;

   public static String getPvtHost() {
      return PVT_HOST;
   }

   public static String getWHEREOIL_URL() {
      return WHEREOIL_URL;
   }

   public static String getUSERNAME_WHEREOIL() {
      return USERNAME_WHEREOIL;
   }

   public static String getWHEREOIL_PASSWORD() {
      return WHEREOIL_PASSWORD;
   }

   public static String getWHEREOIL_TOKEN() {
      return WHEREOIL_TOKEN;
   }

   public static String getWHEREOIL_SEARCH_URL() {
      return WHEREOIL_SEARCH_URL;
   }

   public static String getWHEREOIL_URL_SPEVENT() {
      return WHEREOIL_URL_PVT;
   }

   public static int getPacketSizeQuery() {
      return packetSizeQuery;
   }

   public PvtEventProcedure(ToolTest tool) {
      super(tool);
   }

   protected void execute(CommandProperties properties, final Reporter reporter, ExecutionContext executionContext) throws Exception {
      String eventName = "pvt_event";
      String[] jsonArray2send = new String[10];
      PvtConnection conector = new PvtConnection(PVT_HOST);
      JSONObject jsonAnswer = conector.pvtPostQuery(1, 3);
      int allRecordCount = Integer.parseInt(jsonAnswer.get("allRecordCount").toString());
      int maxLimit = (int)Math.ceil((double)(allRecordCount / getPacketSizeQuery()));
      WhereoilConexion connectOW = new WhereoilConexion(WHEREOIL_URL, USERNAME_WHEREOIL, WHEREOIL_PASSWORD, WHEREOIL_TOKEN);
      String newTicket = connectOW.getValidTiket();
      if (newTicket == "error") {
         PvtApplication.getLineNumber();
      } else {
         for(int i = 0; (double)i <= Math.ceil((double)(maxLimit / 1)); i += 10) {
            for(int j = 0; j < 10; ++j) {
               int indexLowTest = (i + j) * getPacketSizeQuery() + 1;
               int IndexHiTest = (i + j) * getPacketSizeQuery() + getPacketSizeQuery();
               System.out.println("los limites serán asi: (" + indexLowTest + ", " + IndexHiTest + ")");
               jsonAnswer = conector.pvtPostQuery(indexLowTest, IndexHiTest);
               String[][] fullMatrix = DataOperators.json2matrix(jsonAnswer);
               String[][] fullMatrixCurated = DataOperators.charVerifier(fullMatrix);
               jsonArray2send[j] = DataOperators.array2json(fullMatrixCurated, eventName);
            }

            if (i % 1000 == 0) {
               reporter.reportInfo("The System is running...  " + i);
            }

            connectOW.writeConnector(jsonArray2send, eventName, newTicket);
         }
      }

   }

   public String getName() {
      return "PVT_Procedure";
   }

   public String getDescription() {
      return "procedimiento de Carga de datos de PVT.";
   }
}
