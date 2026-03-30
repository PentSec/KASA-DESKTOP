package ge;

import androidx.annotation.Nullable;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.notifications.model.NotificationSetting;

/* JADX INFO: compiled from: DeviceNotificationSettingCommonContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b extends com.tplink.hellotp.ui.mvp.c {
    void Pe(NotificationSetting notificationSetting);

    void Y8(IOTResponse iOTResponse, boolean z11);

    void Zd(@Nullable NotificationSetting notificationSetting);

    void g(boolean z11);

    void kf(boolean z11);
}
