package com.tplink.hellotp.features.activitycenterold.setting.builder;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplinkra.common.date.DayOfWeek;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.notifications.model.DeviceSetting;
import com.tplinkra.notifications.model.EventSetting;
import com.tplinkra.notifications.model.NotificationSetting;
import com.tplinkra.notifications.model.NotificationSettingMeta;
import com.tplinkra.notifications.model.NotificationSettingSchedule;
import com.tplinkra.notifications.model.ThrottleSettings;
import java.util.ArrayList;
import x7.i;

/* JADX INFO: compiled from: SettingBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements vl.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NotificationSettingMeta f12017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EventSetting f12018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceSetting f12019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private NotificationSettingSchedule f12020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RouterRuleType f12021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f12022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ThrottleSettings f12023h;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.activitycenterold.setting.builder.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SettingBuilder.java */
    static /* synthetic */ class C0236a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12024a;

        static {
            int[] iArr = new int[DeviceCategory.values().length];
            f12024a = iArr;
            try {
                iArr[DeviceCategory.DEVICE_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12024a[DeviceCategory.DEVICE_CONTACT_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12024a[DeviceCategory.DEVICE_MOTION_SENSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12024a[DeviceCategory.DEVICE_LOCK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12024a[DeviceCategory.DEVICE_DOOR_LOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static a d(NotificationSetting notificationSetting, Context context) {
        if (notificationSetting == null) {
            return null;
        }
        a aVar = new a();
        aVar.p(notificationSetting.getId());
        aVar.q(notificationSetting.getMeta());
        if (notificationSetting.getSchedule() != null && notificationSetting.getSchedule().size() > 0) {
            aVar.s(notificationSetting.getSchedule().get(0));
        }
        aVar.o(notificationSetting.getEvent());
        aVar.u(notificationSetting.getThrottle());
        if (notificationSetting.getDevice().deviceIdExists()) {
            DeviceContext deviceContextZ = i.u().c().z(notificationSetting.getDevice().getDeviceIds().get(0));
            if (deviceContextZ == null) {
                return null;
            }
            aVar.m(deviceContextZ);
        } else if (notificationSetting.getDevice().deviceCategoryExists()) {
            DeviceContext deviceContextA = aa.a.a(DeviceCategory.fromValue(notificationSetting.getDevice().getDeviceCategories().get(0)), context);
            if (deviceContextA == null) {
                return null;
            }
            aVar.m(deviceContextA);
        }
        return aVar;
    }

    @Override // vl.a
    public RouterRuleType a() {
        return this.f12021f;
    }

    @NonNull
    public NotificationSetting c() {
        NotificationSetting.Builder builderId = NotificationSetting.builder().id(Utils.G());
        Boolean bool = Boolean.TRUE;
        return builderId.enabled(bool).evaluate(bool).meta(this.f12017b).schedule(this.f12020e).device(this.f12019d).event(this.f12018c).throttle(this.f12023h).createdOn(Long.valueOf(System.currentTimeMillis())).build();
    }

    public String e() {
        DeviceContext deviceContext = this.f12022g;
        return deviceContext != null ? deviceContext.getDeviceAlias() : "";
    }

    public DeviceSetting f() {
        return this.f12019d;
    }

    public DeviceContext g() {
        return this.f12022g;
    }

    @Override // vl.a
    public String getName() {
        NotificationSettingMeta notificationSettingMeta = this.f12017b;
        if (notificationSettingMeta != null) {
            return notificationSettingMeta.getAlias();
        }
        return null;
    }

    public NotificationSettingMeta h() {
        return this.f12017b;
    }

    public NotificationSettingSchedule i() {
        return this.f12020e;
    }

    public String j() {
        return this.f12016a;
    }

    public ThrottleSettings k() {
        return this.f12023h;
    }

    @Override // vl.a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public a b(RouterRuleType routerRuleType) {
        this.f12021f = routerRuleType;
        return this;
    }

    public a m(DeviceContext deviceContext) {
        this.f12022g = deviceContext;
        if (deviceContext.getDeviceId() != null) {
            this.f12019d = DeviceSetting.builder().deviceId(deviceContext.getDeviceId()).build();
        } else if (deviceContext.getDeviceCategory() == DeviceCategory.DEVICE_LOCK) {
            this.f12019d = DeviceSetting.builder().deviceCategories(DeviceCategory.DEVICE_DOOR_LOCK, deviceContext.getDeviceCategory()).build();
        } else {
            this.f12019d = DeviceSetting.builder().deviceCategory(deviceContext.getDeviceCategory()).build();
        }
        return this;
    }

    public a n(DeviceContext deviceContext) {
        DeviceCategory deviceCategory = deviceContext.getDeviceCategory();
        this.f12018c = new EventSetting();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        EventType eventType = EventType.DEVICE_LOCK;
        arrayList2.add(eventType.getType());
        int i11 = C0236a.f12024a[deviceCategory.ordinal()];
        if (i11 == 1) {
            arrayList.add(EventType.DEVICE_SOUND_TRIGGERED.getName());
            arrayList.add(EventType.DEVICE_MOTION_TRIGGERED.getName());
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
        this.f12018c.setNames(arrayList);
        this.f12018c.setTypes(arrayList2);
        return this;
    }

    public a o(EventSetting eventSetting) {
        this.f12018c = eventSetting;
        return this;
    }

    public a p(String str) {
        this.f12016a = str;
        return this;
    }

    public a q(NotificationSettingMeta notificationSettingMeta) {
        this.f12017b = notificationSettingMeta;
        return this;
    }

    @Override // vl.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public a setName(String str) {
        this.f12017b = NotificationSettingMeta.builder().alias(str).build();
        return this;
    }

    @Override // vl.a
    public void reset() {
        setName(null);
        b(null);
    }

    public a s(NotificationSettingSchedule notificationSettingSchedule) {
        this.f12020e = notificationSettingSchedule;
        return this;
    }

    public a t(Schedule[] scheduleArr) {
        Schedule schedule;
        if (scheduleArr == null || (schedule = scheduleArr[0]) == null || schedule.getWday() == null) {
            NotificationSettingSchedule notificationSettingSchedule = this.f12020e;
            if (notificationSettingSchedule == null) {
                return this;
            }
            notificationSettingSchedule.setEnabled(Boolean.FALSE);
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Schedule schedule2 = scheduleArr[0];
        for (int i11 = 0; i11 < schedule2.getWday().size(); i11++) {
            if (schedule2.getWday().get(i11).intValue() == 1) {
                arrayList.add(DayOfWeek.fromId(i11 + 1));
            }
        }
        this.f12020e = NotificationSettingSchedule.builder().enabled(Boolean.TRUE).start(Integer.valueOf(((scheduleArr[0].getMin().intValue() / 60) * 100) + (scheduleArr[0].getMin().intValue() % 60))).end(Integer.valueOf(((scheduleArr[1].getMin().intValue() / 60) * 100) + (scheduleArr[1].getMin().intValue() % 60))).dayOfWeeks((DayOfWeek[]) arrayList.toArray(new DayOfWeek[0])).build();
        return this;
    }

    public a u(ThrottleSettings throttleSettings) {
        this.f12023h = throttleSettings;
        return this;
    }
}
