package com.tplink.iot.kasadevices.common.feature;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle;
import com.tplink.iot.base.BaseLocationActivity;
import com.tplink.iot.cloud.enumerate.RuleTimeType;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.y;

/* JADX INFO: loaded from: classes4.dex */
public class SelectAwayModeKasaStyleActivity extends BaseLocationActivity implements TimePickerSlidingPanelTapoStyle.a, TimePickerSlidingPanelTapoStyle.d, TimePickerSlidingPanelTapoStyle.b, TimePickerSlidingPanelTapoStyle.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f42265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f42266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimePickerSlidingPanelTapoStyle f42267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f42268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f42269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f42270g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f42271i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RuleTimeType f42272k = RuleTimeType.NORMAL;

    private void initData() {
        Resources resources;
        int i11;
        if (getIntent() != null) {
            this.f42268e = getIntent().getStringExtra("device_id_md5");
            RuleTimeType ruleTimeType = (RuleTimeType) getIntent().getSerializableExtra("tag_mode");
            this.f42272k = ruleTimeType;
            if (ruleTimeType == null) {
                this.f42272k = RuleTimeType.NORMAL;
            }
            RuleTimeType ruleTimeType2 = this.f42272k;
            if (ruleTimeType2 == RuleTimeType.SUNRISE) {
                this.f42269f = getIntent().getIntExtra("tag_sunset_offset", 0);
            } else if (ruleTimeType2 == RuleTimeType.SUNSET) {
                this.f42270g = getIntent().getIntExtra("tag_sunset_offset", 0);
            } else {
                this.f42271i = getIntent().getIntExtra("tag_sunset_offset", 0);
            }
            if (getIntent().getIntExtra("request_code", 1) == 1) {
                resources = getResources();
                i11 = R.string.common_start_time;
            } else {
                resources = getResources();
                i11 = R.string.common_end_time;
            }
            setToolbarTitle(resources.getString(i11));
        }
    }

    @SuppressLint({"SetTextI18n"})
    private void nh() {
        this.f42265b = (TextView) findViewById(R.id.selected_time_option_display);
        this.f42266c = (TextView) findViewById(R.id.selected_time_display);
        TimePickerSlidingPanelTapoStyle timePickerSlidingPanelTapoStyle = (TimePickerSlidingPanelTapoStyle) findViewById(R.id.time_picker_panel);
        this.f42267d = timePickerSlidingPanelTapoStyle;
        timePickerSlidingPanelTapoStyle.e(true, true, null, this, this, this, this, false);
        this.f42267d.setTimeOption(this.f42272k);
        RuleTimeType ruleTimeType = this.f42272k;
        if (ruleTimeType == RuleTimeType.NORMAL) {
            this.f42267d.setTpTime(this.f42271i);
            this.f42265b.setText(getString(R.string.custom_time));
            this.f42266c.setText(y.a(this, this.f42271i));
        } else if (ruleTimeType == RuleTimeType.SUNRISE) {
            this.f42267d.setOffset(this.f42269f);
            this.f42265b.setText(getString(R.string.sunrise));
            this.f42266c.setText(y.r(this, this.f42269f));
        } else {
            this.f42267d.setAwayModeOffset(this.f42270g, RuleTimeType.SUNSET);
            this.f42265b.setText(getString(R.string.sunset));
            this.f42266c.setText(y.r(this, this.f42270g));
        }
    }

    public static void oh(Activity activity, String str, int i11, RuleTimeType ruleTimeType, int i12) {
        Intent intent = new Intent(activity, (Class<?>) SelectAwayModeKasaStyleActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("tag_sunset_offset", i12);
        intent.putExtra("tag_mode", ruleTimeType);
        intent.putExtra("request_code", i11);
        activity.startActivityForResult(intent, i11);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle.c
    @SuppressLint({"SetTextI18n"})
    public void D4(int i11) {
        if (this.f42272k != RuleTimeType.SUNSET) {
            return;
        }
        this.f42266c.setText(y.r(this, i11));
    }

    public void J0() {
        Intent intent = new Intent();
        this.f42272k = this.f42267d.getTimeOption();
        this.f42269f = this.f42267d.getOffsetMins();
        this.f42270g = this.f42267d.getOffsetMins();
        this.f42271i = this.f42267d.getMinutes();
        intent.putExtra("tag_mode", this.f42272k);
        RuleTimeType ruleTimeType = this.f42272k;
        if (ruleTimeType == RuleTimeType.SUNRISE) {
            intent.putExtra("tag_sunset_offset", this.f42269f);
        } else if (ruleTimeType == RuleTimeType.SUNSET) {
            intent.putExtra("tag_sunset_offset", this.f42270g);
        } else {
            intent.putExtra("tag_sunset_offset", this.f42271i);
        }
        setResult(-1, intent);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle.d
    public void me(int i11) {
        if (this.f42272k != RuleTimeType.NORMAL) {
            return;
        }
        this.f42266c.setText(y.a(this, i11));
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle.b
    @SuppressLint({"SetTextI18n"})
    public void ng(int i11) {
        if (this.f42272k != RuleTimeType.SUNRISE) {
            return;
        }
        this.f42266c.setText(y.r(this, i11));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        J0();
        super.onBackPressed();
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_select_away_mode_kasa_style);
        initData();
        nh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            J0();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle.a
    public void r9(@NonNull RuleTimeType ruleTimeType) {
        RuleTimeType ruleTimeType2 = RuleTimeType.SUNRISE;
        if (ruleTimeType == ruleTimeType2 || ruleTimeType == RuleTimeType.SUNSET) {
            fh(this.f42268e);
        }
        this.f42272k = ruleTimeType;
        if (ruleTimeType == RuleTimeType.NORMAL) {
            this.f42265b.setText(getString(R.string.custom_time));
            this.f42266c.setText(y.a(this, this.f42267d.getMinutes()));
        } else if (ruleTimeType == ruleTimeType2) {
            this.f42265b.setText(getString(R.string.sunrise));
            this.f42266c.setText(y.r(this, this.f42267d.getOffsetMins()));
        } else {
            this.f42265b.setText(getString(R.string.sunset));
            this.f42266c.setText(y.r(this, this.f42267d.getOffsetMins()));
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity
    public void hh() {
    }
}
