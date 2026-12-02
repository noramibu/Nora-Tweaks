package me.noramibu.tweaks.mixin.rejects;

import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "anticope.rejects.MeteorRejectsAddon", remap = false)
public class MeteorRejectsAddonMixin {
    @Redirect(
        method = "onInitialize",
        at = @At(value = "INVOKE", target = "Lmeteordevelopment/meteorclient/systems/modules/Modules;"
                + "add(Lmeteordevelopment/meteorclient/systems/modules/Module;)V"),
        require = 0
    )
    private void skipRejectsOreSim(Modules modules, Module module) {
        if (!module.getClass().getName().equals("anticope.rejects.modules.OreSim")) {
            modules.add(module);
        }
    }
}
