package com.github.dolwian.discorddiarybot;

import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;

import java.util.EnumSet;

public class ChannelService {
    public void createPrivateChannel(Member creator, String name) {
        Guild guild = creator.getGuild();

        EnumSet<Permission> allowed = EnumSet.of(
                Permission.VIEW_CHANNEL,
                Permission.MESSAGE_SEND,
                Permission.MESSAGE_HISTORY,
                Permission.MANAGE_CHANNEL
        );

        EnumSet<Permission> denied = EnumSet.of(
                Permission.MESSAGE_SEND
        );

        guild.createTextChannel(name)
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
