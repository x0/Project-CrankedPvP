package net.crankedpvp.crankedenchants.gkits.users;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;

public class UserManager {

    private final Map<UUID,User> userMap = new ConcurrentHashMap<>();
    private final CrankedEnchants plugin;
    private final File dataDir;

    public UserManager(CrankedEnchants plugin) {
        this.plugin = plugin;
        dataDir = new File(plugin.getDataFolder(),"users/");
    }

    public void loadAll() {
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            getUserOrCreate(player.getUniqueId());
        }
    }

    public void saveAll() {
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }
        for (Player player : Bukkit.getOnlinePlayers()) {
            save(player.getUniqueId()).join();
        }
    }

    public CompletableFuture<User> loadUser(UUID uuid) {
        return CompletableFuture.supplyAsync(() -> {
            File file = new File(dataDir,uuid+".json");
            try (FileReader reader = new FileReader(file)) {
                User user = plugin.getGson().fromJson(reader, User.class);
                if (user == null) {
                    return null;
                }
                user.setUuid(uuid);
                return user;
            } catch (IOException e) {
                throw new CompletionException(e);
            }
        });
    }

    public CompletableFuture<User> loadCacheUser(UUID uuid) {
        return this.loadUser(uuid)
                .thenApply(user -> {
                    if (user != null) {
                        userMap.put(uuid, user);
                    }
                    return user;
                });
    }

    public User getUser(UUID uuid) {
        User user = userMap.get(uuid);
        if (user == null) {
            try {
                return this.loadCacheUser(uuid).get();
            } catch (InterruptedException | ExecutionException e) {
                return null;
            }
        }
        return user;
    }

    public User getUserOrCreate(UUID uuid) {
        User user = this.getUser(uuid);
        if (user == null) {
            user = new User(new HashMap<>());
            userMap.put(uuid,user);
        }
        return user;
    }

    public CompletableFuture<Void> save(UUID uuid) {
        return CompletableFuture.runAsync(() -> {
            File file = new File(dataDir,uuid + ".json");
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            User user = getUserOrCreate(uuid);
            String jsonString = plugin.getGson().toJson(user);
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(jsonString);
                writer.flush();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }
}
