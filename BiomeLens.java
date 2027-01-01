package dev.worldw1.biomelens;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.*;

public final class BiomeLens implements ClientModInitializer {
  private static final Config C = new Config("showDay", "0", "x", "8", "y", "80", "color", "0x89EBDA");

  public static int num(String key, int fallback) {
    return switch (key) {
      case "showDay" -> C.number(key, fallback, 0, 1);
      case "x" -> C.number(key, fallback, 0, 16384);
      case "y" -> C.number(key, fallback, 0, 16384);
      case "color" -> C.number(key, fallback, 0, 16777215);
      default -> fallback;
    };
  }

  public void onInitializeClient() {
    HudElementRegistry.addLast(
        Identifier.fromNamespaceAndPath("biomelens", "hud"),
        (g, time) -> {
          var mc = Minecraft.getInstance();
          var p = mc.player;
          if (p == null || mc.screen != null || mc.options.hideGui || p.isSpectator()) return;
          int x = num("x", 8), y = num("y", 8), color = 0xff000000 | num("color", 0x89EBDA);
          String label = "";
          var b = p.blockPosition();
          label =
              b.toShortString()
                  + "  "
                  + p.getDirection()
                  + "  "
                  + p.level()
                      .getBiome(b)
                      .unwrapKey()
                      .map(k -> k.identifier().getPath())
                      .orElse("?");
          if(num("showDay",0)==1) label+="  Day "+p.level().getDayTime()/24000;
          if (!label.isEmpty()) {
            g.fill(x, y, x + mc.font.width(label) + 8, y + 12, 0xb0101724);
            g.drawString(mc.font, label, x + 4, y + 2, color, true);
          }
        });
  }
}
