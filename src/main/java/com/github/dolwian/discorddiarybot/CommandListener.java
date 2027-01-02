package com.github.dolwian.discorddiarybot;

import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.channel.ChannelType;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.commands.OptionMapping;

public class CommandListener extends ListenerAdapter {

    private final ChannelService channelService = new ChannelService();

    @Override
    public void onSlashCommandInteraction(
            SlashCommandInteractionEvent event
    ) {
        switch (event.getName()) {
            case "create": {
                OptionMapping nameOption = event.getOption("name");

                if (nameOption == null) {
                    event.reply("Название канала не может быть пустым.").setEphemeral(true).queue();
                    break;
                }

                String name = nameOption.getAsString();

                Guild guild = event.getGuild();
                Member member = event.getMember();

                if (guild == null || member == null) {
                    event.reply("Команду можно использовать только на сервере.").setEphemeral(true).queue();
                    break;
                }

                Long categoryId = GuildSettingsRepository.getCategoryId(guild.getIdLong());

                if (categoryId == null) {
                    event.reply("Установите категорию перед созданием канала").setEphemeral(true).queue();
                    break;
                }

                channelService.createPrivateChannel(member, name, categoryId);

                event.reply("Создание канала запущено.").setEphemeral(true).queue();
                break;
            }
            case "set-category": {
                OptionMapping category = event.getOption("category");

                if (category == null) {
                    event.reply("Категория не найдена.").setEphemeral(true).queue();
                    break;
                }

                long categoryId = category.getAsChannel().getIdLong();

                Guild guild = event.getGuild();

                if (guild == null) {
                    event.reply("Команду можно использовать только на сервере.").setEphemeral(true).queue();
                    break;
                }

                GuildSettingsRepository.updateCategory(guild.getIdLong(), categoryId);

                event.reply("Категория установлена.").setEphemeral(true).queue();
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
