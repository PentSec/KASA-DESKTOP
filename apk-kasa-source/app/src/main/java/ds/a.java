package ds;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import yc0.c;

/* JADX INFO: compiled from: WifiSwitchUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b)\u0010*J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007J\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0007J\u0012\u0010\u0010\u001a\u00020\u00032\b\b\u0001\u0010\u000f\u001a\u00020\nH\u0007J\u0012\u0010\u0011\u001a\u00020\u00032\b\b\u0001\u0010\f\u001a\u00020\u0003H\u0007J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\nH\u0007J&\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007J \u0010\u001a\u001a\u0004\u0018\u00010\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010\u0019\u001a\u00020\u0003H\u0007J\u0012\u0010\u001c\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0010\u0010\u001f\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\u000e\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0007J\u000e\u0010\"\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0007J\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010 \u001a\u00020\u0007J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005R\u0014\u0010&\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010'¨\u0006+"}, d2 = {"Lds/a;", "", "", "", "i", "Landroid/content/Context;", "context", "", "j", "brightnessList", "Lcom/tplinkra/iot/devices/common/LightState;", "d", DefaultStatesBean.KEY_BRIGHTNESS, FirebaseAnalytics.Param.INDEX, "c", "lightState", "p", "o", "presetState", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "e", "presetLightStates", "", "hasDefault", "f", "targetIndex", "h", Device.DEVICE_MODEL, "n", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "m", "mDeviceIdMD5", "k", "l", "a", "b", "I", "DEFAULT_MAX_CUSTOMIZABLE_PRESETS_SUPPORTED", "Ljava/util/List;", "pageList", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f74850a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final int DEFAULT_MAX_CUSTOMIZABLE_PRESETS_SUPPORTED = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final List<Integer> pageList = r.l(Integer.valueOf(R.layout.view_container_device_power_button3), Integer.valueOf(R.layout.view_light_brightness_control));

    private a() {
    }

    public static final LightState c(int brightness, int index) {
        LightState lightState = new LightState();
        lightState.setBrightness(Integer.valueOf(brightness));
        lightState.setMode(LightMode.NORMAL);
        lightState.setIndex(Integer.valueOf(index));
        return lightState;
    }

    public static final List<LightState> d(List<Integer> brightnessList) {
        j.h(brightnessList, "brightnessList");
        ArrayList arrayList = new ArrayList();
        if (brightnessList.isEmpty()) {
            return arrayList;
        }
        int size = brightnessList.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(c(brightnessList.get(i11).intValue(), i11));
        }
        return arrayList;
    }

    public static final LightPresetSelectionItemViewModel e(int index, LightState presetState) {
        j.h(presetState, "presetState");
        int iP = p(presetState);
        presetState.setRelayState(1);
        LightState lightState = new LightState();
        lightState.merge(presetState);
        lightState.setIndex(Integer.valueOf(index));
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel = new LightPresetSelectionItemViewModel(Integer.valueOf(iP), String.valueOf(index), false, false, false, 0, 0, false, lightState, false, 764, null);
        lightPresetSelectionItemViewModel.q(true);
        lightPresetSelectionItemViewModel.p(new LightState());
        LightState editLightState = lightPresetSelectionItemViewModel.getEditLightState();
        if (editLightState != null) {
            editLightState.merge(lightState);
        }
        LightState editLightState2 = lightPresetSelectionItemViewModel.getEditLightState();
        if (editLightState2 != null) {
            editLightState2.setIndex(lightState.getIndex());
        }
        lightPresetSelectionItemViewModel.o(Integer.valueOf(iP));
        lightPresetSelectionItemViewModel.r(R.drawable.ic_preset_edit_button);
        return lightPresetSelectionItemViewModel;
    }

    public static final List<LightPresetSelectionItemViewModel> f(List<? extends LightState> presetLightStates, boolean hasDefault) {
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelE;
        j.h(presetLightStates, "presetLightStates");
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (hasDefault) {
            int i12 = DEFAULT_MAX_CUSTOMIZABLE_PRESETS_SUPPORTED;
            while (i11 < i12) {
                LightState lightStateH = h(presetLightStates, i11);
                if (lightStateH == null || (lightPresetSelectionItemViewModelE = e(i11, lightStateH)) == null) {
                    lightPresetSelectionItemViewModelE = e(i11, c(50, i11));
                }
                lightPresetSelectionItemViewModelE.r(R.drawable.ic_preset_edit_button);
                arrayList.add(i11, lightPresetSelectionItemViewModelE);
                i11++;
            }
        } else {
            for (Object obj : presetLightStates) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    r.r();
                }
                LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelE2 = e(i11, (LightState) obj);
                lightPresetSelectionItemViewModelE2.r(R.drawable.ic_preset_edit_button);
                arrayList.add(i11, lightPresetSelectionItemViewModelE2);
                i11 = i13;
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List g(List list, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return f(list, z11);
    }

    public static final LightState h(List<? extends LightState> presetLightStates, int targetIndex) {
        j.h(presetLightStates, "presetLightStates");
        int i11 = 0;
        for (Object obj : presetLightStates) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            LightState lightState = (LightState) obj;
            Integer index = lightState.getIndex();
            if (index != null && index.intValue() == targetIndex) {
                return lightState;
            }
            i11 = i12;
        }
        return null;
    }

    public static final List<Integer> i() {
        return pageList;
    }

    public static final List<String> j(Context context) {
        j.h(context, "context");
        String string = context.getString(R.string.group_details_tab_power);
        j.g(string, "context.getString(R.stri….group_details_tab_power)");
        String string2 = context.getString(R.string.group_details_tab_brightness);
        j.g(string2, "context.getString(R.stri…p_details_tab_brightness)");
        return r.l(string, string2);
    }

    public static final boolean n(String deviceModel) {
        return c.D(deviceModel);
    }

    public static final int o(@NonNull int brightness) {
        return ColorUtils.HSLToColor(new float[]{48.0f, Utils.J(Integer.valueOf(brightness), 1) / 100.0f, 0.77f});
    }

    public static final int p(@NonNull LightState lightState) {
        j.h(lightState, "lightState");
        return ColorUtils.HSLToColor(new float[]{48.0f, Utils.J(lightState.getBrightness(), 1) / 100.0f, 0.77f});
    }

    public final List<Integer> a(String mDeviceIdMD5) {
        j.h(mDeviceIdMD5, "mDeviceIdMD5");
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.layout.view_container_device_power_button2));
        if (k(mDeviceIdMD5)) {
            arrayList.add(Integer.valueOf(R.layout.view_light_brightness_control));
        }
        if (l(mDeviceIdMD5)) {
            arrayList.add(Integer.valueOf(R.layout.view_fan_control));
        }
        return arrayList;
    }

    public final List<String> b(String mDeviceIdMD5, Context context) {
        j.h(mDeviceIdMD5, "mDeviceIdMD5");
        j.h(context, "context");
        ArrayList arrayList = new ArrayList();
        String string = context.getString(R.string.group_details_tab_power);
        j.g(string, "context.getString(R.stri….group_details_tab_power)");
        arrayList.add(string);
        if (k(mDeviceIdMD5)) {
            String string2 = context.getString(R.string.group_details_tab_brightness);
            j.g(string2, "context.getString(R.stri…p_details_tab_brightness)");
            arrayList.add(string2);
        }
        if (l(mDeviceIdMD5)) {
            String string3 = context.getString(R.string.scene_breath_interval);
            j.g(string3, "context.getString(R.string.scene_breath_interval)");
            arrayList.add(string3);
        }
        return arrayList;
    }

    public final boolean k(String mDeviceIdMD5) {
        j.h(mDeviceIdMD5, "mDeviceIdMD5");
        return so.a.h(mDeviceIdMD5, EnumIoTComponent.BRIGHTNESS);
    }

    public final boolean l(String mDeviceIdMD5) {
        j.h(mDeviceIdMD5, "mDeviceIdMD5");
        return so.a.h(mDeviceIdMD5, EnumIoTComponent.FAN_CONTROL);
    }

    public final boolean m(BaseALIoTDevice baseALIoTDevice) {
        return n(baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
    }
}
