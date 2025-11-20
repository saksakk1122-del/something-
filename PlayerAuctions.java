package com.olziedev.playerauctions;

import com.olziedev.playerauctions.b.d;
import com.olziedev.playerauctions.b.g;
import com.olziedev.playerauctions.b.i;
import com.olziedev.playerauctions.utils.PluginMetrics;
import com.olziedev.playerauctions.utils.e;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

public class PlayerAuctions extends b {
   public void onLoad() {
      super.onLoad();
      (new com.olziedev.playerauctions.b.b(this)).b();
      this.b(new g());
   }

   public void onEnable() {
      super.onEnable();
      if (!c) {
         if (!((com.olziedev.playerauctions.j.b)this.getExpansionRegistry().getExpansion(com.olziedev.playerauctions.j.b.class)).isEnabled()) {
            com.olziedev.playerauctions.utils.e.h("Cannot find vault, disabling...");
            c = true;
            Bukkit.getServer().getPluginManager().disablePlugin(this);
         } else {
            com.olziedev.playerauctions.utils.e.h("Vault found, now enabling " + this.getName() + "...");
            (new com.olziedev.playerauctions.utils.c(this)).b(true, () -> {
               d var1 = new d(this);
               if (!c) {
                  var1.i();
                  if (!(new i(this, var1)).b()) {
                     var1.h();
                     if (!c) {
                        var1.q();
                        (new com.olziedev.playerauctions.utils.c.c(this, this.getFile(), 83073, "%prefix% &e" + this.getName() + " v%new%&b is out! You are still running &ev%current%&b!", (String)null)).b();
                        PluginMetrics._b.b(this, 8106, (var1x) -> {
                           var1x.addCustomChart(new PluginMetrics._d("auction_amount", () -> {
                              return var1.getPlayerAuctions((CommandSender)null).size();
                           }));
                           var1x.addCustomChart(new PluginMetrics._c("server_database_types", () -> {
                              return com.olziedev.playerauctions.b.d.e.get() ? "MySQL" : "SQLite";
                           }));
                        });
                     }
                  }
               }
            });
         }
      }
   }

   public void onDisable() {
      if (!c) {
         d var1 = com.olziedev.playerauctions.b.d.p();
         super.onDisable();

         try {
            var1.b((Runnable)null);
         } catch (Throwable var3) {
            var3.printStackTrace();
         }

      }
   }
}
