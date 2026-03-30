package com.tplink.iot.view.welcome;

import android.content.Intent;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.view.Window;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.Utils.NotificationUtils;
import com.tplink.iot.kasalogin.WelcomeLandingActivity;
import com.tplink.iot.view.login.LoginActivity;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.viewmodel.welcome.StartupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.core.q;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.j;
import e70.e;
import j70.l;
import java.util.ArrayList;
import kt.c;
import uo.p;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/welcome/startup")
public class StartupActivity extends BaseActivity implements q {
    private String A;
    private boolean B;
    private boolean H;
    private boolean I;
    private String L;
    private String M;
    private String P;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f57816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f57817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f57818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f57819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f57820f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f57823k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f57825p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f57826q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f57827r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f57828s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f57829v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f57830w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f57831x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f57832y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f57833z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StartupViewModel f57815a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f57821g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f57822i = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Integer f57824o = null;
    private boolean Q = false;
    private boolean W = false;
    private ArrayList<String> X = null;
    private String Y = null;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            StartupActivity.this.sh(bool == null || !bool.booleanValue());
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            if (StartupActivity.this.f57822i || num == null) {
                StartupActivity.this.oh(num);
            }
            StartupActivity.this.f57821g = true;
            StartupActivity.this.f57824o = num;
        }
    }

    private void kh(Intent intent) {
        if (intent != null) {
            this.f57816b = intent.getStringExtra("fcm_device_id");
            this.f57817c = intent.getStringExtra("fcm_event_time");
            this.f57818d = intent.getStringExtra("notification_msg_type");
            Log.d("testNotificaiton", "startup=" + this.f57818d);
            this.f57819e = intent.getStringExtra("fcm_uuid");
            this.f57820f = intent.getStringExtra("msg_id");
            this.f57823k = intent.getStringExtra("task_id");
            this.f57825p = intent.getStringExtra("deviceId");
            this.f57826q = intent.getStringExtra("summaryDate");
            this.f57827r = intent.getStringExtra("weekly_report_notification_intent");
            this.f57828s = intent.getStringExtra("fcm_verification_code");
            this.f57829v = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
            this.f57830w = getIntent().getStringExtra("cloud_video_m3u8");
            this.f57831x = getIntent().getStringExtra("cloud_video_uuid");
            this.f57832y = getIntent().getLongExtra("cloud_video_duration", -1L);
            this.B = getIntent().getBooleanExtra("EXTRA_IS_WATCH_LIVE", true);
            this.H = getIntent().getBooleanExtra("EXTRA_FORCE_LANDSCAPE", true);
            this.I = getIntent().getBooleanExtra("EXTRA_SHOW_CLIP_STILL_PROCESSING", true);
            this.L = getIntent().getStringExtra("troubleshooting_device_id_md5");
            this.M = getIntent().getStringExtra("device_id_md5");
            this.P = getIntent().getStringExtra("cloud_video_device_id");
            this.Q = getIntent().getBooleanExtra("EXTRA_KEY_FROM_TAPO_CAMERA_WIDGET_GO_LIVE", false);
            this.W = getIntent().getBooleanExtra("EXTRA_KEY_FROM_TAPO_CAMERA_WIDGET_VIEW_CLIPS", false);
            this.X = intent.getStringArrayListExtra("com.tplink.tapo.EXTRA_FAILED_DEVICES");
            this.Y = intent.getStringExtra("com.tplink.tapo.EXTRA_SHORTCUT_NAME");
            this.f57833z = intent.getStringExtra("EXTRA_CLIP_DATA");
            this.A = intent.getStringExtra("EXTRA_FILTER");
            qb0.a.q("StartupActivity", "shortcutWidgetFailedDeviceNames: " + xc0.b.g(this.X));
        }
    }

    private void lh() {
        e.t().clear();
        j.c();
        f0.j();
        if (m.i()) {
            gotoActivity(WelcomeLandingActivity.class);
        } else {
            Intent intent = new Intent(this, (Class<?>) LoginActivity.class);
            intent.putExtra("IS_FROM_START_UP_ACTIVITY", true);
            startActivity(intent);
        }
        overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.translate_between_interface_bottom_out);
        finish();
    }

    private void mh() {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.addFlags(67108864);
        intent.putExtra("notification_msg_type", this.f57818d);
        this.f57818d = null;
        if (!TextUtils.isEmpty(this.f57823k)) {
            intent.putExtra("task_id", this.f57823k);
            this.f57823k = null;
        }
        String str = this.f57816b;
        if (str != null && this.f57817c != null) {
            intent.putExtra("fcm_device_id", str);
            intent.putExtra("fcm_event_time", this.f57817c);
            this.f57816b = null;
            this.f57817c = null;
        }
        if (!TextUtils.isEmpty(this.f57819e)) {
            intent.putExtra("fcm_uuid", this.f57819e);
            this.f57819e = null;
        }
        if (!TextUtils.isEmpty(this.f57820f)) {
            intent.putExtra("msg_id", this.f57820f);
            this.f57820f = null;
        }
        if (!TextUtils.isEmpty(this.f57825p)) {
            intent.putExtra("deviceId", this.f57825p);
        }
        if (!TextUtils.isEmpty(this.f57826q)) {
            intent.putExtra("summaryDate", this.f57826q);
        }
        if (!TextUtils.isEmpty(this.f57827r)) {
            intent.putExtra("weekly_report_notification_intent", this.f57827r);
        }
        if (!TextUtils.isEmpty(this.f57828s)) {
            intent.putExtra("fcm_verification_code", this.f57828s);
        }
        String str2 = this.f57829v;
        if (str2 != null && this.f57830w != null) {
            intent.putExtra("EXTRA_KEY_DEVICE_ID", str2);
            intent.putExtra("cloud_video_m3u8", this.f57830w);
            intent.putExtra("cloud_video_duration", this.f57832y);
            intent.putExtra("cloud_video_uuid", this.f57831x);
            this.f57829v = null;
            this.f57830w = null;
            this.f57832y = -1L;
            this.f57831x = null;
        }
        String str3 = this.f57829v;
        if (str3 != null && !this.B) {
            intent.putExtra("EXTRA_KEY_DEVICE_ID", str3);
            intent.putExtra("EXTRA_IS_WATCH_LIVE", this.B);
            intent.putExtra("EXTRA_FORCE_LANDSCAPE", this.H);
            intent.putExtra("EXTRA_SHOW_CLIP_STILL_PROCESSING", this.I);
            this.f57829v = null;
            this.B = false;
            this.H = false;
            this.I = false;
        }
        String str4 = this.L;
        if (str4 != null) {
            intent.putExtra("troubleshooting_device_id_md5", str4);
            this.L = null;
        }
        String str5 = this.M;
        if (str5 != null) {
            intent.putExtra("device_id_md5", str5);
            intent.putExtra("EXTRA_KEY_FROM_TAPO_CAMERA_WIDGET_GO_LIVE", this.Q);
            intent.putExtra("EXTRA_KEY_FROM_TAPO_CAMERA_WIDGET_VIEW_CLIPS", this.W);
            this.M = null;
            this.Q = false;
            this.W = false;
        }
        String str6 = this.P;
        if (str6 != null) {
            intent.putExtra("cloud_video_device_id", str6);
            intent.putExtra("EXTRA_KEY_FROM_TAPO_CAMERA_WIDGET_GO_LIVE", this.Q);
            intent.putExtra("EXTRA_KEY_FROM_TAPO_CAMERA_WIDGET_VIEW_CLIPS", this.W);
            this.P = null;
            this.Q = false;
            this.W = false;
        }
        String str7 = this.f57833z;
        if (str7 != null) {
            intent.putExtra("EXTRA_CLIP_DATA", str7);
            this.f57833z = null;
        }
        String str8 = this.A;
        if (str8 != null) {
            intent.putExtra("EXTRA_FILTER", str8);
            this.A = null;
        }
        ArrayList<String> arrayList = this.X;
        if (arrayList != null) {
            intent.putStringArrayListExtra("com.tplink.tapo.EXTRA_FAILED_DEVICES", arrayList);
            intent.putExtra("com.tplink.tapo.EXTRA_SHORTCUT_NAME", this.Y);
        }
        startActivity(intent);
        finish();
    }

    private void nh(boolean z11) {
        this.f57815a.C(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh(Integer num) {
        qb0.a.d("HomeLoadingOptLog", "auto login errorCode=" + num);
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                p.n();
                rh();
                mh();
            } else if (iIntValue != 1) {
                lh();
            } else {
                lh();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph() {
        Integer num;
        if (!this.f57821g || (num = this.f57824o) == null) {
            e.t().a();
        } else {
            oh(num);
        }
        this.f57822i = true;
    }

    private void qh() {
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1024 | 512 | 256);
    }

    private void rh() {
        y00.b.f92962a.W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh(boolean z11) {
        nh(z11);
    }

    private void th() {
        c.m();
        this.f57815a.w().observe(this, new a());
        this.f57815a.v().observe(this, new b());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        Trace.beginSection("StartupActivity#onCreate");
        super.onCreate(bundle);
        xc0.c.p();
        if (k.a() == 0) {
            return;
        }
        if ((getIntent().getFlags() & 4194304) != 0) {
            finish();
            return;
        }
        qh();
        setContentView(m.i() ? R.layout.activity_splash_screen : R.layout.activity_startup);
        this.f57815a = (StartupViewModel) ViewModelProviders.of(this).get(StartupViewModel.class);
        NotificationUtils.z(this);
        e.t().m(new l() { // from class: hy.b
            @Override // j70.l
            public final void onFinish() {
                this.f77639a.ph();
            }
        });
        e.t().j(this);
        this.f57815a.z();
        th();
        kh(getIntent());
        Trace.endSection();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        kh(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (k.a() == 0) {
            return;
        }
        this.f57815a.E();
    }
}
