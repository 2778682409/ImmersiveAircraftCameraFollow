package dev.example.iacamerafollow;

import net.fabricmc.api.ClientModInitializer;

public final class CameraFollowClient implements ClientModInitializer {
    public static final String MOD_ID = "ia_camera_follow";

    @Override
    public void onInitializeClient() {
        CameraFollowConfig.load();
    }
}
