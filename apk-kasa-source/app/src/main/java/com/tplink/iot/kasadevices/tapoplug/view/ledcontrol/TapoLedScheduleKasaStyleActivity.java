package com.tplink.iot.kasadevices.tapoplug.view.ledcontrol;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.util.z;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.base.BaseLocationActivity;
import com.tplink.iot.viewmodel.iotplug.LedStatusViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.InnerTimeOffsetPicker;
import com.tplink.libbaseui.base.widget.InnerTimePicker;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedNightModeBean;

/* JADX INFO: loaded from: classes4.dex */
public class TapoLedScheduleKasaStyleActivity extends BaseLocationActivity implements View.OnClickListener, TPRadioButton.a {
    private InnerTimePicker A;
    private InnerTimeOffsetPicker B;
    private FrameLayout H;
    private String Q;
    private String W;
    private String X;
    private LedStatusViewModel Y;
    private LedNightModeBean Z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MenuItem f45031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RadioGroup f45033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPRadioButton f45034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPRadioButton f45035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPRadioButton f45036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f45037g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f45038i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f45040k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f45041o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f45042p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private LedInfoBean f45043p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f45045q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f45046r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f45047s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f45048v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f45050w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f45051x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f45052y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f45053z;
    private int I = 1200;
    private int L = 420;
    private int M = 0;
    private int P = 0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f45032b1 = true;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f45039i1 = false;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private InnerTimePicker.a f45044p1 = new c();

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private InnerTimeOffsetPicker.a f45049v1 = new d();

