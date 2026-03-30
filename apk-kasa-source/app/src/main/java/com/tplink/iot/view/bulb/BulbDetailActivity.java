package com.tplink.iot.view.bulb;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.view.bulb.settings.BulbSettingsActivity;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.iot.view.deviceshare.ShareDeviceUserListActivity;
import com.tplink.iot.view.feature.AwayModeActivity;
import com.tplink.iot.view.feature.ScheduleListActivity;
import com.tplink.iot.view.feature.TimerActivity;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.view.feedback.HelpAndFeedbackActivity;
import com.tplink.iot.viewmodel.home.m;
import com.tplink.iot.viewmodel.iotbulb.BulbDetailViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.BulbPresetsView;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;
import com.tplink.libbaseui.base.widget.colorbulb.SimpleTextSwitcher;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBgAnimView;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.IoTBulbDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.result.BulbNextEvent;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.yinglan.scrolllayout.ScrollLayout;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class BulbDetailActivity extends BaseActivity implements View.OnClickListener, LightBulbView.d {
    private View A;
    private String B;
    private BulbDetailViewModel H;
    private IoTBulbDevice I;
    private BaseALIoTDevice L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f49424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f49425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f49426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f49427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CardView f49428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CardView f49429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f49430g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f49431i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f49432k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f49433o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SimpleTextSwitcher f49434p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private LightBulbView f49435q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private BulbPresetsView f49436r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TPSwitchCompat f49437s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ScrollLayout f49438v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f49439w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f49440x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ThingNextEventView f49441y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ThingUsageView f49442z;

    class a implements Observer<p20.a<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable p20.a<Boolean> aVar) {
            Boolean boolA = aVar != null ? aVar.a() : null;
            if (boolA != null) {
                BulbDetailActivity.this.Oh(boolA.booleanValue());
            }
        }
    }

    class b implements Observer<n<CloudConnectStateResult>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<CloudConnectStateResult> nVar) {
            if (nVar == null || nVar.b() != 0) {
                return;
            }
            BulbDetailActivity.this.Fh(nVar.a());
        }
    }

    class d implements BulbPresetsView.c {
        d() {
        }

        @Override // com.tplink.libbaseui.base.widget.BulbPresetsView.c
        public void a(int i11) {
            BulbDetailActivity.this.wc(i11, false);
            uo.i.I(BulbDetailActivity.this.B, i11);
        }
    }

    class e implements TPSwitchCompat.a {
        e() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                BulbDetailActivity.this.H.z(z11);
                uo.i.G(BulbDetailActivity.this.B, z11);
                if (z11) {
                    return;
                }
                BulbDetailActivity.this.Hh();
            }
        }
    }

    class f implements Observer<IoTBulbDevice> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable IoTBulbDevice ioTBulbDevice) {
            BulbDetailActivity.this.I = ioTBulbDevice;
            BulbDetailActivity bulbDetailActivity = BulbDetailActivity.this;
            bulbDetailActivity.Qh(bulbDetailActivity.I);
        }
    }

    class g implements Observer<List<Integer>> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Integer> list) {
            BulbDetailActivity.this.Ph(list);
        }
    }

    class h implements Observer<BulbNextEvent> {
        h() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable BulbNextEvent bulbNextEvent) {
            BulbDetailActivity.this.f49441y.s(bulbNextEvent, BulbDetailActivity.this.H.K());
        }
    }

    class i implements Observer<ThingUsage> {
        i() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingUsage thingUsage) {
            BulbDetailActivity.this.f49442z.o(thingUsage);
            uo.i.A(BulbDetailActivity.this.B, thingUsage);
        }
    }

    class j implements Observer<BaseALIoTDevice> {
        j() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable BaseALIoTDevice baseALIoTDevice) {
            BulbDetailActivity.this.Nh(baseALIoTDevice);
        }
    }

    class k implements Observer<ThingFirmware> {
        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingFirmware thingFirmware) {
            BulbDetailActivity.this.f49426c.setVisibility((thingFirmware == null || !thingFirmware.isNeedToUpgrade()) ? 8 : 0);
        }
    }

    private boolean Ah() {
        ALIoTDevice aLIoTDeviceB = so.a.b(this.B);
        return aLIoTDeviceB != null && aLIoTDeviceB.getThingDevice() == null;
    }

    private boolean Bh() {
        BaseALIoTDevice baseALIoTDevice = this.L;
        return baseALIoTDevice != null && baseALIoTDevice.isUserRoleTypeDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch() {
        int measuredHeight = findViewById(R.id.root).getMeasuredHeight() - this.f49438v.getScreenHeight();
        int measuredHeight2 = this.f49433o.getMeasuredHeight();
        int measuredHeight3 = this.f49427d.getMeasuredHeight();
        int measuredHeight4 = findViewById(R.id.ll_text).getMeasuredHeight();
        if (measuredHeight2 > 0 && measuredHeight3 > 0 && measuredHeight4 > 0) {
            this.f49438v.setMaxOffset(((measuredHeight2 + measuredHeight3) + measuredHeight4) - measuredHeight);
            this.f49438v.setToOpen();
        }
        View viewFindViewById = findViewById(R.id.content_scroll_view);
        int i11 = measuredHeight2 + measuredHeight3 + measuredHeight4;
        if (((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).bottomMargin < i11) {
            ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).bottomMargin = i11;
            viewFindViewById.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh() {
        this.H.W();
    }

    public static void Eh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) BulbDetailActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh(CloudConnectStateResult cloudConnectStateResult) {
        if (cloudConnectStateResult == null) {
            return;
        }
        Oh(cloudConnectStateResult.getStatus() == 0);
    }

    private void Gh() {
        if (this.f49428e.getVisibility() == 0) {
            Jh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh() {
        m.s(this, uh());
    }

    private void Ih() {
        ThingContext thingContextM1 = TPIoTClientManager.M1(this.B);
        if (thingContextM1 == null || thingContextM1.getIoTDevice() == null) {
            return;
        }
        if (thingContextM1.getIoTDevice().isUserRoleTypeDevice()) {
            this.f49429f.setVisibility(0);
        } else {
            this.f49429f.setVisibility(8);
            Jh();
        }
    }

    private void Jh() {
        if (so.a.d(this.B) && zh()) {
            this.H.I();
        } else {
            this.f49428e.setVisibility(8);
        }
    }

    private void Kh() {
        this.f49424a.setImageResource(2131234076);
        this.f49425b.setImageDrawable(ContextCompat.getDrawable(this, R.mipmap.ic_setting_white));
        this.f49430g.setTextColor(getResources().getColor(R.color.white));
        this.f49431i.setTextColor(getResources().getColor(R.color.white));
        this.f49431i.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.mipmap.ic_location_gray, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f49435q.setStatusAndBrightness(false, 0, com.tplink.iot.Utils.iot.a.i());
    }

    private void Lh(IoTBulbDevice ioTBulbDevice) {
        this.f49424a.setImageResource(2131233293);
        this.f49425b.setImageDrawable(ContextCompat.getDrawable(this, R.mipmap.ic_setting_black));
        this.f49430g.setTextColor(getResources().getColor(R.color.common_iot_dark_black));
        this.f49431i.setTextColor(getResources().getColor(R.color.common_iot_dark_black));
        this.f49431i.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.mipmap.ic_location_black, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f49435q.setStatusAndBrightness(true, ioTBulbDevice.getBrightness(), com.tplink.iot.Utils.iot.a.i());
    }

    private void Mh() {
        this.H.F().observe(this, new f());
        this.H.E().observe(this, new g());
        this.H.Q().observe(this, new h());
        this.H.N().observe(this, new i());
        this.H.C().observe(this, new j());
        this.H.O().observe(this, new k());
        if (so.a.d(this.B)) {
            this.H.G().observe(this, new a());
            this.H.H().observe(this, new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Nh(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        this.L = baseALIoTDevice;
        this.f49430g.setText(q.g(this, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName()));
        String strO = q.o(this.L);
        if (TextUtils.isEmpty(strO)) {
            this.f49431i.setVisibility(8);
        } else {
            this.f49431i.setVisibility(0);
            this.f49431i.setText(strO);
        }
        this.f49437s.setChecked(this.L.isCommonDevice());
        this.f49432k.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(vh())));
        this.f49439w.setVisibility(Bh() ? 8 : 0);
        if (this.L.isSupportIoTCloud()) {
            this.f49437s.setEnabled(true);
            this.f49440x.setAlpha(1.0f);
        } else {
            this.f49437s.setEnabled(false);
            this.f49440x.setAlpha(0.5f);
        }
        if (!this.L.isSupportIoTCloud() || this.L.getCloudIoTDevice() == null || Bh()) {
            this.f49430g.setEnabled(false);
            this.f49431i.setEnabled(false);
            this.f49439w.setEnabled(false);
            this.f49439w.setAlpha(0.5f);
            return;
        }
        this.f49430g.setEnabled(true);
        this.f49431i.setEnabled(true);
        this.f49439w.setEnabled(true);
        this.f49439w.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Oh(boolean z11) {
        if (!z11) {
            this.f49428e.setVisibility(zh() ? 0 : 8);
        } else if (this.H.S()) {
            this.f49428e.setVisibility(Ah() ? 0 : 8);
        } else {
            this.f49428e.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ph(List<Integer> list) {
        this.f49436r.setPresets(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Qh(IoTBulbDevice ioTBulbDevice) {
        if (ioTBulbDevice != null) {
            if (ioTBulbDevice.isDeviceOn()) {
                Lh(ioTBulbDevice);
            } else {
                Kh();
            }
            this.f49436r.d();
        }
    }

    private String uh() {
        TCAccountBean tCAccountBeanE;
        return (u10.a.g() == null || u10.a.g().e() == null || (tCAccountBeanE = u10.a.g().e()) == null || tCAccountBeanE.getCloudUserName() == null) ? "" : tCAccountBeanE.getCloudUserName();
    }

    private int vh() {
        BaseALIoTDevice baseALIoTDevice = this.L;
        if (baseALIoTDevice == null || baseALIoTDevice.getDeviceManagerInfo() == null || this.L.getDeviceManagerInfo().getUserInfo() == null || this.L.getDeviceManagerInfo().getUserInfo().size() <= 1) {
            return 0;
        }
        return this.L.getDeviceManagerInfo().getUserInfo().size() - 1;
    }

    private void wh() {
        if (this.L != null) {
            HelpAndFeedbackActivity.kh(this, com.tplink.libbaseui.base.core.i.a() + getString(R.string.bulb_param) + kt.d.a(), getString(R.string.iot_bulbs), this.L.getDeviceType(), this.L.getDeviceModel(), EnumFeedbackCategory.BULB);
        }
    }

    private void xh() {
        this.f49436r.setOnPresetItemCheckListener(new d());
        this.f49437s.setOnSwitchCheckedChangeListener(new e());
    }

    private void yh() {
        LightBgAnimView lightBgAnimView = (LightBgAnimView) findViewById(R.id.bulb_bg_anim_view);
        this.f49424a = (ImageView) findViewById(R.id.iv_back);
        this.f49425b = (ImageView) findViewById(R.id.iv_setting);
        this.f49426c = (ImageView) findViewById(R.id.iv_red_point);
        this.f49428e = (CardView) findViewById(R.id.card_local_only);
        this.f49429f = (CardView) findViewById(R.id.card_user_device);
        this.f49430g = (TextView) findViewById(R.id.tv_name);
        this.f49431i = (TextView) findViewById(R.id.tv_location);
        this.f49434p = (SimpleTextSwitcher) findViewById(R.id.brightness_switcher);
        this.f49435q = (LightBulbView) findViewById(R.id.bulb_view);
        this.f49436r = (BulbPresetsView) findViewById(R.id.rg_common_brightness);
        this.f49433o = findViewById(R.id.ll_rules);
        this.f49441y = (ThingNextEventView) findViewById(R.id.next_event_view);
        this.f49442z = (ThingUsageView) findViewById(R.id.device_usage_view);
        this.f49437s = (TPSwitchCompat) findViewById(R.id.switch_button);
        this.f49438v = (ScrollLayout) findViewById(R.id.scroll_down_layout);
        this.f49440x = findViewById(R.id.rl_common_device);
        this.f49439w = findViewById(R.id.item_device_share);
        this.f49432k = (TextView) findViewById(R.id.tv_person);
        this.f49427d = (ImageView) findViewById(R.id.iv_pull_up_down);
        this.A = findViewById(R.id.view_white_stub);
        this.f49435q.l(lightBgAnimView, null, this.f49434p);
        int iA = com.tplink.libbaseui.base.utils.e.a(this, 50.0f) + com.tplink.iot.view.quicksetup.base.j.E(this);
        ViewGroup.LayoutParams layoutParams = this.A.getLayoutParams();
        layoutParams.height = iA;
        this.A.setLayoutParams(layoutParams);
        this.f49438v.setMinOffset(iA);
        this.f49438v.setOnScrollChangedListener(new c());
        this.f49433o.post(new Runnable() { // from class: vu.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f91822a.Ch();
            }
        });
        this.f49441y.setOnNextEventCallback(new ThingNextEventView.d() { // from class: vu.b
            @Override // com.tplink.libbaseui.base.widget.businessview.ThingNextEventView.d
            public final void a() {
                this.f91823a.Dh();
            }
        });
        this.f49435q.setOnBulbOperationListener(this);
        this.f49424a.setOnClickListener(this);
        this.f49425b.setOnClickListener(this);
        this.f49428e.setOnClickListener(this);
        findViewById(R.id.iv_schedule).setOnClickListener(this);
        findViewById(R.id.iv_away).setOnClickListener(this);
        findViewById(R.id.iv_timer).setOnClickListener(this);
        findViewById(R.id.tv_schedule).setOnClickListener(this);
        findViewById(R.id.tv_away).setOnClickListener(this);
        findViewById(R.id.tv_timer).setOnClickListener(this);
        findViewById(R.id.iv_pull_up_down).setOnClickListener(this);
        this.f49439w.setOnClickListener(this);
        findViewById(R.id.item_faq_feedback).setOnClickListener(this);
        xh();
    }

    private boolean zh() {
        ALIoTDevice aLIoTDeviceB = so.a.b(this.B);
        return this.H.S() ? aLIoTDeviceB != null && aLIoTDeviceB.getThingDevice() == null : aLIoTDeviceB != null && aLIoTDeviceB.getCloudIoTDevice() == null;
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
    public void R7(boolean z11) {
        this.H.Z(z11);
        uo.i.e(this.B, z11);
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
    public void b5(int i11) {
        this.f49434p.a(true, i11, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.card_local_only /* 2131362881 */:
                CloudConnectGetStateActivity.qh(this, this.B);
                break;
            case R.id.item_device_share /* 2131364716 */:
                ShareDeviceUserListActivity.uh(this, this.L.getDeviceIdMD5());
                uo.i.T();
                break;
            case R.id.item_faq_feedback /* 2131364732 */:
                wh();
                uo.i.F();
                break;
            case R.id.iv_away /* 2131364958 */:
            case R.id.tv_away /* 2131368969 */:
                gotoActivityByDeviceIdMD5(AwayModeActivity.class, this.B);
                break;
            case R.id.iv_back /* 2131364962 */:
                onBackPressed();
                break;
            case R.id.iv_pull_up_down /* 2131365267 */:
                if (this.f49438v.getCurrentStatus() == ScrollLayout.Status.CLOSED) {
                    this.f49438v.o();
                } else if (this.f49438v.getCurrentStatus() == ScrollLayout.Status.OPENED) {
                    this.f49438v.m();
                }
                break;
            case R.id.iv_schedule /* 2131365382 */:
            case R.id.tv_schedule /* 2131369914 */:
                ScheduleListActivity.nh(this, this.B, false);
                break;
            case R.id.iv_setting /* 2131365402 */:
                gotoActivityByDeviceIdMD5(BulbSettingsActivity.class, this.B);
                break;
            case R.id.iv_timer /* 2131365489 */:
            case R.id.tv_timer /* 2131370132 */:
                gotoActivityByDeviceIdMD5(TimerActivity.class, this.B);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_bulb_detail);
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.ll_toolbar));
        this.B = getIntent().getStringExtra("device_id_md5");
        this.H = (BulbDetailViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.B)).get(BulbDetailViewModel.class);
        yh();
        Mh();
        Ih();
        uo.i.z();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        ThingNextEventView thingNextEventView = this.f49441y;
        if (thingNextEventView != null) {
            thingNextEventView.g();
        }
        LightBulbView lightBulbView = this.f49435q;
        if (lightBulbView != null) {
            lightBulbView.o();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.H.e0();
        this.H.d0();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.H.c0();
        this.H.b0();
        this.H.M();
        this.H.R();
        Gh();
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
    public void wc(int i11, boolean z11) {
        this.H.Y(i11);
        if (z11) {
            uo.i.U(this.B, i11);
        }
    }

    class c implements ScrollLayout.f {
        c() {
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void a(ScrollLayout.Status status) {
            if (status == ScrollLayout.Status.OPENED) {
                BulbDetailActivity.this.f49427d.setImageResource(R.mipmap.ic_pull_up);
            } else if (status == ScrollLayout.Status.CLOSED) {
                BulbDetailActivity.this.f49427d.setImageResource(R.mipmap.ic_pull_down);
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
