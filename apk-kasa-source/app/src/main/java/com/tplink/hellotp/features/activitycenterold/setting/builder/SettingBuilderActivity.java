package com.tplink.hellotp.features.activitycenterold.setting.builder;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.dialog.appstyle.AppStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.o;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.notifications.model.NotificationSetting;
import u7.i;
import u7.j;
import u7.p;
import yl.d;

/* JADX INFO: loaded from: classes3.dex */
public class SettingBuilderActivity extends AbstractMvpActivity<c, b> implements d.a, c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f11966r = "SettingBuilderActivity";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f11967s = SettingBuilderActivity.class.getSimpleName() + " TAG_SAVE_ERROR_DIALOG";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private yl.d f11968k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f11969o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.tplink.hellotp.features.activitycenterold.setting.builder.a f11970p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private aa.e f11971q;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SettingBuilderActivity.this.finish();
        }
    }

    private void Ah() {
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(p.alert_save_smart_action_error_title), getString(p.notification_creation_fail_message), AlertStyleDialogFragment.Tc(this));
        alertStyleDialogFragmentGd.setCancelable(false);
        if (!this.f10593e || alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(this, f11967s);
    }

    public static void Ch(Activity activity, RouterRuleType routerRuleType) {
        Intent intent = new Intent(activity, (Class<?>) SettingBuilderActivity.class);
        intent.putExtra("EXTRA_KEY_RULE_TYPE", routerRuleType.getValue());
        activity.startActivity(intent);
    }

    public static void Dh(Activity activity, RouterRuleType routerRuleType, boolean z11, NotificationSetting notificationSetting) {
        Intent intent = new Intent(activity, (Class<?>) SettingBuilderActivity.class);
        intent.putExtra("EXTRA_KEY_RULE_TYPE", routerRuleType.getValue());
        intent.putExtra("EXTRA_KEY_IS_EDIT_MODE", z11);
        o.f(intent, "EXTRA_KEY_NOTIFICATION_SETTING_VIEW_MODEL", notificationSetting);
        activity.startActivity(intent);
    }

    private void uh() {
        if (getIntent() != null) {
            if (getIntent().hasExtra("EXTRA_KEY_IS_EDIT_MODE")) {
                this.f11969o = getIntent().getBooleanExtra("EXTRA_KEY_IS_EDIT_MODE", false);
            }
            if (getIntent().hasExtra("EXTRA_KEY_NOTIFICATION_SETTING_VIEW_MODEL")) {
                com.tplink.hellotp.features.activitycenterold.setting.builder.a aVarD = com.tplink.hellotp.features.activitycenterold.setting.builder.a.d((NotificationSetting) o.a(getIntent(), "EXTRA_KEY_NOTIFICATION_SETTING_VIEW_MODEL", NotificationSetting.class), this);
                if (aVarD == null) {
                    finish();
                } else {
                    this.f11970p = aVarD;
                }
            }
        }
    }

    private String vh() {
        return getIntent() != null ? getIntent().getStringExtra("EXTRA_KEY_RULE_TYPE") : "";
    }

    @Nullable
    private yl.a wh() {
        try {
            return (yl.a) getSupportFragmentManager().findFragmentById(i.content);
        } catch (ClassCastException e11) {
            r.b(f11966r, Log.getStackTraceString(e11));
            return null;
        }
    }

    private void xh() {
        Fragment fragment;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Pair<Fragment, String> pairI = this.f11968k.i(0);
        if (pairI == null || (fragment = pairI.first) == null) {
            return;
        }
        String str = pairI.second;
        fragmentTransactionBeginTransaction.add(i.content, fragment, str).addToBackStack(str).commit();
    }

    private void yh() {
        if (this.f11968k.g()) {
            finish();
        }
    }

    private void zh(boolean z11) {
        yl.a aVarWh = wh();
        if (aVarWh != null) {
            try {
                View viewFindViewById = findViewById(aVarWh.K());
                if (viewFindViewById != null && (viewFindViewById instanceof ButtonWithProgressView)) {
                    ButtonWithProgressView buttonWithProgressView = (ButtonWithProgressView) viewFindViewById;
                    if (z11) {
                        buttonWithProgressView.c();
                    } else {
                        buttonWithProgressView.a();
                    }
                }
            } catch (ClassCastException e11) {
                r.b(f11966r, Log.getStackTraceString(e11));
            }
        }
    }

    public void Bh(String str, Drawable drawable) {
        AppStyleDialogFragment appStyleDialogFragmentTc = AppStyleDialogFragment.Tc(new com.tplink.hellotp.ui.dialog.appstyle.a().c(str).g(getResources().getString(p.scene_created_title)).h(getResources().getString(p.notification_congrats_message)).a());
        appStyleDialogFragmentTc.Yc(drawable);
        appStyleDialogFragmentTc.Uc(new a());
        appStyleDialogFragmentTc.kd(this);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.builder.c
    public void Ge(NotificationSetting notificationSetting) {
        finish();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.builder.c
    public void Mb(NotificationSetting notificationSetting) {
        zh(false);
        Bh(notificationSetting.getMeta().getAlias(), this.f11971q.g(notificationSetting));
    }

    @Override // yl.d.a
    public void T1() {
        yh();
    }

    @Override // yl.d.a
    public void j() {
        if (this.f11968k.h()) {
            zh(true);
            if (this.f11969o) {
                getPresenter().r5(this.f11970p);
            } else {
                getPresenter().d7(this.f11970p);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        pn.b.u().v(new pn.c(i11, i12, intent));
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        yh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        uh();
        if (!this.f11969o) {
            this.f11970p = new com.tplink.hellotp.features.activitycenterold.setting.builder.a();
        }
        this.f11971q = new aa.e(this.f10589a.c(), new DeviceImageResolver(PortraitManager.D(this), getResources(), this), this);
        this.f11968k = new yl.d(this.f11970p, this, i.content, getSupportFragmentManager(), this.f11969o);
        this.f11968k.b(vh());
        xh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: th, reason: merged with bridge method [inline-methods] */
    public b i1() {
        return new d(x7.i.u().o().getSettings(), zd0.a.s(getApplicationContext()));
    }

    @Override // com.tplink.hellotp.features.activitycenterold.setting.builder.c
    public void z() {
        zh(false);
        Ah();
    }
}
