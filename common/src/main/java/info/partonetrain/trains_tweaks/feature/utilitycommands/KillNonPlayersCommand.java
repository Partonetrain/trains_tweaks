package info.partonetrain.trains_tweaks.feature.utilitycommands;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import info.partonetrain.trains_tweaks.Constants;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class KillNonPlayersCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(((Commands.literal("kill_non_players").requires((commandSourceStack) -> {
            return commandSourceStack.hasPermission(2);
        })).executes((commandContext) -> {
            return killNonPlayers((CommandSourceStack)commandContext.getSource());
        })));
    }

    private static int killNonPlayers(CommandSourceStack source) {
        try {
            //copy first: removing an entity modifies the map behind getAllEntities(), which breaks iterating over it
            List<Entity> targets = Lists.newArrayList(source.getLevel().getAllEntities());

            int count = 0;
            for (Entity e : targets) {
                if (!e.isRemoved() && ! (e instanceof Player))
                {
                    //Constants.LOG.info("killing " + e.getType().getDescription().getString() + " (" + e.getStringUUID() + ")");
                    //Constants.LOG.info(count + " ");
                    if(e.getType().is(Constants.CONVENTION_BOSSES)){
                        e.kill(); //bosses might have other code attached to them, ex: ender dragon, so removing can cause issues
                    }
                    else{
                        e.remove(Entity.RemovalReason.DISCARDED);
                    }
                    count++;
                }
            }
            //removing some entities drops items (ex: chest minecarts), so discard those too
            for (Entity e : Lists.newArrayList(source.getLevel().getAllEntities())) {
                if (e instanceof ItemEntity) {
                    e.discard();
                }
            }
            int finalCount = count;
            source.sendSuccess(() -> {
                return Component.translatable("commands.trains_tweaks.kill_non_players.success", finalCount);
            }, true);
            return count;
        }
        catch (Exception e){
            Constants.LOG.info(e.getMessage());
        }
        return -1;
    }
}
