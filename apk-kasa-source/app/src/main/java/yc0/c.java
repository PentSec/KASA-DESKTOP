package yc0;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.db.android.model.Device;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;
import yc0.b;

/* JADX INFO: compiled from: DeviceTypeModelResolver.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\u001a\u0018\u0010\u0004\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\"\u0010\u0006\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u001a\u0010\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\n\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\t\u001a\u0010\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u001a\u0010\r\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u001a\u0010\u000e\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u000f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0010\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0011\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0012\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0013\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0014\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0015\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0016\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0017\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0018\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0019\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u001a\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u001b\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u001c\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u001d\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u001e\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u001f\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010 \u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\t\u001a\u001a\u0010!\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u001a\u0010\"\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010#\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010$\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001¨\u0006%"}, d2 = {"", "", "value", "", "a", "ignoreCase", "b", "deviceType", "j", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "i", Device.DEVICE_MODEL, "n", "m", "k", "l", "o", "w", "z", "q", "t", "v", "p", "e", "B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "x", "D", "C", "d", "u", "s", "r", "g", "f", "h", "y", "libutility_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class c {
    public static final boolean A(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.f.f93227a.a(), str);
    }

    public static final boolean B(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.f.f93227a.b(), str);
    }

    public static final boolean C(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.g.f93233a.c(), str);
    }

    public static final boolean D(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.g.WiFiSwitchModels, str);
    }

    public static final boolean a(List<String> list, String value) {
        j.h(list, "<this>");
        j.h(value, "value");
        List<String> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.E(value, (String) it.next(), true)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean b(List<String> list, String value, boolean z11) {
        j.h(list, "<this>");
        j.h(value, "value");
        List<String> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (t.r(value, (String) it.next(), z11)) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean c(List list, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        return b(list, str, z11);
    }

    public static final boolean d(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.g.f93233a.a(), str);
    }

    public static final boolean e(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.f.ButtonModels, str);
    }

    public static final boolean f(EnumDeviceType enumDeviceType, String str) {
        return r(enumDeviceType) && h(str);
    }

    public static final boolean g(String str, String str2) {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str);
        j.g(enumDeviceTypeFromType, "fromType(deviceType)");
        return f(enumDeviceTypeFromType, str2);
    }

    public static final boolean h(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.c.CameraHubModels, str);
    }

    public static final boolean i(EnumDeviceType enumDeviceType) {
        return EnumDeviceType.TAPO_CAMERA == enumDeviceType || EnumDeviceType.TAPO_DOORBELL == enumDeviceType;
    }

    public static final boolean j(String str) {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str);
        j.g(enumDeviceTypeFromType, "fromType(deviceType)");
        return i(enumDeviceTypeFromType);
    }

    public static final boolean k(EnumDeviceType enumDeviceType, String str) {
        return EnumDeviceType.TAPO_CAMERA == enumDeviceType && l(str);
    }

    public static final boolean l(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.a.DoorbellModels, str);
    }

    public static final boolean m(String str, String str2) {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str);
        j.g(enumDeviceTypeFromType, "fromType(deviceType)");
        return k(enumDeviceTypeFromType, str2);
    }

    public static final boolean n(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.a.ChildCameraModels, str);
    }

    public static final boolean o(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.C0812b.ChildDoorbellModels, str);
    }

    public static final boolean p(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.f.ContactSensorModels, str);
    }

    public static final boolean q(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.e.DimmerPlugModels, str);
    }

    public static final boolean r(EnumDeviceType enumDeviceType) {
        return EnumDeviceType.TAPO_HUB == enumDeviceType;
    }

    public static final boolean s(String str) {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str);
        j.g(enumDeviceTypeFromType, "fromType(deviceType)");
        return r(enumDeviceTypeFromType);
    }

    public static final boolean t(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.d.LightStripModels, str);
    }

    public static final boolean u(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return c(b.e.MatterPlugModels, str, false, 2, null);
    }

    public static final boolean v(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.f.MotionSensorModels, str);
    }

    public static final boolean w(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.e.PowerStripModels, str);
    }

    public static final boolean x(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.g.SubgSwitchModels, str);
    }

    public static final boolean y(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return c(b.MatterDeviceModels, str, false, 2, null);
    }

    public static final boolean z(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return a(b.g.SwitchStripModels, str);
    }
}
