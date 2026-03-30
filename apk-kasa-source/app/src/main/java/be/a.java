package be;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.notification.DeviceNotificationSettingType;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.notifications.model.DeviceSetting;
import com.tplinkra.notifications.model.EventSetting;
import com.tplinkra.notifications.model.NotificationSetting;
import com.tplinkra.notifications.model.NotificationSettingMeta;
import com.tplinkra.notifications.model.NotificationSettingSchedule;
import com.tplinkra.notifications.model.ThrottleSettings;
import java.util.ArrayList;
import java.util.List;
import org.joda.time.LocalTime;

/* JADX INFO: compiled from: DeviceNotificationSettingBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f1239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f1240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<DayOfWeek> f1241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LocalTime f1242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LocalTime f1243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f1244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f1245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private NotificationSetting f1246h;

    /* JADX INFO: renamed from: be.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceNotificationSettingBuilder.java */
    static /* synthetic */ class C0031a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f1248b;

        static {
            int[] iArr = new int[DeviceCategory.values().length];
            f1248b = iArr;
            try {
                iArr[DeviceCategory.DEVICE_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1248b[DeviceCategory.DEVICE_CONTACT_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1248b[DeviceCategory.DEVICE_MOTION_SENSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1248b[DeviceCategory.DEVICE_LOCK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1248b[DeviceCategory.DEVICE_DOOR_LOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[DeviceNotificationSettingType.values().length];
            f1247a = iArr2;
            try {
                iArr2[DeviceNotificationSettingType.VIDEO_SUMMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1247a[DeviceNotificationSettingType.INTELLIGENCE_DETECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private a() {
        Boolean bool = Boolean.TRUE;
        this.f1239a = bool;
        this.f1244f = Boolean.FALSE;
        this.f1245g = bool;
    }

    public static a a() {
        return new a();
    }

    public static DeviceSetting b(DeviceContext deviceContext) {
        return deviceContext.getDeviceId() != null ? DeviceSetting.builder().deviceId(deviceContext.getDeviceId()).build() : c(deviceContext);
    }

    public static DeviceSetting c(DeviceContext deviceContext) {
        return deviceContext.getDeviceCategory() == DeviceCategory.DEVICE_LOCK ? DeviceSetting.builder().deviceCategories(DeviceCategory.DEVICE_DOOR_LOCK, deviceContext.getDeviceCategory()).build() : DeviceSetting.builder().deviceCategory(deviceContext.getDeviceCategory()).build();
    }

    private EventSetting d(DeviceContext deviceContext, boolean z11, @Nullable List<String> list) {
        DeviceCategory deviceCategory = deviceContext.getDeviceCategory();
        EventSetting eventSetting = new EventSetting();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        EventType eventType = EventType.DEVICE_LOCK;
        arrayList2.add(eventType.getType());
        int i11 = C0031a.f1248b[deviceCategory.ordinal()];
        if (i11 == 1) {
            if (z11) {
                arrayList.add(EventType.DEVICE_SOUND_TRIGGERED.getName());
                arrayList.add(EventType.DEVICE_MOTION_TRIGGERED.getName());
            }
            if (list != null) {
                EventType eventType2 = EventType.DEVICE_PERSON_DETECTED;
                if (list.contains(eventType2.getName())) {
                    arrayList.add(eventType2.getName());
                }
                EventType eventType3 = EventType.DEVICE_BABY_CRY_DETECTED;
                if (list.contains(eventType3.getName())) {
                    arrayList.add(eventType3.getName());
                }
                EventType eventType4 = EventType.DEVICE_RING;
                if (list.contains(eventType4.getName())) {
                    arrayList.add(eventType4.getName());
                }
            }
        } else if (i11 == 2) {
            arrayList.add(EventType.DEVICE_OPEN.getName());
            arrayList.add(EventType.DEVICE_CLOSE.getName());
            arrayList.add(EventType.DEVICE_BATTERY.getName());
            arrayList.add(EventType.DEVICE_TAMPERED.getName());
        } else if (i11 == 3) {
            arrayList.add(EventType.DEVICE_MOTION_TRIGGERED.getName());
            arrayList.add(EventType.DEVICE_BATTERY.getName());
            arrayList.add(EventType.DEVICE_TAMPERED.getName());
        } else if (i11 == 4 || i11 == 5) {
            arrayList.add(eventType.getName());
            arrayList.add(EventType.DEVICE_UNLOCK.getName());
            arrayList.add(EventType.DEVICE_LOCKING.getName());
            arrayList.add(EventType.DEVICE_UNLOCKING.getName());
            arrayList.add(EventType.DEVICE_UNKNOWN.getName());
            arrayList.add(EventType.DEVICE_TRANSACTION_TIMEOUT.getName());
            arrayList.add(EventType.DEVICE_BATTERY.getName());
            arrayList.add(EventType.DEVICE_TAMPERED.getName());
        }
        eventSetting.setNames(arrayList);
        eventSetting.setTypes(arrayList2);
        return eventSetting;
    }

    private NotificationSettingMeta e() {
        DeviceContext deviceContext = this.f1240b;
        String deviceId = deviceContext != null ? deviceContext.getDeviceId() : "";
        return NotificationSettingMeta.builder().localeKey(deviceId + ".ai.INTELLIGENCE_DETECTION").build();
    }

    private NotificationSetting f(List<String> list) {
        return NotificationSetting.builder().id(r()).enabled(this.f1239a).evaluate(Boolean.TRUE).meta(e()).device(b(this.f1240b)).event(d(this.f1240b, false, list)).schedule(l()).throttle(m(this.f1245g.booleanValue())).createdOn(q()).build();
    }

    private NotificationSetting g() {
        return NotificationSetting.builder().id(r()).enabled(this.f1239a).evaluate(Boolean.TRUE).meta(h()).device(b(this.f1240b)).event(d(this.f1240b, true, null)).schedule(l()).throttle(m(this.f1245g.booleanValue())).createdOn(q()).build();
    }

    private NotificationSettingMeta h() {
        DeviceContext deviceContext = this.f1240b;
        return NotificationSettingMeta.builder().alias(deviceContext != null ? deviceContext.getDeviceAlias() : "").build();
    }

    private NotificationSettingSchedule l() {
        int hourOfDay = (this.f1242d.getHourOfDay() * 100) + this.f1242d.getMinuteOfHour();
        int hourOfDay2 = (this.f1243e.getHourOfDay() * 100) + this.f1243e.getMinuteOfHour();
        List<DayOfWeek> list = this.f1241c;
        return NotificationSettingSchedule.builder().enabled(this.f1244f).start(Integer.valueOf(hourOfDay)).end(Integer.valueOf(hourOfDay2)).dayOfWeeks((list == null || list.isEmpty()) ? null : (DayOfWeek[]) this.f1241c.toArray(new DayOfWeek[0])).build();
    }

    private ThrottleSettings m(boolean z11) {
        ThrottleSettings throttleSettings = new ThrottleSettings();
        throttleSettings.setEnabled(Boolean.valueOf(z11));
        return throttleSettings;
    }

    private EventSetting n() {
        EventSetting eventSetting = new EventSetting();
        ArrayList arrayList = new ArrayList();
        arrayList.add(EventType.DEVICE_VIDEO_SUMMARY.getName());
        eventSetting.setNames(arrayList);
        return eventSetting;
    }

    private NotificationSettingMeta o() {
        DeviceContext deviceContext = this.f1240b;
        String deviceId = deviceContext != null ? deviceContext.getDeviceId() : "";
        return NotificationSettingMeta.builder().localeKey(deviceId + ".ai.VIDEO_SUMMARY").build();
    }

    private NotificationSetting p() {
        return NotificationSetting.builder().id(r()).enabled(this.f1239a).evaluate(Boolean.TRUE).meta(o()).event(n()).device(b(this.f1240b)).createdOn(q()).build();
    }

    private Long q() {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        NotificationSetting notificationSetting = this.f1246h;
        return (notificationSetting == null || notificationSetting.getCreatedOn() == null) ? lValueOf : Long.valueOf(this.f1246h.getCreatedOn().getTime());
    }

    private String r() {
        String strG = Utils.G();
        NotificationSetting notificationSetting = this.f1246h;
        return (notificationSetting == null || TextUtils.isEmpty(notificationSetting.getId())) ? strG : this.f1246h.getId();
    }

    public NotificationSetting i() {
        return j(DeviceNotificationSettingType.MAIN);
    }

    public NotificationSetting j(DeviceNotificationSettingType deviceNotificationSettingType) {
        return k(deviceNotificationSettingType, null);
    }

    public NotificationSetting k(DeviceNotificationSettingType deviceNotificationSettingType, List<String> list) {
        int i11 = C0031a.f1247a[deviceNotificationSettingType.ordinal()];
        return i11 != 1 ? i11 != 2 ? g() : f(list) : p();
    }

    public a s(List<DayOfWeek> list) {
        this.f1241c = list;
        return this;
    }

    public a t(DeviceContext deviceContext) {
        this.f1240b = deviceContext;
        return this;
    }

    public a u(Boolean bool) {
        this.f1239a = bool;
        return this;
    }

    public a v(LocalTime localTime) {
        this.f1243e = localTime;
        return this;
    }

    public a w(NotificationSetting notificationSetting) {
        this.f1246h = notificationSetting;
        return this;
    }

    public a x(Boolean bool) {
        this.f1244f = bool;
        return this;
    }

    public a y(LocalTime localTime) {
        this.f1242d = localTime;
        return this;
    }

    public a z(Boolean bool) {
        this.f1245g = bool;
        return this;
    }
}
