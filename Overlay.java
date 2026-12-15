package reina.mixin;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(GuiGraphicsExtractor.class)
abstract class Overlay {
    @Inject(method="applyCursor",at=@At("HEAD"))
    private void reina$render(CallbackInfo ci) {
        reina.Display.render((GuiGraphicsExtractor)(Object)this);
    }
}
