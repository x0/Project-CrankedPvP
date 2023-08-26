package net.crankedpvp.crankedcore;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.reflect.FieldAccessException;
import lombok.Getter;
import lombok.Setter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import net.crankedpvp.crankedcore.commands.*;
import net.crankedpvp.crankedcore.data.CrankedUserManager;
import net.crankedpvp.crankedcore.hotfix.CitizensReload;
import net.crankedpvp.crankedcore.items.IceWandItem;
import net.crankedpvp.crankedcore.items.MagicalLavaBucketItem;
import net.crankedpvp.crankedcore.items.MagicalWaterBucketItem;
import net.crankedpvp.crankedcore.items.SandWandItem;
import net.crankedpvp.crankedcore.language.LanguageHandler;
import net.crankedpvp.crankedcore.listeners.*;
import net.crankedpvp.crankedcore.managers.CommandBlockerManager;
import net.crankedpvp.crankedcore.managers.GiveAwayManager;
import net.crankedpvp.crankedcore.managers.HelmetSkinManager;
import net.crankedpvp.crankedcore.managers.StaffChatManager;
import net.crankedpvp.crankedcore.struct.crystals.EnchantEnum;
import net.crankedpvp.crankedcore.struct.gifts.Gift;
import net.crankedpvp.crankedcore.struct.kits.KitManager;
import net.crankedpvp.crankedcore.struct.netherpvp.NetherPvPQueueManager;
import net.crankedpvp.crankedcore.struct.reboot.Reboot;
import net.crankedpvp.crankedcore.struct.typeadapters.GiftAdapterSerializer;
import net.crankedpvp.crankedcore.struct.typeadapters.GiftsListAdapterSerializer;
import net.crankedpvp.crankedcore.tasks.AutoBroadcastTask;
import net.crankedpvp.crankedcore.tasks.ProxyPatchTask;
import net.crankedpvp.crankedcore.utils.ConfigManager;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.gson.Gson;
import net.crankedpvp.storageutils.gson.reflect.TypeToken;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

import java.lang.reflect.Type;
import java.util.List;

@Getter
public class CrankedCore extends JavaPlugin {

    private final Type itemstackListType = new TypeToken<List<ItemStack>>(){}.getType();
    private final Type giftListType = new TypeToken<List<Gift>>(){}.getType();

    private LanguageHandler languageHandler;
    private Economy economy;
    private StaffChatManager staffChatManager;
    private CommandManager commandManager;
    private CrankedUserManager crankedUserManager;
    private AutoBroadcastTask autoBroadcastTask;
    private CommandBlockerManager commandBlockerManager;
    private ProtocolManager protocolManager;
    private ConfigManager configManager;
    private KitManager kitManager;
    private HelmetSkinManager helmetSkinManager;
    private GiveAwayManager giveAwayManager;
    private NetherPvPQueueManager netherPvPQueueManager;
    @Setter
    private ProxyPatchTask proxyPatchTask;

    private Gson gson;

    @Setter
    private Reboot reboot;

    @Getter
    private static CrankedCore instance;

    public void onEnable() {
        instance = this;

        this.gson = StorageUtils.getInstance()
                .getGson()
                .newBuilder()
                //.registerTypeAdapter(Gift.class, new GiftAdapterDeserializer()).setLenient()
                .registerTypeAdapter(Gift.class, new GiftAdapterSerializer()).setLenient()
                .registerTypeAdapter(this.giftListType, new GiftsListAdapterSerializer()).setLenient()
                //.registerTypeAdapter(this.giftListType, new GiftsListAdapterDeserializer()).setLenient()
                .create();

        this.commandManager = new CommandManager(this);
        this.languageHandler = new LanguageHandler(this);
        this.languageHandler.load();
        this.staffChatManager = new StaffChatManager();
        this.crankedUserManager = new CrankedUserManager(this);
        this.commandBlockerManager = new CommandBlockerManager(this);
        this.kitManager = new KitManager();
        this.kitManager.loadAll();
        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();
        this.commandBlockerManager.loadCommands(this);
        this.giveAwayManager = new GiveAwayManager(this);
        this.netherPvPQueueManager = new NetherPvPQueueManager(this);

        this.setupEconomy();
        this.registerCommands();
        this.registerListeners();
        this.crankedUserManager.loadAll();
        this.autoBroadcastTask = new AutoBroadcastTask(this);
        this.autoBroadcastTask.setupMessages();
        this.autoBroadcastTask.runTaskTimerAsynchronously(this, 2, 90*20);

        this.proxyPatchTask = new ProxyPatchTask();
        this.proxyPatchTask.runTaskTimer(this, 80L, 20L);
        this.protocolFix();

        this.getServer().getScheduler().runTaskLater(this, CitizensReload::reloadCitizens, 8 * 20L);

        this.helmetSkinManager = new HelmetSkinManager();
        this.helmetSkinManager.load(this);

        StarItemsAPI.addItemToStarItemsUI(ArmorSetRegister.getInstance().getArmorSetFromID("spectre").buildHeroicArmorUpgrade(100));
        StarItemsAPI.addItemToStarItemsUI(ArmorSetRegister.getInstance().getArmorSetFromID("spectre").buildHeroicWeaponUpgrade(100));
        StarItemsAPI.addItemToStarItemsUI(ArmorSetRegister.getInstance().getArmorSetFromID("spectre").buildHeroicHookUpgrade(100));

        ProtocolLibrary.getProtocolManager().addPacketListener(
                new PacketAdapter(this, ListenerPriority.NORMAL, PacketType.Play.Server.NAMED_SOUND_EFFECT) {
                    @Override
                    public void onPacketSending(PacketEvent event) {
                        if (event.getPacketType() == PacketType.Play.Server.NAMED_SOUND_EFFECT) {
                            Sound sound = event.getPacket().getSoundEffects().read(0);
                            if(sound == Sound.ANVIL_LAND || sound == Sound.ANVIL_USE || sound == Sound.ANVIL_BREAK) {
                                event.setCancelled(true);
                            }
                        }
                    }
                });
    }

