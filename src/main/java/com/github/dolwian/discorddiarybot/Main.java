package com.github.dolwian.discorddiarybot;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.channel.ChannelType;
import net.dv8tion.jda.api.events.GenericEvent;
import net.dv8tion.jda.api.events.session.ReadyEvent;
import net.dv8tion.jda.api.hooks.EventListener;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

public class Main implements EventListener {
    static void main() throws InterruptedException {
        GuildSettingsRepository.create();

        String token = System.getenv("DISCORD_TOKEN");
        JDA jda = JDABuilder.createDefault(token)
                .addEventListeners(new CommandListener())
                .build();

        jda.awaitReady();

        jda.updateCommands()
                .addCommands(
                        Commands.slash(
                               "create",
                               "Создать канал"
                        ).addOption(
                                OptionType.STRING,
                                "name",
                                "Название",
                                true
                        ),

                        Commands.slash(
                                "set-category",
                                "Установить категорию для создания каналов"
                        ).addOptions(
                                new OptionData(
                                        OptionType.CHANNEL,
                                        "category",
                                        "Категория для создания каналов",
                                        true
                                ).setChannelTypes(ChannelType.CATEGORY)
                        )
                                .setDefaultPermissions(
                                        DefaultMemberPermissions.enabledFor(
                                                Permission.MANAGE_SERVER
                                        )
                                )
                ).queue();
    }

    @Override
    public void onEvent(GenericEvent event) {
        if (event instanceof ReadyEvent) {
            System.out.println("API is ready!");
        }
    }
}
