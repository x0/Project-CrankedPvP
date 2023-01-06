package net.crankedpvp.showcase;

import com.google.gson.reflect.TypeToken;
import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.showcase.commands.ShowcaseCommand;
import net.crankedpvp.showcase.data.ShowcaseItem;
import net.crankedpvp.showcase.data.ShowcaseManager;
import net.crankedpvp.showcase.typeadapter.ShowcaseItemSerializer;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.gson.Gson;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.lang.reflect.Type;
import java.util.List;

@Getter
public class ShowcasePlugin extends JavaPlugin {

    @Getter
    public static ShowcasePlugin instance;

    private final Type listType = new TypeToken<List<ShowcaseItem>>(){}.getType();

    private ShowcaseManager showcaseManager;
    private CommandManager commandManager;
    private Gson gson;

    public void onEnable() {
        instance = this;

        this.gson = StorageUtils.getInstance()
                .getGson()
                .newBuilder()
                .registerTypeAdapter(this.listType, new ShowcaseItemSerializer()).setLenient()
                .create();

        this.showcaseManager = new ShowcaseManager(this);
        this.showcaseManager.loadAll();
        this.commandManager = new CommandManager(this, false);
        this.commandManager.register(new ShowcaseCommand());
        Bukkit.getScheduler().runTaskTimerAsynchronously(this, ()-> {
            showcaseManager.saveAll();
        }, 40L, 10*60*20);
    }

    public void onDisable() {
        this.showcaseManager.saveAll();
        instance = null;
    }
}
