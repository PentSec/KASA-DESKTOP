package com.tplink.iot.kasadevices.common.feature;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.cloud.bean.thing.common.ThingUsageDetail;
import com.tplink.iot.viewmodel.iotplug.PlugDetailViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplinkra.iot.devices.DeviceContext;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import uo.i;

/* JADX INFO: loaded from: classes4.dex */
public class RuntimeKasaStyleActivity extends BaseActivity {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f42199o = "RuntimeKasaStyleActivity";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f42200p = RuntimeKasaStyleActivity.class.getSimpleName() + ".EXTRA_KEY_EXTENDER_SMARTPLUG";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f42201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    DeviceContext f42202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PlugDetailViewModel f42203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ThingUsage f42204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f42205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f42206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f42207g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f42208i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f42209k;

    class a implements Observer<IoTPlugDevice> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable IoTPlugDevice ioTPlugDevice) {
            if (ioTPlugDevice != null) {
                ThingUsage thingUsage = new ThingUsage();
                ThingUsageDetail thingUsageDetail = new ThingUsageDetail();
                thingUsageDetail.setToday(ioTPlugDevice.getTimeUsageToday());
                thingUsageDetail.setPast7(ioTPlugDevice.getTimeUsagePast7());
                thingUsageDetail.setPast30(ioTPlugDevice.getTimeUsagePast30());
                thingUsage.setTimeUsage(thingUsageDetail);
                if (RuntimeKasaStyleActivity.this.f42203c.b0()) {
                    return;
                }
                RuntimeKasaStyleActivity.this.qh(thingUsage);
                i.A(RuntimeKasaStyleActivity.this.f42201a, thingUsage);
            }
        }
    }

    class b implements Observer<ThingUsage> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingUsage thingUsage) {
            RuntimeKasaStyleActivity.this.f42204d = thingUsage;
            if (RuntimeKasaStyleActivity.this.f42203c.b0()) {
                RuntimeKasaStyleActivity runtimeKasaStyleActivity = RuntimeKasaStyleActivity.this;
                runtimeKasaStyleActivity.qh(runtimeKasaStyleActivity.f42204d);
                i.A(RuntimeKasaStyleActivity.this.f42201a, thingUsage);
            }
        }
    }

    private String jh(double d11) {
        double d12 = d11 / 60.0d;
        DecimalFormat decimalFormat = d12 >= 100.0d ? new DecimalFormat("000") : d12 >= 10.0d ? new DecimalFormat(IdManager.DEFAULT_VERSION_NAME) : new DecimalFormat("0.00");
        decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
        return decimalFormat.format(d12);
    }

    private void kh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f42201a = intent.getStringExtra(f42200p);
        }
        this.f42202b = t7.a.d(this.f42201a);
    }

    private void lh() {
        kh();
        if (TextUtils.isEmpty(this.f42201a)) {
            return;
        }
        setToolbarTitle(R.string.runtime_title);
        this.f42205e = (TextView) findViewById(R.id.today_total_runtime);
        this.f42206f = (TextView) findViewById(R.id.past_7_daily_tv);
        this.f42207g = (TextView) findViewById(R.id.past_7_total_runtime_tv);
        this.f42208i = (TextView) findViewById(R.id.past_30_daily_tv);
        this.f42209k = (TextView) findViewById(R.id.past_30_total_runtime_tv);
    }

    public static void mh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) RuntimeKasaStyleActivity.class);
        intent.putExtra(f42200p, str);
        context.startActivity(intent);
    }

    private void nh() {
        this.f42203c.P().observe(this, new a());
        this.f42203c.U().observe(this, new b());
    }

    private void oh() {
        DeviceContext deviceContextD = t7.a.d(this.f42201a);
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("usage_runtime_begin").g(AnalyticsUtil.a(deviceContextD)).h());
        com.tplink.hellotp.tpanalytics.a.e(com.tplink.hellotp.tpanalytics.b.c().i("usage_runtime_end").g(AnalyticsUtil.a(deviceContextD)).h());
    }

    private void ph() {
        com.tplink.hellotp.tpanalytics.a.a(com.tplink.hellotp.tpanalytics.b.c().i("usage_runtime_end").g(AnalyticsUtil.a(t7.a.d(this.f42201a))).h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh(ThingUsage thingUsage) {
        ThingUsageDetail timeUsage = thingUsage != null ? thingUsage.getTimeUsage() : null;
        this.f42206f.setText(timeUsage == null ? getString(R.string.statistics_not_available) : jh(timeUsage.getPast7() / 7.0f));
        this.f42207g.setText(timeUsage == null ? getString(R.string.statistics_not_available) : jh(timeUsage.getPast7()));
        this.f42208i.setText(timeUsage == null ? getString(R.string.statistics_not_available) : jh(timeUsage.getPast30() / 30.0f));
        this.f42209k.setText(timeUsage == null ? getString(R.string.statistics_not_available) : jh(timeUsage.getPast30()));
        this.f42205e.setText(timeUsage == null ? getString(R.string.statistics_not_available) : jh(timeUsage.getToday()));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        qb0.a.k(f42199o, "on Create");
        super.onCreate(bundle);
        setContentView(R.layout.activity_runtime_kasa_style);
        this.f42201a = getIntent().getStringExtra(f42200p);
        this.f42203c = (PlugDetailViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f42201a)).get(PlugDetailViewModel.class);
        lh();
        nh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f42203c.d0()) {
            this.f42203c.V();
        } else if (this.f42203c.b0()) {
            this.f42203c.T();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        oh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        ph();
    }
}
