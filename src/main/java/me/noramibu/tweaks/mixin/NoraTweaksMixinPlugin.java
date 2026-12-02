package me.noramibu.tweaks.mixin;

import com.bawnorton.mixinsquared.canceller.MixinCancellerRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public class NoraTweaksMixinPlugin implements IMixinConfigPlugin {
    private static final boolean CATPUCCIN_OLD_LOADED = FabricLoader.getInstance().isModLoaded("catpuccin-addon");
    private static final boolean CATPPUCCIN_LOADED = FabricLoader.getInstance().isModLoaded("catppuccin-addon");

    @Override
    public void onLoad(String mixinPackage) {
        if (FabricLoader.getInstance().isModLoaded("meteor-rejects")) {
            MixinCancellerRegistrar.register((targets, mixin) ->
                    mixin.equals("anticope.rejects.mixin.baritone.MineProcessMixin"));
        }
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.contains(".catpuccin.")) {
            return CATPUCCIN_OLD_LOADED;
        }
        if (mixinClassName.contains(".catppuccin.")) {
            return CATPPUCCIN_LOADED;
        }
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}

    @Override
    public List<String> getMixins() {
        List<String> mixins = new ArrayList<>();
        mixins.add("LocatorBarMixin");

        if (FabricLoader.getInstance().isModLoaded("meteor-rejects")) {
            mixins.add("rejects.MeteorRejectsAddonMixin");
        }

        ClassLoader loader = getClass().getClassLoader();
        if (loader.getResource("baritone/process/MineProcess.class") != null) {
            mixins.add("baritone.MineProcessMixin");
        }
        if (loader.getResource("baritone/em.class") != null
                || loader.getResource("baritone/ek.class") != null) {
            mixins.add("baritone.MineProcessMixinApi");
        }
        return mixins;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
