package com.ryderbelserion.chatterbox.api.configs.types.keys;

import com.ryderbelserion.chatterbox.api.enums.messages.State;
import com.ryderbelserion.fusion.paper.config.annotations.Comment;
import com.ryderbelserion.fusion.paper.config.properties.builders.CommentsBuilder;
import com.ryderbelserion.fusion.paper.config.properties.interfaces.IPropertyHolder;
import com.ryderbelserion.fusion.paper.config.properties.objects.EnumProperty;
import com.ryderbelserion.fusion.paper.config.properties.objects.interfaces.Property;
import org.jspecify.annotations.NonNull;
import java.util.List;

import static com.ryderbelserion.fusion.paper.config.properties.PropertyBuilder.newEnumProperty;
import static com.ryderbelserion.fusion.paper.config.properties.PropertyBuilder.newProperty;

public class RootKeys implements IPropertyHolder {

    @Override
    public void registerComments(@NonNull final CommentsBuilder configuration) {
        final List<String> deprecation = List.of(
                " ",
                "Warning: This section is subject to change so it is considered deprecated.",
                "This is your warning before the change happens. Please read the latest changelogs",
                " "
        );

        configuration.setComment(List.of(
                "Support: The prefix that appears in front of commands!",
                "Github: https://github.com/ryderbelserion",
                " ",
                "Issues: https://github.com/ryderbelserion/ChatterBox/issues",
                "Features: https://github.com/ryderbelserion/ChatterBox/issues",
                " "
        ), "root");

        configuration.setComment("Settings related to CompletableFutures", "root", "futures");
    }

    @Comment("The prefix that appears in front of commands!")
    public static final Property<String> command_prefix = newProperty(" <gold>ChatterBox <reset>", "root", "prefix");

    @Comment("""
            This option will tell the plugin to send all messages as action bars or messages in chat.
            
            send_message -> sends messages in chat.
            send_actionbar -> sends messages in actionbar
            
            """)
    public static final EnumProperty<State> message_state = newEnumProperty(State.class, State.send_message, "root", "message-state");

    @Comment("""
            The name of the server, used for internal identification when running database/cache calls
            
            The first thing you should do when you set this plugin up is to change this to the gamemode of your server.
            
            If you do not change it and add more servers to your network, there will be database complications.
            
            After you change it, you better like it because you are stuck with it, You must restart your server after changing this.
            """)
    public static final Property<String> server_name = newProperty("global", "root", "server-name");

    @Comment("The timezone for the plugin.")
    public static final Property<String> timezone = newProperty("America/New_York", "root", "timezone");

    @Comment("""
            ChatterBox runs certain functions off the main thread using what we call CompletableFutures which is specifically important for Minecraft.
            
            By default, every CompletableFuture when running database queries or insertions, it has a default timeout of 10 seconds.
            If you notice any issues, You can increase this value, and by default without this. CompletableFutures do not expire technically, so have fun.
            Do not decrease this lower than 10 if you don't know what your doing, some futures can take a while.
            
            If you ignore all these warnings, I've given you the tool to shoot yourself in the foot.
            """)
    public static final Property<Integer> future_timeout = newProperty(10, "root", "futures", "timeout");

}