package dev.spectra.xray.mixin;

import dev.spectra.xray.XrayConfig;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.block.BlockModelRenderer;
import net.minecraft.client.render.block.BlockModelPart;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;

@Mixin(BlockModelRenderer.class)
public abstract class BlockModelRendererMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void spectra$hideBlocks(BlockRenderView view, java.util.List<BlockModelPart> parts, BlockState state, BlockPos pos,
                                    net.minecraft.client.util.math.MatrixStack matrices,
                                    net.minecraft.client.render.VertexConsumer vertices, boolean cull, int overlay,
                                    org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci) {
        if (!XrayConfig.enabled || XrayConfig.isOre(state.getBlock())) return;
        var client = net.minecraft.client.MinecraftClient.getInstance();
        if (client.player == null || client.world != view) return;
        if (client.player.getBlockPos().getSquaredDistance(pos) > (double) XrayConfig.range * XrayConfig.range) return;
        ci.cancel();
    }
}
