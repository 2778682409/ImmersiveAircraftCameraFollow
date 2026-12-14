package dev.example.iacamerafollow.mixin;

import dev.example.iacamerafollow.CameraFollowConfig;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {
    @Inject(method = "setup", at = @At("TAIL"))
    private void iaCameraFollow$applyVehicleRotation(Entity cameraEntity, boolean thirdPerson,
                                                      boolean inverseView, float partialTick,
                                                      CallbackInfo ci) {
        if (!(cameraEntity instanceof Player player)) return;
        Entity vehicle = player.getVehicle();
        if (vehicle == null) return;

        ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(vehicle.getType());
        if (id == null) return;

        boolean isBoat = iaCameraFollow$isBoat(id);
        boolean isAircraft = "immersive_aircraft".equals(id.getNamespace());

        if (isBoat && !CameraFollowConfig.boatsEnabled) return;
        if (isAircraft && !CameraFollowConfig.aircraftEnabled) return;
        if (!isBoat && !isAircraft) return;

        // Follow the ridden entity's interpolated orientation. The player's own pitch is
        // intentionally retained so the player can still look up and down while riding.
        float vehicleYaw = Mth.rotLerp(partialTick, vehicle.yRotO, vehicle.getYRot());
        ((CameraAccessor) (Object) this).iaCameraFollow$setRotation(vehicleYaw, player.getViewXRot(partialTick));
    }

    @Unique
    private static boolean iaCameraFollow$isBoat(ResourceLocation id) {
        String path = id.getPath();
        return path.equals("boat") || path.endsWith("_boat")
                || path.equals("raft") || path.endsWith("_raft");
    }
}
