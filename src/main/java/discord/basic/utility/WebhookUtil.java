package discord.basic.utility;

import discord.basic.DiscordBasic;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;

public class WebhookUtil {

    public static void send(String url, String message) {
        if (url == null || url.isEmpty()) {
            DiscordBasic.getInstance().getLogger().warning("webhook url is empty, cannot send message");
            return;
        }

        String json = "{\"content\":" + MessageUtil.escapeJson(message) + "}";
        post(url, json);
    }

    public static void sendEmbed(String url, String title, String description, int color, String thumbnailUrl, String footerText) {
        if (url == null || url.isEmpty()) return;

        StringBuilder json = new StringBuilder();
        json.append("{\"embeds\":[{");
        json.append("\"title\":").append(MessageUtil.escapeJson(title)).append(",");
        json.append("\"description\":").append(MessageUtil.escapeJson(description)).append(",");
        json.append("\"color\":").append(color);
        if (thumbnailUrl != null && !thumbnailUrl.isEmpty()) {
            json.append(",\"thumbnail\":{\"url\":").append(MessageUtil.escapeJson(thumbnailUrl)).append("}");
        }
        if (footerText != null && !footerText.isEmpty()) {
            json.append(",\"footer\":{\"text\":").append(MessageUtil.escapeJson(footerText)).append("}");
        }
        json.append("}]}");

        post(url, json.toString());
    }

    public static boolean test(String url) {
        if (url == null || url.isEmpty()) {
            DiscordBasic.getInstance().getLogger().warning("webhook url is empty, test failed");
            return false;
        }

        String json = "{\"content\":\":test_tube: test message from DiscordBasic\"}";

        try {
            HttpURLConnection conn = (HttpURLConnection) URI.create(url).toURL().openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes());
                os.flush();
            }

            int code = conn.getResponseCode();
            conn.disconnect();
            return code == 204;
        } catch (Exception e) {
            DiscordBasic.getInstance().getLogger().warning("webhook test failed: " + e.getMessage());
            return false;
        }
    }

    private static void post(String url, String json) {
        try {
            HttpURLConnection conn = (HttpURLConnection) URI.create(url).toURL().openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes());
                os.flush();
            }

            int code = conn.getResponseCode();
            conn.disconnect();

            if (code == 204) {
                DiscordBasic.getInstance().getLogger().fine("webhook sent successfully");
            } else {
                DiscordBasic.getInstance().getLogger().warning("webhook returned code " + code);
            }
        } catch (Exception e) {
            DiscordBasic.getInstance().getLogger().warning("failed to send webhook: " + e.getMessage());
        }
    }
}
