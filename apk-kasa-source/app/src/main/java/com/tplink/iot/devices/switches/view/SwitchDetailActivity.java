package com.tplink.iot.devices.switches.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.databinding.LayoutSwitchDetailBottomExtBinding;
import com.tplink.iot.databinding.LayoutSwitchDetailContentExtBinding;
import com.tplink.iot.devicecommon.feature.LoseControlDialogController;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicecommon.feature.NextEventFeature;
import com.tplink.iot.devicecommon.view.IoTDetailBaseActivity;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature;
import com.tplink.iot.devicefeature.firmware.errorstatus.RestartGuideCheckFragment;
import com.tplink.iot.devices.switches.viewmodel.SwitchDetailViewModel;
import com.tplink.iot.view.feature.AwayModeActivity;
import com.tplink.iot.view.feature.ScheduleListActivity;
import com.tplink.iot.view.feature.TimerActivity;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.widget.LowBatteryView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import hq.LowBatteryStatus;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SwitchDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ;2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001<B\u0007¢\u0006\u0004\b9\u0010:J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0003J\b\u0010\u000b\u001a\u00020\u0007H\u0002J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0002J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0014J\b\u0010\u0015\u001a\u00020\u0007H\u0014J\b\u0010\u0016\u001a\u00020\u0007H\u0014J\u0012\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\b\u0010\u001b\u001a\u00020\u0005H\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\b\u0010\u001e\u001a\u00020\u001cH\u0016J\u0010\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016J\b\u0010#\u001a\u00020\u0005H\u0016J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0016R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00107¨\u0006="}, d2 = {"Lcom/tplink/iot/devices/switches/view/SwitchDetailActivity;", "Lcom/tplink/iot/devicecommon/view/IoTDetailBaseActivity;", "Lcom/tplink/iot/databinding/LayoutSwitchDetailContentExtBinding;", "Lcom/tplink/iot/databinding/LayoutSwitchDetailBottomExtBinding;", "Lcom/tplink/iot/devices/switches/viewmodel/SwitchDetailViewModel;", "", "count", "Lpf0/j;", "ki", "pi", "ji", "qi", "", "isLowBattery", "isOn", "ii", "mi", "initView", "subscribeToViewModel", "loadData", "onResume", "onPause", "onDestroy", "Landroid/view/View;", "v", "onClick", "nh", "lh", "", "ph", "qh", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lcom/tplink/iot/view/feedback/EnumFeedbackCategory;", "rh", "mh", "Ljava/lang/Class;", "Lcom/tplink/iot/devices/switches/view/SwitchSettingsActivity;", "oh", "", "p", "J", "mLastSwitchTimeInMillis", "Lcom/tplink/iot/devicecommon/feature/LoseControlDialogController;", "q", "Lcom/tplink/iot/devicecommon/feature/LoseControlDialogController;", "mLoseControlDialogController", "r", "Z", "mIsSkipFirstLoseControl", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "s", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "mLowBatteryFeature", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "mFirmwareErrorStatusFeature", "<init>", "()V", "x", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchDetailActivity extends IoTDetailBaseActivity<LayoutSwitchDetailContentExtBinding, LayoutSwitchDetailBottomExtBinding, SwitchDetailViewModel> {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long mLastSwitchTimeInMillis;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final LoseControlDialogController mLoseControlDialogController;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean mIsSkipFirstLoseControl;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private LowBatteryFeature mLowBatteryFeature;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private FirmwareErrorStatusFeature mFirmwareErrorStatusFeature;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f41159w = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.switches.view.SwitchDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devices/switches/view/SwitchDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) SwitchDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public SwitchDetailActivity() {
        super(SwitchDetailViewModel.class);
        this.mLoseControlDialogController = new LoseControlDialogController();
        this.mIsSkipFirstLoseControl = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ LayoutSwitchDetailBottomExtBinding bi(SwitchDetailActivity switchDetailActivity) {
        return switchDetailActivity.wh();
    }

    public static final /* synthetic */ LayoutSwitchDetailContentExtBinding ci(SwitchDetailActivity switchDetailActivity) {
        return switchDetailActivity.xh();
    }

    public static final /* synthetic */ SwitchDetailViewModel fi(SwitchDetailActivity switchDetailActivity) {
        return switchDetailActivity.yh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ii(boolean z11, boolean z12) {
        if (z12) {
            if (z11) {
                xh().f38163d.setBackgroundResource(R.drawable.shape_switch_low_battery_bg);
                xh().f38162c.setImageResource(R.mipmap.switch_on_low_battery);
                return;
            } else {
                xh().f38163d.setBackgroundColor(0);
                xh().f38162c.setImageResource(R.mipmap.iot_switch_material_on);
                return;
            }
        }
        if (z11) {
            xh().f38163d.setBackgroundResource(R.drawable.shape_switch_low_battery_bg);
            xh().f38162c.setImageResource(R.mipmap.switch_warning);
        } else {
            xh().f38163d.setBackgroundColor(0);
            xh().f38162c.setImageResource(R.mipmap.iot_switch_material_off);
        }
    }

    @DrawableRes
    private final int ji() {
        FirmwareErrorStatusFeature firmwareErrorStatusFeature = this.mFirmwareErrorStatusFeature;
        boolean z11 = false;
        if (firmwareErrorStatusFeature != null && firmwareErrorStatusFeature.i()) {
            z11 = true;
        }
        return z11 ? R.mipmap.detail_warning_bg : R.mipmap.plug_detail_bg_on;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ki(int i11) {
        if (this.mIsSkipFirstLoseControl) {
            this.mIsSkipFirstLoseControl = false;
        } else if (i11 >= 3) {
            this.mLoseControlDialogController.h(this, getMBaseALIoTDevice(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.switches.view.SwitchDetailActivity$handleOnOffFailCount$1
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.gotoMainActivity();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void li(SwitchDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mi();
    }

    private final void mi() {
        pr.a aVar = pr.a.f86751a;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        aVar.i(supportFragmentManager, getMBaseALIoTDevice());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ni(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void pi() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mLastSwitchTimeInMillis < 500) {
            return;
        }
        this.mLastSwitchTimeInMillis = jCurrentTimeMillis;
        boolean z11 = !yh().getIsSwitchOn().get();
        h0.a(this, 200L);
        if (z11) {
            com.tplink.libbaseui.base.utils.k.a(this, uh().f25741r, R.drawable.bg_detail_off, ji(), 800);
            xh().f38160a.c();
        } else {
            uh().f25741r.setBackgroundResource(R.drawable.bg_detail_off);
            xh().f38160a.d();
        }
        yh().Y0(z11);
        uo.i.H(getMDeviceIdMD5(), z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qi() {
        boolean z11 = yh().getIsSwitchOn().get();
        LowBatteryFeature lowBatteryFeature = this.mLowBatteryFeature;
        if (lowBatteryFeature == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeature = null;
        }
        boolean zN = lowBatteryFeature.n();
        if (z11) {
            uh().f25741r.setBackgroundResource(ji());
        } else {
            xh().f38160a.d();
            uh().f25741r.setBackgroundResource(R.drawable.bg_detail_off);
        }
        ii(zN, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void initView() {
        super.initView();
        uh().f25741r.setBackgroundResource(R.drawable.bg_detail_off);
        xh().f38160a.setIsAutoStop(true);
        NextEventFeature.INSTANCE.a(this, wh().f38149f).l(yh().getNextEventFeatureHelper());
        this.mLowBatteryFeature = LowBatteryFeature.INSTANCE.a(this, getMDeviceIdMD5(), yh().getLowBatteryFeatureHelper());
        new kz.b(0.0f, 0L, null, 7, null).b(xh().f38162c);
        xh().f38165f.setCallback(new LowBatteryView.a() { // from class: com.tplink.iot.devices.switches.view.a
            @Override // com.tplink.iot.widget.LowBatteryView.a
            public final void a() {
                SwitchDetailActivity.li(this.f41183a);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int lh() {
        return R.layout.layout_switch_detail_bottom_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void loadData() {
        yh().b1(false);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int mh() {
        return wh().f38147d.getMeasuredHeight() + wh().f38148e.getMeasuredHeight();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int nh() {
        return R.layout.layout_switch_detail_content_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public Class<SwitchSettingsActivity> oh() {
        return SwitchSettingsActivity.class;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z11 = false;
        if ((numValueOf != null && numValueOf.intValue() == R.id.iv_schedule) || (numValueOf != null && numValueOf.intValue() == R.id.tv_schedule)) {
            ScheduleListActivity.nh(this, getMDeviceIdMD5(), false);
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.iv_away) || (numValueOf != null && numValueOf.intValue() == R.id.tv_away)) {
            gotoActivityByDeviceIdMD5(AwayModeActivity.class, getMDeviceIdMD5());
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.iv_timer) || (numValueOf != null && numValueOf.intValue() == R.id.tv_timer)) {
            gotoActivityByDeviceIdMD5(TimerActivity.class, getMDeviceIdMD5());
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == R.id.iv_switch) || (numValueOf != null && numValueOf.intValue() == R.id.ll_tap_on)) {
            z11 = true;
        }
        if (z11) {
            pi();
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        yh().b1(true);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        xh().f38160a.d();
        super.onPause();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        yh().P0();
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

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public EnumFeedbackCategory rh(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        return EnumFeedbackCategory.SWITCH;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<IoTSubDevice> liveDataN0 = yh().N0();
        final yf0.l<IoTSubDevice, pf0.j> lVar = new yf0.l<IoTSubDevice, pf0.j>() { // from class: com.tplink.iot.devices.switches.view.SwitchDetailActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTSubDevice ioTSubDevice) {
                invoke2(ioTSubDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTSubDevice ioTSubDevice) {
                if (ioTSubDevice != null) {
                    SwitchDetailActivity switchDetailActivity = SwitchDetailActivity.this;
                    SwitchDetailActivity.fi(switchDetailActivity).getIsSwitchOn().set(ioTSubDevice.isDeviceOn());
                    switchDetailActivity.qi();
                    SwitchDetailActivity.ci(switchDetailActivity).f38165f.setLowBatteryModeByDeviceModel(ioTSubDevice.getModel());
                }
            }
        };
        liveDataN0.observe(this, new Observer() { // from class: com.tplink.iot.devices.switches.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchDetailActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        LiveData<ThingUsage> liveDataQ0 = yh().Q0();
        final yf0.l<ThingUsage, pf0.j> lVar2 = new yf0.l<ThingUsage, pf0.j>() { // from class: com.tplink.iot.devices.switches.view.SwitchDetailActivity.subscribeToViewModel.2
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
                    SwitchDetailActivity.bi(SwitchDetailActivity.this).f38150g.o(thingUsage);
                }
            }
        };
        liveDataQ0.observe(this, new Observer() { // from class: com.tplink.iot.devices.switches.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchDetailActivity.ni(lVar2, obj);
            }
        });
        LiveData<Integer> liveDataW0 = yh().W0();
        final yf0.l<Integer, pf0.j> lVar3 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.devices.switches.view.SwitchDetailActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                if (num != null) {
                    SwitchDetailActivity.this.ki(num.intValue());
                }
            }
        };
        liveDataW0.observe(this, new Observer() { // from class: com.tplink.iot.devices.switches.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchDetailActivity.oi(lVar3, obj);
            }
        });
        LowBatteryFeature lowBatteryFeature = this.mLowBatteryFeature;
        if (lowBatteryFeature == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeature = null;
        }
        LiveData<LowBatteryStatus> liveDataK = lowBatteryFeature.k();
        final yf0.l<LowBatteryStatus, pf0.j> lVar4 = new yf0.l<LowBatteryStatus, pf0.j>() { // from class: com.tplink.iot.devices.switches.view.SwitchDetailActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LowBatteryStatus lowBatteryStatus) {
                invoke2(lowBatteryStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LowBatteryStatus lowBatteryStatus) {
                if (lowBatteryStatus != null) {
                    SwitchDetailActivity.ci(SwitchDetailActivity.this).f38165f.e(lowBatteryStatus);
                }
                SwitchDetailActivity.this.ii(lowBatteryStatus != null ? lowBatteryStatus.a() : false, SwitchDetailActivity.fi(SwitchDetailActivity.this).getIsSwitchOn().get());
            }
        };
        liveDataK.observe(this, new Observer() { // from class: com.tplink.iot.devices.switches.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchDetailActivity.Qh(lVar4, obj);
            }
        });
        if (yh().getIsUserRoleTypeDevice()) {
            return;
        }
        this.mFirmwareErrorStatusFeature = FirmwareErrorStatusFeature.INSTANCE.a(this, xh().f38161b, yh().getFirmwareErrorStatusFeatureHelper(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.switches.view.SwitchDetailActivity.subscribeToViewModel.5
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RestartGuideCheckFragment.Companion companion = RestartGuideCheckFragment.INSTANCE;
                String mDeviceIdMD5 = SwitchDetailActivity.this.getMDeviceIdMD5();
                BaseALIoTDevice baseALIoTDeviceTh = SwitchDetailActivity.this.getMBaseALIoTDevice();
                String deviceModel = baseALIoTDeviceTh != null ? baseALIoTDeviceTh.getDeviceModel() : null;
                if (deviceModel == null) {
                    deviceModel = "";
                }
                RestartGuideCheckFragment restartGuideCheckFragmentA = companion.a(mDeviceIdMD5, deviceModel);
                final SwitchDetailActivity switchDetailActivity = SwitchDetailActivity.this;
                restartGuideCheckFragmentA.td(new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.switches.view.SwitchDetailActivity$subscribeToViewModel$5$1$1
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        FirmwareErrorStatusFeature firmwareErrorStatusFeature = switchDetailActivity.mFirmwareErrorStatusFeature;
                        if (firmwareErrorStatusFeature != null) {
                            firmwareErrorStatusFeature.b();
                        }
                    }
                });
                FragmentManager supportFragmentManager = switchDetailActivity.getSupportFragmentManager();
                kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
                restartGuideCheckFragmentA.showSingle(supportFragmentManager);
            }
        });
    }
}
