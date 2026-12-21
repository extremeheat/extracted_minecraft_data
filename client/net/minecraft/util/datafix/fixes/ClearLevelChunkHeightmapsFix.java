package net.minecraft.util.datafix.fixes;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;

public class ClearLevelChunkHeightmapsFix extends DataFix {
   public ClearLevelChunkHeightmapsFix(final Schema outputSchema) {
      super(outputSchema, false);
   }

   protected TypeRewriteRule makeRule() {
      Type<?> type = this.getInputSchema().getType(References.CHUNK);
      return this.fixTypeEverywhereTyped("ClearLevelChunkHeightmapsFix", type, (input) -> input.update(DSL.remainderFinder(), (remainder) -> remainder.update("Heightmaps", (heightmaps) -> heightmaps.remove("WORLD_SURFACE").remove("OCEAN_FLOOR").remove("MOTION_BLOCKING").remove("MOTION_BLOCKING_NO_LEAVES"))));
   }
}
