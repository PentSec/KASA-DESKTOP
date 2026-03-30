package com.tplink.iot.view.tapocare;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.iot.dailysummary.view.DailySummaryActivity;
import com.tplink.iot.databinding.ActivityTapoCareFunctionBinding;
import com.tplink.iot.privacypolicy.view.PrivacyPolicyActivity;
import com.tplink.iot.view.firmware.FirmwareSlideActivity;
import com.tplink.iot.view.ipcamera.setting.RichNotificationActivity;
import com.tplink.iot.view.tapocare.TapoCareFunctionActivity;
import com.tplink.iot.viewmodel.account.AccountInfoViewModel;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.MsgPushViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.detection.DetectionSettingsViewModel;
import com.tplink.iot.weeklyreport.view.WeeklyReportActivity;
import com.tplink.iot.weeklyreport.viewmodel.WeeklyReportViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.r;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import df0.g;
import org.apache.commons.lang.b;

/* JADX INFO: loaded from: classes5.dex */
public class TapoCareFunctionActivity extends BaseActivity implements View.OnClickListener {
    private Boolean A;
    private final r.a B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f57779a = "daily_summary";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f57780b = "weekly_report";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f57781c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivityTapoCareFunctionBinding f57782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f57783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f57784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DetectionSettingsViewModel f57785g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CloudVideoViewModel f57786i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MsgPushViewModel f57787k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AccountInfoViewModel f57788o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private WeeklyReportViewModel f57789p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ObservableField<String> f57790q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ObservableField<String> f57791r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ObservableBoolean f57792s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private io.reactivex.disposables.a f57793v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Boolean f57794w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Boolean f57795x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Boolean f57796y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Boolean f57797z;

    class a implements r.a {
        a() {
        }

        @Override // com.tplink.libbaseui.base.utils.r.a
        public void z8() {
            if (TextUtils.isEmpty(TapoCareFunctionActivity.this.f57784f)) {
                return;
            }
            TapoCareFunctionActivity.this.f57786i.G0(TapoCareFunctionActivity.this.f57784f);
        }
    }

    public TapoCareFunctionActivity() {
        Boolean bool = Boolean.FALSE;
        this.f57794w = bool;
        this.f57795x = bool;
        this.f57796y = bool;
        this.f57797z = bool;
        this.A = bool;
        this.B = new a();
    }

    private void Ah() {
        DailySummaryActivity.INSTANCE.a(this, this.f57786i.F0());
    }

