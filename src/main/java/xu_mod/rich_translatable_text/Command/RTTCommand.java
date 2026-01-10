package xu_mod.rich_translatable_text.Command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.text.Text;


public class RTTCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("rich_translatable_text")
                        .then(Commands.literal("log_test_text").executes(RTTCommand::LogTestText)
                )
        );
    }

    private static int LogTestText(CommandContext<CommandSourceStack> commandContext) throws CommandSyntaxException {
        commandContext.getSource().sendSystemMessage(Text.translatable("text.rich_translatable_text.test_lang_A"));
        commandContext.getSource().sendSystemMessage(Text.translatable("text.rich_translatable_text.test_lang_B", "test"));
        return 1;
    }

}
