package com.github.dolwian.discorddiarybot;

import net.dv8tion.jda.api.entities.channel.ChannelType;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class CommandListener extends ListenerAdapter {

    private final ChannelService channelService = new ChannelService();

    @Override
    public void onSlashCommandInteraction(
            SlashCommandInteractionEvent event
    ) {
        switch (event.getName()) {
            case "create": {
                String name = event.getOption("name").getAsString();

                Long categoryId = GuildSettingsRepository.getCategoryId(event.getGuild().getIdLong());

                channelService.createPrivateChannel(event.getMember(), name, categoryId);

                event.reply("Создание канала запущено").setEphemeral(true).queue();
                break;
            }
            case "set-category": {
                Long categoryId = event.getOption("category").getAsChannel().getIdLong();

                GuildSettingsRepository.updateCategory(event.getGuild().getIdLong(), categoryId);

                event.reply("Категория установлена").setEphemeral(true).queue();
                break;
            }
        }
    }

    @Override
    public void onMessageReceived(MessageReceivedEvent event)
    {
        if (event.isFromType(ChannelType.PRIVATE))
        {
            System.out.printf("[PM] %s: %s\n", event.getAuthor().getName(),
                    event.getMessage().getContentDisplay());
        }
        else
        {
            System.out.printf("[%s][%s] %s: %s\n", event.getGuild().getName(),
                    event.getChannel().getName(), event.getMember().getEffectiveName(),
                    event.getMessage().getContentDisplay());
        }
    }
}
