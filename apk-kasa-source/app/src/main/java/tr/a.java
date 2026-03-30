package tr;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment;
import com.tplink.iot.devices.trv.view.TRVReplaceBatteryFragment;
import com.tplink.iot.devices.trv.view.TRVRestartGuideFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType;
import com.tplinkra.db.android.model.Device;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import kotlin.text.t;
import xc0.b;

/* JADX INFO: compiled from: TRVUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b6\u00107J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0003J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0003J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007J\u0012\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007J\u001a\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0007J\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0007J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0007J\u001a\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0007J\u0018\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007J\u0012\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0007J\u0012\u0010 \u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0007J\u0018\u0010$\u001a\u00020\u000e2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0002J\u0012\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%H\u0007J\f\u0010*\u001a\u0006\u0012\u0002\b\u00030)H\u0007J\u0014\u0010,\u001a\u0004\u0018\u00010\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u001dH\u0007J\u0016\u0010.\u001a\u00020\u000e2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0007J!\u00102\u001a\u00020\u00102\u0006\u00100\u001a\u00020/2\b\u00101\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%J\u0010\u00105\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¨\u00068"}, d2 = {"Ltr/a;", "", "Lcom/tplink/libtpnetwork/enumerate/EnumSubGCommonAvatarType;", "sceneAvatar", "", "i", "j", "k", "iconType", "m", "g", "l", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "alIoTDevice", "", "q", "", Device.DEVICE_MODEL, "t", "temp", "unit", "e", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "enumUnit", "d", "f", "", "c", "b", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "trvDevice", "s", "r", "", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState;", "status", "o", "Landroidx/fragment/app/FragmentManager;", "fm", "Lpf0/j;", "v", "Lcom/tplink/iot/devicecommon/view/subg/BaseRestartGuideFragment;", "h", "originDevice", "a", DefaultStatesBean.KEY_STATE, "p", "Landroid/content/Context;", "context", "min", "u", "(Landroid/content/Context;Ljava/lang/Integer;)Ljava/lang/String;", "w", "n", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f90185a = new a();

    private a() {
    }

    public static final IoTSubDevice a(IoTSubDevice originDevice) {
        if (originDevice == null) {
            return null;
        }
        return (IoTSubDevice) b.d(b.g(originDevice), IoTSubDevice.class);
    }

    public static final String b(float temp, EnumTemperatureUnit enumUnit) {
        j.h(enumUnit, "enumUnit");
        int i11 = (int) temp;
        if (!(((float) i11) == temp)) {
            StringBuilder sb2 = new StringBuilder();
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(temp)}, 1));
            j.g(str, "format(this, *args)");
            sb2.append(str);
            sb2.append(enumUnit.getUnitText());
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        p pVar = p.f81172a;
        String str2 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
        j.g(str2, "format(format, *args)");
        sb3.append(str2);
        sb3.append(enumUnit.getUnitText());
        return sb3.toString();
    }

    public static final String c(float temp, String unit) {
        return b(temp, EnumTemperatureUnit.INSTANCE.a(unit));
    }

    public static final String d(int temp, EnumTemperatureUnit enumUnit) {
        j.h(enumUnit, "enumUnit");
        p pVar = p.f81172a;
        String str = String.format("%d%s", Arrays.copyOf(new Object[]{Integer.valueOf(temp), enumUnit.getUnitText()}, 2));
        j.g(str, "format(format, *args)");
        return str;
    }

    public static final String e(int temp, String unit) {
        return d(temp, EnumTemperatureUnit.INSTANCE.a(unit));
    }

    public static final String f(EnumTemperatureUnit enumUnit) {
        j.h(enumUnit, "enumUnit");
        p pVar = p.f81172a;
        String str = String.format("%s%s", Arrays.copyOf(new Object[]{"--", enumUnit.getUnitText()}, 2));
        j.g(str, "format(format, *args)");
        return str;
    }

    public static final int g(EnumSubGCommonAvatarType sceneAvatar) {
        return l(sceneAvatar, 3);
    }

    public static final BaseRestartGuideFragment<?> h() {
        return new TRVRestartGuideFragment();
    }

    public static final int i(EnumSubGCommonAvatarType sceneAvatar) {
        return m(sceneAvatar, 1);
    }

    public static final int j(EnumSubGCommonAvatarType sceneAvatar) {
        return m(sceneAvatar, 2);
    }

    public static final int k(EnumSubGCommonAvatarType sceneAvatar) {
        return m(sceneAvatar, 3);
    }

    private static final int l(EnumSubGCommonAvatarType sceneAvatar, int iconType) {
        return sceneAvatar != null ? a0.b(sceneAvatar, iconType, R.drawable.ic_kasa_ke110) : R.drawable.ic_kasa_ke110;
    }

    private static final int m(EnumSubGCommonAvatarType sceneAvatar, int iconType) {
        int i11 = iconType != 1 ? iconType != 2 ? R.mipmap.iot_trv_70 : R.mipmap.iot_trv_48 : R.mipmap.iot_trv_36;
        if (m.i()) {
            i11 = R.drawable.ic_kasa_ke100;
        }
        return sceneAvatar != null ? a0.b(sceneAvatar, iconType, i11) : i11;
    }

    private final boolean o(List<? extends EnumTRVState> status) {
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

    public static final boolean p(List<? extends EnumTRVState> state) {
        j.h(state, "state");
        return (state.contains(EnumTRVState.DEVICE_ERROR) || state.contains(EnumTRVState.SHUTDOWN) || state.contains(EnumTRVState.PROGRESS_CALIBRATION)) ? false : true;
    }

    public static final boolean q(BaseALIoTDevice alIoTDevice) {
        return alIoTDevice != null && alIoTDevice.isTapoEnergy() && t(alIoTDevice.getDeviceModel());
    }

    public static final boolean r(IoTSubDevice trvDevice) {
        return trvDevice != null && trvDevice.isFrostProtectionOn() && f90185a.o(trvDevice.getTrvStates());
    }

    public static final boolean s(IoTSubDevice trvDevice) {
        return (trvDevice == null || trvDevice.isFrostProtectionOn() || !f90185a.o(trvDevice.getTrvStates())) ? false : true;
    }

    public static final boolean t(String deviceModel) {
        if (deviceModel == null || deviceModel.length() == 0) {
            return false;
        }
        List listD = q.d("E100");
        if (!(listD instanceof Collection) || !listD.isEmpty()) {
            Iterator it = listD.iterator();
            while (it.hasNext()) {
                if (t.C(deviceModel, (String) it.next(), false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final String u(Context context, Integer min) {
        String strValueOf;
        String string;
        String strValueOf2;
        j.h(context, "context");
        if (min == null || min.intValue() < 0) {
            return "invalid time";
        }
        int iIntValue = min.intValue() / 60;
        int iIntValue2 = min.intValue() % 60;
        if (iIntValue2 < 10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('0');
            sb2.append(iIntValue2);
            strValueOf = sb2.toString();
        } else {
            strValueOf = String.valueOf(iIntValue2);
        }
        boolean zIs24HourFormat = DateFormat.is24HourFormat(context);
        if (zIs24HourFormat) {
            string = "";
        } else {
            if (min.intValue() >= 720) {
                iIntValue -= 12;
                string = context.getString(R.string.device_list_time_pm);
            } else {
                string = context.getString(R.string.device_list_time_am);
            }
            j.g(string, "{\n            if (min >=…)\n            }\n        }");
        }
        if (iIntValue == 0) {
            iIntValue = zIs24HourFormat ? 0 : 12;
        }
        if (iIntValue < 10) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append('0');
            sb3.append(iIntValue);
            strValueOf2 = sb3.toString();
        } else {
            strValueOf2 = String.valueOf(iIntValue);
        }
        return strValueOf2 + ':' + strValueOf + ' ' + string;
    }

    public static final void v(FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return;
        }
        new TRVReplaceBatteryFragment().showSingle(fragmentManager);
    }

    public final boolean n(IoTSubDevice trvDevice) {
        List<EnumTRVState> trvStates;
        if (trvDevice == null || (trvStates = trvDevice.getTrvStates()) == null) {
            return false;
        }
        return trvStates.contains(EnumTRVState.SHUTDOWN);
    }

    public final void w(FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return;
        }
        h().showSingle(fragmentManager);
    }
}
