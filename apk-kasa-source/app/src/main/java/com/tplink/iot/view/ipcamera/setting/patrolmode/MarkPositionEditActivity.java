package com.tplink.iot.view.ipcamera.setting.patrolmode;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.ViewPointSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class MarkPositionEditActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f54532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54533b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54534c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ViewPointSettingViewModel f54535d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gh(Boolean bool) {
        if (bool.booleanValue()) {
            this.f54535d.f61362i.set(false);
        } else {
            this.f54535d.f61362i.set(true);
        }
        jh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hh(Boolean bool) {
        if (bool.booleanValue()) {
            onBackPressed();
        }
    }

    public static void ih(Context context, String str, int i11, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) MarkPositionEditActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra(FirebaseAnalytics.Param.INDEX, i11);
        intent.putExtra("add_patrol_viewpoint", z11);
        context.startActivity(intent);
    }

    public void jh() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (this.f54535d.f61362i.get()) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.fragment_in_right, R.anim.fragment_out_left, R.anim.fragment_in_left, R.anim.fragment_out_right);
        }
        fragmentTransactionBeginTransaction.replace(R.id.fl_add_viewpoint, MarkPositionEditFragment.Wd(this.f54532a, this.f54533b));
        fragmentTransactionBeginTransaction.addToBackStack(null);
        fragmentTransactionBeginTransaction.commit();
    }

    public void kh() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.fl_add_viewpoint, MarkPositionAddFragment.Dd(this.f54532a, this.f54533b));
        fragmentTransactionBeginTransaction.addToBackStack(null);
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 1) {
            getSupportFragmentManager().popBackStack();
        } else {
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_mark_position_edit);
        this.f54532a = getIntent().getStringExtra("device_id_md5");
        this.f54533b = getIntent().getIntExtra(FirebaseAnalytics.Param.INDEX, -1);
        this.f54534c = getIntent().getBooleanExtra("add_patrol_viewpoint", true);
        String str = this.f54532a;
        if (str == null) {
            str = "";
        }
        ViewPointSettingViewModel viewPointSettingViewModel = (ViewPointSettingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(ViewPointSettingViewModel.class);
        this.f54535d = viewPointSettingViewModel;
        if (this.f54534c) {
            viewPointSettingViewModel.f61362i.set(true);
            kh();
        } else {
            viewPointSettingViewModel.f61362i.set(false);
            jh();
        }
        this.f54535d.f61372y.observe(this, new Observer() { // from class: kw.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81620a.gh((Boolean) obj);
            }
        });
        this.f54535d.f61373z.observe(this, new Observer() { // from class: kw.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f81621a.hh((Boolean) obj);
            }
        });
    }
}