    class a implements Observer<LedInfoBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(LedInfoBean ledInfoBean) {
            TapoLedScheduleKasaStyleActivity.this.Vh(ledInfoBean);
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            f0.j();
            if (num != null && num.intValue() == 0) {
                TapoLedScheduleKasaStyleActivity.this.finish();
            } else if (num != null && num.intValue() == -1012) {
                n0.f();
            } else {
                TapoLedScheduleKasaStyleActivity tapoLedScheduleKasaStyleActivity = TapoLedScheduleKasaStyleActivity.this;
                f0.C(tapoLedScheduleKasaStyleActivity, tapoLedScheduleKasaStyleActivity.getString(R.string.common_operation_failed));
            }
        }
    }

    class d implements InnerTimeOffsetPicker.a {
        d() {
        }

        @Override // com.tplink.libbaseui.base.widget.InnerTimeOffsetPicker.a
        public void a() {
            TapoLedScheduleKasaStyleActivity tapoLedScheduleKasaStyleActivity;
            int timeOffset = TapoLedScheduleKasaStyleActivity.this.B.getTimeOffset();
            boolean z11 = TapoLedScheduleKasaStyleActivity.this.f45032b1;
            int i11 = R.string.no_offset;
            if (z11) {
                TapoLedScheduleKasaStyleActivity.this.M = timeOffset;
                TapoLedScheduleKasaStyleActivity.this.f45047s.setText(TapoLedScheduleKasaStyleActivity.this.M == 0 ? TapoLedScheduleKasaStyleActivity.this.getString(R.string.no_offset) : y.t(TapoLedScheduleKasaStyleActivity.this.getApplicationContext(), TapoLedScheduleKasaStyleActivity.this.M));
            } else {
                TapoLedScheduleKasaStyleActivity.this.P = timeOffset;
                TapoLedScheduleKasaStyleActivity.this.f45050w.setText(TapoLedScheduleKasaStyleActivity.this.P == 0 ? TapoLedScheduleKasaStyleActivity.this.getString(R.string.no_offset) : y.t(TapoLedScheduleKasaStyleActivity.this.getApplicationContext(), TapoLedScheduleKasaStyleActivity.this.P));
            }
            TextView textView = TapoLedScheduleKasaStyleActivity.this.f45037g;
            if (TapoLedScheduleKasaStyleActivity.this.M == 0 && TapoLedScheduleKasaStyleActivity.this.P == 0) {
                tapoLedScheduleKasaStyleActivity = TapoLedScheduleKasaStyleActivity.this;
            } else {
                tapoLedScheduleKasaStyleActivity = TapoLedScheduleKasaStyleActivity.this;
                i11 = R.string.offset;
            }
            textView.setText(tapoLedScheduleKasaStyleActivity.getString(i11));
            LedStatusViewModel ledStatusViewModel = TapoLedScheduleKasaStyleActivity.this.Y;
            z.Companion companion = z.INSTANCE;
            TapoLedScheduleKasaStyleActivity.this.f45051x.setVisibility(ledStatusViewModel.r(companion.g(TapoLedScheduleKasaStyleActivity.this.M)) > TapoLedScheduleKasaStyleActivity.this.Y.r(companion.c(TapoLedScheduleKasaStyleActivity.this.P)) ? 0 : 4);
            if (TapoLedScheduleKasaStyleActivity.this.f45031b != null) {
                TapoLedScheduleKasaStyleActivity.this.f45031b.setEnabled(TapoLedScheduleKasaStyleActivity.this.Mh());
            }
        }
    }

    private void Ih() {
        if (Nh(this.Z)) {
            if (!"sunrise_sunset".equals(this.Z.getNightModeType())) {
                return;
            }
            if (this.Y.v() && this.Y.y()) {
                return;
            }
        }
        this.Z = new LedNightModeBean();
        if (this.f45039i1 && this.Y.y()) {
            this.Z.setNightModeType("sunrise_sunset");
            this.Z.setSunsetOffset(0);
            this.Z.setSunriseOffset(0);
        } else {
            this.Z.setNightModeType("custom");
            this.Z.setStartTime(Integer.valueOf(this.Y.q(1200)));
            this.Z.setEndTime(Integer.valueOf(this.Y.q(420)));
        }
    }

    private LedInfoBean Jh() {
        LedInfoBean ledInfoBean = new LedInfoBean();
        ledInfoBean.setLedRule(this.Q);
        LedNightModeBean ledNightModeBean = new LedNightModeBean();
        if (TextUtils.equals(this.Q, "night_mode")) {
            if (TextUtils.equals(this.W, "custom")) {
                ledNightModeBean.setNightModeType("custom");
                ledNightModeBean.setStartTime(Integer.valueOf(this.Y.q(this.I)));
                ledNightModeBean.setEndTime(Integer.valueOf(this.Y.q(this.L)));
            } else {
                ledNightModeBean.setNightModeType("sunrise_sunset");
                ledNightModeBean.setSunriseOffset(Integer.valueOf(this.P));
                ledNightModeBean.setSunsetOffset(Integer.valueOf(this.M));
            }
            ledInfoBean.setNightMode(ledNightModeBean);
        }
        return ledInfoBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Kh(String str, String str2, boolean z11) {
        StringBuilder sb2;
        if (z11) {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("-");
            sb2.append(str2);
            sb2.append(" (");
            sb2.append(getString(R.string.next_day));
            sb2.append(")");
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("-");
            sb2.append(str2);
        }
        return sb2.toString();
    }

    private void Lh() {
        this.f45033c = (RadioGroup) findViewById(R.id.rg_led_rule);
        this.f45034d = (TPRadioButton) findViewById(R.id.always_rb);
        this.f45036f = (TPRadioButton) findViewById(R.id.custom_rb);
        this.f45035e = (TPRadioButton) findViewById(R.id.sunset_sunrise_rb);
        this.f45034d.setOnCheckedChangeListener(this);
        this.f45036f.setOnCheckedChangeListener(this);
        this.f45035e.setOnCheckedChangeListener(this);
        this.f45037g = (TextView) findViewById(R.id.tv_offset);
        TextView textView = (TextView) findViewById(R.id.tv_time_period);
        this.f45038i = textView;
        textView.setText(Kh(y.a(this, this.I), y.a(this, this.L), this.I > this.L));
        this.f45040k = (TextView) findViewById(R.id.tv_offset_set);
        this.f45045q = findViewById(R.id.offset_divider);
        this.f45041o = findViewById(R.id.ll_item_custom_child);
        this.f45042p = findViewById(R.id.cl_sunset_sunrise);
        this.f45046r = (TextView) findViewById(R.id.tv_sunset);
        this.f45048v = (TextView) findViewById(R.id.tv_sunrise);
        this.f45047s = (TextView) findViewById(R.id.tv_start_time);
        this.f45050w = (TextView) findViewById(R.id.tv_end_time);
        this.f45052y = findViewById(R.id.tv_click_start);
        this.f45053z = findViewById(R.id.tv_click_end);
        this.f45047s.setOnClickListener(this);
        this.f45050w.setOnClickListener(this);
        this.f45052y.setOnClickListener(this);
        this.f45053z.setOnClickListener(this);
        this.f45051x = (TextView) findViewById(R.id.tv_next_day);
        InnerTimePicker innerTimePicker = (InnerTimePicker) findViewById(R.id.time_picker);
        this.A = innerTimePicker;
        innerTimePicker.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        InnerTimeOffsetPicker innerTimeOffsetPicker = (InnerTimeOffsetPicker) findViewById(R.id.time_offset_picker);
        this.B = innerTimeOffsetPicker;
        innerTimeOffsetPicker.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.fl_time_picker);
        this.H = frameLayout;
        frameLayout.setVisibility(8);
        LedNightModeBean ledNightModeBean = this.Z;
        if (ledNightModeBean != null) {
            if (TextUtils.equals("custom", ledNightModeBean.getNightModeType())) {
                this.W = "custom";
                this.I = this.Z.getStartTime() == null ? 1200 : this.Y.r(this.Z.getStartTime().intValue());
                this.L = this.Z.getEndTime() == null ? 420 : this.Y.r(this.Z.getEndTime().intValue());
                Sh(false);
            } else {
                this.W = "sunrise_sunset";
                this.P = this.Z.getSunriseOffset();
                this.M = this.Z.getSunsetOffset();
                Sh(true);
            }
        }
        this.A.setMinuteOfDay(this.I);
        this.A.setOnTimePickerChangeListener(this.f45044p1);
        this.B.setOnTimePickerChangeListener(this.f45049v1);
        this.B.setOffsetTime(this.M, false, -1);
        if (kh(this.X)) {
            return;
        }
        Sh(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Mh() {
        if (this.Z != null && TextUtils.equals(this.Q, this.f45043p0.getLedRule()) && TextUtils.equals(this.W, this.Z.getNightModeType())) {
            return TextUtils.equals(this.Z.getNightModeType(), "sunrise_sunset") ? (this.f45033c.getCheckedRadioButtonId() != R.id.custom_rb && this.Z.getSunsetOffset() == this.M && this.Z.getSunriseOffset() == this.P) ? false : true : !TextUtils.equals(this.Z.getNightModeType(), "custom") || this.f45033c.getCheckedRadioButtonId() == R.id.sunset_sunrise_rb || this.Z.getStartTime() == null || this.Z.getEndTime() == null || this.Y.r(this.Z.getStartTime().intValue()) != this.I || this.Y.r(this.Z.getEndTime().intValue()) != this.L;
        }
        return true;
    }

    private boolean Nh(LedNightModeBean ledNightModeBean) {
        return ledNightModeBean != null && ("custom".equals(ledNightModeBean.getNightModeType()) || "sunrise_sunset".equals(ledNightModeBean.getNightModeType()));
    }

    public static void Oh(Activity activity, String str, LedNightModeBean ledNightModeBean) {
        Intent intent = new Intent(activity, (Class<?>) TapoLedScheduleKasaStyleActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("night_mode_info", ledNightModeBean);
        activity.startActivity(intent);
    }

    private void Ph() {
        if (this.f45032b1) {
            this.A.setMinuteOfDay(this.I);
        } else {
            this.A.setMinuteOfDay(this.L);
        }
    }

    private void Qh() {
        int checkedRadioButtonId = this.f45033c.getCheckedRadioButtonId();
        if (checkedRadioButtonId == R.id.custom_rb) {
            Ph();
        } else {
            if (checkedRadioButtonId != R.id.sunset_sunrise_rb) {
                return;
            }
            Rh();
        }
    }

    private void Rh() {
        if (this.f45032b1) {
            this.B.setOffsetTime(this.M, false, -1);
        } else {
            this.B.setOffsetTime(this.P, false, -1);
        }
    }

    private void Sh(boolean z11) {
        this.f45041o.setVisibility(0);
        this.H.setVisibility(8);
        this.f45047s.setSelected(false);
        this.f45050w.setSelected(false);
        this.f45052y.setSelected(false);
        this.f45053z.setSelected(false);
        if (z11) {
            this.B.setVisibility(0);
            this.A.setVisibility(8);
            this.f45037g.setVisibility(0);
            this.f45037g.setText((this.M == 0 && this.P == 0) ? getString(R.string.no_offset) : getString(R.string.offset));
            this.f45038i.setVisibility(this.Y.w() ? 8 : 4);
            this.f45040k.setVisibility(0);
            this.f45045q.setVisibility(0);
            this.f45042p.setVisibility(0);
            TextView textView = this.f45047s;
            int i11 = this.M;
            textView.setText(i11 == 0 ? getString(R.string.no_offset) : y.t(this, i11));
            TextView textView2 = this.f45050w;
            int i12 = this.P;
            textView2.setText(i12 == 0 ? getString(R.string.no_offset) : y.t(this, i12));
            LedStatusViewModel ledStatusViewModel = this.Y;
            z.Companion companion = z.INSTANCE;
            this.f45051x.setVisibility(ledStatusViewModel.r(companion.g(this.M)) <= this.Y.r(companion.c(this.P)) ? 4 : 0);
        } else {
            this.B.setVisibility(8);
            this.A.setVisibility(0);
            this.f45042p.setVisibility(8);
            this.f45040k.setVisibility(this.Y.w() ? 8 : 4);
            this.f45045q.setVisibility(8);
            this.f45047s.setText(y.a(this, this.I));
            this.f45050w.setText(y.a(this, this.L));
            this.f45051x.setVisibility(this.I > this.L ? 0 : 4);
            this.f45037g.setVisibility(this.Y.w() ? 8 : 4);
            this.f45038i.setVisibility(0);
        }
        MenuItem menuItem = this.f45031b;
        if (menuItem != null) {
            menuItem.setEnabled(Mh());
        }
    }

    private void Th() {
        this.Y.s().observe(this, new a());
        this.Y.u().observe(this, new b());
    }

    private void Uh() {
        this.f45041o.setVisibility(8);
        this.f45040k.setVisibility(8);
        this.f45045q.setVisibility(8);
        this.f45038i.setVisibility(this.Y.w() ? 8 : 4);
        this.f45037g.setVisibility(this.Y.w() ? 8 : 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vh(LedInfoBean ledInfoBean) {
        if (ledInfoBean != null) {
            this.f45043p0 = ledInfoBean;
            if (TextUtils.equals(ledInfoBean.getLedRule(), "never")) {
                Uh();
                this.Q = "never";
                this.f45033c.check(R.id.always_rb);
                return;
            }
            this.Q = "night_mode";
            if (ledInfoBean.getNightMode() == null || TextUtils.isEmpty(ledInfoBean.getNightMode().getNightModeType())) {
                return;
            }
            this.Z = ledInfoBean.getNightMode();
            Ih();
            if (TextUtils.equals("custom", this.Z.getNightModeType())) {
                this.W = "custom";
                this.f45033c.check(R.id.custom_rb);
                Sh(false);
                this.I = this.Z.getStartTime() == null ? 1200 : this.Y.r(this.Z.getStartTime().intValue());
                this.L = this.Z.getEndTime() == null ? 420 : this.Y.r(this.Z.getEndTime().intValue());
                this.f45038i.setText(Kh(y.a(this, this.I), y.a(this, this.L), this.I > this.L));
                this.f45047s.setText(y.a(this, this.I));
                this.f45050w.setText(y.a(this, this.L));
                this.f45051x.setVisibility(this.I <= this.L ? 4 : 0);
                this.A.setMinuteOfDay(this.I);
                return;
            }
            this.W = "sunrise_sunset";
            this.f45033c.check(R.id.sunset_sunrise_rb);
            Sh(true);
            this.P = this.Z.getSunriseOffset();
            int sunsetOffset = this.Z.getSunsetOffset();
            this.M = sunsetOffset;
            this.f45037g.setText((sunsetOffset == 0 && this.P == 0) ? getString(R.string.no_offset) : getString(R.string.offset));
            TextView textView = this.f45047s;
            int i11 = this.M;
            textView.setText(i11 == 0 ? getString(R.string.no_offset) : y.t(this, i11));
            TextView textView2 = this.f45050w;
            int i12 = this.P;
            textView2.setText(i12 == 0 ? getString(R.string.no_offset) : y.t(this, i12));
            this.B.setOffsetTime(this.M, false, -1);
        }
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z12) {
            int id2 = compoundButton.getId();
            if (id2 == R.id.always_rb) {
                Uh();
                this.Q = "never";
            } else if (id2 == R.id.custom_rb) {
                Sh(false);
                this.Q = "night_mode";
                this.W = "custom";
            } else if (id2 == R.id.sunset_sunrise_rb) {
                fh(this.X);
                this.Q = "night_mode";
                this.W = "sunrise_sunset";
            }
        }
        MenuItem menuItem = this.f45031b;
        if (menuItem != null) {
            menuItem.setEnabled(Mh());
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity
    public void hh() {
        if (kh(this.X)) {
            Sh(true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.H.setVisibility(0);
        switch (view.getId()) {
            case R.id.tv_click_end /* 2131369057 */:
            case R.id.tv_end_time /* 2131369268 */:
                this.f45032b1 = false;
                Qh();
                break;
            case R.id.tv_click_start /* 2131369058 */:
            case R.id.tv_start_time /* 2131370014 */:
                this.f45032b1 = true;
                Qh();
                break;
        }
        this.f45047s.setSelected(this.f45032b1);
        this.f45050w.setSelected(!this.f45032b1);
        this.f45052y.setSelected(this.f45032b1);
        this.f45053z.setSelected(true ^ this.f45032b1);
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        StatusBarUtils.m(this, R.color.grey_97);
        this.X = getIntent().getStringExtra("device_id_md5");
        LedStatusViewModel ledStatusViewModel = (LedStatusViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.X)).get(LedStatusViewModel.class);
        this.Y = ledStatusViewModel;
        if (ledStatusViewModel.w()) {
            setContentView(R.layout.activity_led_schedule_old_kasa_style);
        } else {
            setContentView(R.layout.activity_led_schedule_kasa_style);
        }
        this.Z = (LedNightModeBean) getIntent().getSerializableExtra("night_mode_info");
        this.f45039i1 = this.Y.v();
        setToolbarTitle(getString(R.string.off_time));
        Lh();
        Th();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        this.f45031b = menuItemFindItem;
        menuItemFindItem.setEnabled(this.Z == null);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            this.Y.A(Jh());
            f0.w(this);
        }
        return super.onOptionsItemSelected(menuItem);
    }

    class c implements InnerTimePicker.a {
        c() {
        }

        @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
        public void x3() {
            int minutesOfDay = TapoLedScheduleKasaStyleActivity.this.A.getMinutesOfDay();
            if (TapoLedScheduleKasaStyleActivity.this.f45032b1) {
                TapoLedScheduleKasaStyleActivity.this.I = minutesOfDay;
                TapoLedScheduleKasaStyleActivity.this.f45047s.setText(y.a(TapoLedScheduleKasaStyleActivity.this.getApplicationContext(), TapoLedScheduleKasaStyleActivity.this.I));
            } else {
                TapoLedScheduleKasaStyleActivity.this.L = minutesOfDay;
                TapoLedScheduleKasaStyleActivity.this.f45050w.setText(y.a(TapoLedScheduleKasaStyleActivity.this.getApplicationContext(), TapoLedScheduleKasaStyleActivity.this.L));
            }
            TapoLedScheduleKasaStyleActivity.this.f45051x.setVisibility(TapoLedScheduleKasaStyleActivity.this.I > TapoLedScheduleKasaStyleActivity.this.L ? 0 : 4);
            TextView textView = TapoLedScheduleKasaStyleActivity.this.f45038i;
            TapoLedScheduleKasaStyleActivity tapoLedScheduleKasaStyleActivity = TapoLedScheduleKasaStyleActivity.this;
            textView.setText(tapoLedScheduleKasaStyleActivity.Kh(y.a(tapoLedScheduleKasaStyleActivity.getApplicationContext(), TapoLedScheduleKasaStyleActivity.this.I), y.a(TapoLedScheduleKasaStyleActivity.this.getApplicationContext(), TapoLedScheduleKasaStyleActivity.this.L), TapoLedScheduleKasaStyleActivity.this.I > TapoLedScheduleKasaStyleActivity.this.L));
            if (TapoLedScheduleKasaStyleActivity.this.f45031b != null) {
                TapoLedScheduleKasaStyleActivity.this.f45031b.setEnabled(TapoLedScheduleKasaStyleActivity.this.Mh());
            }
        }

        @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
        public void R1() {
        }
    }
}
