package net.crankedpvp.loottable;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.loottable.commands.LootTableCommand;
import net.crankedpvp.loottable.data.LootTableManager;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.loottable.typeadapters.LootMapSerializer;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.gson.Gson;
import net.crankedpvp.storageutils.gson.reflect.TypeToken;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

@Getter
public class LootTablePlugin extends JavaPlugin {
    @Getter
    private static LootTablePlugin instance;
    private LootTableManager lootTableManager;
    private CommandManager commandManager;
    private final Type mapType = new TypeToken<Map<ItemStack, Double>>(){}.getType();
    private Gson gson;
    @Override
    public void onEnable() {
        instance = this;
        this.gson = StorageUtils.getInstance().getGson().newBuilder().registerTypeAdapter(mapType, new LootMapSerializer()).create();
        this.lootTableManager = new LootTableManager(this);
        lootTableManager.loadAll();
        this.commandManager = new CommandManager(this, true);
        registerCommandParameters();
        registerCommandCompletion();
        commandManager.register(new LootTableCommand());
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, ()-> {
            System.out.println("[LootTable] Started auto saving");
            lootTableManager.saveAll();
            System.out.println("[LootTable] Finished auto saving");

        }, 60L, 10*20*60);
    }

    @Override
    public void onDisable() {
        lootTableManager.saveAll();
        instance = null;
    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(LootTableType.class, argument -> {
            LootTableType type = LootTableType.valueOf(String.valueOf(argument));
            return new TypeResult(type, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#loottables", input -> Arrays.stream(LootTableType.values()).map(LootTableType::name).collect(Collectors.toList()));
    }
}
