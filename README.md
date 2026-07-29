# DiscordBasic

A Paper 1.21.5 plugin that sends join, quit, death and chat messages to Discord via webhook embeds with player skin heads.

## build

run `build.bat` or `mvn clean package` - the jar will be in `build/`.

## usage

1. put the jar in `plugins/` and restart the server
2. set the webhook url: `/db webhook https://discord.com/api/webhooks/...`
3. test it: `/db test`

## commands

| command | description |
|---------|-------------|
| `/db webhook <url>` | set discord webhook url |
| `/db toggle` | enable/disable all messages |
| `/db onlinetoggle` | show/hide online count in join/quit |
| `/db chattoggle` | enable/disable chat logging |
| `/db test` | send a test message |
| `/db status` | show current settings |
| `/db join <message>` | set join message template |
| `/db quit <message>` | set quit message template |
| `/db death <message>` | set death message template |
| `/db chat <format>` | set chat log format |
| `/db reload` | reload config from disk |

## placeholders

`%player%`, `%world%`, `%online%`, `%time%`, `%message%`

## config

default config is created automatically at `plugins/DiscordBasic/config.yml`.

## skin head

player heads are rendered via mc-heads.net (uses mojang data)

## requirements

- paper 1.21.5
- java 21
