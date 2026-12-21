package de.stackdrop.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Inventar: Drop-Taste auf einem Slot wirft den ganzen Stack. */
@Mixin({AbstractContainerScreen.class, CreativeModeInventoryScreen.class})
public class ContainerScreenMixin {
    @ModifyVariable(method = "slotClicked", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private int stackdrop$dropAll(int button, Slot slot, int slotId, int originalButton, ContainerInput input) {
        // Bei THROW bedeutet 1 = ganzer Stack. Andere Aktionen bleiben unverändert.
        return input == ContainerInput.THROW && slot != null ? 1 : button;
    }
}
