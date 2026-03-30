package com.tplink.iot.kasadevices.tapoplug.view.ledcontrol;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.util.z;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.base.BaseLocationActivity;
import com.tplink.iot.databinding.ActivityLedScheduleKasaUiBinding;
import com.tplink.iot.viewmodel.iotplug.LedStatusViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedNightModeBean;

/* JADX INFO: loaded from: classes4.dex */
public class TapoLedScheduleKasaUiActivity extends BaseLocationActivity implements View.OnClickListener, TPRadioButton.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActivityLedScheduleKasaUiBinding f45058b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MenuItem f45063g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f45064i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f45065k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f45066o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LedStatusViewModel f45067p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private LedNightModeBean f45068q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private LedInfoBean f45069r;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45059c = 1200;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45060d = 420;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f45061e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f45062f = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f45070s = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f45071v = false;

    class a implements Observer<LedInfoBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(LedInfoBean ledInfoBean) {
            TapoLedScheduleKasaUiActivity.this.vh(ledInfoBean);
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            f0.j();
            if (num != null && num.intValue() == 0) {
                TapoLedScheduleKasaUiActivity.this.finish();
            } else if (num != null && num.intValue() == -1012) {
                n0.f();
            } else {
                TapoLedScheduleKasaUiActivity tapoLedScheduleKasaUiActivity = TapoLedScheduleKasaUiActivity.this;
                f0.C(tapoLedScheduleKasaUiActivity, tapoLedScheduleKasaUiActivity.getString(R.string.common_operation_failed));
            }
        }
    }

    private void initData() {
        this.f45066o = getIntent().getStringExtra("device_id_md5");
        this.f45067p = (LedStatusViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f45066o)).get(LedStatusViewModel.class);
        this.f45068q = (LedNightModeBean) getIntent().getSerializableExtra("night_mode_info");
        this.f45070s = this.f45067p.v();
    }

    private void initDataBinding() {
        ActivityLedScheduleKasaUiBinding activityLedScheduleKasaUiBinding = (ActivityLedScheduleKasaUiBinding) DataBindingUtil.setContentView(this, R.layout.activity_led_schedule_kasa_ui);
        this.f45058b = activityLedScheduleKasaUiBinding;
        activityLedScheduleKasaUiBinding.setLifecycleOwner(this);
    }

    private void initView() {
        setToolbarTitle(R.string.off_time);
        this.f45058b.f28001p.setOnClickListener(this);
        this.f45058b.f27999k.setOnClickListener(this);
        this.f45058b.f27991a.setOnCheckedChangeListener(this);
        this.f45058b.f27992b.setOnCheckedChangeListener(this);
        this.f45058b.f27998i.setOnCheckedChangeListener(this);
        LedNightModeBean ledNightModeBean = this.f45068q;
        if (ledNightModeBean != null) {
            if (TextUtils.equals("custom", ledNightModeBean.getNightModeType())) {
                this.f45065k = "custom";
                this.f45059c = this.f45068q.getStartTime() == null ? 1200 : this.f45067p.r(this.f45068q.getStartTime().intValue());
                this.f45060d = this.f45068q.getEndTime() == null ? 400 : this.f45067p.r(this.f45068q.getEndTime().intValue());
                sh(false);
            } else {
                this.f45065k = "sunrise_sunset";
                this.f45062f = this.f45068q.getSunriseOffset();
                this.f45061e = this.f45068q.getSunsetOffset();
                sh(true);
            }
        }
        if (kh(this.f45066o)) {
            return;
        }
        sh(false);
    }

    private void oh() {
        if (rh(this.f45068q)) {
            if (!"sunrise_sunset".equals(this.f45068q.getNightModeType())) {
                return;
            }
            if (this.f45067p.v() && this.f45067p.y()) {
                return;
            }
        }
        this.f45068q = new LedNightModeBean();
        if (this.f45070s && this.f45067p.y()) {
            this.f45068q.setNightModeType("sunrise_sunset");
            this.f45068q.setSunsetOffset(0);
            this.f45068q.setSunriseOffset(0);
        } else {
            this.f45068q.setNightModeType("custom");
            this.f45068q.setStartTime(Integer.valueOf(this.f45067p.q(1200)));
            this.f45068q.setEndTime(Integer.valueOf(this.f45067p.q(420)));
        }
    }

    private LedInfoBean ph() {
        LedInfoBean ledInfoBean = new LedInfoBean();
        ledInfoBean.setLedRule(this.f45064i);
        LedNightModeBean ledNightModeBean = new LedNightModeBean();
        if (TextUtils.equals(this.f45064i, "night_mode")) {
            if (TextUtils.equals(this.f45065k, "custom")) {
                ledNightModeBean.setNightModeType("custom");
                ledNightModeBean.setStartTime(Integer.valueOf(this.f45067p.q(this.f45059c)));
                ledNightModeBean.setEndTime(Integer.valueOf(this.f45067p.q(this.f45060d)));
            } else {
                ledNightModeBean.setNightModeType("sunrise_sunset");
                ledNightModeBean.setSunriseOffset(Integer.valueOf(this.f45062f));
                ledNightModeBean.setSunsetOffset(Integer.valueOf(this.f45061e));
            }
            ledInfoBean.setNightMode(ledNightModeBean);
        }
        return ledInfoBean;
    }

    private boolean qh() {
        if (this.f45068q != null && TextUtils.equals(this.f45064i, this.f45069r.getLedRule()) && TextUtils.equals(this.f45065k, this.f45068q.getNightModeType())) {
            return TextUtils.equals(this.f45068q.getNightModeType(), "sunrise_sunset") ? (this.f45058b.f27996f.getCheckedRadioButtonId() != R.id.custom_rb && this.f45068q.getSunsetOffset() == this.f45061e && this.f45068q.getSunriseOffset() == this.f45062f) ? false : true : !TextUtils.equals(this.f45068q.getNightModeType(), "custom") || this.f45058b.f27996f.getCheckedRadioButtonId() == R.id.sunset_sunrise_rb || this.f45068q.getStartTime() == null || this.f45068q.getEndTime() == null || this.f45067p.r(this.f45068q.getStartTime().intValue()) != this.f45059c || this.f45067p.r(this.f45068q.getEndTime().intValue()) != this.f45060d;
        }
        return true;
    }

    private boolean rh(LedNightModeBean ledNightModeBean) {
        return ledNightModeBean != null && ("custom".equals(ledNightModeBean.getNightModeType()) || "sunrise_sunset".equals(ledNightModeBean.getNightModeType()));
    }

    private void sh(boolean z11) {
        this.f45058b.f27997g.setVisibility(0);
        this.f45058b.f28004s.setVisibility(z11 ? 4 : 0);
        this.f45058b.f28000o.setVisibility(z11 ? 0 : 4);
        this.f45058b.f27994d.setVisibility(z11 ? 0 : 8);
        if (!z11) {
            this.f45058b.f28001p.setText(y.a(this, this.f45059c));
            this.f45058b.f27999k.setText(y.a(this, this.f45060d));
            this.f45058b.f27993c.setVisibility(this.f45059c > this.f45060d ? 0 : 8);
            this.f45058b.f28004s.setText(String.format(getString(R.string.led_off_time_interval_desc), y.a(this, this.f45059c), y.a(this, this.f45060d)));
            return;
        }
        this.f45058b.f28001p.setText(getString(R.string.sunset));
        this.f45058b.f27999k.setText(getString(R.string.sunrise));
        TextView textView = this.f45058b.f28003r;
        int i11 = this.f45061e;
        textView.setText(i11 == 0 ? getString(R.string.no_offset) : y.t(this, i11));
        TextView textView2 = this.f45058b.f28002q;
        int i12 = this.f45062f;
        textView2.setText(i12 == 0 ? getString(R.string.no_offset) : y.t(this, i12));
        this.f45058b.f28000o.setText((this.f45061e == 0 && this.f45062f == 0) ? getString(R.string.no_offset) : getString(R.string.offset));
        z.Companion companion = z.INSTANCE;
        this.f45058b.f27993c.setVisibility(companion.g(this.f45061e) <= companion.c(this.f45062f) ? 8 : 0);
    }

    private void th() {
        this.f45067p.s().observe(this, new a());
        this.f45067p.u().observe(this, new b());
    }

    private void uh() {
        this.f45058b.f27997g.setVisibility(8);
        this.f45058b.f28004s.setVisibility(4);
        this.f45058b.f28000o.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh(LedInfoBean ledInfoBean) {
        if (ledInfoBean != null) {
            this.f45069r = ledInfoBean;
            if (TextUtils.equals(ledInfoBean.getLedRule(), "never")) {
                uh();
                this.f45064i = "never";
                this.f45058b.f27996f.check(R.id.always_rb);
                return;
            }
            this.f45064i = "night_mode";
            if (ledInfoBean.getNightMode() == null || TextUtils.isEmpty(ledInfoBean.getNightMode().getNightModeType())) {
                return;
            }
            this.f45068q = ledInfoBean.getNightMode();
            oh();
            if (TextUtils.equals("custom", this.f45068q.getNightModeType())) {
                this.f45065k = "custom";
                this.f45058b.f27996f.check(R.id.custom_rb);
                this.f45059c = this.f45068q.getStartTime() == null ? 1200 : this.f45067p.r(this.f45068q.getStartTime().intValue());
                this.f45060d = this.f45068q.getEndTime() == null ? 420 : this.f45067p.r(this.f45068q.getEndTime().intValue());
                sh(false);
                return;
            }
            this.f45065k = "sunrise_sunset";
            this.f45058b.f27996f.check(R.id.sunset_sunrise_rb);
            this.f45062f = this.f45068q.getSunriseOffset();
            this.f45061e = this.f45068q.getSunsetOffset();
            sh(true);
        }
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z12) {
            int id2 = compoundButton.getId();
            if (id2 == R.id.always_rb) {
                uh();
                this.f45064i = "never";
            } else if (id2 == R.id.custom_rb) {
                sh(false);
                this.f45064i = "night_mode";
                this.f45065k = "custom";
            } else if (id2 == R.id.sunset_sunrise_rb) {
                fh(this.f45066o);
                this.f45064i = "night_mode";
                this.f45065k = "sunrise_sunset";
            }
        }
        MenuItem menuItem = this.f45063g;
        if (menuItem != null) {
            menuItem.setEnabled(qh());
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity
    public void hh() {
        if (kh(this.f45066o)) {
            sh(true);
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 == 101 && intent != null) {
            String stringExtra = intent.getStringExtra("tag_night_mode");
            this.f45065k = stringExtra;
            if (TextUtils.equals(stringExtra, "custom")) {
                this.f45059c = intent.getIntExtra("tag_start_time", 1200);
                this.f45060d = intent.getIntExtra("tag_end_time", 420);
                sh(false);
            } else if (TextUtils.equals(this.f45065k, "sunrise_sunset")) {
                this.f45061e = intent.getIntExtra("tag_start_time", 0);
                this.f45062f = intent.getIntExtra("tag_end_time", 0);
                sh(true);
            }
            MenuItem menuItem = this.f45063g;
            if (menuItem != null) {
                menuItem.setEnabled(qh());
            }
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.tv_end_time) {
            this.f45071v = false;
            if (TextUtils.equals(this.f45065k, "custom")) {
                TapoLedOffsetTimePickerActivity.ih(this, this.f45071v, this.f45065k, this.f45059c, this.f45060d);
                return;
            } else {
                if (TextUtils.equals(this.f45065k, "sunrise_sunset")) {
                    TapoLedOffsetTimePickerActivity.ih(this, this.f45071v, this.f45065k, this.f45061e, this.f45062f);
                    return;
                }
                return;
            }
        }
        if (id2 != R.id.tv_start_time) {
            return;
        }
        this.f45071v = true;
        if (TextUtils.equals(this.f45065k, "custom")) {
            TapoLedOffsetTimePickerActivity.ih(this, this.f45071v, this.f45065k, this.f45059c, this.f45060d);
        } else if (TextUtils.equals(this.f45065k, "sunrise_sunset")) {
            TapoLedOffsetTimePickerActivity.ih(this, this.f45071v, this.f45065k, this.f45061e, this.f45062f);
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        initDataBinding();
        initData();
        initView();
        th();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        this.f45063g = menuItemFindItem;
        menuItemFindItem.setEnabled(this.f45068q == null);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            this.f45067p.A(ph());
            f0.w(this);
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
