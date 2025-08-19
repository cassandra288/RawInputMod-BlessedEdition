package world.maryt.rawinput.commands;

import world.maryt.rawinput.RawInputHandler;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;

import java.util.ArrayList;
import java.util.List;

public class ToggleCommand implements ICommand
{
    @Override
    public String getCommandName()
    {
        return "rawinput";
    }

    @Override
    public String getCommandUsage(ICommandSender sender)
    {
        return "/rawinput - Toggles raw input mode";
    }

    @Override
    public List<String> getCommandAliases()
    {
        return new ArrayList<>();
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args)
    {
        RawInputHandler.toggleRawInput(true);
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
