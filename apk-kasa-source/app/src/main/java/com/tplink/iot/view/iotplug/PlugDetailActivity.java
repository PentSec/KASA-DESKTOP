package com.tplink.iot.view.iotplug;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.cloud.bean.thing.common.ThingUsageDetail;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.iot.view.deviceshare.ShareDeviceUserListActivity;
import com.tplink.iot.view.feature.AwayModeActivity;
import com.tplink.iot.view.feature.ScheduleListActivity;
import com.tplink.iot.view.feature.TimerActivity;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.view.feedback.HelpAndFeedbackActivity;
import com.tplink.iot.view.iotplug.energymonitor.EnergyPowerMonitoringActivity;
import com.tplink.iot.view.iotplug.energymonitor.PlugElectricityStatisticActivity;
import com.tplink.iot.view.iotplug.energymonitor.PlugPowerStatisticActivity;
import com.tplink.iot.view.iotplug.settings.PlugSettingsActivity;
import com.tplink.iot.viewmodel.iotplug.PlugDetailViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.plug.EnergyMonitoringViewV2;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout;
import com.tplink.libbaseui.base.widget.CountdownRingView;
import com.tplink.libbaseui.base.widget.DiffuseView;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;
import com.tplink.libbaseui.base.widget.plug.EnergyMonitoringView;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumPowerProtectionStatus;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.CurrentPowerResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyUsageResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PlugNextEvent;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.yinglan.scrolllayout.ScrollLayout;
import java.util.Formatter;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class PlugDetailActivity extends BaseActivity implements View.OnClickListener, AutoOffCountdownLayout.a, CountdownRingView.a {
    private CardView A;
    private EnergyMonitoringView B;
    private EnergyMonitoringViewV2 H;
    private CountdownRingView I;
    private AutoOffCountdownLayout L;
    private LinearLayout M;
    private FrameLayout P;
    private boolean Q;
    private PlugDetailViewModel X;
    private String Y;
    private BaseALIoTDevice Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DiffuseView f51120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScrollLayout f51121b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private EnergyUsageResult f51122b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f51123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f51124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f51125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f51126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f51127g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f51128i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private TPSwitchCompat f51129i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f51130k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ThingUsageView f51131o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f51132p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ThingUsage f51133p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ImageView f51135q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f51136r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ThingNextEventView f51137s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f51138v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f51139w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CardView f51140x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CardView f51141y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CardView f51142z;
    private boolean W = false;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private long f51134p1 = 0;

    class a implements Observer<p20.a<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            if (aVar == null) {
                PlugDetailActivity.this.H.n(null);
            }
        }
    }

    class d implements TPSwitchCompat.a {
        d() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                PlugDetailActivity.this.X.C(z11);
                uo.i.G(PlugDetailActivity.this.Y, z11);
                if (z11) {
                    return;
                }
                PlugDetailActivity.this.Yh();
            }
        }
    }

    class e implements ThingNextEventView.d {
        e() {
        }

        @Override // com.tplink.libbaseui.base.widget.businessview.ThingNextEventView.d
        public void a() {
            PlugDetailActivity.this.X.i0();
        }
    }

    class f implements Observer<IoTPlugDevice> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable IoTPlugDevice ioTPlugDevice) {
            if (ioTPlugDevice != null) {
                ThingUsage thingUsage = new ThingUsage();
                ThingUsageDetail thingUsageDetail = new ThingUsageDetail();
                thingUsageDetail.setToday(ioTPlugDevice.getTimeUsageToday());
                thingUsageDetail.setPast7(ioTPlugDevice.getTimeUsagePast7());
                thingUsageDetail.setPast30(ioTPlugDevice.getTimeUsagePast30());
                thingUsage.setTimeUsage(thingUsageDetail);
                PlugDetailActivity.this.f51125e.setText(q.g(PlugDetailActivity.this, EnumDeviceType.TAPO_PLUG.getDeviceType(), PlugDetailActivity.this.X.Q()));
                if (!PlugDetailActivity.this.X.b0()) {
                    PlugDetailActivity.this.f51131o.o(thingUsage);
                    uo.i.A(PlugDetailActivity.this.Y, thingUsage);
                }
                PlugDetailActivity.this.gi(ioTPlugDevice);
                PlugDetailActivity.this.di();
            }
        }
    }

    class g implements Observer<PlugNextEvent> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable PlugNextEvent plugNextEvent) {
            PlugDetailActivity.this.f51137s.s(plugNextEvent, PlugDetailActivity.this.X.R());
        }
    }

    class h implements Observer<ThingUsage> {
        h() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingUsage thingUsage) {
            PlugDetailActivity.this.f51133p0 = thingUsage;
            if (PlugDetailActivity.this.X.b0()) {
                PlugDetailActivity.this.f51131o.o(PlugDetailActivity.this.f51133p0);
                uo.i.A(PlugDetailActivity.this.Y, thingUsage);
            }
        }
    }

    class i implements Observer<EnergyUsageResult> {
        i() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable EnergyUsageResult energyUsageResult) {
            if (PlugDetailActivity.this.X.d0()) {
                PlugDetailActivity.this.f51122b1 = energyUsageResult;
                if (PlugDetailActivity.this.X.e0()) {
                    PlugDetailActivity.this.H.o(energyUsageResult);
                } else {
                    PlugDetailActivity.this.B.j(energyUsageResult);
                }
            }
        }
    }

    class j implements Observer<BaseALIoTDevice> {
        j() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable BaseALIoTDevice baseALIoTDevice) {
            PlugDetailActivity.this.ci(baseALIoTDevice);
            PlugDetailActivity.this.hi(baseALIoTDevice);
        }
    }

    class k implements Observer<p20.a<Boolean>> {
        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable p20.a<Boolean> aVar) {
            Boolean boolA = aVar != null ? aVar.a() : null;
            if (boolA != null) {
                PlugDetailActivity.this.ei(boolA.booleanValue());
            }
        }
    }

    class l implements Observer<zy.n<CloudConnectStateResult>> {
        l() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<CloudConnectStateResult> nVar) {
            if (nVar == null || nVar.b() != 0) {
                return;
            }
            PlugDetailActivity.this.Vh(nVar.a());
        }
    }

    class m implements Observer<Boolean> {
        m() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (PlugDetailActivity.this.f51136r != null) {
                PlugDetailActivity.this.f51136r.setVisibility((bool == null || !bool.booleanValue()) ? 8 : 0);
            }
        }
    }

    class n implements Observer<CurrentPowerResult> {
        n() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CurrentPowerResult currentPowerResult) {
            PlugDetailActivity.this.H.n(Integer.valueOf(currentPowerResult.getCurrentPower()));
        }
    }

    private String Eh() {
        TCAccountBean tCAccountBeanE;
        return (u10.a.g() == null || u10.a.g().e() == null || (tCAccountBeanE = u10.a.g().e()) == null || tCAccountBeanE.getCloudUserName() == null) ? "" : tCAccountBeanE.getCloudUserName();
    }

    private int Fh() {
        BaseALIoTDevice baseALIoTDevice = this.Z;
        if (baseALIoTDevice == null || baseALIoTDevice.getDeviceManagerInfo() == null || this.Z.getDeviceManagerInfo().getUserInfo() == null || this.Z.getDeviceManagerInfo().getUserInfo().size() <= 1) {
            return 0;
        }
        return this.Z.getDeviceManagerInfo().getUserInfo().size() - 1;
    }

    private void Gh() {
        if (this.Z != null) {
            HelpAndFeedbackActivity.kh(this, com.tplink.libbaseui.base.core.i.a() + getString(R.string.plug_param) + kt.d.a(), getString(R.string.iot_plugs), this.Z.getDeviceType(), this.Z.getDeviceModel(), EnumFeedbackCategory.PLUG);
        }
    }

    private void Hh() {
        this.I.setVisibility(4);
        this.L.setVisibility(8);
        this.M.setVisibility(0);
        this.L.g();
        this.I.p();
    }

    private void Ih() {
        this.f51135q = (ImageView) findViewById(R.id.iv_bg);
        this.f51136r = (ImageView) findViewById(R.id.iv_red_point);
        this.f51121b = (ScrollLayout) findViewById(R.id.scroll_down_layout);
        this.f51140x = (CardView) findViewById(R.id.card_local_only);
        this.f51141y = (CardView) findViewById(R.id.card_user_device);
        this.f51142z = (CardView) findViewById(R.id.cv_power_protection_tip);
        this.A = (CardView) findViewById(R.id.cv_more_info);
        this.f51120a = (DiffuseView) findViewById(R.id.diffuse_view);
        this.f51123c = (ImageView) findViewById(R.id.iv_pull_up_down);
        this.f51124d = findViewById(R.id.ll_rules);
        this.f51125e = (TextView) findViewById(R.id.tv_name);
        this.f51126f = (TextView) findViewById(R.id.tv_location);
        this.P = (FrameLayout) findViewById(R.id.fl_switch);
        this.f51132p = (ImageView) findViewById(R.id.iv_switch);
        this.f51131o = (ThingUsageView) findViewById(R.id.thing_usage_view);
        this.f51127g = (TextView) findViewById(R.id.tv_on_off);
        this.f51128i = (TextView) findViewById(R.id.tv_on_off_remind);
        this.f51129i1 = (TPSwitchCompat) findViewById(R.id.switch_button);
        this.f51137s = (ThingNextEventView) findViewById(R.id.thing_next_event_view);
        this.B = (EnergyMonitoringView) findViewById(R.id.energy_monitoring_view);
        this.H = (EnergyMonitoringViewV2) findViewById(R.id.energy_monitoring_view_v2);
        this.I = (CountdownRingView) findViewById(R.id.countdown_ring_view);
        this.L = (AutoOffCountdownLayout) findViewById(R.id.auto_off_countdown_layout);
        this.f51139w = findViewById(R.id.rl_common_device);
        this.f51138v = findViewById(R.id.item_device_share);
        this.f51130k = (TextView) findViewById(R.id.tv_person);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_tap_on);
        this.M = linearLayout;
        linearLayout.setOnClickListener(this);
        this.f51123c.setOnClickListener(this);
        this.f51142z.setOnClickListener(this);
        findViewById(R.id.iv_back).setOnClickListener(this);
        findViewById(R.id.fl_setting).setOnClickListener(this);
        findViewById(R.id.iv_schedule).setOnClickListener(this);
        findViewById(R.id.iv_away).setOnClickListener(this);
        findViewById(R.id.iv_timer).setOnClickListener(this);
        findViewById(R.id.tv_schedule).setOnClickListener(this);
        findViewById(R.id.tv_timer).setOnClickListener(this);
        findViewById(R.id.tv_away).setOnClickListener(this);
        this.f51132p.setOnClickListener(this);
        findViewById(R.id.item_device_share).setOnClickListener(this);
        findViewById(R.id.item_faq_feedback).setOnClickListener(this);
        findViewById(R.id.card_local_only).setOnClickListener(this);
        this.L.setCallback(this);
        this.I.setCallback(this);
        this.A.setOnClickListener(this);
        di();
        this.B.setOnItemClickListener(new yf0.l() { // from class: rv.e
            @Override // yf0.l
            public final Object invoke(Object obj) {
                return this.f88454a.Nh((Integer) obj);
            }
        });
        this.f51120a.setIsAutoStop(true);
        this.f51121b.setMinOffset(com.tplink.libbaseui.base.utils.e.a(this, 50.0f) + com.tplink.iot.view.quicksetup.base.j.E(this));
        this.f51124d.post(new Runnable() { // from class: rv.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f88455a.Oh();
            }
        });
        this.f51121b.setOnScrollChangedListener(new c());
        this.f51129i1.setOnSwitchCheckedChangeListener(new d());
        this.f51137s.setOnNextEventCallback(new e());
        new kz.b(this.P).b(this.f51132p);
    }

    private boolean Jh() {
        ALIoTDevice aLIoTDeviceB = so.a.b(this.Y);
        return aLIoTDeviceB != null && aLIoTDeviceB.getCloudIoTDevice() == null;
    }

    private boolean Kh() {
        return so.a.j(this.Y) ? Lh() : Jh();
    }

    private boolean Lh() {
        ALIoTDevice aLIoTDeviceB = so.a.b(this.Y);
        return aLIoTDeviceB != null && aLIoTDeviceB.getThingDevice() == null;
    }

    private boolean Mh() {
        BaseALIoTDevice baseALIoTDevice = this.Z;
        return baseALIoTDevice != null && baseALIoTDevice.isUserRoleTypeDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ pf0.j Nh(Integer num) {
        switch (num.intValue()) {
            case R.id.pem_item_electricity_month /* 2131366964 */:
                PlugElectricityStatisticActivity.th(this, this.Y);
                String str = this.Y;
                EnergyUsageResult energyUsageResult = this.f51122b1;
                uo.i.w(str, energyUsageResult != null ? energyUsageResult.getMonthEnergy() : 0);
                break;
            case R.id.pem_item_electricity_today /* 2131366965 */:
                PlugElectricityStatisticActivity.th(this, this.Y);
                String str2 = this.Y;
                EnergyUsageResult energyUsageResult2 = this.f51122b1;
                uo.i.x(str2, energyUsageResult2 != null ? energyUsageResult2.getTodayEnergy() : 0);
                break;
            case R.id.pem_item_power_current /* 2131366966 */:
                gotoActivityByDeviceIdMD5(PlugPowerStatisticActivity.class, this.Y);
                String str3 = this.Y;
                EnergyUsageResult energyUsageResult3 = this.f51122b1;
                uo.i.v(str3, energyUsageResult3 != null ? energyUsageResult3.getCurrentPower() : 0);
                break;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Oh() {
        int measuredHeight = findViewById(R.id.root).getMeasuredHeight() - this.f51121b.getScreenHeight();
        int measuredHeight2 = this.f51124d.getMeasuredHeight();
        int measuredHeight3 = this.f51123c.getMeasuredHeight();
        int measuredHeight4 = findViewById(R.id.ll_text).getMeasuredHeight();
        if (measuredHeight2 > 0 && measuredHeight3 > 0 && measuredHeight4 > 0) {
            this.f51121b.setMaxOffset(((measuredHeight2 + measuredHeight3) + measuredHeight4) - measuredHeight);
            this.f51121b.setToOpen();
        }
        int i11 = measuredHeight2 + measuredHeight3 + measuredHeight4;
        View viewFindViewById = findViewById(R.id.content_scroll_view);
        if (((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).bottomMargin < i11) {
            ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).bottomMargin = i11;
            viewFindViewById.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ph(Long l11) throws Exception {
        this.X.S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Qh(io.reactivex.disposables.b bVar) throws Exception {
        f0.w(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Rh(IoTDataWrapper ioTDataWrapper, IoTPlugDevice ioTPlugDevice, AutoOffConfig autoOffConfig) throws Exception {
        ioTDataWrapper.setData(Boolean.TRUE);
        ii(com.tplink.iot.devicefeature.autooff.f.b(ioTPlugDevice), autoOffConfig.getDelayMin());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sh(IoTDataWrapper ioTDataWrapper) throws Exception {
        f0.j();
        if (org.apache.commons.lang.b.d((Boolean) ioTDataWrapper.getData())) {
            return;
        }
        ki(this.Q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Th(Throwable th2) throws Exception {
        f0.A(this, R.string.common_operation_failed);
        ki(this.Q);
    }

    public static void Uh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) PlugDetailActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vh(CloudConnectStateResult cloudConnectStateResult) {
        if (cloudConnectStateResult == null) {
            return;
        }
        ei(cloudConnectStateResult.getStatus() == 0);
    }

    private void Wh() {
        if (this.f51140x.getVisibility() == 0) {
            ai();
        }
    }

    private void Xh() {
        this.I.setVisibility(0);
        this.L.setVisibility(0);
        this.M.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Yh() {
        com.tplink.iot.viewmodel.home.m.s(this, Eh());
    }

    private void Zh() {
        ThingContext thingContextM1 = TPIoTClientManager.M1(this.Y);
        if (thingContextM1 == null || thingContextM1.getIoTDevice() == null) {
            return;
        }
        if (thingContextM1.getIoTDevice().isUserRoleTypeDevice()) {
            this.f51141y.setVisibility(0);
        } else {
            this.f51141y.setVisibility(8);
            ai();
        }
    }

    private void ai() {
        if (so.a.d(this.Y) && Kh()) {
            this.X.J();
        } else {
            this.f51140x.setVisibility(8);
        }
    }

    private void bi() {
        this.X.P().observe(this, new f());
        this.X.Z().observe(this, new g());
        this.X.U().observe(this, new h());
        this.X.W().observe(this, new i());
        this.X.E().observe(this, new j());
        this.X.K().observe(this, new k());
        this.X.I().observe(this, new l());
        this.X.a0().observe(this, new m());
        this.X.N().observe(this, new n());
        this.X.O().observe(this, new a());
        if (TextUtils.isEmpty(this.X.L())) {
            this.X.M().observe(this, new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ci(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        this.Z = baseALIoTDevice;
        this.f51129i1.setChecked(baseALIoTDevice.isCommonDevice());
        int iFh = Fh();
        Formatter formatter = new Formatter();
        formatter.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(iFh));
        this.f51130k.setText(formatter.toString());
        formatter.close();
        String strL = y.l(this.Z);
        if (TextUtils.isEmpty(strL)) {
            this.f51126f.setVisibility(8);
        } else {
            this.f51126f.setVisibility(0);
            this.f51126f.setText(strL);
        }
        this.f51138v.setVisibility(Mh() ? 8 : 0);
        this.f51139w.setVisibility(so.a.j(this.Y) ? 0 : 8);
        if (this.Z.isSupportIoTCloud()) {
            this.f51129i1.setEnabled(true);
            this.f51139w.setAlpha(1.0f);
        } else {
            this.f51129i1.setEnabled(false);
            this.f51139w.setAlpha(0.5f);
        }
        if ((this.Z.isSupportIoTCloud() || this.Z.getCloudIoTDevice() != null) && !Mh()) {
            this.f51138v.setEnabled(true);
            this.f51138v.setAlpha(1.0f);
        } else {
            this.f51138v.setEnabled(false);
            this.f51138v.setAlpha(0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void di() {
        if (!so.a.h(this.Y, EnumIoTComponent.ENERGY_MONITORING)) {
            this.f51131o.setVisibility(0);
            this.B.setVisibility(8);
            this.H.setVisibility(8);
            this.A.setVisibility(8);
            return;
        }
        this.f51131o.setVisibility(8);
        if (!this.X.e0()) {
            this.H.setVisibility(8);
            this.A.setVisibility(8);
            this.B.setVisibility(0);
            return;
        }
        this.H.setVisibility(0);
        this.A.setVisibility(0);
        this.B.setVisibility(8);
        this.H.g(true);
        if (!TextUtils.isEmpty(this.X.L()) || this.W) {
            return;
        }
        this.W = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ei(boolean z11) {
        if (!z11) {
            this.f51140x.setVisibility(Kh() ? 0 : 8);
        } else if (so.a.j(this.Y)) {
            this.f51140x.setVisibility(Lh() ? 0 : 8);
        } else {
            this.f51140x.setVisibility(8);
        }
    }

    private void fi(boolean z11) {
        this.f51132p.setImageResource(z11 ? R.mipmap.ic_plug_big_on : R.mipmap.ic_plug_big_off);
        this.f51135q.setBackground(ContextCompat.getDrawable(this, z11 ? R.mipmap.plug_detail_bg_on : R.mipmap.plug_detail_bg_off));
        this.f51127g.setText(z11 ? R.string.common_on : R.string.common_off);
        this.f51128i.setText(z11 ? R.string.tap_turn_off : R.string.tap_turn_on);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gi(@NonNull IoTPlugDevice ioTPlugDevice) {
        boolean zIsDeviceOn = ioTPlugDevice.isDeviceOn();
        this.Q = zIsDeviceOn;
        boolean z11 = false;
        if (!zIsDeviceOn) {
            ki(false);
            return;
        }
        if (this.X.c0() && com.tplink.iot.devicefeature.autooff.f.e(ioTPlugDevice)) {
            z11 = true;
        }
        if (z11) {
            ji(ioTPlugDevice);
        } else {
            ki(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hi(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        if (baseALIoTDevice.isDeviceOn() || !y.a(baseALIoTDevice, EnumPowerProtectionStatus.OVERLOADED)) {
            this.f51142z.setVisibility(8);
        } else {
            this.f51142z.setVisibility(0);
        }
    }

    private void ii(long j11, int i11) {
        Xh();
        fi(true);
        this.I.n(j11, ((long) i11) * 60000);
        this.L.f(j11);
    }

    private void ji(@NonNull final IoTPlugDevice ioTPlugDevice) {
        Integer numG = this.X.G();
        if (numG != null) {
            ii(com.tplink.iot.devicefeature.autooff.f.b(ioTPlugDevice), numG.intValue());
        } else {
            final IoTDataWrapper ioTDataWrapper = new IoTDataWrapper(Boolean.FALSE);
            this.X.F().H(new df0.g() { // from class: rv.a
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f88447a.Qh((io.reactivex.disposables.b) obj);
                }
            }).z0(1L).W0(1L).o0(bf0.a.a()).G(new df0.g() { // from class: rv.b
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f88448a.Rh(ioTDataWrapper, ioTPlugDevice, (AutoOffConfig) obj);
                }
            }).B(new df0.a() { // from class: rv.c
                @Override // df0.a
                public final void run() throws Exception {
                    this.f88451a.Sh(ioTDataWrapper);
                }
            }).E(new df0.g() { // from class: rv.d
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f88453a.Th((Throwable) obj);
                }
            }).L0();
        }
    }

    private void ki(boolean z11) {
        Hh();
        fi(z11);
    }

    @Override // com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout.a
    public void G0() {
        this.X.B();
    }

    @Override // com.tplink.libbaseui.base.widget.CountdownRingView.a
    public void n0() {
        Hh();
        ze0.q.f1(1L, TimeUnit.SECONDS).G(new df0.g() { // from class: rv.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f88456a.Ph((Long) obj);
            }
        }).L0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.card_local_only /* 2131362881 */:
                CloudConnectGetStateActivity.qh(this, this.Y);
                break;
            case R.id.cv_more_info /* 2131363381 */:
                gotoActivityByDeviceIdMD5(EnergyPowerMonitoringActivity.class, this.Y);
                uo.i.B(this.Y);
                break;
            case R.id.cv_power_protection_tip /* 2131363385 */:
                new PowerProtectionHelpFragment().showSingle(getSupportFragmentManager());
                break;
            case R.id.fl_setting /* 2131364152 */:
                gotoActivityByDeviceIdMD5(PlugSettingsActivity.class, this.Y);
                break;
            case R.id.item_device_share /* 2131364716 */:
                BaseALIoTDevice baseALIoTDevice = this.Z;
                if (baseALIoTDevice != null) {
                    ShareDeviceUserListActivity.uh(this, baseALIoTDevice.getDeviceIdMD5());
                }
                uo.i.T();
                break;
            case R.id.item_faq_feedback /* 2131364732 */:
                Gh();
                uo.i.F();
                break;
            case R.id.iv_away /* 2131364958 */:
            case R.id.tv_away /* 2131368969 */:
                gotoActivityByDeviceIdMD5(AwayModeActivity.class, this.Y);
                break;
            case R.id.iv_back /* 2131364962 */:
                onBackPressed();
                break;
            case R.id.iv_pull_up_down /* 2131365267 */:
                if (this.f51121b.getCurrentStatus() == ScrollLayout.Status.CLOSED) {
                    this.f51121b.o();
                } else if (this.f51121b.getCurrentStatus() == ScrollLayout.Status.OPENED) {
                    this.f51121b.m();
                }
                break;
            case R.id.iv_schedule /* 2131365382 */:
            case R.id.tv_schedule /* 2131369914 */:
                ScheduleListActivity.nh(this, this.Y, false);
                break;
            case R.id.iv_switch /* 2131365469 */:
            case R.id.ll_tap_on /* 2131366236 */:
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.f51134p1 >= 500) {
                    this.f51134p1 = jCurrentTimeMillis;
                    h0.a(this, 200L);
                    if (this.Q) {
                        this.f51132p.setImageResource(R.mipmap.ic_plug_big_off);
                        this.f51135q.setBackground(getResources().getDrawable(R.mipmap.plug_detail_bg_off));
                        if (this.f51120a.b()) {
                            this.f51120a.d();
                        }
                        this.f51127g.setText(R.string.common_off);
                        this.f51128i.setText(R.string.tap_turn_on);
                        this.Q = false;
                    } else {
                        this.f51132p.setImageResource(R.mipmap.ic_plug_big_on);
                        com.tplink.libbaseui.base.utils.k.a(this, this.f51135q, R.mipmap.plug_detail_bg_off, R.mipmap.plug_detail_bg_on, 800);
                        this.f51120a.c();
                        this.f51127g.setText(R.string.common_on);
                        this.f51128i.setText(R.string.tap_turn_off);
                        this.Q = true;
                        if (y.a(this.Z, EnumPowerProtectionStatus.OVERLOADED)) {
                            y.u(this.Y);
                        }
                    }
                    this.X.k0(this.Q);
                    uo.i.H(this.Y, this.Q);
                    break;
                }
                break;
            case R.id.iv_timer /* 2131365489 */:
            case R.id.tv_timer /* 2131370132 */:
                gotoActivityByDeviceIdMD5(TimerActivity.class, this.Y);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_plug_detail_new);
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.ll_toolbar));
        this.Y = getIntent().getStringExtra("device_id_md5");
        this.X = (PlugDetailViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.Y)).get(PlugDetailViewModel.class);
        Ih();
        bi();
        Zh();
        uo.i.z();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        ThingNextEventView thingNextEventView = this.f51137s;
        if (thingNextEventView != null) {
            thingNextEventView.g();
        }
        this.I.p();
        this.L.g();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f51120a.d();
        this.X.q0();
        this.X.p0();
        this.X.o0();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.X.j0();
        this.X.n0();
        this.X.m0();
        this.X.l0();
        if (this.X.d0()) {
            this.X.V();
        } else if (this.X.b0()) {
            this.X.T();
        }
        Wh();
    }

    class b implements Observer<String> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
        }
    }

    class c implements ScrollLayout.f {
        c() {
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void a(ScrollLayout.Status status) {
            if (status == ScrollLayout.Status.OPENED) {
                PlugDetailActivity.this.f51123c.setImageResource(R.mipmap.ic_pull_up);
            } else if (status == ScrollLayout.Status.CLOSED) {
                PlugDetailActivity.this.f51123c.setImageResource(R.mipmap.ic_pull_down);
            }
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void b(float f11) {
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void c(int i11) {
        }
    }
}
