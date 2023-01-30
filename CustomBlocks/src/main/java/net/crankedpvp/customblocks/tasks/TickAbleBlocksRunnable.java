package net.crankedpvp.customblocks.tasks;

import net.crankedpvp.customblocks.CustomBlocks;
import net.crankedpvp.customblocks.struct.CustomBlock;
import net.crankedpvp.customblocks.struct.abilities.TickAble;
import org.bukkit.scheduler.BukkitRunnable;

public class TickAbleBlocksRunnable extends BukkitRunnable {
    @Override
    public void run() {
        for (CustomBlock customBlock : CustomBlocks.getInstance().getCustomBlockManager().getCacheValues()) {
            if (customBlock instanceof TickAble) {
                ((TickAble) customBlock).onTick();
            }
        }
    }
}
