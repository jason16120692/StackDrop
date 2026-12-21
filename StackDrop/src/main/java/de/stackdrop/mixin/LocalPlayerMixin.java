package de.stackdrop.mixin;

import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Hotbar: Die Drop-Taste (egal welche) wirft immer den ganzen Stack. */
@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {
    @ModifyVariable(method = "drop(Z)Z", at = @At("HEAD"), argsOnly = true)
    private boolean stackdrop$dropAll(boolean all) {
        return true;
    }
}
