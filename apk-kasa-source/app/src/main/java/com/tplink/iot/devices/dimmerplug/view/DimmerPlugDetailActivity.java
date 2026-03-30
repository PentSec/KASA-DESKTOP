package com.tplink.iot.devices.dimmerplug.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.databinding.ActivityBaseIotDeviceDetailBinding;
import com.tplink.iot.databinding.LayoutDeviceOverheatTipsBinding;
import com.tplink.iot.databinding.LayoutDimmerPlugDetailBottomExtBinding;
import com.tplink.iot.databinding.LayoutDimmerPlugDetailContentExtBinding;
import com.tplink.iot.devicecommon.feature.NextEventFeature;
import com.tplink.iot.devicecommon.view.DeviceLocationCheckFragment;
import com.tplink.iot.devicecommon.view.IoTDetailBaseActivity;
import com.tplink.iot.devicefeature.functionintroduce.view.FunctionGuideDialog;
import com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugDetailViewModel;
import com.tplink.iot.devices.powerstrip.view.OverheatProtectionHelpFragment;
import com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerLayout;
import com.tplink.iot.view.feature.AwayModeActivity;
import com.tplink.iot.view.feature.ScheduleListActivity;
import com.tplink.iot.view.feature.TimerActivity;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.widget.BulbPresetsView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;
import com.tplink.libbaseui.base.widget.lightstrip.LightStripDetailBgLayout;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;

