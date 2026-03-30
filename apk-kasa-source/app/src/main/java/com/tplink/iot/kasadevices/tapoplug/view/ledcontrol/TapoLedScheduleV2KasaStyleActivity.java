package com.tplink.iot.kasadevices.tapoplug.view.ledcontrol;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.util.z;
import com.tplink.iot.base.BaseLocationActivity;
import com.tplink.iot.viewmodel.iotplug.LedStatusViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.InnerTimeOffsetPicker;
import com.tplink.libbaseui.base.widget.InnerTimePicker;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedNightModeBean;

/* JADX INFO: loaded from: classes4.dex */
public class TapoLedScheduleV2KasaStyleActivity extends BaseLocationActivity implements View.OnClickListener, TPRadioButton.a {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static final String f45074b1 = TapoLedScheduleKasaStyleActivity.class.getSimpleName();
    private FrameLayout A;
    private String M;
    private String P;
    private LedStatusViewModel Q;
    private LedNightModeBean W;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RadioGroup f45075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPRadioButton f45076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPRadioButton f45077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f45078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f45079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f45080g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f45081i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f45082k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f45083o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f45084p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f45086q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f45087r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f45088s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f45089v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f45090w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f45091x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private InnerTimePicker f45092y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private InnerTimeOffsetPicker f45093z;
    private int B = 1200;
    private int H = 420;
    private int I = 0;
    private int L = 0;
    private boolean X = true;
    private boolean Y = false;
    private InnerTimePicker.a Z = new a();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private InnerTimeOffsetPicker.a f45085p0 = new b();

    class b implements InnerTimeOffsetPicker.a {
        b() {
        }

        @Override // com.tplink.libbaseui.base.widget.InnerTimeOffsetPicker.a
        public void a() {
            TapoLedScheduleV2KasaStyleActivity tapoLedScheduleV2KasaStyleActivity;
            int timeOffset = TapoLedScheduleV2KasaStyleActivity.this.f45093z.getTimeOffset();
            boolean z11 = TapoLedScheduleV2KasaStyleActivity.this.X;
            int i11 = R.string.no_offset;
            if (z11) {
                TapoLedScheduleV2KasaStyleActivity.this.I = timeOffset;
                TapoLedScheduleV2KasaStyleActivity.this.f45086q.setText(TapoLedScheduleV2KasaStyleActivity.this.I == 0 ? TapoLedScheduleV2KasaStyleActivity.this.getString(R.string.no_offset) : y.t(TapoLedScheduleV2KasaStyleActivity.this.getApplicationContext(), TapoLedScheduleV2KasaStyleActivity.this.I));
            } else {
                TapoLedScheduleV2KasaStyleActivity.this.L = timeOffset;
                TapoLedScheduleV2KasaStyleActivity.this.f45088s.setText(TapoLedScheduleV2KasaStyleActivity.this.L == 0 ? TapoLedScheduleV2KasaStyleActivity.this.getString(R.string.no_offset) : y.t(TapoLedScheduleV2KasaStyleActivity.this.getApplicationContext(), TapoLedScheduleV2KasaStyleActivity.this.L));
            }
            TextView textView = TapoLedScheduleV2KasaStyleActivity.this.f45078e;
            if (TapoLedScheduleV2KasaStyleActivity.this.I == 0 && TapoLedScheduleV2KasaStyleActivity.this.L == 0) {
                tapoLedScheduleV2KasaStyleActivity = TapoLedScheduleV2KasaStyleActivity.this;
            } else {
                tapoLedScheduleV2KasaStyleActivity = TapoLedScheduleV2KasaStyleActivity.this;
                i11 = R.string.offset;
            }
            textView.setText(tapoLedScheduleV2KasaStyleActivity.getString(i11));
            LedStatusViewModel ledStatusViewModel = TapoLedScheduleV2KasaStyleActivity.this.Q;
            z.Companion companion = z.INSTANCE;
            TapoLedScheduleV2KasaStyleActivity.this.f45089v.setVisibility(ledStatusViewModel.r(companion.g(TapoLedScheduleV2KasaStyleActivity.this.I)) > TapoLedScheduleV2KasaStyleActivity.this.Q.r(companion.c(TapoLedScheduleV2KasaStyleActivity.this.L)) ? 0 : 4);
        }
    }

