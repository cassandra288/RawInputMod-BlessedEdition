package world.maryt.rawinput;


import world.maryt.rawinput.commands.RescanCommand;
import world.maryt.rawinput.commands.ToggleCommand;
import world.maryt.rawinput.config.Config;
import world.maryt.rawinput.keybinds.KeybindHandler;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.common.MinecraftForge;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = RawInput.MOD_ID, version = RawInput.VERSION, name = RawInput.MOD_NAME, acceptedMinecraftVersions = "[1.7.10]")
public class RawInput
{
  public static final String MOD_ID = Tags.MOD_ID;
	public static final String MOD_NAME = Tags.MOD_NAME;
  public static final String VERSION = Tags.VERSION;
	public static final Logger LOGGER = LogManager.getLogger(MOD_NAME);

	@SideOnly(Side.CLIENT)
	@EventHandler
	public void preInit(FMLPreInitializationEvent event) {
		Config.load(event.getSuggestedConfigurationFile());
		KeybindHandler.init();
	}

	@SideOnly(Side.CLIENT)
	@EventHandler
	public void init(FMLInitializationEvent event) {
		// If not enabled, this mod should register nothing.
			if (!Config.enableModFunction) {
					if (Config.disableReason.equals("forced")) LOGGER.info(MOD_NAME + "is disabled manually in config.");
					if (Config.disableReason.equals("notWindows")) LOGGER.info(MOD_NAME + "detected your operating system is not Windows and disabled itself. If you need this mod, set \"iNeedThisMod\" to true.");
					return;
			}
			
			LOGGER.info(MOD_NAME + "is enabled. Enjoy your smooth game control.");
			ClientCommandHandler.instance.registerCommand(new RescanCommand());
			ClientCommandHandler.instance.registerCommand(new ToggleCommand());
			Minecraft.getMinecraft().mouseHelper = new RawMouseHelper();
			MinecraftForge.EVENT_BUS.register(new KeybindHandler());
			FMLCommonHandler.instance().bus().register(new KeybindHandler());
			MinecraftForge.EVENT_BUS.register(new RawInputHandler());

			RawInputHandler.init();
	}
}
