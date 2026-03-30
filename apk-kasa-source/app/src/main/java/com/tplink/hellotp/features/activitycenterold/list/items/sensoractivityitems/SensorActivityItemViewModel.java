package com.tplink.hellotp.features.activitycenterold.list.items.sensoractivityitems;

import androidx.annotation.Nullable;
import com.tplinkra.iot.events.EventConstants;
import fa.b;

/* JADX INFO: loaded from: classes3.dex */
public class SensorActivityItemViewModel implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f11957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f11960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f11961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f11962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SensorActivityType f11963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11965i;

    public enum SensorActivityType {
        OPEN,
        CLOSE,
        MOTION_STOP,
        MOTION_START,
        LOCK,
        UNLOCK,
        OFFLINE,
        ONLINE
    }

    public SensorActivityItemViewModel(String str, String str2, long j11) {
        this.f11957a = j11;
        this.f11958b = str;
        this.f11959c = str2;
    }

    @Nullable
    public static SensorActivityType k(String str) {
        if (EventConstants.Device.OPEN.name().equalsIgnoreCase(str)) {
            return SensorActivityType.OPEN;
        }
        if (EventConstants.Device.CLOSE.name().equalsIgnoreCase(str)) {
            return SensorActivityType.CLOSE;
        }
        if (EventConstants.Device.MOTION_TRIGGERED.name().equalsIgnoreCase(str)) {
            return SensorActivityType.MOTION_START;
        }
        if (EventConstants.Device.LOCK.name().equalsIgnoreCase(str)) {
            return SensorActivityType.LOCK;
        }
        if (EventConstants.Device.UNLOCK.name().equalsIgnoreCase(str)) {
            return SensorActivityType.UNLOCK;
        }
        if (EventConstants.Device.ONLINE.name().equalsIgnoreCase(str)) {
            return SensorActivityType.ONLINE;
        }
        if (EventConstants.Device.OFFLINE.name().equalsIgnoreCase(str)) {
            return SensorActivityType.OFFLINE;
        }
        if (EventConstants.Device.MOTION_TRIGGERED_STOP.name().equalsIgnoreCase(str)) {
            return SensorActivityType.MOTION_STOP;
        }
        return null;
    }

    public String a() {
        return this.f11961e;
    }

    @Override // fa.b
    public void b(boolean z11) {
        this.f11964h = z11;
    }

    @Override // fa.b
    public boolean c() {
        return this.f11964h;
    }

    @Override // fa.b
    public boolean d() {
        return this.f11965i;
    }

    @Override // fa.b
    public void e(boolean z11) {
        this.f11965i = z11;
    }

    @Override // fa.b
    public String f() {
        return this.f11959c;
    }

    @Override // fa.b
    public String g() {
        return this.f11958b;
    }

    @Override // fa.b
    public long getTimestamp() {
        return this.f11957a;
    }

    public String h() {
        return this.f11960d;
    }

    public String i() {
        return this.f11962f;
    }

    public SensorActivityType j() {
        return this.f11963g;
    }

    public void l(String str) {
        this.f11961e = str;
    }

    public void m(String str) {
        this.f11960d = str;
    }

    public void n(String str) {
        this.f11962f = str;
    }

    public void o(SensorActivityType sensorActivityType) {
        this.f11963g = sensorActivityType;
    }
}
