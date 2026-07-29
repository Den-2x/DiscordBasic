package discord.basic;

import discord.basic.command.DiscordCommand;
import discord.basic.listener.ChatListener;
import discord.basic.listener.DeathListener;
import discord.basic.listener.PlayerListener;
import org.bukkit.plugin.java.JavaPlugin;

public class DiscordBasic extends JavaPlugin {

    private static DiscordBasic instance;
    private String webhookUrl;
    private String joinMessage;
    private String quitMessage;
    private String deathMessage;
    private String chatFormat;
    private boolean webhookEnabled;
    private boolean chatLoggingEnabled;
    private boolean showOnline;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();
        loadConfig();

        getServer().getPluginManager().registerEvents(new PlayerListener(), this);
        getServer().getPluginManager().registerEvents(new DeathListener(), this);
        getServer().getPluginManager().registerEvents(new ChatListener(), this);

        DiscordCommand executor = new DiscordCommand(this);
        getCommand("discordbasic").setExecutor(executor);

        getLogger().info("DiscordBasic has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("DiscordBasic has been disabled!");
    }

    public void loadConfig() {
        reloadConfig();
        webhookUrl = getConfig().getString("webhook-url", "");
        joinMessage = getConfig().getString("messages.join", ":heavy_plus_sign: **%player%** joined the game");
        quitMessage = getConfig().getString("messages.quit", ":heavy_minus_sign: **%player%** left the game");
        deathMessage = getConfig().getString("messages.death", ":skull: %message%");
        chatFormat = getConfig().getString("chat-logging.format", ":speech_balloon: **%player%**: %message%");
        webhookEnabled = getConfig().getBoolean("enabled", true);
        chatLoggingEnabled = getConfig().getBoolean("chat-logging.enabled", false);
        showOnline = getConfig().getBoolean("show-online", true);
    }

    public static DiscordBasic getInstance() {
        return instance;
    }

    public String getWebhookUrl() {
        return webhookUrl;
    }

    public String getJoinMessage() {
        return joinMessage;
    }

    public String getQuitMessage() {
        return quitMessage;
    }

    public String getDeathMessage() {
        return deathMessage;
    }

    public String getChatFormat() {
        return chatFormat;
    }

    public boolean isWebhookEnabled() {
        return webhookEnabled;
    }

    public boolean isChatLoggingEnabled() {
        return chatLoggingEnabled;
    }

    public boolean isShowOnline() {
        return showOnline;
    }

    public void setWebhookEnabled(boolean webhookEnabled) {
        this.webhookEnabled = webhookEnabled;
    }

    public void setChatLoggingEnabled(boolean chatLoggingEnabled) {
        this.chatLoggingEnabled = chatLoggingEnabled;
    }

    public void setShowOnline(boolean showOnline) {
        this.showOnline = showOnline;
    }
}
