package com.noctrlb.mixin;

import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.gui.screens.Screen;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Vanilla KeyboardHandler.keyPress contains:
 *
 *   if (action != 0 && key == 66 && Screen.hasControlDown() && ...) {
 *       // cycle narrator mode
 *   }
 *
 * We redirect Screen.hasControlDown() inside keyPress so it reports "false"
 * while B is the key being handled. The narrator toggle therefore never runs,
 * but the rest of keyPress (and any other mod's Ctrl+B key binding) still works,
 * because those read the modifier state elsewhere.
 */
@Mixin(KeyboardHandler.class)
public abstract class KeyboardHandlerMixin {

    @Redirect(
            method = "keyPress",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/screens/Screen;hasControlDown()Z"
            )
    )
    private boolean noctrlb$ignoreCtrlForB(long window, int key, int scancode, int action, int modifiers) {
        if (key == GLFW.GLFW_KEY_B) {
            return false;
        }
        return Screen.hasControlDown();
    }
}
