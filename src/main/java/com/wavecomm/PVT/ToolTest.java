/* Decompiler 13ms, total 132ms, lines 16 */
package com.wavecomm.PVT;

import com.kadme.rest.webtool.tool.AbstractTool;

public class ToolTest extends AbstractTool {
   protected void defineCommands() {
      this.addCommand(() -> {
         return new PvtEventProcedure(this);
      });
   }

   public String getOntologyNamespace() {
      return "well_data";
   }
}
