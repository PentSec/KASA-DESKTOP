package jh;

import androidx.annotation.Nullable;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: AppFeatureTutorialFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    @Nullable
    public static ih.b a(@Nullable DeviceContext deviceContext, String str) {
        str.hashCode();
        switch (str) {
            case "CONTINUOUS_VIDEO_RECORDING":
                return new yb.a();
            case "VIDEO_SUMMARY":
                return new kc.a(deviceContext);
            case "LIGHT_PRESETS":
                return new uc.a(deviceContext);
            default:
                return null;
        }
    }
}
