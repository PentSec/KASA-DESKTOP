package com.tplink.hellotp.features.device.devicelisttapo.item.dimmer;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView;
import com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelisttapo.item.NoMvpTapoDeviceListItemView;
import com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.TapoSmartDimmerListItemView;
import com.tplink.hellotp.ui.BulbPreferredStateView;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.widget.CountdownRingView;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplinkra.common.utils.Utils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import u7.p;
import ze0.q;

/* JADX INFO: compiled from: TapoSmartDimmerListItemView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u007f2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0080\u0001B\u0013\b\u0016\u0012\b\u0010w\u001a\u0004\u0018\u00010v¢\u0006\u0004\bx\u0010yB\u001d\b\u0016\u0012\b\u0010w\u001a\u0004\u0018\u00010v\u0012\b\u0010{\u001a\u0004\u0018\u00010z¢\u0006\u0004\bx\u0010|B%\b\u0016\u0012\b\u0010w\u001a\u0004\u0018\u00010v\u0012\b\u0010{\u001a\u0004\u0018\u00010z\u0012\u0006\u0010}\u001a\u00020\u000e¢\u0006\u0004\bx\u0010~J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0018\u0010\u0010\u001a\u00020\u00052\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J \u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000eH\u0002J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u001d\u001a\u00020\u0007H\u0002J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J\b\u0010 \u001a\u00020\u0005H\u0002J\b\u0010!\u001a\u00020\u0005H\u0002J\b\u0010#\u001a\u00020\"H\u0002J\b\u0010$\u001a\u00020\u0007H\u0002J\b\u0010%\u001a\u00020\u0005H\u0014J\u0006\u0010&\u001a\u00020\u0005J\u0010\u0010'\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010(\u001a\u00020\u0005H\u0014J\u000e\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020)J\b\u0010,\u001a\u00020\u0005H\u0014J\u0012\u0010.\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010-H\u0014J\u0012\u00101\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010/H\u0016R\u0018\u00104\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010DR\u0018\u0010G\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00107R\u0018\u0010I\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010DR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010LR\u0018\u0010S\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010LR\u0018\u0010T\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010LR\u0018\u0010V\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010DR\u0018\u0010X\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u00103R\u0018\u0010Z\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u00103R\u0018\u0010\\\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u00103R\u0018\u0010^\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u00107R\u0018\u0010_\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010DR\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010h\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010k\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010m\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010jR\u0014\u0010o\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010jR\u0014\u0010q\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010jR\u0014\u0010s\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010jR\u0014\u0010u\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010j¨\u0006\u0081\u0001"}, d2 = {"Lcom/tplink/hellotp/features/device/devicelisttapo/item/dimmer/TapoSmartDimmerListItemView;", "Lcom/tplink/hellotp/features/device/devicelisttapo/item/NoMvpTapoDeviceListItemView;", "Lcom/tplink/hellotp/features/device/devicelisttapo/TapoDeviceListItemViewModel;", "Landroid/view/View$OnClickListener;", "viewModel", "Lpf0/j;", "L1", "", "R1", "isOverheat", "b2", "p1", "setLightStatusView", "", "", "presetList", "setPresetView", "show", "S1", "isOn", "isProgress", "isOnline", "setPowerButtonView", "visible", "setPowerButtonVisibility", "setSmartRelayButtonVisibility", FirebaseAnalytics.Param.INDEX, "L0", "setStatusColor", "n1", "Z1", "a2", "T1", "g1", "Lcom/tplink/libtapoiotapi/repository/parent/WiFiSwitchRepository;", "getWiFiSwitchRepository", "j1", "onFinishInflate", "h1", "U0", "N", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "setAutoOffStatusIfNeeded", "M", "Lxa/a;", "O", "Landroid/view/View;", "v", "onClick", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/View;", "mSmartSwitchButtonView", "Landroid/widget/TextView;", "B", "Landroid/widget/TextView;", "mSmartSwitchButtonOn", "H", "mSmartSwitchButtonOff", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView;", "I", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView;", "powerButton", "Landroid/widget/ViewFlipper;", "L", "Landroid/widget/ViewFlipper;", "viewFlipper", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "statusColor", "P", "statusBrightness", "Q", "statusCircadian", "Lcom/tplink/hellotp/ui/BulbPreferredStateView;", ExifInterface.LONGITUDE_WEST, "Lcom/tplink/hellotp/ui/BulbPreferredStateView;", "preferred0", "p0", "preferred1", "b1", "preferred2", "i1", "preferred3", "preferred4", "v1", "close", "x1", "statusLayout", "y1", "presetView", "M1", "overheatView", "V1", "overheatTv", "overheatIv", "i2", "Ljava/util/List;", "Lcom/tplink/libbaseui/base/widget/CountdownRingView;", "p2", "Lcom/tplink/libbaseui/base/widget/CountdownRingView;", "countdownRingView", "v2", "Z", "isAutoOffEnd", "x2", "Landroid/view/View$OnClickListener;", "deviceImageClickListener", "y2", "smartSwitchButtonOnClickListener", "V2", "smartSwitchButtonOffClickListener", "p3", "powerButtonClickListener", "v3", "statusColorClickListener", "m4", "closeClickListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "o4", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoSmartDimmerListItemView extends NoMvpTapoDeviceListItemView<TapoDeviceListItemViewModel> implements View.OnClickListener {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private View mSmartSwitchButtonView;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private TextView mSmartSwitchButtonOn;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private TextView mSmartSwitchButtonOff;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private DevicePowerButtonView powerButton;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private ViewFlipper viewFlipper;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private ImageView statusColor;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private View overheatView;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private TextView statusBrightness;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private ImageView statusCircadian;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private TextView overheatTv;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private final View.OnClickListener smartSwitchButtonOffClickListener;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private BulbPreferredStateView preferred0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private BulbPreferredStateView preferred2;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private ImageView overheatIv;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private BulbPreferredStateView preferred3;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private List<Integer> presetList;

    /* JADX INFO: renamed from: m4, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener closeClickListener;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    public Map<Integer, View> f15154n4 = new LinkedHashMap();

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private BulbPreferredStateView preferred1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private BulbPreferredStateView preferred4;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private CountdownRingView countdownRingView;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener powerButtonClickListener;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private ImageView close;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private boolean isAutoOffEnd;

    /* JADX INFO: renamed from: v3, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener statusColorClickListener;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private View statusLayout;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener deviceImageClickListener;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private View presetView;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener smartSwitchButtonOnClickListener;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.TapoSmartDimmerListItemView$onFinishInflate$1, reason: invalid class name */
    /* JADX INFO: compiled from: TapoSmartDimmerListItemView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/hellotp/features/device/devicelisttapo/item/dimmer/TapoSmartDimmerListItemView$onFinishInflate$1", "Lcom/tplink/libbaseui/base/widget/CountdownRingView$a;", "Lpf0/j;", "n0", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass1 implements CountdownRingView.a {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(yf0.l tmp0, Object obj) {
            kotlin.jvm.internal.j.h(tmp0, "$tmp0");
            tmp0.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(TapoSmartDimmerListItemView this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.isAutoOffEnd = false;
        }

        @Override // com.tplink.libbaseui.base.widget.CountdownRingView.a
        public void n0() {
            TapoSmartDimmerListItemView.this.h1();
            ze0.a aVarU = TapoSmartDimmerListItemView.this.getWiFiSwitchRepository().P3(false).u(bf0.a.a());
            final TapoSmartDimmerListItemView tapoSmartDimmerListItemView = TapoSmartDimmerListItemView.this;
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.TapoSmartDimmerListItemView$onFinishInflate$1$onCountdownFinish$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                    invoke2(bVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(io.reactivex.disposables.b bVar) {
                    DevicePowerButtonView devicePowerButtonView = tapoSmartDimmerListItemView.powerButton;
                    if (devicePowerButtonView != null) {
                        devicePowerButtonView.setImageDrawable(ContextCompat.getDrawable(tapoSmartDimmerListItemView.getContext(), u7.h.selector_button_device_power_small));
                    }
                    tapoSmartDimmerListItemView.isAutoOffEnd = true;
                    DevicePowerButtonView devicePowerButtonView2 = tapoSmartDimmerListItemView.powerButton;
                    if (devicePowerButtonView2 != null) {
                        devicePowerButtonView2.setPowerState(false);
                    }
                    ((AbstractDeviceListItemView) tapoSmartDimmerListItemView).f14989i.setActivated(false);
                }
            };
            ze0.a aVarO = aVarU.o(new df0.g() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.l
                @Override // df0.g
                public final void accept(Object obj) {
                    TapoSmartDimmerListItemView.AnonymousClass1.c(lVar, obj);
                }
            });
            final TapoSmartDimmerListItemView tapoSmartDimmerListItemView2 = TapoSmartDimmerListItemView.this;
            aVarO.k(new df0.a() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.m
                @Override // df0.a
                public final void run() {
                    TapoSmartDimmerListItemView.AnonymousClass1.d(tapoSmartDimmerListItemView2);
                }
            }).C();
        }
    }

    public TapoSmartDimmerListItemView(Context context) {
        super(context);
        this.deviceImageClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.e1(this.f15167a, view);
            }
        };
        this.smartSwitchButtonOnClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.W1(this.f15169a, view);
            }
        };
        this.smartSwitchButtonOffClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.U1(this.f15170a, view);
            }
        };
        this.powerButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.y1(this.f15171a, view);
            }
        };
        this.statusColorClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.Y1(this.f15172a, view);
            }
        };
        this.closeClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.Y0(this.f15173a, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C1(DevicePowerButtonView it) {
        kotlin.jvm.internal.j.h(it, "$it");
        it.c(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void L0(int i11) {
        List<Integer> list = this.presetList;
        if (list == null || (i11 >= 0 && i11 < list.size())) {
            List<Integer> list2 = this.presetList;
            Integer num = list2 != null ? list2.get(i11) : null;
            if (list2 != null && num != null) {
                ze0.a aVarD3 = getWiFiSwitchRepository().D3(num.intValue());
                if (aVarD3 != null) {
                    aVarD3.C();
                }
            }
            g1();
        }
    }

    private final void L1(TapoDeviceListItemViewModel tapoDeviceListItemViewModel) {
        setLightStatusView(tapoDeviceListItemViewModel);
        setPowerButtonView(tapoDeviceListItemViewModel.getBaseALIoTDevice().isDeviceOn(), tapoDeviceListItemViewModel.getBaseALIoTDevice().isOnline());
        if (R1(tapoDeviceListItemViewModel)) {
            return;
        }
        p1(tapoDeviceListItemViewModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean R1(TapoDeviceListItemViewModel viewModel) {
        if (!viewModel.a()) {
            View view = this.overheatView;
            if (view != null) {
                view.setVisibility(8);
            }
            return false;
        }
        if (!viewModel.getBaseALIoTDevice().isWiFiSwitchDevice()) {
            return false;
        }
        Object localIoTDevice = viewModel.getBaseALIoTDevice().getLocalIoTDevice();
        kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice");
        String overheatStatus = ((IoTWiFiSwitchDevice) localIoTDevice).getOverheatStatus();
        if (kotlin.jvm.internal.j.c(overheatStatus, EnumOverheatStatus.STR_OVERHEATED)) {
            View view2 = this.overheatView;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            TextView textView = this.overheatTv;
            if (textView != null) {
                textView.setText(getResources().getString(p.card_tip_overheated));
            }
            ImageView imageView = this.overheatIv;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            b2(true);
            return true;
        }
        if (!kotlin.jvm.internal.j.c(overheatStatus, EnumOverheatStatus.STR_COOL_DOWN)) {
            View view3 = this.overheatView;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            b2(false);
            return false;
        }
        View view4 = this.overheatView;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        TextView textView2 = this.overheatTv;
        if (textView2 != null) {
            textView2.setText(getResources().getString(p.card_tip_cool_down));
        }
        ImageView imageView2 = this.overheatIv;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        b2(false);
        return false;
    }

    private final void S1(boolean z11) {
        ((RelativeLayout) s0(u7.i.empty_preset_view)).setVisibility(z11 ? 0 : 8);
        ((RelativeLayout) s0(u7.i.filled_preset_view)).setVisibility(z11 ? 8 : 0);
    }

    private final void T1() {
        ViewFlipper viewFlipper = this.viewFlipper;
        if (viewFlipper != null) {
            viewFlipper.setInAnimation(getContext(), u7.d.enter_from_left);
        }
        ViewFlipper viewFlipper2 = this.viewFlipper;
        if (viewFlipper2 != null) {
            viewFlipper2.setOutAnimation(getContext(), u7.d.exit_to_right);
        }
        ViewFlipper viewFlipper3 = this.viewFlipper;
        if (viewFlipper3 != null) {
            viewFlipper3.showNext();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U1(TapoSmartDimmerListItemView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.p(this$0.f14986e)) {
            if (((TapoDeviceListItemViewModel) this$0.f14986e).getBaseALIoTDevice().isTapoProtocolSwitch()) {
                ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(((TapoDeviceListItemViewModel) this$0.f14986e).getBaseALIoTDevice().getDeviceIdMD5(), WiFiSwitchRepository.class)).e4(false).C();
            }
        } else {
            View view2 = this$0.mSmartSwitchButtonView;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W1(TapoSmartDimmerListItemView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.p(this$0.f14986e)) {
            if (((TapoDeviceListItemViewModel) this$0.f14986e).getBaseALIoTDevice().isTapoProtocolSwitch()) {
                ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(((TapoDeviceListItemViewModel) this$0.f14986e).getBaseALIoTDevice().getDeviceIdMD5(), WiFiSwitchRepository.class)).e4(true).C();
            }
        } else {
            View view2 = this$0.mSmartSwitchButtonView;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y0(TapoSmartDimmerListItemView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.g1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y1(TapoSmartDimmerListItemView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        xa.a aVar = this$0.f14986e;
        if (aVar == null || !this$0.p(aVar) || this$0.j1()) {
            return;
        }
        this$0.T1();
    }

    private final void Z1(boolean z11) {
        TextView textView = this.statusBrightness;
        if (textView != null) {
            if (z11 && n1()) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
    }

    private final void a2(boolean z11) {
        View view = this.statusLayout;
        if (view != null) {
            if (!z11 || this.f15000z || j1()) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
    }

    private final void b2(boolean z11) {
        setSmartRelayButtonVisibility(!z11);
        setPowerButtonVisibility(!z11);
        a2(!z11);
        Z1(!z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e1(TapoSmartDimmerListItemView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        xa.a aVar = this$0.f14986e;
        if (aVar == null || !this$0.p(aVar) || this$0.j1()) {
            return;
        }
        this$0.T1();
    }

    private final void g1() {
        ViewFlipper viewFlipper = this.viewFlipper;
        if (viewFlipper != null) {
            viewFlipper.setInAnimation(getContext(), u7.d.enter_from_right);
        }
        ViewFlipper viewFlipper2 = this.viewFlipper;
        if (viewFlipper2 != null) {
            viewFlipper2.setOutAnimation(getContext(), u7.d.exit_to_left);
        }
        ViewFlipper viewFlipper3 = this.viewFlipper;
        if (viewFlipper3 != null) {
            viewFlipper3.showPrevious();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WiFiSwitchRepository getWiFiSwitchRepository() {
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarH = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice().getDeviceIdMD5(), WiFiSwitchRepository.class);
        kotlin.jvm.internal.j.g(bVarH, "createThing(\n           …ory::class.java\n        )");
        return (WiFiSwitchRepository) bVarH;
    }

    private final boolean j1() {
        BaseALIoTDevice baseALIoTDevice;
        TapoDeviceListItemViewModel tapoDeviceListItemViewModel = (TapoDeviceListItemViewModel) this.f14986e;
        if (!(((tapoDeviceListItemViewModel == null || (baseALIoTDevice = tapoDeviceListItemViewModel.getBaseALIoTDevice()) == null) ? null : baseALIoTDevice.getLocalIoTDevice()) instanceof IoTWiFiSwitchDevice)) {
            return false;
        }
        Object localIoTDevice = ((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice().getLocalIoTDevice();
        kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice");
        return ((IoTWiFiSwitchDevice) localIoTDevice).getSmartSwitchState();
    }

    private final boolean n1() {
        return ((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice().isDeviceOn();
    }

    private final void p1(TapoDeviceListItemViewModel tapoDeviceListItemViewModel) {
        q<BrightnessPresetsBean> qVarG = getWiFiSwitchRepository().R2().o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.i
            @Override // df0.g
            public final void accept(Object obj) {
                TapoSmartDimmerListItemView.q1(this.f15175a, (BrightnessPresetsBean) obj);
            }
        });
        final TapoSmartDimmerListItemView$loadPresets$2 tapoSmartDimmerListItemView$loadPresets$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.TapoSmartDimmerListItemView$loadPresets$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.e("load presets error");
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.j
            @Override // df0.g
            public final void accept(Object obj) {
                TapoSmartDimmerListItemView.w1(tapoSmartDimmerListItemView$loadPresets$2, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q1(TapoSmartDimmerListItemView this$0, BrightnessPresetsBean brightnessPresetsBean) {
        BrightnessPresetsBean.PresetBean presets;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        List<Integer> listC = kotlin.jvm.internal.q.c((brightnessPresetsBean == null || (presets = brightnessPresetsBean.getPresets()) == null) ? null : presets.getBrightness());
        this$0.presetList = listC;
        if (listC != null) {
            this$0.setPresetView(listC);
        }
    }

    private final void setLightStatusView(TapoDeviceListItemViewModel tapoDeviceListItemViewModel) {
        if (!p(tapoDeviceListItemViewModel)) {
            ImageView imageView = this.statusColor;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            Z1(false);
            return;
        }
        if (!n1()) {
            ImageView imageView2 = this.statusColor;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            Z1(false);
            return;
        }
        ImageView imageView3 = this.statusColor;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        Z1(true);
        setStatusColor(tapoDeviceListItemViewModel);
        TextView textView = this.statusBrightness;
        if (textView == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(tapoDeviceListItemViewModel.getBaseALIoTDevice().getBrightness());
        sb2.append('%');
        textView.setText(sb2.toString());
    }

    private final void setPowerButtonView(boolean z11, boolean z12, boolean z13) {
        super.setPowerButtonView(z11, z13);
        setPowerButtonVisibility(z13);
        DevicePowerButtonView devicePowerButtonView = this.powerButton;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.setPowerState(z11);
        }
        DevicePowerButtonView devicePowerButtonView2 = this.powerButton;
        if (devicePowerButtonView2 != null) {
            devicePowerButtonView2.setEnabled(z13);
        }
        DevicePowerButtonView devicePowerButtonView3 = this.powerButton;
        if (devicePowerButtonView3 != null) {
            devicePowerButtonView3.c(z12);
        }
    }

    private final void setPowerButtonVisibility(boolean z11) {
        DevicePowerButtonView devicePowerButtonView = this.powerButton;
        if (devicePowerButtonView == null) {
            return;
        }
        devicePowerButtonView.setVisibility((this.f15000z || !z11 || j1()) ? 4 : 0);
    }

    private final void setPresetView(List<Integer> list) {
        if (list == null || list.isEmpty() || this.f15000z) {
            S1(true);
            return;
        }
        if (p(this.f14986e)) {
            S1(false);
            BulbPreferredStateView[] bulbPreferredStateViewArr = {this.preferred0, this.preferred1, this.preferred2, this.preferred3, this.preferred4};
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                BulbPreferredStateView bulbPreferredStateView = bulbPreferredStateViewArr[i11];
                if (bulbPreferredStateView != null) {
                    bulbPreferredStateView.setVisibility(0);
                }
                int iIntValue = list.get(i11).intValue();
                if (bulbPreferredStateView != null) {
                    bulbPreferredStateView.setColor(ae.a.m(Integer.valueOf(iIntValue)));
                }
                if (bulbPreferredStateView != null) {
                    bulbPreferredStateView.setCurrentBrightness(Utils.J(Integer.valueOf(iIntValue), 1));
                }
            }
            if (list.size() < 5) {
                for (int size2 = list.size(); size2 < 5; size2++) {
                    BulbPreferredStateView bulbPreferredStateView2 = bulbPreferredStateViewArr[size2];
                    if (bulbPreferredStateView2 != null) {
                        bulbPreferredStateView2.setVisibility(8);
                    }
                }
            }
        }
    }

    private final void setSmartRelayButtonVisibility(boolean z11) {
        View view = this.mSmartSwitchButtonView;
        if (view == null) {
            return;
        }
        view.setVisibility((!this.f15000z && z11 && j1()) ? 0 : 4);
    }

    private final void setStatusColor(TapoDeviceListItemViewModel tapoDeviceListItemViewModel) {
        ImageView imageView = this.statusColor;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        ImageView imageView2 = this.statusColor;
        if (imageView2 != null) {
            imageView2.setBackgroundResource(u7.h.view_device_lb_item_status_color);
        }
        ImageView imageView3 = this.statusColor;
        Drawable background = imageView3 != null ? imageView3.getBackground() : null;
        if (background instanceof ShapeDrawable) {
            ((ShapeDrawable) background).getPaint().setColor(ae.a.m(Integer.valueOf(tapoDeviceListItemViewModel.getBaseALIoTDevice().getBrightness())));
        } else if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(ae.a.m(Integer.valueOf(tapoDeviceListItemViewModel.getBaseALIoTDevice().getBrightness())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y1(TapoSmartDimmerListItemView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (!this$0.p(this$0.f14986e)) {
            this$0.setPowerButtonView(false, false, false);
            return;
        }
        final DevicePowerButtonView devicePowerButtonView = this$0.powerButton;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.c(true);
            ze0.a aVarL = k80.a.f80693b.P(((TapoDeviceListItemViewModel) this$0.f14986e).getBaseALIoTDevice(), devicePowerButtonView.a()).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.k
                @Override // df0.a
                public final void run() {
                    TapoSmartDimmerListItemView.C1(devicePowerButtonView);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.TapoSmartDimmerListItemView$powerButtonClickListener$1$1$2
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    devicePowerButtonView.c(false);
                    devicePowerButtonView.setPowerState(!r2.a());
                }
            };
            aVarL.m(new df0.g() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.b
                @Override // df0.g
                public final void accept(Object obj) {
                    TapoSmartDimmerListItemView.I1(lVar, obj);
                }
            }).C();
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void M() {
        super.M();
        DevicePowerButtonView devicePowerButtonView = this.powerButton;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.setVisibility(8);
        }
        View view = this.mSmartSwitchButtonView;
        if (view != null) {
            view.setVisibility(8);
        }
        h1();
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void N() {
        BaseALIoTDevice baseALIoTDevice;
        super.N();
        boolean zIsDeviceOn = ((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice().isDeviceOn();
        DevicePowerButtonView devicePowerButtonView = this.powerButton;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.setImageDrawable(ContextCompat.getDrawable(getContext(), u7.h.selector_button_device_power_small));
        }
        if (zIsDeviceOn) {
            setAutoOffStatusIfNeeded(((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice());
        } else {
            h1();
        }
        DevicePowerButtonView devicePowerButtonView2 = this.powerButton;
        if (devicePowerButtonView2 != null) {
            devicePowerButtonView2.setPowerState(((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice().isDeviceOn());
        }
        TapoDeviceListItemViewModel tapoDeviceListItemViewModel = (TapoDeviceListItemViewModel) this.f14986e;
        if (((tapoDeviceListItemViewModel == null || (baseALIoTDevice = tapoDeviceListItemViewModel.getBaseALIoTDevice()) == null) ? null : baseALIoTDevice.getLocalIoTDevice()) instanceof IoTWiFiSwitchDevice) {
            Object localIoTDevice = ((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice().getLocalIoTDevice();
            kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice");
            if (((IoTWiFiSwitchDevice) localIoTDevice).getSmartSwitchState()) {
                DevicePowerButtonView devicePowerButtonView3 = this.powerButton;
                if (devicePowerButtonView3 != null) {
                    devicePowerButtonView3.setVisibility(8);
                }
                View view = this.mSmartSwitchButtonView;
                if (view == null) {
                    return;
                }
                view.setVisibility(0);
                return;
            }
            DevicePowerButtonView devicePowerButtonView4 = this.powerButton;
            if (devicePowerButtonView4 != null) {
                devicePowerButtonView4.setVisibility(0);
            }
            View view2 = this.mSmartSwitchButtonView;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(8);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void O(xa.a aVar) {
        super.O(aVar);
        a2(!this.f15000z);
        setSmartRelayButtonVisibility(!this.f15000z);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public void f(TapoDeviceListItemViewModel viewModel) {
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
        super.f(viewModel);
        L1(viewModel);
    }

    public final void h1() {
        CountdownRingView countdownRingView = this.countdownRingView;
        if (countdownRingView != null) {
            countdownRingView.setVisibility(8);
        }
        CountdownRingView countdownRingView2 = this.countdownRingView;
        if (countdownRingView2 != null) {
            countdownRingView2.p();
        }
        CountdownRingView countdownRingView3 = this.countdownRingView;
        if (countdownRingView3 != null) {
            countdownRingView3.setRemainPercent(0.0f);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        View childAt = viewGroup.getChildAt(0);
        if (!viewGroup.isEnabled() || childAt == null) {
            return;
        }
        int id2 = childAt.getId();
        if (id2 == u7.i.view_device_lb_item_preferered_0) {
            L0(0);
            return;
        }
        if (id2 == u7.i.view_device_lb_item_preferered_1) {
            L0(1);
            return;
        }
        if (id2 == u7.i.view_device_lb_item_preferered_2) {
            L0(2);
        } else if (id2 == u7.i.view_device_lb_item_preferered_3) {
            L0(3);
        } else if (id2 == u7.i.view_device_lb_item_preferered_4) {
            L0(4);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ImageView imageView = this.f14989i;
        if (imageView != null) {
            imageView.setOnClickListener(this.deviceImageClickListener);
        }
        this.mSmartSwitchButtonView = findViewById(u7.i.smart_switch_button_control);
        TextView textView = (TextView) findViewById(u7.i.power_button_on);
        this.mSmartSwitchButtonOn = textView;
        if (textView != null) {
            textView.setOnClickListener(this.smartSwitchButtonOnClickListener);
        }
        TextView textView2 = (TextView) findViewById(u7.i.power_button_off);
        this.mSmartSwitchButtonOff = textView2;
        if (textView2 != null) {
            textView2.setOnClickListener(this.smartSwitchButtonOffClickListener);
        }
        View viewFindViewById = findViewById(u7.i.power_button_view);
        kotlin.jvm.internal.j.f(viewFindViewById, "null cannot be cast to non-null type com.tplink.hellotp.features.device.DevicePowerButtonView");
        DevicePowerButtonView devicePowerButtonView = (DevicePowerButtonView) viewFindViewById;
        this.powerButton = devicePowerButtonView;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.setOnClickListener(this.powerButtonClickListener);
        }
        View viewFindViewById2 = findViewById(u7.i.content);
        kotlin.jvm.internal.j.f(viewFindViewById2, "null cannot be cast to non-null type android.widget.ViewFlipper");
        this.viewFlipper = (ViewFlipper) viewFindViewById2;
        View viewFindViewById3 = findViewById(u7.i.status_layout);
        this.statusLayout = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(this.statusColorClickListener);
        }
        View viewFindViewById4 = findViewById(u7.i.view_device_lb_status_color);
        kotlin.jvm.internal.j.f(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView2 = (ImageView) viewFindViewById4;
        this.statusColor = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this.statusColorClickListener);
        }
        View viewFindViewById5 = findViewById(u7.i.view_device_lb_status_brightness);
        kotlin.jvm.internal.j.f(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        this.statusBrightness = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(u7.i.view_device_lb_status_circadian);
        kotlin.jvm.internal.j.f(viewFindViewById6, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView3 = (ImageView) viewFindViewById6;
        this.statusCircadian = imageView3;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        View viewFindViewById7 = findViewById(u7.i.view_device_lb_item_preferered_0);
        kotlin.jvm.internal.j.f(viewFindViewById7, "null cannot be cast to non-null type com.tplink.hellotp.ui.BulbPreferredStateView");
        BulbPreferredStateView bulbPreferredStateView = (BulbPreferredStateView) viewFindViewById7;
        this.preferred0 = bulbPreferredStateView;
        Object parent = bulbPreferredStateView != null ? bulbPreferredStateView.getParent() : null;
        kotlin.jvm.internal.j.f(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setOnClickListener(this);
        View viewFindViewById8 = findViewById(u7.i.view_device_lb_item_preferered_1);
        kotlin.jvm.internal.j.f(viewFindViewById8, "null cannot be cast to non-null type com.tplink.hellotp.ui.BulbPreferredStateView");
        BulbPreferredStateView bulbPreferredStateView2 = (BulbPreferredStateView) viewFindViewById8;
        this.preferred1 = bulbPreferredStateView2;
        Object parent2 = bulbPreferredStateView2 != null ? bulbPreferredStateView2.getParent() : null;
        kotlin.jvm.internal.j.f(parent2, "null cannot be cast to non-null type android.view.View");
        ((View) parent2).setOnClickListener(this);
        View viewFindViewById9 = findViewById(u7.i.view_device_lb_item_preferered_2);
        kotlin.jvm.internal.j.f(viewFindViewById9, "null cannot be cast to non-null type com.tplink.hellotp.ui.BulbPreferredStateView");
        BulbPreferredStateView bulbPreferredStateView3 = (BulbPreferredStateView) viewFindViewById9;
        this.preferred2 = bulbPreferredStateView3;
        Object parent3 = bulbPreferredStateView3 != null ? bulbPreferredStateView3.getParent() : null;
        kotlin.jvm.internal.j.f(parent3, "null cannot be cast to non-null type android.view.View");
        ((View) parent3).setOnClickListener(this);
        View viewFindViewById10 = findViewById(u7.i.view_device_lb_item_preferered_3);
        kotlin.jvm.internal.j.f(viewFindViewById10, "null cannot be cast to non-null type com.tplink.hellotp.ui.BulbPreferredStateView");
        BulbPreferredStateView bulbPreferredStateView4 = (BulbPreferredStateView) viewFindViewById10;
        this.preferred3 = bulbPreferredStateView4;
        Object parent4 = bulbPreferredStateView4 != null ? bulbPreferredStateView4.getParent() : null;
        kotlin.jvm.internal.j.f(parent4, "null cannot be cast to non-null type android.view.View");
        ((View) parent4).setOnClickListener(this);
        View viewFindViewById11 = findViewById(u7.i.view_device_lb_item_preferered_4);
        kotlin.jvm.internal.j.f(viewFindViewById11, "null cannot be cast to non-null type com.tplink.hellotp.ui.BulbPreferredStateView");
        BulbPreferredStateView bulbPreferredStateView5 = (BulbPreferredStateView) viewFindViewById11;
        this.preferred4 = bulbPreferredStateView5;
        Object parent5 = bulbPreferredStateView5 != null ? bulbPreferredStateView5.getParent() : null;
        kotlin.jvm.internal.j.f(parent5, "null cannot be cast to non-null type android.view.View");
        ((View) parent5).setOnClickListener(this);
        View viewFindViewById12 = findViewById(u7.i.close_preset);
        kotlin.jvm.internal.j.f(viewFindViewById12, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView4 = (ImageView) viewFindViewById12;
        this.close = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(this.closeClickListener);
        }
        View viewFindViewById13 = findViewById(u7.i.preset_view);
        this.presetView = viewFindViewById13;
        if (viewFindViewById13 != null) {
            viewFindViewById13.setOnClickListener(this.closeClickListener);
        }
        this.overheatView = findViewById(u7.i.overheat_view);
        this.overheatTv = (TextView) findViewById(u7.i.tv_overheat);
        this.overheatIv = (ImageView) findViewById(u7.i.iv_overheat);
        CountdownRingView countdownRingView = (CountdownRingView) findViewById(u7.i.countdown_ring_view);
        this.countdownRingView = countdownRingView;
        if (countdownRingView != null) {
            countdownRingView.setCallback(new AnonymousClass1());
        }
    }

    public View s0(int i11) {
        Map<Integer, View> map = this.f15154n4;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    public final void setAutoOffStatusIfNeeded(BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
        CountdownRingView countdownRingView = this.countdownRingView;
        int i11 = 8;
        if (countdownRingView != null) {
            countdownRingView.setVisibility(8);
        }
        if ((baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.AUTO_OFF)) {
            LocalIoTBaseDevice localIoTDevice = ((ALIoTDevice) baseALIoTDevice).getLocalIoTDevice();
            if (localIoTDevice instanceof IoTWiFiSwitchDevice) {
                IoTWiFiSwitchDevice ioTWiFiSwitchDevice = (IoTWiFiSwitchDevice) localIoTDevice;
                boolean zG = com.tplink.libbaseui.base.utils.a.g(ioTWiFiSwitchDevice);
                qb0.a.d("TapoSmartDimmerListItemView", "autoOffEndTime = " + ioTWiFiSwitchDevice.getAutoOffEndTime() + ", autoOffRemainTime = " + ioTWiFiSwitchDevice.getAutoOffRemainTime());
                if (!zG) {
                    h1();
                }
                if (zG) {
                    final long jC = com.tplink.libbaseui.base.utils.a.c(ioTWiFiSwitchDevice);
                    qb0.a.d("TapoSmartDimmerListItemView", "remainMillis = " + jC);
                    WiFiSwitchRepository wiFiSwitchRepository = getWiFiSwitchRepository();
                    Integer numN2 = wiFiSwitchRepository.N2();
                    if (numN2 == null) {
                        q<AutoOffConfig> qVarO0 = wiFiSwitchRepository.M2().o0(bf0.a.a());
                        final yf0.l<AutoOffConfig, pf0.j> lVar = new yf0.l<AutoOffConfig, pf0.j>() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.TapoSmartDimmerListItemView.setAutoOffStatusIfNeeded.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                                long delayMin = ((long) autoOffConfig.getDelayMin()) * 60000;
                                CountdownRingView countdownRingView2 = TapoSmartDimmerListItemView.this.countdownRingView;
                                if (countdownRingView2 != null) {
                                    countdownRingView2.n(jC, delayMin);
                                }
                                CountdownRingView countdownRingView3 = TapoSmartDimmerListItemView.this.countdownRingView;
                                if (countdownRingView3 != null) {
                                    countdownRingView3.setVisibility(((AbstractDeviceListItemView) TapoSmartDimmerListItemView.this).f15000z ? 8 : 0);
                                }
                                DevicePowerButtonView devicePowerButtonView = TapoSmartDimmerListItemView.this.powerButton;
                                if (devicePowerButtonView != null) {
                                    devicePowerButtonView.setImageDrawable(ContextCompat.getDrawable(TapoSmartDimmerListItemView.this.getContext(), u7.h.ic_device_auto_off_bg));
                                }
                            }
                        };
                        qVarO0.G(new df0.g() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.h
                            @Override // df0.g
                            public final void accept(Object obj) {
                                TapoSmartDimmerListItemView.P1(lVar, obj);
                            }
                        }).L0();
                        return;
                    }
                    long jIntValue = ((long) numN2.intValue()) * 60000;
                    CountdownRingView countdownRingView2 = this.countdownRingView;
                    if (countdownRingView2 != null) {
                        countdownRingView2.n(jC, jIntValue);
                    }
                    CountdownRingView countdownRingView3 = this.countdownRingView;
                    if (countdownRingView3 != null) {
                        if (!this.f15000z && !j1()) {
                            i11 = 0;
                        }
                        countdownRingView3.setVisibility(i11);
                    }
                    DevicePowerButtonView devicePowerButtonView = this.powerButton;
                    if (devicePowerButtonView != null) {
                        devicePowerButtonView.setImageDrawable(ContextCompat.getDrawable(getContext(), u7.h.ic_device_auto_off_bg));
                    }
                }
            }
        }
    }

    public TapoSmartDimmerListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.deviceImageClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.e1(this.f15167a, view);
            }
        };
        this.smartSwitchButtonOnClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.W1(this.f15169a, view);
            }
        };
        this.smartSwitchButtonOffClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.U1(this.f15170a, view);
            }
        };
        this.powerButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.y1(this.f15171a, view);
            }
        };
        this.statusColorClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.Y1(this.f15172a, view);
            }
        };
        this.closeClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.Y0(this.f15173a, view);
            }
        };
    }

    public TapoSmartDimmerListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.deviceImageClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.e1(this.f15167a, view);
            }
        };
        this.smartSwitchButtonOnClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.W1(this.f15169a, view);
            }
        };
        this.smartSwitchButtonOffClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.U1(this.f15170a, view);
            }
        };
        this.powerButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.y1(this.f15171a, view);
            }
        };
        this.statusColorClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.Y1(this.f15172a, view);
            }
        };
        this.closeClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.dimmer.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartDimmerListItemView.Y0(this.f15173a, view);
            }
        };
    }
}