    private void Bh() {
        this.f57787k.U().observe(this, new Observer() { // from class: gy.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76793a.Ch((Boolean) obj);
            }
        });
        this.f57789p.N().observe(this, new Observer() { // from class: gy.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76795a.Eh((Boolean) obj);
            }
        });
        this.f57789p.G().observe(this, new Observer() { // from class: gy.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76796a.Fh((Boolean) obj);
            }
        });
        this.f57789p.E().observe(this, new Observer() { // from class: gy.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76797a.Gh((Boolean) obj);
            }
        });
        this.f57786i.f1().observe(this, new Observer() { // from class: gy.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76798a.Hh((Boolean) obj);
            }
        });
        this.f57786i.a1().observe(this, new Observer() { // from class: gy.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76799a.Ih((Boolean) obj);
            }
        });
        this.f57786i.U0().observe(this, new Observer() { // from class: gy.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76785a.Jh((Boolean) obj);
            }
        });
        this.f57786i.j1().observe(this, new Observer() { // from class: gy.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76786a.Kh((Boolean) obj);
            }
        });
        if (this.f57786i.c1() != null) {
            this.f57786i.c1().observe(this, new Observer() { // from class: gy.e
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f76787a.Lh((Boolean) obj);
                }
            });
        }
        if (this.f57786i.k1() != null) {
            this.f57786i.k1().observe(this, new Observer() { // from class: gy.f
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f76788a.Dh((Boolean) obj);
                }
            });
        }
        this.f57788o.z().observe(this, new Observer() { // from class: gy.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76794a.Vh((TCAccountBean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(Boolean bool) {
        Application application;
        int i11;
        ObservableField<String> observableField = this.f57790q;
        if (b.d(bool)) {
            application = getApplication();
            i11 = R.string.setting_on;
        } else {
            application = getApplication();
            i11 = R.string.setting_off;
        }
        observableField.set(application.getString(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(Boolean bool) {
        this.A = bool;
        this.f57782d.X.setVisibility(bool.booleanValue() ? 0 : 4);
        zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh(Boolean bool) {
        Application application;
        int i11;
        ObservableField<String> observableField = this.f57791r;
        if (b.d(bool)) {
            application = getApplication();
            i11 = R.string.setting_on;
        } else {
            application = getApplication();
            i11 = R.string.setting_off;
        }
        observableField.set(application.getString(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh(Boolean bool) {
        if (!b.d(bool)) {
            this.f57782d.f30067g.setVisibility(8);
        } else {
            this.f57782d.f30067g.setVisibility(0);
            this.f57792s.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh(Boolean bool) {
        if (b.d(bool)) {
            this.f57782d.f30070k.b();
        } else {
            this.f57782d.f30070k.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hh(Boolean bool) {
        if (b.d(bool)) {
            this.f57782d.f30070k.b();
        } else {
            this.f57782d.f30070k.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ih(Boolean bool) {
        if (b.d(bool)) {
            this.f57782d.f30070k.b();
        } else {
            this.f57782d.f30070k.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jh(Boolean bool) {
        this.f57796y = Boolean.valueOf(b.d(bool));
        zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Kh(Boolean bool) {
        this.f57795x = Boolean.valueOf(b.d(bool));
        zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Lh(Boolean bool) {
        this.f57797z = bool;
        zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Mh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Ph(Throwable th2) throws Exception {
        qb0.a.e(Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Qh(io.reactivex.disposables.b bVar) throws Exception {
        f0.w(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Rh() throws Exception {
        if (f0.o()) {
            f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sh(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            Ah();
        } else {
            qb0.a.e("CheckSupportDailySummary: summaryInit = false");
            f0.A(this, R.string.operation_failed_try_again);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Th(Throwable th2) throws Exception {
        f0.A(this, R.string.operation_failed_try_again);
        qb0.a.e("checkSupportDailySummaryBeforeInto failed: " + th2.getMessage());
    }

    public static void Uh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) TapoCareFunctionActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vh(TCAccountBean tCAccountBean) {
        if (tCAccountBean != null) {
            this.f57782d.H.setText(tCAccountBean.getDisplayUserName());
            if (TextUtils.isEmpty(tCAccountBean.getEmail())) {
                this.f57782d.f30083y.setText(tCAccountBean.getCloudUserName());
            } else {
                this.f57782d.f30083y.setText(tCAccountBean.getEmail());
            }
            String avatarUrl = tCAccountBean.getAvatarUrl();
            if (avatarUrl != null) {
                this.f57782d.f30060a.setImageUrl(avatarUrl);
                this.f57788o.I(avatarUrl);
                return;
            }
            String strD = this.f57788o.D();
            if (strD.isEmpty()) {
                this.f57782d.f30060a.setStrokeWidth(0.0f);
            } else {
                this.f57782d.f30060a.setImageUrl(strD);
            }
        }
    }

    private void Wh() {
        if (this.f57786i.m2()) {
            this.f57786i.B0().H(new g() { // from class: gy.g
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f76789a.Qh((io.reactivex.disposables.b) obj);
                }
            }).o0(bf0.a.a()).A(new df0.a() { // from class: gy.h
                @Override // df0.a
                public final void run() throws Exception {
                    TapoCareFunctionActivity.Rh();
                }
            }).G(new g() { // from class: gy.i
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f76790a.Sh((Boolean) obj);
                }
            }).E(new g() { // from class: gy.j
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f76791a.Th((Throwable) obj);
                }
            }).L0();
        } else {
            Ah();
        }
    }

    private void initData() {
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("device_id_md5");
            this.f57783e = stringExtra;
            this.f57784f = m.o(stringExtra);
        }
        this.f57793v = new io.reactivex.disposables.a();
        r.a().c(this.B);
        String str = this.f57783e;
        if (str == null) {
            str = "";
        }
        this.f57785g = (DetectionSettingsViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(DetectionSettingsViewModel.class);
        this.f57786i = (CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class);
        String str2 = this.f57783e;
        this.f57787k = (MsgPushViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str2 != null ? str2 : "")).get(MsgPushViewModel.class);
        this.f57788o = (AccountInfoViewModel) ViewModelProviders.of(this).get(AccountInfoViewModel.class);
        this.f57789p = (WeeklyReportViewModel) ViewModelProviders.of(this).get(WeeklyReportViewModel.class);
        this.f57785g.h0();
        this.f57788o.A();
        this.f57787k.Y(3);
        this.f57790q = new ObservableField<>(getApplication().getString(R.string.setting_off));
        this.f57791r = new ObservableField<>(getApplication().getString(R.string.setting_off));
        this.f57792s = new ObservableBoolean(false);
    }

    private void initView() {
        ActivityTapoCareFunctionBinding activityTapoCareFunctionBinding = (ActivityTapoCareFunctionBinding) DataBindingUtil.setContentView(this, R.layout.activity_tapo_care_function);
        this.f57782d = activityTapoCareFunctionBinding;
        activityTapoCareFunctionBinding.d(this.f57786i);
        this.f57782d.f30071o.setNavigationOnClickListener(new View.OnClickListener() { // from class: gy.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76792a.Mh(view);
            }
        });
        this.f57782d.h(this.f57790q);
        this.f57782d.j(this.f57791r);
        this.f57782d.e(this.f57785g);
        this.f57782d.i(this.f57792s);
        this.f57782d.f(this);
        if (n00.a.d(this)) {
            this.f57782d.Q.setTextDirection(4);
        }
        TextUtils.isEmpty(this.f57784f);
        this.f57782d.f30064d.setVisibility(8);
        this.f57782d.f30067g.setVisibility(8);
    }

    private void zh() {
        Boolean boolValueOf = Boolean.valueOf(this.f57795x.booleanValue() || this.f57796y.booleanValue());
        this.f57794w = boolValueOf;
        this.f57782d.f30064d.setVisibility(boolValueOf.booleanValue() ? 0 : 8);
        if (this.f57795x.booleanValue()) {
            this.f57792s.set(true);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1345) {
            this.f57793v.c(m.z(this.f57783e, false, new h80.b() { // from class: gy.b
                @Override // h80.b
                public final void a(Object obj) {
                    TapoCareFunctionActivity.Nh((Boolean) obj);
                }
            }).N0(new g() { // from class: gy.l
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    TapoCareFunctionActivity.Oh((Integer) obj);
                }
            }, new g() { // from class: gy.m
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    TapoCareFunctionActivity.Ph((Throwable) obj);
                }
            }));
            r.a().b();
        } else if (i11 == 2048) {
            if (TextUtils.isEmpty(this.f57784f) || !this.f57781c.equals("daily_summary")) {
                this.f57789p.P();
                return;
            }
            ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.f57783e).getCameraDevice();
            this.f57786i.E0(this.f57784f);
            this.f57786i.G0(this.f57784f);
            this.f57786i.A0(this.f57784f, cameraDevice);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.cl_cloud_video /* 2131363032 */:
                if (this.f57796y.booleanValue()) {
                    FirmwareSlideActivity.Bh(this, "daily summary");
                } else if (!b.d(SummaryManager.f24937a.g(this.f57784f))) {
                    Ah();
                } else if (!this.f57786i.D2()) {
                    this.f57781c = "daily_summary";
                    PrivacyPolicyActivity.INSTANCE.a(this, "privacy_for_daily_summary");
                } else {
                    Wh();
                }
                break;
            case R.id.cl_notification /* 2131363046 */:
                RichNotificationActivity.Fh(this, this.f57783e);
                break;
            case R.id.cl_weekly_report /* 2131363059 */:
                if (!this.f57789p.Q()) {
                    this.f57781c = "weekly_report";
                    PrivacyPolicyActivity.INSTANCE.a(this, "privacy_for_weekly_report");
                } else {
                    WeeklyReportActivity.vh(this, this.f57783e, 3);
                }
                break;
            case R.id.subscribed_card /* 2131368298 */:
                BillingDialogActivity.fh(this, v.j());
                break;
            case R.id.tv_goto_binding /* 2131369342 */:
                BillingDialogActivity.fh(this, v.D());
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        Bh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f57793v.dispose();
        r.a().d(this.B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Nh(Boolean bool) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Oh(Integer num) throws Exception {
    }
}
