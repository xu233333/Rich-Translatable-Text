package xu_mod.rich_translatable_text;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import xu_mod.rich_translatable_text.Command.RegisterCommandsHandlers;

@Mod(RichTranslatableText.MODID)
public class RichTranslatableText
{
	public static final String MODID = "rich_translatable_text";
	public static final Logger LOGGER = LogUtils.getLogger();;

	public RichTranslatableText()
	{
		IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
		modEventBus.addListener(this::commonSetup);
	}

	private void commonSetup(final FMLCommonSetupEvent event)
	{
		MinecraftForge.EVENT_BUS.register(new RegisterCommandsHandlers());
	}
}
