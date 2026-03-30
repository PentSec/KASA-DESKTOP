package ld0;

import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;

/* JADX INFO: compiled from: TrvWidgetTempUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J\u0012\u0010\f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J\u0018\u0010\u0010\u001a\u00020\n2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¨\u0006\u0013"}, d2 = {"Lld0/c;", "", "", "temp", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "enumUnit", "", "a", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "trvDevice", "", "c", "d", "", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState;", "status", "b", "<init>", "()V", "libwidgetui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f81795a = new c();

    private c() {
    }

    public static final String a(float temp, EnumTemperatureUnit enumUnit) {
        kotlin.jvm.internal.j.h(enumUnit, "enumUnit");
        int i11 = (int) temp;
        if (((float) i11) == temp) {
            return i11 + enumUnit.getUnitText();
        }
        StringBuilder sb2 = new StringBuilder();
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(temp)}, 1));
        kotlin.jvm.internal.j.g(str, "format(this, *args)");
        sb2.append(str);
        sb2.append(enumUnit.getUnitText());
        return sb2.toString();
    }

    private final boolean b(List<? extends EnumTRVState> status) {
        int i11;
        if (status == null) {
            return false;
        }
        if (status.isEmpty()) {
            return true;
        }
        List<? extends EnumTRVState> list = status;
        if ((list instanceof Collection) && list.isEmpty()) {
            i11 = 0;
        } else {
            i11 = 0;
            for (EnumTRVState enumTRVState : list) {
                if ((enumTRVState == EnumTRVState.HEATING || enumTRVState == EnumTRVState.FROST_PROTECTION || enumTRVState == EnumTRVState.LOW_BATTERY || enumTRVState == EnumTRVState.WINDOW_OPEN || enumTRVState == EnumTRVState.BOOST || enumTRVState == EnumTRVState.HOLD_ON) && (i11 = i11 + 1) < 0) {
                    r.q();
                }
            }
        }
        return i11 == status.size();
    }

    public static final boolean c(IoTSubDevice trvDevice) {
        return trvDevice != null && trvDevice.isFrostProtectionOn() && f81795a.b(trvDevice.getTrvStates());
    }

    public static final boolean d(IoTSubDevice trvDevice) {
        return (trvDevice == null || trvDevice.isFrostProtectionOn() || !f81795a.b(trvDevice.getTrvStates())) ? false : true;
    }
}