/* JADX INFO: compiled from: DimmerPlugDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 O2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\u00020\u0006:\u0001PB\u0007¢\u0006\u0004\bM\u0010NJ\b\u0010\b\u001a\u00020\u0007H\u0002J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\b\u0010\f\u001a\u00020\u0007H\u0002J\b\u0010\r\u001a\u00020\u0007H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0007H\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0002J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0015\u001a\u00020\u0007H\u0002J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0007H\u0016J\b\u0010\u001b\u001a\u00020\u0007H\u0014J\u0012\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0011H\u0016J\u0018\u0010#\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u0011H\u0016J\u0010\u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0017H\u0016J\b\u0010%\u001a\u00020\u0017H\u0016J\b\u0010&\u001a\u00020\u0017H\u0016J\b\u0010(\u001a\u00020'H\u0016J\b\u0010)\u001a\u00020'H\u0016J\u0010\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0016J\b\u0010.\u001a\u00020\u0017H\u0016J\u0010\u00101\u001a\n\u0012\u0006\b\u0001\u0012\u0002000/H\u0016R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001b\u0010?\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00108\u001a\u0004\bB\u0010CR\u001b\u0010H\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u00108\u001a\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006Q"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/view/DimmerPlugDetailActivity;", "Lcom/tplink/iot/devicecommon/view/IoTDetailBaseActivity;", "Lcom/tplink/iot/databinding/LayoutDimmerPlugDetailContentExtBinding;", "Lcom/tplink/iot/databinding/LayoutDimmerPlugDetailBottomExtBinding;", "Lcom/tplink/iot/devices/dimmerplug/viewmodel/DimmerPlugDetailViewModel;", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$e;", "Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerLayout$a;", "Lpf0/j;", "ii", "", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$c;", "di", "ui", "ni", "oi", "mi", "ki", "", "isDeviceOn", "si", "ti", "ri", "initView", "", "identifier", "r7", "subscribeToViewModel", "onResume", "Landroid/view/View;", "v", "onClick", "isChecked", "Z", DefaultStatesBean.KEY_BRIGHTNESS, "isUp", "i0", "j1", "nh", "lh", "", "ph", "qh", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lcom/tplink/iot/view/feedback/EnumFeedbackCategory;", "rh", "mh", "Ljava/lang/Class;", "Landroidx/appcompat/app/AppCompatActivity;", "oh", "Lcom/tplink/libtapoiotnetwork/bean/plug/IoTPlugDevice;", "p", "Lcom/tplink/libtapoiotnetwork/bean/plug/IoTPlugDevice;", "ioTPlugDevice", "Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripDetailBgLayout;", "q", "Lpf0/f;", "ei", "()Lcom/tplink/libbaseui/base/widget/lightstrip/LightStripDetailBgLayout;", "mBackground", "r", "gi", "()I", "mColorBlack", "Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerLayout;", "s", "fi", "()Lcom/tplink/iot/devices/wifiswitch/widget/BrightnessControllerLayout;", "mBrightnessController", "Lcom/tplink/iot/devicecommon/view/DeviceLocationCheckFragment;", "hi", "()Lcom/tplink/iot/devicecommon/view/DeviceLocationCheckFragment;", "mLocationCheckFragment", "", "w", "J", "mLastSwitchTimeInMillis", "<init>", "()V", "y", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DimmerPlugDetailActivity extends IoTDetailBaseActivity<LayoutDimmerPlugDetailContentExtBinding, LayoutDimmerPlugDetailBottomExtBinding, DimmerPlugDetailViewModel> implements MultiFeaturesGridView.e, BrightnessControllerLayout.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private IoTPlugDevice ioTPlugDevice;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mBackground;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mColorBlack;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mBrightnessController;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mLocationCheckFragment;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private long mLastSwitchTimeInMillis;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f39807x = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DimmerPlugDetailActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/devices/dimmerplug/view/DimmerPlugDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "", "FEATURE_AWAY_MODE", "I", "FEATURE_SCHEDULE", "FEATURE_TIMER", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) DimmerPlugDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public DimmerPlugDetailActivity() {
        super(DimmerPlugDetailViewModel.class);
        this.mBackground = kotlin.b.b(new yf0.a<LightStripDetailBgLayout>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDetailActivity$mBackground$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LightStripDetailBgLayout invoke() {
                return new LightStripDetailBgLayout(this.this$0, null, 0, 6, null);
            }
        });
        this.mColorBlack = kotlin.b.a(LazyThreadSafetyMode.NONE, new yf0.a<Integer>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDetailActivity$mColorBlack$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Integer invoke() {
                return Integer.valueOf(this.this$0.getResources().getColor(R.color.common_iot_dark_black));
            }
        });
        this.mBrightnessController = kotlin.b.b(new yf0.a<BrightnessControllerLayout>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDetailActivity$mBrightnessController$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final BrightnessControllerLayout invoke() {
                return DimmerPlugDetailActivity.ai(this.this$0).f37095a;
            }
        });
        this.mLocationCheckFragment = kotlin.b.b(new yf0.a<DeviceLocationCheckFragment>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDetailActivity$mLocationCheckFragment$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final DeviceLocationCheckFragment invoke() {
                return DeviceLocationCheckFragment.INSTANCE.a(new a());
            }

            /* JADX INFO: compiled from: DimmerPlugDetailActivity.kt */
            @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/devices/dimmerplug/view/DimmerPlugDetailActivity$mLocationCheckFragment$2$a", "Lcom/tplink/iot/devicecommon/view/DeviceLocationCheckFragment$b;", "Lpf0/j;", "C1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a implements DeviceLocationCheckFragment.b {
                a() {
                }

                @Override // com.tplink.iot.devicecommon.view.DeviceLocationCheckFragment.b
                public void C1() {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ LayoutDimmerPlugDetailBottomExtBinding Zh(DimmerPlugDetailActivity dimmerPlugDetailActivity) {
        return dimmerPlugDetailActivity.wh();
    }

    public static final /* synthetic */ LayoutDimmerPlugDetailContentExtBinding ai(DimmerPlugDetailActivity dimmerPlugDetailActivity) {
        return dimmerPlugDetailActivity.xh();
    }

    private final List<MultiFeaturesGridView.FeatureData> di() {
        return kotlin.collections.r.n(new MultiFeaturesGridView.FeatureData(R.mipmap.plug_ic_schedule, R.string.plug_schedule, 0, null, 8, null), new MultiFeaturesGridView.FeatureData(R.mipmap.plug_ic_away, R.string.plug_mode_away, 1, null, 8, null), new MultiFeaturesGridView.FeatureData(R.mipmap.plug_ic_timer, R.string.plug_timer, 2, null, 8, null));
    }

    private final LightStripDetailBgLayout ei() {
        return (LightStripDetailBgLayout) this.mBackground.getValue();
    }

    private final BrightnessControllerLayout fi() {
        return (BrightnessControllerLayout) this.mBrightnessController.getValue();
    }

    private final int gi() {
        return ((Number) this.mColorBlack.getValue()).intValue();
    }

    private final DeviceLocationCheckFragment hi() {
        return (DeviceLocationCheckFragment) this.mLocationCheckFragment.getValue();
    }

    private final void ii() {
        List<MultiFeaturesGridView.FeatureData> listDi = di();
        int i11 = listDi.size() != 4 ? 3 : 4;
        MultiFeaturesGridView multiFeaturesGridView = wh().f37086a;
        multiFeaturesGridView.f(i11);
        multiFeaturesGridView.setFeatureData(listDi);
        multiFeaturesGridView.setOnFeatureItemClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ji(DimmerPlugDetailActivity this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.i0(i11, false);
        uo.i.I(this$0.getMDeviceIdMD5(), i11);
    }

    private final void ki() {
        uh().f25730b.f37072a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.dimmerplug.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DimmerPlugDetailActivity.li(this.f39863a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void li(DimmerPlugDetailActivity this$0, View view) {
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
        overheatProtectionHelpFragmentTc.Pc(str2).Rc(2).show(this$0.getSupportFragmentManager(), (String) null);
    }

    private final void mi() {
        LayoutDeviceOverheatTipsBinding layoutDeviceOverheatTipsBinding = uh().f25730b;
        layoutDeviceOverheatTipsBinding.f37072a.setVisibility(0);
        layoutDeviceOverheatTipsBinding.f37072a.setCardBackgroundColor(ContextCompat.getColor(this, R.color.local_only_tip_bg));
        layoutDeviceOverheatTipsBinding.f37074c.setVisibility(8);
        layoutDeviceOverheatTipsBinding.f37075d.setText(R.string.overheat_detail_cool_down);
        layoutDeviceOverheatTipsBinding.f37075d.setTextColor(ContextCompat.getColor(this, R.color.text_cool_down));
        layoutDeviceOverheatTipsBinding.f37073b.setImageResource(R.drawable.more_local_only);
        ki();
    }

    private final void ni() {
        View root = uh().f25730b.getRoot();
        kotlin.jvm.internal.j.g(root, "mBinding.cardDeviceOverheat.root");
        IoTPlugDevice ioTPlugDevice = this.ioTPlugDevice;
        String overheatStatus = ioTPlugDevice != null ? ioTPlugDevice.getOverheatStatus() : null;
        if (kotlin.jvm.internal.j.c(overheatStatus, EnumOverheatStatus.OVERHEATED.getValue())) {
            oi();
        } else if (kotlin.jvm.internal.j.c(overheatStatus, EnumOverheatStatus.COOL_DOWN.getValue())) {
            mi();
        } else {
            root.setVisibility(8);
        }
    }

    private final void oi() {
        LayoutDeviceOverheatTipsBinding layoutDeviceOverheatTipsBinding = uh().f25730b;
        layoutDeviceOverheatTipsBinding.f37072a.setVisibility(0);
        layoutDeviceOverheatTipsBinding.f37072a.setCardBackgroundColor(ContextCompat.getColor(this, R.color.overheat_warning_bg));
        layoutDeviceOverheatTipsBinding.f37074c.setVisibility(0);
        layoutDeviceOverheatTipsBinding.f37075d.setText(R.string.overheat_detail_warning);
        layoutDeviceOverheatTipsBinding.f37075d.setTextColor(ContextCompat.getColor(this, R.color.common_iot_red));
        ki();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ri() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mLastSwitchTimeInMillis < 500) {
            return;
        }
        this.mLastSwitchTimeInMillis = jCurrentTimeMillis;
        boolean z11 = !yh().getIsSwitchOn().get();
        com.tplink.libbaseui.base.utils.h0.a(this, 200L);
        if (z11) {
            com.tplink.libbaseui.base.utils.k.a(this, uh().f25741r, R.drawable.bg_detail_off, R.mipmap.wifi_switch_detail_bg_on, 800);
            xh().f37097c.c();
        } else {
            uh().f25741r.setBackgroundResource(R.drawable.bg_detail_off);
            xh().f37097c.d();
        }
        yh().Z0(z11);
        uo.i.b0(getMDeviceIdMD5(), z11);
    }

    private final void si(boolean z11) {
        if (yh().getIsSupportBrightness().get()) {
            if (!z11) {
                ei().setStatusAndBrightness(false, 0);
                fi().setStatusAndBrightness(z11, 0);
                xh().f37096b.setVisibility(4);
                return;
            } else {
                IoTPlugDevice ioTPlugDevice = this.ioTPlugDevice;
                int brightness = ioTPlugDevice != null ? ioTPlugDevice.getBrightness() : 100;
                ei().setStatusAndBrightness(true, brightness);
                fi().setStatusAndBrightness(z11, brightness);
                xh().f37096b.setVisibility(0);
                return;
            }
        }
        if (z11) {
            uh().f25741r.setBackground(ContextCompat.getDrawable(this, R.mipmap.plug_detail_bg_on));
            LayoutDimmerPlugDetailContentExtBinding layoutDimmerPlugDetailContentExtBindingXh = xh();
            layoutDimmerPlugDetailContentExtBindingXh.f37098d.setImageResource(R.mipmap.iot_switch_material_on);
            layoutDimmerPlugDetailContentExtBindingXh.f37097c.c();
            int iGi = gi();
            layoutDimmerPlugDetailContentExtBindingXh.f37103k.setTextColor(iGi);
            layoutDimmerPlugDetailContentExtBindingXh.f37104o.setTextColor(iGi);
            return;
        }
        uh().f25741r.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_detail_off));
        LayoutDimmerPlugDetailContentExtBinding layoutDimmerPlugDetailContentExtBindingXh2 = xh();
        layoutDimmerPlugDetailContentExtBindingXh2.f37098d.setImageResource(R.mipmap.iot_switch_material_off);
        layoutDimmerPlugDetailContentExtBindingXh2.f37097c.d();
        int iGi2 = gi();
        layoutDimmerPlugDetailContentExtBindingXh2.f37103k.setTextColor(iGi2);
        layoutDimmerPlugDetailContentExtBindingXh2.f37104o.setTextColor(iGi2);
    }

    private final void ti(boolean z11) {
        if (z11) {
            int iGi = gi();
            ActivityBaseIotDeviceDetailBinding activityBaseIotDeviceDetailBindingUh = uh();
            activityBaseIotDeviceDetailBindingUh.f25740q.setImageResource(2131233293);
            activityBaseIotDeviceDetailBindingUh.f25743v.setImageResource(R.mipmap.ic_setting_black);
            activityBaseIotDeviceDetailBindingUh.B.setTextColor(iGi);
            activityBaseIotDeviceDetailBindingUh.f25747z.setTextColor(iGi);
            activityBaseIotDeviceDetailBindingUh.f25747z.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.mipmap.ic_location_black, null), (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        if (yh().getIsSupportBrightness().get()) {
            int color = getResources().getColor(R.color.white);
            ActivityBaseIotDeviceDetailBinding activityBaseIotDeviceDetailBindingUh2 = uh();
            activityBaseIotDeviceDetailBindingUh2.f25740q.setImageResource(2131234076);
            activityBaseIotDeviceDetailBindingUh2.f25743v.setImageResource(R.mipmap.ic_setting_white);
            activityBaseIotDeviceDetailBindingUh2.B.setTextColor(color);
            activityBaseIotDeviceDetailBindingUh2.f25747z.setTextColor(color);
            activityBaseIotDeviceDetailBindingUh2.f25747z.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.mipmap.ic_location_gray, null), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ui() {
        ni();
        IoTPlugDevice ioTPlugDevice = this.ioTPlugDevice;
        boolean zIsDeviceOn = ioTPlugDevice != null ? ioTPlugDevice.isDeviceOn() : false;
        yh().getIsSwitchOn().set(zIsDeviceOn);
        ImageView imageView = uh().f25741r;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivBg");
        imageView.setVisibility(zIsDeviceOn ? 0 : 8);
        ti(zIsDeviceOn);
        si(zIsDeviceOn);
        String mDeviceIdMD5 = getMDeviceIdMD5();
        IoTPlugDevice ioTPlugDevice2 = this.ioTPlugDevice;
        if (nq.a.b(mDeviceIdMD5, ioTPlugDevice2 != null ? ioTPlugDevice2.getModel() : null)) {
            IoTPlugDevice ioTPlugDevice3 = this.ioTPlugDevice;
            FunctionGuideDialog.cd(ioTPlugDevice3 != null ? ioTPlugDevice3.getModel() : null, getMDeviceIdMD5(), null).show(getSupportFragmentManager(), FunctionGuideDialog.f39418v);
            g80.s.f76482a.b(getMDeviceIdMD5(), false);
        }
    }

    @Override // com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerLayout.a
    public void Z(boolean z11) {
        yh().Z0(z11);
        uo.i.b0(getMDeviceIdMD5(), z11);
    }

    @Override // com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerLayout.a
    public void i0(int i11, boolean z11) {
        yh().Y0(i11);
        if (z11) {
            uo.i.U(getMDeviceIdMD5(), i11);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void initView() {
        super.initView();
        NextEventFeature.INSTANCE.a(this, wh().f37087b).l(yh().getNextEventFeatureHelper());
        if (yh().getIsSupportBrightness().get()) {
            uh().f25741r.setBackground(ContextCompat.getDrawable(this, R.mipmap.wifi_switch_detail_bg_on));
            ImageView imageView = uh().f25741r;
            kotlin.jvm.internal.j.g(imageView, "mBinding.ivBg");
            imageView.setVisibility(8);
            uh().f25736i.addView(ei(), 0, new ViewGroup.LayoutParams(-1, -1));
            LightStripDetailBgLayout lightStripDetailBgLayoutEi = ei();
            BulbPresetsView bulbPresetsView = xh().f37096b;
            kotlin.jvm.internal.j.g(bulbPresetsView, "mContentExtBinding.brightnessPresetView");
            lightStripDetailBgLayoutEi.b(bulbPresetsView);
            xh().f37096b.setOnPresetItemCheckListener(new BulbPresetsView.c() { // from class: com.tplink.iot.devices.dimmerplug.view.g
                @Override // com.tplink.libbaseui.base.widget.BulbPresetsView.c
                public final void a(int i11) {
                    DimmerPlugDetailActivity.ji(this.f39862a, i11);
                }
            });
            fi().setControllerStateListener(this);
        } else {
            uh().f25741r.setBackground(ContextCompat.getDrawable(this, R.mipmap.plug_detail_bg_on));
            ImageView imageView2 = uh().f25741r;
            kotlin.jvm.internal.j.g(imageView2, "mBinding.ivBg");
            imageView2.setVisibility(0);
            xh().f37097c.setIsAutoStop(true);
            new kz.b(0.0f, 0L, null, 7, null).b(xh().f37098d);
        }
        ii();
        hi().pd(this);
    }

    @Override // com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerLayout.a
    public void j1(int i11) {
        ei().setStatusAndBrightness(true, i11);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int lh() {
        return R.layout.layout_dimmer_plug_detail_bottom_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int mh() {
        return wh().f37086a.getFirstRowHeight();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int nh() {
        return R.layout.layout_dimmer_plug_detail_content_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public Class<? extends AppCompatActivity> oh() {
        return DimmerPlugSettingsActivity.class;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z11 = true;
        if ((numValueOf == null || numValueOf.intValue() != R.id.iv_switch) && (numValueOf == null || numValueOf.intValue() != R.id.ll_tap_on)) {
            z11 = false;
        }
        if (z11) {
            ri();
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        yh().R0();
        if (yh().getIsSupportBrightness().get()) {
            yh().N0();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String ph() {
        String string = getString(R.string.switch_param);
        kotlin.jvm.internal.j.g(string, "getString(R.string.switch_param)");
        return string;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String qh() {
        String string = getString(R.string.iot_switches);
        kotlin.jvm.internal.j.g(string, "getString(R.string.iot_switches)");
        return string;
    }

    @Override // com.tplink.iot.widget.viewgroup.MultiFeaturesGridView.e
    public void r7(int i11) {
        if (i11 == 0) {
            ScheduleListActivity.nh(this, getMDeviceIdMD5(), true);
        } else if (i11 == 1) {
            gotoActivityByDeviceIdMD5(AwayModeActivity.class, getMDeviceIdMD5());
        } else {
            if (i11 != 2) {
                return;
            }
            gotoActivityByDeviceIdMD5(TimerActivity.class, getMDeviceIdMD5());
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public EnumFeedbackCategory rh(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        return EnumFeedbackCategory.SWITCH;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<IoTPlugDevice> liveDataP0 = yh().P0();
        final yf0.l<IoTPlugDevice, pf0.j> lVar = new yf0.l<IoTPlugDevice, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDetailActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTPlugDevice ioTPlugDevice) {
                invoke2(ioTPlugDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTPlugDevice ioTPlugDevice) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("IoTWiFiSwitchDevice WifiSwitchBriefInfo: ");
                sb2.append(ioTPlugDevice != null ? g80.l.e(ioTPlugDevice) : null);
                qb0.a.q("LightStrip", sb2.toString());
                DimmerPlugDetailActivity.this.ioTPlugDevice = ioTPlugDevice;
                DimmerPlugDetailActivity.this.ui();
            }
        };
        liveDataP0.observe(this, new Observer() { // from class: com.tplink.iot.devices.dimmerplug.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DimmerPlugDetailActivity.pi(lVar, obj);
            }
        });
        LiveData<ThingUsage> liveDataS0 = yh().S0();
        final yf0.l<ThingUsage, pf0.j> lVar2 = new yf0.l<ThingUsage, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDetailActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingUsage thingUsage) {
                invoke2(thingUsage);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingUsage thingUsage) {
                if (thingUsage != null) {
                    ThingUsageView thingUsageView = DimmerPlugDetailActivity.Zh(DimmerPlugDetailActivity.this).f37088c;
                    kotlin.jvm.internal.j.g(thingUsageView, "mBottomExtBinding.thingUsageView");
                    thingUsageView.o(thingUsage);
                }
            }
        };
        liveDataS0.observe(this, new Observer() { // from class: com.tplink.iot.devices.dimmerplug.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DimmerPlugDetailActivity.qi(lVar2, obj);
            }
        });
        LiveData<List<Integer>> liveDataO0 = yh().O0();
        final yf0.l<List<? extends Integer>, pf0.j> lVar3 = new yf0.l<List<? extends Integer>, pf0.j>() { // from class: com.tplink.iot.devices.dimmerplug.view.DimmerPlugDetailActivity.subscribeToViewModel.3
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
                DimmerPlugDetailActivity.ai(DimmerPlugDetailActivity.this).f37096b.setPresets(list);
            }
        };
        liveDataO0.observe(this, new Observer() { // from class: com.tplink.iot.devices.dimmerplug.view.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DimmerPlugDetailActivity.Qh(lVar3, obj);
            }
        });
    }
}
