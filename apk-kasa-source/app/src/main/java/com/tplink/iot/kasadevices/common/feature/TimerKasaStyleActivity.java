package com.tplink.iot.kasadevices.common.feature;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.base.BaseLocationActivity;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleGuardMode;
import com.tplink.iot.devicefeature.autooff.CountdownRingwithGuidePointView;
import com.tplink.iot.devices.switches.widget.FanSpeedLevelView;
import com.tplink.iot.kasadevices.common.utils.EnumToolType;
import com.tplink.iot.viewmodel.iotcommon.feature.TimerViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.TemperatureSeekBarLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;
import com.tplink.libbaseui.base.widget.InnerTimeSelectView;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CountdownRuleBean;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import uo.i;

/* JADX INFO: loaded from: classes4.dex */
public class TimerKasaStyleActivity extends BaseLocationActivity implements View.OnClickListener, InnerTimeSelectView.a, FanSpeedLevelView.a {
    private BulbBrightnessView A;
    private BulbBrightnessView2 B;
    private TemperatureSeekBarLayout H;
    private View I;
    private FanSpeedLevelView L;
    private View M;
    private Timer M1;
    private View P;
    private Button Q;
    private e V1;
    private CountdownRuleBean Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f42274b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f42275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f42276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CountdownRingwithGuidePointView f42277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RadioGroup f42278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RadioButton f42279g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RadioButton f42280i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f42281i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RadioButton f42282k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RadioButton f42283o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LinearLayout f42284p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TimerViewModel f42285p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f42286p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f42287q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f42288r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageView f42289s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TPRefreshableButton f42290v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f42291v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private InnerTimeSelectView f42292w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f42293x;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f42296y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f42297z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DesiredStatesBean f42273b = new DesiredStatesBean();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f42295y = -1;
    private int W = 300;
    private String X = null;
    private String Y = "on";

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private long f42294x1 = 0;

