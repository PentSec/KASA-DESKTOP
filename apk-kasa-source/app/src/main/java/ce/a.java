package ce;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.notification.base.DefaultDeviceNotificationSettingFragment;
import com.tplink.hellotp.features.device.notification.camera.CameraNotificationSettingFragment;
import com.tplink.hellotp.features.device.notification.camera.intelligencedection.IntelligenceDetectionNotificationSettingFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.notifications.model.NotificationSetting;
import t8.a;

/* JADX INFO: compiled from: DeviceNotificationSettingFragmentFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static Bundle a(@NonNull DeviceContext deviceContext, @Nullable NotificationSetting notificationSetting) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        if (notificationSetting != null) {
            bundle.putString("EXTRA_KEY_NOTIFICATION_SETTING_ID", notificationSetting.getId());
        }
        return bundle;
    }

    @NonNull
    private static Fragment b(DeviceContext deviceContext, Bundle bundle) {
        a.Companion companion = t8.a.INSTANCE;
        return (companion.c(deviceContext) || companion.a(deviceContext) || companion.b(deviceContext)) ? IntelligenceDetectionNotificationSettingFragment.INSTANCE.a(bundle) : DeviceRegistry.IOT_CAMERA.equals(deviceContext.getDeviceType()) ? CameraNotificationSettingFragment.cg(bundle) : DefaultDeviceNotificationSettingFragment.Wf(bundle);
    }

    @Nullable
    public static Fragment c(@NonNull DeviceContext deviceContext) {
        return d(deviceContext, a(deviceContext, null));
    }

    public static Fragment d(DeviceContext deviceContext, Bundle bundle) {
        Fragment fragmentB = b(deviceContext, bundle);
        fragmentB.setArguments(bundle);
        return fragmentB;
    }
}
