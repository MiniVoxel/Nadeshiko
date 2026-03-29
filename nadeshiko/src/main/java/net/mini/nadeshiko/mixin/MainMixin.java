package net.mini.nadeshiko.mixin;


import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;
import net.minecraft.client.main.Main;
import net.mini.nadeshiko.boot.PreLaunch;
import net.mini.nadeshiko.boot.PreMain;
import net.mini.nadeshiko.files.FileManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.io.File;

@Mixin(Main.class)
public class MainMixin {

    @Inject(
            method = "main([Ljava/lang/String;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/main/Main;parseArgument(Ljoptsimple/OptionSet;Ljoptsimple/OptionSpec;)Ljava/lang/Object;",
                    shift = At.Shift.AFTER,
                    ordinal = 1
            ),
            locals = LocalCapture.CAPTURE_FAILSOFT
    )
    private static void onPathSet(String[] args, CallbackInfo ci, OptionParser parser, OptionSpec renderDebugLabelsOption, OptionSpec jfrProfilingOption, OptionSpec tracyProfilingOption, OptionSpec tracyNoImageOption, OptionSpec quickPlayPathOption, OptionSpec quickPlaySingleplayerOption, OptionSpec quickPlayMultiplayerOption, OptionSpec quickPlayRealmsOption, OptionSpec gameDirOption, OptionSpec assetsDirOption, OptionSpec resourcePackDirOption, OptionSpec proxyHostOption, OptionSpec proxyPortOption, OptionSpec proxyUserOption, OptionSpec proxyPassOption, OptionSpec usernameOption, OptionSpec offlineDeveloperMode, OptionSpec uuidOption, OptionSpec xuidOption, OptionSpec clientIdOption, OptionSpec accessTokenOption, OptionSpec versionOption, OptionSpec widthOption, OptionSpec heightOption, OptionSpec fullscreenWidthOption, OptionSpec fullscreenHeightOption, OptionSpec assetIndexOption, OptionSpec versionTypeString, OptionSpec nonOption, OptionSet optionSet, File gameDir){
        FileManager.init(gameDir);
        PreLaunch.run();

    }

    @Inject(method = "main", at = @At("HEAD"))
    private static void onMain(String[] args, CallbackInfo ci) {
        PreMain.run();
    }

}
