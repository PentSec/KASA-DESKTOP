package com.tplink.iot.view.colorbulb;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.e;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.base.BaseLocationActivity;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.iot.view.colorbulb.effect.LightEffectConfigActivity;
import com.tplink.iot.view.colorbulb.settings.ColorBulbSettingsActivity;
import com.tplink.iot.view.deviceshare.ShareDeviceUserListActivity;
import com.tplink.iot.view.feature.AwayModeActivity;
import com.tplink.iot.view.feature.ScheduleListActivity;
import com.tplink.iot.view.feature.TimerActivity;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.view.feedback.HelpAndFeedbackActivity;
import com.tplink.iot.viewmodel.iotbulb.BulbDetailViewModel;
import com.tplink.iot.viewmodel.iotbulb.LightEffectViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog;
import com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog;
import com.tplink.libbaseui.base.widget.WaveView;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;
import com.tplink.libbaseui.base.widget.colorbulb.ColorPointView;
import com.tplink.libbaseui.base.widget.colorbulb.ColorPresetView;
import com.tplink.libbaseui.base.widget.colorbulb.DetailBottomRuleViewV2;
import com.tplink.libbaseui.base.widget.colorbulb.SimpleTextSwitcher;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBgAnimView;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.bulb.IoTBulbDevice;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.result.BulbNextEvent;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.EditPresetRule;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.yinglan.scrolllayout.ScrollLayout;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ColorBulbDetailActivity extends BaseLocationActivity implements View.OnClickListener, LightBulbView.d, EditColorBulbPresetDialog.b, EditAutoDialog.a, DetailBottomRuleViewV2.a {
    private View A;
    private View B;
    private ThingNextEventView H;
    private ThingUsageView I;
    private LottieAnimationView L;
    private DetailBottomRuleViewV2 M;
    private View P;
    private View Q;
    private ViewGroup V1;
    private View W;
    private String X;
    private BulbDetailViewModel Y;
    private LightEffectViewModel Z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LightBgAnimView f49728b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private BaseALIoTDevice f49729b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private View f49730b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f49731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f49732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f49733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f49734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f49735g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CardView f49736i;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private View f49738i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CardView f49739k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f49740o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f49741p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private IoTBulbDevice f49742p0;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private WaveView f49744p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f49745q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f49746r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f49747s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private SimpleTextSwitcher f49748v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private List<LightStateBean> f49749v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private ColorPointView f49750v2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private LightBulbView f49751w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ColorPresetView f49752x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private TextView f49754x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TPSwitchCompat f49755y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private String f49756y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private RelativeLayout.LayoutParams f49757y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ScrollLayout f49758z;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private EditColorBulbPresetDialog f49737i1 = null;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private EditAutoDialog f49743p1 = null;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private boolean f49753x1 = false;
    private ColorPresetView.a M1 = new d();
    private int V2 = 0;

    class a implements Observer<p20.a<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable p20.a<Boolean> aVar) {
            Boolean boolA = aVar != null ? aVar.a() : null;
            if (boolA != null) {
                ColorBulbDetailActivity.this.ri(boolA.booleanValue());
            }
        }
    }

    class b implements Observer<zy.n<CloudConnectStateResult>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<CloudConnectStateResult> nVar) {
            if (nVar == null || nVar.b() != 0) {
                return;
            }
            ColorBulbDetailActivity.this.bi(nVar.a());
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect rect = new Rect();
            ColorBulbDetailActivity.this.f49752x.getGlobalVisibleRect(rect);
            ColorBulbDetailActivity.this.ci(rect.left + og0.b.a(ColorBulbDetailActivity.this, 90.0d), rect.top - og0.b.a(ColorBulbDetailActivity.this, 18.0d));
        }
    }

    class d implements ColorPresetView.a {
        d() {
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorPresetView.a
        public void W() {
            ColorBulbDetailActivity colorBulbDetailActivity = ColorBulbDetailActivity.this;
            colorBulbDetailActivity.fh(colorBulbDetailActivity.X);
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorPresetView.a
        public void a() {
            ColorBulbDetailActivity.this.ei();
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorPresetView.a
        public void b(int i11, LightStateBean lightStateBean) {
            ColorBulbDetailActivity.this.Y.a0(lightStateBean);
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorPresetView.a
        public void c(int i11, int i12, LightStateBean lightStateBean) {
            ColorBulbDetailActivity.this.fi(i11, lightStateBean);
            uo.i.s(ColorBulbDetailActivity.this.X, lightStateBean);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LightStateBean f49763a;

        e(LightStateBean lightStateBean) {
            this.f49763a = lightStateBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect rect = new Rect();
            ColorBulbDetailActivity.this.f49752x.getGlobalVisibleRect(rect);
            ColorBulbDetailActivity.this.gi(rect.left + og0.b.a(ColorBulbDetailActivity.this, 90.0d), rect.top - og0.b.a(ColorBulbDetailActivity.this, 18.0d), com.tplink.libbaseui.base.utils.b.a(this.f49763a.getHue(), this.f49763a.getSaturation()));
        }
    }

    class f implements View.OnTouchListener {
        f() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f49766a;

        g(TextView textView) {
            this.f49766a = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ColorBulbDetailActivity.this.f49750v2.b()) {
                ColorBulbDetailActivity.this.Oh();
                return;
            }
            this.f49766a.setText(R.string.action_got_it);
            ColorBulbDetailActivity.this.f49754x2.setText(R.string.detail_page_guide_preset_tips2);
            ColorBulbDetailActivity.this.f49750v2.setSelectedStatus(true);
        }
    }

    class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f49768a;

        h(TextView textView) {
            this.f49768a = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ColorBulbDetailActivity.this.V2 != 0) {
                ColorBulbDetailActivity.this.Oh();
                ColorBulbDetailActivity.this.f49752x.b();
                return;
            }
            ColorBulbDetailActivity.this.f49750v2.setSelectedStatus(true);
            this.f49768a.setText(R.string.action_got_it);
            ColorBulbDetailActivity.this.f49754x2.setText(R.string.detail_page_guide_preset_tips2);
            ColorBulbDetailActivity.this.f49752x.b();
            ColorBulbDetailActivity.Fh(ColorBulbDetailActivity.this);
        }
    }

    class j implements ThingNextEventView.d {
        j() {
        }

        @Override // com.tplink.libbaseui.base.widget.businessview.ThingNextEventView.d
        public void a() {
            ColorBulbDetailActivity.this.Y.W();
        }
    }

    class k implements TPSwitchCompat.a {
        k() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                ColorBulbDetailActivity.this.Y.z(z11);
                uo.i.G(ColorBulbDetailActivity.this.X, z11);
            }
        }
    }

    class l implements Observer<IoTBulbDevice> {
        l() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable IoTBulbDevice ioTBulbDevice) {
            ColorBulbDetailActivity.this.f49742p0 = ioTBulbDevice;
            ColorBulbDetailActivity colorBulbDetailActivity = ColorBulbDetailActivity.this;
            colorBulbDetailActivity.ti(colorBulbDetailActivity.f49742p0);
            ColorBulbDetailActivity.this.f49752x.setColorTempRange(ioTBulbDevice.getColorTempRange());
        }
    }

    class m implements Observer<List<LightStateBean>> {
        m() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<LightStateBean> list) {
            ColorBulbDetailActivity.this.si(list);
        }
    }

    class n implements Observer<BulbNextEvent> {
        n() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable BulbNextEvent bulbNextEvent) {
            ColorBulbDetailActivity.this.H.s(bulbNextEvent, ColorBulbDetailActivity.this.Y.K());
        }
    }

    class o implements Observer<ThingUsage> {
        o() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingUsage thingUsage) {
            ColorBulbDetailActivity.this.I.o(thingUsage);
            uo.i.A(ColorBulbDetailActivity.this.X, thingUsage);
        }
    }

    class p implements Observer<BaseALIoTDevice> {
        p() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable BaseALIoTDevice baseALIoTDevice) {
            ColorBulbDetailActivity.this.qi(baseALIoTDevice);
        }
    }

    class q implements Observer<ThingFirmware> {
        q() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingFirmware thingFirmware) {
            ColorBulbDetailActivity.this.f49734f.setVisibility((thingFirmware == null || !thingFirmware.isNeedToUpgrade()) ? 8 : 0);
        }
    }

    static /* synthetic */ int Fh(ColorBulbDetailActivity colorBulbDetailActivity) {
        int i11 = colorBulbDetailActivity.V2;
        colorBulbDetailActivity.V2 = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Oh() {
        WaveView waveView = this.f49744p2;
        if (waveView != null) {
            waveView.k();
        }
        View view = this.f49730b2;
        if (view != null) {
            this.V1.removeView(view);
            this.f49730b2 = null;
        }
    }

    private String Ph() {
        IoTBulbDevice ioTBulbDevice = this.f49742p0;
        return ioTBulbDevice != null ? ioTBulbDevice.getAutoMode() : AutoLightBean.MODE_LIGHT_TRACK;
    }

    private int Qh() {
        BaseALIoTDevice baseALIoTDevice = this.f49729b1;
        if (baseALIoTDevice == null || baseALIoTDevice.getDeviceManagerInfo() == null || this.f49729b1.getDeviceManagerInfo().getUserInfo() == null || this.f49729b1.getDeviceManagerInfo().getUserInfo().size() <= 1) {
            return 0;
        }
        return this.f49729b1.getDeviceManagerInfo().getUserInfo().size() - 1;
    }

    private void Rh() {
        if (this.f49729b1 != null) {
            HelpAndFeedbackActivity.kh(this, com.tplink.libbaseui.base.core.i.a() + getString(R.string.bulb_param) + kt.d.a(), getString(R.string.iot_bulbs), this.f49729b1.getDeviceType(), this.f49729b1.getDeviceModel(), EnumFeedbackCategory.BULB);
        }
    }

    private void Sh() {
        this.f49752x.setOnColorPresetCheckedListener(this.M1);
        this.f49755y.setOnSwitchCheckedChangeListener(new k());
    }

    private void Th() {
        this.f49728b = (LightBgAnimView) findViewById(R.id.color_bulb_bg_anim_view);
        this.f49747s = (TextView) findViewById(R.id.tv_light_effect_name);
        this.f49732d = (ImageView) findViewById(R.id.iv_back);
        this.f49733e = (ImageView) findViewById(R.id.iv_setting);
        this.f49734f = (ImageView) findViewById(R.id.iv_red_point);
        this.f49736i = (CardView) findViewById(R.id.card_local_only);
        this.f49739k = (CardView) findViewById(R.id.card_user_device);
        this.f49740o = (TextView) findViewById(R.id.tv_name);
        this.f49741p = (TextView) findViewById(R.id.tv_location);
        this.f49745q = (TextView) findViewById(R.id.tv_color_temp_value);
        this.f49748v = (SimpleTextSwitcher) findViewById(R.id.text_switcher);
        this.f49751w = (LightBulbView) findViewById(R.id.bulb_view);
        this.f49752x = (ColorPresetView) findViewById(R.id.color_preset_view);
        this.P = findViewById(R.id.view_white_stub);
        this.f49755y = (TPSwitchCompat) findViewById(R.id.switch_button);
        this.f49758z = (ScrollLayout) findViewById(R.id.scroll_down_layout);
        this.B = findViewById(R.id.rl_common_device);
        this.A = findViewById(R.id.item_device_share);
        this.f49746r = (TextView) findViewById(R.id.tv_person);
        this.f49735g = (ImageView) findViewById(R.id.iv_pull_up_down);
        this.f49731c = findViewById(R.id.ll_rules);
        this.f49751w.l(this.f49728b, null, this.f49748v);
        int iA = com.tplink.libbaseui.base.utils.e.a(this, 50.0f) + com.tplink.iot.view.quicksetup.base.j.E(this);
        ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
        layoutParams.height = iA;
        this.P.setLayoutParams(layoutParams);
        this.f49758z.setMinOffset(iA);
        this.f49758z.setOnScrollChangedListener(new i());
        this.f49731c.post(new Runnable() { // from class: av.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f862a.Xh();
            }
        });
        ThingNextEventView thingNextEventView = (ThingNextEventView) findViewById(R.id.next_event_view);
        this.H = thingNextEventView;
        thingNextEventView.setOnNextEventCallback(new j());
        this.I = (ThingUsageView) findViewById(R.id.device_usage_view);
        this.Q = findViewById(R.id.layout_light_normal);
        this.W = findViewById(R.id.layout_light_effect);
        this.L = (LottieAnimationView) findViewById(R.id.lottie_animation_view);
        DetailBottomRuleViewV2 detailBottomRuleViewV2 = (DetailBottomRuleViewV2) findViewById(R.id.bottom_rule_view_v2);
        this.M = detailBottomRuleViewV2;
        detailBottomRuleViewV2.setSupportLightEffect(this.Y.T());
        this.M.setOnBottomRuleClickListener(this);
        findViewById(R.id.tv_exit_light_effect).setOnClickListener(this);
        findViewById(R.id.tv_edit_light_effect_scene).setOnClickListener(this);
        this.f49751w.setOnBulbOperationListener(this);
        this.f49732d.setOnClickListener(this);
        this.f49733e.setOnClickListener(this);
        this.f49736i.setOnClickListener(this);
        findViewById(R.id.iv_pull_up_down).setOnClickListener(this);
        this.A.setOnClickListener(this);
        findViewById(R.id.item_faq_feedback).setOnClickListener(this);
        Sh();
    }

    private boolean Uh() {
        ALIoTDevice aLIoTDeviceB = so.a.b(this.X);
        return this.Y.S() ? aLIoTDeviceB != null && aLIoTDeviceB.getThingDevice() == null : aLIoTDeviceB != null && aLIoTDeviceB.getCloudIoTDevice() == null;
    }

    private boolean Vh() {
        ALIoTDevice aLIoTDeviceB = so.a.b(this.X);
        return aLIoTDeviceB != null && aLIoTDeviceB.getThingDevice() == null;
    }

    private boolean Wh() {
        BaseALIoTDevice baseALIoTDevice = this.f49729b1;
        return baseALIoTDevice != null && baseALIoTDevice.isUserRoleTypeDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Xh() {
        int measuredHeight = findViewById(R.id.root).getMeasuredHeight() - this.f49758z.getScreenHeight();
        int measuredHeight2 = this.f49731c.getMeasuredHeight();
        int measuredHeight3 = this.f49735g.getMeasuredHeight();
        if (measuredHeight2 > 0 && measuredHeight3 > 0) {
            this.f49758z.setMaxOffset((measuredHeight2 + measuredHeight3) - measuredHeight);
            this.f49758z.setToOpen();
        }
        int i11 = measuredHeight2 + measuredHeight3;
        if (((ViewGroup.MarginLayoutParams) this.Q.getLayoutParams()).bottomMargin < i11) {
            ((ViewGroup.MarginLayoutParams) this.Q.getLayoutParams()).bottomMargin = i11;
            this.Q.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Yh(List list) {
        this.f49747s.setText(this.Z.B(this.f49756y1));
        this.M.setLightEffectListNames(this.Z.B("L1"), this.Z.A("L1"), this.Z.B("L2"), this.Z.A("L2"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.Y.c0();
        }
    }

    public static void ai(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) ColorBulbDetailActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bi(CloudConnectStateResult cloudConnectStateResult) {
        if (cloudConnectStateResult == null) {
            return;
        }
        ri(cloudConnectStateResult.getStatus() == 0);
        this.f49736i.post(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ci(int i11, int i12) {
        View view = this.f49730b2;
        if (view != null) {
            RelativeLayout.LayoutParams layoutParams = this.f49757y2;
            layoutParams.leftMargin = i11;
            layoutParams.topMargin = i12;
            this.V1.removeView(view);
            this.V1.addView(this.f49730b2);
        }
    }

    private void di() {
        if (this.f49736i.getVisibility() == 0) {
            ki();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ei() {
        EditAutoDialog editAutoDialog = this.f49743p1;
        if (editAutoDialog == null || !editAutoDialog.isVisible()) {
            EditAutoDialog editAutoDialogTc = EditAutoDialog.Tc(Ph());
            this.f49743p1 = editAutoDialogTc;
            editAutoDialogTc.show(getSupportFragmentManager(), (String) null);
            this.f49743p1.Vc(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fi(int i11, LightStateBean lightStateBean) {
        EditColorBulbPresetDialog editColorBulbPresetDialog = this.f49737i1;
        if (editColorBulbPresetDialog == null || !editColorBulbPresetDialog.isVisible()) {
            int[] iArrG = com.tplink.libbaseui.base.utils.b.g(this.f49729b1);
            if (com.tplink.libbaseui.base.utils.b.i(iArrG)) {
                this.f49737i1 = EditColorBulbPresetDialog.Yc(true, i11, lightStateBean, true, iArrG[0], iArrG[1]);
            } else {
                this.f49737i1 = EditColorBulbPresetDialog.Wc(true, i11, lightStateBean);
            }
            this.f49737i1.show(getSupportFragmentManager(), "EditColorBulbPresetDialog");
            this.f49737i1.Zc(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gi(int i11, int i12, int i13) {
        this.V1 = (ViewGroup) findViewById(android.R.id.content);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_color_bulb_guide_page, (ViewGroup) null);
        this.f49730b2 = viewInflate;
        this.f49750v2 = (ColorPointView) viewInflate.findViewById(R.id.guide_color_point);
        WaveView waveView = (WaveView) this.f49730b2.findViewById(R.id.wave_view);
        this.f49744p2 = waveView;
        waveView.setColor(getResources().getColor(R.color.white));
        this.f49738i2 = this.f49730b2.findViewById(R.id.rl_top);
        this.f49754x2 = (TextView) this.f49730b2.findViewById(R.id.tv_guide_tips);
        TextView textView = (TextView) this.f49730b2.findViewById(R.id.btn_skip);
        this.f49750v2.setColorPointColor(i13, -1, -1);
        this.V1.addView(this.f49730b2, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f49738i2.getLayoutParams();
        this.f49757y2 = layoutParams;
        layoutParams.leftMargin = i11;
        layoutParams.topMargin = i12;
        this.f49744p2.setDuration(1800L);
        this.f49744p2.j();
        this.f49730b2.setOnTouchListener(new f());
        textView.setOnClickListener(new g(textView));
        this.f49750v2.setOnClickListener(new h(textView));
    }

    private void hi() {
        List<LightStateBean> list;
        if (r10.d.H0().Q() || this.f49753x1 || !this.f49751w.getOnStatus() || (list = this.f49749v1) == null || list.size() < 2) {
            return;
        }
        r10.d.H0().x1(true);
        this.f49752x.post(new e(this.f49749v1.get(1)));
    }

    private void ii() {
        this.f49728b.setLightEffectOn(true);
        this.Q.setVisibility(8);
        this.W.setVisibility(0);
        this.f49747s.setText(this.Z.B(this.f49756y1));
        this.f49732d.setImageResource(2131234076);
        this.f49733e.setImageDrawable(getResources().getDrawable(R.mipmap.ic_setting_white));
        this.f49740o.setTextColor(getResources().getColor(R.color.white));
        this.f49741p.setTextColor(getResources().getColor(R.color.white));
        this.f49741p.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.mipmap.ic_location_gray, null), (Drawable) null, (Drawable) null, (Drawable) null);
        ni();
    }

    private void ji() {
        ThingContext thingContextM1 = TPIoTClientManager.M1(this.X);
        if (thingContextM1 == null || thingContextM1.getIoTDevice() == null) {
            return;
        }
        if (thingContextM1.getIoTDevice().isUserRoleTypeDevice()) {
            this.f49739k.setVisibility(0);
        } else {
            this.f49739k.setVisibility(8);
            ki();
        }
    }

    private void ki() {
        if (so.a.d(this.X) && Uh()) {
            this.Y.I();
        } else {
            this.f49736i.setVisibility(8);
        }
    }

    private void li() {
        oi();
        this.Q.setVisibility(0);
        this.W.setVisibility(8);
        this.f49732d.setImageResource(2131234076);
        this.f49733e.setImageDrawable(getResources().getDrawable(R.mipmap.ic_setting_white));
        this.f49740o.setTextColor(getResources().getColor(R.color.white));
        this.f49741p.setTextColor(getResources().getColor(R.color.white));
        this.f49741p.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.mipmap.ic_location_gray, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f49745q.setVisibility(4);
        this.f49752x.a();
    }

    private void mi(IoTBulbDevice ioTBulbDevice) {
        oi();
        this.Q.setVisibility(0);
        this.W.setVisibility(8);
        this.f49732d.setImageResource(2131233293);
        this.f49733e.setImageDrawable(getResources().getDrawable(R.mipmap.ic_setting_black));
        this.f49740o.setTextColor(getResources().getColor(R.color.common_iot_dark_black));
        this.f49741p.setTextColor(getResources().getColor(R.color.common_iot_dark_black));
        this.f49741p.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.mipmap.ic_location_black, null), (Drawable) null, (Drawable) null, (Drawable) null);
        if (ioTBulbDevice == null || ioTBulbDevice.getColorTemp() == 0) {
            this.f49745q.setVisibility(4);
        } else {
            this.f49745q.setVisibility(0);
            if (n00.a.d(this)) {
                this.f49745q.setText(String.format("%s%d", "K", Integer.valueOf(ioTBulbDevice.getColorTemp())));
            } else {
                this.f49745q.setText(ioTBulbDevice.getColorTemp() + "K");
            }
        }
        this.f49752x.a();
    }

    private void ni() {
        try {
            this.L.setImageAssetsFolder("images/");
            com.airbnb.lottie.e eVarB = e.b.b(this, "light_effect_data.json");
            this.L.h();
            this.L.setProgress(0.0f);
            this.L.setComposition(eVarB);
            this.L.q();
            this.L.setVisibility(0);
        } catch (Exception unused) {
            Log.e("lottie", "load local lottie anim error");
        }
    }

    private void oi() {
        this.L.p();
    }

    private void pi() {
        this.Y.F().observe(this, new l());
        this.Y.J().observe(this, new m());
        this.Y.Q().observe(this, new n());
        this.Y.N().observe(this, new o());
        this.Y.C().observe(this, new p());
        this.Y.O().observe(this, new q());
        if (so.a.d(this.X)) {
            this.Y.G().observe(this, new a());
            this.Y.H().observe(this, new b());
        }
        this.Z.D().observe(this, new Observer() { // from class: av.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f863a.Yh((List) obj);
            }
        });
        this.Z.f58592d.observe(this, new Observer() { // from class: av.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f864a.Zh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qi(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        this.f49729b1 = baseALIoTDevice;
        this.f49740o.setText(com.tplink.iot.Utils.iot.q.g(this, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName()));
        String strO = com.tplink.iot.Utils.iot.q.o(this.f49729b1);
        if (TextUtils.isEmpty(strO)) {
            this.f49741p.setVisibility(8);
        } else {
            this.f49741p.setVisibility(0);
            this.f49741p.setText(strO);
        }
        this.f49755y.setChecked(this.f49729b1.isCommonDevice());
        this.f49746r.setText(String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(Qh())));
        this.A.setVisibility(Wh() ? 8 : 0);
        if (this.f49729b1.isSupportIoTCloud()) {
            this.f49755y.setEnabled(true);
            this.B.setAlpha(1.0f);
        } else {
            this.f49755y.setEnabled(false);
            this.B.setAlpha(0.5f);
        }
        if (!this.f49729b1.isSupportIoTCloud() || this.f49729b1.getCloudIoTDevice() == null || Wh()) {
            this.f49740o.setEnabled(false);
            this.f49741p.setEnabled(false);
            this.A.setEnabled(false);
            this.A.setAlpha(0.5f);
            return;
        }
        this.f49740o.setEnabled(true);
        this.f49741p.setEnabled(true);
        this.A.setEnabled(true);
        this.A.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ri(boolean z11) {
        if (!z11) {
            this.f49736i.setVisibility(Uh() ? 0 : 8);
        } else if (this.Y.S()) {
            this.f49736i.setVisibility(Vh() ? 0 : 8);
        } else {
            this.f49736i.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void si(List<LightStateBean> list) {
        this.f49749v1 = list;
        this.f49752x.setColorPresets(list, true);
        hi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ti(IoTBulbDevice ioTBulbDevice) {
        if (ioTBulbDevice != null) {
            this.f49756y1 = ioTBulbDevice.getDynamicLightEffectId();
            int iA = ioTBulbDevice.getColorTemp() == 0 ? com.tplink.libbaseui.base.utils.b.a(ioTBulbDevice.getHue(), ioTBulbDevice.getSaturation()) : com.tplink.libbaseui.base.utils.b.k(com.tplink.libbaseui.base.utils.b.g(this.f49729b1), ioTBulbDevice.getColorTemp());
            if (ioTBulbDevice.isDeviceOn() && ioTBulbDevice.isDynamicLightEffectEnable()) {
                ii();
                Oh();
            } else {
                if (ioTBulbDevice.isDeviceOn()) {
                    this.f49728b.setLightEffectOn(false);
                    this.f49751w.setStatusAndBrightness(ioTBulbDevice.isDeviceOn(), ioTBulbDevice.getBrightness(), iA);
                    mi(ioTBulbDevice);
                    hi();
                    return;
                }
                this.f49728b.setLightEffectOn(false);
                this.f49751w.setStatusAndBrightness(ioTBulbDevice.isDeviceOn(), ioTBulbDevice.getBrightness(), iA);
                li();
                Oh();
            }
        }
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
    public void R7(boolean z11) {
        this.Y.Z(z11);
        uo.i.e(this.X, z11);
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog.b
    public void U0(int i11, LightStateBean lightStateBean) {
        EditPresetRule editPresetRule = new EditPresetRule();
        editPresetRule.setIndex(i11);
        editPresetRule.setState(lightStateBean);
        this.Y.A(editPresetRule);
        this.Y.a0(lightStateBean);
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
    public void b5(int i11) {
        this.f49748v.a(true, i11, false);
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog.a
    public void c9(String str) {
        this.Y.X(new AutoLightBean(true, str));
    }

    @Override // com.tplink.iot.base.BaseLocationActivity
    public void hh() {
        this.f49752x.d();
        this.Y.X(new AutoLightBean(true, Ph()));
        ei();
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.DetailBottomRuleViewV2.a
    public void onBottomRuleClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.mode_schedule) {
            ScheduleListActivity.nh(this, this.X, true);
        }
        if (id2 == R.id.mode_timer) {
            TimerActivity.Sh(this, this.X);
            return;
        }
        switch (id2) {
            case R.id.mode_away /* 2131366505 */:
                gotoActivityByDeviceIdMD5(AwayModeActivity.class, this.X);
                break;
            case R.id.mode_breath /* 2131366506 */:
                this.Z.K("L2", true);
                break;
            case R.id.mode_direct /* 2131366507 */:
                this.Z.K("L1", true);
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.card_local_only /* 2131362881 */:
                CloudConnectGetStateActivity.qh(this, this.X);
                break;
            case R.id.item_device_share /* 2131364716 */:
                ShareDeviceUserListActivity.uh(this, this.X);
                uo.i.T();
                break;
            case R.id.item_faq_feedback /* 2131364732 */:
                Rh();
                uo.i.F();
                break;
            case R.id.iv_back /* 2131364962 */:
                onBackPressed();
                break;
            case R.id.iv_pull_up_down /* 2131365267 */:
                if (this.f49758z.getCurrentStatus() == ScrollLayout.Status.CLOSED) {
                    this.f49758z.setToOpen();
                } else if (this.f49758z.getCurrentStatus() == ScrollLayout.Status.OPENED) {
                    this.f49758z.setToClosed();
                }
                break;
            case R.id.iv_setting /* 2131365402 */:
                gotoActivityByDeviceIdMD5(ColorBulbSettingsActivity.class, this.X);
                break;
            case R.id.tv_edit_light_effect_scene /* 2131369242 */:
                if (!"L2".equals(this.f49756y1)) {
                    LightEffectConfigActivity.oh(this, this.X, "L1");
                } else {
                    LightEffectConfigActivity.oh(this, this.X, "L2");
                }
                break;
            case R.id.tv_exit_light_effect /* 2131369284 */:
                this.Z.K(null, false);
                break;
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_color_bulb_detail);
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.ll_toolbar));
        this.X = getIntent().getStringExtra("device_id_md5");
        this.Y = (BulbDetailViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.X)).get(BulbDetailViewModel.class);
        this.Z = (LightEffectViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.X)).get(LightEffectViewModel.class);
        Th();
        pi();
        ji();
        uo.i.z();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        ThingNextEventView thingNextEventView = this.H;
        if (thingNextEventView != null) {
            thingNextEventView.g();
        }
        LightBulbView lightBulbView = this.f49751w;
        if (lightBulbView != null) {
            lightBulbView.o();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.Y.e0();
        this.Y.d0();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.Y.c0();
        this.Y.b0();
        this.Y.M();
        this.Y.R();
        this.Y.D();
        if (this.Y.T()) {
            this.Z.C();
        }
        di();
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog.b
    public void s9(LightStateBean lightStateBean) {
        this.Y.a0(lightStateBean);
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
    public void wc(int i11, boolean z11) {
        this.Y.Y(i11);
        if (z11) {
            uo.i.U(this.X, i11);
        }
    }

    class i implements ScrollLayout.f {
        i() {
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void a(ScrollLayout.Status status) {
            if (status == ScrollLayout.Status.OPENED) {
                ColorBulbDetailActivity.this.f49735g.setImageResource(R.mipmap.ic_pull_up);
                ColorBulbDetailActivity.this.f49753x1 = false;
            } else if (status == ScrollLayout.Status.CLOSED) {
                ColorBulbDetailActivity.this.f49735g.setImageResource(R.mipmap.ic_pull_down);
                ColorBulbDetailActivity.this.f49753x1 = true;
            }
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void b(float f11) {
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void c(int i11) {
        }
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog.b
    public void a2(LightStateBean lightStateBean) {
    }
}
