package com.gufli.kingdomcraft.common.commands.admin;

import com.gufli.kingdomcraft.api.domain.Kingdom;
import com.gufli.kingdomcraft.api.domain.Side;
import com.gufli.kingdomcraft.api.entity.PlatformPlayer;
import com.gufli.kingdomcraft.api.entity.PlatformSender;
import com.gufli.kingdomcraft.common.KingdomCraftImpl;
import com.gufli.kingdomcraft.common.command.CommandBase;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SetKingdomSideCommand extends CommandBase {

    public SetKingdomSideCommand(KingdomCraftImpl kdc) {
        super(kdc, "setside", 2);
        setArgumentsHint("<kingdom> <side>");
        setExplanationMessage(() -> kdc.getMessages().getMessage("cmdSetKingdomSideExplanation"));
        setPermissions("kingdom.setside");
    }

    @Override
    public List<String> autocomplete(PlatformPlayer sender, String[] args) {
        if (args.length == 1) {
            return kdc.getKingdoms().stream().map(Kingdom::getName).collect(Collectors.toList());
        }
        if (args.length == 2) {
            return Arrays.stream(Side.values()).map(Side::name).collect(Collectors.toList());
        }
        return null;
    }

    @Override
    public void execute(PlatformSender sender, String[] args) {
        kdc.getPlugin().getScheduler().executeAsync(() -> {
            Kingdom kingdom = kdc.getKingdom(args[0]);
            if (kingdom == null || kingdom.isTemplate()) {
                kdc.getMessages().send(sender, "cmdErrorKingdomNotExist", args[0]);
                return;
            }

            Side side;
            try {
                side = Side.valueOf(args[1].toUpperCase());
            } catch (IllegalArgumentException e) {
                kdc.getMessages().send(sender, "cmdErrorSideNotExist", args[1]);
                return;
            }

            kingdom.setSide(side);
            kdc.saveAsync(kingdom);

            kdc.getMessages().send(sender, "cmdSetSideSender", kingdom.getName(),
                    kdc.getMessages().getMessage(side.getKey(), true));
        });
    }
}