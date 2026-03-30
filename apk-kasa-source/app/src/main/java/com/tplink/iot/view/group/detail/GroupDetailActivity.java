package com.tplink.iot.view.group.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.view.group.trv.GroupReportChooseTrvListActivity;
import com.tplink.iot.view.group.trv.GroupSmartControlSyncRecordActivity;
import com.tplink.iot.viewmodel.group.GroupDetailViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.viewmodel.KasaDataMigrationViewModel;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.yinglan.scrolllayout.ScrollLayout;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GroupDetailActivity extends BaseActivity implements View.OnClickListener {
    private String A;
    private GroupDetailViewModel B;
    private KasaDataMigrationViewModel H;
    private GroupDetailDeviceListFragment I;
    private GroupInfo L;
    private List<com.tplink.iot.view.group.detail.a> M;
    private String P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f50304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f50305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f50306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f50307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CardView f50308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f50309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f50310g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f50311i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f50312k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f50313o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f50314p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f50315q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TPSwitchCompat f50316r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ScrollLayout f50317s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f50318v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f50319w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ViewPager f50320x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private SlidingSelectorTabLayout f50321y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f50322z;

    class c implements TPSwitchCompat.a {
        c() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                GroupDetailActivity.this.B.v(GroupDetailActivity.this.A, z11);
            }
        }
    }

    class d implements Observer<List<GroupInfo>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            GroupInfo groupInfoG = GroupDetailActivity.this.B.G(list, GroupDetailActivity.this.A);
            if (groupInfoG != null) {
                GroupDetailActivity.this.L = groupInfoG;
                GroupDetailActivity.this.vh();
                GroupDetailActivity.this.Dh();
                boolean zG = f.g(groupInfoG);
                boolean zH = f.h(groupInfoG);
                GroupDetailActivity.this.f50322z.setVisibility((zG || zH) ? 0 : 8);
                GroupDetailActivity.this.f50313o.setVisibility(zG ? 0 : 8);
                GroupDetailActivity.this.f50314p.setVisibility(zH ? 0 : 8);
                GroupDetailActivity.this.f50315q.setVisibility(zH ? 0 : 8);
            }
        }
    }

    private void Ch() {
        this.B.H().observe(this, new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dh() {
        GroupInfo groupInfo = this.L;
        if (groupInfo == null) {
            return;
        }
        this.f50310g.setText(t.d(this, groupInfo.getName()));
        String strA = t.a(this.L);
        if (TextUtils.isEmpty(strA)) {
            this.f50311i.setVisibility(8);
        } else {
            this.f50311i.setVisibility(0);
            this.f50311i.setText(strA);
        }
        this.f50316r.setChecked(this.L.getCommon() != null ? this.L.getCommon().booleanValue() : false);
        this.f50312k.setText(String.valueOf(this.B.B(this.L)));
        this.f50316r.setEnabled(true);
        this.f50319w.setAlpha(1.0f);
        this.f50310g.setEnabled(true);
        this.f50311i.setEnabled(true);
        this.f50318v.setEnabled(true);
        this.f50318v.setAlpha(1.0f);
        zh();
    }

    private void rh() {
        GroupInfo groupInfo;
        if (!m.i() || (groupInfo = this.L) == null) {
            GroupLightingEffectsActivity.jh(this, this.A, true);
        } else {
            GroupLightingEffectsActivity.jh(this, this.A, f.c(groupInfo));
        }
    }

    private boolean sh(List<com.tplink.iot.view.group.detail.a> list, List<com.tplink.iot.view.group.detail.a> list2) {
        int size = list != null ? list.size() : 0;
        int size2 = list2 != null ? list2.size() : 0;
        if (size == size2 && size == 0) {
            return false;
        }
        if (size != size2) {
            return true;
        }
        for (int i11 = 0; i11 < size; i11++) {
            if (!list.get(i11).b().equals(list2.get(i11).b())) {
                return true;
            }
        }
        return false;
    }

    private void th() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (this.I == null) {
            this.I = GroupDetailDeviceListFragment.rh(this.A);
        }
        if (this.I.isAdded()) {
            fragmentTransactionBeginTransaction.show(this.I);
        } else {
            fragmentTransactionBeginTransaction.add(R.id.ll_rules, this.I, "Group_Device_List");
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private void uh() {
        this.f50316r.setOnSwitchCheckedChangeListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        List<com.tplink.iot.view.group.detail.a> listA = f.a(getApplicationContext(), this.L);
        if (sh(this.M, listA)) {
            this.M = listA;
            if (listA == null || listA.size() == 1) {
                this.f50321y.setVisibility(8);
            } else {
                this.f50321y.setVisibility(0);
            }
            GroupControlPagerAdapter groupControlPagerAdapter = new GroupControlPagerAdapter(getSupportFragmentManager(), this.A, listA);
            this.f50320x.setAdapter(groupControlPagerAdapter);
            this.f50320x.clearOnPageChangeListeners();
            this.f50320x.addOnPageChangeListener(new b());
            SlidingSelectorTabLayout slidingSelectorTabLayout = (SlidingSelectorTabLayout) findViewById(R.id.tab_layout);
            slidingSelectorTabLayout.setupWithViewPager(this.f50320x, false);
            for (int i11 = 0; i11 < slidingSelectorTabLayout.getTabCount(); i11++) {
                slidingSelectorTabLayout.v(i11).n(groupControlPagerAdapter.b(i11));
            }
            if (this.P == null) {
                this.P = listA.get(0).b();
                return;
            }
            int i12 = 0;
            while (i12 < listA.size() && !listA.get(i12).b().equals(this.P)) {
                i12++;
            }
            int i13 = i12 < listA.size() ? i12 : 0;
            this.f50320x.setCurrentItem(i13);
            this.P = slidingSelectorTabLayout.v(i13).e().toString();
        }
    }

    private void wh() {
        this.f50304a = (ImageView) findViewById(R.id.iv_back);
        this.f50305b = (ImageView) findViewById(R.id.iv_setting);
        this.f50307d = (ImageView) findViewById(R.id.iv_loading);
        this.f50310g = (TextView) findViewById(R.id.tv_name);
        CardView cardView = (CardView) findViewById(R.id.card_part_offline);
        this.f50308e = cardView;
        cardView.setVisibility(8);
        this.f50309f = (TextView) findViewById(R.id.tv_group_reminder);
        this.f50311i = (TextView) findViewById(R.id.tv_location);
        this.f50313o = (TextView) findViewById(R.id.tv_effects);
        this.f50314p = (TextView) findViewById(R.id.tv_smart_control);
        this.f50315q = (TextView) findViewById(R.id.tv_report);
        View viewFindViewById = findViewById(R.id.ll_rules);
        this.f50322z = findViewById(R.id.layout_effect);
        this.f50316r = (TPSwitchCompat) findViewById(R.id.switch_button);
        this.f50317s = (ScrollLayout) findViewById(R.id.scroll_down_layout);
        this.f50319w = findViewById(R.id.rl_common_device);
        this.f50318v = findViewById(R.id.item_group_settings);
        this.f50312k = (TextView) findViewById(R.id.tv_person);
        this.f50306c = (ImageView) findViewById(R.id.iv_pull_up_down);
        if (m.i()) {
            this.f50306c.setImageResource(R.drawable.ic_more_grey);
            this.f50306c.setBackgroundResource(R.color.transparent);
        } else {
            this.f50306c.setImageResource(R.mipmap.ic_pull_up);
            this.f50306c.setBackgroundResource(R.mipmap.bg_detail_arrow);
        }
        this.f50320x = (ViewPager) findViewById(R.id.viewpager);
        this.f50321y = (SlidingSelectorTabLayout) findViewById(R.id.tab_layout);
        vh();
        th();
        this.f50317s.setMinOffset(com.tplink.libbaseui.base.utils.e.a(this, 80.0f) + com.tplink.iot.view.quicksetup.base.j.E(this));
        this.f50317s.setOnScrollChangedListener(new a());
        viewFindViewById.post(new Runnable() { // from class: com.tplink.iot.view.group.detail.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f50408a.xh();
            }
        });
        this.f50304a.setOnClickListener(this);
        this.f50305b.setOnClickListener(this);
        findViewById(R.id.iv_pull_up_down).setOnClickListener(this);
        this.f50322z.setOnClickListener(this);
        this.f50318v.setOnClickListener(this);
        this.f50313o.setOnClickListener(this);
        this.f50314p.setOnClickListener(this);
        this.f50315q.setOnClickListener(this);
        uh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xh() {
        int measuredHeight = findViewById(R.id.root).getMeasuredHeight() - this.f50317s.getScreenHeight();
        int iA = z70.t.a(this, 72.0f);
        int measuredHeight2 = this.f50306c.getMeasuredHeight();
        if (iA <= 0 || measuredHeight2 <= 0) {
            return;
        }
        this.f50317s.setMaxOffset((iA + measuredHeight2) - measuredHeight);
        this.f50317s.setToOpen();
    }

    public static void yh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) GroupDetailActivity.class);
        intent.putExtra(FirebaseAnalytics.Param.GROUP_ID, str);
        context.startActivity(intent);
    }

    private void zh() {
        TextView textView;
        boolean zB = g80.e.B(this.L);
        boolean zQ = g80.e.q(this.L);
        boolean z11 = zB || zQ;
        this.f50308e.setVisibility(z11 ? 0 : 8);
        if (!z11 || (textView = this.f50309f) == null) {
            return;
        }
        if (zB && zQ) {
            textView.setText(R.string.group_device_part_offline_part_wiring_issues);
        } else if (zB) {
            textView.setText(R.string.group_device_part_offline);
        } else if (zQ) {
            textView.setText(R.string.group_device_part_wiring_issues);
        }
    }

    public void Ah() {
        this.f50307d.setVisibility(0);
        AnimationUtils.loadAnimation(this, R.anim.anim_rotate);
        new RotateAnimation(0.0f, 360.0f, 0.5f, 0.5f).setRepeatCount(-1);
        this.f50307d.startAnimation(AnimationUtils.loadAnimation(this, R.anim.anim_rotate));
    }

    public void Bh() {
        this.f50307d.clearAnimation();
        this.f50307d.setVisibility(8);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.item_group_settings /* 2131364746 */:
                GroupEditDeviceListActivity.ph(this, this.A);
                break;
            case R.id.iv_back /* 2131364962 */:
                onBackPressed();
                break;
            case R.id.iv_pull_up_down /* 2131365267 */:
            case R.id.layout_effect /* 2131365671 */:
                if (this.f50317s.getCurrentStatus() == ScrollLayout.Status.CLOSED) {
                    this.f50317s.o();
                } else if (this.f50317s.getCurrentStatus() == ScrollLayout.Status.OPENED) {
                    this.f50317s.m();
                }
                break;
            case R.id.iv_setting /* 2131365402 */:
                GroupBulbSettingsActivity.qh(this, this.A);
                break;
            case R.id.tv_effects /* 2131369254 */:
                rh();
                break;
            case R.id.tv_report /* 2131369771 */:
                GroupReportChooseTrvListActivity.INSTANCE.a(this, this.A);
                break;
            case R.id.tv_smart_control /* 2131369982 */:
                GroupSmartControlSyncRecordActivity.INSTANCE.a(this, this.A);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_group_detail);
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.ll_toolbar));
        if (m.i()) {
            KasaDataMigrationViewModel kasaDataMigrationViewModel = (KasaDataMigrationViewModel) ViewModelProviders.of(this).get(KasaDataMigrationViewModel.class);
            this.H = kasaDataMigrationViewModel;
            kasaDataMigrationViewModel.B(MigrationParams.Trait.GROUP);
        }
        this.B = (GroupDetailViewModel) ViewModelProviders.of(this).get(GroupDetailViewModel.class);
        String stringExtra = getIntent().getStringExtra(FirebaseAnalytics.Param.GROUP_ID);
        this.A = stringExtra;
        this.B.a0(stringExtra);
        this.L = this.B.F(this.A);
        wh();
        Ch();
        uo.i.z();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.B.E(this.A);
    }

    class a implements ScrollLayout.f {
        a() {
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void a(ScrollLayout.Status status) {
            if (m.i()) {
                return;
            }
            if (status == ScrollLayout.Status.OPENED) {
                GroupDetailActivity.this.f50306c.setImageResource(R.mipmap.ic_pull_up);
            } else if (status == ScrollLayout.Status.CLOSED) {
                GroupDetailActivity.this.f50306c.setImageResource(R.mipmap.ic_pull_down);
            }
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void b(float f11) {
        }

        @Override // com.yinglan.scrolllayout.ScrollLayout.f
        public void c(int i11) {
        }
    }

    class b implements ViewPager.OnPageChangeListener {
        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
            GroupDetailActivity groupDetailActivity = GroupDetailActivity.this;
            groupDetailActivity.P = groupDetailActivity.f50321y.v(i11).e().toString();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            GroupDetailActivity groupDetailActivity = GroupDetailActivity.this;
            groupDetailActivity.P = groupDetailActivity.f50321y.v(i11).e().toString();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }
    }
}
