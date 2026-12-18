package com.noctrlb;

import net.minecraftforge.fml.common.Mod;

/**
 * No Ctrl+B: disables vanilla's Ctrl+B narrator toggle.
 * All logic lives in {@link com.noctrlb.mixin.KeyboardHandlerMixin}.
 */
@Mod(NoCtrlB.MOD_ID)
public class NoCtrlB {
    public static final String MOD_ID = "noctrlb";

    public NoCtrlB() {
    }
}
