package com.tplink.iot.view.feature;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.base.BaseLocationActivity;
import com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetStatusView;
import com.tplink.iot.viewmodel.iotcommon.feature.TimerViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.TemperatureSeekBarLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;
import com.tplink.libbaseui.base.widget.InnerTimeSelectView;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libbaseui.base.widget.colorbulb.ColorBulbPresetStatusView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CountdownRuleBean;
import java.util.Formatter;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import uo.i;

/* JADX INFO: loaded from: classes5.dex */
public class TimerActivity extends BaseLocationActivity implements View.OnClickListener, InnerTimeSelectView.a, ColorBulbPresetStatusView.a {
    private Button A;
    private CountdownRuleBean L;
    private TimerViewModel M;
    private boolean P;
    private boolean Q;
    private int X;
    private Timer Y;
    private g Z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f50092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f50093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RadioGroup f50094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RadioButton f50095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RadioButton f50096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinearLayout f50097g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f50098i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f50099k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TPRefreshableButton2 f50100o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private InnerTimeSelectView f50101p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f50102q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f50103r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f50105v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private BulbBrightnessView f50106w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ColorBulbPresetStatusView f50107x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private LightingEffectPresetStatusView f50108y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TemperatureSeekBarLayout f50109z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f50104s = -1;
    private int B = 300;
    private String H = null;
    private String I = "on";
    private long W = 0;

