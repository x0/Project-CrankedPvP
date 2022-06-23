package net.crankedpvp.crankedmasks;

import lombok.Getter;
import net.crankedpvp.crankedmasks.listeners.MaskListener;
import net.crankedpvp.crankedmasks.struct.MasksRegister;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class CrankedMasks extends JavaPlugin {
    @Getter
    private static CrankedMasks instance;

    private MasksRegister masksRegister;


    @Override
    public void onEnable() {
        instance = this;
        //CrankedUtils.getInstance().getItemManager().registerCrankedItem(new MaskItem());

        this.masksRegister = new MasksRegister();
        this.masksRegister.initialize();

        PluginUtils.registerListeners(this, new MaskListener());
    }

    @Override
    public void onDisable() {
        instance = null;
    }
}
