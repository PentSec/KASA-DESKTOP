package com.tplink.iot.kasadevices.common.feature;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleAwayMode;
import com.tplink.iot.cloud.enumerate.RuleMode;
import com.tplink.iot.cloud.enumerate.RuleTimeType;
import com.tplink.iot.kasadevices.common.utils.EnumToolType;
import com.tplink.iot.viewmodel.iotcommon.feature.AwayModeViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;
import uo.i;

/* JADX INFO: loaded from: classes4.dex */
public class AwayModeKasaStyleActivity extends BaseActivity implements View.OnClickListener {
    private int A;
    private int B;
    private ThingRuleAwayMode H;
    private AwayModeViewModel I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f42169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f42170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f42171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f42172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f42173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f42174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f42175g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WeekdayPickerView f42176i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LinearLayout f42177k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LinearLayout f42178o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TPRefreshableButton f42179p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Button f42180q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f42181r = 1170;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f42182s = 360;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f42183v = 1170;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f42184w = 360;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f42185x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private RuleTimeType f42186y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private RuleTimeType f42187z;

    class a implements Observer<ThingRuleAwayMode> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingRuleAwayMode thingRuleAwayMode) {
            if (thingRuleAwayMode == null) {
                AwayModeKasaStyleActivity.this.rh(0);
                return;
            }
            f0.j();
            AwayModeKasaStyleActivity.this.H = thingRuleAwayMode;
            AwayModeKasaStyleActivity awayModeKasaStyleActivity = AwayModeKasaStyleActivity.this;
            awayModeKasaStyleActivity.th(awayModeKasaStyleActivity.H);
            if (thingRuleAwayMode.isEnable()) {
                AwayModeKasaStyleActivity.this.rh(1);
            } else {
                AwayModeKasaStyleActivity.this.rh(0);
            }
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            AwayModeKasaStyleActivity.this.uh(num);
        }
    }

    public AwayModeKasaStyleActivity() {
        RuleTimeType ruleTimeType = RuleTimeType.NORMAL;
        this.f42186y = ruleTimeType;
        this.f42187z = ruleTimeType;
        this.A = 0;
        this.B = 0;
        this.H = new ThingRuleAwayMode();
    }

    private ThingRuleAwayMode jh() {
        if (this.H == null) {
            this.H = new ThingRuleAwayMode();
        }
        this.H.setId(null);
        if (ph(this.f42186y)) {
            this.f42186y = RuleTimeType.NORMAL;
            this.H.setStartTimeMin(this.I.s(this.f42181r));
        } else {
            this.H.setStartTimeOffset(this.A);
        }
        if (ph(this.f42187z)) {
            this.f42187z = RuleTimeType.NORMAL;
            this.H.setEndTimeMin(this.I.s(this.f42182s));
        } else {
            this.H.setEndTimeOffset(this.B);
        }
        ThingRuleAwayMode thingRuleAwayMode = this.H;
        RuleTimeType ruleTimeType = this.f42186y;
        if (ruleTimeType == null) {
            ruleTimeType = RuleTimeType.NORMAL;
        }
        thingRuleAwayMode.setStartTimeType(ruleTimeType);
        ThingRuleAwayMode thingRuleAwayMode2 = this.H;
        RuleTimeType ruleTimeType2 = this.f42187z;
        if (ruleTimeType2 == null) {
            ruleTimeType2 = RuleTimeType.NORMAL;
        }
        thingRuleAwayMode2.setEndTimeType(ruleTimeType2);
        this.H.setWeekOfDays((byte) this.f42176i.getWeekDay());
        this.H.setEnable(true);
        this.H.setFrequency(5);
        this.H.setYear(null);
        this.H.setMonth(null);
        this.H.setDay(null);
        if (this.f42176i.getWeekDay() == 0) {
            this.H.setMode(RuleMode.ONCE);
        } else {
            this.H.setMode(RuleMode.REPEAT);
        }
        return this.H;
    }

    private void mh() {
        setToolbarTitle(getString(R.string.plug_away_mode));
        this.f42169a = (TextView) findViewById(R.id.tv_away_mode_instr);
        this.f42170b = (TextView) findViewById(R.id.tv_period_start_time);
        this.f42171c = (TextView) findViewById(R.id.tv_period_end_time);
        this.f42172d = (TextView) findViewById(R.id.tv_start_offset);
        this.f42173e = (TextView) findViewById(R.id.tv_end_offset);
        this.f42174f = (TextView) findViewById(R.id.tv_next_day);
        this.f42175g = (TextView) findViewById(R.id.selected_weekday_display);
        WeekdayPickerView weekdayPickerView = (WeekdayPickerView) findViewById(R.id.weekday_picker_view);
        this.f42176i = weekdayPickerView;
        weekdayPickerView.setDescriptionVisibility(true);
        this.f42179p = (TPRefreshableButton) findViewById(R.id.btn_start);
        this.f42180q = (Button) findViewById(R.id.btn_stop);
        this.f42170b.setOnClickListener(this);
        this.f42172d.setOnClickListener(this);
        this.f42171c.setOnClickListener(this);
        this.f42173e.setOnClickListener(this);
        this.f42175g.setOnClickListener(this);
        this.f42179p.setOnClickListener(this);
        this.f42180q.setOnClickListener(this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_weekday_repeat_display);
        this.f42177k = linearLayout;
        linearLayout.setVisibility(this.I.A() ? 8 : 0);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.layout_selected_weekday_display);
        this.f42178o = linearLayout2;
        linearLayout2.setVisibility(this.I.A() ? 0 : 8);
        this.f42170b.setText(y.d(this, this.f42181r, this.f42186y));
        this.f42171c.setText(y.d(this, this.f42182s, this.f42187z));
        this.f42172d.setVisibility(!ph(this.f42186y) ? 0 : 4);
        this.f42172d.setText(y.q(this, this.A));
        this.f42173e.setVisibility(ph(this.f42187z) ? 8 : 0);
        this.f42173e.setText(y.q(this, this.B));
        this.f42174f.setVisibility(0);
        this.f42175g.setText(zz.a.c(this, this.f42176i.getWeekDay()));
        this.f42179p.setEnabled(nh());
    }

    private boolean nh() {
        if (ph(this.f42186y) && ph(this.f42187z)) {
            if (this.f42181r != this.f42182s) {
                return true;
            }
        } else if (this.f42186y != this.f42187z) {
            return true;
        }
        return false;
    }

    private boolean oh() {
        ThingRuleAwayMode thingRuleAwayMode = this.H;
        if (thingRuleAwayMode == null) {
            return true;
        }
        if (ph(thingRuleAwayMode.getStartTimeType())) {
            this.f42183v = this.I.u(this.H.getStartTimeMin());
        } else if (this.H.getStartTimeType() == RuleTimeType.SUNRISE) {
            AwayModeViewModel awayModeViewModel = this.I;
            this.f42183v = awayModeViewModel.u(awayModeViewModel.w(this.H.getStartTimeOffset()));
        } else {
            AwayModeViewModel awayModeViewModel2 = this.I;
            this.f42183v = awayModeViewModel2.u(awayModeViewModel2.y(this.H.getStartTimeOffset()));
        }
        if (ph(this.H.getEndTimeType())) {
            this.f42184w = this.I.u(this.H.getEndTimeMin());
        } else if (this.H.getEndTimeType() == RuleTimeType.SUNRISE) {
            AwayModeViewModel awayModeViewModel3 = this.I;
            this.f42184w = awayModeViewModel3.u(awayModeViewModel3.w(this.H.getEndTimeOffset()));
        } else {
            AwayModeViewModel awayModeViewModel4 = this.I;
            this.f42184w = awayModeViewModel4.u(awayModeViewModel4.y(this.H.getEndTimeOffset()));
        }
        return this.f42184w < this.f42183v;
    }

    private boolean ph(RuleTimeType ruleTimeType) {
        return ruleTimeType == null || ruleTimeType == RuleTimeType.NONE || ruleTimeType == RuleTimeType.NORMAL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    public void rh(int i11) {
        if (i11 == 0) {
            this.f42169a.setText(getString(R.string.away_mode_common_create_instr));
            this.f42170b.setEnabled(true);
            this.f42171c.setEnabled(true);
            this.f42172d.setEnabled(true);
            this.f42173e.setEnabled(true);
            this.f42170b.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
            this.f42171c.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
            this.f42177k.setVisibility(0);
            this.f42176i.setEnableWeekDayTime(BR.liveTagVisible, true);
            this.f42178o.setVisibility(8);
            this.f42180q.setVisibility(4);
            this.f42179p.setVisibility(0);
            return;
        }
        if (i11 == 1) {
            this.f42169a.setText(getString(R.string.away_mode_is_active) + getString(R.string.away_mode_common_active_instr));
            this.f42170b.setEnabled(false);
            this.f42171c.setEnabled(false);
            this.f42172d.setEnabled(false);
            this.f42173e.setEnabled(false);
            this.f42170b.setTextColor(getResources().getColor(R.color.color_252525));
            this.f42171c.setTextColor(getResources().getColor(R.color.color_252525));
            this.f42177k.setVisibility(8);
            this.f42178o.setVisibility(0);
            this.f42179p.setVisibility(4);
            this.f42180q.setVisibility(0);
        }
    }

    private void sh() {
        this.I.q().observe(this, new a());
        this.I.v().observe(this, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th(ThingRuleAwayMode thingRuleAwayMode) {
        this.f42181r = this.I.u(thingRuleAwayMode.getStartTimeMin());
        this.f42182s = this.I.u(thingRuleAwayMode.getEndTimeMin());
        this.f42186y = thingRuleAwayMode.getStartTimeType();
        this.f42187z = thingRuleAwayMode.getEndTimeType();
        this.A = thingRuleAwayMode.getStartTimeOffset();
        this.B = thingRuleAwayMode.getEndTimeOffset();
        this.f42176i.setWeekDay(thingRuleAwayMode.getWeekOfDays());
        this.f42170b.setText(y.d(this, this.f42181r, this.f42186y));
        this.f42171c.setText(y.d(this, this.f42182s, this.f42187z));
        this.f42172d.setVisibility(!ph(this.f42186y) ? 0 : 4);
        this.f42172d.setText(y.q(this, this.A));
        this.f42173e.setVisibility(!ph(this.f42187z) ? 0 : 8);
        this.f42173e.setText(y.q(this, this.B));
        this.f42174f.setVisibility(oh() ? 0 : 8);
        this.f42175g.setText(zz.a.c(this, this.f42176i.getWeekDay()));
        this.f42179p.setEnabled(nh());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                this.f42179p.g();
                this.f42170b.setEnabled(false);
                this.f42171c.setEnabled(false);
                return;
            }
            f0.j();
            this.f42179p.h();
            boolean zA = this.I.A();
            this.f42170b.setEnabled(!zA);
            this.f42171c.setEnabled(!zA);
            if (num.intValue() == -1) {
                f0.A(this, R.string.operation_failed_try_again);
            } else if (num.intValue() == 10000) {
                f0.K(this, yr.e.a(EnumToolType.AWAYMODE), null, 2000L);
            }
        }
    }

    public int kh(int i11) {
        return ph(this.H.getEndTimeType()) ? i11 : this.H.getEndTimeOffset();
    }

    public int lh(int i11) {
        return ph(this.H.getStartTimeType()) ? i11 : this.H.getStartTimeOffset();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 != -1) {
            super.onActivityResult(i11, i12, intent);
            return;
        }
        if (i11 == 1) {
            this.A = intent.getIntExtra("tag_sunset_offset", 0);
            RuleTimeType ruleTimeType = (RuleTimeType) intent.getSerializableExtra("tag_mode");
            this.f42186y = ruleTimeType;
            qh(1, this.A, ruleTimeType);
            return;
        }
        if (i11 != 2) {
            super.onActivityResult(i11, i12, intent);
            return;
        }
        this.B = intent.getIntExtra("tag_sunset_offset", 0);
        RuleTimeType ruleTimeType2 = (RuleTimeType) intent.getSerializableExtra("tag_mode");
        this.f42187z = ruleTimeType2;
        qh(2, this.B, ruleTimeType2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_start /* 2131362540 */:
                ThingRuleAwayMode thingRuleAwayModeJh = jh();
                this.I.p(thingRuleAwayModeJh);
                i.V(this.f42185x, thingRuleAwayModeJh, this.I.B(), this.I.t());
                break;
            case R.id.btn_stop /* 2131362542 */:
                this.H.setEnable(false);
                this.H.setYear(null);
                this.H.setMonth(null);
                this.H.setDay(null);
                f0.w(this);
                this.I.C(this.H);
                i.X(this.f42185x);
                break;
            case R.id.tv_end_offset /* 2131369267 */:
            case R.id.tv_period_end_time /* 2131369684 */:
                SelectAwayModeKasaStyleActivity.oh(this, this.f42185x, 2, this.f42187z, kh(this.f42182s));
                break;
            case R.id.tv_period_start_time /* 2131369685 */:
            case R.id.tv_start_offset /* 2131370013 */:
                SelectAwayModeKasaStyleActivity.oh(this, this.f42185x, 1, this.f42186y, lh(this.f42181r));
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_away_mode_kasa_style);
        if (getIntent() == null) {
            return;
        }
        this.f42185x = getIntent().getStringExtra("device_id_md5");
        this.I = (AwayModeViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f42185x)).get(AwayModeViewModel.class);
        mh();
        rh(this.I.A() ? 1 : 0);
        sh();
        this.I.r();
        i.y();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f42170b.setText(y.d(this, this.f42181r, this.f42186y));
        this.f42171c.setText(y.d(this, this.f42182s, this.f42187z));
        this.f42172d.setText(y.q(this, this.A));
        this.f42173e.setText(y.q(this, this.B));
    }

    public void qh(int i11, int i12, RuleTimeType ruleTimeType) {
        if (i11 == 1) {
            if (ph(ruleTimeType)) {
                this.H.setStartTimeMin(i12);
                this.f42181r = i12;
                this.f42172d.setVisibility(4);
            } else {
                this.H.setStartTimeOffset(i12);
                this.f42172d.setText(y.q(this, i12));
            }
            this.H.setStartTimeType(ruleTimeType);
            this.f42170b.setText(y.d(this, i12, ruleTimeType));
        } else if (i11 == 2) {
            if (ph(ruleTimeType)) {
                this.H.setEndTimeMin(i12);
                this.f42182s = i12;
                this.f42173e.setVisibility(8);
            } else {
                this.H.setEndTimeOffset(i12);
            }
            this.H.setEndTimeType(ruleTimeType);
            this.f42171c.setText(y.d(this, i12, ruleTimeType));
        }
        this.f42179p.setEnabled(nh());
        this.f42172d.setVisibility(ph(this.H.getStartTimeType()) ? 4 : 0);
        this.f42173e.setVisibility(!ph(this.H.getEndTimeType()) ? 0 : 8);
        this.f42174f.setVisibility(oh() ? 0 : 8);
    }
}
