package com.tplink.iot.view.ipcamera.setting.floodlight;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.base.BaseCameraLocationActivity;
import com.tplink.iot.view.iotplug.settings.led.LedOffsetSettingActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightOnTimeViewModel;
import com.tplink.iot.widget.ItemSunriseSunsetSetting;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TimeScrollPickerDialog;
import com.tplink.libtapocameranetwork.model.FloodLightConfig;

/* JADX INFO: loaded from: classes5.dex */
public class FloodLightOnTimeActivity extends BaseCameraLocationActivity implements View.OnClickListener, TimeScrollPickerDialog.a, ItemSunriseSunsetSetting.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MenuItem f54279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f54280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ItemSunriseSunsetSetting f54281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ItemSunriseSunsetSetting f54282g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f54283i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f54284k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f54285o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f54290v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private FloodLightOnTimeViewModel f54291w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private FloodLightConfig f54292x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54277b = "tag_start_time";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f54278c = "tag_end_time";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f54286p = 1200;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f54287q = 420;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f54288r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f54289s = 0;

    private void initView() {
        setToolbarTitle(getString(R.string.floodlight_on_time));
        this.f54281f = (ItemSunriseSunsetSetting) findViewById(R.id.item_sunrise_sunset);
        this.f54282g = (ItemSunriseSunsetSetting) findViewById(R.id.item_custom);
        this.f54280e = findViewById(R.id.ll_item_custom_child);
        this.f54283i = (TextView) findViewById(R.id.tv_start_time);
        this.f54284k = (TextView) findViewById(R.id.tv_end_time);
        this.f54285o = (TextView) findViewById(R.id.tv_next_day);
        this.f54281f.setOnClickListener(this);
        this.f54282g.setOnClickListener(this);
        this.f54281f.setOnOffsetSettingClickListener(this);
        this.f54283i.setOnClickListener(this);
        this.f54284k.setOnClickListener(this);
        this.f54285o.setOnClickListener(this);
    }

    private boolean oh() {
        FloodLightConfig floodLightConfig = this.f54292x;
        if (floodLightConfig == null) {
            return true;
        }
        if (TextUtils.equals(floodLightConfig.getArmingScheduleMode(), "sun_based")) {
            return (!this.f54282g.b() && this.f54292x.getSunsetOffset() == String.valueOf(this.f54288r) && this.f54292x.getSunriseOffset() == String.valueOf(this.f54289s)) ? false : true;
        }
        if (!TextUtils.equals(this.f54292x.getArmingScheduleMode(), "custom") || this.f54281f.b()) {
            return true;
        }
        try {
            int i11 = Integer.parseInt(this.f54292x.getStartTime());
            int i12 = Integer.parseInt(this.f54292x.getEndTime());
            if (TextUtils.isEmpty(this.f54292x.getStartTime()) || TextUtils.isEmpty(this.f54292x.getEndTime()) || i11 != this.f54286p) {
                return true;
            }
            return i12 != this.f54287q;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh(Boolean bool) {
        if (bool.booleanValue()) {
            finish();
        } else {
            com.tplink.libbaseui.base.utils.f0.C(this, getString(R.string.operation_failed_try_again));
        }
    }

    public static void rh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) FloodLightOnTimeActivity.class);
        intent.putExtra("device_id_md5", str);
        activity.startActivity(intent);
    }

    private void sh() {
        if (this.f54281f.b()) {
            this.f54291w.B("sun_based", this.f54289s, this.f54288r);
        } else {
            this.f54291w.w(this.f54286p, this.f54287q);
        }
    }

    private void th(boolean z11) {
        if (z11) {
            this.f54281f.setChecked(true);
            this.f54282g.setChecked(false);
            this.f54280e.setVisibility(8);
        } else {
            this.f54281f.setChecked(false);
            this.f54282g.setChecked(true);
            this.f54280e.setVisibility(0);
        }
        MenuItem menuItem = this.f54279d;
        if (menuItem != null) {
            menuItem.setEnabled(oh());
        }
    }

    private void uh() {
        this.f54291w.s().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54334a.ph((FloodLightConfig) obj);
            }
        });
        this.f54291w.t().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54335a.qh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vh, reason: merged with bridge method [inline-methods] */
    public void ph(FloodLightConfig floodLightConfig) {
        this.f54292x = floodLightConfig;
        if (floodLightConfig != null) {
            try {
                if (TextUtils.equals("custom", floodLightConfig.getArmingScheduleMode())) {
                    this.f54286p = TextUtils.isEmpty(floodLightConfig.getStartTime()) ? 1200 : Integer.parseInt(floodLightConfig.getStartTime());
                    this.f54287q = TextUtils.isEmpty(floodLightConfig.getEndTime()) ? 420 : Integer.parseInt(floodLightConfig.getEndTime());
                    th(false);
                } else {
                    if (!TextUtils.isEmpty(floodLightConfig.getSunriseOffset())) {
                        this.f54289s = Integer.parseInt(floodLightConfig.getSunriseOffset());
                    }
                    if (!TextUtils.isEmpty(floodLightConfig.getSunsetOffset())) {
                        this.f54288r = Integer.parseInt(floodLightConfig.getSunsetOffset());
                    }
                    th(true);
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (!jh(this.f54290v)) {
            th(false);
        }
        this.f54281f.setOffset(getString((this.f54288r == 0 && this.f54289s == 0) ? R.string.no_offset : R.string.offset));
        this.f54283i.setText(com.tplink.libbaseui.base.utils.y.a(this, this.f54286p));
        this.f54284k.setText(com.tplink.libbaseui.base.utils.y.a(this, this.f54287q));
        this.f54285o.setVisibility(this.f54286p <= this.f54287q ? 4 : 0);
    }

    @Override // com.tplink.iot.base.BaseCameraLocationActivity
    public void hh() {
        this.f54291w.A();
        th(true);
        MenuItem menuItem = this.f54279d;
        if (menuItem != null) {
            menuItem.setEnabled(true);
        }
    }

    @Override // com.tplink.iot.base.BaseCameraLocationActivity
    public boolean jh(String str) {
        return this.f54291w.getMHasSetLocationInfo();
    }

    @Override // com.tplink.iot.base.BaseCameraLocationActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 101 && intent != null) {
            this.f54288r = intent.getIntExtra("tag_sunset_offset", 0);
            int intExtra = intent.getIntExtra("tag_sunrise_offset", 0);
            this.f54289s = intExtra;
            this.f54281f.setOffset(getString((this.f54288r == 0 && intExtra == 0) ? R.string.no_offset : R.string.offset));
            MenuItem menuItem = this.f54279d;
            if (menuItem != null) {
                menuItem.setEnabled(oh());
            }
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.item_custom /* 2131364701 */:
                th(false);
                break;
            case R.id.item_sunrise_sunset /* 2131364871 */:
                fh(this.f54290v);
                break;
            case R.id.tv_end_time /* 2131369268 */:
            case R.id.tv_next_day /* 2131369584 */:
                com.tplink.libbaseui.base.utils.x.a(getSupportFragmentManager(), this.f54287q, true, true, this.f54286p, this, this.f54278c);
                break;
            case R.id.tv_start_time /* 2131370014 */:
                com.tplink.libbaseui.base.utils.x.a(getSupportFragmentManager(), this.f54286p, true, false, this.f54287q, this, this.f54277b);
                break;
        }
    }

    @Override // com.tplink.iot.base.BaseCameraLocationActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_flood_light_on_time);
        this.f54290v = getIntent().getStringExtra("device_id_md5");
        this.f54291w = (FloodLightOnTimeViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, this.f54290v)).get(FloodLightOnTimeViewModel.class);
        initView();
        uh();
        this.f54291w.v();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.f54279d = menu.findItem(R.id.common_save);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.iot.widget.ItemSunriseSunsetSetting.b
    public void onOffsetSettingClick(View view) {
        if (view.getId() == R.id.item_sunrise_sunset) {
            LedOffsetSettingActivity.eh(this, this.f54288r, this.f54289s);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            sh();
            com.tplink.libbaseui.base.utils.f0.w(this);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f54283i.setText(com.tplink.libbaseui.base.utils.y.a(this, this.f54286p));
        this.f54284k.setText(com.tplink.libbaseui.base.utils.y.a(this, this.f54287q));
    }

    @Override // com.tplink.libbaseui.base.widget.TimeScrollPickerDialog.a
    public void x7(TimeScrollPickerDialog timeScrollPickerDialog, int i11) {
        if (this.f54277b.equals(timeScrollPickerDialog.getTag())) {
            this.f54286p = i11;
            this.f54283i.setText(com.tplink.libbaseui.base.utils.y.a(this, i11));
        } else if (this.f54278c.equals(timeScrollPickerDialog.getTag())) {
            this.f54287q = i11;
            this.f54284k.setText(com.tplink.libbaseui.base.utils.y.a(this, i11));
        }
        this.f54285o.setVisibility(this.f54286p > this.f54287q ? 0 : 4);
        this.f54279d.setEnabled(oh());
    }
}
