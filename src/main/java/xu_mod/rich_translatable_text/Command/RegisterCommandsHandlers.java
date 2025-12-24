package xu_mod.rich_translatable_text.Command;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;

@Mod.EventBusSubscriber
public class RegisterCommandsHandlers {
    @SubscribeEvent
    public void registerCommands(RegisterCommandsEvent event) {
        RegisterCommandsMain(event.getDispatcher());
    }

    public void RegisterCommandsMain(CommandDispatcher<CommandSourceStack> dispatcher) {
        RTTCommand.register(dispatcher);
    }
}
