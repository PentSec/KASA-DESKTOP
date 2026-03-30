package com.tplink.hellotp.features.device.devicelisttapo.item.fan;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelisttapo.item.NoMvpTapoDeviceListItemView;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import df0.g;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.h;
import u7.i;
import u7.p;
import yf0.l;

/* JADX INFO: compiled from: TapoSmartFanListItemView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ]2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001^B\u0013\b\u0016\u0012\b\u0010U\u001a\u0004\u0018\u00010T¢\u0006\u0004\bV\u0010WB\u001d\b\u0016\u0012\b\u0010U\u001a\u0004\u0018\u00010T\u0012\b\u0010Y\u001a\u0004\u0018\u00010X¢\u0006\u0004\bV\u0010ZB%\b\u0016\u0012\b\u0010U\u001a\u0004\u0018\u00010T\u0012\b\u0010Y\u001a\u0004\u0018\u00010X\u0012\u0006\u0010[\u001a\u00020\u0012¢\u0006\u0004\bV\u0010\\J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0003J \u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\bH\u0002J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0016\u001a\u00020\bH\u0002J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\bH\u0002J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\bH\u0002J\b\u0010\u001a\u001a\u00020\u0005H\u0002J\b\u0010\u001b\u001a\u00020\u0005H\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u0005H\u0014J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010 \u001a\u00020\u0005H\u0014J\b\u0010!\u001a\u00020\u0005H\u0014J\u0012\u0010#\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\"H\u0014J\u0012\u0010&\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010$H\u0016R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00106\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u0018\u00107\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00101R\u0018\u00109\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00101R\u0018\u0010;\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00101R\u0018\u0010>\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010=R\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00101R\u0018\u0010J\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ER\u0014\u0010M\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010LR\u0014\u0010Q\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010LR\u0014\u0010S\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010L¨\u0006_"}, d2 = {"Lcom/tplink/hellotp/features/device/devicelisttapo/item/fan/TapoSmartFanListItemView;", "Lcom/tplink/hellotp/features/device/devicelisttapo/item/NoMvpTapoDeviceListItemView;", "Lcom/tplink/hellotp/features/device/devicelisttapo/TapoDeviceListItemViewModel;", "Landroid/view/View$OnClickListener;", "viewModel", "Lpf0/j;", "G0", "setOverheatViewIfNeeded", "", "isOverheat", "Y0", "setLightStatusView", "isOn", "isProgress", "isOnline", "setPowerButtonView", "visible", "setPowerButtonVisibility", "", FirebaseAnalytics.Param.INDEX, "a0", "setStatusColor", "s0", "show", "L0", "U0", "I0", "r0", "Lcom/tplink/libtapoiotapi/repository/parent/WiFiSwitchRepository;", "getWiFiSwitchRepository", "onFinishInflate", "e0", "N", "M", "Lxa/a;", "O", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/hellotp/features/device/DevicePowerButtonView;", "powerButton", "Landroid/widget/ViewFlipper;", "B", "Landroid/widget/ViewFlipper;", "viewFlipper", "Landroid/widget/ImageView;", "H", "Landroid/widget/ImageView;", "statusColor", "I", "preferred0", "L", "preferred1", "preferred2", "P", "preferred3", "Q", "close", ExifInterface.LONGITUDE_WEST, "Landroid/view/View;", "statusLayout", "p0", "presetView", "b1", "overheatView", "Landroid/widget/TextView;", "i1", "Landroid/widget/TextView;", "overheatTv", "p1", "overheatIv", "v1", "fanSpeedStatus", "x1", "Landroid/view/View$OnClickListener;", "deviceImageClickListener", "y1", "powerButtonClickListener", "M1", "statusColorClickListener", "V1", "closeClickListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "i2", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoSmartFanListItemView extends NoMvpTapoDeviceListItemView<TapoDeviceListItemViewModel> implements View.OnClickListener {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private DevicePowerButtonView powerButton;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private ViewFlipper viewFlipper;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private ImageView statusColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private ImageView preferred0;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private ImageView preferred1;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private ImageView preferred2;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final View.OnClickListener statusColorClickListener;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private ImageView preferred3;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private ImageView close;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final View.OnClickListener closeClickListener;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private View statusLayout;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private View overheatView;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public Map<Integer, View> f15182b2 = new LinkedHashMap();

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private TextView overheatTv;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private View presetView;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private ImageView overheatIv;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private TextView fanSpeedStatus;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener deviceImageClickListener;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener powerButtonClickListener;

    public TapoSmartFanListItemView(Context context) {
        super(context);
        this.deviceImageClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartFanListItemView.n0(this.f15189a, view);
            }
        };
        this.powerButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartFanListItemView.D0(this.f15190a, view);
            }
        };
        this.statusColorClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartFanListItemView.J0(this.f15191a, view);
            }
        };
        this.closeClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartFanListItemView.i0(this.f15192a, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(TapoSmartFanListItemView this$0, View view) {
        j.h(this$0, "this$0");
        if (!this$0.p(this$0.f14986e)) {
            this$0.setPowerButtonView(false, false, false);
            return;
        }
        final DevicePowerButtonView devicePowerButtonView = this$0.powerButton;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.c(true);
            ze0.a aVarL = k80.a.f80693b.P(((TapoDeviceListItemViewModel) this$0.f14986e).getBaseALIoTDevice(), devicePowerButtonView.a()).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.e
                @Override // df0.a
                public final void run() {
                    TapoSmartFanListItemView.E0(devicePowerButtonView);
                }
            });
            final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.TapoSmartFanListItemView$powerButtonClickListener$1$1$2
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
            aVarL.m(new g() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.f
                @Override // df0.g
                public final void accept(Object obj) {
                    TapoSmartFanListItemView.F0(lVar, obj);
                }
            }).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(DevicePowerButtonView it) {
        j.h(it, "$it");
        it.c(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F0(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void G0(TapoDeviceListItemViewModel tapoDeviceListItemViewModel) {
        setLightStatusView(tapoDeviceListItemViewModel);
        setPowerButtonView(tapoDeviceListItemViewModel.getBaseALIoTDevice().isDeviceOn(), tapoDeviceListItemViewModel.getBaseALIoTDevice().isOnline());
        setOverheatViewIfNeeded(tapoDeviceListItemViewModel);
    }

    private final void I0() {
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
    public static final void J0(TapoSmartFanListItemView this$0, View view) {
        j.h(this$0, "this$0");
        xa.a aVar = this$0.f14986e;
        if (aVar != null && this$0.p(aVar)) {
            this$0.I0();
        }
    }

    private final void L0(boolean z11) {
        TextView textView = this.fanSpeedStatus;
        if (textView != null) {
            if (z11 && s0()) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
    }

    private final void U0(boolean z11) {
        View view = this.statusLayout;
        if (view != null) {
            if (!z11 || this.f15000z) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
    }

    private final void Y0(boolean z11) {
        setPowerButtonVisibility(!z11);
        U0(!z11);
        L0(!z11);
    }

    private final void a0(int i11) {
        if (i11 < 0 || i11 >= 4) {
            return;
        }
        getWiFiSwitchRepository().X3(i11 + 1).C();
        r0();
    }

    private final WiFiSwitchRepository getWiFiSwitchRepository() {
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarH = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice().getDeviceIdMD5(), WiFiSwitchRepository.class);
        j.g(bVarH, "createThing(\n           …ory::class.java\n        )");
        return (WiFiSwitchRepository) bVarH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(TapoSmartFanListItemView this$0, View view) {
        j.h(this$0, "this$0");
        this$0.r0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(TapoSmartFanListItemView this$0, View view) {
        j.h(this$0, "this$0");
        xa.a aVar = this$0.f14986e;
        if (aVar != null && this$0.p(aVar)) {
            this$0.I0();
        }
    }

    private final void r0() {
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

    private final boolean s0() {
        return ((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice().isDeviceOn();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    @android.annotation.SuppressLint({"SetTextI18n"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void setLightStatusView(com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel r7) {
        /*
            r6 = this;
            boolean r0 = r6.p(r7)
            r1 = 8
            r2 = 0
            if (r0 == 0) goto La5
            boolean r0 = r6.s0()
            if (r0 == 0) goto L99
            android.widget.ImageView r0 = r6.statusColor
            if (r0 != 0) goto L14
            goto L17
        L14:
            r0.setVisibility(r2)
        L17:
            r6.setStatusColor(r7)
            com.tplink.libbasenetwork.base.BaseALIoTDevice r0 = r7.getBaseALIoTDevice()
            java.lang.Object r0 = r0.getLocalIoTDevice()
            boolean r0 = r0 instanceof com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice
            if (r0 == 0) goto L57
            com.tplink.libbasenetwork.base.BaseALIoTDevice r0 = r7.getBaseALIoTDevice()
            java.lang.Object r0 = r0.getLocalIoTDevice()
            java.lang.String r1 = "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice"
            kotlin.jvm.internal.j.f(r0, r1)
            com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice r0 = (com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice) r0
            boolean r0 = r0.isFanSleepModeOn()
            if (r0 == 0) goto L57
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.Context r1 = r6.getContext()
            int r3 = u7.p.trv_shutdown_mode_title
            java.lang.String r1 = r1.getString(r3)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto L59
        L57:
            java.lang.String r0 = ""
        L59:
            com.tplink.libbasenetwork.base.BaseALIoTDevice r1 = r7.getBaseALIoTDevice()
            int r1 = r1.getFanSpeedLevel()
            if (r1 == 0) goto Lb0
            r1 = 1
            r6.L0(r1)
            android.widget.TextView r3 = r6.fanSpeedStatus
            if (r3 != 0) goto L6c
            goto Lb0
        L6c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            android.content.Context r0 = r6.getContext()
            int r5 = u7.p.speed_level
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tplink.libbasenetwork.base.BaseALIoTDevice r7 = r7.getBaseALIoTDevice()
            int r7 = r7.getFanSpeedLevel()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r1[r2] = r7
            java.lang.String r7 = r0.getString(r5, r1)
            r4.append(r7)
            java.lang.String r7 = r4.toString()
            r3.setText(r7)
            goto Lb0
        L99:
            android.widget.ImageView r7 = r6.statusColor
            if (r7 != 0) goto L9e
            goto La1
        L9e:
            r7.setVisibility(r1)
        La1:
            r6.L0(r2)
            goto Lb0
        La5:
            android.widget.ImageView r7 = r6.statusColor
            if (r7 != 0) goto Laa
            goto Lad
        Laa:
            r7.setVisibility(r1)
        Lad:
            r6.L0(r2)
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.devicelisttapo.item.fan.TapoSmartFanListItemView.setLightStatusView(com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel):void");
    }

    private final void setOverheatViewIfNeeded(TapoDeviceListItemViewModel tapoDeviceListItemViewModel) {
        if (!tapoDeviceListItemViewModel.a()) {
            View view = this.overheatView;
            if (view == null) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        if (tapoDeviceListItemViewModel.getBaseALIoTDevice().isWiFiSwitchDevice()) {
            Object localIoTDevice = tapoDeviceListItemViewModel.getBaseALIoTDevice().getLocalIoTDevice();
            j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice");
            String overheatStatus = ((IoTWiFiSwitchDevice) localIoTDevice).getOverheatStatus();
            if (j.c(overheatStatus, EnumOverheatStatus.STR_OVERHEATED)) {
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
                Y0(true);
                return;
            }
            if (!j.c(overheatStatus, EnumOverheatStatus.STR_COOL_DOWN)) {
                View view3 = this.overheatView;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                Y0(false);
                return;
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
            Y0(false);
        }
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
        devicePowerButtonView.setVisibility((this.f15000z || !z11) ? 4 : 0);
    }

    private final void setStatusColor(TapoDeviceListItemViewModel tapoDeviceListItemViewModel) {
        ImageView imageView;
        ImageView imageView2 = this.statusColor;
        if (imageView2 != null) {
            imageView2.setImageDrawable(null);
        }
        ImageView imageView3 = this.statusColor;
        if (imageView3 != null) {
            imageView3.setBackgroundResource(h.view_device_lb_item_status_color);
        }
        ImageView imageView4 = this.statusColor;
        Drawable background = imageView4 != null ? imageView4.getBackground() : null;
        if (background instanceof ShapeDrawable) {
            ((ShapeDrawable) background).getPaint().setColor(0);
        } else if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(0);
        }
        int fanSpeedLevel = tapoDeviceListItemViewModel.getBaseALIoTDevice().getFanSpeedLevel();
        if (fanSpeedLevel == 1) {
            ImageView imageView5 = this.statusColor;
            if (imageView5 != null) {
                imageView5.setImageResource(h.ic_fan_speed_status_1);
                return;
            }
            return;
        }
        if (fanSpeedLevel == 2) {
            ImageView imageView6 = this.statusColor;
            if (imageView6 != null) {
                imageView6.setImageResource(h.ic_fan_speed_status_2);
                return;
            }
            return;
        }
        if (fanSpeedLevel != 3) {
            if (fanSpeedLevel == 4 && (imageView = this.statusColor) != null) {
                imageView.setImageResource(h.ic_fan_speed_status_4);
                return;
            }
            return;
        }
        ImageView imageView7 = this.statusColor;
        if (imageView7 != null) {
            imageView7.setImageResource(h.ic_fan_speed_status_3);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void M() {
        super.M();
        DevicePowerButtonView devicePowerButtonView = this.powerButton;
        if (devicePowerButtonView == null) {
            return;
        }
        devicePowerButtonView.setVisibility(8);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void N() {
        super.N();
        DevicePowerButtonView devicePowerButtonView = this.powerButton;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.setPowerState(((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice().isDeviceOn());
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void O(xa.a aVar) {
        super.O(aVar);
        U0(!this.f15000z);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void f(TapoDeviceListItemViewModel viewModel) {
        j.h(viewModel, "viewModel");
        super.f(viewModel);
        G0(viewModel);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = i.view_device_lb_item_preferered_0;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            a0(0);
            return;
        }
        int i12 = i.view_device_lb_item_preferered_1;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            a0(1);
            return;
        }
        int i13 = i.view_device_lb_item_preferered_2;
        if (numValueOf != null && numValueOf.intValue() == i13) {
            a0(2);
            return;
        }
        int i14 = i.view_device_lb_item_preferered_3;
        if (numValueOf != null && numValueOf.intValue() == i14) {
            a0(3);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ImageView imageView = this.f14989i;
        if (imageView != null) {
            imageView.setOnClickListener(this.deviceImageClickListener);
        }
        View viewFindViewById = findViewById(i.power_button_view);
        j.f(viewFindViewById, "null cannot be cast to non-null type com.tplink.hellotp.features.device.DevicePowerButtonView");
        DevicePowerButtonView devicePowerButtonView = (DevicePowerButtonView) viewFindViewById;
        this.powerButton = devicePowerButtonView;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.setOnClickListener(this.powerButtonClickListener);
        }
        View viewFindViewById2 = findViewById(i.content);
        j.f(viewFindViewById2, "null cannot be cast to non-null type android.widget.ViewFlipper");
        this.viewFlipper = (ViewFlipper) viewFindViewById2;
        View viewFindViewById3 = findViewById(i.status_layout);
        this.statusLayout = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(this.statusColorClickListener);
        }
        View viewFindViewById4 = findViewById(i.view_device_lb_status_color);
        j.f(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView2 = (ImageView) viewFindViewById4;
        this.statusColor = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this.statusColorClickListener);
        }
        View viewFindViewById5 = findViewById(i.view_device_lb_item_preferered_0);
        j.f(viewFindViewById5, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView3 = (ImageView) viewFindViewById5;
        this.preferred0 = imageView3;
        if (imageView3 != null) {
            imageView3.setOnClickListener(this);
        }
        View viewFindViewById6 = findViewById(i.view_device_lb_item_preferered_1);
        j.f(viewFindViewById6, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView4 = (ImageView) viewFindViewById6;
        this.preferred1 = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(this);
        }
        View viewFindViewById7 = findViewById(i.view_device_lb_item_preferered_2);
        j.f(viewFindViewById7, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView5 = (ImageView) viewFindViewById7;
        this.preferred2 = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(this);
        }
        View viewFindViewById8 = findViewById(i.view_device_lb_item_preferered_3);
        j.f(viewFindViewById8, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView6 = (ImageView) viewFindViewById8;
        this.preferred3 = imageView6;
        if (imageView6 != null) {
            imageView6.setOnClickListener(this);
        }
        View viewFindViewById9 = findViewById(i.close_preset);
        j.f(viewFindViewById9, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView7 = (ImageView) viewFindViewById9;
        this.close = imageView7;
        if (imageView7 != null) {
            imageView7.setOnClickListener(this.closeClickListener);
        }
        View viewFindViewById10 = findViewById(i.preset_view);
        this.presetView = viewFindViewById10;
        if (viewFindViewById10 != null) {
            viewFindViewById10.setOnClickListener(this.closeClickListener);
        }
        this.overheatView = findViewById(i.overheat_view);
        this.overheatTv = (TextView) findViewById(i.tv_overheat);
        this.overheatIv = (ImageView) findViewById(i.iv_overheat);
        this.fanSpeedStatus = (TextView) findViewById(i.view_device_fan_speed_status);
    }

    public TapoSmartFanListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.deviceImageClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartFanListItemView.n0(this.f15189a, view);
            }
        };
        this.powerButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartFanListItemView.D0(this.f15190a, view);
            }
        };
        this.statusColorClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartFanListItemView.J0(this.f15191a, view);
            }
        };
        this.closeClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartFanListItemView.i0(this.f15192a, view);
            }
        };
    }

    public TapoSmartFanListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.deviceImageClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartFanListItemView.n0(this.f15189a, view);
            }
        };
        this.powerButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartFanListItemView.D0(this.f15190a, view);
            }
        };
        this.statusColorClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartFanListItemView.J0(this.f15191a, view);
            }
        };
        this.closeClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.fan.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoSmartFanListItemView.i0(this.f15192a, view);
            }
        };
    }
}
