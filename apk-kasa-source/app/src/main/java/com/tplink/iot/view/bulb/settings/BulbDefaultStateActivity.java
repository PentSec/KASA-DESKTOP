package com.tplink.iot.view.bulb.settings;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripBulbDefaultStatesViewModel;
import com.tplink.iot.viewmodel.iotbulb.BulbSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.bulb.IoTBulbDevice;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class BulbDefaultStateActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f49458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RadioGroup f49459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinearLayout f49460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RadioGroup f49461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BulbBrightnessView f49462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BulbSettingViewModel f49463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f49464g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PowerStripBulbDefaultStatesViewModel f49465i;

    class a implements Observer<IoTBulbDevice> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable IoTBulbDevice ioTBulbDevice) {
            if (ioTBulbDevice == null || ioTBulbDevice.getDefaultStates() == null || ioTBulbDevice.getDefaultStates().getBrightness() == null) {
                return;
            }
            DefaultStatesBean.BrightnessBean brightness = ioTBulbDevice.getDefaultStates().getBrightness();
            if (BulbDefaultStateActivity.this.f49464g) {
                return;
            }
            BulbDefaultStateActivity.this.f49464g = true;
            if (TextUtils.equals(brightness.getType(), "custom")) {
                BulbDefaultStateActivity.this.f49459b.check(R.id.rb_state_custom);
                BulbDefaultStateActivity.this.f49462e.setBrightness(brightness.getValue());
            } else {
                BulbDefaultStateActivity.this.f49459b.check(R.id.rb_state_last);
            }
            String rePowerType = ioTBulbDevice.getDefaultStates().getRePowerType();
            if (rePowerType == null) {
                BulbDefaultStateActivity.this.f49460c.setVisibility(8);
            } else if ("always_on".equals(rePowerType)) {
                BulbDefaultStateActivity.this.f49460c.setVisibility(0);
                BulbDefaultStateActivity.this.f49461d.check(R.id.rb_re_power_state_always_on);
            } else {
                BulbDefaultStateActivity.this.f49460c.setVisibility(0);
                BulbDefaultStateActivity.this.f49461d.check(R.id.rb_re_power_state_last_state);
            }
        }
    }

    class b implements Observer<List<Integer>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Integer> list) {
            BulbDefaultStateActivity.this.f49462e.setPresets(list);
        }
    }

    class c implements Observer<IoTPowerStripDevice> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(IoTPowerStripDevice ioTPowerStripDevice) {
            if (ioTPowerStripDevice == null || ioTPowerStripDevice.getDefaultStates() == null || ioTPowerStripDevice.getDefaultStates().getBrightness() == null) {
                return;
            }
            DefaultStatesBean.BrightnessBean brightness = ioTPowerStripDevice.getDefaultStates().getBrightness();
            if (BulbDefaultStateActivity.this.f49464g) {
                return;
            }
            BulbDefaultStateActivity.this.f49464g = true;
            if (TextUtils.equals(brightness.getType(), "custom")) {
                BulbDefaultStateActivity.this.f49459b.check(R.id.rb_state_custom);
                BulbDefaultStateActivity.this.f49462e.setBrightness(brightness.getValue());
            } else {
                BulbDefaultStateActivity.this.f49459b.check(R.id.rb_state_last);
            }
            String rePowerType = ioTPowerStripDevice.getDefaultStates().getRePowerType();
            if (rePowerType == null) {
                BulbDefaultStateActivity.this.f49460c.setVisibility(8);
            } else if ("always_on".equals(rePowerType)) {
                BulbDefaultStateActivity.this.f49460c.setVisibility(0);
                BulbDefaultStateActivity.this.f49461d.check(R.id.rb_re_power_state_always_on);
            } else {
                BulbDefaultStateActivity.this.f49460c.setVisibility(0);
                BulbDefaultStateActivity.this.f49461d.check(R.id.rb_re_power_state_last_state);
            }
        }
    }

    class d implements RadioGroup.OnCheckedChangeListener {
        d() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i11) {
            if (i11 == R.id.rb_state_custom) {
                BulbDefaultStateActivity.this.f49462e.setVisibility(0);
            } else {
                BulbDefaultStateActivity.this.f49462e.setVisibility(8);
            }
        }
    }

    private DefaultStatesBean kh() {
        DefaultStatesBean defaultStatesBean = new DefaultStatesBean();
        DefaultStatesBean.BrightnessBean brightnessBean = new DefaultStatesBean.BrightnessBean();
        brightnessBean.setType(this.f49459b.getCheckedRadioButtonId() == R.id.rb_state_last ? "last_states" : "custom");
        brightnessBean.setValue(this.f49459b.getCheckedRadioButtonId() == R.id.rb_state_last ? null : Integer.valueOf(this.f49462e.getBrightness()));
        defaultStatesBean.setBrightness(brightnessBean);
        if (this.f49460c.getVisibility() == 0) {
            defaultStatesBean.setRePowerType(this.f49461d.getCheckedRadioButtonId() == R.id.rb_re_power_state_always_on ? "always_on" : "last_states");
        }
        return defaultStatesBean;
    }

    private void lh() {
        setToolbarTitle(R.string.bulb_settings_default_state);
        this.f49459b = (RadioGroup) findViewById(R.id.rg_state);
        this.f49462e = (BulbBrightnessView) findViewById(R.id.brightness_setting_view);
        this.f49459b.check(R.id.rb_state_last);
        this.f49462e.setVisibility(8);
        this.f49459b.setOnCheckedChangeListener(new d());
        this.f49460c = (LinearLayout) findViewById(R.id.ll_re_power);
        this.f49461d = (RadioGroup) findViewById(R.id.rg_re_power_state);
        if (this.f49465i != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(1);
            arrayList.add(25);
            arrayList.add(50);
            arrayList.add(75);
            arrayList.add(100);
            this.f49462e.setPresets(arrayList);
        }
    }

    private void mh() {
        BulbSettingViewModel bulbSettingViewModel = this.f49463f;
        if (bulbSettingViewModel != null) {
            bulbSettingViewModel.A().observe(this, new a());
            this.f49463f.z().observe(this, new b());
        } else {
            PowerStripBulbDefaultStatesViewModel powerStripBulbDefaultStatesViewModel = this.f49465i;
            if (powerStripBulbDefaultStatesViewModel != null) {
                powerStripBulbDefaultStatesViewModel.o().observe(this, new c());
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (m.i()) {
            setContentView(R.layout.activity_bulb_default_state_kasa_style);
        } else {
            setContentView(R.layout.activity_bulb_default_state);
        }
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f49458a = stringExtra;
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(stringExtra);
        if (baseALIoTDeviceW0 == null || !baseALIoTDeviceW0.isTapoPowerStrip()) {
            this.f49463f = (BulbSettingViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f49458a)).get(BulbSettingViewModel.class);
        } else {
            this.f49465i = (PowerStripBulbDefaultStatesViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f49458a)).get(PowerStripBulbDefaultStatesViewModel.class);
        }
        lh();
        mh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            DefaultStatesBean defaultStatesBeanKh = kh();
            BulbSettingViewModel bulbSettingViewModel = this.f49463f;
            if (bulbSettingViewModel != null) {
                bulbSettingViewModel.M(kh());
            } else {
                this.f49465i.q(kh());
            }
            uo.c.b(this.f49458a, defaultStatesBeanKh);
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
