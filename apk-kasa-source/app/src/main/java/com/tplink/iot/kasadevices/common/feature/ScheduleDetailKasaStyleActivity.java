package com.tplink.iot.kasadevices.common.feature;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.base.BaseLocationActivity;
import com.tplink.iot.cloud.bean.thing.common.ThingRuleGuardMode;
import com.tplink.iot.cloud.enumerate.RuleTimeType;
import com.tplink.iot.devices.switches.widget.FanSpeedLevelView;
import com.tplink.iot.kasadevices.common.utils.EnumToolType;
import com.tplink.iot.viewmodel.iotcommon.feature.ScheduleViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.TemperatureSeekBarLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleRuleBean;
import com.tplink.libtpnetwork.robotnetwork.datamodel.PlaySelectAudioParams;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes4.dex */
public class ScheduleDetailKasaStyleActivity extends BaseLocationActivity implements View.OnClickListener, RadioGroup.OnCheckedChangeListener, TimePickerSlidingPanelTapoStyle.a, TimePickerSlidingPanelTapoStyle.d, TimePickerSlidingPanelTapoStyle.b, TimePickerSlidingPanelTapoStyle.c, FanSpeedLevelView.a {
    private BulbBrightnessView2 A;
    private TemperatureSeekBarLayout B;
    private View H;
    private FanSpeedLevelView I;
    private View L;
    private View M;
    private boolean M1;
    public ScheduleViewModel P;
    private String X;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private TextView f42213b1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MenuItem f42215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RadioGroup f42216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RadioButton f42217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RadioButton f42218g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RadioButton f42219i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RadioButton f42221k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TimePickerSlidingPanelTapoStyle f42222o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f42223p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TextView f42224p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f42225p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private WeekdayPickerView f42226q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f42227r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Animation f42228s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Button f42229v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f42231w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f42232x;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f42235y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private BulbBrightnessView f42236z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Activity f42212b = this;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f42214c = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f42234y = -1;
    protected ScheduleRuleBean Q = new ScheduleRuleBean();
    protected ScheduleRuleBean W = new ScheduleRuleBean();
    private String Y = "on";
    private RuleTimeType Z = RuleTimeType.NORMAL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private int f42220i1 = 1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private int f42230v1 = 0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f42233x1 = 0;
    private DesiredStatesBean V1 = new DesiredStatesBean();

    class a implements Observer<Integer> {

        /* JADX INFO: renamed from: com.tplink.iot.kasadevices.common.feature.ScheduleDetailKasaStyleActivity$a$a, reason: collision with other inner class name */
        class C0377a implements f0.g {
            C0377a() {
            }

