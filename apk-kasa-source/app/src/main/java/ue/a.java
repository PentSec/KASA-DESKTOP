package ue;

import android.util.SparseIntArray;
import com.tplinkra.iot.devices.common.DeviceCategory;
import u7.h;
import u7.p;

/* JADX INFO: compiled from: ZDeviceViewResources.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f90760b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f90761c = 101;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f90762d = 200;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f90763e = 201;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f90764f = 301;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f90765g = 302;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f90766h = 401;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f90767i = 402;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SparseIntArray f90768a = null;

    /* JADX INFO: renamed from: ue.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ZDeviceViewResources.java */
    static /* synthetic */ class C0750a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f90769a;

        static {
            int[] iArr = new int[DeviceCategory.values().length];
            f90769a = iArr;
            try {
                iArr[DeviceCategory.DEVICE_MOTION_SENSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90769a[DeviceCategory.DEVICE_ALARM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90769a[DeviceCategory.DEVICE_SENSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90769a[DeviceCategory.DEVICE_CONTACT_SENSOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f90769a[DeviceCategory.DEVICE_LOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: ZDeviceViewResources.java */
    private class b {

        /* JADX INFO: renamed from: ue.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ZDeviceViewResources.java */
        class C0751a extends SparseIntArray {
            C0751a() {
                put(a.f90760b, p.device_open);
                put(a.f90761c, p.device_closed);
                put(a.f90762d, h.contact_sensor_status_open);
                put(a.f90763e, h.contact_sensor_status_close);
                int i11 = a.f90764f;
                int i12 = p.contact_action_opened;
                put(i11, i12);
                int i13 = a.f90765g;
                int i14 = p.contact_action_closed;
                put(i13, i14);
                put(a.f90766h, i12);
                put(a.f90767i, i14);
            }
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public SparseIntArray b() {
            return new C0751a();
        }

        /* synthetic */ b(a aVar, C0750a c0750a) {
            this();
        }
    }

    /* JADX INFO: compiled from: ZDeviceViewResources.java */
    private class c {

        /* JADX INFO: renamed from: ue.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ZDeviceViewResources.java */
        class C0752a extends SparseIntArray {
            C0752a() {
                int i11 = a.f90760b;
                int i12 = p.lock_action_unlocked;
                put(i11, i12);
                int i13 = a.f90761c;
                int i14 = p.lock_action_locked;
                put(i13, i14);
                put(a.f90762d, h.lock_status_unlocked);
                put(a.f90763e, h.lock_status_locked);
                put(a.f90764f, i12);
                put(a.f90765g, i14);
                put(a.f90766h, i12);
                put(a.f90767i, i14);
            }
        }

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public SparseIntArray b() {
            return new C0752a();
        }

        /* synthetic */ c(a aVar, C0750a c0750a) {
            this();
        }
    }

    /* JADX INFO: compiled from: ZDeviceViewResources.java */
    private class d {

        /* JADX INFO: renamed from: ue.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ZDeviceViewResources.java */
        class C0753a extends SparseIntArray {
            C0753a() {
                put(a.f90760b, p.device_motion);
                put(a.f90761c, p.device_no_motion);
                put(a.f90762d, h.motion_detected);
                put(a.f90763e, h.no_motion);
                int i11 = a.f90764f;
                int i12 = p.motion_action_detected;
                put(i11, i12);
                int i13 = a.f90765g;
                int i14 = p.motion_action_subsided;
                put(i13, i14);
                put(a.f90766h, i12);
                put(a.f90767i, i14);
            }
        }

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public SparseIntArray b() {
            return new C0753a();
        }

        /* synthetic */ d(a aVar, C0750a c0750a) {
            this();
        }
    }

    public SparseIntArray a() {
        return this.f90768a;
    }

    public void b(DeviceCategory deviceCategory) {
        int i11 = C0750a.f90769a[deviceCategory.ordinal()];
        C0750a c0750a = null;
        if (i11 == 1) {
            this.f90768a = new d(this, c0750a).b();
        } else if (i11 == 2 || i11 == 3 || i11 == 4) {
            this.f90768a = new b(this, c0750a).b();
        } else if (i11 == 5) {
            this.f90768a = new c(this, c0750a).b();
        }
        if (this.f90768a == null) {
            this.f90768a = new b(this, c0750a).b();
        }
    }
}
