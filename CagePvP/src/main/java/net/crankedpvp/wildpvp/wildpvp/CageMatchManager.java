package net.crankedpvp.wildpvp.wildpvp;

import net.crankedpvp.wildpvp.CagePvPPlugin;
import org.bukkit.Chunk;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CageMatchManager {
   private final CagePvPPlugin instance;
   private List<CageMatch> cageMatches = new ArrayList();

   public CageMatchManager(CagePvPPlugin instance) {
      this.instance = instance;
   }

   public void onDisable() {

      for(CageMatch cageMatch : this.cageMatches) {
         cageMatch.hideBorder(cageMatch.getCreator());
         if(cageMatch.hasJoined()) {
            cageMatch.teleportToJoinLocation(cageMatch.getJoined());
            cageMatch.hideBorder(cageMatch.getJoined());
         }
      }

   }

   public CageMatch createWildPvP(Player player, boolean teleport) {
      CageMatch cageMatch = new CageMatch(this.instance, player, player.getLocation().clone());
      if (teleport) {
         cageMatch.teleport(player);
      }

      this.cageMatches.add(cageMatch);
      return cageMatch;
   }

   public void removeWildPvP(CageMatch cageMatch) {
      this.cageMatches.remove(cageMatch);
   }

   public CageMatch getWildPvP(Player player) {
      Iterator var2 = this.cageMatches.iterator();

      CageMatch cageMatch;
      do {
         if (!var2.hasNext()) {
            return null;
         }

         cageMatch = (CageMatch)var2.next();
      } while(!cageMatch.isCreator(player) && !cageMatch.isJoined(player));

      return cageMatch;
   }

   public boolean hasWildPvP(Player player) {
      return this.getWildPvP(player) != null;
   }

   public CageMatch getWildPvP(Chunk chunk) {
      Iterator var2 = this.cageMatches.iterator();

      CageMatch cageMatch;
      do {
         if (!var2.hasNext()) {
            return null;
         }

         cageMatch = (CageMatch)var2.next();
      } while(cageMatch.getChunk().getX() != chunk.getX() || cageMatch.getChunk().getZ() != chunk.getZ());

      return cageMatch;
   }

   public boolean hasWildPvP(Chunk chunk) {
      return this.getWildPvP(chunk) != null;
   }

   public List<CageMatch> getActiveWildPvPs() {
      List<CageMatch> activeCageMatches = new ArrayList();

      for(CageMatch cageMatch : this.cageMatches) {
         if(cageMatch.hasJoined()) {
            activeCageMatches.add(cageMatch);
         }
      }

      return activeCageMatches;
   }

   public List<CageMatch> getPendingWildPvPs() {
      List<CageMatch> pendingCageMatches = new ArrayList();

      for(CageMatch cageMatch : this.cageMatches) {
         if(!cageMatch.hasJoined()) {
            pendingCageMatches.add(cageMatch);
         }
      }

      return pendingCageMatches;
   }

   public List<CageMatch> getWildPvPs() {
      return this.cageMatches;
   }
}
