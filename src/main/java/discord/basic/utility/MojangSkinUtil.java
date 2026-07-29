package discord.basic.utility;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Base64;

import discord.basic.DiscordBasic;

public class MojangSkinUtil {

    private static final HttpClient client = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(5))
        .build();

    public static String getTextureUrl(String playerName) {
        try {
            String uuid = fetchUuid(playerName);
            if (uuid == null) return null;

            HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create("https://sessionserver.mojang.com/session/minecraft/profile/" + uuid))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();

            HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() != 200) return null;

            String body = res.body();
            String search = "\"value\":\"";
            int start = body.indexOf(search);
            if (start == -1) return null;
            start += search.length();
            int end = body.indexOf("\"", start);
            String encoded = body.substring(start, end);

            String decoded = new String(Base64.getDecoder().decode(encoded));
            String urlSearch = "\"url\":\"";
            int urlStart = decoded.indexOf(urlSearch);
            if (urlStart == -1) return null;
            urlStart += urlSearch.length();
            int urlEnd = decoded.indexOf("\"", urlStart);
            return decoded.substring(urlStart, urlEnd);
        } catch (Exception e) {
            DiscordBasic.getInstance().getLogger().warning("mojang skin fetch failed for " + playerName + ": " + e.getMessage());
            return null;
        }
    }

    private static String fetchUuid(String name) {
        try {
            HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create("https://api.mojang.com/users/profiles/minecraft/" + name))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();

            HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() != 200) return null;

            String body = res.body();
            String search = "\"id\":\"";
            int start = body.indexOf(search);
            if (start == -1) return null;
            start += search.length();
            int end = body.indexOf("\"", start);
            return body.substring(start, end);
        } catch (Exception e) {
            return null;
        }
    }
}
