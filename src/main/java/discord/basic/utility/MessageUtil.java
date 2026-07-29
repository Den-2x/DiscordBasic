package discord.basic.utility;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class MessageUtil {

    public static String format(String template, String player, String world, String message, int onlineCount) {
        return template
            .replace("%player%", player != null ? player : "Unknown")
            .replace("%world%", world != null ? world : "Unknown")
            .replace("%message%", message != null ? message : "")
            .replace("%online%", String.valueOf(onlineCount))
            .replace("%time%", currentTime());
    }

    public static String escapeJson(String raw) {
        return "\"" + raw
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\n", "\\n")
            .replace("\r", "\\r")
            .replace("\t", "\\t") + "\"";
    }

    public static String currentTime() {
        return DateTimeFormatter.ofPattern("HH:mm:ss")
            .withZone(ZoneId.systemDefault())
            .format(Instant.now());
    }

    public static String currentDate() {
        return DateTimeFormatter.ofPattern("yyyy-MM-dd")
            .withZone(ZoneId.systemDefault())
            .format(Instant.now());
    }
}