    class a implements Observer<Integer> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            TimerActivity.this.bi(num);
        }
    }

    class b implements Observer<CountdownRuleBean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CountdownRuleBean countdownRuleBean) {
            if (countdownRuleBean != null && !TextUtils.isEmpty(countdownRuleBean.getId())) {
                TimerActivity.this.ci(countdownRuleBean);
                return;
            }
            TimerActivity timerActivity = TimerActivity.this;
            timerActivity.I = !timerActivity.M.w() ? "on" : "off";
            TimerActivity timerActivity2 = TimerActivity.this;
            timerActivity2.Nh("on".equals(timerActivity2.I));
            TimerActivity.this.Uh(0);
        }
    }

    class c implements Observer<List<Integer>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Integer> list) {
            TimerActivity.this.f50106w.setPresets(list);
        }
    }

    class d implements Observer<List<LightStateBean>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<LightStateBean> list) {
            TimerActivity.this.f50107x.setPresetList(list);
        }
    }

    class e implements RadioGroup.OnCheckedChangeListener {
        e() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i11) {
            TimerActivity.this.Ih(i11 == R.id.turn_on_rb);
        }
    }

    class g extends TimerTask {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                TimerActivity timerActivity = TimerActivity.this;
                timerActivity.X = (int) (timerActivity.W - ((long) iCurrentTimeMillis));
                if (TimerActivity.this.X < 0) {
                    TimerActivity.this.L.setEnable(false);
                    TimerActivity.this.Xh();
                    TimerActivity.this.Uh(0);
                } else {
                    TextView textView = TimerActivity.this.f50093c;
                    TimerActivity timerActivity2 = TimerActivity.this;
                    textView.setText(timerActivity2.Kh(timerActivity2.X));
                }
            }
        }

        g() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            TimerActivity.this.runOnUiThread(new a());
        }
    }

    private CountdownRuleBean Hh() {
        if (this.L == null) {
            this.L = new CountdownRuleBean();
        }
        if (this.M.C()) {
            DesiredStatesBean desiredStatesBean = new DesiredStatesBean();
            Vh(desiredStatesBean);
            if (this.Q) {
                boolean zEquals = "on".equals(this.I);
                desiredStatesBean.setFrostProtectionOn(!zEquals);
                if (zEquals) {
                    desiredStatesBean.setTargetTemp(this.f50109z.getTemperature());
                    desiredStatesBean.setTempUnit(this.f50109z.getMTempUnit().getValue());
                }
            } else {
                desiredStatesBean.setOn("on".equals(this.I));
                TimerViewModel timerViewModel = this.M;
                if (timerViewModel.f58717i) {
                    DesiredStatesBean desiredStates = this.f50108y.getDesiredStates();
                    desiredStatesBean.setLightingEffectData(desiredStates.getLightingEffectData());
                    desiredStatesBean.setBrightness(desiredStates.getBrightness());
                    desiredStatesBean.setColorTemp(desiredStates.getColorTemp());
                    desiredStatesBean.setSaturation(desiredStates.getSaturation());
                    desiredStatesBean.setHue(desiredStates.getHue());
                    desiredStatesBean.setAuto(desiredStates.isAuto());
                    desiredStatesBean.setAutoMode(desiredStates.getAutoMode());
                } else if (timerViewModel.f58715f) {
                    DesiredStatesBean desireStates = this.f50107x.getDesireStates();
                    if (desireStates != null) {
                        desiredStatesBean.setBrightness(desireStates.getBrightness());
                        desiredStatesBean.setColorTemp(desireStates.getColorTemp());
                        desiredStatesBean.setSaturation(desireStates.getSaturation());
                        desiredStatesBean.setHue(desireStates.getHue());
                        desiredStatesBean.setAuto(desireStates.isAuto());
                        desiredStatesBean.setAutoMode(desireStates.getAutoMode());
                    }
                } else if (timerViewModel.f58714e) {
                    desiredStatesBean.setBrightness(this.f50106w.getBrightness());
                }
            }
            this.L.setDesiredStates(desiredStatesBean.toMap());
            this.L.setFormatDesiredStates(desiredStatesBean);
        } else {
            this.L.setAction(this.I);
        }
        this.L.setId(null);
        this.L.setDelay(this.B);
        this.L.setRemain(this.B);
        this.L.setEnable(true);
        return this.L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ih(boolean z11) {
        this.I = z11 ? "on" : "off";
        Zh(z11);
    }

    private void Jh(boolean z11) {
        this.f50095e.setEnabled(z11);
        this.f50096f.setEnabled(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Kh(int i11) {
        Formatter formatter = new Formatter();
        int i12 = i11 / 3600;
        if (i12 < 10) {
            formatter.format(TimeModel.NUMBER_FORMAT, 0);
        }
        formatter.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i12));
        formatter.format("%s", SSLClient.COLON);
        int i13 = (i11 / 60) % 60;
        if (i13 < 10) {
            formatter.format(TimeModel.NUMBER_FORMAT, 0);
        }
        formatter.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i13));
        formatter.format("%s", SSLClient.COLON);
        int i14 = i11 % 60;
        if (i14 < 10) {
            formatter.format(TimeModel.NUMBER_FORMAT, 0);
        }
        formatter.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i14));
        String string = formatter.toString();
        formatter.close();
        return string;
    }

    private String Lh(boolean z11) {
        if (this.Q) {
            return z11 ? this.f50098i.getText().toString() : getString(R.string.smart_action_device_turn_off);
        }
        return getString(z11 ? R.string.turn_device_on : R.string.turn_device_off);
    }

    private void Mh() {
        TimerViewModel timerViewModel = this.M;
        if (timerViewModel.f58717i) {
            this.f50108y.setVisibility(0);
            return;
        }
        if (timerViewModel.f58715f) {
            this.f50107x.setVisibility(0);
        } else if (timerViewModel.f58714e) {
            this.f50106w.setVisibility(0);
        } else if (this.Q) {
            this.f50109z.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Nh(boolean z11) {
        this.f50095e.setChecked(z11);
        this.f50096f.setChecked(!z11);
        Zh(z11);
    }

    private void Oh() {
        setToolbarTitle(getString(R.string.plug_timer));
        this.f50092b = findViewById(R.id.layout_timer_active);
        this.f50093c = (TextView) findViewById(R.id.tv_remain_time);
        InnerTimeSelectView innerTimeSelectView = (InnerTimeSelectView) findViewById(R.id.inner_time_select_view);
        this.f50101p = innerTimeSelectView;
        innerTimeSelectView.a(true);
        this.f50101p.setMinutesOfDay(this.B / 60);
        this.f50101p.setOnTimePickerChangeListener(this);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.rg_turn_radio);
        this.f50094d = radioGroup;
        radioGroup.setOnCheckedChangeListener(new e());
        this.f50095e = (RadioButton) findViewById(R.id.turn_on_rb);
        this.f50096f = (RadioButton) findViewById(R.id.turn_off_rb);
        this.f50106w = (BulbBrightnessView) findViewById(R.id.brightness_setting_view);
        this.f50102q = findViewById(R.id.divider_rb_on);
        this.f50103r = findViewById(R.id.divider_rb_off);
        this.f50104s = ContextCompat.getColor(this, R.color.white);
        ColorBulbPresetStatusView colorBulbPresetStatusView = (ColorBulbPresetStatusView) findViewById(R.id.preset_picker_view);
        this.f50107x = colorBulbPresetStatusView;
        colorBulbPresetStatusView.setFragmentManager(getSupportFragmentManager());
        this.f50107x.setOnPresetStatusListener(this);
        this.f50107x.setDeviceIdMD5(this.H);
        this.f50107x.i(this.M.q());
        this.f50107x.getHeaderTextView().setBackgroundColor(this.f50104s);
        this.f50105v = findViewById(R.id.fl_desire);
        LightingEffectPresetStatusView lightingEffectPresetStatusView = (LightingEffectPresetStatusView) findViewById(R.id.lighting_effect_preset_view);
        this.f50108y = lightingEffectPresetStatusView;
        lightingEffectPresetStatusView.setFragmentManager(getSupportFragmentManager());
        this.f50108y.setDeviceIdMD5(this.H);
        this.f50108y.setAutoLightViewVisible(this.M.f58716g);
        this.f50108y.setAutoLightMode(this.M.q());
        this.f50108y.setOnPresetStatusChangedListener(new f());
        this.f50108y.getMSetLightingTv().setBackgroundColor(this.f50104s);
        TemperatureSeekBarLayout temperatureSeekBarLayout = (TemperatureSeekBarLayout) findViewById(R.id.temperature_seekbar_layout);
        this.f50109z = temperatureSeekBarLayout;
        temperatureSeekBarLayout.setHeaderTextViewVisible(false);
        this.f50097g = (LinearLayout) findViewById(R.id.rg_turn_tx);
        this.f50098i = (TextView) findViewById(R.id.device_status_tv);
        this.f50099k = (TextView) findViewById(R.id.target_status_tv);
        TPRefreshableButton2 tPRefreshableButton2 = (TPRefreshableButton2) findViewById(R.id.btn_start);
        this.f50100o = tPRefreshableButton2;
        tPRefreshableButton2.setOnClickListener(this);
        this.f50100o.setEnabled(this.B != 0);
        Button button = (Button) findViewById(R.id.btn_stop);
        this.A = button;
        button.setOnClickListener(this);
        Mh();
        Ph();
    }

    private void Ph() {
        if (this.Q) {
            this.f50095e.setText(R.string.smart_action_set_temperature_to);
            this.f50096f.setText(R.string.smart_action_device_turn_off);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Qh(List list) {
        if (list != null) {
            this.f50108y.r(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Rh(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTSubDevice) {
            IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTBaseDevice;
            this.f50109z.setTemperatureRange(ioTSubDevice.getMinControlTemp(), ioTSubDevice.getMaxControlTemp(), ioTSubDevice.getEnumTempUnit());
        }
    }

    public static void Sh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) TimerActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void Th(boolean r6) {
        /*
            r5 = this;
            boolean r0 = r5.P
            r1 = 0
            if (r0 != 0) goto L11
            com.tplink.iot.viewmodel.iotcommon.feature.TimerViewModel r0 = r5.M
            boolean r2 = r0.f58717i
            if (r2 != 0) goto L11
            boolean r0 = r0.f58714e
            if (r0 == 0) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = r1
        L12:
            android.widget.TextView r2 = r5.f50099k
            if (r6 == 0) goto L1a
            if (r0 == 0) goto L1a
            r0 = r1
            goto L1c
        L1a:
            r0 = 8
        L1c:
            r2.setVisibility(r0)
            android.widget.TextView r0 = r5.f50098i
            java.lang.String r2 = r5.Lh(r6)
            r0.setText(r2)
            boolean r0 = r5.Q
            r2 = 2131690998(0x7f0f05f6, float:1.9011055E38)
            r3 = 0
            if (r0 == 0) goto L47
            if (r6 == 0) goto L3e
            android.content.res.Resources r0 = r5.getResources()
            r2 = 2131690185(0x7f0f02c9, float:1.9009406E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.res.ResourcesCompat.getDrawable(r0, r2, r3)
            goto L5d
        L3e:
            android.content.res.Resources r0 = r5.getResources()
            android.graphics.drawable.Drawable r0 = androidx.core.content.res.ResourcesCompat.getDrawable(r0, r2, r3)
            goto L5d
        L47:
            if (r6 == 0) goto L55
            android.content.res.Resources r0 = r5.getResources()
            r2 = 2131690999(0x7f0f05f7, float:1.9011057E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.res.ResourcesCompat.getDrawable(r0, r2, r3)
            goto L5d
        L55:
            android.content.res.Resources r0 = r5.getResources()
            android.graphics.drawable.Drawable r0 = androidx.core.content.res.ResourcesCompat.getDrawable(r0, r2, r3)
        L5d:
            if (r0 == 0) goto L6a
            int r2 = r0.getMinimumWidth()
            int r4 = r0.getMinimumHeight()
            r0.setBounds(r1, r1, r2, r4)
        L6a:
            boolean r2 = n00.a.d(r5)
            if (r2 == 0) goto L76
            android.widget.TextView r2 = r5.f50098i
            r2.setCompoundDrawables(r3, r3, r0, r3)
            goto L7b
        L76:
            android.widget.TextView r2 = r5.f50098i
            r2.setCompoundDrawables(r0, r3, r3, r3)
        L7b:
            r0 = 2131362356(0x7f0a0234, float:1.834449E38)
            android.view.View r0 = r5.findViewById(r0)
            if (r6 == 0) goto L85
            goto L86
        L85:
            r1 = 4
        L86:
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.feature.TimerActivity.Th(boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Uh(int i11) {
        boolean z11 = true;
        boolean z12 = i11 == 0;
        boolean zEquals = "on".equals(this.I);
        this.f50092b.setVisibility(z12 ? 4 : 0);
        this.f50101p.setVisibility(z12 ? 0 : 4);
        this.f50100o.setVisibility(z12 ? 0 : 4);
        ai(z12);
        this.f50097g.setVisibility(z12 ? 8 : 0);
        this.A.setVisibility(z12 ? 4 : 0);
        this.f50107x.setEnable(z12);
        this.f50108y.setViewEnabled(z12);
        if (z12) {
            this.f50107x.setDesiredStates(null);
            this.f50108y.setDesiredStates(null);
        }
        if (!z12 && !this.P && !this.M.f58717i) {
            z11 = false;
        }
        this.f50105v.setVisibility((z11 && zEquals) ? 0 : 8);
        if (z12) {
            this.f50101p.setMinutesOfDay(this.B / 60);
        } else {
            Th(zEquals);
        }
    }

    private void Vh(DesiredStatesBean desiredStatesBean) {
        if (desiredStatesBean == null) {
            return;
        }
        desiredStatesBean.isTRV = this.Q;
    }

    private void Wh() {
        this.Y = new Timer();
        g gVar = new g();
        this.Z = gVar;
        this.Y.schedule(gVar, 0L, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Xh() {
        Timer timer = this.Y;
        if (timer != null) {
            timer.cancel();
            this.Y = null;
        }
        g gVar = this.Z;
        if (gVar != null) {
            gVar.cancel();
            this.Z = null;
        }
    }

    @SuppressLint({"CheckResult"})
    private void Yh() {
        this.M.z().observe(this, new a());
        this.M.t().observe(this, new b());
        this.M.r().observe(this, new c());
        this.M.s().observe(this, new d());
        this.M.y().observe(this, new Observer() { // from class: ev.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f75434a.Qh((List) obj);
            }
        });
        this.M.A().observe(this, new Observer() { // from class: ev.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f75435a.Rh((LocalIoTBaseDevice) obj);
            }
        });
    }

    private void Zh(boolean z11) {
        boolean z12 = (this.M.f58714e || this.Q) && z11;
        this.f50105v.setVisibility(z12 ? 0 : 8);
        this.f50102q.setVisibility(z12 ? 8 : 0);
        if (z12) {
            this.f50095e.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_white_bottom_shadow_padding_start));
            this.f50096f.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_white_top_shadow_padding_start));
        } else {
            this.f50095e.setBackgroundColor(this.f50104s);
            this.f50096f.setBackgroundColor(this.f50104s);
        }
    }

    private void ai(boolean z11) {
        int i11 = z11 ? 0 : 8;
        this.f50095e.setVisibility(i11);
        this.f50096f.setVisibility(i11);
        this.f50103r.setVisibility(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bi(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                this.f50100o.g();
                Jh(false);
                return;
            }
            this.f50100o.h();
            Jh(true);
            if (num.intValue() == -1) {
                f0.C(this, getString(R.string.operation_failed_try_again));
            } else if (num.intValue() == 10000) {
                f0.F(this, R.string.schedule_event_conflict);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ci(@NonNull CountdownRuleBean countdownRuleBean) {
        this.L = countdownRuleBean;
        int delay = countdownRuleBean.getDelay();
        this.B = delay;
        this.f50101p.setMinutesOfDay(delay / 60);
        this.f50100o.setEnabled(this.B != 0);
        DesiredStatesBean formatDesiredStates = countdownRuleBean.getFormatDesiredStates();
        if (this.M.C()) {
            this.I = (formatDesiredStates == null || !formatDesiredStates.isOn()) ? "off" : "on";
        } else {
            this.I = "on".equals(this.L.getAction()) ? "on" : "off";
        }
        if (formatDesiredStates != null) {
            if (this.Q) {
                this.I = formatDesiredStates.isFrostProtectionOn() ? "off" : "on";
                this.f50098i.setText(getString(R.string.smart_action_set_temperature_to_temp, tr.a.e(formatDesiredStates.getTargetTemp(), formatDesiredStates.getTempUnit())));
                if (!formatDesiredStates.isFrostProtectionOn()) {
                    this.f50109z.setTemperature(formatDesiredStates.getTargetTemp());
                    this.f50109z.setTemperatureUnit(EnumTemperatureUnit.fromString(formatDesiredStates.getTempUnit()));
                }
            } else {
                int brightness = formatDesiredStates.isOn() ? formatDesiredStates.getBrightness() : 50;
                this.f50106w.setBrightness(brightness);
                this.f50099k.setText(String.format("%d%%", Integer.valueOf(brightness)));
                if (formatDesiredStates.isOn()) {
                    this.f50108y.setDesiredStates(formatDesiredStates);
                    this.f50107x.setDesiredStates(formatDesiredStates);
                } else {
                    this.f50108y.setDesiredStates(null);
                    this.f50107x.setDesiredStates(null);
                }
            }
        }
        Nh("on".equals(this.I));
        if (!countdownRuleBean.isEnable() || !this.M.B()) {
            Uh(0);
            return;
        }
        Uh(1);
        this.W = this.M.v();
        Wh();
    }

    @Override // com.tplink.libbaseui.base.widget.InnerTimeSelectView.a
    public void R1() {
        int minutesOfDay = this.f50101p.getMinutesOfDay() * 60;
        this.B = minutesOfDay;
        this.f50100o.setEnabled(minutesOfDay != 0);
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorBulbPresetStatusView.a
    public void W() {
        fh(this.H);
    }

    @Override // com.tplink.iot.base.BaseLocationActivity
    public void hh() {
        this.f50107x.f();
        this.f50108y.j();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_start) {
            this.M.p(Hh());
            i.W(this.H, this.L);
        } else if (id2 == R.id.btn_stop) {
            this.L.setEnable(false);
            this.M.E(this.L);
            i.Y(this.H);
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_timer);
        if (getIntent() != null) {
            this.H = getIntent().getStringExtra("device_id_md5");
        }
        TimerViewModel timerViewModel = (TimerViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.H)).get(TimerViewModel.class);
        this.M = timerViewModel;
        this.P = timerViewModel.f58715f;
        this.Q = timerViewModel.f58718k && timerViewModel.f58719o;
        Oh();
        Uh(this.M.B() ? 1 : 0);
        Yh();
        this.M.u();
        i.E();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Xh();
        super.onDestroy();
    }

    class f implements LightingEffectPresetStatusView.b {
        f() {
        }

        @Override // com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetStatusView.b
        public void P() {
            TimerActivity timerActivity = TimerActivity.this;
            timerActivity.fh(timerActivity.H);
        }

        @Override // com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetStatusView.b
        public void a() {
        }
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorBulbPresetStatusView.a
    public void Y1() {
    }
}
