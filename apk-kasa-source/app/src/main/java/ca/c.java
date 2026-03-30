package ca;

import com.tplinkra.notifications.model.NotificationSetting;
import com.tplinkra.notifications.model.NotificationSettingType;
import u7.j;

/* JADX INFO: compiled from: SettingListHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f1865a = j.view_universal_notification_setting;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f1866b = j.view_device_notification_stting;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1867c = j.view_add_notification_setting;

    /* JADX INFO: compiled from: SettingListHelper.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1868a;

        static {
            int[] iArr = new int[NotificationSettingType.values().length];
            f1868a = iArr;
            try {
                iArr[NotificationSettingType.event.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1868a[NotificationSettingType.device.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1868a[NotificationSettingType.deviceCategory.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static int a(NotificationSetting notificationSetting) {
        if (notificationSetting.getType() != null) {
            int i11 = a.f1868a[notificationSetting.getType().ordinal()];
            if (i11 == 1) {
                return f1865a;
            }
            if (i11 == 2 || i11 == 3) {
                return f1866b;
            }
        }
        return f1867c;
    }
}