            @Override // com.tplink.libbaseui.base.utils.f0.g
            public void onDismiss() {
                ScheduleDetailKasaStyleActivity.this.finish();
            }
        }

        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            f0.j();
            if (num != null && num.intValue() == 0) {
                ScheduleDetailKasaStyleActivity.this.finish();
                return;
            }
            if (num != null && num.intValue() == 10000) {
                f0.J(ScheduleDetailKasaStyleActivity.this, yr.e.a(EnumToolType.SCHEDULE), new C0377a());
                return;
            }
            if (num != null && num.intValue() == -1802) {
                f0.C(ScheduleDetailKasaStyleActivity.this.f42212b, ScheduleDetailKasaStyleActivity.this.getResources().getString(R.string.smart_action_add_limit_tip, Integer.valueOf(ScheduleDetailKasaStyleActivity.this.P.L())));
            } else if (num == null || num.intValue() != -1803) {
                f0.A(ScheduleDetailKasaStyleActivity.this.f42212b, R.string.operation_failed_try_again);
            } else {
                f0.C(ScheduleDetailKasaStyleActivity.this.f42212b, ScheduleDetailKasaStyleActivity.this.getResources().getString(R.string.schedule_event_conflict));
            }
        }
    }

    class b implements Observer<Integer> {

        class a implements f0.g {
            a() {
            }

            @Override // com.tplink.libbaseui.base.utils.f0.g
            public void onDismiss() {
                ScheduleDetailKasaStyleActivity.this.finish();
            }
        }

        b() {
        }

        @Override // androidx.lifecycle.Observer
        @SuppressLint({"StringFormatMatches"})
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            f0.j();
            if (num != null) {
                if (num.intValue() == 0) {
                    ScheduleDetailKasaStyleActivity.this.finish();
                    return;
                }
                if (num.intValue() == 10000) {
                    f0.J(ScheduleDetailKasaStyleActivity.this, yr.e.a(EnumToolType.SCHEDULE), new a());
                    return;
                }
                if (num.intValue() == -1012) {
                    n0.f();
                } else if (num.intValue() != -1803) {
                    f0.A(ScheduleDetailKasaStyleActivity.this, R.string.operation_failed_try_again);
                } else {
                    ScheduleDetailKasaStyleActivity scheduleDetailKasaStyleActivity = ScheduleDetailKasaStyleActivity.this;
                    f0.C(scheduleDetailKasaStyleActivity, scheduleDetailKasaStyleActivity.getResources().getString(R.string.schedule_event_conflict));
                }
            }
        }
    }

    class c implements Observer<n<ScheduleRuleBean>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(n<ScheduleRuleBean> nVar) {
            ScheduleDetailKasaStyleActivity.this.f42227r.clearAnimation();
            if (nVar != null && nVar.b() == 0) {
                ScheduleDetailKasaStyleActivity.this.finish();
                return;
            }
            ScheduleDetailKasaStyleActivity.this.f42227r.setVisibility(8);
            ScheduleDetailKasaStyleActivity.this.f42231w.setVisibility(8);
            ScheduleDetailKasaStyleActivity.this.f42229v.setText(ScheduleDetailKasaStyleActivity.this.f42212b.getResources().getString(R.string.schedule_delete));
            ScheduleDetailKasaStyleActivity.this.f42229v.setClickable(true);
            if (nVar == null || nVar.b() != -1012) {
                f0.A(ScheduleDetailKasaStyleActivity.this, R.string.operation_failed_try_again);
            } else {
                n0.f();
            }
        }
    }

    class d implements Observer<List<Integer>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Integer> list) {
            ScheduleDetailKasaStyleActivity.this.f42236z.setPresets(list);
            if (list.isEmpty()) {
                ScheduleDetailKasaStyleActivity.this.A.setDefaultPresets();
            } else {
                ScheduleDetailKasaStyleActivity.this.A.setPresets(list);
            }
        }
    }

    class e implements Observer<List<LightStateBean>> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<LightStateBean> list) {
            if (list == null || list.isEmpty() || !yr.a.a(ScheduleDetailKasaStyleActivity.this.V1)) {
                return;
            }
            ScheduleDetailKasaStyleActivity.this.Mh(list.get(0));
        }
    }

    class f implements WeekdayPickerView.a {
        f() {
        }

        @Override // com.tplink.libbaseui.base.widget.WeekdayPickerView.a
        public void a(int i11) {
            ScheduleDetailKasaStyleActivity.this.Bh();
        }
    }

    class g implements BulbBrightnessView.c {
        g() {
        }

        @Override // com.tplink.libbaseui.base.widget.BulbBrightnessView.c
        public void onChange() {
            ScheduleDetailKasaStyleActivity.this.Bh();
        }
    }

    class h implements BulbBrightnessView2.c {
        h() {
        }

        @Override // com.tplink.libbaseui.base.widget.BulbBrightnessView2.c
        public void onChange() {
            ScheduleDetailKasaStyleActivity.this.Bh();
        }
    }

    class i implements WeekdayPickerView.a {
        i() {
        }

        @Override // com.tplink.libbaseui.base.widget.WeekdayPickerView.a
        public void a(int i11) {
            ScheduleDetailKasaStyleActivity.this.Bh();
        }
    }

    private void Ah(boolean z11) {
        MenuItem menuItem = this.f42215d;
        if (menuItem != null) {
            menuItem.setEnabled(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bh() {
        boolean zEquals;
        if (this.f42220i1 == 1) {
            return;
        }
        zh();
        if (this.Q == null || this.W == null) {
            return;
        }
        qb0.a.f(PlaySelectAudioParams.TYPE_TEST, "mOriScheduleRuleBean=" + xc0.b.k(this.Q));
        qb0.a.f(PlaySelectAudioParams.TYPE_TEST, "mScheduleRuleBean=" + xc0.b.k(this.W));
        boolean z11 = false;
        if (this.Q.getDesiredStates() == null) {
            zEquals = this.W.getDesiredStates() == null;
        } else {
            zEquals = this.Q.getDesiredStates().equals(this.W.getDesiredStates());
            qb0.a.f(PlaySelectAudioParams.TYPE_TEST, "isDesiredStatesSame=" + zEquals);
        }
        if (!zEquals || this.Q.getWeekOfDays() != this.W.getWeekOfDays() || this.Q.getStartTimeType() != this.W.getStartTimeType()) {
            Ah(true);
            return;
        }
        RuleTimeType startTimeType = this.Q.getStartTimeType();
        RuleTimeType ruleTimeType = RuleTimeType.NORMAL;
        if ((startTimeType == ruleTimeType && this.W.getStartTimeMin() == this.Q.getStartTimeMin()) || (this.Q.getStartTimeType() != ruleTimeType && this.W.getTimeOffset() == this.Q.getTimeOffset())) {
            z11 = true;
        }
        Ah(!z11);
    }

    private void Ch() {
        ScheduleViewModel scheduleViewModel = this.P;
        if (scheduleViewModel.f58689w || this.f42235y1) {
            this.H.setVisibility(0);
            return;
        }
        if (scheduleViewModel.f58686r) {
            if (scheduleViewModel.P()) {
                this.A.setVisibility(0);
                this.f42236z.setVisibility(8);
                return;
            } else {
                this.A.setVisibility(8);
                this.f42236z.setVisibility(0);
                return;
            }
        }
        if (this.M1) {
            this.B.setVisibility(0);
        } else if (scheduleViewModel.A) {
            this.f42219i.setVisibility(0);
            this.f42221k.setVisibility(0);
            this.L.setVisibility(0);
            this.M.setVisibility(0);
        }
    }

    private void Dh() {
        if (this.M1) {
            this.f42217f.setText(R.string.smart_action_set_temperature_to);
            this.f42218g.setText(R.string.smart_action_device_turn_off);
        }
    }

    private boolean Eh() {
        return !this.P.P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTSubDevice) {
            IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTBaseDevice;
            this.B.setTemperatureRange(ioTSubDevice.getMinControlTemp(), ioTSubDevice.getMaxControlTemp(), ioTSubDevice.getEnumTempUnit());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh(List list) {
        if (list == null || list.isEmpty() || !yr.a.a(this.V1)) {
            return;
        }
        Mh((LightStateBean) list.get(0));
    }

    public static void Hh(Context context, ScheduleRuleBean scheduleRuleBean, String str) {
        Intent intent = new Intent(context, (Class<?>) ScheduleDetailKasaStyleActivity.class);
        intent.putExtra("device_id_md5", str);
        if (scheduleRuleBean != null) {
            intent.putExtra("SCHEDULE_ITEM", scheduleRuleBean);
            intent.putExtra("plug_page_mode", 2);
        } else {
            intent.putExtra("plug_page_mode", 1);
        }
        context.startActivity(intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0128  */
    @android.annotation.SuppressLint({"SetTextI18n"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void Ih(com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleRuleBean r9) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.common.feature.ScheduleDetailKasaStyleActivity.Ih(com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleRuleBean):void");
    }

    private void Jh(DesiredStatesBean desiredStatesBean) {
        if (desiredStatesBean == null) {
            return;
        }
        desiredStatesBean.isTRV = this.M1;
        desiredStatesBean.isFan = this.P.A;
    }

    private void Kh() {
        if (this.f42220i1 == 1) {
            this.P.I().observe(this, new a());
        } else {
            this.P.J().observe(this, new b());
            this.P.M().observe(this, new c());
        }
        this.P.B().observe(this, new d());
        this.P.O().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.feature.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f42321a.Fh((LocalIoTBaseDevice) obj);
            }
        });
        this.P.H().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.common.feature.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f42322a.Gh((List) obj);
            }
        });
        this.P.C().observe(this, new e());
    }

    private void Lh(DesiredStatesBean desiredStatesBean) {
        this.V1.setLightingEffectData(desiredStatesBean.getLightingEffectData());
        this.V1.setHue(desiredStatesBean.getHue());
        this.V1.setSaturation(desiredStatesBean.getSaturation());
        this.V1.setBrightness(desiredStatesBean.getBrightness());
        this.V1.setColorTemp(desiredStatesBean.getColorTemp());
        this.V1.setAuto(desiredStatesBean.isAuto());
        this.V1.setAutoMode(desiredStatesBean.getAutoMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mh(LightStateBean lightStateBean) {
        this.V1.setLightingEffectData(lightStateBean.getLightingEffectData());
        this.V1.setHue(lightStateBean.getHue());
        this.V1.setSaturation(lightStateBean.getSaturation());
        this.V1.setBrightness(lightStateBean.getBrightness());
        this.V1.setColorTemp(lightStateBean.getColorTemp());
    }

    private void Nh(String str) {
        boolean zEquals = "on".equals(str);
        ScheduleViewModel scheduleViewModel = this.P;
        boolean z11 = zEquals && (scheduleViewModel.f58686r || this.M1);
        boolean z12 = (scheduleViewModel.f58689w || scheduleViewModel.f58687s) && zEquals;
        this.f42223p.setVisibility(z11 ? 0 : 8);
        this.H.setVisibility(z12 ? 0 : 8);
        this.f42217f.setBackgroundColor(this.f42234y);
        this.f42218g.setBackgroundColor(this.f42234y);
        this.I.setVisibility("speed".equals(str) ? 0 : 8);
    }

    @SuppressLint({"SetTextI18n"})
    private void initView() {
        setToolbarTitle(getString(this.f42220i1 == 1 ? R.string.schedule_new_schedule : R.string.plug_edit_schedule));
        setNavigationIcon(2131235159);
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        this.f42227r = (ImageView) findViewById(R.id.iv_delete_loading);
        this.f42231w = findViewById(R.id.view_delete_cover);
        this.f42228s = AnimationUtils.loadAnimation(this, R.anim.anim_common_roate);
        this.f42232x = findViewById(R.id.divider_rb_off_above);
        WeekdayPickerView weekdayPickerView = (WeekdayPickerView) findViewById(R.id.weekday_picker_view);
        this.f42226q = weekdayPickerView;
        weekdayPickerView.setDescriptionVisibility(Eh());
        this.f42226q.setWeekDay(BR.liveTagVisible);
        this.f42226q.setOnWeekPickClick(new f());
        this.f42223p = findViewById(R.id.fl_desire);
        this.f42234y = ContextCompat.getColor(this, R.color.white);
        BulbBrightnessView bulbBrightnessView = (BulbBrightnessView) findViewById(R.id.brightness_setting_view);
        this.f42236z = bulbBrightnessView;
        bulbBrightnessView.setOnProgressBarChangeListener(new g());
        BulbBrightnessView2 bulbBrightnessView2 = (BulbBrightnessView2) findViewById(R.id.brightness_setting_kasa_view);
        this.A = bulbBrightnessView2;
        bulbBrightnessView2.setOnProgressBarChangeListener(new h());
        TemperatureSeekBarLayout temperatureSeekBarLayout = (TemperatureSeekBarLayout) findViewById(R.id.temperature_seekbar_layout);
        this.B = temperatureSeekBarLayout;
        temperatureSeekBarLayout.setOnProgressBarChangeListener(new TemperatureSeekBarLayout.d() { // from class: com.tplink.iot.kasadevices.common.feature.c
            @Override // com.tplink.iot.widget.trv.TemperatureSeekBarLayout.d
            public final void onChange() {
                this.f42320a.Bh();
            }
        });
        this.B.setHeaderTextViewVisible(false);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.rg_turn_radio);
        this.f42216e = radioGroup;
        radioGroup.setOnCheckedChangeListener(this);
        int i11 = R.id.turn_on_rb;
        this.f42217f = (RadioButton) findViewById(R.id.turn_on_rb);
        this.f42218g = (RadioButton) findViewById(R.id.turn_off_rb);
        this.f42219i = (RadioButton) findViewById(R.id.speed_level_rb);
        this.f42221k = (RadioButton) findViewById(R.id.sleep_mode_rb);
        this.f42224p0 = (TextView) findViewById(R.id.selected_time_option_display);
        this.f42213b1 = (TextView) findViewById(R.id.selected_time_display);
        TimePickerSlidingPanelTapoStyle timePickerSlidingPanelTapoStyle = (TimePickerSlidingPanelTapoStyle) findViewById(R.id.time_picker_panel);
        this.f42222o = timePickerSlidingPanelTapoStyle;
        timePickerSlidingPanelTapoStyle.e(true, true, this.W, this, this, this, this, false);
        int iB = uv.a.b();
        this.f42225p1 = iB;
        this.f42222o.setTpTime(iB);
        Button button = (Button) findViewById(R.id.btn_delete);
        this.f42229v = button;
        if (this.f42220i1 == 1) {
            button.setVisibility(8);
            this.f42224p0.setText(getString(R.string.custom_time));
            this.f42213b1.setText(y.a(this, this.f42225p1));
        } else {
            button.setVisibility(0);
            this.f42229v.setOnClickListener(this);
        }
        View viewFindViewById = findViewById(R.id.item_light_settings);
        this.H = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        FanSpeedLevelView fanSpeedLevelView = (FanSpeedLevelView) findViewById(R.id.fan_speed_level_view);
        this.I = fanSpeedLevelView;
        fanSpeedLevelView.setOnItemCheckChangeListener(this);
        this.L = findViewById(R.id.divider_speed);
        this.M = findViewById(R.id.divider_sleep);
        ScheduleViewModel scheduleViewModel = this.P;
        this.f42235y1 = scheduleViewModel.f58687s;
        this.M1 = scheduleViewModel.f58690x && scheduleViewModel.f58691y;
        Ch();
        Dh();
        boolean zIsDeviceOn = this.P.B.isDeviceOn();
        String str = !zIsDeviceOn ? "on" : "off";
        this.Y = str;
        Nh(str);
        RadioGroup radioGroup2 = this.f42216e;
        if (zIsDeviceOn) {
            i11 = R.id.turn_off_rb;
        }
        radioGroup2.check(i11);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle.c
    @SuppressLint({"SetTextI18n"})
    public void D4(int i11) {
        this.f42233x1 = i11;
        if (this.Z != RuleTimeType.SUNSET) {
            return;
        }
        this.f42213b1.setText(y.r(this, i11));
        Bh();
    }

    @Override // com.tplink.iot.base.BaseLocationActivity
    public void hh() {
        kh(this.X);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle.d
    public void me(int i11) {
        this.f42225p1 = this.f42222o.getMinutes();
        if (this.Z != RuleTimeType.NORMAL) {
            return;
        }
        this.f42224p0.setText(getString(R.string.custom_time));
        this.f42213b1.setText(y.a(this, i11));
        Bh();
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle.b
    @SuppressLint({"SetTextI18n"})
    public void ng(int i11) {
        this.f42230v1 = i11;
        if (this.Z != RuleTimeType.SUNRISE) {
            return;
        }
        this.f42213b1.setText(y.r(this, i11));
        Bh();
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 16 && i12 == -1) {
            DesiredStatesBean desiredStatesBean = new DesiredStatesBean();
            if (intent != null && intent.getExtras() != null && intent.getExtras().containsKey("desire_state")) {
                desiredStatesBean = (DesiredStatesBean) intent.getSerializableExtra("desire_state");
            }
            this.V1.setLightingEffectData(desiredStatesBean.getLightingEffectData());
            this.V1.setHue(desiredStatesBean.getHue());
            this.V1.setSaturation(desiredStatesBean.getSaturation());
            this.V1.setBrightness(desiredStatesBean.getBrightness());
            this.V1.setColorTemp(desiredStatesBean.getColorTemp());
            this.V1.setAuto(desiredStatesBean.isAuto());
            this.V1.setAutoMode(desiredStatesBean.getAutoMode());
            Bh();
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        View viewFindViewById = radioGroup.findViewById(i11);
        if (viewFindViewById == null || !viewFindViewById.isPressed()) {
            return;
        }
        if (radioGroup.getId() == R.id.rg_turn_radio) {
            boolean z11 = i11 == R.id.turn_on_rb;
            boolean z12 = i11 == R.id.speed_level_rb;
            boolean z13 = i11 == R.id.sleep_mode_rb;
            if (z11) {
                this.Y = "on";
            } else if (z12) {
                this.Y = "speed";
            } else if (z13) {
                this.Y = ThingRuleGuardMode.GuardMode.SLEEP;
            } else {
                this.Y = "off";
            }
            Nh(this.Y);
        }
        Bh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_delete) {
            return;
        }
        this.f42227r.setVisibility(0);
        this.f42229v.setText("");
        this.f42229v.setClickable(false);
        this.f42231w.setVisibility(0);
        this.f42227r.startAnimation(this.f42228s);
        this.P.V(this.W);
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() != null) {
            this.f42220i1 = getIntent().getIntExtra("plug_page_mode", 1);
            this.X = getIntent().getStringExtra("device_id_md5");
        }
        this.P = (ScheduleViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.X)).get(ScheduleViewModel.class);
        setContentView(R.layout.activity_schedule_add_or_edit_old_kasa_style);
        initView();
        Kh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_plug_schedule_add_or_edit, menu);
        this.f42215d = menu.findItem(R.id.plug_schedule_add_edit);
        if (this.f42220i1 != 1) {
            Ah(false);
            ScheduleRuleBean scheduleRuleBean = (ScheduleRuleBean) getIntent().getSerializableExtra("SCHEDULE_ITEM");
            this.W = scheduleRuleBean;
            Ih(scheduleRuleBean);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.plug_schedule_add_edit) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.f42220i1 == 1) {
            f0.w(this);
            ScheduleRuleBean scheduleRuleBeanZh = zh();
            this.P.u(scheduleRuleBeanZh);
            this.P.S(this.X, scheduleRuleBeanZh);
        } else {
            f0.w(this);
            ScheduleRuleBean scheduleRuleBeanZh2 = zh();
            this.P.w(scheduleRuleBeanZh2);
            this.P.T(this.X, scheduleRuleBeanZh2);
        }
        return true;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle.a
    @SuppressLint({"SetTextI18n"})
    public void r9(@NonNull RuleTimeType ruleTimeType) {
        this.Z = ruleTimeType;
        Bh();
        if (ruleTimeType == RuleTimeType.NORMAL) {
            this.f42224p0.setText(getString(R.string.custom_time));
            this.f42213b1.setText(y.a(this, this.f42222o.getMinutes()));
            return;
        }
        if (ruleTimeType == RuleTimeType.SUNRISE) {
            fh(this.X);
            this.f42224p0.setText(getString(R.string.sunrise));
            int offsetMins = this.f42222o.getOffsetMins();
            this.f42230v1 = offsetMins;
            this.f42213b1.setText(y.r(this, offsetMins));
            return;
        }
        fh(this.X);
        this.f42224p0.setText(getString(R.string.sunset));
        int offsetMins2 = this.f42222o.getOffsetMins();
        this.f42233x1 = offsetMins2;
        this.f42213b1.setText(y.r(this, offsetMins2));
    }

    @Override // com.tplink.iot.devices.switches.widget.FanSpeedLevelView.a
    public void ra(int i11) {
        Bh();
    }

    public ScheduleRuleBean zh() {
        boolean z11 = true;
        this.W.setEnable(true);
        RuleTimeType ruleTimeType = this.Z;
        if (ruleTimeType == null || ruleTimeType == RuleTimeType.NONE) {
            this.Z = RuleTimeType.NORMAL;
        }
        this.W.setStartTimeType(this.Z);
        RuleTimeType ruleTimeType2 = this.Z;
        if (ruleTimeType2 == RuleTimeType.SUNRISE) {
            this.W.setTimeOffset(this.f42230v1);
        } else if (ruleTimeType2 == RuleTimeType.SUNSET) {
            this.W.setTimeOffset(this.f42233x1);
        } else {
            this.W.setStartTimeMin(this.P.D(this.f42225p1));
        }
        this.W.setWeekOfDays((byte) this.f42226q.getWeekDay());
        this.W.setRepeat(this.f42226q.getWeekDay() != 0);
        if (this.P.Q()) {
            DesiredStatesBean desiredStatesBean = new DesiredStatesBean();
            Jh(desiredStatesBean);
            boolean zEquals = "on".equals(this.Y);
            if (this.P.A) {
                boolean zEquals2 = "speed".equals(this.Y);
                boolean zEquals3 = ThingRuleGuardMode.GuardMode.SLEEP.equals(this.Y);
                desiredStatesBean.setFanSleepModeOn(zEquals3);
                if (!zEquals && !zEquals2 && !zEquals3) {
                    z11 = false;
                }
                desiredStatesBean.setOn(z11);
                if (zEquals2) {
                    desiredStatesBean.setFanSpeedLevel(this.I.getLevel());
                }
            } else if (this.M1) {
                desiredStatesBean.setFrostProtectionOn(!zEquals);
                if (zEquals) {
                    desiredStatesBean.setTargetTemp(this.B.getTemperature());
                    desiredStatesBean.setTempUnit(this.B.getMTempUnit().getValue());
                }
            } else {
                desiredStatesBean.setOn(zEquals);
                if (zEquals) {
                    ScheduleViewModel scheduleViewModel = this.P;
                    if (scheduleViewModel.f58689w) {
                        desiredStatesBean.setLightingEffectData(this.V1.getLightingEffectData());
                        desiredStatesBean.setHue(this.V1.getHue());
                        desiredStatesBean.setSaturation(this.V1.getSaturation());
                        desiredStatesBean.setBrightness(this.V1.getBrightness());
                        desiredStatesBean.setColorTemp(this.V1.getColorTemp());
                        desiredStatesBean.setAuto(this.V1.isAuto());
                        desiredStatesBean.setAutoMode(this.V1.getAutoMode());
                    } else if (this.f42235y1) {
                        desiredStatesBean.setBrightness(this.V1.getBrightness());
                        desiredStatesBean.setColorTemp(this.V1.getColorTemp());
                        desiredStatesBean.setSaturation(this.V1.getSaturation());
                        desiredStatesBean.setHue(this.V1.getHue());
                        desiredStatesBean.setAuto(this.V1.isAuto());
                        desiredStatesBean.setAutoMode(this.V1.getAutoMode());
                    } else if (scheduleViewModel.f58686r) {
                        desiredStatesBean.setBrightness(this.f42236z.getBrightness());
                        desiredStatesBean.setBrightness(this.A.getBrightness());
                    }
                }
            }
            this.W.setDesiredStates(desiredStatesBean);
        } else {
            this.W.setStartAction(this.Y);
        }
        return this.W;
    }
}