    private LedNightModeBean Fh() {
        LedNightModeBean ledNightModeBean = new LedNightModeBean();
        if (TextUtils.equals(this.M, "custom")) {
            ledNightModeBean.setNightModeType("custom");
            ledNightModeBean.setStartTime(Integer.valueOf(this.Q.q(this.B)));
            ledNightModeBean.setEndTime(Integer.valueOf(this.Q.q(this.H)));
        } else {
            ledNightModeBean.setNightModeType("sunrise_sunset");
            ledNightModeBean.setSunriseOffset(Integer.valueOf(this.L));
            ledNightModeBean.setSunsetOffset(Integer.valueOf(this.I));
        }
        return ledNightModeBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Gh(String str, String str2, boolean z11) {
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

    public static Intent Hh(Activity activity, String str, LedNightModeBean ledNightModeBean) {
        Intent intent = new Intent(activity, (Class<?>) TapoLedScheduleV2KasaStyleActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("night_mode_info", ledNightModeBean);
        return intent;
    }

    private void Ih() {
        this.f45075b = (RadioGroup) findViewById(R.id.rg_led_rule);
        this.f45077d = (TPRadioButton) findViewById(R.id.custom_rb);
        this.f45076c = (TPRadioButton) findViewById(R.id.sunset_sunrise_rb);
        this.f45077d.setOnCheckedChangeListener(this);
        this.f45076c.setOnCheckedChangeListener(this);
        this.f45078e = (TextView) findViewById(R.id.tv_offset);
        TextView textView = (TextView) findViewById(R.id.tv_time_period);
        this.f45079f = textView;
        textView.setText(Gh(y.a(this, this.B), y.a(this, this.H), this.B > this.H));
        this.f45080g = (TextView) findViewById(R.id.tv_offset_set);
        this.f45083o = findViewById(R.id.offset_divider);
        this.f45081i = findViewById(R.id.ll_item_custom_child);
        this.f45082k = findViewById(R.id.cl_sunset_sunrise);
        this.f45084p = (TextView) findViewById(R.id.tv_sunset);
        this.f45087r = (TextView) findViewById(R.id.tv_sunrise);
        this.f45086q = (TextView) findViewById(R.id.tv_start_time);
        this.f45088s = (TextView) findViewById(R.id.tv_end_time);
        this.f45090w = findViewById(R.id.tv_click_start);
        this.f45091x = findViewById(R.id.tv_click_end);
        this.f45086q.setOnClickListener(this);
        this.f45088s.setOnClickListener(this);
        this.f45090w.setOnClickListener(this);
        this.f45091x.setOnClickListener(this);
        this.f45089v = (TextView) findViewById(R.id.tv_next_day);
        InnerTimePicker innerTimePicker = (InnerTimePicker) findViewById(R.id.time_picker);
        this.f45092y = innerTimePicker;
        innerTimePicker.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        InnerTimeOffsetPicker innerTimeOffsetPicker = (InnerTimeOffsetPicker) findViewById(R.id.time_offset_picker);
        this.f45093z = innerTimeOffsetPicker;
        innerTimeOffsetPicker.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.fl_time_picker);
        this.A = frameLayout;
        frameLayout.setVisibility(8);
        LedNightModeBean ledNightModeBean = this.W;
        if (ledNightModeBean != null) {
            if (TextUtils.equals("custom", ledNightModeBean.getNightModeType())) {
                this.M = "custom";
                this.f45075b.check(R.id.custom_rb);
                this.B = this.W.getStartTime() == null ? 1200 : this.Q.r(this.W.getStartTime().intValue());
                this.H = this.W.getEndTime() == null ? 420 : this.Q.r(this.W.getEndTime().intValue());
                Mh(false);
            } else {
                this.M = "sunrise_sunset";
                this.f45075b.check(R.id.sunset_sunrise_rb);
                this.L = this.W.getSunriseOffset();
                this.I = this.W.getSunsetOffset();
                Mh(true);
            }
        }
        this.f45092y.setMinuteOfDay(this.B);
        this.f45092y.setOnTimePickerChangeListener(this.Z);
        this.f45093z.setOnTimePickerChangeListener(this.f45085p0);
        this.f45093z.setOffsetTime(this.I, false, -1);
        if (kh(this.P)) {
            return;
        }
        Mh(false);
    }

    private void Jh() {
        if (this.X) {
            this.f45092y.setMinuteOfDay(this.B);
        } else {
            this.f45092y.setMinuteOfDay(this.H);
        }
    }

    private void Kh() {
        int checkedRadioButtonId = this.f45075b.getCheckedRadioButtonId();
        if (checkedRadioButtonId == R.id.custom_rb) {
            Jh();
        } else {
            if (checkedRadioButtonId != R.id.sunset_sunrise_rb) {
                return;
            }
            Lh();
        }
    }

    private void Lh() {
        if (this.X) {
            this.f45093z.setOffsetTime(this.I, false, -1);
        } else {
            this.f45093z.setOffsetTime(this.L, false, -1);
        }
    }

    private void Mh(boolean z11) {
        this.f45081i.setVisibility(0);
        this.A.setVisibility(8);
        this.f45086q.setSelected(false);
        this.f45088s.setSelected(false);
        this.f45090w.setSelected(false);
        this.f45091x.setSelected(false);
        if (!z11) {
            this.f45093z.setVisibility(8);
            this.f45092y.setVisibility(0);
            this.f45082k.setVisibility(8);
            this.f45080g.setVisibility(this.Q.w() ? 8 : 4);
            this.f45083o.setVisibility(8);
            this.f45086q.setText(y.a(this, this.B));
            this.f45088s.setText(y.a(this, this.H));
            this.f45089v.setVisibility(this.B > this.H ? 0 : 4);
            this.f45078e.setVisibility(this.Q.w() ? 8 : 4);
            this.f45079f.setVisibility(0);
            return;
        }
        this.f45093z.setVisibility(0);
        this.f45092y.setVisibility(8);
        this.f45078e.setVisibility(0);
        this.f45078e.setText((this.I == 0 && this.L == 0) ? getString(R.string.no_offset) : getString(R.string.offset));
        this.f45079f.setVisibility(this.Q.w() ? 8 : 4);
        this.f45080g.setVisibility(0);
        this.f45083o.setVisibility(0);
        this.f45082k.setVisibility(0);
        TextView textView = this.f45086q;
        int i11 = this.I;
        textView.setText(i11 == 0 ? getString(R.string.no_offset) : y.t(this, i11));
        TextView textView2 = this.f45088s;
        int i12 = this.L;
        textView2.setText(i12 == 0 ? getString(R.string.no_offset) : y.t(this, i12));
        LedStatusViewModel ledStatusViewModel = this.Q;
        z.Companion companion = z.INSTANCE;
        this.f45089v.setVisibility(ledStatusViewModel.r(companion.g(this.I)) <= this.Q.r(companion.c(this.L)) ? 4 : 0);
    }

    private void m() {
        LedNightModeBean ledNightModeBeanFh = Fh();
        Intent intent = new Intent();
        intent.putExtra("night_mode_info", ledNightModeBeanFh);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z12) {
            int id2 = compoundButton.getId();
            if (id2 == R.id.custom_rb) {
                Mh(false);
                this.M = "custom";
            } else {
                if (id2 != R.id.sunset_sunrise_rb) {
                    return;
                }
                fh(this.P);
                this.M = "sunrise_sunset";
            }
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity
    public void hh() {
        if (kh(this.P)) {
            Mh(true);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.A.setVisibility(0);
        switch (view.getId()) {
            case R.id.tv_click_end /* 2131369057 */:
            case R.id.tv_end_time /* 2131369268 */:
                this.X = false;
                Kh();
                break;
            case R.id.tv_click_start /* 2131369058 */:
            case R.id.tv_start_time /* 2131370014 */:
                this.X = true;
                Kh();
                break;
        }
        this.f45086q.setSelected(this.X);
        this.f45088s.setSelected(!this.X);
        this.f45090w.setSelected(this.X);
        this.f45091x.setSelected(true ^ this.X);
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        StatusBarUtils.m(this, R.color.grey_97);
        this.P = getIntent().getStringExtra("device_id_md5");
        this.Q = (LedStatusViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.P)).get(LedStatusViewModel.class);
        setContentView(R.layout.activity_led_schedule_v2_old_kasa_style);
        this.W = (LedNightModeBean) getIntent().getSerializableExtra("night_mode_info");
        this.Y = this.Q.v();
        setToolbarTitle(getString(R.string.night_time));
        Ih();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        m();
        return true;
    }

    class a implements InnerTimePicker.a {
        a() {
        }

        @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
        public void x3() {
            int minutesOfDay = TapoLedScheduleV2KasaStyleActivity.this.f45092y.getMinutesOfDay();
            if (TapoLedScheduleV2KasaStyleActivity.this.X) {
                TapoLedScheduleV2KasaStyleActivity.this.B = minutesOfDay;
                TapoLedScheduleV2KasaStyleActivity.this.f45086q.setText(y.a(TapoLedScheduleV2KasaStyleActivity.this.getApplicationContext(), TapoLedScheduleV2KasaStyleActivity.this.B));
            } else {
                TapoLedScheduleV2KasaStyleActivity.this.H = minutesOfDay;
                TapoLedScheduleV2KasaStyleActivity.this.f45088s.setText(y.a(TapoLedScheduleV2KasaStyleActivity.this.getApplicationContext(), TapoLedScheduleV2KasaStyleActivity.this.H));
            }
            TapoLedScheduleV2KasaStyleActivity.this.f45089v.setVisibility(TapoLedScheduleV2KasaStyleActivity.this.B > TapoLedScheduleV2KasaStyleActivity.this.H ? 0 : 4);
            TextView textView = TapoLedScheduleV2KasaStyleActivity.this.f45079f;
            TapoLedScheduleV2KasaStyleActivity tapoLedScheduleV2KasaStyleActivity = TapoLedScheduleV2KasaStyleActivity.this;
            textView.setText(tapoLedScheduleV2KasaStyleActivity.Gh(y.a(tapoLedScheduleV2KasaStyleActivity.getApplicationContext(), TapoLedScheduleV2KasaStyleActivity.this.B), y.a(TapoLedScheduleV2KasaStyleActivity.this.getApplicationContext(), TapoLedScheduleV2KasaStyleActivity.this.H), TapoLedScheduleV2KasaStyleActivity.this.B > TapoLedScheduleV2KasaStyleActivity.this.H));
        }

        @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
        public void R1() {
        }
    }
}
