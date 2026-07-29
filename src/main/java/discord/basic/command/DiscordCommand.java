package discord.basic.command;

import discord.basic.DiscordBasic;
import discord.basic.utility.WebhookUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class DiscordCommand implements CommandExecutor {

    private final DiscordBasic plugin;

    public DiscordCommand(DiscordBasic plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 0) {
            sendUsage(sender);
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "reload" -> handleReload(sender);
            case "toggle" -> handleToggle(sender);
            case "onlinetoggle" -> handleOnlineToggle(sender);
            case "chattoggle" -> handleChatToggle(sender);
            case "test" -> handleTest(sender);
            case "status" -> handleStatus(sender);
            case "webhook" -> handleWebhook(sender, args);
            case "join" -> handleJoin(sender, args);
            case "quit" -> handleQuit(sender, args);
            case "death" -> handleDeath(sender, args);
            case "chat" -> handleChat(sender, args);
            default -> sendUsage(sender);
        }

        return true;
    }

    private void sendUsage(CommandSender sender) {
        sender.sendMessage(Component.text("--- DiscordBasic ---", NamedTextColor.GOLD));
        sender.sendMessage(Component.text("/db reload", NamedTextColor.YELLOW).append(Component.text(" - reload config", NamedTextColor.GRAY)));
        sender.sendMessage(Component.text("/db toggle", NamedTextColor.YELLOW).append(Component.text(" - enable/disable webhook", NamedTextColor.GRAY)));
        sender.sendMessage(Component.text("/db onlinetoggle", NamedTextColor.YELLOW).append(Component.text(" - show/hide online", NamedTextColor.GRAY)));
        sender.sendMessage(Component.text("/db chattoggle", NamedTextColor.YELLOW).append(Component.text(" - enable/disable chat log", NamedTextColor.GRAY)));
        sender.sendMessage(Component.text("/db test", NamedTextColor.YELLOW).append(Component.text(" - send test embed to discord", NamedTextColor.GRAY)));
        sender.sendMessage(Component.text("/db status", NamedTextColor.YELLOW).append(Component.text(" - show current settings", NamedTextColor.GRAY)));
        sender.sendMessage(Component.text("/db webhook <url>", NamedTextColor.YELLOW).append(Component.text(" - set webhook url", NamedTextColor.GRAY)));
        sender.sendMessage(Component.text("/db join <message>", NamedTextColor.YELLOW).append(Component.text(" - set join message", NamedTextColor.GRAY)));
        sender.sendMessage(Component.text("/db quit <message>", NamedTextColor.YELLOW).append(Component.text(" - set quit message", NamedTextColor.GRAY)));
        sender.sendMessage(Component.text("/db death <message>", NamedTextColor.YELLOW).append(Component.text(" - set death message", NamedTextColor.GRAY)));
        sender.sendMessage(Component.text("/db chat <format>", NamedTextColor.YELLOW).append(Component.text(" - set chat format", NamedTextColor.GRAY)));
    }

    private void handleReload(CommandSender sender) {
        plugin.loadConfig();
        sender.sendMessage(Component.text("config reloaded.", NamedTextColor.GREEN));
    }

    private void handleToggle(CommandSender sender) {
        boolean current = plugin.isWebhookEnabled();
        plugin.setWebhookEnabled(!current);
        plugin.getConfig().set("enabled", plugin.isWebhookEnabled());
        plugin.saveConfig();
        sender.sendMessage(Component.text("webhook " + (plugin.isWebhookEnabled() ? "enabled" : "disabled") + ".", NamedTextColor.GREEN));
    }

    private void handleOnlineToggle(CommandSender sender) {
        boolean current = plugin.isShowOnline();
        plugin.setShowOnline(!current);
        plugin.getConfig().set("show-online", plugin.isShowOnline());
        plugin.saveConfig();
        sender.sendMessage(Component.text("online count " + (plugin.isShowOnline() ? "shown" : "hidden") + " in join/quit.", NamedTextColor.GREEN));
    }

    private void handleTest(CommandSender sender) {
        if (plugin.getWebhookUrl().isEmpty()) {
            sender.sendMessage(Component.text("webhook url is not set.", NamedTextColor.RED));
            return;
        }
        sender.sendMessage(Component.text("sending test message...", NamedTextColor.YELLOW));
        boolean ok = WebhookUtil.test(plugin.getWebhookUrl());
        if (ok) {
            sender.sendMessage(Component.text("test message sent successfully!", NamedTextColor.GREEN));
        } else {
            sender.sendMessage(Component.text("test failed. check console for details.", NamedTextColor.RED));
        }
    }

    private void handleStatus(CommandSender sender) {
        sender.sendMessage(Component.text("--- DiscordBasic Status ---", NamedTextColor.GOLD));
        sender.sendMessage(Component.text("enabled: ", NamedTextColor.GRAY).append(
            Component.text(plugin.isWebhookEnabled(), plugin.isWebhookEnabled() ? NamedTextColor.GREEN : NamedTextColor.RED)));
        sender.sendMessage(Component.text("webhook: ", NamedTextColor.GRAY).append(
            Component.text(plugin.getWebhookUrl().isEmpty() ? "not set" : "set", NamedTextColor.WHITE)));
        sender.sendMessage(Component.text("show online: ", NamedTextColor.GRAY).append(
            Component.text(plugin.isShowOnline(), plugin.isShowOnline() ? NamedTextColor.GREEN : NamedTextColor.RED)));
        sender.sendMessage(Component.text("chat logging: ", NamedTextColor.GRAY).append(
            Component.text(plugin.isChatLoggingEnabled(), plugin.isChatLoggingEnabled() ? NamedTextColor.GREEN : NamedTextColor.RED)));
        sender.sendMessage(Component.text("join message: ", NamedTextColor.GRAY).append(
            Component.text(plugin.getJoinMessage(), NamedTextColor.WHITE)));
        sender.sendMessage(Component.text("quit message: ", NamedTextColor.GRAY).append(
            Component.text(plugin.getQuitMessage(), NamedTextColor.WHITE)));
        sender.sendMessage(Component.text("death message: ", NamedTextColor.GRAY).append(
            Component.text(plugin.getDeathMessage(), NamedTextColor.WHITE)));
        sender.sendMessage(Component.text("chat format: ", NamedTextColor.GRAY).append(
            Component.text(plugin.getChatFormat(), NamedTextColor.WHITE)));
    }

    private void handleWebhook(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage(Component.text("usage: /db webhook <url>", NamedTextColor.RED));
            return;
        }
        plugin.getConfig().set("webhook-url", args[1]);
        plugin.saveConfig();
        plugin.loadConfig();
        sender.sendMessage(Component.text("webhook url updated.", NamedTextColor.GREEN));
    }

    private void handleJoin(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage(Component.text("usage: /db join <message>", NamedTextColor.RED));
            return;
        }
        plugin.getConfig().set("messages.join", String.join(" ", java.util.Arrays.copyOfRange(args, 1, args.length)));
        plugin.saveConfig();
        plugin.loadConfig();
        sender.sendMessage(Component.text("join message updated.", NamedTextColor.GREEN));
    }

    private void handleQuit(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage(Component.text("usage: /db quit <message>", NamedTextColor.RED));
            return;
        }
        plugin.getConfig().set("messages.quit", String.join(" ", java.util.Arrays.copyOfRange(args, 1, args.length)));
        plugin.saveConfig();
        plugin.loadConfig();
        sender.sendMessage(Component.text("quit message updated.", NamedTextColor.GREEN));
    }

    private void handleDeath(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage(Component.text("usage: /db death <message>", NamedTextColor.RED));
            return;
        }
        plugin.getConfig().set("messages.death", String.join(" ", java.util.Arrays.copyOfRange(args, 1, args.length)));
        plugin.saveConfig();
        plugin.loadConfig();
        sender.sendMessage(Component.text("death message updated.", NamedTextColor.GREEN));
    }

    private void handleChat(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage(Component.text("usage: /db chat <format>", NamedTextColor.RED));
            return;
        }
        plugin.getConfig().set("chat-logging.format", String.join(" ", java.util.Arrays.copyOfRange(args, 1, args.length)));
        plugin.saveConfig();
        plugin.loadConfig();
        sender.sendMessage(Component.text("chat format updated.", NamedTextColor.GREEN));
    }

    private void handleChatToggle(CommandSender sender) {
        boolean current = plugin.isChatLoggingEnabled();
        plugin.setChatLoggingEnabled(!current);
        plugin.getConfig().set("chat-logging.enabled", plugin.isChatLoggingEnabled());
        plugin.saveConfig();
        sender.sendMessage(Component.text("chat logging " + (plugin.isChatLoggingEnabled() ? "enabled" : "disabled") + ".", NamedTextColor.GREEN));
    }
}
