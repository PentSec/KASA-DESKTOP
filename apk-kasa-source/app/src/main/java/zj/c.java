package zj;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy.LegacyPhysicalInstallationActivity;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: PhysicalInstallationTutorialFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    @Nullable
    public static ih.b a(String str, DeviceContext deviceContext, boolean z11) {
        if (str.equals(".LOCATION_TIPS_FRAGMENT")) {
            return new ak.a(deviceContext, z11);
        }
        if (str.equals(LegacyPhysicalInstallationActivity.P)) {
            return new a();
        }
        return null;
    }
}
