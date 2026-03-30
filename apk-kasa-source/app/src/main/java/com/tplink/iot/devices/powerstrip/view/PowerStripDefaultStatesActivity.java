package com.tplink.iot.devices.powerstrip.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.adapter.iotplug.PowerStripDefaultStatesAdapter;
import com.tplink.iot.databinding.ActivityPowerStripDefaultStatesBinding;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripDefaultStatesViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PowerStripDefaultStatesActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PowerStripDefaultStatesViewModel f40718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f40719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityPowerStripDefaultStatesBinding f40720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PowerStripDefaultStatesAdapter f40721d = new PowerStripDefaultStatesAdapter();

    class a implements Observer<List<BaseALIoTDevice>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<BaseALIoTDevice> list) {
            if (list == null || list.size() == 0) {
                PowerStripDefaultStatesActivity.this.f40721d.s(new ArrayList());
            } else {
                PowerStripDefaultStatesActivity.this.f40721d.s(list);
            }
        }
    }

    public static void fh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) PowerStripDefaultStatesActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    private void initData() {
        this.f40719b = getIntent().getStringExtra("device_id_md5");
        this.f40718a = (PowerStripDefaultStatesViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f40719b)).get(PowerStripDefaultStatesViewModel.class);
    }

    private void initDataBinding() {
        this.f40720c = (ActivityPowerStripDefaultStatesBinding) DataBindingUtil.setContentView(this, R.layout.activity_power_strip_default_states);
    }

    private void initView() {
        setToolbarTitle(getString(R.string.bulb_settings_default_state));
        this.f40720c.f28800a.setLayoutManager(new LinearLayoutManager(this));
        this.f40720c.f28800a.setAdapter(this.f40721d);
    }

    private void subscribeToViewModel() {
        this.f40718a.o().observe(this, new a());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initDataBinding();
        initView();
        subscribeToViewModel();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
