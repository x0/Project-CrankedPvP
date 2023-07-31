package net.crankedpvp.factionlogs.utils;

import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.factionlogs.enums.LogType;
import net.crankedpvp.factionlogs.struct.FactionLog;
import org.bukkit.entity.Player;

import javax.net.ssl.HttpsURLConnection;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HastebinUtils {

    private static final DateTimeFormatter DATE_FORMATED = DateTimeFormatter.ofPattern("EEE, MMM dd | HH:mm");
    private static final Map<String, Long> clickCooldown = new HashMap<>();
    private static final String REQUEST_URL = "https://hastebin.com/documents";


    public static String post(String text, boolean raw) throws IOException {
        byte[] postData = text.getBytes(StandardCharsets.UTF_8);
        int postDataLength = postData.length;

        URL url = new URL(REQUEST_URL);
        HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
        conn.setDoOutput(true);
        conn.setInstanceFollowRedirects(false);
        conn.setRequestMethod("POST");
        conn.setRequestProperty("User-Agent", "Hastebin Java Api");
        conn.setRequestProperty("content-type", "text/plain");
        conn.setRequestProperty("Authorization", "Bearer 2614226daf8202446aba715e2b25cdf80e38fd0fe35c758eaacad03a9198dc6cc2f76a7cabd09fd937e6f3fc7dc24dd36120432df2a1212c7ee8e014497cad59");
        conn.setRequestProperty("Content-Length", Integer.toString(postDataLength));
        conn.setUseCaches(false);

        String response = null;
        DataOutputStream wr;
        try {
            wr = new DataOutputStream(conn.getOutputStream());
            wr.write(postData);
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            response = reader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }

        assert response != null;
        if (response.contains("\"key\"")) {
            response = response.substring(response.indexOf(":") + 2, response.length() - 2);

            String postURL = raw ? "https://hastebin.com/raw/" : "https://hastebin.com/share/";
            response = postURL + response;
        }

        return response;
    }

    public static void sendLog(Player sender, String factionId, LogType logType, boolean raw) {
        long msCooldown = 300000;
        if (clickCooldown.containsKey(factionId) && !sender.isOp()) {
            if (clickCooldown.get(factionId) + msCooldown > System.currentTimeMillis()) {
                sender.sendMessage(CC.translate("&a&lFactions &8" + Arrow.arrow()  + " &cError&8: &7Your faction recently generated an f log URL, please wait another &7" + TimeDateUtils.fancy((clickCooldown.get(factionId) + msCooldown) - System.currentTimeMillis())));
                return;
            }
        }
        clickCooldown.put(factionId, System.currentTimeMillis());
        sender.sendMessage(CC.translate("&a&lFactions &8" + Arrow.arrow()  + " &7Generating " + logType.getDisplayName() + " faction logs..."));

        LocalDateTime localDateTime = LocalDateTime.now(ZoneId.of("America/New_York"));
        String date = localDateTime.format(DATE_FORMATED);
        StringBuilder text = new StringBuilder();
        text.append(logType.getDisplayName()).append(" Generated on ").append(date).append(" (EST)").append(" for faction ").append(FactionUtils.getFactionById(factionId).getTag()).append("\n");
        List<FactionLog> factionLogsList = FactionsLogsAPI.getFactionLogs(factionId, logType);
        for (FactionLog factionLog : factionLogsList) {
            text.append(" ").append(factionLog.toString()).append("\n");
        }


        try {
            String url = post(text.toString(), raw);
            sender.sendMessage(CC.translate("&a&lFactions &8" + Arrow.arrow()  + " &7" + logType.getDisplayName() + " &7(Logs URL): &a&n" + url));
        } catch (IOException e) {
            sender.sendMessage(CC.translate("&a&lFactions &8" + Arrow.arrow()  + " &cError&8: &eAn error occurred, please try again!"));
            e.printStackTrace();
        }
    }

}