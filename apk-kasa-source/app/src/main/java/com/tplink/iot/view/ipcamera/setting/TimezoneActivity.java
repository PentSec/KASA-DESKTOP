package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.databinding.ActivityTimeZoneNewIpcBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.TimezoneViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class TimezoneActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityTimeZoneNewIpcBinding f53693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TimezoneListAdapter f53694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimezoneViewModel f53695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.reactivex.disposables.a f53696d = new io.reactivex.disposables.a();

    private void jh() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        boolean booleanExtra = getIntent().getBooleanExtra("Extra.NeedRefresh", false);
        this.f53693a = (ActivityTimeZoneNewIpcBinding) DataBindingUtil.setContentView(this, R.layout.activity_time_zone_new_ipc);
        TimezoneViewModel timezoneViewModel = (TimezoneViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(TimezoneViewModel.class);
        this.f53695c = timezoneViewModel;
        timezoneViewModel.t(booleanExtra);
        this.f53693a.d(this);
        this.f53693a.e(this.f53695c);
        TimezoneListAdapter timezoneListAdapter = new TimezoneListAdapter();
        this.f53694b = timezoneListAdapter;
        this.f53693a.f30282f.setAdapter(timezoneListAdapter);
        this.f53693a.f30282f.setLayoutManager(new LinearLayoutManager(this));
        sh();
        this.f53693a.f30283g.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.tb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54741a.kh(view);
            }
        });
        this.f53695c.q().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.ub
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54756a.lh((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(p20.a aVar) {
        Boolean bool;
        if (aVar == null || (bool = (Boolean) aVar.a()) == null || !bool.booleanValue()) {
            return;
        }
        sh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh() {
        this.f53695c.f60329a.set(true);
        th(this.f53694b.n().c(), this.f53694b.n().d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(String str, String str2, Boolean bool) throws Exception {
        this.f53695c.w(str);
        this.f53695c.r().i(str2, str);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(Throwable th2) throws Exception {
        this.f53695c.f60329a.set(false);
        TSnackbar.x(this, R.string.general_failed, -1).O();
    }

    public static void ph(Context context, String str) {
        qh(context, str, false);
    }

    public static void qh(Context context, String str, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) TimezoneActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("Extra.NeedRefresh", z11);
        context.startActivity(intent);
    }

    private void rh() {
        uo.h.g(this.f53695c.f60332d);
    }

    private void sh() {
        TimezoneListAdapter timezoneListAdapter = this.f53694b;
        TimezoneViewModel timezoneViewModel = this.f53695c;
        timezoneListAdapter.r(timezoneViewModel.f60331c, timezoneViewModel.s());
        if (this.f53695c.s() != null) {
            TimezoneViewModel timezoneViewModel2 = this.f53695c;
            int iIndexOf = timezoneViewModel2.f60331c.indexOf(timezoneViewModel2.s());
            if (iIndexOf != -1) {
                com.tplink.iot.Utils.r0.a(this.f53693a.f30282f, iIndexOf);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.save) {
            return;
        }
        rh();
        new UniversalDialog.a().v(getString(R.string.onBoarding_change)).r(getString(R.string.setting_change_timezone_tip)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.sb
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f54687a.mh();
            }
        }).m().show(getSupportFragmentManager(), "");
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        jh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f53696d.e();
    }

    public void th(final String str, final String str2) {
        this.f53696d.c(this.f53695c.r().e(str, str2).R0(jf0.a.c()).o0(bf0.a.a()).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.vb
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54772a.nh(str2, str, (Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.wb
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54802a.oh((Throwable) obj);
            }
        }));
    }
}
