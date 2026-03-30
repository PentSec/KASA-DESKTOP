package com.tplink.iot.view.iotplug.settings.led;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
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

/* JADX INFO: loaded from: classes5.dex */
public class LedScheduleActivity extends BaseLocationActivity implements View.OnClickListener, TimeScrollPickerDialog.a, ItemSunriseSunsetSetting.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MenuItem f51667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f51668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ItemSunriseSunsetSetting f51669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ItemSunriseSunsetSetting f51670g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f51671i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f51672k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f51673o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f51678v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private LedStatusViewModel f51679w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private LedNightModeBean f51680x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f51665b = "tag_start_time";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f51666c = "tag_end_time";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f51674p = 1200;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f51675q = 420;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f51676r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f51677s = 0;

    class a implements Observer<Integer> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            f0.j();
            if (num != null && num.intValue() == 0) {
                LedScheduleActivity.this.finish();
            } else if (num != null && num.intValue() == -1012) {
                n0.f();
            } else {
                LedScheduleActivity ledScheduleActivity = LedScheduleActivity.this;
                f0.C(ledScheduleActivity, ledScheduleActivity.getString(R.string.common_operation_failed));
            }
        }
    }

    private LedInfoBean nh() {
        LedInfoBean ledInfoBean = new LedInfoBean();
        ledInfoBean.setLedRule("night_mode");
        LedNightModeBean ledNightModeBean = new LedNightModeBean();
        if (this.f51669f.b()) {
            ledNightModeBean.setNightModeType("sunrise_sunset");
            ledNightModeBean.setSunriseOffset(Integer.valueOf(this.f51677s));
            ledNightModeBean.setSunsetOffset(Integer.valueOf(this.f51676r));
        } else {
            ledNightModeBean.setNightModeType("custom");
            ledNightModeBean.setStartTime(Integer.valueOf(this.f51679w.q(this.f51674p)));
            ledNightModeBean.setEndTime(Integer.valueOf(this.f51679w.q(this.f51675q)));
        }
        ledInfoBean.setNightMode(ledNightModeBean);
        return ledInfoBean;
    }

    private boolean oh() {
        LedNightModeBean ledNightModeBean = this.f51680x;
        if (ledNightModeBean == null) {
            return true;
        }
        return TextUtils.equals(ledNightModeBean.getNightModeType(), "sunrise_sunset") ? (!this.f51670g.b() && this.f51680x.getSunsetOffset() == this.f51676r && this.f51680x.getSunriseOffset() == this.f51677s) ? false : true : !TextUtils.equals(this.f51680x.getNightModeType(), "custom") || this.f51669f.b() || this.f51680x.getStartTime() == null || this.f51680x.getEndTime() == null || this.f51679w.r(this.f51680x.getStartTime().intValue()) != this.f51674p || this.f51679w.r(this.f51680x.getEndTime().intValue()) != this.f51675q;
    }

    public static void ph(Activity activity, String str, LedNightModeBean ledNightModeBean) {
        Intent intent = new Intent(activity, (Class<?>) LedScheduleActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("night_mode_info", ledNightModeBean);
        activity.startActivity(intent);
    }

    private void qh(boolean z11) {
        if (z11) {
            this.f51669f.setChecked(true);
            this.f51670g.setChecked(false);
            this.f51668e.setVisibility(8);
        } else {
            this.f51669f.setChecked(false);
            this.f51670g.setChecked(true);
            this.f51668e.setVisibility(0);
        }
        MenuItem menuItem = this.f51667d;
        if (menuItem != null) {
            menuItem.setEnabled(oh());
        }
    }

    private void rh() {
        this.f51679w.u().observe(this, new a());
    }

    @Override // com.tplink.iot.base.BaseLocationActivity
    public void hh() {
        if (kh(this.f51678v)) {
            qh(true);
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 101 && intent != null) {
            this.f51676r = intent.getIntExtra("tag_sunset_offset", 0);
            int intExtra = intent.getIntExtra("tag_sunrise_offset", 0);
            this.f51677s = intExtra;
            this.f51669f.setOffset(getString((this.f51676r == 0 && intExtra == 0) ? R.string.no_offset : R.string.offset));
            this.f51667d.setEnabled(oh());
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
                fh(this.f51678v);
                break;
            case R.id.tv_end_time /* 2131369268 */:
            case R.id.tv_next_day /* 2131369584 */:
                x.a(getSupportFragmentManager(), this.f51675q, true, true, this.f51674p, this, this.f51666c);
                break;
            case R.id.tv_start_time /* 2131370014 */:
                x.a(getSupportFragmentManager(), this.f51674p, true, false, this.f51675q, this, this.f51665b);
                break;
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_led_schedule);
        this.f51678v = getIntent().getStringExtra("device_id_md5");
        this.f51679w = (LedStatusViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f51678v)).get(LedStatusViewModel.class);
        this.f51680x = (LedNightModeBean) getIntent().getSerializableExtra("night_mode_info");
        setToolbarTitle(getString(R.string.led_off_time));
        this.f51669f = (ItemSunriseSunsetSetting) findViewById(R.id.item_sunrise_sunset);
        this.f51670g = (ItemSunriseSunsetSetting) findViewById(R.id.item_custom);
        this.f51668e = findViewById(R.id.ll_item_custom_child);
        this.f51671i = (TextView) findViewById(R.id.tv_start_time);
        this.f51672k = (TextView) findViewById(R.id.tv_end_time);
        this.f51673o = (TextView) findViewById(R.id.tv_next_day);
        this.f51669f.setOnClickListener(this);
        this.f51670g.setOnClickListener(this);
        this.f51669f.setOnOffsetSettingClickListener(this);
        this.f51671i.setOnClickListener(this);
        this.f51672k.setOnClickListener(this);
        this.f51673o.setOnClickListener(this);
        LedNightModeBean ledNightModeBean = this.f51680x;
        if (ledNightModeBean != null) {
            if (TextUtils.equals("custom", ledNightModeBean.getNightModeType())) {
                this.f51674p = this.f51680x.getStartTime() == null ? 1200 : this.f51679w.r(this.f51680x.getStartTime().intValue());
                this.f51675q = this.f51680x.getEndTime() == null ? 420 : this.f51679w.r(this.f51680x.getEndTime().intValue());
                qh(false);
            } else {
                this.f51677s = this.f51680x.getSunriseOffset();
                this.f51676r = this.f51680x.getSunsetOffset();
                qh(true);
            }
        }
        if (!kh(this.f51678v)) {
            qh(false);
        }
        this.f51669f.setOffset(getString((this.f51676r == 0 && this.f51677s == 0) ? R.string.no_offset : R.string.offset));
        this.f51671i.setText(y.a(this, this.f51674p));
        this.f51672k.setText(y.a(this, this.f51675q));
        this.f51673o.setVisibility(this.f51674p <= this.f51675q ? 4 : 0);
        if (!so.a.l(this.f51678v)) {
            findViewById(R.id.item_sunrise_sunset).setVisibility(8);
        }
        rh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        this.f51667d = menuItemFindItem;
        menuItemFindItem.setEnabled(this.f51680x == null);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.iot.widget.ItemSunriseSunsetSetting.b
    public void onOffsetSettingClick(View view) {
        if (view.getId() == R.id.item_sunrise_sunset) {
            LedOffsetSettingActivity.eh(this, this.f51676r, this.f51677s);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            this.f51679w.A(nh());
            f0.w(this);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f51671i.setText(y.a(this, this.f51674p));
        this.f51672k.setText(y.a(this, this.f51675q));
    }

    @Override // com.tplink.libbaseui.base.widget.TimeScrollPickerDialog.a
    public void x7(TimeScrollPickerDialog timeScrollPickerDialog, int i11) {
        if (this.f51665b.equals(timeScrollPickerDialog.getTag())) {
            this.f51674p = i11;
            this.f51671i.setText(y.a(this, i11));
        } else if (this.f51666c.equals(timeScrollPickerDialog.getTag())) {
            this.f51675q = i11;
            this.f51672k.setText(y.a(this, i11));
        }
        this.f51673o.setVisibility(this.f51674p > this.f51675q ? 0 : 4);
        this.f51667d.setEnabled(oh());
    }
}
