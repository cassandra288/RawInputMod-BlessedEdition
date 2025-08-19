package world.maryt.rawinput.commands;

import world.maryt.rawinput.RawInputHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.command.ICommand;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.command.ICommandSender;

import java.util.ArrayList;
import java.util.List;

public class RescanCommand implements ICommand
{
    @Override
    public String getCommandName()
    {
        return "rescan";
    }

    @Override
    public String getCommandUsage(ICommandSender sender)
    {
        return "/rescan - Rescans input devices";
    }

    @Override
    public List<String> getCommandAliases()
    {
        return new ArrayList<>();
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args)
    {
		RawInputHandler.getMouse("Rescan Command Fired");
        sender.addChatMessage(new ChatComponentText("Rescan complete!"));
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender sender)
    {
        return true;
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args)
    {
        return new ArrayList<>();
    }

    @Override
    public boolean isUsernameIndex(String[] args, int index)
    {
        return false;
    }

    @Override
    public int compareTo(Object o)
    {
        if (o instanceof ICommand) {
            return this.getCommandName().compareTo(((ICommand) o).getCommandName());
        }
        return 0;
    }
}
