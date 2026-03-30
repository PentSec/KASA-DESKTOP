package com.tplink.iot.kasadevices.tapoplug.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.ui.CheckableImageParentView;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.cloud.bean.thing.common.ThingUsageDetail;
import com.tplink.iot.kasadevices.common.DeviceBackgroundResolver;
import com.tplink.iot.kasadevices.common.feature.AwayModeKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.RuntimeKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.ScheduleListKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.TimerKasaStyleActivity;
import com.tplink.iot.kasadevices.common.feature.UsageKasaStyleActivity;
import com.tplink.iot.kasadevices.tapoplug.view.monitoring.EnergyPowerMonitoringKasaStyleActivity;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.iot.viewmodel.iotplug.PlugDetailViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout;
import com.tplink.libbaseui.base.widget.CountdownRingView;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumPowerProtectionStatus;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffConfig;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class TapoPlugDetailKasaStyleActivity extends BaseActivity implements View.OnClickListener, AutoOffCountdownLayout.a, CountdownRingView.a {
    private static final String W = "TapoPlugDetailKasaStyleActivity";
    private BaseALIoTDevice A;
    private DeviceBackgroundResolver B;
    private long H = 0;
    private boolean I = true;
    private boolean L = true;
    private float M = 0.0f;
    private float P = 0.0f;
    private IoTPlugDevice Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f44916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f44917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f44918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f44919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f44920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CheckableImageView f44921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CardView f44922g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CardView f44923i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CardView f44924k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CountdownRingView f44925o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AutoOffCountdownLayout f44926p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private FrameLayout f44927q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CheckableImageParentView f44928r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CheckableImageView f44929s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private SpotlightView f44930v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private NestedScrollView f44931w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f44932x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private PlugDetailViewModel f44933y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f44934z;

    class a implements Observer<IoTPlugDevice> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable IoTPlugDevice ioTPlugDevice) {
            TapoPlugDetailKasaStyleActivity.this.Q = ioTPlugDevice;
            if (ioTPlugDevice != null) {
                ThingUsage thingUsage = new ThingUsage();
                ThingUsageDetail thingUsageDetail = new ThingUsageDetail();
                thingUsageDetail.setToday(ioTPlugDevice.getTimeUsageToday());
                thingUsageDetail.setPast7(ioTPlugDevice.getTimeUsagePast7());
                thingUsageDetail.setPast30(ioTPlugDevice.getTimeUsagePast30());
                thingUsage.setTimeUsage(thingUsageDetail);
                TapoPlugDetailKasaStyleActivity.this.f44916a.setText(com.tplink.iot.Utils.iot.q.g(TapoPlugDetailKasaStyleActivity.this, EnumDeviceType.TAPO_PLUG.getDeviceType(), TapoPlugDetailKasaStyleActivity.this.f44933y.Q()));
                if (!TapoPlugDetailKasaStyleActivity.this.f44933y.b0()) {
                    uo.i.A(TapoPlugDetailKasaStyleActivity.this.f44934z, thingUsage);
                }
                TapoPlugDetailKasaStyleActivity.this.Xh(ioTPlugDevice);
            }
        }
    }

    class b implements Observer<ThingUsage> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingUsage thingUsage) {
            if (TapoPlugDetailKasaStyleActivity.this.f44933y.b0()) {
                uo.i.A(TapoPlugDetailKasaStyleActivity.this.f44934z, thingUsage);
            }
        }
    }

    class c implements Observer<BaseALIoTDevice> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable BaseALIoTDevice baseALIoTDevice) {
            TapoPlugDetailKasaStyleActivity.this.Uh(baseALIoTDevice);
            TapoPlugDetailKasaStyleActivity.this.Yh(baseALIoTDevice);
        }
    }

    class d implements Observer<String> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            StateListDrawable stateListDrawableD;
            qb0.a.d(TapoPlugDetailKasaStyleActivity.W, "avatar = " + str);
            if (TapoPlugDetailKasaStyleActivity.this.A == null || (stateListDrawableD = TapoPlugDetailKasaStyleActivity.this.B.d(EnumDeviceType.fromType(TapoPlugDetailKasaStyleActivity.this.A.getDeviceType()), EnumIoTAvatarType.fromString(TapoPlugDetailKasaStyleActivity.this.A.getDeviceIcon()), TapoPlugDetailKasaStyleActivity.this.A.getDeviceModel())) == null) {
                return;
            }
            TapoPlugDetailKasaStyleActivity.this.f44919d.setImageDrawable(stateListDrawableD);
        }
    }

    class e implements Observer<p20.a<Boolean>> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable p20.a<Boolean> aVar) {
            Boolean boolA = aVar != null ? aVar.a() : null;
            if (boolA != null) {
                TapoPlugDetailKasaStyleActivity.this.Vh(boolA.booleanValue());
            }
        }
    }

    class f implements Observer<zy.n<CloudConnectStateResult>> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<CloudConnectStateResult> nVar) {
            if (nVar == null || nVar.b() != 0) {
                return;
            }
            TapoPlugDetailKasaStyleActivity.this.Mh(nVar.a());
        }
    }

    class g implements Observer<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (TapoPlugDetailKasaStyleActivity.this.f44920e != null) {
                TapoPlugDetailKasaStyleActivity.this.f44920e.setVisibility((bool == null || !bool.booleanValue()) ? 8 : 0);
            }
        }
    }

    class h implements NestedScrollView.OnScrollChangeListener {
        h() {
        }

        @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
        public void onScrollChange(NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
            TapoPlugDetailKasaStyleActivity.this.Ph(i12);
        }
    }

    private void Ah() {
        this.f44925o.setVisibility(4);
        this.f44926p.setVisibility(8);
        this.f44929s.setVisibility(0);
        this.f44926p.g();
        this.f44925o.p();
    }

    private void Bh() {
        this.f44919d = (ImageView) findViewById(R.id.iv_bg);
        this.f44920e = (ImageView) findViewById(R.id.iv_red_point);
        this.f44922g = (CardView) findViewById(R.id.card_local_only);
        this.f44923i = (CardView) findViewById(R.id.card_user_device);
        this.f44924k = (CardView) findViewById(R.id.cv_power_protection_tip);
        this.f44916a = (TextView) findViewById(R.id.tv_name);
        this.f44917b = (TextView) findViewById(R.id.tv_location);
        this.f44927q = (FrameLayout) findViewById(R.id.fl_switch);
        this.f44921f = (CheckableImageView) findViewById(R.id.iv_switch);
        this.f44925o = (CountdownRingView) findViewById(R.id.countdown_ring_view);
        this.f44926p = (AutoOffCountdownLayout) findViewById(R.id.auto_off_countdown_layout);
        this.f44930v = (SpotlightView) findViewById(R.id.view_spotlight);
        this.f44929s = (CheckableImageView) findViewById(R.id.ring_circle);
        this.f44928r = (CheckableImageParentView) findViewById(R.id.button_power);
        NestedScrollView nestedScrollView = (NestedScrollView) findViewById(R.id.content_scroll_view);
        this.f44931w = nestedScrollView;
        nestedScrollView.setOnScrollChangeListener(new h());
        this.f44928r.setOnClickListener(this);
        this.f44924k.setOnClickListener(this);
        findViewById(R.id.iv_back).setOnClickListener(this);
        findViewById(R.id.fl_setting).setOnClickListener(this);
        findViewById(R.id.iv_schedule).setOnClickListener(this);
        findViewById(R.id.iv_away).setOnClickListener(this);
        findViewById(R.id.iv_timer).setOnClickListener(this);
        findViewById(R.id.tv_schedule).setOnClickListener(this);
        findViewById(R.id.tv_timer).setOnClickListener(this);
        findViewById(R.id.tv_away).setOnClickListener(this);
        findViewById(R.id.tv_runtime).setOnClickListener(this);
        findViewById(R.id.iv_runtime).setOnClickListener(this);
        this.f44922g.setOnClickListener(this);
        this.f44921f.setOnClickListener(this);
        this.f44926p.setCallback(this);
        this.f44925o.setCallback(this);
        this.f44918c = (TextView) findViewById(R.id.tv_runtime);
        if (so.a.h(this.f44934z, EnumIoTComponent.ENERGY_MONITORING)) {
            this.f44918c.setText(R.string.device_detail_usage);
        }
        new kz.b(this.f44927q).b(this.f44921f);
    }

    private boolean Ch() {
        ALIoTDevice aLIoTDeviceB = so.a.b(this.f44934z);
        return aLIoTDeviceB != null && aLIoTDeviceB.getCloudIoTDevice() == null;
    }

    private boolean Dh() {
        return so.a.j(this.f44934z) ? Eh() : Ch();
    }

    private boolean Eh() {
        ALIoTDevice aLIoTDeviceB = so.a.b(this.f44934z);
        return aLIoTDeviceB != null && aLIoTDeviceB.getThingDevice() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh(AutoOffConfig autoOffConfig) throws Exception {
        IoTPlugDevice ioTPlugDevice = this.Q;
        if (ioTPlugDevice != null) {
            Xh(ioTPlugDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh(Long l11) throws Exception {
        this.f44933y.S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hh(io.reactivex.disposables.b bVar) throws Exception {
        f0.w(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ih(IoTDataWrapper ioTDataWrapper, IoTPlugDevice ioTPlugDevice, AutoOffConfig autoOffConfig) throws Exception {
        ioTDataWrapper.setData(Boolean.TRUE);
        Zh(com.tplink.iot.devicefeature.autooff.f.b(ioTPlugDevice), autoOffConfig.getDelayMin());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jh(IoTDataWrapper ioTDataWrapper) throws Exception {
        f0.j();
        if (org.apache.commons.lang.b.d((Boolean) ioTDataWrapper.getData())) {
            return;
        }
        bi(this.f44932x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Kh(Throwable th2) throws Exception {
        f0.A(this, R.string.common_operation_failed);
        bi(this.f44932x);
    }

    public static void Lh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) TapoPlugDetailKasaStyleActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mh(CloudConnectStateResult cloudConnectStateResult) {
        if (cloudConnectStateResult == null) {
            return;
        }
        Vh(cloudConnectStateResult.getStatus() == 0);
    }

    private void Nh() {
        if (this.f44922g.getVisibility() == 0) {
            Sh();
        }
    }

    private void Oh() {
        this.f44921f.getLocationInWindow(new int[2]);
        this.M = r0[0] + (this.f44921f.getWidth() / 2.0f);
        this.P = r0[1] + (this.f44921f.getHeight() / 2.0f);
        this.f44930v.setPivotX(this.M);
        this.f44930v.setPivotY(this.P);
        this.f44930v.setCenXY(this.M, this.P);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ph(int i11) {
        float f11 = this.P - i11;
        this.P = f11;
        this.f44930v.setPivotY(f11);
        this.f44930v.setCenXY(this.M, this.P);
    }

    private void Qh() {
        this.f44925o.setVisibility(0);
        this.f44926p.setVisibility(0);
        this.f44929s.setVisibility(8);
    }

    private void Rh() {
        ThingContext thingContextM1 = TPIoTClientManager.M1(this.f44934z);
        if (thingContextM1 == null || thingContextM1.getIoTDevice() == null) {
            return;
        }
        if (thingContextM1.getIoTDevice().isUserRoleTypeDevice()) {
            this.f44923i.setVisibility(0);
        } else {
            this.f44923i.setVisibility(8);
            Sh();
        }
    }

    private void Sh() {
        if (so.a.d(this.f44934z) && Dh()) {
            this.f44933y.J();
        } else {
            this.f44922g.setVisibility(8);
        }
    }

    private void Th() {
        this.f44933y.P().observe(this, new a());
        this.f44933y.U().observe(this, new b());
        this.f44933y.E().observe(this, new c());
        this.f44933y.H().observe(this, new d());
        this.f44933y.K().observe(this, new e());
        this.f44933y.I().observe(this, new f());
        this.f44933y.a0().observe(this, new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Uh(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        this.A = baseALIoTDevice;
        String strL = y.l(baseALIoTDevice);
        if (TextUtils.isEmpty(strL)) {
            this.f44917b.setVisibility(8);
        } else {
            this.f44917b.setVisibility(0);
            this.f44917b.setText(strL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vh(boolean z11) {
        if (!z11) {
            this.f44922g.setVisibility(Dh() ? 0 : 8);
        } else if (so.a.j(this.f44934z)) {
            this.f44922g.setVisibility(Eh() ? 0 : 8);
        } else {
            this.f44922g.setVisibility(8);
        }
    }

    private void Wh(boolean z11) {
        this.f44930v.setFullScreenLight(z11);
        this.f44928r.setChecked(z11);
        this.f44921f.setChecked(z11);
        this.f44919d.setActivated(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Xh(@NonNull IoTPlugDevice ioTPlugDevice) {
        this.f44932x = ioTPlugDevice.isDeviceOn();
        qb0.a.d(W, "mIsOn = " + this.f44932x);
        boolean z11 = false;
        if (!this.f44932x) {
            bi(false);
            return;
        }
        if (this.f44933y.c0() && com.tplink.iot.devicefeature.autooff.f.e(ioTPlugDevice)) {
            z11 = true;
        }
        if (z11) {
            ai(ioTPlugDevice);
        } else {
            bi(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Yh(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        if (baseALIoTDevice.isDeviceOn() || !y.a(baseALIoTDevice, EnumPowerProtectionStatus.OVERLOADED)) {
            this.f44924k.setVisibility(8);
        } else {
            this.f44924k.setVisibility(0);
            Wh(false);
        }
    }

    private void Zh(long j11, int i11) {
        Qh();
        Wh(true);
        this.f44925o.n(j11, ((long) i11) * 60000);
        this.f44926p.f(j11);
    }

    private void ai(@NonNull final IoTPlugDevice ioTPlugDevice) {
        Integer numG = this.f44933y.G();
        if (numG != null) {
            Zh(com.tplink.iot.devicefeature.autooff.f.b(ioTPlugDevice), numG.intValue());
        } else {
            final IoTDataWrapper ioTDataWrapper = new IoTDataWrapper(Boolean.FALSE);
            this.f44933y.F().H(new df0.g() { // from class: com.tplink.iot.kasadevices.tapoplug.view.i
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f45011a.Hh((io.reactivex.disposables.b) obj);
                }
            }).z0(1L).W0(1L).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.kasadevices.tapoplug.view.j
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f45012a.Ih(ioTDataWrapper, ioTPlugDevice, (AutoOffConfig) obj);
                }
            }).B(new df0.a() { // from class: com.tplink.iot.kasadevices.tapoplug.view.k
                @Override // df0.a
                public final void run() throws Exception {
                    this.f45015a.Jh(ioTDataWrapper);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.kasadevices.tapoplug.view.l
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f45017a.Kh((Throwable) obj);
                }
            }).L0();
        }
    }

    private void bi(boolean z11) {
        this.f44919d.setActivated(z11);
        Ah();
        Wh(z11);
    }

    private void zh() {
        if (com.tplink.iot.devicefeature.autooff.f.e(this.Q)) {
            this.f44933y.F().o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.kasadevices.tapoplug.view.h
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f45010a.Fh((AutoOffConfig) obj);
                }
            }).L0();
        }
    }

    @Override // com.tplink.libbaseui.base.view.autooff.AutoOffCountdownLayout.a
    public void G0() {
        this.f44933y.B();
    }

    @Override // com.tplink.libbaseui.base.widget.CountdownRingView.a
    public void n0() {
        Ah();
        ze0.q.f1(1L, TimeUnit.SECONDS).G(new df0.g() { // from class: com.tplink.iot.kasadevices.tapoplug.view.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f45149a.Gh((Long) obj);
            }
        }).L0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button_power /* 2131362727 */:
            case R.id.iv_switch /* 2131365469 */:
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.H >= 500) {
                    this.H = jCurrentTimeMillis;
                    h0.a(this, 200L);
                    boolean z11 = !this.f44932x;
                    this.f44932x = z11;
                    this.f44921f.setChecked(z11);
                    this.f44928r.setChecked(this.f44932x);
                    this.f44930v.a(this.f44932x);
                    this.f44933y.k0(this.f44932x);
                    if (this.f44932x && y.a(this.A, EnumPowerProtectionStatus.OVERLOADED)) {
                        y.u(this.f44934z);
                    }
                    uo.i.H(this.f44934z, this.f44932x);
                    break;
                }
                break;
            case R.id.card_local_only /* 2131362881 */:
                CloudConnectGetStateActivity.qh(this, this.f44934z);
                break;
            case R.id.cv_power_protection_tip /* 2131363385 */:
                new PowerProtectionHelpKasaStyleFragment().showSingle(getSupportFragmentManager());
                break;
            case R.id.fl_setting /* 2131364152 */:
                qb0.a.d(W, "Go plug setting page");
                gotoActivityByDeviceIdMD5(TapoPlugSettingsKasaStyleActivity.class, this.f44934z);
                break;
            case R.id.iv_away /* 2131364958 */:
            case R.id.tv_away /* 2131368969 */:
                gotoActivityByDeviceIdMD5(AwayModeKasaStyleActivity.class, this.f44934z);
                break;
            case R.id.iv_back /* 2131364962 */:
                onBackPressed();
                break;
            case R.id.iv_runtime /* 2131365379 */:
            case R.id.tv_runtime /* 2131369909 */:
                if (!so.a.h(this.f44934z, EnumIoTComponent.ENERGY_MONITORING)) {
                    RuntimeKasaStyleActivity.mh(this, this.f44934z);
                } else if (!this.f44933y.e0()) {
                    UsageKasaStyleActivity.qh(this, this.f44934z);
                } else {
                    gotoActivityByDeviceIdMD5(EnergyPowerMonitoringKasaStyleActivity.class, this.f44934z);
                }
                break;
            case R.id.iv_schedule /* 2131365382 */:
            case R.id.tv_schedule /* 2131369914 */:
                ScheduleListKasaStyleActivity.nh(this, this.f44934z, false);
                break;
            case R.id.iv_timer /* 2131365489 */:
            case R.id.tv_timer /* 2131370132 */:
                gotoActivityByDeviceIdMD5(TimerKasaStyleActivity.class, this.f44934z);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_plug_detail_kasa_style);
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.ll_toolbar));
        this.f44934z = getIntent().getStringExtra("device_id_md5");
        this.f44933y = (PlugDetailViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f44934z)).get(PlugDetailViewModel.class);
        this.B = new DeviceBackgroundResolver(this);
        Bh();
        Th();
        Rh();
        uo.i.z();
        this.I = true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        this.f44925o.p();
        this.f44926p.g();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f44933y.q0();
        this.f44933y.p0();
        this.f44933y.o0();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f44933y.j0();
        this.f44933y.n0();
        this.f44933y.m0();
        this.f44933y.l0();
        if (this.f44933y.d0()) {
            this.f44933y.V();
        } else if (this.f44933y.b0()) {
            this.f44933y.T();
        }
        Nh();
        zh();
        if (this.L) {
            this.f44933y.X();
            this.L = false;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
        if (this.I) {
            Oh();
            this.I = false;
        }
    }
}
