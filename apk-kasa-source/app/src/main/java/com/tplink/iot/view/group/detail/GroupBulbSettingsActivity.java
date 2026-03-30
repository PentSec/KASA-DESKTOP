package com.tplink.iot.view.group.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVScreenSettingActivity;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetFrostProtectionActivity;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetProgressCalibrationActivity;
import com.tplink.iot.view.group.info.GroupLocationSelectActivity;
import com.tplink.iot.view.group.info.GroupNameActivity;
import com.tplink.iot.view.group.trv.GroupKasaTRVNightModeActivity;
import com.tplink.iot.view.group.trv.GroupKasaTRVSetChildProtectionActivity;
import com.tplink.iot.view.group.trv.GroupKasaTRVSetShutdownModeActivity;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ScreenSettingBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class GroupBulbSettingsActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ItemSettingLayout2 f50281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ItemSettingLayout2 f50282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f50283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f50284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ItemSettingLayout2 f50285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ItemSettingLayout2 f50286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ItemSettingLayout2 f50287g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ItemSettingLayout2 f50288i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ItemSettingLayout2 f50289k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ItemSettingLayout2 f50290o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private GroupSettingViewModel f50291p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private GroupInfo f50292q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f50293r;

    class a implements Observer<List<GroupInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            GroupInfo groupInfoH = GroupBulbSettingsActivity.this.f50291p.H(list, GroupBulbSettingsActivity.this.f50293r);
            if (groupInfoH != null) {
                GroupBulbSettingsActivity.this.f50292q = groupInfoH;
                GroupBulbSettingsActivity.this.vh();
            }
        }
    }

    class b implements Observer<n<Void>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<Void> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                GroupBulbSettingsActivity.this.rh();
            } else {
                GroupBulbSettingsActivity.this.gotoMainActivity();
            }
        }
    }

    class c implements Observer<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                f0.j();
                GroupBulbSettingsActivity.this.rh();
            } else {
                f0.j();
                GroupBulbSettingsActivity.this.gotoMainActivity();
            }
        }
    }

    class d implements Observer<ChildProtectionBean> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ChildProtectionBean childProtectionBean) {
            GroupBulbSettingsActivity groupBulbSettingsActivity;
            int i11;
            if (childProtectionBean == null) {
                GroupBulbSettingsActivity.this.f50285e.setRightAnnotationTv("");
                return;
            }
            ItemSettingLayout2 itemSettingLayout2 = GroupBulbSettingsActivity.this.f50285e;
            if (childProtectionBean.getEnable()) {
                groupBulbSettingsActivity = GroupBulbSettingsActivity.this;
                i11 = R.string.common_on;
            } else {
                groupBulbSettingsActivity = GroupBulbSettingsActivity.this;
                i11 = R.string.common_off;
            }
            itemSettingLayout2.setRightAnnotationTv(groupBulbSettingsActivity.getString(i11));
        }
    }

    class e implements Observer<FrostProtectionBean> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(FrostProtectionBean frostProtectionBean) {
            if (frostProtectionBean == null) {
                GroupBulbSettingsActivity.this.f50286f.setRightAnnotationTv("");
            } else {
                GroupBulbSettingsActivity.this.f50286f.setRightAnnotationTv(tr.a.e(frostProtectionBean.getMinTemp(), frostProtectionBean.getTempUnit()));
            }
        }
    }

    class f implements Observer<NightModeInfo> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NightModeInfo nightModeInfo) {
            if (nightModeInfo == null || nightModeInfo.getEnable() == null) {
                GroupBulbSettingsActivity.this.f50287g.setRightAnnotationTv("");
            } else {
                GroupBulbSettingsActivity.this.f50287g.setRightAnnotationTv(nightModeInfo.getEnable().booleanValue() ? GroupBulbSettingsActivity.this.getString(R.string.common_on) : GroupBulbSettingsActivity.this.getString(R.string.common_off));
            }
        }
    }

    class g implements Observer<ScreenSettingBean> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ScreenSettingBean screenSettingBean) {
            if (screenSettingBean == null || screenSettingBean.getLedRotation() == null) {
                GroupBulbSettingsActivity.this.f50288i.setRightAnnotationTv("");
            } else {
                GroupBulbSettingsActivity.this.f50288i.setRightAnnotationTv(screenSettingBean.getLedRotation().booleanValue() ? GroupBulbSettingsActivity.this.getString(R.string.trv_install_horizontal) : GroupBulbSettingsActivity.this.getString(R.string.trv_install_vertical));
            }
        }
    }

    class h implements Observer<ShutdownInfoBean> {
        h() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ShutdownInfoBean shutdownInfoBean) {
            if (shutdownInfoBean == null) {
                GroupBulbSettingsActivity.this.f50289k.setRightAnnotationTv("");
            } else {
                GroupBulbSettingsActivity.this.f50289k.setRightAnnotationTv(shutdownInfoBean.getEnable() ? GroupBulbSettingsActivity.this.getString(R.string.common_on) : GroupBulbSettingsActivity.this.getString(R.string.common_off));
            }
        }
    }

    class i implements TPMaterialDialogV2.d {
        i() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            GroupBulbSettingsActivity.this.sh();
        }
    }

    private void ph() {
        setToolbarTitle(getString(R.string.group_setting_page));
        this.f50281a = (ItemSettingLayout2) findViewById(R.id.item_name);
        this.f50282b = (ItemSettingLayout2) findViewById(R.id.item_location);
        View viewFindViewById = findViewById(R.id.item_brightness_preset);
        this.f50283c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f50284d = findViewById(R.id.ll_trv_setting);
        this.f50285e = (ItemSettingLayout2) findViewById(R.id.item_child_protection);
        this.f50286f = (ItemSettingLayout2) findViewById(R.id.item_frost_protection);
        this.f50287g = (ItemSettingLayout2) findViewById(R.id.item_night_mode);
        this.f50288i = (ItemSettingLayout2) findViewById(R.id.item_display_settings);
        this.f50289k = (ItemSettingLayout2) findViewById(R.id.item_shutdown_mode);
        this.f50290o = (ItemSettingLayout2) findViewById(R.id.item_progress_calibration);
        this.f50285e.setOnClickListener(this);
        this.f50286f.setOnClickListener(this);
        this.f50287g.setOnClickListener(this);
        this.f50288i.setOnClickListener(this);
        this.f50289k.setOnClickListener(this);
        this.f50290o.setOnClickListener(this);
        Button button = (Button) findViewById(R.id.btn_remove);
        this.f50281a.setOnClickListener(this);
        this.f50282b.setOnClickListener(this);
        button.setOnClickListener(this);
        this.f50283c.setOnClickListener(this);
    }

    public static void qh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) GroupBulbSettingsActivity.class);
        intent.putExtra(FirebaseAnalytics.Param.GROUP_ID, str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh() {
        f0.w(this);
        this.f50291p.B(this.f50293r);
    }

    private void th() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.group_remove_tip)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_remove, R.color.common_iot_red, new i()).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void uh() {
        this.f50291p.I().observe(this, new a());
        this.f50291p.T().observe(this, new b());
        this.f50291p.D().observe(this, new c());
        this.f50291p.C().observe(this, new d());
        this.f50291p.F().observe(this, new e());
        this.f50291p.J().observe(this, new f());
        this.f50291p.L().observe(this, new g());
        this.f50291p.M().observe(this, new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        GroupInfo groupInfo = this.f50292q;
        if (groupInfo != null) {
            this.f50282b.setRightAnnotationTv(t.a(groupInfo));
            this.f50281a.setRightAnnotationTv(t.d(this, this.f50292q.getName()));
            this.f50284d.setVisibility(g80.e.D(this.f50292q) ? 0 : 8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_remove /* 2131362504 */:
                th();
                break;
            case R.id.item_brightness_preset /* 2131364682 */:
                GroupBulbBrightnessPresetActivity.jh(this, this.f50293r);
                break;
            case R.id.item_child_protection /* 2131364690 */:
                GroupKasaTRVSetChildProtectionActivity.INSTANCE.a(this, this.f50293r);
                break;
            case R.id.item_display_settings /* 2131364720 */:
                KasaTRVScreenSettingActivity.INSTANCE.a(this, this.f50293r);
                break;
            case R.id.item_frost_protection /* 2131364741 */:
                KasaTRVSetFrostProtectionActivity.INSTANCE.a(this, this.f50293r);
                break;
            case R.id.item_location /* 2131364771 */:
                GroupLocationSelectActivity.qh(this, this.f50293r);
                break;
            case R.id.item_name /* 2131364784 */:
                GroupNameActivity.jh(this, this.f50293r);
                break;
            case R.id.item_night_mode /* 2131364787 */:
                GroupKasaTRVNightModeActivity.INSTANCE.a(this, this.f50293r);
                break;
            case R.id.item_progress_calibration /* 2131364812 */:
                KasaTRVSetProgressCalibrationActivity.INSTANCE.a(this, this.f50293r);
                break;
            case R.id.item_shutdown_mode /* 2131364842 */:
                GroupKasaTRVSetShutdownModeActivity.INSTANCE.a(this, this.f50293r);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_group_bulb_settings);
        this.f50293r = getIntent().getStringExtra(FirebaseAnalytics.Param.GROUP_ID);
        GroupSettingViewModel groupSettingViewModel = (GroupSettingViewModel) ViewModelProviders.of(this).get(GroupSettingViewModel.class);
        this.f50291p = groupSettingViewModel;
        groupSettingViewModel.Y(this.f50293r);
        ph();
        uh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f50291p.G(this.f50293r);
        this.f50291p.O(this.f50293r);
        this.f50291p.P(this.f50293r);
        this.f50291p.Q(this.f50293r);
        this.f50291p.R(this.f50293r);
        this.f50291p.S(this.f50293r);
    }
}