    class a implements Observer<Integer> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            TimerKasaStyleActivity.this.Xh(num);
        }
    }

    class b implements Observer<CountdownRuleBean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CountdownRuleBean countdownRuleBean) {
            if (countdownRuleBean != null && !TextUtils.isEmpty(countdownRuleBean.getId()) && (countdownRuleBean.isEnable() || TimerKasaStyleActivity.this.f42291v1)) {
                TimerKasaStyleActivity.this.Yh(countdownRuleBean);
                TimerKasaStyleActivity.this.f42291v1 = true;
                return;
            }
            TimerKasaStyleActivity timerKasaStyleActivity = TimerKasaStyleActivity.this;
            timerKasaStyleActivity.Y = !timerKasaStyleActivity.f42285p0.w() ? "on" : "off";
            TimerKasaStyleActivity timerKasaStyleActivity2 = TimerKasaStyleActivity.this;
            timerKasaStyleActivity2.Mh(timerKasaStyleActivity2.Y);
            TimerKasaStyleActivity.this.Qh(0);
        }
    }

    class c implements Observer<List<Integer>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Integer> list) {
            TimerKasaStyleActivity.this.A.setPresets(list);
            if (list.isEmpty()) {
                TimerKasaStyleActivity.this.B.setDefaultPresets();
            } else {
                TimerKasaStyleActivity.this.B.setPresets(list);
            }
        }
    }

    class d implements RadioGroup.OnCheckedChangeListener {
        d() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i11) {
            boolean z11 = i11 == R.id.turn_on_rb;
            boolean z12 = i11 == R.id.speed_level_rb;
            boolean z13 = i11 == R.id.sleep_mode_rb;
            if (z11) {
                TimerKasaStyleActivity.this.Y = "on";
            } else if (z12) {
                TimerKasaStyleActivity.this.Y = "speed";
            } else if (z13) {
                TimerKasaStyleActivity.this.Y = ThingRuleGuardMode.GuardMode.SLEEP;
            } else {
                TimerKasaStyleActivity.this.Y = "off";
            }
            TimerKasaStyleActivity timerKasaStyleActivity = TimerKasaStyleActivity.this;
            timerKasaStyleActivity.Hh(timerKasaStyleActivity.Y);
        }
    }

    class e extends TimerTask {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                TimerKasaStyleActivity timerKasaStyleActivity = TimerKasaStyleActivity.this;
                timerKasaStyleActivity.f42296y1 = (int) (timerKasaStyleActivity.f42294x1 - ((long) iCurrentTimeMillis));
                if (TimerKasaStyleActivity.this.f42296y1 < 0) {
                    TimerKasaStyleActivity.this.Z.setEnable(false);
                    TimerKasaStyleActivity.this.Th();
                    TimerKasaStyleActivity.this.Qh(0);
                } else {
                    TextView textView = TimerKasaStyleActivity.this.f42276d;
                    TimerKasaStyleActivity timerKasaStyleActivity2 = TimerKasaStyleActivity.this;
                    textView.setText(timerKasaStyleActivity2.Jh(timerKasaStyleActivity2.f42296y1));
                }
            }
        }

        e() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            TimerKasaStyleActivity.this.runOnUiThread(new a());
        }
    }

    private CountdownRuleBean Gh() {
        if (this.Z == null) {
            this.Z = new CountdownRuleBean();
        }
        if (this.f42285p0.C()) {
            DesiredStatesBean desiredStatesBean = new DesiredStatesBean();
            Rh(desiredStatesBean);
            if (this.f42285p0.f58720p) {
                boolean zEquals = "on".equals(this.Y);
                boolean zEquals2 = "speed".equals(this.Y);
                boolean zEquals3 = ThingRuleGuardMode.GuardMode.SLEEP.equals(this.Y);
                desiredStatesBean.setFanSleepModeOn(zEquals3);
                desiredStatesBean.setOn(zEquals || zEquals2 || zEquals3);
                if (zEquals2) {
                    desiredStatesBean.setFanSpeedLevel(this.L.getLevel());
                }
            } else if (this.f42286p1) {
                boolean zEquals4 = "on".equals(this.Y);
                desiredStatesBean.setFrostProtectionOn(!zEquals4);
                if (zEquals4) {
                    desiredStatesBean.setTargetTemp(this.H.getTemperature());
                    desiredStatesBean.setTempUnit(this.H.getMTempUnit().getValue());
                }
            } else {
                desiredStatesBean.setOn("on".equals(this.Y));
                TimerViewModel timerViewModel = this.f42285p0;
                if (timerViewModel.f58717i) {
                    desiredStatesBean.setLightingEffectData(this.f42273b.getLightingEffectData());
                    desiredStatesBean.setHue(this.f42273b.getHue());
                    desiredStatesBean.setSaturation(this.f42273b.getSaturation());
                    desiredStatesBean.setBrightness(this.f42273b.getBrightness());
                    desiredStatesBean.setColorTemp(this.f42273b.getColorTemp());
                    desiredStatesBean.setAuto(this.f42273b.isAuto());
                    desiredStatesBean.setAutoMode(this.f42273b.getAutoMode());
                } else if (timerViewModel.f58715f) {
                    desiredStatesBean.setBrightness(this.f42273b.getBrightness());
                    desiredStatesBean.setColorTemp(this.f42273b.getColorTemp());
                    desiredStatesBean.setSaturation(this.f42273b.getSaturation());
                    desiredStatesBean.setHue(this.f42273b.getHue());
                    desiredStatesBean.setAuto(this.f42273b.isAuto());
                    desiredStatesBean.setAutoMode(this.f42273b.getAutoMode());
                } else if (timerViewModel.f58714e) {
                    desiredStatesBean.setBrightness(this.A.getBrightness());
                    desiredStatesBean.setBrightness(this.B.getBrightness());
                }
            }
            this.Z.setDesiredStates(desiredStatesBean.toMap());
            this.Z.setFormatDesiredStates(desiredStatesBean);
        } else {
            this.Z.setAction(this.Y);
        }
        this.Z.setId(null);
        this.Z.setDelay(this.W);
        this.Z.setRemain(this.W);
        this.Z.setEnable(true);
        return this.Z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh(String str) {
        Vh(str);
    }

    private void Ih(boolean z11) {
        this.f42279g.setEnabled(z11);
        this.f42280i.setEnabled(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Jh(int i11) {
        StringBuilder sb2 = new StringBuilder();
        int i12 = i11 / 3600;
        if (i12 < 10) {
            sb2.append("0");
        }
        sb2.append(i12);
        sb2.append(" : ");
        int i13 = (i11 / 60) % 60;
        if (i13 < 10) {
            sb2.append("0");
        }
        sb2.append(i13);
        sb2.append(" : ");
        int i14 = i11 % 60;
        if (i14 < 10) {
            sb2.append("0");
        }
        sb2.append(i14);
        return sb2.toString();
    }

    private String Kh(boolean z11) {
        if (this.f42286p1) {
            return z11 ? this.f42287q.getText().toString() : getString(R.string.smart_action_device_turn_off);
        }
        if (this.f42285p0.f58720p) {
            if (this.Y.equals("speed")) {
                return getString(R.string.timer_speed_certain_level_text, Integer.valueOf(this.f42274b1));
            }
            if (this.Y.equals(ThingRuleGuardMode.GuardMode.SLEEP)) {
                return getString(R.string.timer_sleep_mode_text);
            }
        }
        return z11 ? getString(R.string.smart_action_device_turn_on) : getString(R.string.smart_action_device_turn_off);
    }

    private void Lh() {
        TimerViewModel timerViewModel = this.f42285p0;
        if (timerViewModel.f58717i || timerViewModel.f58715f) {
            this.I.setVisibility(0);
            return;
        }
        if (timerViewModel.f58714e) {
            if (timerViewModel.D()) {
                this.B.setVisibility(0);
                this.A.setVisibility(8);
                return;
            } else {
                this.B.setVisibility(8);
                this.A.setVisibility(0);
                return;
            }
        }
        if (this.f42286p1) {
            this.H.setVisibility(0);
        } else if (timerViewModel.f58720p) {
            this.f42282k.setVisibility(0);
            this.f42283o.setVisibility(0);
            this.M.setVisibility(0);
            this.P.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mh(String str) {
        if ("on".equals(str)) {
            this.f42278f.check(R.id.turn_on_rb);
        } else if ("speed".equals(str)) {
            this.f42278f.check(R.id.speed_level_rb);
        } else if (ThingRuleGuardMode.GuardMode.SLEEP.equals(str)) {
            this.f42278f.check(R.id.sleep_mode_rb);
        } else {
            this.f42278f.check(R.id.turn_off_rb);
        }
        Vh(str);
    }

    private void Nh() {
        setToolbarTitle(getString(R.string.plug_timer));
        this.f42275c = findViewById(R.id.layout_timer_active);
        this.f42276d = (TextView) findViewById(R.id.tv_remain_time);
        this.f42277e = (CountdownRingwithGuidePointView) findViewById(R.id.countdown_ring_view);
        InnerTimeSelectView innerTimeSelectView = (InnerTimeSelectView) findViewById(R.id.inner_time_select_view);
        this.f42292w = innerTimeSelectView;
        innerTimeSelectView.a(true);
        this.f42292w.setMinutesOfDay(this.W / 60);
        this.f42292w.setOnTimePickerChangeListener(this);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.rg_turn_radio);
        this.f42278f = radioGroup;
        radioGroup.setOnCheckedChangeListener(new d());
        this.f42279g = (RadioButton) findViewById(R.id.turn_on_rb);
        this.f42280i = (RadioButton) findViewById(R.id.turn_off_rb);
        this.f42282k = (RadioButton) findViewById(R.id.speed_level_rb);
        this.f42283o = (RadioButton) findViewById(R.id.sleep_mode_rb);
        this.A = (BulbBrightnessView) findViewById(R.id.brightness_setting_view);
        this.B = (BulbBrightnessView2) findViewById(R.id.brightness_setting_kasa_view);
        this.f42293x = findViewById(R.id.divider_rb_on);
        this.f42295y = ContextCompat.getColor(this, R.color.white);
        this.f42297z = findViewById(R.id.fl_desire);
        TemperatureSeekBarLayout temperatureSeekBarLayout = (TemperatureSeekBarLayout) findViewById(R.id.temperature_seekbar_layout);
        this.H = temperatureSeekBarLayout;
        temperatureSeekBarLayout.setHeaderTextViewVisible(false);
        this.f42284p = (LinearLayout) findViewById(R.id.rg_turn_tx);
        this.f42287q = (TextView) findViewById(R.id.device_status_tv);
        this.f42288r = (TextView) findViewById(R.id.target_status_tv);
        this.f42289s = (ImageView) findViewById(R.id.icon_preset);
        TPRefreshableButton tPRefreshableButton = (TPRefreshableButton) findViewById(R.id.btn_start);
        this.f42290v = tPRefreshableButton;
        tPRefreshableButton.setOnClickListener(this);
        this.f42290v.setEnabled(this.W != 0);
        Button button = (Button) findViewById(R.id.btn_stop);
        this.Q = button;
        button.setOnClickListener(this);
        View viewFindViewById = findViewById(R.id.item_light_settings);
        this.I = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        FanSpeedLevelView fanSpeedLevelView = (FanSpeedLevelView) findViewById(R.id.fan_speed_level_view);
        this.L = fanSpeedLevelView;
        fanSpeedLevelView.setOnItemCheckChangeListener(this);
        this.M = findViewById(R.id.divider_speed);
        this.P = findViewById(R.id.divider_sleep);
        Lh();
        Oh();
    }

    private void Oh() {
        if (this.f42286p1) {
            this.f42279g.setText(R.string.smart_action_set_temperature_to);
            this.f42280i.setText(R.string.smart_action_device_turn_off);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void Ph(boolean r6) {
        /*
            r5 = this;
            boolean r0 = r5.f42281i1
            r1 = 0
            if (r0 != 0) goto L11
            com.tplink.iot.viewmodel.iotcommon.feature.TimerViewModel r0 = r5.f42285p0
            boolean r2 = r0.f58717i
            if (r2 != 0) goto L11
            boolean r0 = r0.f58714e
            if (r0 == 0) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = r1
        L12:
            android.widget.TextView r2 = r5.f42288r
            r3 = 8
            if (r6 == 0) goto L1c
            if (r0 == 0) goto L1c
            r4 = r1
            goto L1d
        L1c:
            r4 = r3
        L1d:
            r2.setVisibility(r4)
            android.widget.ImageView r2 = r5.f42289s
            if (r6 == 0) goto L27
            if (r0 == 0) goto L27
            goto L28
        L27:
            r1 = r3
        L28:
            r2.setVisibility(r1)
            android.widget.TextView r0 = r5.f42287q
            java.lang.String r6 = r5.Kh(r6)
            r0.setText(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.common.feature.TimerKasaStyleActivity.Ph(boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Qh(int i11) {
        boolean z11 = true;
        boolean z12 = i11 == 0;
        boolean zEquals = "on".equals(this.Y);
        this.f42275c.setVisibility(z12 ? 8 : 0);
        this.f42292w.setVisibility(z12 ? 0 : 4);
        this.f42290v.setVisibility(z12 ? 0 : 4);
        Wh(z12);
        this.f42284p.setVisibility(z12 ? 8 : 0);
        this.Q.setVisibility(z12 ? 4 : 0);
        this.f42278f.setVisibility(z12 ? 0 : 8);
        this.f42293x.setVisibility(z12 ? 0 : 8);
        this.I.setEnabled(z12);
        if (!z12 && !this.f42281i1 && !this.f42285p0.f58717i) {
            z11 = false;
        }
        this.f42297z.setVisibility((z11 && zEquals) ? 0 : 8);
        if (z12) {
            this.f42292w.setMinutesOfDay(this.W / 60);
        } else {
            Ph(zEquals);
        }
    }

    private void Rh(DesiredStatesBean desiredStatesBean) {
        if (desiredStatesBean == null) {
            return;
        }
        desiredStatesBean.isTRV = this.f42286p1;
        desiredStatesBean.isFan = this.f42285p0.f58720p;
    }

    private void Sh() {
        this.M1 = new Timer();
        e eVar = new e();
        this.V1 = eVar;
        this.M1.schedule(eVar, 0L, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Th() {
        Timer timer = this.M1;
        if (timer != null) {
            timer.cancel();
            this.M1 = null;
        }
        e eVar = this.V1;
        if (eVar != null) {
            eVar.cancel();
            this.V1 = null;
        }
    }

    @SuppressLint({"CheckResult"})
    private void Uh() {
        this.f42285p0.z().observe(this, new a());
        this.f42285p0.t().observe(this, new b());
        this.f42285p0.r().observe(this, new c());
    }

    private void Vh(String str) {
        boolean z11 = this.f42285p0.f58714e || this.f42286p1;
        boolean zEquals = "on".equals(str);
        boolean z12 = z11 && zEquals;
        TimerViewModel timerViewModel = this.f42285p0;
        this.I.setVisibility((timerViewModel.f58717i || timerViewModel.f58715f) && zEquals ? 0 : 8);
        this.f42297z.setVisibility(z12 ? 0 : 8);
        this.f42279g.setBackgroundColor(this.f42295y);
        this.f42280i.setBackgroundColor(this.f42295y);
        this.L.setVisibility("speed".equals(str) ? 0 : 8);
    }

    private void Wh(boolean z11) {
        int i11 = z11 ? 0 : 8;
        this.f42279g.setVisibility(i11);
        this.f42280i.setVisibility(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Xh(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                this.f42290v.g();
                Ih(false);
                return;
            }
            this.f42290v.h();
            Ih(true);
            if (num.intValue() == -1) {
                f0.C(this, getString(R.string.operation_failed_try_again));
            } else if (num.intValue() == 10000) {
                f0.I(this, yr.e.a(EnumToolType.TIMER));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Yh(@NonNull CountdownRuleBean countdownRuleBean) {
        this.Z = countdownRuleBean;
        int delay = countdownRuleBean.getDelay();
        this.W = delay;
        this.f42292w.setMinutesOfDay(delay / 60);
        this.f42290v.setEnabled(this.W != 0);
        DesiredStatesBean formatDesiredStates = countdownRuleBean.getFormatDesiredStates();
        if (this.f42285p0.C()) {
            this.Y = (formatDesiredStates == null || !formatDesiredStates.isOn()) ? "off" : "on";
        } else {
            this.Y = "on".equals(this.Z.getAction()) ? "on" : "off";
        }
        if (formatDesiredStates != null) {
            if (this.f42285p0.f58720p) {
                boolean z11 = formatDesiredStates.getFanSpeedLevel() != 0;
                boolean zIsFanSleepModeOn = formatDesiredStates.isFanSleepModeOn();
                if (z11) {
                    this.L.setLevel(formatDesiredStates.getFanSpeedLevel());
                }
                if ((z11 || zIsFanSleepModeOn) ? false : formatDesiredStates.isOn()) {
                    this.Y = "on";
                } else if (z11) {
                    this.Y = "speed";
                    this.f42274b1 = formatDesiredStates.getFanSpeedLevel();
                } else if (zIsFanSleepModeOn) {
                    this.Y = ThingRuleGuardMode.GuardMode.SLEEP;
                } else {
                    this.Y = "off";
                }
            } else if (this.f42286p1) {
                this.Y = formatDesiredStates.isFrostProtectionOn() ? "off" : "on";
                this.f42287q.setText(getString(R.string.smart_action_set_temperature_to_temp, tr.a.e(formatDesiredStates.getTargetTemp(), formatDesiredStates.getTempUnit())));
                if (!formatDesiredStates.isFrostProtectionOn()) {
                    this.H.setTemperature(formatDesiredStates.getTargetTemp());
                    this.H.setTemperatureUnit(EnumTemperatureUnit.fromString(formatDesiredStates.getTempUnit()));
                }
            } else {
                int brightness = formatDesiredStates.isOn() ? formatDesiredStates.getBrightness() : 50;
                this.A.setBrightness(brightness);
                this.B.setBrightness(brightness);
                this.f42288r.setText(String.format("%s%%", Integer.valueOf(brightness)));
                this.f42289s.setColorFilter(ds.a.o(brightness));
            }
        }
        Mh(this.Y);
        if (!countdownRuleBean.isEnable() || !this.f42285p0.B()) {
            Qh(0);
            return;
        }
        Qh(1);
        this.f42294x1 = this.f42285p0.v() - 1;
        int iCurrentTimeMillis = (int) (this.f42294x1 - ((long) ((int) (System.currentTimeMillis() / 1000))));
        this.f42296y1 = iCurrentTimeMillis;
        this.f42277e.n(((long) iCurrentTimeMillis) * 1000, ((long) this.W) * 1000);
        Sh();
    }

    @Override // com.tplink.libbaseui.base.widget.InnerTimeSelectView.a
    public void R1() {
        int minutesOfDay = this.f42292w.getMinutesOfDay() * 60;
        this.W = minutesOfDay;
        this.f42290v.setEnabled(minutesOfDay != 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_start) {
            this.f42285p0.p(Gh());
            i.W(this.X, this.Z);
        } else if (id2 == R.id.btn_stop) {
            this.Z.setEnable(false);
            this.f42285p0.E(this.Z);
            i.Y(this.X);
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_timer_kasa_style);
        if (getIntent() != null) {
            this.X = getIntent().getStringExtra("device_id_md5");
        }
        TimerViewModel timerViewModel = (TimerViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.X)).get(TimerViewModel.class);
        this.f42285p0 = timerViewModel;
        this.f42281i1 = timerViewModel.f58715f;
        this.f42286p1 = timerViewModel.f58718k && timerViewModel.f58719o;
        Nh();
        Qh(this.f42285p0.B() ? 1 : 0);
        Uh();
        this.f42285p0.u();
        i.E();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Th();
        this.f42277e.p();
        super.onDestroy();
    }

    @Override // com.tplink.iot.devices.switches.widget.FanSpeedLevelView.a
    public void ra(int i11) {
    }

    @Override // com.tplink.iot.base.BaseLocationActivity
    public void hh() {
    }
}
