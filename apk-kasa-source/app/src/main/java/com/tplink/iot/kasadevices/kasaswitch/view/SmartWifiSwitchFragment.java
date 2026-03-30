package com.tplink.iot.kasadevices.kasaswitch.view;

import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.hellotp.features.device.DevicePowerButtonView2;
import com.tplink.iot.databinding.FragmentSmartSwitchKasauiBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchDetailViewModel;
import com.tplink.iot.kasadevices.common.DeviceBackgroundResolver;
import com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout;
import com.tplink.libbaseui.base.widget.CountdownRingView;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartWifiSwitchFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 G2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001HB\u0007¢\u0006\u0004\bE\u0010FJ \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0018\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0002J\u0018\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0002J\u0018\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0006H\u0002J\b\u0010\u001c\u001a\u00020\nH\u0002J\b\u0010\u001d\u001a\u00020\nH\u0002J\b\u0010\u001e\u001a\u00020\nH\u0016J\b\u0010\u001f\u001a\u00020\nH\u0016J\b\u0010 \u001a\u00020\nH\u0016J\u0012\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016J\b\u0010$\u001a\u00020\nH\u0016J\b\u0010%\u001a\u00020\nH\u0016J\b\u0010&\u001a\u00020\u0006H\u0016J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\b\u0010*\u001a\u00020\nH\u0016J\b\u0010+\u001a\u00020\nH\u0016J\u0010\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u0011H\u0016J\b\u0010.\u001a\u00020\nH\u0016J\b\u0010/\u001a\u00020\nH\u0016J\b\u00100\u001a\u00020\nH\u0016R\u0018\u00103\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006I"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SmartWifiSwitchFragment;", "Lcom/tplink/iot/kasadevices/common/view/IoTMVVMKasaBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSmartSwitchKasauiBinding;", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchDetailViewModel;", "Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout$a;", "Lcom/tplink/libbaseui/base/widget/CountdownRingView$a;", "", "onSize", "offSize", "failedSize", "Lpf0/j;", "Jg", "dg", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", "device", "Lg", "ah", "", "isOn", "gh", "inProgress", "vg", "animate", "tg", "", "remainMillis", "totalMinutes", "Pg", "yg", "ng", "onResume", "initView", "ne", "Landroid/view/View;", "v", "onClick", "Ke", "Fe", "kd", "", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$c;", "jd", "Cd", "G0", "on", "p4", "uc", "n0", "onDestroy", "r", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", "mIoTWiFiSwitchDevice", "s", "J", "mLastSwitchTimeInMillis", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;", "powerButtonView", "w", "Landroid/view/View;", "ringCircle", "Lcom/tplink/libbaseui/base/widget/CountdownRingView;", "x", "Lcom/tplink/libbaseui/base/widget/CountdownRingView;", "countdownRingView", "Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout;", "y", "Lcom/tplink/libbaseui/base/view/autooff/AutoOffCountdownLayout;", "autoOffCountdownLayout", "<init>", "()V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartWifiSwitchFragment extends IoTMVVMKasaBaseFragment<FragmentSmartSwitchKasauiBinding, WiFiSwitchDetailViewModel> implements AutoOffCountdownLayout.a, CountdownRingView.a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String B = kotlin.jvm.internal.m.b(SmartWifiSwitchFragment.class).b();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private IoTWiFiSwitchDevice mIoTWiFiSwitchDevice;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private long mLastSwitchTimeInMillis;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private DevicePowerButtonView2 powerButtonView;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private View ringCircle;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private CountdownRingView countdownRingView;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private AutoOffCountdownLayout autoOffCountdownLayout;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Map<Integer, View> f42920z = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartWifiSwitchFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SmartWifiSwitchFragment$a;", "", "", "deviceIdMd5", "Lcom/tplink/iot/kasadevices/kasaswitch/view/SmartWifiSwitchFragment;", "b", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "SPOTLIGHT_SCALE", "F", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return SmartWifiSwitchFragment.B;
        }

        public final SmartWifiSwitchFragment b(String deviceIdMd5) {
            kotlin.jvm.internal.j.h(deviceIdMd5, "deviceIdMd5");
            SmartWifiSwitchFragment smartWifiSwitchFragment = new SmartWifiSwitchFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMd5);
            smartWifiSwitchFragment.setArguments(bundle);
            return smartWifiSwitchFragment;
        }

        private Companion() {
        }
    }

    public SmartWifiSwitchFragment() {
        super(WiFiSwitchDetailViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ig(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Jg(int i11, int i12, int i13) {
        boolean z11;
        boolean z12;
        boolean z13;
        String string = i11 != 0 ? i11 == 1 ? getString(R.string.one_device_on, 1) : getString(R.string.devices_on, Integer.valueOf(i11)) : "";
        kotlin.jvm.internal.j.g(string, "if (onSize != 0) {\n     …      }\n        } else \"\"");
        String string2 = i12 != 0 ? i12 == 1 ? getString(R.string.one_device_off, 1) : getString(R.string.devices_off, Integer.valueOf(i12)) : "";
        kotlin.jvm.internal.j.g(string2, "if (offSize != 0) {\n    …      }\n        } else \"\"");
        String string3 = i13 != 0 ? i13 == 1 ? getString(R.string.one_device_unknown, 1) : getString(R.string.devices_unknown, Integer.valueOf(i13)) : "";
        kotlin.jvm.internal.j.g(string3, "if (failedSize != 0) {\n …      }\n        } else \"\"");
        StringBuilder sb2 = new StringBuilder();
        if (i11 != 0) {
            sb2.append(string);
            z11 = true;
        } else {
            z11 = false;
        }
        if (i12 != 0) {
            if (sb2.length() > 0) {
                sb2.append("\n");
            }
            sb2.append(string2);
            z12 = true;
        } else {
            z12 = false;
        }
        if (i13 != 0) {
            if (sb2.length() > 0) {
                sb2.append("\n");
            }
            sb2.append(string3);
            z13 = true;
        } else {
            z13 = false;
        }
        if (sb2.length() == 0) {
            sb2.append(getString(R.string.no_devices_yet));
        }
        rd().f31253y.setText(sb2.toString());
        rd().f31243i.d(z11, z12, z13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Lg(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
        boolean zIsDeviceOn = ioTWiFiSwitchDevice.isDeviceOn();
        qb0.a.d(B, "mIsOn = " + zIsDeviceOn);
        boolean z11 = false;
        if (!zIsDeviceOn) {
            gh(false);
            return;
        }
        if (yd().getIsSupportAutoOff().get() && com.tplink.iot.devicefeature.autooff.f.f(ioTWiFiSwitchDevice)) {
            z11 = true;
        }
        if (z11) {
            ah(ioTWiFiSwitchDevice);
        } else {
            gh(true);
        }
    }

    private final void Pg(long j11, int i11) {
        yg();
        sd().f34851c.n(j11, ((long) i11) * 60000);
        sd().f34849a.f(j11);
    }

    private final void ah(final IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
        Integer numP0 = yd().P0();
        if (numP0 != null) {
            Pg(com.tplink.iot.devicefeature.autooff.f.c(ioTWiFiSwitchDevice), numP0.intValue());
        } else {
            final IoTDataWrapper ioTDataWrapper = new IoTDataWrapper(Boolean.FALSE);
            yd().O0().H(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.e0
                @Override // df0.g
                public final void accept(Object obj) {
                    SmartWifiSwitchFragment.ch(this.f43035a, (io.reactivex.disposables.b) obj);
                }
            }).z0(1L).W0(1L).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.f0
                @Override // df0.g
                public final void accept(Object obj) {
                    SmartWifiSwitchFragment.dh(ioTDataWrapper, ioTWiFiSwitchDevice, this, (AutoOffConfig) obj);
                }
            }).B(new df0.a() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.g0
                @Override // df0.a
                public final void run() {
                    SmartWifiSwitchFragment.eh(ioTDataWrapper, this, ioTWiFiSwitchDevice);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.h0
                @Override // df0.g
                public final void accept(Object obj) {
                    SmartWifiSwitchFragment.fh(this.f43048a, ioTWiFiSwitchDevice, (Throwable) obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ch(SmartWifiSwitchFragment this$0, io.reactivex.disposables.b bVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.w(this$0.getActivity());
    }

    private final void dg() {
        if (com.tplink.iot.devicefeature.autooff.f.f(this.mIoTWiFiSwitchDevice)) {
            ze0.q<AutoOffConfig> qVarO0 = yd().O0().o0(bf0.a.a());
            final yf0.l<AutoOffConfig, pf0.j> lVar = new yf0.l<AutoOffConfig, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment$getAutoOffConfigAndRefreshIfNeeded$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(AutoOffConfig autoOffConfig) {
                    invoke2(autoOffConfig);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(AutoOffConfig autoOffConfig) {
                    if (this.this$0.mIoTWiFiSwitchDevice != null) {
                        SmartWifiSwitchFragment smartWifiSwitchFragment = this.this$0;
                        IoTWiFiSwitchDevice ioTWiFiSwitchDevice = smartWifiSwitchFragment.mIoTWiFiSwitchDevice;
                        kotlin.jvm.internal.j.e(ioTWiFiSwitchDevice);
                        smartWifiSwitchFragment.Lg(ioTWiFiSwitchDevice);
                    }
                }
            };
            qVarO0.G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.c0
                @Override // df0.g
                public final void accept(Object obj) {
                    SmartWifiSwitchFragment.lg(lVar, obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dh(IoTDataWrapper successBeginAutoOff, IoTWiFiSwitchDevice device, SmartWifiSwitchFragment this$0, AutoOffConfig autoOffConfig) {
        kotlin.jvm.internal.j.h(successBeginAutoOff, "$successBeginAutoOff");
        kotlin.jvm.internal.j.h(device, "$device");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(autoOffConfig, "<name for destructuring parameter 0>");
        int delayMin = autoOffConfig.getDelayMin();
        successBeginAutoOff.setData(Boolean.TRUE);
        this$0.Pg(com.tplink.iot.devicefeature.autooff.f.c(device), delayMin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void eh(IoTDataWrapper successBeginAutoOff, SmartWifiSwitchFragment this$0, IoTWiFiSwitchDevice device) {
        kotlin.jvm.internal.j.h(successBeginAutoOff, "$successBeginAutoOff");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(device, "$device");
        com.tplink.libbaseui.base.utils.f0.j();
        if (org.apache.commons.lang.b.d((Boolean) successBeginAutoOff.getData())) {
            return;
        }
        this$0.gh(device.isDeviceOn());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fh(SmartWifiSwitchFragment this$0, IoTWiFiSwitchDevice device, Throwable th2) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(device, "$device");
        com.tplink.libbaseui.base.utils.f0.A(this$0.getActivity(), R.string.common_operation_failed);
        this$0.gh(device.isDeviceOn());
    }

    private final void gh(boolean z11) {
        ng();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ng() {
        sd().f34851c.setVisibility(4);
        sd().f34849a.setVisibility(8);
        View view = this.ringCircle;
        if (view != null) {
            view.setVisibility(0);
        }
        sd().f34849a.g();
        sd().f34851c.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tg(boolean z11, boolean z12) {
        vg(z11, false);
        if (z12) {
            rd().H.b(z11, 2.0f);
        } else {
            rd().H.setFullScreenLight(z11, 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vg(boolean z11, boolean z12) {
        DevicePowerButtonView2 devicePowerButtonView2 = this.powerButtonView;
        if (devicePowerButtonView2 != null) {
            devicePowerButtonView2.setPowerState(z11);
        }
        DevicePowerButtonView2 devicePowerButtonView22 = this.powerButtonView;
        if (devicePowerButtonView22 != null) {
            devicePowerButtonView22.B(z12);
        }
    }

    private final void yg() {
        sd().f34851c.setVisibility(0);
        sd().f34849a.setVisibility(0);
        View view = this.ringCircle;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public void Cd() {
        Ad(WiFiSwitchSettingsKasaStyleActivity.class, getMDeviceIdMD5());
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public void Fe() {
        BaseALIoTDevice mBaseALIoTDevice = getMBaseALIoTDevice();
        if (mBaseALIoTDevice != null) {
            DeviceBackgroundResolver deviceBackgroundResolver = getDeviceBackgroundResolver();
            StateListDrawable stateListDrawableH = deviceBackgroundResolver != null ? deviceBackgroundResolver.h(EnumDeviceType.fromType(mBaseALIoTDevice.getDeviceType()), EnumSwitchAvatarType.INSTANCE.a(mBaseALIoTDevice.getDeviceIcon())) : null;
            if (stateListDrawableH != null) {
                rd().f31246p.setImageDrawable(stateListDrawableH);
            }
        }
    }

    @Override // com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout.a
    public void G0() {
        yd().M0();
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f42920z.clear();
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public void initView() {
        super.initView();
        View view = sd().f34850b;
        DevicePowerButtonView2 devicePowerButtonView2 = view instanceof DevicePowerButtonView2 ? (DevicePowerButtonView2) view : null;
        this.powerButtonView = devicePowerButtonView2;
        if (devicePowerButtonView2 != null) {
            devicePowerButtonView2.setOnClickListener(this);
        }
        this.ringCircle = sd().getRoot().findViewById(R.id.ring_circle);
        this.countdownRingView = (CountdownRingView) sd().getRoot().findViewById(R.id.countdown_ring_view);
        this.autoOffCountdownLayout = (AutoOffCountdownLayout) sd().getRoot().findViewById(R.id.auto_off_countdown_layout);
        sd().f34849a.setCallback(this);
        sd().f34851c.setCallback(this);
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public List<MultiFeaturesGridView.FeatureData> jd() {
        return kotlin.collections.r.n(new MultiFeaturesGridView.FeatureData(R.drawable.ic_schedule, R.string.plug_schedule, 0, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_timer, R.string.plug_timer, 2, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_away, R.string.plug_mode_away, 1, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_runtime_switch, R.string.plug_runtime, 3, null, 8, null));
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public int kd() {
        return R.layout.fragment_smart_switch_kasaui;
    }

    @Override // com.tplink.libbaseui.base.widget.CountdownRingView.a
    public void n0() {
        ng();
        yd().n1(false);
        ze0.q<Long> qVarF1 = ze0.q.f1(1L, TimeUnit.SECONDS);
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment$onCountdownFinish$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                this.this$0.yd().u0();
            }
        };
        qVarF1.G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.d0
            @Override // df0.g
            public final void accept(Object obj) {
                SmartWifiSwitchFragment.sg(lVar, obj);
            }
        }).L0();
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public void ne() {
        super.ne();
        LiveData<IoTWiFiSwitchDevice> liveDataU0 = yd().U0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<IoTWiFiSwitchDevice, pf0.j> lVar = new yf0.l<IoTWiFiSwitchDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
                invoke2(ioTWiFiSwitchDevice);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice r5) {
                /*
                    r4 = this;
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r0 = r4.this$0
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.Vf(r0, r5)
                    r0 = 0
                    if (r5 == 0) goto Ld
                    boolean r1 = r5.isDeviceOn()
                    goto Le
                Ld:
                    r1 = r0
                Le:
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r2 = r4.this$0
                    com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchDetailViewModel r2 = com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.Pf(r2)
                    androidx.databinding.ObservableBoolean r2 = r2.getIsSwitchOn()
                    r2.set(r1)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r2 = r4.this$0
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.ag(r2, r1, r0)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r2 = r4.this$0
                    boolean r3 = com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.Lf(r2)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.Xf(r2, r1, r3)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r2 = r4.this$0
                    com.tplink.iot.databinding.FragmentBaseIotDeviceDetailKasauiBinding r2 = com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.Ff(r2)
                    com.tplink.hellotp.ui.svg.AppSVGImageView r2 = r2.f31246p
                    r2.setActivated(r1)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r1 = r4.this$0
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.Wf(r1, r0)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r1 = r4.this$0
                    com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice r1 = com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.If(r1)
                    if (r1 == 0) goto L4d
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r1 = r4.this$0
                    com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice r2 = com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.If(r1)
                    kotlin.jvm.internal.j.e(r2)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.cg(r1, r2)
                L4d:
                    if (r5 == 0) goto L57
                    boolean r5 = r5.getSmartSwitchState()
                    r1 = 1
                    if (r5 != r1) goto L57
                    goto L58
                L57:
                    r1 = r0
                L58:
                    r5 = 4
                    if (r1 == 0) goto L88
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r1 = r4.this$0
                    com.tplink.iot.databinding.FragmentBaseIotDeviceDetailKasauiBinding r1 = com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.Ff(r1)
                    android.widget.FrameLayout r1 = r1.f31240e
                    r1.setVisibility(r5)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r1 = r4.this$0
                    com.tplink.iot.databinding.FragmentBaseIotDeviceDetailKasauiBinding r1 = com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.Ff(r1)
                    androidx.constraintlayout.widget.ConstraintLayout r1 = r1.f31239d
                    r1.setVisibility(r0)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r0 = r4.this$0
                    com.tplink.iot.databinding.FragmentBaseIotDeviceDetailKasauiBinding r0 = com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.Ff(r0)
                    com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout r0 = r0.f31252x
                    r0.setVisibility(r5)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r0 = r4.this$0
                    com.tplink.iot.databinding.FragmentBaseIotDeviceDetailKasauiBinding r0 = com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.Ff(r0)
                    com.tplink.iot.widget.viewgroup.MultiFeaturesGridView r0 = r0.f31251w
                    r0.setVisibility(r5)
                    goto La9
                L88:
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r1 = r4.this$0
                    com.tplink.iot.databinding.FragmentBaseIotDeviceDetailKasauiBinding r1 = com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.Ff(r1)
                    android.widget.FrameLayout r1 = r1.f31240e
                    r1.setVisibility(r0)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r1 = r4.this$0
                    com.tplink.iot.databinding.FragmentBaseIotDeviceDetailKasauiBinding r1 = com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.Ff(r1)
                    androidx.constraintlayout.widget.ConstraintLayout r1 = r1.f31239d
                    r1.setVisibility(r5)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment r5 = r4.this$0
                    com.tplink.iot.databinding.FragmentBaseIotDeviceDetailKasauiBinding r5 = com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment.Ff(r5)
                    com.tplink.iot.widget.viewgroup.MultiFeaturesGridView r5 = r5.f31251w
                    r5.setVisibility(r0)
                La9:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment$subscribeToViewModel$1.invoke2(com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice):void");
            }
        };
        liveDataU0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartWifiSwitchFragment.zg(lVar, obj);
            }
        });
        LiveData<List<String>> liveDataS0 = yd().S0();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<List<? extends String>, pf0.j> lVar2 = new yf0.l<List<? extends String>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends String> list) {
                invoke2((List<String>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<String> list) {
                Iterator<String> it = list.iterator();
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (it.hasNext()) {
                    BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(it.next()));
                    if (baseALIoTDeviceW0 == null || !baseALIoTDeviceW0.isOnline()) {
                        i13++;
                    } else if (baseALIoTDeviceW0.isDeviceOn()) {
                        i11++;
                    } else {
                        i12++;
                    }
                }
                this.this$0.Jg(i11, i12, i13);
            }
        };
        liveDataS0.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartWifiSwitchFragment.Hg(lVar2, obj);
            }
        });
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataQ0 = ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).Q0();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<List<BaseALIoTDevice>, pf0.j> lVar3 = new yf0.l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartWifiSwitchFragment$subscribeToViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<BaseALIoTDevice> list) {
                if (this.this$0.yd().S0().getValue() == null) {
                    return;
                }
                List<String> value = this.this$0.yd().S0().getValue();
                kotlin.jvm.internal.j.e(value);
                Iterator<String> it = value.iterator();
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (it.hasNext()) {
                    BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(it.next()));
                    if (baseALIoTDeviceW0 == null || !baseALIoTDeviceW0.isOnline()) {
                        i13++;
                    } else if (baseALIoTDeviceW0.isDeviceOn()) {
                        i11++;
                    } else {
                        i12++;
                    }
                }
                this.this$0.Jg(i11, i12, i13);
            }
        };
        mutableLiveDataQ0.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartWifiSwitchFragment.Ig(lVar3, obj);
            }
        });
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.button_power) {
            super.onClick(view);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mLastSwitchTimeInMillis < 500) {
            return;
        }
        this.mLastSwitchTimeInMillis = jCurrentTimeMillis;
        boolean z11 = !yd().getIsSwitchOn().get();
        vg(z11, true);
        je(true);
        yd().k1(z11);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        CountdownRingView countdownRingView = this.countdownRingView;
        if (countdownRingView != null) {
            countdownRingView.p();
        }
        AutoOffCountdownLayout autoOffCountdownLayout = this.autoOffCountdownLayout;
        if (autoOffCountdownLayout != null) {
            autoOffCountdownLayout.g();
        }
        super.onDestroy();
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        dg();
        if (yd().getIsSupportSmartSwitch().get()) {
            yd().T0();
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment, com.tplink.iot.devices.switches.widget.GroupOnOffView.a
    public void p4(boolean z11) {
        yd().q1(z11);
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment, com.tplink.iot.devices.switches.widget.GroupOnOffView.a
    public void uc() {
        yd().s1();
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public void Ke() {
    }
}
