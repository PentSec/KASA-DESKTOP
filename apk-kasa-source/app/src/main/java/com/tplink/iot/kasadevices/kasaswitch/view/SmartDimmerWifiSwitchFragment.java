package com.tplink.iot.kasadevices.kasaswitch.view;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout;
import com.tplink.iot.databinding.FragmentDimmerSwitchKasauiBinding;
import com.tplink.iot.databinding.LayoutDeviceOverheatTipsKasaStyleBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchDetailViewModel;
import com.tplink.iot.kasadevices.common.DeviceBackgroundResolver;
import com.tplink.iot.kasadevices.common.OverheatProtectionFragmentKasaStyle;
import com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment;
import com.tplink.iot.kasadevices.kasaswitch.adapter.DimmerWifiSwitchPageAdapter;
import com.tplink.iot.kasadevices.kasaswitch.preset.LightPresetView;
import com.tplink.iot.kasadevices.kasaswitch.view.x1;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import en.a;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartDimmerWifiSwitchFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 k2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0001lB\u0007¢\u0006\u0004\bi\u0010jJ\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J \u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0012\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u0013\u001a\u00020\bH\u0002J\b\u0010\u0014\u001a\u00020\bH\u0002J\b\u0010\u0015\u001a\u00020\bH\u0002J\b\u0010\u0016\u001a\u00020\bH\u0002J\b\u0010\u0017\u001a\u00020\bH\u0002J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0010H\u0002J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0010H\u0002J\"\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002J\u0018\u0010#\u001a\u00020\b2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u000bH\u0002J\u001a\u0010&\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002J*\u0010(\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002J\u0014\u0010*\u001a\u0004\u0018\u00010$2\b\u0010)\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010-\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016J\b\u0010.\u001a\u00020\bH\u0016J\b\u0010/\u001a\u00020\bH\u0016J\b\u00100\u001a\u00020\bH\u0016J\b\u00101\u001a\u00020\bH\u0016J\b\u00102\u001a\u00020\bH\u0016J\b\u00103\u001a\u00020\bH\u0016J\b\u00104\u001a\u00020\u000bH\u0016J\u000e\u00107\u001a\b\u0012\u0004\u0012\u00020605H\u0016J\u0010\u00108\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\u0018\u0010:\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u00109\u001a\u00020\u001bH\u0016J\u0010\u0010<\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u000bH\u0016J\u0012\u0010?\u001a\u00020\b2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016J\u0012\u0010@\u001a\u00020\b2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016J\u0012\u0010A\u001a\u00020\b2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016J$\u0010F\u001a\u00020\b2\b\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010\"\u001a\u00020\u000b2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016J\u0012\u0010H\u001a\u00020\b2\b\u0010G\u001a\u0004\u0018\u00010$H\u0016J\b\u0010I\u001a\u00020\bH\u0016J\u0010\u0010K\u001a\u00020\b2\u0006\u0010J\u001a\u00020\u001bH\u0016J\b\u0010L\u001a\u00020\bH\u0016J\b\u0010M\u001a\u00020\bH\u0016J\b\u0010N\u001a\u00020\bH\u0016J\b\u0010O\u001a\u00020\bH\u0016R\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010V\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010X\u001a\u0004\bY\u0010ZR\u001e\u0010_\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010&¨\u0006m"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SmartDimmerWifiSwitchFragment;", "Lcom/tplink/iot/kasadevices/common/view/IoTMVVMKasaBaseFragment;", "Lcom/tplink/iot/databinding/FragmentDimmerSwitchKasauiBinding;", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchDetailViewModel;", "Lcom/tplink/iot/kasadevices/kasaswitch/view/x1$b;", "Lcom/tplink/hellotp/ui/tab/impl/CustomizableTabLayout$c;", "Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetView$a;", "Len/a$d;", "Lpf0/j;", "ih", "hh", "", "onSize", "offSize", "failedSize", "qh", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", "it", "ph", "kh", "lh", "jh", "ch", "Ig", "device", "rh", "sh", "", "isOn", "isReachable", "animate", "fh", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "vm", "position", "Pg", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "I", "inProgress", "Z2", "ioTWiFiSwitchDevice", "eh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initView", "ne", "onResume", "onPause", "Ke", "Fe", "kd", "", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$c;", "jd", "J0", "lastFromUser", "L7", FirebaseAnalytics.Param.LEVEL, "k2", "Lcom/tplink/hellotp/ui/tab/impl/CustomizableTabLayout$e;", "tab", "G6", "n7", "U9", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/view/View;", "v", "W9", "newLightState", "P3", "Cd", "on", "p4", "uc", "G0", "n0", "onDestroy", "Lcom/tplink/iot/kasadevices/kasaswitch/view/x1;", "r", "Lcom/tplink/iot/kasadevices/kasaswitch/view/x1;", "wifiSwitchController", "s", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", "mIoTWiFiSwitchDevice", "Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetView;", "Lpf0/f;", "Lg", "()Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetView;", "presetsView", "", "w", "Ljava/util/List;", "presets", "x", "Lcom/tplinkra/iot/devices/common/LightState;", "editLightState", "Lcom/tplink/hellotp/features/device/e;", "y", "Lcom/tplink/hellotp/features/device/e;", "deviceRateLimiter", "z", "mLastBrightness", "<init>", "()V", "B", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartDimmerWifiSwitchFragment extends IoTMVVMKasaBaseFragment<FragmentDimmerSwitchKasauiBinding, WiFiSwitchDetailViewModel> implements x1.b, CustomizableTabLayout.c, LightPresetView.a, a.d {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String H = kotlin.jvm.internal.m.b(SmartDimmerWifiSwitchFragment.class).b();
    public Map<Integer, View> A = new LinkedHashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private x1 wifiSwitchController;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private IoTWiFiSwitchDevice mIoTWiFiSwitchDevice;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f presetsView;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private List<Integer> presets;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private LightState editLightState;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.features.device.e deviceRateLimiter;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private int mLastBrightness;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartDimmerWifiSwitchFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SmartDimmerWifiSwitchFragment$a;", "", "", "deviceIdMd5", "Lcom/tplink/iot/kasadevices/kasaswitch/view/SmartDimmerWifiSwitchFragment;", "b", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "SPOTLIGHT_SCALE", "F", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return SmartDimmerWifiSwitchFragment.H;
        }

        public final SmartDimmerWifiSwitchFragment b(String deviceIdMd5) {
            kotlin.jvm.internal.j.h(deviceIdMd5, "deviceIdMd5");
            SmartDimmerWifiSwitchFragment smartDimmerWifiSwitchFragment = new SmartDimmerWifiSwitchFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMd5);
            smartDimmerWifiSwitchFragment.setArguments(bundle);
            return smartDimmerWifiSwitchFragment;
        }

        private Companion() {
        }
    }

    public SmartDimmerWifiSwitchFragment() {
        super(WiFiSwitchDetailViewModel.class);
        this.presetsView = kotlin.b.b(new yf0.a<LightPresetView>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment$presetsView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LightPresetView invoke() {
                LightPresetView lightPresetView = this.this$0.rd().f31249s;
                kotlin.jvm.internal.j.g(lightPresetView, "mBinding.layoutPresetView");
                return lightPresetView;
            }
        });
        this.deviceRateLimiter = new com.tplink.hellotp.features.device.e(0.0d, 0.0d, 0.0d, 0.0d, 15, null);
    }

    static /* synthetic */ void Hg(SmartDimmerWifiSwitchFragment smartDimmerWifiSwitchFragment, boolean z11, boolean z12, boolean z13, boolean z14, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z13 = true;
        }
        smartDimmerWifiSwitchFragment.Z2(z11, z12, z13, z14);
    }

    private final void I(LightState lightState, boolean z11) {
        if (lightState != null) {
            x1 x1Var = this.wifiSwitchController;
            x1 x1Var2 = null;
            if (x1Var == null) {
                kotlin.jvm.internal.j.y("wifiSwitchController");
                x1Var = null;
            }
            if (!x1Var.e()) {
                Hg(this, true, false, false, false, 4, null);
                je(false);
                yd().k1(true);
                WiFiSwitchDetailViewModel wiFiSwitchDetailViewModelYd = yd();
                Integer brightness = lightState.getBrightness();
                kotlin.jvm.internal.j.g(brightness, "lightState.brightness");
                wiFiSwitchDetailViewModelYd.h1(brightness.intValue());
            }
            x1 x1Var3 = this.wifiSwitchController;
            if (x1Var3 == null) {
                kotlin.jvm.internal.j.y("wifiSwitchController");
            } else {
                x1Var2 = x1Var3;
            }
            x1Var2.g(lightState);
        }
    }

    private final void Ig() {
        if (com.tplink.iot.devicefeature.autooff.f.f(this.mIoTWiFiSwitchDevice)) {
            ze0.q<AutoOffConfig> qVarO0 = yd().O0().o0(bf0.a.a());
            final yf0.l<AutoOffConfig, pf0.j> lVar = new yf0.l<AutoOffConfig, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment$getAutoOffConfigAndRefreshIfNeeded$1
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
                        SmartDimmerWifiSwitchFragment smartDimmerWifiSwitchFragment = this.this$0;
                        IoTWiFiSwitchDevice ioTWiFiSwitchDevice = smartDimmerWifiSwitchFragment.mIoTWiFiSwitchDevice;
                        kotlin.jvm.internal.j.e(ioTWiFiSwitchDevice);
                        smartDimmerWifiSwitchFragment.rh(ioTWiFiSwitchDevice);
                    }
                }
            };
            qVarO0.G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.g
                @Override // df0.g
                public final void accept(Object obj) {
                    SmartDimmerWifiSwitchFragment.Jg(lVar, obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jg(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LightPresetView Lg() {
        return (LightPresetView) this.presetsView.getValue();
    }

    private final void Pg(LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel, int i11) {
        Integer brightness;
        LightState lightState = lightPresetSelectionItemViewModel.getLightState();
        I(lightState, true);
        if (Lg().O()) {
            Lg().G();
        }
        rd().f31252x.R(1);
        if (lightState == null || (brightness = lightState.getBrightness()) == null) {
            return;
        }
        yd().h1(brightness.intValue());
    }

    private final void Z2(boolean z11, boolean z12, boolean z13, boolean z14) {
        x1 x1Var = this.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        x1Var.l(z11, z12, z13);
        fh(z11, z13, z14);
        if (z11) {
            return;
        }
        Lg().G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ch() {
        rd().f31236a.f37079a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartDimmerWifiSwitchFragment.dh(this.f43051a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dh(SmartDimmerWifiSwitchFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        OverheatProtectionFragmentKasaStyle overheatProtectionFragmentKasaStyle = new OverheatProtectionFragmentKasaStyle();
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = this$0.getString(R.string.overheat_120_protection_explanation);
        kotlin.jvm.internal.j.g(string, "getString(R.string.overh…0_protection_explanation)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"120"}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        OverheatProtectionFragmentKasaStyle overheatProtectionFragmentKasaStyleTc = overheatProtectionFragmentKasaStyle.Tc(str);
        String string2 = this$0.getString(R.string.use_overheat_device_again_100_explanation);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.use_o…ce_again_100_explanation)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{"100"}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        overheatProtectionFragmentKasaStyleTc.Pc(str2).Rc(2).show(this$0.getParentFragmentManager(), (String) null);
    }

    private final LightState eh(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
        if (ioTWiFiSwitchDevice == null) {
            return null;
        }
        LightState lightState = new LightState();
        lightState.setBrightness(Integer.valueOf(ioTWiFiSwitchDevice.getBrightness()));
        lightState.setRelayState(Integer.valueOf(ioTWiFiSwitchDevice.isDeviceOn() ? 1 : 0));
        lightState.setMode(LightMode.NORMAL);
        return lightState;
    }

    private final void fh(boolean z11, boolean z12, boolean z13) {
        if (z13 && z12) {
            rd().H.b(z11, 2.0f);
        } else {
            rd().H.setFullScreenLight(z11, 2.0f);
        }
        if (z11 && z12) {
            rd().f31252x.setVisibility(0);
        } else {
            rd().f31252x.setVisibility(4);
        }
        if (z11 && z12) {
            return;
        }
        Lg().G();
        sd().f32677a.setCurrentItem(0);
    }

    static /* synthetic */ void gh(SmartDimmerWifiSwitchFragment smartDimmerWifiSwitchFragment, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        smartDimmerWifiSwitchFragment.fh(z11, z12, z13);
    }

    private final void hh() {
        Lg().setExternalItemClickListener(this);
        Lg().setListener(this);
    }

    private final void ih() {
        List<Integer> listI = ds.a.i();
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        List<String> listJ = ds.a.j(contextRequireContext);
        Context context = sd().f32677a.getContext();
        kotlin.jvm.internal.j.g(context, "mContentExtBinding.viewPager.context");
        x1 x1Var = this.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        sd().f32677a.setAdapter(new DimmerWifiSwitchPageAdapter(context, listI, listJ, x1Var));
        sd().f32677a.setOffscreenPageLimit(listI.size());
        rd().f31252x.setupWithViewPager(sd().f32677a);
        rd().f31252x.a(this);
    }

    private final void jh() {
        LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding = rd().f31236a;
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.color_FAEFE6));
        layoutDeviceOverheatTipsKasaStyleBinding.f37081c.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setText(R.string.overheat_detail_cool_down);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setTextColor(ContextCompat.getColor(requireContext(), R.color.color_FF9A3D));
        layoutDeviceOverheatTipsKasaStyleBinding.f37080b.setImageResource(2131231837);
        ch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kh() {
        View root = rd().f31236a.getRoot();
        kotlin.jvm.internal.j.g(root, "mBinding.cardDeviceOverheat.root");
        IoTWiFiSwitchDevice ioTWiFiSwitchDevice = this.mIoTWiFiSwitchDevice;
        String overheatStatus = ioTWiFiSwitchDevice != null ? ioTWiFiSwitchDevice.getOverheatStatus() : null;
        if (kotlin.jvm.internal.j.c(overheatStatus, EnumOverheatStatus.OVERHEATED.getValue())) {
            lh();
        } else if (kotlin.jvm.internal.j.c(overheatStatus, EnumOverheatStatus.COOL_DOWN.getValue())) {
            jh();
        } else {
            root.setVisibility(8);
        }
    }

    private final void lh() {
        LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding = rd().f31236a;
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.color_FAEFE6));
        layoutDeviceOverheatTipsKasaStyleBinding.f37081c.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setText(R.string.overheat_detail_warning);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setTextColor(ContextCompat.getColor(requireContext(), R.color.color_FF9A3D));
        ch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ph(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
        LightState lightStateEh = eh(ioTWiFiSwitchDevice);
        if (lightStateEh != null) {
            x1 x1Var = this.wifiSwitchController;
            if (x1Var == null) {
                kotlin.jvm.internal.j.y("wifiSwitchController");
                x1Var = null;
            }
            x1Var.g(lightStateEh);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qh(int i11, int i12, int i13) {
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
    public static final void re(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rh(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
        boolean zIsDeviceOn = ioTWiFiSwitchDevice.isDeviceOn();
        qb0.a.d(SmartWifiSwitchFragment.INSTANCE.a(), "mIsOn = " + zIsDeviceOn);
        x1 x1Var = null;
        if (!zIsDeviceOn) {
            x1 x1Var2 = this.wifiSwitchController;
            if (x1Var2 == null) {
                kotlin.jvm.internal.j.y("wifiSwitchController");
            } else {
                x1Var = x1Var2;
            }
            x1Var.d();
            return;
        }
        if (yd().getIsSupportAutoOff().get() && com.tplink.iot.devicefeature.autooff.f.f(ioTWiFiSwitchDevice)) {
            sh(ioTWiFiSwitchDevice);
            return;
        }
        x1 x1Var3 = this.wifiSwitchController;
        if (x1Var3 == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
        } else {
            x1Var = x1Var3;
        }
        x1Var.d();
    }

    private final void sh(final IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
        Integer numP0 = yd().P0();
        if (numP0 == null) {
            final IoTDataWrapper ioTDataWrapper = new IoTDataWrapper(Boolean.FALSE);
            yd().O0().H(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.o
                @Override // df0.g
                public final void accept(Object obj) {
                    SmartDimmerWifiSwitchFragment.wh(this.f43068a, (io.reactivex.disposables.b) obj);
                }
            }).z0(1L).W0(1L).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.p
                @Override // df0.g
                public final void accept(Object obj) {
                    SmartDimmerWifiSwitchFragment.th(ioTDataWrapper, ioTWiFiSwitchDevice, this, (AutoOffConfig) obj);
                }
            }).B(new df0.a() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.q
                @Override // df0.a
                public final void run() {
                    SmartDimmerWifiSwitchFragment.uh(ioTDataWrapper, this);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.r
                @Override // df0.g
                public final void accept(Object obj) {
                    SmartDimmerWifiSwitchFragment.vh(this.f43079a, (Throwable) obj);
                }
            }).L0();
            return;
        }
        long jC = com.tplink.iot.devicefeature.autooff.f.c(ioTWiFiSwitchDevice);
        x1 x1Var = this.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        x1Var.u(jC, numP0.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(IoTDataWrapper successBeginAutoOff, IoTWiFiSwitchDevice device, SmartDimmerWifiSwitchFragment this$0, AutoOffConfig autoOffConfig) {
        kotlin.jvm.internal.j.h(successBeginAutoOff, "$successBeginAutoOff");
        kotlin.jvm.internal.j.h(device, "$device");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(autoOffConfig, "<name for destructuring parameter 0>");
        int delayMin = autoOffConfig.getDelayMin();
        successBeginAutoOff.setData(Boolean.TRUE);
        long jC = com.tplink.iot.devicefeature.autooff.f.c(device);
        x1 x1Var = this$0.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        x1Var.u(jC, delayMin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(IoTDataWrapper successBeginAutoOff, SmartDimmerWifiSwitchFragment this$0) {
        kotlin.jvm.internal.j.h(successBeginAutoOff, "$successBeginAutoOff");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.j();
        if (org.apache.commons.lang.b.d((Boolean) successBeginAutoOff.getData())) {
            return;
        }
        x1 x1Var = this$0.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        x1Var.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(SmartDimmerWifiSwitchFragment this$0, Throwable th2) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.A(this$0.getActivity(), R.string.common_operation_failed);
        x1 x1Var = this$0.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        x1Var.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(SmartDimmerWifiSwitchFragment this$0, io.reactivex.disposables.b bVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.w(this$0.getActivity());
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

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.x1.b
    public void G0() {
        yd().M0();
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.x1.b
    public void J0(boolean z11) {
        x1 x1Var = this.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        x1Var.l(z11, true, true);
        je(true);
        yd().k1(z11);
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public void Ke() {
        x1 x1Var = this.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        x1Var.t(getMBaseALIoTDevice());
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.x1.b
    public void L7(LightState lightState, boolean z11) {
        kotlin.jvm.internal.j.h(lightState, "lightState");
        x1 x1Var = this.wifiSwitchController;
        x1 x1Var2 = null;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        if (x1Var.e()) {
            if (Lg().O()) {
                Lg().r0(lightState);
            } else {
                Lg().G();
            }
            BaseALIoTDevice mBaseALIoTDevice = getMBaseALIoTDevice();
            if (mBaseALIoTDevice != null) {
                this.deviceRateLimiter.f(mBaseALIoTDevice);
            }
            if (z11 || !this.deviceRateLimiter.d()) {
                int i11 = this.mLastBrightness;
                Integer brightness = lightState.getBrightness();
                if (brightness != null && i11 == brightness.intValue()) {
                    return;
                }
                x1 x1Var3 = this.wifiSwitchController;
                if (x1Var3 == null) {
                    kotlin.jvm.internal.j.y("wifiSwitchController");
                } else {
                    x1Var2 = x1Var3;
                }
                x1Var2.j(this.mLastBrightness);
                WiFiSwitchDetailViewModel wiFiSwitchDetailViewModelYd = yd();
                Integer brightness2 = lightState.getBrightness();
                kotlin.jvm.internal.j.g(brightness2, "lightState.brightness");
                wiFiSwitchDetailViewModelYd.i1(brightness2.intValue(), z11);
                Integer brightness3 = lightState.getBrightness();
                kotlin.jvm.internal.j.g(brightness3, "lightState.brightness");
                this.mLastBrightness = brightness3.intValue();
                je(false);
            }
        }
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.preset.LightPresetView.a
    public void P3(LightState lightState) {
        if (lightState != null) {
            try {
                Integer pos = lightState.getIndex();
                List<Integer> list = this.presets;
                if (list != null) {
                    kotlin.jvm.internal.j.g(pos, "pos");
                    int iIntValue = pos.intValue();
                    Integer brightness = lightState.getBrightness();
                    kotlin.jvm.internal.j.g(brightness, "newLightState.brightness");
                    list.set(iIntValue, brightness);
                }
            } catch (IndexOutOfBoundsException e11) {
                com.tplink.hellotp.util.r.b(H, com.tplink.hellotp.util.r.d(e11));
            }
        }
        this.editLightState = lightState;
        List<Integer> list2 = this.presets;
        if (list2 != null) {
            yd().j1(list2);
        }
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelM = Lg().M(i11);
        LightState lightState = lightPresetSelectionItemViewModelM != null ? lightPresetSelectionItemViewModelM.getLightState() : null;
        if (lightPresetSelectionItemViewModelM == null || lightState == null) {
            return;
        }
        Pg(lightPresetSelectionItemViewModelM, i11);
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.A.clear();
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public void initView() {
        super.initView();
        ih();
        hh();
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public List<MultiFeaturesGridView.FeatureData> jd() {
        return kotlin.collections.r.n(new MultiFeaturesGridView.FeatureData(R.drawable.ic_schedule, R.string.plug_schedule, 0, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_timer, R.string.plug_timer, 2, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_away, R.string.plug_mode_away, 1, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_runtime_switch, R.string.plug_runtime, 3, null, 8, null));
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public int kd() {
        return R.layout.fragment_dimmer_switch_kasaui;
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.x1.b
    public void n0() {
        yd().n1(false);
        ze0.q<Long> qVarF1 = ze0.q.f1(1L, TimeUnit.SECONDS);
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment$onCountdownFinish$1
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
        qVarF1.G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.h
            @Override // df0.g
            public final void accept(Object obj) {
                SmartDimmerWifiSwitchFragment.ah(lVar, obj);
            }
        }).L0();
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment
    public void ne() {
        super.ne();
        LiveData<IoTWiFiSwitchDevice> liveDataU0 = yd().U0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<IoTWiFiSwitchDevice, pf0.j> lVar = new yf0.l<IoTWiFiSwitchDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
                invoke2(ioTWiFiSwitchDevice);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice r12) {
                /*
                    Method dump skipped, instruction units count: 240
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment$subscribeToViewModel$1.invoke2(com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice):void");
            }
        };
        liveDataU0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartDimmerWifiSwitchFragment.mh(lVar, obj);
            }
        });
        LiveData<List<Integer>> liveDataR0 = yd().R0();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<List<? extends Integer>, pf0.j> lVar2 = new yf0.l<List<? extends Integer>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends Integer> list) {
                invoke2((List<Integer>) list);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(java.util.List<java.lang.Integer> r5) {
                /*
                    r4 = this;
                    if (r5 == 0) goto L4a
                    boolean r0 = r5.isEmpty()
                    if (r0 != 0) goto L4a
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment r0 = r4.this$0
                    com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice r0 = com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment.Vf(r0)
                    r1 = 0
                    if (r0 == 0) goto L19
                    boolean r0 = r0.getSmartSwitchState()
                    r2 = 1
                    if (r0 != r2) goto L19
                    goto L1a
                L19:
                    r2 = r1
                L1a:
                    if (r2 == 0) goto L1d
                    goto L4a
                L1d:
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment r0 = r4.this$0
                    com.tplink.iot.kasadevices.kasaswitch.preset.LightPresetView r0 = com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment.bg(r0)
                    r0.setVisibility(r1)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment r0 = r4.this$0
                    java.util.List r5 = kotlin.jvm.internal.q.c(r5)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment.sg(r0, r5)
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment r5 = r4.this$0
                    java.util.List r5 = com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment.ag(r5)
                    if (r5 == 0) goto L49
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment r0 = r4.this$0
                    com.tplink.iot.databinding.FragmentBaseIotDeviceDetailKasauiBinding r0 = com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment.Sf(r0)
                    com.tplink.iot.kasadevices.kasaswitch.preset.LightPresetView r0 = r0.f31249s
                    java.lang.String r2 = "mBinding.layoutPresetView"
                    kotlin.jvm.internal.j.g(r0, r2)
                    r2 = 2
                    r3 = 0
                    com.tplink.iot.kasadevices.kasaswitch.preset.LightPresetView.E0(r0, r5, r1, r2, r3)
                L49:
                    return
                L4a:
                    com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment r5 = r4.this$0
                    com.tplink.iot.kasadevices.kasaswitch.preset.LightPresetView r5 = com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment.bg(r5)
                    r0 = 8
                    r5.setVisibility(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment$subscribeToViewModel$2.invoke2(java.util.List):void");
            }
        };
        liveDataR0.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartDimmerWifiSwitchFragment.nh(lVar2, obj);
            }
        });
        SingleLiveEvent<Boolean> singleLiveEventB1 = yd().b1();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment$subscribeToViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (!it.booleanValue()) {
                    this.this$0.rd().f31249s.s0();
                    return;
                }
                qb0.a.d(SmartDimmerWifiSwitchFragment.INSTANCE.a(), "getSavePresetListLiveData");
                LightState lightState = this.this$0.editLightState;
                if (lightState != null) {
                    this.this$0.rd().f31249s.wb(lightState);
                }
            }
        };
        singleLiveEventB1.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartDimmerWifiSwitchFragment.oh(lVar3, obj);
            }
        });
        LiveData<List<String>> liveDataS0 = yd().S0();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final yf0.l<List<? extends String>, pf0.j> lVar4 = new yf0.l<List<? extends String>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment$subscribeToViewModel$4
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
                this.this$0.qh(i11, i12, i13);
            }
        };
        liveDataS0.observe(viewLifecycleOwner4, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartDimmerWifiSwitchFragment.pe(lVar4, obj);
            }
        });
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataQ0 = ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).Q0();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        final yf0.l<List<BaseALIoTDevice>, pf0.j> lVar5 = new yf0.l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment$subscribeToViewModel$5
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
                this.this$0.qh(i11, i12, i13);
            }
        };
        mutableLiveDataQ0.observe(viewLifecycleOwner5, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SmartDimmerWifiSwitchFragment.re(lVar5, obj);
            }
        });
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        x1 x1Var = new x1();
        this.wifiSwitchController = x1Var;
        x1Var.k(this);
        fe(TPIoTClientManager.M1(getMDeviceIdMD5()).getIoTDevice());
        x1 x1Var2 = this.wifiSwitchController;
        if (x1Var2 == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var2 = null;
        }
        x1Var2.t(getMBaseALIoTDevice());
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        x1 x1Var = this.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        x1Var.f();
        super.onDestroy();
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        rd().f31249s.G();
    }

    @Override // com.tplink.iot.kasadevices.common.view.IoTMVVMKasaBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Ig();
        yd().Q0();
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

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void G6(CustomizableTabLayout.e eVar) {
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void U9(CustomizableTabLayout.e eVar) {
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.x1.b
    public void k2(int i11) {
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void n7(CustomizableTabLayout.e eVar) {
    }
}
