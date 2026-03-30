package com.tplink.iot.kasadevicefeature.led;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.base.BaseLocationActivity;
import com.tplink.iot.viewmodel.iotplug.LedStatusViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.ItemSunriseSunsetSetting;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.x;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.TimeScrollPickerDialog;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedNightModeBean;

/* JADX INFO: loaded from: classes4.dex */
public class KasaLedScheduleActivity extends BaseLocationActivity implements View.OnClickListener, TimeScrollPickerDialog.a, ItemSunriseSunsetSetting.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private View f42119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f42120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ItemSunriseSunsetSetting f42121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ItemSunriseSunsetSetting f42122g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f42123i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f42124k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f42125o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f42130v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private LedStatusViewModel f42131w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private LedNightModeBean f42132x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f42117b = "tag_start_time";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f42118c = "tag_end_time";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f42126p = 1200;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f42127q = 420;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f42128r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f42129s = 0;

    class a implements Observer<Integer> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            f0.j();
            if (num != null && num.intValue() == 0) {
                KasaLedScheduleActivity.this.finish();
            } else if (num != null && num.intValue() == -1012) {
                n0.f();
            } else {
                KasaLedScheduleActivity kasaLedScheduleActivity = KasaLedScheduleActivity.this;
                f0.C(kasaLedScheduleActivity, kasaLedScheduleActivity.getString(R.string.common_operation_failed));
            }
        }
    }

    private LedInfoBean nh() {
        LedInfoBean ledInfoBean = new LedInfoBean();
        ledInfoBean.setLedRule("night_mode");
        LedNightModeBean ledNightModeBean = new LedNightModeBean();
        if (this.f42121f.b()) {
            ledNightModeBean.setNightModeType("sunrise_sunset");
            ledNightModeBean.setSunriseOffset(Integer.valueOf(this.f42129s));
            ledNightModeBean.setSunsetOffset(Integer.valueOf(this.f42128r));
        } else {
            ledNightModeBean.setNightModeType("custom");
            ledNightModeBean.setStartTime(Integer.valueOf(this.f42131w.q(this.f42126p)));
            ledNightModeBean.setEndTime(Integer.valueOf(this.f42131w.q(this.f42127q)));
        }
        ledInfoBean.setNightMode(ledNightModeBean);
        return ledInfoBean;
    }

    private boolean oh() {
        LedNightModeBean ledNightModeBean = this.f42132x;
        if (ledNightModeBean == null) {
            return true;
        }
        return TextUtils.equals(ledNightModeBean.getNightModeType(), "sunrise_sunset") ? (!this.f42122g.b() && this.f42132x.getSunsetOffset() == this.f42128r && this.f42132x.getSunriseOffset() == this.f42129s) ? false : true : !TextUtils.equals(this.f42132x.getNightModeType(), "custom") || this.f42121f.b() || this.f42132x.getStartTime() == null || this.f42132x.getEndTime() == null || this.f42131w.r(this.f42132x.getStartTime().intValue()) != this.f42126p || this.f42131w.r(this.f42132x.getEndTime().intValue()) != this.f42127q;
    }

    public static void ph(Activity activity, String str, LedNightModeBean ledNightModeBean) {
        Intent intent = new Intent(activity, (Class<?>) KasaLedScheduleActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("night_mode_info", ledNightModeBean);
        activity.startActivity(intent);
    }

    private void qh(boolean z11) {
        if (z11) {
            this.f42121f.setChecked(true);
            this.f42122g.setChecked(false);
            this.f42120e.setVisibility(8);
        } else {
            this.f42121f.setChecked(false);
            this.f42122g.setChecked(true);
            this.f42120e.setVisibility(0);
        }
        sh();
    }

    private void rh() {
        this.f42131w.u().observe(this, new a());
    }

    private void sh() {
        View view = this.f42119d;
        if (view != null) {
            view.setEnabled(oh());
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity
    public void hh() {
        if (kh(this.f42130v)) {
            qh(true);
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 101 && intent != null) {
            this.f42128r = intent.getIntExtra("tag_sunset_offset", 0);
            int intExtra = intent.getIntExtra("tag_sunrise_offset", 0);
            this.f42129s = intExtra;
            this.f42121f.setOffset(getString((this.f42128r == 0 && intExtra == 0) ? R.string.no_offset : R.string.offset));
            sh();
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.item_custom /* 2131364701 */:
                qh(false);
                break;
            case R.id.item_sunrise_sunset /* 2131364871 */:
                fh(this.f42130v);
                break;
            case R.id.text_nav_action /* 2131368584 */:
                this.f42131w.A(nh());
                f0.w(this);
                break;
            case R.id.tv_end_time /* 2131369268 */:
            case R.id.tv_next_day /* 2131369584 */:
                x.a(getSupportFragmentManager(), this.f42127q, true, true, this.f42126p, this, this.f42118c);
                break;
            case R.id.tv_start_time /* 2131370014 */:
                x.a(getSupportFragmentManager(), this.f42126p, true, false, this.f42127q, this, this.f42117b);
                break;
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_kasa_led_schedule);
        this.f42130v = getIntent().getStringExtra("device_id_md5");
        this.f42131w = (LedStatusViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f42130v)).get(LedStatusViewModel.class);
        this.f42132x = (LedNightModeBean) getIntent().getSerializableExtra("night_mode_info");
        ItemSunriseSunsetSetting itemSunriseSunsetSetting = (ItemSunriseSunsetSetting) findViewById(R.id.item_sunrise_sunset);
        this.f42121f = itemSunriseSunsetSetting;
        itemSunriseSunsetSetting.getOffsetSettingImageView().setImageResource(R.drawable.ic_settings_gray);
        this.f42122g = (ItemSunriseSunsetSetting) findViewById(R.id.item_custom);
        this.f42120e = findViewById(R.id.ll_item_custom_child);
        this.f42123i = (TextView) findViewById(R.id.tv_start_time);
        this.f42124k = (TextView) findViewById(R.id.tv_end_time);
        this.f42125o = (TextView) findViewById(R.id.tv_next_day);
        this.f42121f.setOnClickListener(this);
        this.f42122g.setOnClickListener(this);
        this.f42121f.setOnOffsetSettingClickListener(this);
        this.f42123i.setOnClickListener(this);
        this.f42124k.setOnClickListener(this);
        this.f42125o.setOnClickListener(this);
        View viewFindViewById = findViewById(R.id.text_nav_action);
        this.f42119d = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
            this.f42119d.setEnabled(this.f42132x == null);
        }
        LedNightModeBean ledNightModeBean = this.f42132x;
        if (ledNightModeBean != null) {
            if (TextUtils.equals("custom", ledNightModeBean.getNightModeType())) {
                this.f42126p = this.f42132x.getStartTime() == null ? 1200 : this.f42131w.r(this.f42132x.getStartTime().intValue());
                this.f42127q = this.f42132x.getEndTime() == null ? 420 : this.f42131w.r(this.f42132x.getEndTime().intValue());
                qh(false);
            } else {
                this.f42129s = this.f42132x.getSunriseOffset();
                this.f42128r = this.f42132x.getSunsetOffset();
                qh(true);
            }
        }
        if (!kh(this.f42130v)) {
            qh(false);
        }
        this.f42121f.setOffset(getString((this.f42128r == 0 && this.f42129s == 0) ? R.string.no_offset : R.string.offset));
        this.f42123i.setText(y.a(this, this.f42126p));
        this.f42124k.setText(y.a(this, this.f42127q));
        this.f42125o.setVisibility(this.f42126p <= this.f42127q ? 4 : 0);
        if (!so.a.l(this.f42130v)) {
            findViewById(R.id.item_sunrise_sunset).setVisibility(8);
        }
        rh();
    }

    @Override // com.tplink.iot.widget.ItemSunriseSunsetSetting.b
    public void onOffsetSettingClick(View view) {
        if (view.getId() == R.id.item_sunrise_sunset) {
            KasaLedOffsetSettingActivity.eh(this, this.f42128r, this.f42129s);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f42123i.setText(y.a(this, this.f42126p));
        this.f42124k.setText(y.a(this, this.f42127q));
    }

    @Override // com.tplink.libbaseui.base.widget.TimeScrollPickerDialog.a
    public void x7(TimeScrollPickerDialog timeScrollPickerDialog, int i11) {
        if (this.f42117b.equals(timeScrollPickerDialog.getTag())) {
            this.f42126p = i11;
            this.f42123i.setText(y.a(this, i11));
        } else if (this.f42118c.equals(timeScrollPickerDialog.getTag())) {
            this.f42127q = i11;
            this.f42124k.setText(y.a(this, i11));
        }
        this.f42125o.setVisibility(this.f42126p > this.f42127q ? 0 : 4);
        sh();
    }
}
