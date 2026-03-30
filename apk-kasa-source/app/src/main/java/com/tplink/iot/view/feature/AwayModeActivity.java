package com.tplink.iot.view.feature;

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
import com.tplink.iot.viewmodel.iotcommon.feature.AwayModeViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;
import uo.i;

/* JADX INFO: loaded from: classes5.dex */
public class AwayModeActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f50013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f50014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f50015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f50016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f50017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeekdayPickerView f50018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinearLayout f50019g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TPRefreshableButton2 f50020i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Button f50021k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f50022o = 1170;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f50023p = 360;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f50024q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RuleTimeType f50025r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RuleTimeType f50026s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f50027v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f50028w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ThingRuleAwayMode f50029x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AwayModeViewModel f50030y;

    class a implements Observer<ThingRuleAwayMode> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingRuleAwayMode thingRuleAwayMode) {
            if (thingRuleAwayMode == null) {
                AwayModeActivity.this.rh(0);
                return;
            }
            AwayModeActivity.this.f50029x = thingRuleAwayMode;
            AwayModeActivity awayModeActivity = AwayModeActivity.this;
            awayModeActivity.th(awayModeActivity.f50029x);
            if (thingRuleAwayMode.isEnable()) {
                AwayModeActivity.this.rh(1);
            } else {
                AwayModeActivity.this.rh(0);
            }
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            AwayModeActivity.this.uh(num);
        }
    }

    public AwayModeActivity() {
        RuleTimeType ruleTimeType = RuleTimeType.NORMAL;
        this.f50025r = ruleTimeType;
        this.f50026s = ruleTimeType;
        this.f50029x = new ThingRuleAwayMode();
    }

    private ThingRuleAwayMode jh() {
        if (this.f50029x == null) {
            this.f50029x = new ThingRuleAwayMode();
        }
        this.f50029x.setId(null);
        if (ph(this.f50025r)) {
            this.f50025r = RuleTimeType.NORMAL;
            this.f50029x.setStartTimeMin(this.f50030y.s(this.f50022o));
        } else {
            this.f50029x.setStartTimeOffset(this.f50027v);
        }
        if (ph(this.f50026s)) {
            this.f50026s = RuleTimeType.NORMAL;
            this.f50029x.setEndTimeMin(this.f50030y.s(this.f50023p));
        } else {
            this.f50029x.setEndTimeOffset(this.f50028w);
        }
        ThingRuleAwayMode thingRuleAwayMode = this.f50029x;
        RuleTimeType ruleTimeType = this.f50025r;
        if (ruleTimeType == null) {
            ruleTimeType = RuleTimeType.NORMAL;
        }
        thingRuleAwayMode.setStartTimeType(ruleTimeType);
        ThingRuleAwayMode thingRuleAwayMode2 = this.f50029x;
        RuleTimeType ruleTimeType2 = this.f50026s;
        if (ruleTimeType2 == null) {
            ruleTimeType2 = RuleTimeType.NORMAL;
        }
        thingRuleAwayMode2.setEndTimeType(ruleTimeType2);
        this.f50029x.setWeekOfDays((byte) this.f50018f.getWeekDay());
        this.f50029x.setEnable(true);
        this.f50029x.setFrequency(5);
        this.f50029x.setYear(null);
        this.f50029x.setMonth(null);
        this.f50029x.setDay(null);
        if (this.f50018f.getWeekDay() == 0) {
            this.f50029x.setMode(RuleMode.ONCE);
        } else {
            this.f50029x.setMode(RuleMode.REPEAT);
        }
        return this.f50029x;
    }

    private void mh() {
        setToolbarTitle(getString(R.string.plug_away_mode));
        this.f50014b = (TextView) findViewById(R.id.tv_away_mode_instr);
        this.f50015c = (TextView) findViewById(R.id.tv_period_start_time);
        this.f50013a = (TextView) findViewById(R.id.tv_away_mode_active_tips);
        this.f50016d = (TextView) findViewById(R.id.tv_period_end_time);
        this.f50017e = (TextView) findViewById(R.id.tv_next_day);
        WeekdayPickerView weekdayPickerView = (WeekdayPickerView) findViewById(R.id.weekday_picker_view);
        this.f50018f = weekdayPickerView;
        weekdayPickerView.setDescriptionVisibility(true);
        this.f50020i = (TPRefreshableButton2) findViewById(R.id.btn_start);
        this.f50021k = (Button) findViewById(R.id.btn_stop);
        this.f50015c.setOnClickListener(this);
        this.f50019g = (LinearLayout) findViewById(R.id.ll_alpha_view);
        this.f50016d.setOnClickListener(this);
        this.f50017e.setOnClickListener(this);
        this.f50020i.setOnClickListener(this);
        this.f50021k.setOnClickListener(this);
        this.f50015c.setText(y.d(this, this.f50022o, this.f50025r));
        this.f50016d.setText(y.d(this, this.f50023p, this.f50026s));
        this.f50017e.setVisibility(oh() ? 0 : 4);
        this.f50020i.setEnabled(nh());
    }

    private boolean nh() {
        if (ph(this.f50025r) && ph(this.f50026s)) {
            if (this.f50022o != this.f50023p) {
                return true;
            }
        } else if (this.f50025r != this.f50026s) {
            return true;
        }
        return false;
    }

    private boolean oh() {
        ThingRuleAwayMode thingRuleAwayMode = this.f50029x;
        if (thingRuleAwayMode == null) {
            return true;
        }
        return (ph(thingRuleAwayMode.getStartTimeType()) && ph(this.f50029x.getEndTimeType())) && this.f50022o > this.f50023p;
    }

    private boolean ph(RuleTimeType ruleTimeType) {
        return ruleTimeType == null || ruleTimeType == RuleTimeType.NONE || ruleTimeType == RuleTimeType.NORMAL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rh(int i11) {
        if (i11 == 0) {
            this.f50014b.setText(getString(R.string.away_mode_common_create_instr));
            this.f50015c.setEnabled(true);
            this.f50019g.setAlpha(1.0f);
            this.f50016d.setEnabled(true);
            this.f50017e.setEnabled(true);
            this.f50018f.setEnableWeekDayTime(BR.liveTagVisible, true);
            this.f50021k.setVisibility(4);
            this.f50020i.setVisibility(0);
            this.f50013a.setVisibility(8);
            return;
        }
        if (i11 == 1) {
            this.f50014b.setText(getString(R.string.away_mode_common_active_instr));
            this.f50015c.setEnabled(false);
            this.f50019g.setAlpha(0.5f);
            this.f50013a.setVisibility(0);
            this.f50016d.setEnabled(false);
            this.f50017e.setEnabled(false);
            this.f50018f.setClickDisabled();
            this.f50020i.setVisibility(4);
            this.f50021k.setVisibility(0);
        }
    }

    private void sh() {
        this.f50030y.q().observe(this, new a());
        this.f50030y.v().observe(this, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th(ThingRuleAwayMode thingRuleAwayMode) {
        this.f50022o = this.f50030y.u(thingRuleAwayMode.getStartTimeMin());
        this.f50023p = this.f50030y.u(thingRuleAwayMode.getEndTimeMin());
        this.f50025r = thingRuleAwayMode.getStartTimeType();
        this.f50026s = thingRuleAwayMode.getEndTimeType();
        this.f50027v = thingRuleAwayMode.getStartTimeOffset();
        this.f50028w = thingRuleAwayMode.getEndTimeOffset();
        this.f50018f.setWeekDay(thingRuleAwayMode.getWeekOfDays());
        this.f50015c.setText(y.d(this, this.f50022o, this.f50025r));
        this.f50016d.setText(y.d(this, this.f50023p, this.f50026s));
        this.f50017e.setVisibility(oh() ? 0 : 4);
        this.f50020i.setEnabled(nh());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                this.f50020i.g();
                this.f50015c.setEnabled(false);
                this.f50016d.setEnabled(false);
                return;
            }
            this.f50020i.h();
            boolean zA = this.f50030y.A();
            this.f50015c.setEnabled(!zA);
            this.f50016d.setEnabled(!zA);
            if (num.intValue() == -1) {
                f0.A(this, R.string.operation_failed_try_again);
            } else if (num.intValue() == 10000) {
                f0.H(this, R.string.schedule_event_conflict, null, 2000L);
            }
        }
    }

    public int kh(int i11) {
        return ph(this.f50029x.getEndTimeType()) ? i11 : this.f50029x.getEndTimeOffset();
    }

    public int lh(int i11) {
        return ph(this.f50029x.getStartTimeType()) ? i11 : this.f50029x.getStartTimeOffset();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 != -1) {
            super.onActivityResult(i11, i12, intent);
            return;
        }
        if (i11 == 1) {
            this.f50027v = intent.getIntExtra("tag_sunset_offset", 0);
            RuleTimeType ruleTimeType = (RuleTimeType) intent.getSerializableExtra("tag_mode");
            this.f50025r = ruleTimeType;
            qh(1, this.f50027v, ruleTimeType);
            return;
        }
        if (i11 != 2) {
            super.onActivityResult(i11, i12, intent);
            return;
        }
        this.f50028w = intent.getIntExtra("tag_sunset_offset", 0);
        RuleTimeType ruleTimeType2 = (RuleTimeType) intent.getSerializableExtra("tag_mode");
        this.f50026s = ruleTimeType2;
        qh(2, this.f50028w, ruleTimeType2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_start /* 2131362540 */:
                ThingRuleAwayMode thingRuleAwayModeJh = jh();
                this.f50030y.p(thingRuleAwayModeJh);
                i.V(this.f50024q, thingRuleAwayModeJh, this.f50030y.B(), this.f50030y.t());
                break;
            case R.id.btn_stop /* 2131362542 */:
                this.f50029x.setEnable(false);
                this.f50029x.setYear(null);
                this.f50029x.setMonth(null);
                this.f50029x.setDay(null);
                this.f50030y.C(this.f50029x);
                i.X(this.f50024q);
                break;
            case R.id.tv_next_day /* 2131369584 */:
            case R.id.tv_period_end_time /* 2131369684 */:
                SelectAwayModeActivity.oh(this, this.f50024q, 2, this.f50029x.getEndTimeType(), kh(this.f50023p));
                break;
            case R.id.tv_period_start_time /* 2131369685 */:
                SelectAwayModeActivity.oh(this, this.f50024q, 1, this.f50029x.getStartTimeType(), lh(this.f50022o));
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_away_mode);
        if (getIntent() == null) {
            return;
        }
        this.f50024q = getIntent().getStringExtra("device_id_md5");
        this.f50030y = (AwayModeViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f50024q)).get(AwayModeViewModel.class);
        mh();
        rh(this.f50030y.A() ? 1 : 0);
        sh();
        this.f50030y.r();
        i.y();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f50015c.setText(y.d(this, this.f50022o, this.f50025r));
        this.f50016d.setText(y.d(this, this.f50023p, this.f50026s));
    }

    public void qh(int i11, int i12, RuleTimeType ruleTimeType) {
        if (i11 == 1) {
            if (ph(ruleTimeType)) {
                this.f50029x.setStartTimeMin(i12);
                this.f50022o = i12;
            } else {
                this.f50029x.setStartTimeOffset(i12);
            }
            this.f50029x.setStartTimeType(ruleTimeType);
            this.f50015c.setText(y.d(this, i12, ruleTimeType));
        } else if (i11 == 2) {
            if (ph(ruleTimeType)) {
                this.f50029x.setEndTimeMin(i12);
                this.f50023p = i12;
            } else {
                this.f50029x.setEndTimeOffset(i12);
            }
            this.f50029x.setEndTimeType(ruleTimeType);
            this.f50016d.setText(y.d(this, i12, ruleTimeType));
        }
        this.f50020i.setEnabled(nh());
        this.f50017e.setVisibility(oh() ? 0 : 4);
    }
}
