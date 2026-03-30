package wc;

import ae.d;
import ae.f;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.features.device.DevicePowerButtonView2;
import com.tplink.hellotp.features.device.detail.dimmer.smartmode.SmartModeView;
import com.tplink.hellotp.features.device.detail.light.picker.circle.ColorSpectrumPickerView;
import com.tplink.hellotp.features.device.detail.light.picker.circle.WhiteLightCirclePickerView;
import com.tplink.hellotp.features.device.detail.light.picker.circle.a;
import com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessPicker;
import com.tplink.hellotp.features.device.light.LightType;
import com.tplink.hellotp.util.r;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.common.color.ColorUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.LightingEffectStateMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;
import xc.ColorCursor;

/* JADX INFO: compiled from: LightControlOverallPicker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 H2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002(0B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bK\u0010LJ\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0014H\u0002J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0016H\u0002J\u001a\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0002J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001eJ \u0010%\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#H\u0016J!\u0010(\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b(\u0010)J\u0018\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020&2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0010\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020&H\u0016J\u0010\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020&H\u0016J\b\u00100\u001a\u00020\bH\u0016J\u0012\u00102\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u00010\u001eH\u0016J\u000e\u00103\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018J\u001e\u00107\u001a\u00020\b2\u0006\u00104\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u001aJ\u0006\u00108\u001a\u00020\u001aR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010>R\u0018\u0010A\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010BR$\u0010J\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006M"}, d2 = {"Lwc/b;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/hellotp/features/device/detail/light/picker/compositepicker/brightness/BrightnessPicker$a;", "Lcom/tplink/hellotp/features/device/detail/light/picker/circle/WhiteLightCirclePickerView$a;", "Lcom/tplink/hellotp/features/device/detail/light/picker/circle/ColorSpectrumPickerView$a;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/SmartModeView$a;", "Landroid/view/ViewGroup;", "viewContainer", "Lpf0/j;", "d", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;", "pageView", "n", "Lcom/tplink/hellotp/features/device/detail/light/picker/compositepicker/brightness/BrightnessPicker;", "l", "Lcom/tplink/hellotp/features/device/detail/light/picker/circle/WhiteLightCirclePickerView;", "r", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "e", "Lcom/tplink/hellotp/features/device/detail/light/picker/circle/ColorSpectrumPickerView;", "m", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/SmartModeView;", "o", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "", "lastFromUser", "g", "j", "Landroid/view/View;", "controlView", "q", "", "colorHSV", "Lxc/a;", "colorCursor", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "value", "a", "(Ljava/lang/Integer;Z)V", DefaultStatesBean.KEY_BRIGHTNESS, "p", "position", "c", "selectNum", "s0", "b", "v", "onClick", "h", "isOn", "inProgress", "isReachable", "k", "f", "Lcom/tplinkra/iot/devices/DeviceContext;", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;", "powerControlView", "Lcom/tplink/hellotp/features/device/detail/light/picker/compositepicker/brightness/BrightnessPicker;", "brightnessControlView", "Lcom/tplink/hellotp/features/device/detail/light/picker/circle/WhiteLightCirclePickerView;", "whiteLightControlView", "Lcom/tplink/hellotp/features/device/detail/light/picker/circle/ColorSpectrumPickerView;", "colorControlView", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/SmartModeView;", "smartModeView", "Lwc/b$b;", "Lwc/b$b;", "getListener", "()Lwc/b$b;", "i", "(Lwc/b$b;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b implements View.OnClickListener, BrightnessPicker.a, WhiteLightCirclePickerView.a, ColorSpectrumPickerView.a, SmartModeView.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f92051k = b.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private DevicePowerButtonView2 powerControlView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private BrightnessPicker brightnessControlView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private WhiteLightCirclePickerView whiteLightControlView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ColorSpectrumPickerView colorControlView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private SmartModeView smartModeView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private InterfaceC0783b listener;

    /* JADX INFO: renamed from: wc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LightControlOverallPicker.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H&¨\u0006\n"}, d2 = {"Lwc/b$b;", "", "", "isOn", "Lpf0/j;", "J0", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "lastFromUser", "x4", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface InterfaceC0783b {
        void J0(boolean z11);

        void x4(LightState lightState, boolean z11);
    }

    public b(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
    }

    private final void d(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        if (childCount < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            View childView = viewGroup.getChildAt(i11);
            j.g(childView, "childView");
            if (q(childView) || i11 == childCount) {
                return;
            } else {
                i11++;
            }
        }
    }

    private final void e(DeviceContext deviceContext) {
        WhiteLightCirclePickerView whiteLightCirclePickerView = this.whiteLightControlView;
        if (whiteLightCirclePickerView != null) {
            whiteLightCirclePickerView.r();
        }
        LightType lightTypeR = ae.a.r(deviceContext);
        j.g(lightTypeR, "resolveColorTemperatureType(deviceContext)");
        a.b<Integer> bVarA = com.tplink.hellotp.features.device.detail.light.picker.circle.a.a(lightTypeR);
        j.g(bVarA, "resolveConfiguration<Int>(lightType)");
        WhiteLightCirclePickerView whiteLightCirclePickerView2 = this.whiteLightControlView;
        if (whiteLightCirclePickerView2 != null) {
            whiteLightCirclePickerView2.o(bVarA);
        }
    }

    private final void g(LightState lightState, boolean z11) {
        InterfaceC0783b interfaceC0783b = this.listener;
        if (interfaceC0783b != null) {
            interfaceC0783b.x4(lightState, z11);
        }
    }

    private final void j(LightState lightState) {
        String str;
        String string;
        DevicePowerButtonView2 devicePowerButtonView2;
        Resources resources;
        String string2;
        Resources resources2;
        if (td0.b.X(this.deviceContext)) {
            String str2 = null;
            if (Utils.J(lightState.getRelayState(), 0) > 0) {
                int iJ = Utils.J(lightState.getBrightness(), 1);
                if (iJ > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iJ);
                    sb2.append('%');
                    string = sb2.toString();
                } else {
                    string = null;
                }
                if (d.e(lightState)) {
                    LightingEffectStateMeta lightingEffectState = lightState.getLightingEffectState();
                    if (lightingEffectState != null) {
                        string2 = lightingEffectState.getName();
                        str2 = string2;
                    }
                    str = str2;
                    str2 = string;
                } else if (f.j(lightState)) {
                    DevicePowerButtonView2 devicePowerButtonView22 = this.powerControlView;
                    if (devicePowerButtonView22 != null && (resources2 = devicePowerButtonView22.getResources()) != null) {
                        string2 = resources2.getString(p.text_color);
                        str2 = string2;
                    }
                    str = str2;
                    str2 = string;
                } else {
                    if (f.p(lightState) && (devicePowerButtonView2 = this.powerControlView) != null && (resources = devicePowerButtonView2.getResources()) != null) {
                        string2 = resources.getString(p.color_white);
                        str2 = string2;
                    }
                    str = str2;
                    str2 = string;
                }
            } else {
                str = null;
            }
            DevicePowerButtonView2 devicePowerButtonView23 = this.powerControlView;
            if (devicePowerButtonView23 != null) {
                devicePowerButtonView23.setButtonTextView(str2, str);
            }
        }
    }

    private final void l(BrightnessPicker brightnessPicker) {
        this.brightnessControlView = brightnessPicker;
        if (brightnessPicker != null) {
            brightnessPicker.setBrightnessChangeListener(this);
        }
    }

    private final void m(ColorSpectrumPickerView colorSpectrumPickerView) {
        this.colorControlView = colorSpectrumPickerView;
        if (colorSpectrumPickerView != null) {
            colorSpectrumPickerView.setSpectrumSelectionListener(this);
        }
    }

    private final void n(DevicePowerButtonView2 devicePowerButtonView2) {
        this.powerControlView = devicePowerButtonView2;
        if (devicePowerButtonView2 != null) {
            devicePowerButtonView2.setOnClickListener(this);
        }
    }

    private final void o(SmartModeView smartModeView) {
        this.smartModeView = smartModeView;
        if (smartModeView != null) {
            smartModeView.setSmartModeChangeListener(this);
        }
    }

    private final void r(WhiteLightCirclePickerView whiteLightCirclePickerView) {
        WhiteLightCirclePickerView whiteLightCirclePickerView2;
        this.whiteLightControlView = whiteLightCirclePickerView;
        if (whiteLightCirclePickerView != null) {
            whiteLightCirclePickerView.setSelectionListener(this);
        }
        WhiteLightCirclePickerView whiteLightCirclePickerView3 = this.whiteLightControlView;
        if (!(whiteLightCirclePickerView3 != null ? whiteLightCirclePickerView3.r() : false)) {
            e(this.deviceContext);
        }
        if (!td0.b.M(this.deviceContext) || (whiteLightCirclePickerView2 = this.whiteLightControlView) == null) {
            return;
        }
        whiteLightCirclePickerView2.setShowText(Boolean.FALSE);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.circle.ColorSpectrumPickerView.a
    public void A(float[] colorHSV, boolean z11, ColorCursor colorCursor) {
        j.h(colorHSV, "colorHSV");
        j.h(colorCursor, "colorCursor");
        r.f(f92051k, "onSpectrumSelectedChanged");
        int[] iArrF = ColorUtils.f(colorHSV);
        int i11 = iArrF[0];
        int i12 = iArrF[1];
        LightState lightState = new LightState();
        lightState.setHue(Integer.valueOf(i11));
        lightState.setSaturation(Integer.valueOf(i12));
        g(lightState, z11);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.circle.WhiteLightCirclePickerView.a
    public void a(Integer value, boolean lastFromUser) {
        r.f(f92051k, "onSelectionChanged");
        LightState lightState = new LightState();
        lightState.setColorTemperature(value);
        g(lightState, lastFromUser);
    }

    public final boolean f() {
        DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
        if (devicePowerButtonView2 != null) {
            return devicePowerButtonView2.w();
        }
        return false;
    }

    public final void h(LightState lightState) {
        ColorSpectrumPickerView colorSpectrumPickerView;
        j.h(lightState, "lightState");
        Integer relayState = lightState.getRelayState();
        if (relayState != null) {
            j.g(relayState, "relayState");
            int iIntValue = relayState.intValue();
            DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
            if (devicePowerButtonView2 != null) {
                devicePowerButtonView2.setPowerState(iIntValue > 0);
            }
        }
        j(lightState);
        Integer brightness = lightState.getBrightness();
        if (brightness != null) {
            j.g(brightness, "brightness");
            int iIntValue2 = brightness.intValue();
            DevicePowerButtonView2 devicePowerButtonView22 = this.powerControlView;
            boolean zW = devicePowerButtonView22 != null ? devicePowerButtonView22.w() : false;
            BrightnessPicker brightnessPicker = this.brightnessControlView;
            if (brightnessPicker != null) {
                brightnessPicker.setBrightness(iIntValue2);
            }
            BrightnessPicker brightnessPicker2 = this.brightnessControlView;
            if (brightnessPicker2 != null) {
                brightnessPicker2.setEnabled(zW);
            }
        }
        if (d.e(lightState)) {
            WhiteLightCirclePickerView whiteLightCirclePickerView = this.whiteLightControlView;
            if (whiteLightCirclePickerView != null) {
                whiteLightCirclePickerView.v();
                whiteLightCirclePickerView.invalidate();
            }
            ColorSpectrumPickerView colorSpectrumPickerView2 = this.colorControlView;
            if (colorSpectrumPickerView2 != null) {
                colorSpectrumPickerView2.C();
                colorSpectrumPickerView2.invalidate();
                return;
            }
            return;
        }
        if (f.j(lightState)) {
            Integer hue = lightState.getHue();
            Integer saturation = lightState.getSaturation();
            if (hue == null || saturation == null) {
                return;
            }
            int iIntValue3 = saturation.intValue();
            int iIntValue4 = hue.intValue();
            ColorSpectrumPickerView colorSpectrumPickerView3 = this.colorControlView;
            if (colorSpectrumPickerView3 != null) {
                colorSpectrumPickerView3.setSelectedColor(Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue3));
            }
            WhiteLightCirclePickerView whiteLightCirclePickerView2 = this.whiteLightControlView;
            if (whiteLightCirclePickerView2 != null) {
                whiteLightCirclePickerView2.v();
                whiteLightCirclePickerView2.invalidate();
                return;
            }
            return;
        }
        if (!f.p(lightState)) {
            if (!f.n(this.deviceContext, lightState) || (colorSpectrumPickerView = this.colorControlView) == null) {
                return;
            }
            colorSpectrumPickerView.C();
            colorSpectrumPickerView.invalidate();
            return;
        }
        Integer colorTemperature = lightState.getColorTemperature();
        if (colorTemperature != null) {
            j.g(colorTemperature, "colorTemperature");
            int iIntValue5 = colorTemperature.intValue();
            WhiteLightCirclePickerView whiteLightCirclePickerView3 = this.whiteLightControlView;
            if (whiteLightCirclePickerView3 != null) {
                whiteLightCirclePickerView3.setSelectedRect(iIntValue5);
            }
            WhiteLightCirclePickerView whiteLightCirclePickerView4 = this.whiteLightControlView;
            if (whiteLightCirclePickerView4 != null) {
                whiteLightCirclePickerView4.invalidate();
            }
            ColorSpectrumPickerView colorSpectrumPickerView4 = this.colorControlView;
            if (colorSpectrumPickerView4 != null) {
                colorSpectrumPickerView4.C();
                colorSpectrumPickerView4.invalidate();
            }
        }
    }

    public final void i(InterfaceC0783b interfaceC0783b) {
        this.listener = interfaceC0783b;
    }

    public final void k(boolean z11, boolean z12, boolean z13) {
        if (z13) {
            DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
            if (devicePowerButtonView2 != null) {
                devicePowerButtonView2.setPowerState(z11);
            }
        } else {
            DevicePowerButtonView2 devicePowerButtonView22 = this.powerControlView;
            if (devicePowerButtonView22 != null) {
                devicePowerButtonView22.setPowerState(false);
            }
        }
        DevicePowerButtonView2 devicePowerButtonView23 = this.powerControlView;
        if (devicePowerButtonView23 != null) {
            devicePowerButtonView23.B(z12);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC0783b interfaceC0783b;
        r.f(f92051k, "onClick");
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = i.button_power;
        if (numValueOf == null || numValueOf.intValue() != i11 || (interfaceC0783b = this.listener) == null) {
            return;
        }
        DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
        interfaceC0783b.J0(devicePowerButtonView2 != null ? devicePowerButtonView2.w() : false);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessPicker.a
    public void p(int i11, boolean z11) {
        r.f(f92051k, "onBrightnessChanged");
        LightState lightState = new LightState();
        lightState.setBrightness(Integer.valueOf(i11));
        g(lightState, z11);
    }

    public final boolean q(View controlView) {
        j.h(controlView, "controlView");
        if (controlView instanceof DevicePowerButtonView2) {
            n((DevicePowerButtonView2) controlView);
            return true;
        }
        if (controlView instanceof BrightnessPicker) {
            l((BrightnessPicker) controlView);
            return true;
        }
        if (controlView instanceof WhiteLightCirclePickerView) {
            r((WhiteLightCirclePickerView) controlView);
            return true;
        }
        if (controlView instanceof ColorSpectrumPickerView) {
            m((ColorSpectrumPickerView) controlView);
            return true;
        }
        if (controlView instanceof SmartModeView) {
            o((SmartModeView) controlView);
            return true;
        }
        if (!(controlView instanceof ViewGroup)) {
            return false;
        }
        d((ViewGroup) controlView);
        return false;
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.SmartModeView.a
    public void c(int i11) {
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.SmartModeView.a
    public void s0(int i11) {
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.SmartModeView.a
    public void b() {
    }
}
