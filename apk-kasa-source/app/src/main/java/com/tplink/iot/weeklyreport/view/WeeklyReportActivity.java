package com.tplink.iot.weeklyreport.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.f1;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.weeklyreport.WeeklyReportHistoryActivity;
import com.tplink.iot.weeklyreport.view.WeeklyReportActivity;
import com.tplink.iot.weeklyreport.viewmodel.WeeklyReportViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.r;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import df0.g;
import g80.c;
import g80.i;
import io.reactivex.disposables.a;
import org.apache.commons.lang.b;

/* JADX INFO: loaded from: classes5.dex */
public class WeeklyReportActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f62402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f62403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Toolbar f62404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CheckBox f62405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CameraLoadingView f62406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LinearLayout f62407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CloudVideoViewModel f62408g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WeeklyReportViewModel f62409i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f62410k;

    private void initData() {
        this.f62402a = getIntent().getStringExtra("device_id_md5");
        this.f62410k = new a();
        this.f62408g = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        this.f62409i = (WeeklyReportViewModel) new ViewModelProvider(this).get(WeeklyReportViewModel.class);
        String strO = m.o(this.f62402a);
        this.f62403b = strO;
        if (!TextUtils.isEmpty(strO)) {
            this.f62408g.G0(this.f62403b);
        }
        this.f62409i.O();
    }

    private void initView() {
        setContentView(R.layout.activity_weekly_report);
        this.f62404c = (Toolbar) findViewById(R.id.mtb);
        this.f62405d = (CheckBox) findViewById(R.id.weekly_report_switch);
        this.f62406e = (CameraLoadingView) findViewById(R.id.live_loading_view);
        this.f62407f = (LinearLayout) findViewById(R.id.weekly_report_history);
        this.f62404c.setNavigationOnClickListener(new View.OnClickListener() { // from class: ez.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f75462a.rh(view);
            }
        });
        this.f62405d.setOnClickListener(this);
        this.f62407f.setOnClickListener(this);
    }

    private void mh() {
        this.f62409i.N().observe(this, new Observer() { // from class: ez.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f75463a.nh((Boolean) obj);
            }
        });
        this.f62409i.E().observe(this, new Observer() { // from class: ez.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f75464a.oh((Boolean) obj);
            }
        });
        this.f62409i.D().observe(this, new Observer() { // from class: ez.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f75465a.ph((Boolean) obj);
            }
        });
        this.f62408g.a1().observe(this, new Observer() { // from class: ez.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f75466a.qh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(Boolean bool) {
        this.f62405d.setChecked(bool.booleanValue());
        this.f62407f.setVisibility(b.d(bool) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(Boolean bool) {
        if (b.d(bool)) {
            this.f62406e.b();
        } else {
            this.f62406e.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(Boolean bool) {
        if (b.d(bool)) {
            this.f62406e.b();
        } else {
            this.f62406e.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh(Boolean bool) {
        if (b.d(bool)) {
            this.f62406e.b();
        } else {
            this.f62406e.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void uh(Throwable th2) throws Exception {
        qb0.a.e(Log.getStackTraceString(th2));
    }

    public static void vh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) WeeklyReportActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1345) {
            this.f62410k.c(m.z(this.f62402a, false, new h80.b() { // from class: ez.f
                @Override // h80.b
                public final void a(Object obj) {
                    WeeklyReportActivity.sh((Boolean) obj);
                }
            }).N0(new g() { // from class: ez.g
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    WeeklyReportActivity.th((Integer) obj);
                }
            }, new g() { // from class: ez.h
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    WeeklyReportActivity.uh((Throwable) obj);
                }
            }));
            r.a().b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.weekly_report_history) {
            WeeklyReportHistoryActivity.qh(this, this.f62402a, 3);
            return;
        }
        if (id2 != R.id.weekly_report_switch) {
            return;
        }
        if (i.j(this.f62409i.N())) {
            this.f62409i.X(false);
            return;
        }
        this.f62405d.setChecked(false);
        if (c.e(this.f62402a)) {
            this.f62409i.X(true);
        } else {
            f1.e(this, v.D());
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        mh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f62410k.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void sh(Boolean bool) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void th(Integer num) throws Exception {
    }
}
