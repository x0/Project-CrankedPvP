package net.crankedpvp.wildpvp.immune;

import net.crankedpvp.wildpvp.CagePvPPlugin;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ImmuneManager {
   private final CagePvPPlugin instance;
   private final List<Immune> immunes = new ArrayList();

   public ImmuneManager(CagePvPPlugin instance) {
      this.instance = instance;
   }

   public Immune createImmune(Player player) {
      Immune immune = new Immune(this.instance, player);
      this.immunes.add(immune);
      return immune;
   }

   public void removeImmune(Immune immune) {
      this.immunes.remove(immune);
   }

   public void removeImmune(Player player) {
      Iterator<Immune> immuneIterator = this.immunes.iterator();

      while(immuneIterator.hasNext()) {
         Immune immune = immuneIterator.next();
         if (immune.getPlayer().getUniqueId().equals(player.getUniqueId())) {
            immuneIterator.remove();
            break;
         }
      }

   }

   public Immune getImmune(Player player) {
      Iterator<Immune> var2 = this.immunes.iterator();

      Immune immune;
      do {
         if (!var2.hasNext()) {
            return null;
         }

         immune = var2.next();
      } while(!immune.getPlayer().getUniqueId().equals(player.getUniqueId()));

      return immune;
   }

   public boolean hasImmune(Player player) {
      return this.getImmune(player) != null;
   }
}
