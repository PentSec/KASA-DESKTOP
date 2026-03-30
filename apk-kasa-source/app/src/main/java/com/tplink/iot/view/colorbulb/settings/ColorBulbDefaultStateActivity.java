package com.tplink.iot.view.colorbulb.settings;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.viewmodel.iotbulb.BulbSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.colorbulb.ColorPresetEditWrapView;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.bulb.IoTBulbDevice;
import uo.c;

/* JADX INFO: loaded from: classes5.dex */
public class ColorBulbDefaultStateActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f49799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RadioGroup f49800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinearLayout f49801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RadioGroup f49802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorPresetEditWrapView f49803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BulbSettingViewModel f49804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f49805g = false;

    class a implements Observer<IoTBulbDevice> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable IoTBulbDevice ioTBulbDevice) {
            if (ioTBulbDevice == null || ioTBulbDevice.getDefaultStates() == null || ioTBulbDevice.getDefaultStates().getType() == null) {
                return;
            }
            String type = ioTBulbDevice.getDefaultStates().getType();
            if (ColorBulbDefaultStateActivity.this.f49805g) {
                return;
            }
            ColorBulbDefaultStateActivity.this.f49805g = true;
            if (TextUtils.equals(type, "custom")) {
                ColorBulbDefaultStateActivity.this.f49800b.check(R.id.rb_state_custom);
            } else {
                ColorBulbDefaultStateActivity.this.f49800b.check(R.id.rb_state_last);
            }
            String rePowerType = ioTBulbDevice.getDefaultStates().getRePowerType();
            if (rePowerType == null) {
                ColorBulbDefaultStateActivity.this.f49801c.setVisibility(8);
            } else if ("always_on".equals(rePowerType)) {
                ColorBulbDefaultStateActivity.this.f49801c.setVisibility(0);
                ColorBulbDefaultStateActivity.this.f49802d.check(R.id.rb_re_power_state_always_on);
            } else {
                ColorBulbDefaultStateActivity.this.f49801c.setVisibility(0);
                ColorBulbDefaultStateActivity.this.f49802d.check(R.id.rb_re_power_state_last_state);
            }
            ColorBulbDefaultStateActivity.this.f49803e.setLightStates(ioTBulbDevice.getDefaultStates().getLightState());
        }
    }

    class b implements RadioGroup.OnCheckedChangeListener {
        b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i11) {
            ColorBulbDefaultStateActivity.this.f49803e.setVisibility(i11 == R.id.rb_state_custom ? 0 : 8);
        }
    }

    private DefaultStatesBean kh() {
        DefaultStatesBean defaultStatesBean = new DefaultStatesBean();
        if (this.f49800b.getCheckedRadioButtonId() == R.id.rb_state_last) {
            defaultStatesBean.setType("last_states");
            defaultStatesBean.setLightState(null);
        } else {
            defaultStatesBean.setType("custom");
            defaultStatesBean.setLightState(this.f49803e.getLightState());
        }
        if (this.f49801c.getVisibility() == 0) {
            defaultStatesBean.setRePowerType(this.f49802d.getCheckedRadioButtonId() == R.id.rb_re_power_state_always_on ? "always_on" : "last_states");
        }
        return defaultStatesBean;
    }

    private void lh() {
        setToolbarTitle(R.string.bulb_settings_default_state);
        this.f49800b = (RadioGroup) findViewById(R.id.rg_state);
        this.f49803e = (ColorPresetEditWrapView) findViewById(R.id.color_edit_preset_view);
        this.f49800b.setOnCheckedChangeListener(new b());
        this.f49801c = (LinearLayout) findViewById(R.id.ll_re_power);
        this.f49802d = (RadioGroup) findViewById(R.id.rg_re_power_state);
    }

    private void mh() {
        this.f49804f.A().observe(this, new a());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_color_bulb_default_state);
        this.f49799a = getIntent().getStringExtra("device_id_md5");
        this.f49804f = (BulbSettingViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f49799a)).get(BulbSettingViewModel.class);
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
            this.f49804f.M(kh());
            c.b(this.f49799a, defaultStatesBeanKh);
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
