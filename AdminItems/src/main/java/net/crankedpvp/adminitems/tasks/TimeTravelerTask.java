package net.crankedpvp.adminitems.tasks;

import net.crankedpvp.adminitems.language.Language;
import net.crankedpvp.crankedutils.struct.Hologram;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.apache.commons.codec.language.bm.Lang;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

public class TimeTravelerTask extends BukkitRunnable {
    private int duration;
    private Hologram hologram;
    private Player player;
    private Location spawnLocation;
    private ParticleBuilder particle;

    public TimeTravelerTask(int duration, Hologram hologram, Player player, Location spawnLocation) {
        this.duration = duration;
        this.hologram = hologram;
        this.player = player;
        this.spawnLocation = spawnLocation;
        this.particle = new ParticleBuilder(ParticleEffect.PORTAL, player.getLocation())
                .setAmount(200)
                .setOffsetY(1.5f)
                .setOffsetX(1.5f)
                .setOffsetZ(1.5f)
                .setSpeed(0.05f);
    }

    @Override
    public void run() {
        if (!player.isOnline()) {
            hologram.remove();
            this.cancel();
            return;
        }
        if (player.isDead()) {
            Language.TIME_TRAVEL_DIED.send(player);
            hologram.remove();
            this.cancel();
            return;
        }
        if (duration == 0) {
            Language.TIME_TRAVEL_ENDED.send(player);
            player.teleport(spawnLocation);
            player.playSound(player.getLocation(), Sound.PORTAL_TRIGGER, 10f, 1.4f);
            hologram.remove();
            this.cancel();
            return;
        }

        hologram.setLine(1, "&d&l * &fTime: &d" + duration + "s &7left");
        this.particle.setLocation(player.getLocation()).display(PVPUtils.getNearbyPlayers(player, 30));
        player.sendMessage(CC.translate(Language.TIME_TRAVEL_TIME.getMessage().replace("%time%", String.valueOf(duration))));
        duration--;

    }
}
