package com.tplink.iot.kasadevices.kasaswitch.view;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.DevicePowerButtonView2;
import com.tplink.hellotp.features.device.detail.dimmer.DevicePowerButtonView3;
import com.tplink.hellotp.features.device.detail.fan.FanControllerView;
import com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessPicker;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout;
import com.tplink.libbaseui.base.widget.CountdownRingView;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;

/* JADX INFO: compiled from: WifiSwitchController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 &2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002,\tB\u0007¢\u0006\u0004\bL\u0010MJ\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0011H\u0002J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013J\u0012\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0013H\u0016J\u0018\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J\u0010\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\u000e\u0010 \u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019J\u001e\u0010$\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0015J\u000e\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0019J\u000e\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'J\u0006\u0010*\u001a\u00020\u0015J\u0010\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u0019H\u0016J\u0006\u0010-\u001a\u00020\bJ\u0016\u00101\u001a\u00020\b2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u0019J\u0006\u00102\u001a\u00020\bJ\b\u00103\u001a\u00020\bH\u0016J\b\u00104\u001a\u00020\bH\u0016J\u0006\u00105\u001a\u00020\bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u00106R\u0018\u00108\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010>R$\u0010F\u001a\u0004\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010K\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010G\u001a\u0004\b9\u0010H\"\u0004\bI\u0010J¨\u0006N"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/x1;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/hellotp/features/device/detail/light/picker/compositepicker/brightness/BrightnessPicker$a;", "Lcom/tplink/hellotp/features/device/detail/fan/FanControllerView$a;", "Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout$a;", "Lcom/tplink/libbaseui/base/widget/CountdownRingView$a;", "Landroid/view/ViewGroup;", "viewContainer", "Lpf0/j;", "b", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;", "pageView", "o", "Lcom/tplink/hellotp/features/device/detail/dimmer/DevicePowerButtonView3;", "q", "Lcom/tplink/hellotp/features/device/detail/light/picker/compositepicker/brightness/BrightnessPicker;", "m", "Lcom/tplink/hellotp/features/device/detail/fan/FanControllerView;", "n", "Landroid/view/View;", "controlView", "", "r", "v", "onClick", "", DefaultStatesBean.KEY_BRIGHTNESS, "lastFromUser", "p", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "t", "h", "isOn", "inProgress", "isReachable", "l", "fanLevel", "i", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "g", "e", FirebaseAnalytics.Param.LEVEL, "a", "d", "", "remainMillis", "totalMinutes", "u", "s", "G0", "n0", "f", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;", "powerControlView", "c", "Lcom/tplink/hellotp/features/device/detail/light/picker/compositepicker/brightness/BrightnessPicker;", "brightnessControlView", "Lcom/tplink/hellotp/features/device/detail/fan/FanControllerView;", "fanControllerView", "Lcom/tplink/hellotp/features/device/detail/dimmer/DevicePowerButtonView3;", "powerControlViewV3", "Lcom/tplink/iot/kasadevices/kasaswitch/view/x1$b;", "Lcom/tplink/iot/kasadevices/kasaswitch/view/x1$b;", "getListener", "()Lcom/tplink/iot/kasadevices/kasaswitch/view/x1$b;", "k", "(Lcom/tplink/iot/kasadevices/kasaswitch/view/x1$b;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "I", "()I", "j", "(I)V", "lastSetBrightness", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class x1 implements View.OnClickListener, BrightnessPicker.a, FanControllerView.a, AutoOffCountdownLayout.a, CountdownRingView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice baseALIoTDevice;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private DevicePowerButtonView2 powerControlView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private BrightnessPicker brightnessControlView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private FanControllerView fanControllerView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private DevicePowerButtonView3 powerControlViewV3;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b listener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int lastSetBrightness;

    /* JADX INFO: compiled from: WifiSwitchController.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H&J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&J\b\u0010\r\u001a\u00020\u0004H&J\b\u0010\u000e\u001a\u00020\u0004H&¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/x1$b;", "", "", "isOn", "Lpf0/j;", "J0", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "lastFromUser", "L7", "", FirebaseAnalytics.Param.LEVEL, "k2", "G0", "n0", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void G0();

        void J0(boolean z11);

        void L7(LightState lightState, boolean z11);

        void k2(int i11);

        void n0();
    }

    private final void b(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        if (childCount < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            View childView = viewGroup.getChildAt(i11);
            kotlin.jvm.internal.j.g(childView, "childView");
            if (r(childView) || i11 == childCount) {
                return;
            } else {
                i11++;
            }
        }
    }

    private final void m(BrightnessPicker brightnessPicker) {
        this.brightnessControlView = brightnessPicker;
        if (brightnessPicker != null) {
            brightnessPicker.setEnabled(true);
        }
        BrightnessPicker brightnessPicker2 = this.brightnessControlView;
        if (brightnessPicker2 != null) {
            brightnessPicker2.setBrightnessChangeListener(this);
        }
    }

    private final void n(FanControllerView fanControllerView) {
        this.fanControllerView = fanControllerView;
        if (fanControllerView != null) {
            fanControllerView.setFanModeOrLevelChangeListener(this);
        }
    }

    private final void o(DevicePowerButtonView2 devicePowerButtonView2) {
        this.powerControlView = devicePowerButtonView2;
        if (devicePowerButtonView2 != null) {
            devicePowerButtonView2.setOnClickListener(this);
        }
    }

    private final void q(DevicePowerButtonView3 devicePowerButtonView3) {
        CountdownRingView countingDownRingView;
        AutoOffCountdownLayout autoOffCountdownLayout;
        this.powerControlViewV3 = devicePowerButtonView3;
        DevicePowerButtonView2 powerControlView = devicePowerButtonView3 != null ? devicePowerButtonView3.getPowerControlView() : null;
        this.powerControlView = powerControlView;
        if (powerControlView != null) {
            powerControlView.setOnClickListener(this);
        }
        DevicePowerButtonView3 devicePowerButtonView32 = this.powerControlViewV3;
        if (devicePowerButtonView32 != null && (autoOffCountdownLayout = devicePowerButtonView32.getAutoOffCountdownLayout()) != null) {
            autoOffCountdownLayout.setCallback(this);
        }
        DevicePowerButtonView3 devicePowerButtonView33 = this.powerControlViewV3;
        if (devicePowerButtonView33 == null || (countingDownRingView = devicePowerButtonView33.getCountingDownRingView()) == null) {
            return;
        }
        countingDownRingView.setCallback(this);
    }

    @Override // com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout.a
    public void G0() {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.G0();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.fan.FanControllerView.a
    public void a(int i11) {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.k2(i11);
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getLastSetBrightness() {
        return this.lastSetBrightness;
    }

    public final void d() {
        CountdownRingView countingDownRingView;
        AutoOffCountdownLayout autoOffCountdownLayout;
        DevicePowerButtonView3 devicePowerButtonView3 = this.powerControlViewV3;
        CountdownRingView countingDownRingView2 = devicePowerButtonView3 != null ? devicePowerButtonView3.getCountingDownRingView() : null;
        if (countingDownRingView2 != null) {
            countingDownRingView2.setVisibility(4);
        }
        DevicePowerButtonView3 devicePowerButtonView32 = this.powerControlViewV3;
        AutoOffCountdownLayout autoOffCountdownLayout2 = devicePowerButtonView32 != null ? devicePowerButtonView32.getAutoOffCountdownLayout() : null;
        if (autoOffCountdownLayout2 != null) {
            autoOffCountdownLayout2.setVisibility(8);
        }
        DevicePowerButtonView3 devicePowerButtonView33 = this.powerControlViewV3;
        View ringCircle = devicePowerButtonView33 != null ? devicePowerButtonView33.getRingCircle() : null;
        if (ringCircle != null) {
            ringCircle.setVisibility(0);
        }
        DevicePowerButtonView3 devicePowerButtonView34 = this.powerControlViewV3;
        if (devicePowerButtonView34 != null && (autoOffCountdownLayout = devicePowerButtonView34.getAutoOffCountdownLayout()) != null) {
            autoOffCountdownLayout.g();
        }
        DevicePowerButtonView3 devicePowerButtonView35 = this.powerControlViewV3;
        if (devicePowerButtonView35 == null || (countingDownRingView = devicePowerButtonView35.getCountingDownRingView()) == null) {
            return;
        }
        countingDownRingView.p();
    }

    public final boolean e() {
        DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
        if (devicePowerButtonView2 != null) {
            return devicePowerButtonView2.w();
        }
        return false;
    }

    public final void f() {
        AutoOffCountdownLayout autoOffCountdownLayout;
        CountdownRingView countingDownRingView;
        DevicePowerButtonView3 devicePowerButtonView3 = this.powerControlViewV3;
        if (devicePowerButtonView3 != null && (countingDownRingView = devicePowerButtonView3.getCountingDownRingView()) != null) {
            countingDownRingView.p();
        }
        DevicePowerButtonView3 devicePowerButtonView32 = this.powerControlViewV3;
        if (devicePowerButtonView32 == null || (autoOffCountdownLayout = devicePowerButtonView32.getAutoOffCountdownLayout()) == null) {
            return;
        }
        autoOffCountdownLayout.g();
    }

    public final void g(LightState lightState) {
        kotlin.jvm.internal.j.h(lightState, "lightState");
        Integer brightness = lightState.getBrightness();
        if (brightness != null) {
            kotlin.jvm.internal.j.g(brightness, "brightness");
            int iIntValue = brightness.intValue();
            DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
            boolean zW = devicePowerButtonView2 != null ? devicePowerButtonView2.w() : false;
            BrightnessPicker brightnessPicker = this.brightnessControlView;
            if (brightnessPicker != null) {
                brightnessPicker.setBrightness(iIntValue);
            }
            BrightnessPicker brightnessPicker2 = this.brightnessControlView;
            if (brightnessPicker2 == null) {
                return;
            }
            brightnessPicker2.setEnabled(zW);
        }
    }

    public final void h(int i11) {
        BrightnessPicker brightnessPicker = this.brightnessControlView;
        if (brightnessPicker == null) {
            return;
        }
        brightnessPicker.setBrightness(i11);
    }

    public final void i(int i11) {
        FanControllerView fanControllerView = this.fanControllerView;
        if (fanControllerView != null) {
            fanControllerView.setFanLevel(i11);
        }
    }

    public final void j(int i11) {
        this.lastSetBrightness = i11;
    }

    public final void k(b bVar) {
        this.listener = bVar;
    }

    public final void l(boolean z11, boolean z12, boolean z13) {
        if (z13) {
            DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
            if (devicePowerButtonView2 != null) {
                devicePowerButtonView2.setPowerState(z11);
            }
            BrightnessPicker brightnessPicker = this.brightnessControlView;
            if (brightnessPicker != null) {
                brightnessPicker.setEnabled(z11);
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

    @Override // com.tplink.libbaseui.base.widget.CountdownRingView.a
    public void n0() {
        d();
        b bVar = this.listener;
        if (bVar != null) {
            bVar.n0();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.button_power || (bVar = this.listener) == null) {
            return;
        }
        DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
        bVar.J0(devicePowerButtonView2 != null ? devicePowerButtonView2.w() : false);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessPicker.a
    public void p(int i11, boolean z11) {
        LightState lightState = new LightState();
        lightState.setBrightness(Integer.valueOf(i11));
        b bVar = this.listener;
        if (bVar != null) {
            bVar.L7(lightState, z11);
        }
    }

    public final boolean r(View controlView) {
        kotlin.jvm.internal.j.h(controlView, "controlView");
        if (controlView instanceof DevicePowerButtonView2) {
            o((DevicePowerButtonView2) controlView);
            return true;
        }
        if (controlView instanceof BrightnessPicker) {
            m((BrightnessPicker) controlView);
            return true;
        }
        if (controlView instanceof FanControllerView) {
            n((FanControllerView) controlView);
            return true;
        }
        if (controlView instanceof DevicePowerButtonView3) {
            q((DevicePowerButtonView3) controlView);
            return true;
        }
        if (!(controlView instanceof ViewGroup)) {
            return false;
        }
        b((ViewGroup) controlView);
        return false;
    }

    public final void s() {
        DevicePowerButtonView3 devicePowerButtonView3 = this.powerControlViewV3;
        CountdownRingView countingDownRingView = devicePowerButtonView3 != null ? devicePowerButtonView3.getCountingDownRingView() : null;
        if (countingDownRingView != null) {
            countingDownRingView.setVisibility(0);
        }
        DevicePowerButtonView3 devicePowerButtonView32 = this.powerControlViewV3;
        AutoOffCountdownLayout autoOffCountdownLayout = devicePowerButtonView32 != null ? devicePowerButtonView32.getAutoOffCountdownLayout() : null;
        if (autoOffCountdownLayout != null) {
            autoOffCountdownLayout.setVisibility(0);
        }
        DevicePowerButtonView3 devicePowerButtonView33 = this.powerControlViewV3;
        View ringCircle = devicePowerButtonView33 != null ? devicePowerButtonView33.getRingCircle() : null;
        if (ringCircle == null) {
            return;
        }
        ringCircle.setVisibility(8);
    }

    public final void t(BaseALIoTDevice baseALIoTDevice) {
        this.baseALIoTDevice = baseALIoTDevice;
    }

    public final void u(long j11, int i11) {
        AutoOffCountdownLayout autoOffCountdownLayout;
        CountdownRingView countingDownRingView;
        s();
        DevicePowerButtonView3 devicePowerButtonView3 = this.powerControlViewV3;
        if (devicePowerButtonView3 != null && (countingDownRingView = devicePowerButtonView3.getCountingDownRingView()) != null) {
            countingDownRingView.n(j11, ((long) i11) * 60000);
        }
        DevicePowerButtonView3 devicePowerButtonView32 = this.powerControlViewV3;
        if (devicePowerButtonView32 == null || (autoOffCountdownLayout = devicePowerButtonView32.getAutoOffCountdownLayout()) == null) {
            return;
        }
        autoOffCountdownLayout.f(j11);
    }
}
