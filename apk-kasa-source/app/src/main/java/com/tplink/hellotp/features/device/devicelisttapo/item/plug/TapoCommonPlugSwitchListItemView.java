package com.tplink.hellotp.features.device.devicelisttapo.item.plug;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView;
import com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelisttapo.item.NoMvpTapoDeviceListItemView;
import com.tplink.hellotp.features.device.devicelisttapo.item.plug.TapoCommonPlugSwitchListItemView;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.widget.CountdownRingView;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumPowerProtectionStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: TapoCommonPlugSwitchListItemView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<B\u001b\b\u0016\u0012\u0006\u0010:\u001a\u000209\u0012\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b;\u0010?B#\b\u0016\u0012\u0006\u0010:\u001a\u000209\u0012\b\u0010>\u001a\u0004\u0018\u00010=\u0012\u0006\u0010A\u001a\u00020@¢\u0006\u0004\b;\u0010BJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0014J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0014J\b\u0010\r\u001a\u00020\u0005H\u0014J\u001e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0006\u0010\u0013\u001a\u00020\u0005J\u0012\u0010\u0015\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0014H\u0014R\u001c\u0010\u001a\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010!R\u0016\u00100\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u00108\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00103¨\u0006C"}, d2 = {"Lcom/tplink/hellotp/features/device/devicelisttapo/item/plug/TapoCommonPlugSwitchListItemView;", "Lcom/tplink/hellotp/features/device/devicelisttapo/item/NoMvpTapoDeviceListItemView;", "Lcom/tplink/hellotp/features/device/devicelisttapo/TapoDeviceListItemViewModel;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lpf0/j;", "setPowerProtectionView", "", "I0", "onFinishInflate", "viewModel", "F0", "N", "M", "isOn", "isProgress", "isOnline", "setPowerButtonView", "setAutoOffStatusIfNeeded", "G0", "Lxa/a;", "O", "", "kotlin.jvm.PlatformType", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/lang/String;", "TAG", "Landroid/view/View;", "B", "Landroid/view/View;", "mSmartSwitchButtonView", "Landroid/widget/TextView;", "H", "Landroid/widget/TextView;", "mSmartSwitchButtonOn", "I", "mSmartSwitchButtonOff", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView;", "L", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView;", "mPowerButtonView", "Lcom/tplink/libbaseui/base/widget/CountdownRingView;", "Lcom/tplink/libbaseui/base/widget/CountdownRingView;", "countdownRingView", "P", "powerProtectionView", "Q", "Z", "isAutoOffEnd", "Landroid/view/View$OnClickListener;", ExifInterface.LONGITUDE_WEST, "Landroid/view/View$OnClickListener;", "powerButtonClickListener", "p0", "smartSwitchButtonOnClickListener", "b1", "smartSwitchButtonOffClickListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoCommonPlugSwitchListItemView extends NoMvpTapoDeviceListItemView<TapoDeviceListItemViewModel> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final String TAG;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private View mSmartSwitchButtonView;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private TextView mSmartSwitchButtonOn;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private TextView mSmartSwitchButtonOff;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private DevicePowerButtonView mPowerButtonView;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private CountdownRingView countdownRingView;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private TextView powerProtectionView;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private boolean isAutoOffEnd;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final View.OnClickListener powerButtonClickListener;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener smartSwitchButtonOffClickListener;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Map<Integer, View> f15204i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener smartSwitchButtonOnClickListener;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.devicelisttapo.item.plug.TapoCommonPlugSwitchListItemView$onFinishInflate$1, reason: invalid class name */
    /* JADX INFO: compiled from: TapoCommonPlugSwitchListItemView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/hellotp/features/device/devicelisttapo/item/plug/TapoCommonPlugSwitchListItemView$onFinishInflate$1", "Lcom/tplink/libbaseui/base/widget/CountdownRingView$a;", "Lpf0/j;", "n0", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass1 implements CountdownRingView.a {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(l tmp0, Object obj) {
            kotlin.jvm.internal.j.h(tmp0, "$tmp0");
            tmp0.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(TapoCommonPlugSwitchListItemView this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.isAutoOffEnd = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(l tmp0, Object obj) {
            kotlin.jvm.internal.j.h(tmp0, "$tmp0");
            tmp0.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(TapoCommonPlugSwitchListItemView this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.isAutoOffEnd = false;
        }

        @Override // com.tplink.libbaseui.base.widget.CountdownRingView.a
        public void n0() {
            TapoCommonPlugSwitchListItemView.this.G0();
            if (((TapoDeviceListItemViewModel) ((AbstractDeviceListItemView) TapoCommonPlugSwitchListItemView.this).f14986e).getBaseALIoTDevice().isTapoProtocolSwitch()) {
                ze0.a aVarU = ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(((TapoDeviceListItemViewModel) ((AbstractDeviceListItemView) TapoCommonPlugSwitchListItemView.this).f14986e).getBaseALIoTDevice().getDeviceIdMD5(), WiFiSwitchRepository.class)).P3(false).u(bf0.a.a());
                final TapoCommonPlugSwitchListItemView tapoCommonPlugSwitchListItemView = TapoCommonPlugSwitchListItemView.this;
                final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.TapoCommonPlugSwitchListItemView$onFinishInflate$1$onCountdownFinish$1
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
                        DevicePowerButtonView devicePowerButtonView = tapoCommonPlugSwitchListItemView.mPowerButtonView;
                        if (devicePowerButtonView != null) {
                            devicePowerButtonView.setImageDrawable(ContextCompat.getDrawable(tapoCommonPlugSwitchListItemView.getContext(), u7.h.selector_button_device_power_small));
                        }
                        tapoCommonPlugSwitchListItemView.isAutoOffEnd = true;
                        DevicePowerButtonView devicePowerButtonView2 = tapoCommonPlugSwitchListItemView.mPowerButtonView;
                        if (devicePowerButtonView2 != null) {
                            devicePowerButtonView2.setPowerState(false);
                        }
                        ((AbstractDeviceListItemView) tapoCommonPlugSwitchListItemView).f14989i.setActivated(false);
                    }
                };
                ze0.a aVarO = aVarU.o(new df0.g() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.h
                    @Override // df0.g
                    public final void accept(Object obj) {
                        TapoCommonPlugSwitchListItemView.AnonymousClass1.e(lVar, obj);
                    }
                });
                final TapoCommonPlugSwitchListItemView tapoCommonPlugSwitchListItemView2 = TapoCommonPlugSwitchListItemView.this;
                aVarO.k(new df0.a() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.i
                    @Override // df0.a
                    public final void run() {
                        TapoCommonPlugSwitchListItemView.AnonymousClass1.f(tapoCommonPlugSwitchListItemView2);
                    }
                }).C();
                return;
            }
            ze0.a aVarU2 = ((PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(((TapoDeviceListItemViewModel) ((AbstractDeviceListItemView) TapoCommonPlugSwitchListItemView.this).f14986e).getBaseALIoTDevice().getDeviceIdMD5(), PlugRepository.class)).H3(false).u(bf0.a.a());
            final TapoCommonPlugSwitchListItemView tapoCommonPlugSwitchListItemView3 = TapoCommonPlugSwitchListItemView.this;
            final l<io.reactivex.disposables.b, pf0.j> lVar2 = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.TapoCommonPlugSwitchListItemView$onFinishInflate$1$onCountdownFinish$3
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
                    DevicePowerButtonView devicePowerButtonView = tapoCommonPlugSwitchListItemView3.mPowerButtonView;
                    if (devicePowerButtonView != null) {
                        devicePowerButtonView.setImageDrawable(ContextCompat.getDrawable(tapoCommonPlugSwitchListItemView3.getContext(), u7.h.selector_button_device_power_small));
                    }
                    tapoCommonPlugSwitchListItemView3.isAutoOffEnd = true;
                    DevicePowerButtonView devicePowerButtonView2 = tapoCommonPlugSwitchListItemView3.mPowerButtonView;
                    if (devicePowerButtonView2 != null) {
                        devicePowerButtonView2.setPowerState(false);
                    }
                    ((AbstractDeviceListItemView) tapoCommonPlugSwitchListItemView3).f14989i.setActivated(false);
                }
            };
            ze0.a aVarO2 = aVarU2.o(new df0.g() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.j
                @Override // df0.g
                public final void accept(Object obj) {
                    TapoCommonPlugSwitchListItemView.AnonymousClass1.g(lVar2, obj);
                }
            });
            final TapoCommonPlugSwitchListItemView tapoCommonPlugSwitchListItemView4 = TapoCommonPlugSwitchListItemView.this;
            aVarO2.k(new df0.a() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.k
                @Override // df0.a
                public final void run() {
                    TapoCommonPlugSwitchListItemView.AnonymousClass1.h(tapoCommonPlugSwitchListItemView4);
                }
            }).C();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoCommonPlugSwitchListItemView(Context context) {
        super(context);
        kotlin.jvm.internal.j.h(context, "context");
        this.f15204i1 = new LinkedHashMap();
        this.TAG = TapoCommonPlugSwitchListItemView.class.getSimpleName();
        this.powerButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoCommonPlugSwitchListItemView.J0(this.f15207a, view);
            }
        };
        this.smartSwitchButtonOnClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoCommonPlugSwitchListItemView.h1(this.f15208a, view);
            }
        };
        this.smartSwitchButtonOffClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoCommonPlugSwitchListItemView.g1(this.f15209a, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean I0() {
        BaseALIoTDevice baseALIoTDevice;
        TapoDeviceListItemViewModel tapoDeviceListItemViewModel = (TapoDeviceListItemViewModel) this.f14986e;
        if (!(((tapoDeviceListItemViewModel == null || (baseALIoTDevice = tapoDeviceListItemViewModel.getBaseALIoTDevice()) == null) ? null : baseALIoTDevice.getLocalIoTDevice()) instanceof IoTWiFiSwitchDevice)) {
            return false;
        }
        Object localIoTDevice = ((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice().getLocalIoTDevice();
        kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice");
        return ((IoTWiFiSwitchDevice) localIoTDevice).getSmartSwitchState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J0(TapoCommonPlugSwitchListItemView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (!this$0.p(this$0.f14986e)) {
            this$0.setPowerButtonView(false, false, false);
            return;
        }
        final DevicePowerButtonView devicePowerButtonView = this$0.mPowerButtonView;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.c(true);
            ze0.a aVarL = k80.a.f80693b.P(((TapoDeviceListItemViewModel) this$0.f14986e).getBaseALIoTDevice(), devicePowerButtonView.a()).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.f
                @Override // df0.a
                public final void run() {
                    TapoCommonPlugSwitchListItemView.L0(devicePowerButtonView);
                }
            });
            final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.TapoCommonPlugSwitchListItemView$powerButtonClickListener$1$1$2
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
            aVarL.m(new df0.g() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.g
                @Override // df0.g
                public final void accept(Object obj) {
                    TapoCommonPlugSwitchListItemView.U0(lVar, obj);
                }
            }).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(DevicePowerButtonView it) {
        kotlin.jvm.internal.j.h(it, "$it");
        it.c(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y0(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e1(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(TapoCommonPlugSwitchListItemView this$0, View view) {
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
    public static final void h1(TapoCommonPlugSwitchListItemView this$0, View view) {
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

    private final void setPowerProtectionView(BaseALIoTDevice baseALIoTDevice) {
        TextView textView = this.powerProtectionView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        if ((baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.POWER_PROTECTION)) {
            kotlin.jvm.internal.j.f(baseALIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.common.ALIoTDevice");
            LocalIoTBaseDevice localIoTDevice = ((ALIoTDevice) baseALIoTDevice).getLocalIoTDevice();
            if (!(localIoTDevice instanceof IoTPlugDevice)) {
                TextView textView2 = this.powerProtectionView;
                if (textView2 == null) {
                    return;
                }
                textView2.setVisibility(8);
                return;
            }
            IoTPlugDevice ioTPlugDevice = (IoTPlugDevice) localIoTDevice;
            boolean z11 = !ioTPlugDevice.isDeviceOn() && TextUtils.equals(EnumPowerProtectionStatus.OVERLOADED.getValue(), ioTPlugDevice.getPowerProtectionStatus());
            TextView textView3 = this.powerProtectionView;
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(z11 ? 0 : 8);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public void f(TapoDeviceListItemViewModel tapoDeviceListItemViewModel) {
        if (this.isAutoOffEnd) {
            return;
        }
        super.f(tapoDeviceListItemViewModel);
        BaseALIoTDevice baseALIoTDevice = tapoDeviceListItemViewModel != null ? tapoDeviceListItemViewModel.getBaseALIoTDevice() : null;
        if (tapoDeviceListItemViewModel == null || baseALIoTDevice == null) {
            return;
        }
        setPowerButtonView(baseALIoTDevice.isDeviceOn(), baseALIoTDevice.isOnline());
    }

    public final void G0() {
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

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void M() {
        super.M();
        DevicePowerButtonView devicePowerButtonView = this.mPowerButtonView;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.setVisibility(8);
        }
        View view = this.mSmartSwitchButtonView;
        if (view != null) {
            view.setVisibility(8);
        }
        TextView textView = this.powerProtectionView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        G0();
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void N() {
        super.N();
        boolean zIsDeviceOn = ((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice().isDeviceOn();
        DevicePowerButtonView devicePowerButtonView = this.mPowerButtonView;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.setImageDrawable(ContextCompat.getDrawable(getContext(), u7.h.selector_button_device_power_small));
        }
        if (zIsDeviceOn) {
            setAutoOffStatusIfNeeded(((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice());
        } else {
            G0();
        }
        DevicePowerButtonView devicePowerButtonView2 = this.mPowerButtonView;
        if (devicePowerButtonView2 != null) {
            devicePowerButtonView2.setPowerState(((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice().isDeviceOn());
        }
        setPowerProtectionView(((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice());
        DevicePowerButtonView devicePowerButtonView3 = this.mPowerButtonView;
        if (devicePowerButtonView3 != null) {
            devicePowerButtonView3.setVisibility((this.f15000z || I0()) ? 4 : 0);
        }
        View view = this.mSmartSwitchButtonView;
        if (view == null) {
            return;
        }
        view.setVisibility((this.f15000z || !I0()) ? 4 : 0);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void O(xa.a aVar) {
        super.O(aVar);
        DevicePowerButtonView devicePowerButtonView = this.mPowerButtonView;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.setVisibility((this.f15000z || I0()) ? 4 : 0);
        }
        View view = this.mSmartSwitchButtonView;
        if (view == null) {
            return;
        }
        view.setVisibility((this.f15000z || !I0()) ? 4 : 0);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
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
        DevicePowerButtonView devicePowerButtonView = (DevicePowerButtonView) findViewById(u7.i.power_button_view);
        this.mPowerButtonView = devicePowerButtonView;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.setOnClickListener(this.powerButtonClickListener);
        }
        this.countdownRingView = (CountdownRingView) findViewById(u7.i.countdown_ring_view);
        this.powerProtectionView = (TextView) findViewById(u7.i.power_protection);
        CountdownRingView countdownRingView = this.countdownRingView;
        if (countdownRingView != null) {
            countdownRingView.setCallback(new AnonymousClass1());
        }
    }

    public final void setAutoOffStatusIfNeeded(BaseALIoTDevice baseALIoTDevice) {
        boolean zG;
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
        CountdownRingView countdownRingView = this.countdownRingView;
        int i11 = 8;
        if (countdownRingView != null) {
            countdownRingView.setVisibility(8);
        }
        if ((baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.AUTO_OFF)) {
            ALIoTDevice aLIoTDevice = (ALIoTDevice) baseALIoTDevice;
            LocalIoTBaseDevice localIoTDevice = aLIoTDevice.getLocalIoTDevice();
            boolean z11 = localIoTDevice instanceof IoTPlugDevice;
            if (z11 || (localIoTDevice instanceof IoTWiFiSwitchDevice)) {
                if (z11) {
                    String str = this.TAG;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("autoOffEndTime = ");
                    IoTPlugDevice ioTPlugDevice = (IoTPlugDevice) localIoTDevice;
                    sb2.append(ioTPlugDevice.getAutoOffEndTime());
                    sb2.append(", autoOffRemainTime = ");
                    sb2.append(ioTPlugDevice.getAutoOffRemainTime());
                    qb0.a.d(str, sb2.toString());
                    zG = com.tplink.libbaseui.base.utils.a.f(ioTPlugDevice);
                } else if (localIoTDevice instanceof IoTWiFiSwitchDevice) {
                    String str2 = this.TAG;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("autoOffEndTime = ");
                    IoTWiFiSwitchDevice ioTWiFiSwitchDevice = (IoTWiFiSwitchDevice) localIoTDevice;
                    sb3.append(ioTWiFiSwitchDevice.getAutoOffEndTime());
                    sb3.append(", autoOffRemainTime = ");
                    sb3.append(ioTWiFiSwitchDevice.getAutoOffRemainTime());
                    qb0.a.d(str2, sb3.toString());
                    zG = com.tplink.libbaseui.base.utils.a.g(ioTWiFiSwitchDevice);
                } else {
                    zG = false;
                }
                if (!zG) {
                    G0();
                }
                if (zG) {
                    final long jB = z11 ? com.tplink.libbaseui.base.utils.a.b((IoTPlugDevice) localIoTDevice) : localIoTDevice instanceof IoTWiFiSwitchDevice ? com.tplink.libbaseui.base.utils.a.c((IoTWiFiSwitchDevice) localIoTDevice) : 0L;
                    qb0.a.d(this.TAG, "remainMillis = " + jB);
                    Integer numN2 = null;
                    AbstractThingRepository abstractThingRepository = z11 ? (AbstractThingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(aLIoTDevice.getDeviceIdMD5(), PlugRepository.class) : localIoTDevice instanceof IoTWiFiSwitchDevice ? (AbstractThingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(aLIoTDevice.getDeviceIdMD5(), WiFiSwitchRepository.class) : null;
                    if (z11) {
                        kotlin.jvm.internal.j.f(abstractThingRepository, "null cannot be cast to non-null type com.tplink.libtapoiotapi.repository.parent.PlugRepository");
                        numN2 = ((PlugRepository) abstractThingRepository).s2();
                    } else if (localIoTDevice instanceof IoTWiFiSwitchDevice) {
                        kotlin.jvm.internal.j.f(abstractThingRepository, "null cannot be cast to non-null type com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository");
                        numN2 = ((WiFiSwitchRepository) abstractThingRepository).N2();
                    }
                    if (numN2 == null) {
                        if (z11) {
                            kotlin.jvm.internal.j.f(abstractThingRepository, "null cannot be cast to non-null type com.tplink.libtapoiotapi.repository.parent.PlugRepository");
                            q<AutoOffConfig> qVarO0 = ((PlugRepository) abstractThingRepository).r2().o0(bf0.a.a());
                            final l<AutoOffConfig, pf0.j> lVar = new l<AutoOffConfig, pf0.j>() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.TapoCommonPlugSwitchListItemView.setAutoOffStatusIfNeeded.1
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
                                    CountdownRingView countdownRingView2 = TapoCommonPlugSwitchListItemView.this.countdownRingView;
                                    if (countdownRingView2 != null) {
                                        countdownRingView2.n(jB, delayMin);
                                    }
                                    CountdownRingView countdownRingView3 = TapoCommonPlugSwitchListItemView.this.countdownRingView;
                                    if (countdownRingView3 != null) {
                                        countdownRingView3.setVisibility(((AbstractDeviceListItemView) TapoCommonPlugSwitchListItemView.this).f15000z ? 8 : 0);
                                    }
                                    DevicePowerButtonView devicePowerButtonView = TapoCommonPlugSwitchListItemView.this.mPowerButtonView;
                                    if (devicePowerButtonView != null) {
                                        devicePowerButtonView.setImageDrawable(ContextCompat.getDrawable(TapoCommonPlugSwitchListItemView.this.getContext(), u7.h.ic_device_auto_off_bg));
                                    }
                                }
                            };
                            qVarO0.G(new df0.g() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.d
                                @Override // df0.g
                                public final void accept(Object obj) {
                                    TapoCommonPlugSwitchListItemView.Y0(lVar, obj);
                                }
                            }).L0();
                            return;
                        }
                        if (localIoTDevice instanceof IoTWiFiSwitchDevice) {
                            kotlin.jvm.internal.j.f(abstractThingRepository, "null cannot be cast to non-null type com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository");
                            q<AutoOffConfig> qVarO02 = ((WiFiSwitchRepository) abstractThingRepository).M2().o0(bf0.a.a());
                            final l<AutoOffConfig, pf0.j> lVar2 = new l<AutoOffConfig, pf0.j>() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.TapoCommonPlugSwitchListItemView.setAutoOffStatusIfNeeded.2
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
                                    CountdownRingView countdownRingView2 = TapoCommonPlugSwitchListItemView.this.countdownRingView;
                                    if (countdownRingView2 != null) {
                                        countdownRingView2.n(jB, delayMin);
                                    }
                                    CountdownRingView countdownRingView3 = TapoCommonPlugSwitchListItemView.this.countdownRingView;
                                    if (countdownRingView3 != null) {
                                        countdownRingView3.setVisibility((((AbstractDeviceListItemView) TapoCommonPlugSwitchListItemView.this).f15000z || TapoCommonPlugSwitchListItemView.this.I0()) ? 8 : 0);
                                    }
                                    DevicePowerButtonView devicePowerButtonView = TapoCommonPlugSwitchListItemView.this.mPowerButtonView;
                                    if (devicePowerButtonView != null) {
                                        devicePowerButtonView.setImageDrawable(ContextCompat.getDrawable(TapoCommonPlugSwitchListItemView.this.getContext(), u7.h.ic_device_auto_off_bg));
                                    }
                                }
                            };
                            qVarO02.G(new df0.g() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.e
                                @Override // df0.g
                                public final void accept(Object obj) {
                                    TapoCommonPlugSwitchListItemView.e1(lVar2, obj);
                                }
                            }).L0();
                            return;
                        }
                        return;
                    }
                    long jIntValue = ((long) numN2.intValue()) * 60000;
                    CountdownRingView countdownRingView2 = this.countdownRingView;
                    if (countdownRingView2 != null) {
                        countdownRingView2.n(jB, jIntValue);
                    }
                    CountdownRingView countdownRingView3 = this.countdownRingView;
                    if (countdownRingView3 != null) {
                        if (!this.f15000z && !I0()) {
                            i11 = 0;
                        }
                        countdownRingView3.setVisibility(i11);
                    }
                    DevicePowerButtonView devicePowerButtonView = this.mPowerButtonView;
                    if (devicePowerButtonView != null) {
                        devicePowerButtonView.setImageDrawable(ContextCompat.getDrawable(getContext(), u7.h.ic_device_auto_off_bg));
                    }
                }
            }
        }
    }

    public final void setPowerButtonView(boolean z11, boolean z12, boolean z13) {
        super.setPowerButtonView(z11, z13);
        DevicePowerButtonView devicePowerButtonView = this.mPowerButtonView;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.setVisibility((this.f15000z || !z13) ? 4 : 0);
        }
        DevicePowerButtonView devicePowerButtonView2 = this.mPowerButtonView;
        if (devicePowerButtonView2 != null) {
            devicePowerButtonView2.setPowerState(z11);
        }
        DevicePowerButtonView devicePowerButtonView3 = this.mPowerButtonView;
        if (devicePowerButtonView3 != null) {
            devicePowerButtonView3.setEnabled(z13);
        }
        DevicePowerButtonView devicePowerButtonView4 = this.mPowerButtonView;
        if (devicePowerButtonView4 != null) {
            devicePowerButtonView4.c(z12);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoCommonPlugSwitchListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.j.h(context, "context");
        this.f15204i1 = new LinkedHashMap();
        this.TAG = TapoCommonPlugSwitchListItemView.class.getSimpleName();
        this.powerButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoCommonPlugSwitchListItemView.J0(this.f15207a, view);
            }
        };
        this.smartSwitchButtonOnClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoCommonPlugSwitchListItemView.h1(this.f15208a, view);
            }
        };
        this.smartSwitchButtonOffClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoCommonPlugSwitchListItemView.g1(this.f15209a, view);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoCommonPlugSwitchListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f15204i1 = new LinkedHashMap();
        this.TAG = TapoCommonPlugSwitchListItemView.class.getSimpleName();
        this.powerButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoCommonPlugSwitchListItemView.J0(this.f15207a, view);
            }
        };
        this.smartSwitchButtonOnClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoCommonPlugSwitchListItemView.h1(this.f15208a, view);
            }
        };
        this.smartSwitchButtonOffClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.plug.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoCommonPlugSwitchListItemView.g1(this.f15209a, view);
            }
        };
    }
}