    public void onDisable() {
        crankedUserManager.saveAll();
        this.commandBlockerManager.saveCommands(this);
        this.helmetSkinManager.unload();
        instance = null;
    }

    private void registerListeners() {
        PluginUtils.registerListeners(this,
                new NetherPvpListener(this),
                new ChatListener(this),
                new AntiBoatListener(),
                new AntiMinecartListener(),
                new AntiBookEnchantListener(),
                new AlwaysSunnyListener(),
                new AntiBedListener(),
                new AntiBlockGlitchListener(),
                new AntiDroppedItemRemoveListener(),
                new AntiDrownListener(),
                new AntiFallDamageListener(),
                new AntiHopperListener(),
                new AntiMinecartListener(),
                new AntiSlimeSplitListener(),
                new NoHungerListener(),
                new AutoFlyListener(),
                new ExpBottleListener(),
                new MoneyNoteListener(),
                new EnderpearlStackListener(),
                new MOTDListener(),
                new WarzoneClaimListener(),
                new KillTitleMessageListener(),
                new BlockCommandListener(),
                new ServerStatsListener(),
                new GoldenAppleSicknessListener(),
                new FirstJoinListener(this),
                new WarpAliasListener(),
                new CrystalListener(),
                new AntiDoorHitListener(),
                new SandWandItem(this),
                new NetherDamageListener(),
                new IceWandItem(),
                new MagicalLavaBucketItem(this),
                new MagicalWaterBucketItem(),
                new ProtectLootListener(this),
                new WarpCommandListener(),
                new AntiBrewingStandListener(),
                new LuckpermsRankFixListener(),
                new LastHitListener(),
                new AntiSlowInVanishListener(),
                new ResetSpeedOnJoinListener()
        );

    }

    private void registerCommands() {
        this.commandManager.getParameterHandler().register(EnchantEnum.class, argument -> {
            EnchantEnum enchantEnum = EnchantEnum.valueOf(String.valueOf(argument).toUpperCase());
            return new TypeResult(enchantEnum, argument);
        });

        this.commandManager.register(new NetherPvPCommand(this));
        this.commandManager.register(new BlessCommand(this));
        this.commandManager.register(new InvseeCommand(this));
        this.commandManager.register(new StaffChatCommand(this));
        this.commandManager.register(new GodsetCommand(this));
        this.commandManager.register(new ChatColorCommand(this));
        this.commandManager.register(new AdminCoreCommand());
        this.commandManager.register(new ExpBottleCommand());
        this.commandManager.register(new WithdrawCommand());
        this.commandManager.register(new NearCommand(this));
        this.commandManager.register(new RenameCommand());
        this.commandManager.register(new LoreCommand());
        this.commandManager.register(new ClearInventoryCommand(this));
        this.commandManager.register(new GiveallCommand());
        this.commandManager.register(new BlockCommandCommand(this));
        this.commandManager.register(new HealCommand());
        this.commandManager.register(new AdminKitCommand(this));
        this.commandManager.register(new CheckNBTCommand());
        this.commandManager.register(new KitCommand());
        this.commandManager.register(new PotsCommand());
        this.commandManager.register(new CrystalCommand());
        this.commandManager.register(new SandWandCommand());
        this.commandManager.register(new IceWandCommand());
        this.commandManager.register(new MagicalLavaBucketCommand());
        this.commandManager.register(new MagicalWaterBucketCommand());
        this.commandManager.register(new RebootCommand(this));
        this.commandManager.register(new GiveAwayCommand());
        this.commandManager.register(new BroadcastCommand());
        this.commandManager.register(new ListCommand());
        this.commandManager.register(new DiscordCommand());
        this.commandManager.register(new AdminItemsCommand(this));
        this.commandManager.register(new LFFCommand());
        this.commandManager.register(new DebugPlayerCommand());
        this.commandManager.register(new GiftCommand(this));
        this.commandManager.register(new GiftsCommand());
        this.commandManager.register(new SpawnerShopCommand());
        this.commandManager.register(new CrankedStatsCommand());
        this.commandManager.register(new RainbowifyCommand());
        this.commandManager.register(new ProxyPatchCommand(this));
        this.commandManager.register(new FixCommand(this));


    }

    private void setupEconomy() {
        RegisteredServiceProvider<Economy> provider = Bukkit.getServicesManager().getRegistration(Economy.class);
        if (provider != null) {
            this.economy = provider.getProvider();
        }
    }

    public void protocolFix() {
        this.protocolManager = ProtocolLibrary.getProtocolManager();
        this.protocolManager.addPacketListener(new PacketAdapter(this, ListenerPriority.NORMAL, PacketType.Play.Client.TAB_COMPLETE) {

            public void onPacketReceiving(PacketEvent event) {
                if (event.getPacketType() == PacketType.Play.Client.TAB_COMPLETE) {
                    if (event.getPlayer().isOp()) return;

                    try {
                        PacketContainer packet = event.getPacket();
                        String message = packet.getSpecificModifier(String.class).read(0).toLowerCase();
                        if (message.startsWith("/?") && !message.contains("  ") || message.startsWith("/") && !message.contains(" ")
                                || message.startsWith("/help") && !message.contains("  ") || message.startsWith("/ver") && !message.contains("  ")
                                || message.startsWith("/bukkit") && !message.contains("  ")) {
                            event.setCancelled(true);
                        }
                    } catch (FieldAccessException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }
}
