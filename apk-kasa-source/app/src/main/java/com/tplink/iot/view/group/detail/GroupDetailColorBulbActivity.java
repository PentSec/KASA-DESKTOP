package com.tplink.iot.view.group.detail;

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
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.base.LocationPrepareActivity;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.viewmodel.group.GroupDetailViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog;
import com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog;
import com.tplink.libbaseui.base.widget.BulbPresetsView;
import com.tplink.libbaseui.base.widget.colorbulb.ColorPresetView;
import com.tplink.libbaseui.base.widget.colorbulb.SimpleTextSwitcher;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBgAnimView;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.EditPresetRule;
import com.yinglan.scrolllayout.ScrollLayout;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GroupDetailColorBulbActivity extends BaseActivity implements View.OnClickListener, LightBulbView.d, EditColorBulbPresetDialog.b, EditAutoDialog.a {
    private GroupDetailDeviceListFragment H;
    private GroupInfo I;
    private List<String> L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f50327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f50328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f50329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CardView f50330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f50331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f50332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f50333g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f50334i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SimpleTextSwitcher f50335k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LightBulbView f50336o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BulbPresetsView f50337p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ColorPresetView f50338q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f50339r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TPSwitchCompat f50340s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ScrollLayout f50341v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f50342w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f50343x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f50344y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private GroupDetailViewModel f50345z;
    private EditColorBulbPresetDialog A = null;
    private EditAutoDialog B = null;
    private ColorPresetView.a M = new f();

    class b implements BulbPresetsView.c {
        b() {
        }

        @Override // com.tplink.libbaseui.base.widget.BulbPresetsView.c
        public void a(int i11) {
            GroupDetailColorBulbActivity.this.wc(i11, false);
        }
    }

    class c implements TPSwitchCompat.a {
        c() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                GroupDetailColorBulbActivity.this.f50345z.v(GroupDetailColorBulbActivity.this.f50344y, z11);
            }
        }
    }

    class d implements Observer<List<GroupInfo>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            GroupInfo groupInfoG = GroupDetailColorBulbActivity.this.f50345z.G(list, GroupDetailColorBulbActivity.this.f50344y);
            if (groupInfoG != null) {
                GroupDetailColorBulbActivity.this.I = groupInfoG;
                GroupDetailColorBulbActivity.this.Hh();
                GroupDetailColorBulbActivity.this.Gh();
                GroupDetailColorBulbActivity.this.Fh();
            }
        }
    }

    class e implements Observer<Integer> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            if (num != null && num.intValue() == 0) {
                f0.j();
                GroupDetailColorBulbActivity.this.rh();
            } else if (num == null || num.intValue() != 30) {
                f0.j();
                f0.A(GroupDetailColorBulbActivity.this, R.string.operation_failed_try_again);
            } else {
                f0.j();
                f0.F(GroupDetailColorBulbActivity.this, R.string.get_location_info_failed_tips);
            }
        }
    }

    class f implements ColorPresetView.a {
        f() {
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorPresetView.a
        public void W() {
            GroupDetailColorBulbActivity.this.ph();
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorPresetView.a
        public void a() {
            GroupDetailColorBulbActivity.this.zh();
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorPresetView.a
        public void b(int i11, LightStateBean lightStateBean) {
            GroupDetailColorBulbActivity.this.f50345z.d0(GroupDetailColorBulbActivity.this.f50344y, lightStateBean);
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorPresetView.a
        public void c(int i11, int i12, LightStateBean lightStateBean) {
            GroupDetailColorBulbActivity.this.Ah(i11, lightStateBean);
        }
    }

    class g implements TPMaterialDialogV2.d {
        g() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            GroupDetailColorBulbActivity.this.qh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ah(int i11, LightStateBean lightStateBean) {
        if (getSupportFragmentManager().findFragmentByTag("EditColorBulbPresetDialog") != null) {
            return;
        }
        EditColorBulbPresetDialog editColorBulbPresetDialogWc = EditColorBulbPresetDialog.Wc(true, i11, lightStateBean);
        this.A = editColorBulbPresetDialogWc;
        editColorBulbPresetDialogWc.show(getSupportFragmentManager(), "EditColorBulbPresetDialog");
        this.A.Zc(this);
    }

    private void Bh() {
        this.f50327a.setImageResource(2131234076);
        this.f50328b.setImageDrawable(getResources().getDrawable(R.mipmap.ic_setting_white));
        this.f50331e.setTextColor(getResources().getColor(R.color.white));
        this.f50332f.setTextColor(getResources().getColor(R.color.white));
        this.f50332f.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.mipmap.ic_location_gray, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f50334i.setVisibility(4);
    }

    private void Ch() {
        this.f50327a.setImageResource(2131233293);
        this.f50328b.setImageDrawable(getResources().getDrawable(R.mipmap.ic_setting_black));
        this.f50331e.setTextColor(getResources().getColor(R.color.common_iot_dark_black));
        this.f50332f.setTextColor(getResources().getColor(R.color.common_iot_dark_black));
        this.f50332f.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.mipmap.ic_location_black, null), (Drawable) null, (Drawable) null, (Drawable) null);
        if (!xh()) {
            this.f50334i.setVisibility(4);
            return;
        }
        this.f50334i.setVisibility(4);
        Number number = (Number) this.I.getStateDesired().get("color_temp");
        if (number == null || number.intValue() == 0) {
            return;
        }
        this.f50334i.setVisibility(0);
        this.f50334i.setText(number + "K");
    }

    private void Dh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.set_sunrise_sunset_limit_same_network_tips)).setCancelable(false).c(false).l(R.string.action_no, R.color.common_iot_light_black, null).o(R.string.action_yes, R.color.common_iot_main_blue, new g()).g(8, 8).create().show();
    }

    private void Eh() {
        this.f50345z.H().observe(this, new d());
        this.f50345z.K().observe(this, new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh() {
        GroupInfo groupInfo = this.I;
        if (groupInfo == null) {
            return;
        }
        this.f50331e.setText(t.d(this, groupInfo.getName()));
        String strA = t.a(this.I);
        if (TextUtils.isEmpty(strA)) {
            this.f50332f.setVisibility(8);
        } else {
            this.f50332f.setVisibility(0);
            this.f50332f.setText(strA);
        }
        this.f50340s.setChecked(this.I.getCommon() == null ? false : this.I.getCommon().booleanValue());
        this.f50333g.setText(String.valueOf(this.f50345z.B(this.I)));
        this.f50340s.setEnabled(true);
        this.f50343x.setAlpha(1.0f);
        this.f50331e.setEnabled(true);
        this.f50332f.setEnabled(true);
        this.f50342w.setEnabled(true);
        this.f50342w.setAlpha(1.0f);
        this.f50330d.setVisibility(g80.e.B(this.I) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gh() {
        if (this.I == null) {
            return;
        }
        if (xh()) {
            this.f50338q.setColorPresets(g80.e.f(this.I), true);
            this.f50339r.setVisibility(0);
            this.f50337p.setVisibility(8);
            return;
        }
        this.f50337p.setPresets(g80.e.c(this.I));
        this.f50337p.setVisibility(0);
        this.f50339r.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh() {
        if (this.I != null) {
            this.f50336o.setStatusAndBrightness(g80.e.x(this.I), g80.e.b(this.I), xh() ? g80.e.e(this.I, true) : com.tplink.iot.Utils.iot.a.i());
            if (g80.e.x(this.I)) {
                Ch();
            } else {
                Bh();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph() {
        GroupInfo groupInfo = this.I;
        if (groupInfo == null) {
            return;
        }
        List<String> listJ = this.f50345z.J(groupInfo);
        this.L = listJ;
        if (listJ == null || listJ.isEmpty()) {
            rh();
        } else {
            Dh();
        }
    }

    private String th() {
        return g80.e.i(this.I);
    }

    private void uh() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (this.H == null) {
            this.H = GroupDetailDeviceListFragment.rh(this.f50344y);
        }
        if (this.H.isAdded()) {
            fragmentTransactionBeginTransaction.show(this.H);
        } else {
            fragmentTransactionBeginTransaction.add(R.id.ll_rules, this.H, "Group_Device_List");
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private void vh() {
        this.f50338q.setOnColorPresetCheckedListener(this.M);
        this.f50337p.setOnPresetItemCheckListener(new b());
        this.f50340s.setOnSwitchCheckedChangeListener(new c());
    }

    private void wh() {
        LightBgAnimView lightBgAnimView = (LightBgAnimView) findViewById(R.id.color_bulb_bg_anim_view);
        this.f50327a = (ImageView) findViewById(R.id.iv_back);
        this.f50328b = (ImageView) findViewById(R.id.iv_setting);
        this.f50331e = (TextView) findViewById(R.id.tv_name);
        this.f50334i = (TextView) findViewById(R.id.tv_color_temp_value);
        CardView cardView = (CardView) findViewById(R.id.card_part_offline);
        this.f50330d = cardView;
        cardView.setVisibility(8);
        this.f50332f = (TextView) findViewById(R.id.tv_location);
        this.f50335k = (SimpleTextSwitcher) findViewById(R.id.text_switcher);
        this.f50336o = (LightBulbView) findViewById(R.id.bulb_view);
        View viewFindViewById = findViewById(R.id.fl_preset);
        this.f50337p = (BulbPresetsView) findViewById(R.id.rg_common_brightness);
        this.f50338q = (ColorPresetView) findViewById(R.id.color_preset_view);
        this.f50339r = findViewById(R.id.color_preset_scroll_view);
        View viewFindViewById2 = findViewById(R.id.ll_rules);
        this.f50340s = (TPSwitchCompat) findViewById(R.id.switch_button);
        this.f50341v = (ScrollLayout) findViewById(R.id.scroll_down_layout);
        this.f50343x = findViewById(R.id.rl_common_device);
        this.f50342w = findViewById(R.id.item_group_settings);
        this.f50333g = (TextView) findViewById(R.id.tv_person);
        this.f50329c = (ImageView) findViewById(R.id.iv_pull_up_down);
        uh();
        this.f50336o.l(lightBgAnimView, viewFindViewById, this.f50335k);
        this.f50341v.setMinOffset(com.tplink.libbaseui.base.utils.e.a(this, 50.0f) + com.tplink.iot.view.quicksetup.base.j.E(this));
        this.f50341v.setOnScrollChangedListener(new a());
        viewFindViewById2.post(new Runnable() { // from class: com.tplink.iot.view.group.detail.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f50409a.yh();
            }
        });
        this.f50336o.setOnBulbOperationListener(this);
        this.f50327a.setOnClickListener(this);
        this.f50328b.setOnClickListener(this);
        findViewById(R.id.iv_pull_up_down).setOnClickListener(this);
        this.f50342w.setOnClickListener(this);
        vh();
    }

    private boolean xh() {
        return t.g(this.I);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh() {
        int measuredHeight = findViewById(R.id.root).getMeasuredHeight() - this.f50341v.getScreenHeight();
        int iA = com.tplink.iot.Utils.j.a(this, 90.0f);
        int measuredHeight2 = this.f50329c.getMeasuredHeight();
        if (iA > 0 && measuredHeight2 > 0) {
            this.f50341v.setMaxOffset((iA + measuredHeight2) - measuredHeight);
            this.f50341v.setToOpen();
        }
        int i11 = iA + measuredHeight2;
        View viewFindViewById = findViewById(R.id.content_scroll_view);
        if (((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).bottomMargin < i11) {
            ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).bottomMargin = i11;
            viewFindViewById.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zh() {
        if (getSupportFragmentManager().findFragmentByTag("EditAutoDialog") != null) {
            return;
        }
        EditAutoDialog editAutoDialogTc = EditAutoDialog.Tc(th());
        this.B = editAutoDialogTc;
        editAutoDialogTc.show(getSupportFragmentManager(), (String) null);
        this.B.Vc(this);
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
    public void R7(boolean z11) {
        this.f50345z.Y(this.f50344y, z11);
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog.b
    public void U0(int i11, LightStateBean lightStateBean) {
        EditPresetRule editPresetRule = new EditPresetRule();
        editPresetRule.setIndex(i11);
        editPresetRule.setState(lightStateBean);
        this.f50345z.z(this.I, editPresetRule);
        this.f50345z.d0(this.f50344y, lightStateBean);
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
    public void b5(int i11) {
        this.f50335k.a(true, i11, false);
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog.a
    public void c9(String str) {
        this.f50345z.Q(this.f50344y, new AutoLightBean(true, str));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 200 && m00.a.a(this)) {
            sh();
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.item_group_settings /* 2131364746 */:
                GroupEditDeviceListActivity.ph(this, this.f50344y);
                break;
            case R.id.iv_back /* 2131364962 */:
                onBackPressed();
                break;
            case R.id.iv_pull_up_down /* 2131365267 */:
                if (this.f50341v.getCurrentStatus() == ScrollLayout.Status.CLOSED) {
                    this.f50341v.o();
                } else if (this.f50341v.getCurrentStatus() == ScrollLayout.Status.OPENED) {
                    this.f50341v.m();
                }
                break;
            case R.id.iv_setting /* 2131365402 */:
                GroupBulbSettingsActivity.qh(this, this.f50344y);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_group_detail_color_bulb);
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.ll_toolbar));
        this.f50344y = getIntent().getStringExtra(FirebaseAnalytics.Param.GROUP_ID);
        this.f50345z = (GroupDetailViewModel) ViewModelProviders.of(this).get(GroupDetailViewModel.class);
        wh();
        Eh();
        uo.i.z();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        LightBulbView lightBulbView = this.f50336o;
        if (lightBulbView != null) {
            lightBulbView.o();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f50345z.E(this.f50344y);
    }

    public void qh() {
        if (m00.a.a(this)) {
            sh();
        } else {
            startActivityForResult(new Intent(this, (Class<?>) LocationPrepareActivity.class), 200);
        }
    }

    public void rh() {
        this.f50338q.d();
        this.f50345z.Q(this.f50344y, new AutoLightBean(true, th()));
        zh();
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditColorBulbPresetDialog.b
    public void s9(LightStateBean lightStateBean) {
        this.f50345z.d0(this.f50344y, lightStateBean);
    }

    public void sh() {
        List<String> list = this.L;
        if (list == null || list.isEmpty()) {
            return;
        }
        f0.w(this);
        this.f50345z.W(this.L, new AutoLightBean(true, th()));
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView.d
    public void wc(int i11, boolean z11) {
        this.f50345z.R(this.f50344y, i11);
    }

    class a implements ScrollLayout.f {
        a() {
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void a(ScrollLayout.Status status) {
            if (status == ScrollLayout.Status.OPENED) {
                GroupDetailColorBulbActivity.this.f50329c.setImageResource(R.mipmap.ic_pull_up);
            } else if (status == ScrollLayout.Status.CLOSED) {
                GroupDetailColorBulbActivity.this.f50329c.setImageResource(R.mipmap.ic_pull_down);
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
