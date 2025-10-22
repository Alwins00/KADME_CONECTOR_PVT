/* Decompiler 5ms, total 134ms, lines 28 */
package com.wavecomm.PVT;

import com.kadme.rest.webtool.AbstractToolApplication;
import com.kadme.rest.webtool.tool.Tool;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PvtApplication extends AbstractToolApplication {
   private static boolean debugFlag = false;

   public static void main(String[] args) {
      SpringApplication.run(PvtApplication.class, args);
   }

   protected Tool getTool() {
      return new ToolTest();
   }

   public static boolean isDebugFlag() {
      return debugFlag;
   }

   public static int getLineNumber() {
      return Thread.currentThread().getStackTrace()[2].getLineNumber();
   }
}
