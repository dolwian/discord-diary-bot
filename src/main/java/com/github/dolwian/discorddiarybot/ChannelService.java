package com.github.dolwian.discorddiarybot;

import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.channel.concrete.Category;

import java.util.EnumSet;

public class ChannelService {
    public void createPrivateChannel(Member creator, String name, Long categoryId) {
        Guild guild = creator.getGuild();

        Category category = guild.getCategoryById(categoryId);

        if (category == null) {
            return;
        }

        EnumSet<Permission> allowed = EnumSet.of(
                Permission.VIEW_CHANNEL,
                Permission.MESSAGE_SEND,
                Permission.MESSAGE_HISTORY,
                Permission.MANAGE_CHANNEL
        );

        EnumSet<Permission> denied = EnumSet.of(
                Permission.MESSAGE_SEND
        );

        category.createTextChannel(name)
                .addPermissionOverride(
                        guild.getPublicRole(),
                        null,
                        denied
                )
                .addPermissionOverride(
                        creator,
                        allowed,
                        null
                )
                .queue(
                        channel -> System.out.println(
                                "Created channel: " + channel.getName()
                        ),
                        error -> error.printStackTrace()
                );
    }
}
