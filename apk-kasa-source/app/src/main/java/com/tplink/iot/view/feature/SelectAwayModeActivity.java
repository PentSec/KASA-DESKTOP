package com.tplink.iot.view.feature;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.tplink.iot.base.BaseLocationActivity;
import com.tplink.iot.cloud.enumerate.RuleTimeType;
import com.tplink.iot.widget.ItemSunriseSunsetSetting;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.x;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.InnerTimePicker;
import com.tplink.libbaseui.base.widget.TimeOffsetPickerDialog;
import so.a;

/* JADX INFO: loaded from: classes5.dex */
public class SelectAwayModeActivity extends BaseLocationActivity implements InnerTimePicker.a, TimeOffsetPickerDialog.a, View.OnClickListener, ItemSunriseSunsetSetting.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InnerTimePicker f50082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ItemSunriseSunsetSetting f50083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ItemSunriseSunsetSetting f50084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ItemSunriseSunsetSetting f50085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f50086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f50087g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f50088i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f50089k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RuleTimeType f50090o = RuleTimeType.NORMAL;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f50091p;

    private void initData() {
        Resources resources;
        int i11;
        if (getIntent() != null) {
            this.f50086f = getIntent().getStringExtra("device_id_md5");
            RuleTimeType ruleTimeType = (RuleTimeType) getIntent().getSerializableExtra("tag_mode");
            this.f50090o = ruleTimeType;
            if (ruleTimeType == null) {
                this.f50090o = RuleTimeType.NORMAL;
            }
            RuleTimeType ruleTimeType2 = this.f50090o;
            if (ruleTimeType2 == RuleTimeType.SUNRISE) {
                this.f50087g = getIntent().getIntExtra("tag_sunset_offset", 0);
            } else if (ruleTimeType2 == RuleTimeType.SUNSET) {
                this.f50088i = getIntent().getIntExtra("tag_sunset_offset", 0);
            } else {
                this.f50089k = getIntent().getIntExtra("tag_sunset_offset", 0);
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

    private void nh() {
        this.f50082b = (InnerTimePicker) findViewById(R.id.inner_time_select_view);
        this.f50083c = (ItemSunriseSunsetSetting) findViewById(R.id.item_sunrise);
        this.f50084d = (ItemSunriseSunsetSetting) findViewById(R.id.item_sunset);
        this.f50085e = (ItemSunriseSunsetSetting) findViewById(R.id.item_custom);
        this.f50083c.setOnClickListener(this);
        this.f50084d.setOnClickListener(this);
        this.f50085e.setOnClickListener(this);
        this.f50083c.setOnOffsetSettingClickListener(this);
        this.f50084d.setOnOffsetSettingClickListener(this);
        this.f50085e.setOnOffsetSettingClickListener(this);
        this.f50082b.setOnTimePickerChangeListener(this);
        this.f50082b.setMinuteOfDay(this.f50089k);
        RuleTimeType ruleTimeType = this.f50090o;
        if (ruleTimeType == RuleTimeType.SUNSET) {
            this.f50084d.setChecked(true);
            this.f50083c.setChecked(false);
            this.f50085e.setChecked(false);
            this.f50084d.setOffset(y.q(this, this.f50088i));
            this.f50082b.setVisibility(8);
        } else if (ruleTimeType == RuleTimeType.SUNRISE) {
            this.f50084d.setChecked(false);
            this.f50083c.setChecked(true);
            this.f50085e.setChecked(false);
            this.f50082b.setVisibility(8);
            this.f50083c.setOffset(y.q(this, this.f50087g));
        } else {
            this.f50084d.setChecked(false);
            this.f50083c.setChecked(false);
            this.f50085e.setChecked(true);
            this.f50082b.setVisibility(0);
        }
        if (a.l(this.f50086f)) {
            return;
        }
        this.f50083c.setVisibility(8);
        this.f50084d.setVisibility(8);
    }

    public static void oh(Activity activity, String str, int i11, RuleTimeType ruleTimeType, int i12) {
        Intent intent = new Intent(activity, (Class<?>) SelectAwayModeActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("tag_sunset_offset", i12);
        intent.putExtra("tag_mode", ruleTimeType);
        intent.putExtra("request_code", i11);
        activity.startActivityForResult(intent, i11);
    }

    @Override // com.tplink.libbaseui.base.widget.TimeOffsetPickerDialog.a
    public void I5(TimeOffsetPickerDialog timeOffsetPickerDialog, int i11) {
        if (TextUtils.equals(timeOffsetPickerDialog.getTag(), "tag_sunrise_offset_picker")) {
            this.f50087g = i11;
            this.f50090o = RuleTimeType.SUNRISE;
            this.f50083c.setOffset(y.q(this, i11));
        } else if (TextUtils.equals(timeOffsetPickerDialog.getTag(), "tag_sunset_offset_picker")) {
            this.f50088i = i11;
            this.f50090o = RuleTimeType.SUNSET;
            this.f50084d.setOffset(y.q(this, i11));
        }
    }

    @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
    public void R1() {
        this.f50089k = this.f50082b.getMinutesOfDay();
    }

    @Override // android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putExtra("tag_mode", this.f50090o);
        RuleTimeType ruleTimeType = this.f50090o;
        if (ruleTimeType == RuleTimeType.SUNRISE) {
            intent.putExtra("tag_sunset_offset", this.f50087g);
        } else if (ruleTimeType == RuleTimeType.SUNSET) {
            intent.putExtra("tag_sunset_offset", this.f50088i);
        } else {
            intent.putExtra("tag_sunset_offset", this.f50089k);
        }
        setResult(-1, intent);
        super.finish();
    }

    @Override // com.tplink.iot.base.BaseLocationActivity
    public void hh() {
        if (kh(this.f50086f)) {
            int i11 = this.f50091p;
            if (i11 == R.id.item_sunrise) {
                onClick(this.f50083c);
            } else {
                if (i11 != R.id.item_sunset) {
                    return;
                }
                onClick(this.f50084d);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!kh(this.f50086f) && view.getId() != R.id.item_custom) {
            this.f50091p = view.getId();
            fh(this.f50086f);
            onClick(this.f50085e);
            return;
        }
        int id2 = view.getId();
        if (id2 == R.id.item_custom) {
            this.f50090o = RuleTimeType.NORMAL;
            this.f50083c.setChecked(false);
            this.f50084d.setChecked(false);
            this.f50085e.setChecked(true);
            this.f50082b.setVisibility(0);
            return;
        }
        if (id2 == R.id.item_sunrise) {
            this.f50090o = RuleTimeType.SUNRISE;
            this.f50083c.setChecked(true);
            this.f50084d.setChecked(false);
            this.f50085e.setChecked(false);
            this.f50082b.setVisibility(8);
            return;
        }
        if (id2 != R.id.item_sunset) {
            return;
        }
        this.f50090o = RuleTimeType.SUNSET;
        this.f50083c.setChecked(false);
        this.f50084d.setChecked(true);
        this.f50085e.setChecked(false);
        this.f50082b.setVisibility(8);
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_select_away_mode);
        initData();
        nh();
    }

    @Override // com.tplink.iot.widget.ItemSunriseSunsetSetting.b
    public void onOffsetSettingClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.item_sunrise) {
            x.c(getSupportFragmentManager(), this.f50087g, this, "tag_sunrise_offset_picker");
        } else {
            if (id2 != R.id.item_sunset) {
                return;
            }
            x.c(getSupportFragmentManager(), this.f50088i, this, "tag_sunset_offset_picker");
        }
    }
}
