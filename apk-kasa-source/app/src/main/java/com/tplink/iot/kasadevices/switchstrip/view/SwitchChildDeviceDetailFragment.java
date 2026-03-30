package com.tplink.iot.kasadevices.switchstrip.view;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout;
import com.tplink.iot.databinding.FragmentDimmerSwitchKasauiBinding;
import com.tplink.iot.databinding.LayoutDeviceOverheatTipsKasaStyleBinding;
import com.tplink.iot.devices.powerstrip.view.OverheatProtectionHelpFragment;
import com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripDetailViewModel;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchDetailViewModel;
import com.tplink.iot.kasadevices.common.DeviceBackgroundResolver;
import com.tplink.iot.kasadevices.kasaswitch.adapter.DimmerWifiSwitchPageAdapter;
import com.tplink.iot.kasadevices.kasaswitch.preset.LightPresetView;
import com.tplink.iot.kasadevices.kasaswitch.view.SmartDimmerWifiSwitchFragment;
import com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchSettingsKasaStyleActivity;
import com.tplink.iot.kasadevices.kasaswitch.view.x1;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.iot.devices.common.LightState;
import en.a;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: SwitchChildDeviceDetailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 z2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0001{B\u0007¢\u0006\u0004\bx\u0010yJ\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\tH\u0002J\"\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0002J\b\u0010\u0012\u001a\u00020\tH\u0002J\b\u0010\u0013\u001a\u00020\tH\u0002J\b\u0010\u0014\u001a\u00020\tH\u0002J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0018\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u001a\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u000f\u001a\u00020\rH\u0002J*\u0010!\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0002J\u0012\u0010$\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010%\u001a\u00020\tH\u0016J\b\u0010&\u001a\u00020\tH\u0016J\b\u0010'\u001a\u00020\tH\u0016J\u000e\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020\rJ\b\u0010*\u001a\u00020\u001aH\u0016J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016J\b\u0010.\u001a\u00020\tH\u0016J\b\u0010/\u001a\u00020\tH\u0016J\b\u00100\u001a\u00020\tH\u0016J\u0010\u00101\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u00103\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\rH\u0016J\u0010\u00105\u001a\u00020\t2\u0006\u00104\u001a\u00020\u001aH\u0016J\b\u00106\u001a\u00020\tH\u0016J\b\u00107\u001a\u00020\tH\u0016J\u0012\u0010:\u001a\u00020\t2\b\u00109\u001a\u0004\u0018\u000108H\u0016J\u0012\u0010;\u001a\u00020\t2\b\u00109\u001a\u0004\u0018\u000108H\u0016J\u0012\u0010<\u001a\u00020\t2\b\u00109\u001a\u0004\u0018\u000108H\u0016J\u0012\u0010>\u001a\u00020\t2\b\u0010=\u001a\u0004\u0018\u00010\u001dH\u0016J$\u0010C\u001a\u00020\t2\b\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010B\u001a\u0004\u0018\u00010AH\u0016J\u0012\u0010D\u001a\u00020\t2\b\u0010B\u001a\u0004\u0018\u00010AH\u0016R\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001b\u0010R\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001e\u0010U\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u001b\u0010\\\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010O\u001a\u0004\bZ\u0010[R\u001b\u0010_\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010O\u001a\u0004\b^\u0010[R\u001b\u0010b\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010O\u001a\u0004\ba\u0010[R\u001b\u0010g\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010O\u001a\u0004\be\u0010fR\u001b\u0010j\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010O\u001a\u0004\bi\u0010fR\u001b\u0010o\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010O\u001a\u0004\bm\u0010nR\u001b\u0010q\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010O\u001a\u0004\bp\u0010nR\u0014\u0010u\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010w\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010\u001f¨\u0006|"}, d2 = {"Lcom/tplink/iot/kasadevices/switchstrip/view/SwitchChildDeviceDetailFragment;", "Lcom/tplink/iot/kasadevices/switchstrip/view/StripChildBaseFragmentKasaUi;", "Lcom/tplink/iot/databinding/FragmentDimmerSwitchKasauiBinding;", "Lcom/tplink/iot/devices/switchstrip/viewmodel/SwitchStripDetailViewModel;", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchDetailViewModel;", "Lcom/tplink/iot/kasadevices/kasaswitch/view/x1$b;", "Lcom/tplink/hellotp/ui/tab/impl/CustomizableTabLayout$c;", "Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetView$a;", "Len/a$d;", "Lpf0/j;", "Lg", "Jg", "ah", "", "isOn", "isReachable", "animate", "zg", "ch", "Pg", "vg", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV2$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "dh", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "vm", "", "position", "lg", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "I", "inProgress", "Z2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onPause", "initView", "fe", "on", "Ig", "Wc", "", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$c;", "Vc", "ve", "re", "td", "J0", "lastFromUser", "L7", FirebaseAnalytics.Param.LEVEL, "k2", "G0", "n0", "Lcom/tplink/hellotp/ui/tab/impl/CustomizableTabLayout$e;", "tab", "G6", "n7", "U9", "newLightState", "P3", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/view/View;", "v", "W9", "onClick", "Lcom/tplink/iot/kasadevices/kasaswitch/view/x1;", "q", "Lcom/tplink/iot/kasadevices/kasaswitch/view/x1;", "wifiSwitchController", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", "r", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", "mIoTWiFiSwitchDevice", "Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetView;", "s", "Lpf0/f;", "ag", "()Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetView;", "presetsView", "", "Ljava/util/List;", "presets", "w", "Lcom/tplinkra/iot/devices/common/LightState;", "editLightState", "x", "bg", "()Landroid/view/View;", "sleepModeView", "y", "Xf", "itemStandard", "z", "Wf", "itemSleep", "Landroid/widget/ImageView;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Vf", "()Landroid/widget/ImageView;", "imageStandard", "B", "Sf", "imageSleep", "Landroid/widget/TextView;", "H", "dg", "()Landroid/widget/TextView;", "textStandard", "cg", "textSleep", "Lcom/tplink/hellotp/features/device/e;", "L", "Lcom/tplink/hellotp/features/device/e;", "deviceRateLimiter", "M", "mLastBrightness", "<init>", "()V", "Q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchChildDeviceDetailFragment extends StripChildBaseFragmentKasaUi<FragmentDimmerSwitchKasauiBinding, SwitchStripDetailViewModel, WiFiSwitchDetailViewModel> implements x1.b, CustomizableTabLayout.c, LightPresetView.a, a.d {

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String W = kotlin.jvm.internal.m.b(SwitchChildDeviceDetailFragment.class).b();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final pf0.f imageStandard;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final pf0.f imageSleep;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final pf0.f textStandard;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final pf0.f textSleep;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final com.tplink.hellotp.features.device.e deviceRateLimiter;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private int mLastBrightness;
    public Map<Integer, View> P = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private x1 wifiSwitchController;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private IoTWiFiSwitchDevice mIoTWiFiSwitchDevice;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f presetsView;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private List<Integer> presets;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private LightState editLightState;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f sleepModeView;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f itemStandard;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f itemSleep;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.switchstrip.view.SwitchChildDeviceDetailFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchChildDeviceDetailFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/kasadevices/switchstrip/view/SwitchChildDeviceDetailFragment$a;", "", "", "deviceIdMd5", "parentDeviceMd5", "Lcom/tplink/iot/kasadevices/switchstrip/view/SwitchChildDeviceDetailFragment;", "b", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "SPOTLIGHT_SCALE", "F", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return SwitchChildDeviceDetailFragment.W;
        }

        public final SwitchChildDeviceDetailFragment b(String deviceIdMd5, String parentDeviceMd5) {
            kotlin.jvm.internal.j.h(deviceIdMd5, "deviceIdMd5");
            kotlin.jvm.internal.j.h(parentDeviceMd5, "parentDeviceMd5");
            SwitchChildDeviceDetailFragment switchChildDeviceDetailFragment = new SwitchChildDeviceDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMd5);
            bundle.putString("PARENT_DEVICE_ID_MD5", parentDeviceMd5);
            switchChildDeviceDetailFragment.setArguments(bundle);
            return switchChildDeviceDetailFragment;
        }

        private Companion() {
        }
    }

    public SwitchChildDeviceDetailFragment() {
        super(SwitchStripDetailViewModel.class, WiFiSwitchDetailViewModel.class);
        this.presetsView = kotlin.b.b(new yf0.a<LightPresetView>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchChildDeviceDetailFragment$presetsView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LightPresetView invoke() {
                LightPresetView lightPresetView = this.this$0.cd().f31231x;
                kotlin.jvm.internal.j.g(lightPresetView, "mBinding.layoutPresetView");
                return lightPresetView;
            }
        });
        this.sleepModeView = kotlin.b.b(new yf0.a<ConstraintLayout>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchChildDeviceDetailFragment$sleepModeView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ConstraintLayout invoke() {
                return this.this$0.cd().f31232y;
            }
        });
        this.itemStandard = kotlin.b.b(new yf0.a<LinearLayout>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchChildDeviceDetailFragment$itemStandard$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LinearLayout invoke() {
                return this.this$0.cd().f31224o;
            }
        });
        this.itemSleep = kotlin.b.b(new yf0.a<LinearLayout>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchChildDeviceDetailFragment$itemSleep$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LinearLayout invoke() {
                return this.this$0.cd().f31223k;
            }
        });
        this.imageStandard = kotlin.b.b(new yf0.a<ImageView>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchChildDeviceDetailFragment$imageStandard$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ImageView invoke() {
                ImageView imageView = this.this$0.cd().f31230w;
                kotlin.jvm.internal.j.g(imageView, "mBinding.ivStandardMode");
                return imageView;
            }
        });
        this.imageSleep = kotlin.b.b(new yf0.a<ImageView>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchChildDeviceDetailFragment$imageSleep$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ImageView invoke() {
                ImageView imageView = this.this$0.cd().f31229v;
                kotlin.jvm.internal.j.g(imageView, "mBinding.ivSleepMode");
                return imageView;
            }
        });
        this.textStandard = kotlin.b.b(new yf0.a<TextViewPlus>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchChildDeviceDetailFragment$textStandard$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final TextViewPlus invoke() {
                return this.this$0.cd().P;
            }
        });
        this.textSleep = kotlin.b.b(new yf0.a<TextViewPlus>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchChildDeviceDetailFragment$textSleep$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final TextViewPlus invoke() {
                return this.this$0.cd().M;
            }
        });
        this.deviceRateLimiter = new com.tplink.hellotp.features.device.e(0.0d, 0.0d, 0.0d, 0.0d, 15, null);
    }

    static /* synthetic */ void Hg(SwitchChildDeviceDetailFragment switchChildDeviceDetailFragment, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        switchChildDeviceDetailFragment.zg(z11, z12, z13);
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
                Pf(this, true, false, false, false, 4, null);
                Wd(false);
                rd().k1(true);
                WiFiSwitchDetailViewModel wiFiSwitchDetailViewModelRd = rd();
                Integer brightness = lightState.getBrightness();
                kotlin.jvm.internal.j.g(brightness, "lightState.brightness");
                wiFiSwitchDetailViewModelRd.h1(brightness.intValue());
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

    private final void Jg() {
        ag().setExternalItemClickListener(this);
        ag().setListener(this);
    }

    private final void Lg() {
        ds.a aVar = ds.a.f74850a;
        List<Integer> listA = aVar.a(getMDeviceIdMD5());
        String mDeviceIdMD5 = getMDeviceIdMD5();
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        List<String> listB = aVar.b(mDeviceIdMD5, contextRequireContext);
        Context context = gd().f32677a.getContext();
        kotlin.jvm.internal.j.g(context, "mContentExtBinding.viewPager.context");
        x1 x1Var = this.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        gd().f32677a.setAdapter(new DimmerWifiSwitchPageAdapter(context, listA, listB, x1Var));
        gd().f32677a.setOffscreenPageLimit(listA.size());
        cd().H.setupWithViewPager(gd().f32677a);
        cd().H.a(this);
    }

    static /* synthetic */ void Pf(SwitchChildDeviceDetailFragment switchChildDeviceDetailFragment, boolean z11, boolean z12, boolean z13, boolean z14, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z13 = true;
        }
        switchChildDeviceDetailFragment.Z2(z11, z12, z13, z14);
    }

    private final void Pg() {
        LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding = cd().f31215a;
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.local_only_tip_bg));
        layoutDeviceOverheatTipsKasaStyleBinding.f37081c.setVisibility(8);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setText(R.string.overheat_detail_cool_down);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_cool_down));
        layoutDeviceOverheatTipsKasaStyleBinding.f37080b.setImageResource(R.drawable.more_local_only);
        vg();
    }

    private final ImageView Sf() {
        return (ImageView) this.imageSleep.getValue();
    }

    private final ImageView Vf() {
        return (ImageView) this.imageStandard.getValue();
    }

    private final View Wf() {
        Object value = this.itemSleep.getValue();
        kotlin.jvm.internal.j.g(value, "<get-itemSleep>(...)");
        return (View) value;
    }

    private final View Xf() {
        Object value = this.itemStandard.getValue();
        kotlin.jvm.internal.j.g(value, "<get-itemStandard>(...)");
        return (View) value;
    }

    private final void Z2(boolean z11, boolean z12, boolean z13, boolean z14) {
        x1 x1Var = this.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        x1Var.l(z11, z12, z13);
        zg(z11, z13, z14);
        if (z11) {
            return;
        }
        ag().G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LightPresetView ag() {
        return (LightPresetView) this.presetsView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ah() {
        View root = cd().f31215a.getRoot();
        kotlin.jvm.internal.j.g(root, "mBinding.cardDeviceOverheat.root");
        IoTWiFiSwitchDevice ioTWiFiSwitchDevice = this.mIoTWiFiSwitchDevice;
        String overheatStatus = ioTWiFiSwitchDevice != null ? ioTWiFiSwitchDevice.getOverheatStatus() : null;
        if (kotlin.jvm.internal.j.c(overheatStatus, EnumOverheatStatus.OVERHEATED.getValue())) {
            ch();
        } else if (kotlin.jvm.internal.j.c(overheatStatus, EnumOverheatStatus.COOL_DOWN.getValue())) {
            Pg();
        } else {
            root.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View bg() {
        Object value = this.sleepModeView.getValue();
        kotlin.jvm.internal.j.g(value, "<get-sleepModeView>(...)");
        return (View) value;
    }

    private final TextView cg() {
        Object value = this.textSleep.getValue();
        kotlin.jvm.internal.j.g(value, "<get-textSleep>(...)");
        return (TextView) value;
    }

    private final void ch() {
        LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding = cd().f31215a;
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.overheat_warning_bg));
        layoutDeviceOverheatTipsKasaStyleBinding.f37081c.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setText(R.string.overheat_detail_warning);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setTextColor(ContextCompat.getColor(requireContext(), R.color.common_iot_red));
        vg();
    }

    private final TextView dg() {
        Object value = this.textStandard.getValue();
        kotlin.jvm.internal.j.g(value, "<get-textStandard>(...)");
        return (TextView) value;
    }

    private final void dh(TPMaterialDialogV2.d dVar) {
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(getContext());
        Context context = getContext();
        TPMaterialDialogV2 tPMaterialDialogV2Create = builder.j(context != null ? context.getString(R.string.operation_quit_sleep_mode_dialog_message) : null).o(R.string.button_ok_uppercase, R.color.muted_blue, dVar).g(8, 8).setCancelable(false).c(false).create();
        kotlin.jvm.internal.j.g(tPMaterialDialogV2Create, "builder\n                …                .create()");
        tPMaterialDialogV2Create.show();
        w10.c.c1(getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void eh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void lg(LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel, int i11) {
        Integer brightness;
        LightState lightState = lightPresetSelectionItemViewModel.getLightState();
        I(lightState, true);
        if (ag().O()) {
            ag().G();
        }
        cd().H.R(1);
        if (lightState == null || (brightness = lightState.getBrightness()) == null) {
            return;
        }
        rd().h1(brightness.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ng(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sg(SwitchChildDeviceDetailFragment this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.rd().p1(i11).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tg(SwitchChildDeviceDetailFragment this$0, boolean z11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        x1 x1Var = this$0.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        x1Var.l(z11, true, true);
        this$0.Wd(true);
        this$0.rd().k1(z11);
    }

    private final void vg() {
        cd().f31215a.f37079a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.switchstrip.view.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SwitchChildDeviceDetailFragment.yg(this.f44883a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yg(SwitchChildDeviceDetailFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        OverheatProtectionHelpFragment overheatProtectionHelpFragment = new OverheatProtectionHelpFragment();
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = this$0.getString(R.string.overheat_120_protection_explanation);
        kotlin.jvm.internal.j.g(string, "getString(R.string.overh…0_protection_explanation)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"120"}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        OverheatProtectionHelpFragment overheatProtectionHelpFragmentTc = overheatProtectionHelpFragment.Tc(str);
        String string2 = this$0.getString(R.string.use_overheat_device_again_100_explanation);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.use_o…ce_again_100_explanation)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{"100"}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        overheatProtectionHelpFragmentTc.Pc(str2).Rc(2).show(this$0.getParentFragmentManager(), (String) null);
    }

    private final void zg(boolean z11, boolean z12, boolean z13) {
        if (z13 && z12) {
            cd().Q.b(z11, 2.5f);
        } else {
            cd().Q.setFullScreenLight(z11, 2.5f);
        }
        if (z11 && z12) {
            cd().H.setVisibility(0);
        } else {
            cd().H.setVisibility(4);
        }
        if (z11 && z12) {
            return;
        }
        ag().G();
        gd().f32677a.setCurrentItem(0);
    }

    public final void Ig(boolean z11) {
        cg().setSelected(z11);
        Sf().setSelected(z11);
        Wf().setSelected(z11);
        dg().setSelected(!z11);
        Vf().setSelected(!z11);
        Xf().setSelected(!z11);
        if (z11) {
            cg().setTextColor(ContextCompat.getColor(requireContext(), R.color.white));
            dg().setTextColor(ContextCompat.getColor(requireContext(), R.color.color_1D2529));
        } else {
            cg().setTextColor(ContextCompat.getColor(requireContext(), R.color.color_4F4F4F));
            dg().setTextColor(ContextCompat.getColor(requireContext(), R.color.white));
        }
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.x1.b
    public void J0(final boolean z11) {
        IoTWiFiSwitchDevice ioTWiFiSwitchDevice = this.mIoTWiFiSwitchDevice;
        boolean z12 = false;
        if (ioTWiFiSwitchDevice != null && ioTWiFiSwitchDevice.isFanSleepModeOn()) {
            z12 = true;
        }
        if (z12 && !w10.c.I(getMDeviceIdMD5())) {
            dh(new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasadevices.switchstrip.view.f
                @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                public final void onClick(View view) {
                    SwitchChildDeviceDetailFragment.tg(this.f44875a, z11, view);
                }
            });
            return;
        }
        x1 x1Var = this.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        x1Var.l(z11, true, true);
        Wd(true);
        rd().k1(z11);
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
            if (ag().O()) {
                ag().r0(lightState);
            } else {
                ag().G();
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
                WiFiSwitchDetailViewModel wiFiSwitchDetailViewModelRd = rd();
                Integer brightness2 = lightState.getBrightness();
                kotlin.jvm.internal.j.g(brightness2, "lightState.brightness");
                wiFiSwitchDetailViewModelRd.i1(brightness2.intValue(), z11);
                Integer brightness3 = lightState.getBrightness();
                kotlin.jvm.internal.j.g(brightness3, "lightState.brightness");
                this.mLastBrightness = brightness3.intValue();
                Wd(false);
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
                com.tplink.hellotp.util.r.b(SmartDimmerWifiSwitchFragment.INSTANCE.a(), com.tplink.hellotp.util.r.d(e11));
            }
        }
        this.editLightState = lightState;
        List<Integer> list2 = this.presets;
        if (list2 != null) {
            rd().j1(list2);
        }
    }

    @Override // com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi
    public List<MultiFeaturesGridView.FeatureData> Vc() {
        return rd().getIsSupportFan().get() ? kotlin.collections.r.n(new MultiFeaturesGridView.FeatureData(R.drawable.ic_schedule, R.string.plug_schedule, 0, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_timer, R.string.plug_timer, 2, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_runtime_switch, R.string.runtime_title, 3, null, 8, null)) : kotlin.collections.r.n(new MultiFeaturesGridView.FeatureData(R.drawable.ic_schedule, R.string.plug_schedule, 0, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_timer, R.string.plug_timer, 2, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_away, R.string.plug_mode_away, 1, null, 8, null), new MultiFeaturesGridView.FeatureData(R.drawable.ic_runtime_switch, R.string.plug_runtime, 3, null, 8, null));
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelM = ag().M(i11);
        LightState lightState = lightPresetSelectionItemViewModelM != null ? lightPresetSelectionItemViewModelM.getLightState() : null;
        if (lightPresetSelectionItemViewModelM == null || lightState == null) {
            return;
        }
        lg(lightPresetSelectionItemViewModelM, i11);
    }

    @Override // com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi
    public int Wc() {
        return R.layout.fragment_dimmer_switch_kasaui;
    }

    @Override // com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi
    public void _$_clearFindViewByIdCache() {
        this.P.clear();
    }

    @Override // com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi
    public void fe() {
        super.fe();
        LiveData<IoTWiFiSwitchDevice> liveDataU0 = rd().U0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<IoTWiFiSwitchDevice, pf0.j> lVar = new yf0.l<IoTWiFiSwitchDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchChildDeviceDetailFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
                invoke2(ioTWiFiSwitchDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
                this.this$0.mIoTWiFiSwitchDevice = ioTWiFiSwitchDevice;
                this.this$0.ah();
                boolean zIsDeviceOn = ioTWiFiSwitchDevice != null ? ioTWiFiSwitchDevice.isDeviceOn() : false;
                x1 x1Var = this.this$0.wifiSwitchController;
                x1 x1Var2 = null;
                if (x1Var == null) {
                    kotlin.jvm.internal.j.y("wifiSwitchController");
                    x1Var = null;
                }
                x1Var.l(zIsDeviceOn, false, true);
                x1 x1Var3 = this.this$0.wifiSwitchController;
                if (x1Var3 == null) {
                    kotlin.jvm.internal.j.y("wifiSwitchController");
                    x1Var3 = null;
                }
                x1Var3.i(ioTWiFiSwitchDevice != null ? ioTWiFiSwitchDevice.getFanSpeedLevel() : 0);
                x1 x1Var4 = this.this$0.wifiSwitchController;
                if (x1Var4 == null) {
                    kotlin.jvm.internal.j.y("wifiSwitchController");
                } else {
                    x1Var2 = x1Var4;
                }
                x1Var2.h(ioTWiFiSwitchDevice != null ? ioTWiFiSwitchDevice.getBrightness() : 1);
                this.this$0.bg().setVisibility(ioTWiFiSwitchDevice != null && ioTWiFiSwitchDevice.isSupportFan() ? 0 : 8);
                this.this$0.Ig(ioTWiFiSwitchDevice != null ? ioTWiFiSwitchDevice.isFanSleepModeOn() : false);
                SwitchChildDeviceDetailFragment switchChildDeviceDetailFragment = this.this$0;
                SwitchChildDeviceDetailFragment.Hg(switchChildDeviceDetailFragment, zIsDeviceOn, false, switchChildDeviceDetailFragment.getMIsToggleFromUser(), 2, null);
                this.this$0.cd().f31226q.setActivated(zIsDeviceOn);
                this.this$0.Wd(false);
            }
        };
        liveDataU0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchChildDeviceDetailFragment.eh(lVar, obj);
            }
        });
        LiveData<List<Integer>> liveDataR0 = rd().R0();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<List<? extends Integer>, pf0.j> lVar2 = new yf0.l<List<? extends Integer>, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchChildDeviceDetailFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends Integer> list) {
                invoke2((List<Integer>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<Integer> list) {
                if (list == null || list.isEmpty()) {
                    this.this$0.ag().setVisibility(8);
                    return;
                }
                this.this$0.ag().setVisibility(0);
                this.this$0.presets = kotlin.jvm.internal.q.c(list);
                List list2 = this.this$0.presets;
                if (list2 != null) {
                    LightPresetView lightPresetView = this.this$0.cd().f31231x;
                    kotlin.jvm.internal.j.g(lightPresetView, "mBinding.layoutPresetView");
                    LightPresetView.E0(lightPresetView, list2, false, 2, null);
                }
            }
        };
        liveDataR0.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchChildDeviceDetailFragment.fh(lVar2, obj);
            }
        });
        SingleLiveEvent<Boolean> singleLiveEventB1 = rd().b1();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchChildDeviceDetailFragment$subscribeToViewModel$3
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
                    this.this$0.cd().f31231x.s0();
                    return;
                }
                qb0.a.d(SwitchChildDeviceDetailFragment.INSTANCE.a(), "getSavePresetListLiveData");
                LightState lightState = this.this$0.editLightState;
                if (lightState != null) {
                    this.this$0.cd().f31231x.wb(lightState);
                }
            }
        };
        singleLiveEventB1.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchChildDeviceDetailFragment.je(lVar3, obj);
            }
        });
    }

    @Override // com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi
    public void initView() {
        super.initView();
        Xf().setOnClickListener(this);
        Wf().setOnClickListener(this);
        Lg();
        Jg();
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.x1.b
    public void k2(final int i11) {
        IoTWiFiSwitchDevice ioTWiFiSwitchDevice = this.mIoTWiFiSwitchDevice;
        boolean z11 = false;
        if (ioTWiFiSwitchDevice != null && ioTWiFiSwitchDevice.isFanSleepModeOn()) {
            z11 = true;
        }
        if (!z11 || w10.c.I(getMDeviceIdMD5())) {
            rd().p1(i11).C();
        } else {
            dh(new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasadevices.switchstrip.view.g
                @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                public final void onClick(View view) {
                    SwitchChildDeviceDetailFragment.sg(this.f44877a, i11, view);
                }
            });
        }
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.x1.b
    public void n0() {
        ze0.q<Long> qVarF1 = ze0.q.f1(1L, TimeUnit.SECONDS);
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchChildDeviceDetailFragment$onCountdownFinish$1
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
                this.this$0.rd().u0();
            }
        };
        qVarF1.G(new df0.g() { // from class: com.tplink.iot.kasadevices.switchstrip.view.k
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchChildDeviceDetailFragment.ng(lVar, obj);
            }
        }).L0();
    }

    @Override // com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_standard_mode) {
            Ig(false);
            rd().o1(false).C();
        } else if (numValueOf == null || numValueOf.intValue() != R.id.item_sleep_mode) {
            super.onClick(view);
        } else {
            Ig(true);
            rd().o1(true).C();
        }
    }

    @Override // com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        x1 x1Var = new x1();
        this.wifiSwitchController = x1Var;
        x1Var.k(this);
        Sd(TPIoTClientManager.M1(getMDeviceIdMD5()).getIoTDevice());
        x1 x1Var2 = this.wifiSwitchController;
        if (x1Var2 == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var2 = null;
        }
        x1Var2.t(getMBaseALIoTDevice());
    }

    @Override // com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        LightPresetView lightPresetViewAg = ag();
        if (lightPresetViewAg != null) {
            lightPresetViewAg.G();
        }
    }

    @Override // com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi
    public void re() {
        BaseALIoTDevice mBaseALIoTDevice = getMBaseALIoTDevice();
        if (mBaseALIoTDevice != null) {
            DeviceBackgroundResolver deviceBackgroundResolver = getDeviceBackgroundResolver();
            StateListDrawable stateListDrawableH = deviceBackgroundResolver != null ? deviceBackgroundResolver.h(EnumDeviceType.fromType(mBaseALIoTDevice.getDeviceType()), EnumSwitchAvatarType.INSTANCE.a(mBaseALIoTDevice.getDeviceIcon())) : null;
            if (stateListDrawableH != null) {
                cd().f31226q.setImageDrawable(stateListDrawableH);
            }
        }
    }

    @Override // com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi
    public void td() {
        sd(WiFiSwitchSettingsKasaStyleActivity.class, getMParentDeviceIdMd5());
    }

    @Override // com.tplink.iot.kasadevices.switchstrip.view.StripChildBaseFragmentKasaUi
    public void ve() {
        x1 x1Var = this.wifiSwitchController;
        if (x1Var == null) {
            kotlin.jvm.internal.j.y("wifiSwitchController");
            x1Var = null;
        }
        x1Var.t(getMBaseALIoTDevice());
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void G6(CustomizableTabLayout.e eVar) {
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void U9(CustomizableTabLayout.e eVar) {
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void n7(CustomizableTabLayout.e eVar) {
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.view.x1.b
    public void G0() {
    }
}
