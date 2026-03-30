package com.tplink.iot.kasadevices.common.feature;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.cloud.bean.thing.common.ThingUsageDetail;
import com.tplink.iot.kasadevices.common.view.RuntimeUsageView;
import com.tplink.iot.viewmodel.iotplug.PlugDetailViewModel;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyUsageResult;
import com.tplinkra.iot.devices.DeviceContext;
import uo.i;

/* JADX INFO: loaded from: classes4.dex */
public class UsageKasaStyleActivity extends BaseActivity {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f42304p = "UsageKasaStyleActivity";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f42305q = UsageKasaStyleActivity.class.getSimpleName() + ".EXTRA_KEY_EXTENDER_SMARTPLUG";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f42306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    DeviceContext f42307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PlugDetailViewModel f42308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PlugEnergyMonitorViewModel f42309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EnergyUsageResult f42310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ThingUsage f42311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RuntimeUsageView f42312g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f42313i = "day_energy";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f42314k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f42315o = 0;

    class a implements Observer<ThingUsage> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingUsage thingUsage) {
            if (thingUsage != null) {
                UsageKasaStyleActivity.this.f42311f = thingUsage;
                ThingUsageDetail timeUsage = thingUsage.getTimeUsage();
                thingUsage.getEnergyUsage();
                UsageKasaStyleActivity.this.f42314k = timeUsage.getPast7();
                UsageKasaStyleActivity.this.f42312g.g(UsageKasaStyleActivity.this.f42311f, UsageKasaStyleActivity.this.f42315o);
            }
        }
    }

    class b implements Observer<EnergyUsageResult> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable EnergyUsageResult energyUsageResult) {
            if (!UsageKasaStyleActivity.this.f42308c.d0() || energyUsageResult == null) {
                return;
            }
            UsageKasaStyleActivity.this.f42310e = energyUsageResult;
            UsageKasaStyleActivity usageKasaStyleActivity = UsageKasaStyleActivity.this;
            usageKasaStyleActivity.f42315o = usageKasaStyleActivity.f42310e.getCurrentPower();
            UsageKasaStyleActivity.this.f42312g.h(UsageKasaStyleActivity.this.f42310e, UsageKasaStyleActivity.this.f42314k);
        }
    }

    private void oh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f42306a = intent.getStringExtra(f42305q);
        }
        this.f42307b = t7.a.d(this.f42306a);
    }

    private void ph() {
        oh();
        if (TextUtils.isEmpty(this.f42306a)) {
            return;
        }
        setToolbarTitle(R.string.device_detail_usage);
        this.f42312g = (RuntimeUsageView) findViewById(R.id.energy_monitoring_view);
    }

    public static void qh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) UsageKasaStyleActivity.class);
        intent.putExtra(f42305q, str);
        context.startActivity(intent);
    }

    private void rh() {
        this.f42308c.U().observe(this, new a());
        this.f42308c.W().observe(this, new b());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        qb0.a.k(f42304p, "on Create");
        super.onCreate(bundle);
        setContentView(R.layout.activity_usage_kasa_style);
        this.f42306a = getIntent().getStringExtra(f42305q);
        this.f42308c = (PlugDetailViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f42306a)).get(PlugDetailViewModel.class);
        this.f42309d = (PlugEnergyMonitorViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f42306a)).get(PlugEnergyMonitorViewModel.class);
        ph();
        rh();
        i.C();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f42308c.T();
        this.f42308c.V();
    }
}
