package com.tplink.iot.view.feature;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.base.BaseLocationActivity;
import com.tplink.iot.cloud.enumerate.RuleTimeType;
import com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetStatusView;
import com.tplink.iot.viewmodel.iotcommon.feature.ScheduleViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.ItemSunriseSunsetSetting;
import com.tplink.iot.widget.trv.TemperatureSeekBarLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.x;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;
import com.tplink.libbaseui.base.widget.InnerTimePicker;
import com.tplink.libbaseui.base.widget.TimeOffsetPickerDialog;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;
import com.tplink.libbaseui.base.widget.colorbulb.ColorBulbPresetStatusView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleRuleBean;
import com.tplink.libtpnetwork.robotnetwork.datamodel.PlaySelectAudioParams;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class ScheduleDetailActivity extends BaseLocationActivity implements View.OnClickListener, RadioGroup.OnCheckedChangeListener, InnerTimePicker.a, TimeOffsetPickerDialog.a, ItemSunriseSunsetSetting.b {
    private ColorBulbPresetStatusView A;
    private LightingEffectPresetStatusView B;
    private TemperatureSeekBarLayout H;
    public ScheduleViewModel I;
    private String P;
    private int Y;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f50034b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MenuItem f50035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RadioGroup f50036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RadioButton f50037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RadioButton f50038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ItemSunriseSunsetSetting f50039g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ItemSunriseSunsetSetting f50040i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f50041i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ItemSunriseSunsetSetting f50042k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f50043o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private WeekdayPickerView f50044p;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f50046p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private InnerTimePicker f50047q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f50048r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Animation f50049s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Button f50050v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f50051w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f50052x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private BulbBrightnessView f50054z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Activity f50033b = this;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f50053y = -1;
    protected ScheduleRuleBean L = new ScheduleRuleBean();
    protected ScheduleRuleBean M = new ScheduleRuleBean();
    private String Q = "on";
    private RuleTimeType W = RuleTimeType.NORMAL;
    private int X = 1;
    private int Z = 0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f50045p0 = 0;

    class a implements Observer<Integer> {

        /* JADX INFO: renamed from: com.tplink.iot.view.feature.ScheduleDetailActivity$a$a, reason: collision with other inner class name */
        class C0387a implements f0.g {
            C0387a() {
            }

            @Override // com.tplink.libbaseui.base.utils.f0.g
            public void onDismiss() {
                ScheduleDetailActivity.this.finish();
            }
        }

        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            f0.j();
            if (num != null && num.intValue() == 0) {
                ScheduleDetailActivity.this.finish();
                return;
            }
            if (num != null && num.intValue() == 10000) {
                f0.G(ScheduleDetailActivity.this, R.string.schedule_event_conflict, new C0387a());
                return;
            }
            if (num != null && num.intValue() == -1802) {
                f0.C(ScheduleDetailActivity.this.f50033b, ScheduleDetailActivity.this.getResources().getString(R.string.smart_action_add_limit_tip, Integer.valueOf(ScheduleDetailActivity.this.I.L())));
            } else if (num == null || num.intValue() != -1803) {
                f0.A(ScheduleDetailActivity.this.f50033b, R.string.operation_failed_try_again);
            } else {
                f0.C(ScheduleDetailActivity.this.f50033b, ScheduleDetailActivity.this.getResources().getString(R.string.schedule_event_conflict));
            }
        }
    }

    class b implements WeekdayPickerView.a {
        b() {
        }

        @Override // com.tplink.libbaseui.base.widget.WeekdayPickerView.a
        public void a(int i11) {
            ScheduleDetailActivity.this.Ch();
        }
    }

    class c implements Observer<Integer> {

        class a implements f0.g {
            a() {
            }

            @Override // com.tplink.libbaseui.base.utils.f0.g
            public void onDismiss() {
                ScheduleDetailActivity.this.finish();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            f0.j();
            if (num != null) {
                if (num.intValue() == 0) {
                    ScheduleDetailActivity.this.finish();
                    return;
                }
                if (num.intValue() == 10000) {
                    f0.G(ScheduleDetailActivity.this, R.string.schedule_event_conflict, new a());
                    return;
                }
                if (num.intValue() == -1012) {
                    n0.f();
                } else if (num.intValue() != -1803) {
                    f0.A(ScheduleDetailActivity.this, R.string.operation_failed_try_again);
                } else {
                    ScheduleDetailActivity scheduleDetailActivity = ScheduleDetailActivity.this;
                    f0.C(scheduleDetailActivity, scheduleDetailActivity.getResources().getString(R.string.schedule_event_conflict));
                }
            }
        }
    }

    class d implements Observer<n<ScheduleRuleBean>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(n<ScheduleRuleBean> nVar) {
            ScheduleDetailActivity.this.f50048r.clearAnimation();
            if (nVar != null && nVar.b() == 0) {
                ScheduleDetailActivity.this.finish();
                return;
            }
            ScheduleDetailActivity.this.f50048r.setVisibility(8);
            ScheduleDetailActivity.this.f50051w.setVisibility(8);
            ScheduleDetailActivity.this.f50050v.setText(ScheduleDetailActivity.this.f50033b.getResources().getString(R.string.delete));
            ScheduleDetailActivity.this.f50050v.setClickable(true);
            if (nVar == null || nVar.b() != -1012) {
                f0.A(ScheduleDetailActivity.this, R.string.operation_failed_try_again);
            } else {
                n0.f();
            }
        }
    }

    class e implements Observer<List<Integer>> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Integer> list) {
            ScheduleDetailActivity.this.f50054z.setPresets(list);
        }
    }

    class f implements Observer<List<LightStateBean>> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<LightStateBean> list) {
            ScheduleDetailActivity.this.A.setPresetList(list);
        }
    }

    class g implements WeekdayPickerView.a {
        g() {
        }

        @Override // com.tplink.libbaseui.base.widget.WeekdayPickerView.a
        public void a(int i11) {
            ScheduleDetailActivity.this.Ch();
        }
    }

    class h implements BulbBrightnessView.c {
        h() {
        }

        @Override // com.tplink.libbaseui.base.widget.BulbBrightnessView.c
        public void onChange() {
            ScheduleDetailActivity.this.Ch();
        }
    }

    class i implements ColorBulbPresetStatusView.a {
        i() {
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorBulbPresetStatusView.a
        public void W() {
            ScheduleDetailActivity.this.f50034b1 = R.id.item_auto;
            ScheduleDetailActivity scheduleDetailActivity = ScheduleDetailActivity.this;
            scheduleDetailActivity.fh(scheduleDetailActivity.P);
        }

        @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorBulbPresetStatusView.a
        public void Y1() {
            ScheduleDetailActivity.this.Ch();
        }
    }

    class j implements LightingEffectPresetStatusView.b {
        j() {
        }

        @Override // com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetStatusView.b
        public void P() {
            ScheduleDetailActivity.this.f50034b1 = R.id.item_auto;
            ScheduleDetailActivity scheduleDetailActivity = ScheduleDetailActivity.this;
            scheduleDetailActivity.fh(scheduleDetailActivity.P);
        }

        @Override // com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetStatusView.b
        public void a() {
            ScheduleDetailActivity.this.Ch();
        }
    }

    private void Ah(boolean z11) {
        MenuItem menuItem = this.f50035c;
        if (menuItem != null) {
            menuItem.setEnabled(z11);
        }
    }

    private void Bh(RuleTimeType ruleTimeType) {
        if (ruleTimeType == RuleTimeType.SUNSET) {
            this.f50040i.setChecked(true);
            this.f50039g.setChecked(false);
            this.f50042k.setChecked(false);
        } else if (ruleTimeType == RuleTimeType.SUNRISE) {
            this.f50040i.setChecked(false);
            this.f50039g.setChecked(true);
            this.f50042k.setChecked(false);
        } else {
            this.f50040i.setChecked(false);
            this.f50039g.setChecked(false);
            this.f50042k.setChecked(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ch() {
        boolean zEquals;
        if (this.X == 1) {
            return;
        }
        zh();
        if (this.L == null || this.M == null) {
            return;
        }
        qb0.a.f(PlaySelectAudioParams.TYPE_TEST, "mOriScheduleRuleBean=" + xc0.b.k(this.L));
        qb0.a.f(PlaySelectAudioParams.TYPE_TEST, "mScheduleRuleBean=" + xc0.b.k(this.M));
        boolean z11 = false;
        if (this.L.getDesiredStates() == null) {
            zEquals = this.M.getDesiredStates() == null;
        } else {
            zEquals = this.L.getDesiredStates().equals(this.M.getDesiredStates());
            qb0.a.f(PlaySelectAudioParams.TYPE_TEST, "isDesiredStatesSame=" + zEquals);
        }
        if (!zEquals || this.L.getWeekOfDays() != this.M.getWeekOfDays() || this.L.getStartTimeType() != this.M.getStartTimeType()) {
            Ah(true);
            return;
        }
        RuleTimeType startTimeType = this.L.getStartTimeType();
        RuleTimeType ruleTimeType = RuleTimeType.NORMAL;
        if ((startTimeType == ruleTimeType && this.M.getStartTimeMin() == this.L.getStartTimeMin()) || (this.L.getStartTimeType() != ruleTimeType && this.M.getTimeOffset() == this.L.getTimeOffset())) {
            z11 = true;
        }
        Ah(!z11);
    }

    private void Dh() {
        ScheduleViewModel scheduleViewModel = this.I;
        if (scheduleViewModel.f58689w) {
            this.B.setVisibility(0);
            return;
        }
        if (this.f50041i1) {
            this.A.setVisibility(0);
        } else if (scheduleViewModel.f58686r) {
            this.f50054z.setVisibility(0);
        } else if (this.f50046p1) {
            this.H.setVisibility(0);
        }
    }

    private void Eh() {
        this.f50047q.setVisibility(this.W == RuleTimeType.NORMAL ? 0 : 8);
        Bh(this.W);
        Kh(this.W);
    }

    private void Fh() {
        if (this.f50046p1) {
            this.f50037e.setText(R.string.smart_action_set_temperature_to);
            this.f50038f.setText(R.string.smart_action_device_turn_off);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh(List list) {
        if (list != null) {
            this.B.r(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hh(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice instanceof IoTSubDevice) {
            IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTBaseDevice;
            this.H.setTemperatureRange(ioTSubDevice.getMinControlTemp(), ioTSubDevice.getMaxControlTemp(), ioTSubDevice.getEnumTempUnit());
        }
    }

    public static void Ih(Context context, ScheduleRuleBean scheduleRuleBean, String str) {
        Intent intent = new Intent(context, (Class<?>) ScheduleDetailActivity.class);
        intent.putExtra("device_id_md5", str);
        if (scheduleRuleBean != null) {
            intent.putExtra("SCHEDULE_ITEM", scheduleRuleBean);
            intent.putExtra("plug_page_mode", 2);
        } else {
            intent.putExtra("plug_page_mode", 1);
        }
        context.startActivity(intent);
    }

    private void Jh(ScheduleRuleBean scheduleRuleBean) {
        boolean zIsActionOn;
        if (scheduleRuleBean == null) {
            return;
        }
        this.L.cloneOther(scheduleRuleBean);
        Lh(this.L.getDesiredStates());
        RuleTimeType startTimeType = scheduleRuleBean.getStartTimeType();
        this.W = startTimeType;
        if (startTimeType == RuleTimeType.SUNRISE) {
            this.Z = scheduleRuleBean.getTimeOffset();
        } else if (startTimeType == RuleTimeType.SUNSET) {
            this.f50045p0 = scheduleRuleBean.getTimeOffset();
        }
        this.f50044p.setWeekDay(scheduleRuleBean.getWeekOfDays());
        this.f50044p.setOnWeekPickClick(new b());
        int iF = this.I.F(scheduleRuleBean.getStartTimeMin());
        this.Y = iF;
        if (this.W == RuleTimeType.NORMAL) {
            this.f50047q.setMinuteOfDay(iF);
        } else {
            this.f50047q.setMinuteOfDay(uv.a.a() + 2);
        }
        DesiredStatesBean desiredStates = scheduleRuleBean.getDesiredStates();
        if (desiredStates == null) {
            zIsActionOn = scheduleRuleBean.isActionOn();
        } else if (this.f50046p1) {
            zIsActionOn = !desiredStates.isFrostProtectionOn();
            if (zIsActionOn) {
                this.H.setTemperature(desiredStates.getTargetTemp());
                this.H.setTemperatureUnit(EnumTemperatureUnit.fromString(desiredStates.getTempUnit()));
            }
        } else {
            zIsActionOn = desiredStates.isOn();
            if (zIsActionOn) {
                this.f50054z.setBrightness(desiredStates.getBrightness());
                this.A.setDesiredStates(desiredStates);
                this.B.setDesiredStates(desiredStates);
            } else {
                this.f50054z.setBrightness(50);
                this.A.setDesiredStates(null);
                this.B.setDesiredStates(null);
            }
        }
        this.Q = zIsActionOn ? "on" : "off";
        Nh(zIsActionOn);
        this.f50036d.check(zIsActionOn ? R.id.turn_on_rb : R.id.turn_off_rb);
        Eh();
    }

    private void Kh(RuleTimeType ruleTimeType) {
        if (ruleTimeType == RuleTimeType.SUNSET) {
            this.f50040i.setOffset(y.q(this.f50033b, this.f50045p0));
        } else if (ruleTimeType == RuleTimeType.SUNRISE) {
            this.f50039g.setOffset(y.q(this.f50033b, this.Z));
        }
    }

    private void Lh(DesiredStatesBean desiredStatesBean) {
        if (desiredStatesBean == null) {
            return;
        }
        desiredStatesBean.isTRV = this.f50046p1;
    }

    private void Mh() {
        if (this.X == 1) {
            this.I.I().observe(this, new a());
        } else {
            this.I.J().observe(this, new c());
            this.I.M().observe(this, new d());
        }
        this.I.B().observe(this, new e());
        this.I.C().observe(this, new f());
        this.I.H().observe(this, new Observer() { // from class: ev.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f75431a.Gh((List) obj);
            }
        });
        this.I.O().observe(this, new Observer() { // from class: ev.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f75432a.Hh((LocalIoTBaseDevice) obj);
            }
        });
    }

    private void Nh(boolean z11) {
        boolean z12 = z11 && (this.I.f58686r || this.f50046p1);
        this.f50043o.setVisibility(z12 ? 0 : 8);
        this.f50052x.setVisibility(z12 ? 8 : 0);
        if (z12) {
            this.f50037e.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_white_bottom_shadow_padding_start));
            this.f50038f.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_white_top_shadow_padding_start));
        } else {
            this.f50037e.setBackgroundColor(this.f50053y);
            this.f50038f.setBackgroundColor(this.f50053y);
        }
    }

    private void initView() {
        setToolbarTitle(getString(this.X == 1 ? R.string.plug_add_schedule : R.string.plug_edit_schedule));
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        this.f50048r = (ImageView) findViewById(R.id.iv_delete_loading);
        this.f50051w = findViewById(R.id.view_delete_cover);
        this.f50049s = AnimationUtils.loadAnimation(this, R.anim.anim_common_roate);
        this.f50052x = findViewById(R.id.divider_rb_off_above);
        WeekdayPickerView weekdayPickerView = (WeekdayPickerView) findViewById(R.id.weekday_picker_view);
        this.f50044p = weekdayPickerView;
        weekdayPickerView.setDescriptionVisibility(true);
        this.f50044p.setWeekDay(BR.liveTagVisible);
        this.f50044p.setOnWeekPickClick(new g());
        this.f50043o = findViewById(R.id.fl_desire);
        this.f50053y = ContextCompat.getColor(this, R.color.white);
        BulbBrightnessView bulbBrightnessView = (BulbBrightnessView) findViewById(R.id.brightness_setting_view);
        this.f50054z = bulbBrightnessView;
        bulbBrightnessView.setOnProgressBarChangeListener(new h());
        ColorBulbPresetStatusView colorBulbPresetStatusView = (ColorBulbPresetStatusView) findViewById(R.id.preset_picker_view);
        this.A = colorBulbPresetStatusView;
        colorBulbPresetStatusView.setFragmentManager(getSupportFragmentManager());
        if (this.X == 1) {
            this.A.setDesiredStates(null);
        }
        this.A.setOnPresetStatusListener(new i());
        this.A.setDeviceIdMD5(this.P);
        this.A.setAutoViewVisible(this.I.f58688v);
        this.A.i(this.I.A());
        this.A.getHeaderTextView().setBackgroundColor(this.f50053y);
        LightingEffectPresetStatusView lightingEffectPresetStatusView = (LightingEffectPresetStatusView) findViewById(R.id.lighting_effect_preset_view);
        this.B = lightingEffectPresetStatusView;
        lightingEffectPresetStatusView.setFragmentManager(getSupportFragmentManager());
        this.B.setDeviceIdMD5(this.P);
        this.B.setOnPresetStatusChangedListener(new j());
        this.B.setAutoLightViewVisible(this.I.f58688v);
        this.B.setAutoLightMode(this.I.A());
        if (this.X == 1) {
            this.B.setDesiredStates(null);
        }
        this.B.getMSetLightingTv().setBackgroundColor(this.f50053y);
        TemperatureSeekBarLayout temperatureSeekBarLayout = (TemperatureSeekBarLayout) findViewById(R.id.temperature_seekbar_layout);
        this.H = temperatureSeekBarLayout;
        temperatureSeekBarLayout.setOnProgressBarChangeListener(new TemperatureSeekBarLayout.d() { // from class: ev.a
            @Override // com.tplink.iot.widget.trv.TemperatureSeekBarLayout.d
            public final void onChange() {
                this.f75430a.Ch();
            }
        });
        this.H.setHeaderTextViewVisible(false);
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.rg_turn_radio);
        this.f50036d = radioGroup;
        radioGroup.setOnCheckedChangeListener(this);
        this.f50037e = (RadioButton) findViewById(R.id.turn_on_rb);
        this.f50038f = (RadioButton) findViewById(R.id.turn_off_rb);
        InnerTimePicker innerTimePicker = (InnerTimePicker) findViewById(R.id.inner_time_select_view);
        this.f50047q = innerTimePicker;
        innerTimePicker.setOnTimePickerChangeListener(this);
        Button button = (Button) findViewById(R.id.btn_delete);
        this.f50050v = button;
        if (this.X == 1) {
            button.setVisibility(8);
            int iA = uv.a.a() + 2;
            this.Y = iA;
            this.f50047q.setMinuteOfDay(iA);
        } else {
            button.setVisibility(0);
            this.f50050v.setOnClickListener(this);
        }
        this.f50039g = (ItemSunriseSunsetSetting) findViewById(R.id.item_sunrise);
        this.f50040i = (ItemSunriseSunsetSetting) findViewById(R.id.item_sunset);
        this.f50042k = (ItemSunriseSunsetSetting) findViewById(R.id.item_custom);
        this.f50039g.setOnClickListener(this);
        this.f50040i.setOnClickListener(this);
        this.f50042k.setOnClickListener(this);
        this.f50039g.setOnOffsetSettingClickListener(this);
        this.f50040i.setOnOffsetSettingClickListener(this);
        this.f50042k.setOnOffsetSettingClickListener(this);
        if (!so.a.l(this.P)) {
            this.f50039g.setVisibility(8);
            this.f50040i.setVisibility(8);
        }
        ScheduleViewModel scheduleViewModel = this.I;
        this.f50041i1 = scheduleViewModel.f58687s;
        this.f50046p1 = scheduleViewModel.f58690x && scheduleViewModel.f58691y;
        Dh();
        Fh();
        Nh(this.f50036d.getCheckedRadioButtonId() == R.id.turn_on_rb);
    }

    @Override // com.tplink.libbaseui.base.widget.TimeOffsetPickerDialog.a
    public void I5(TimeOffsetPickerDialog timeOffsetPickerDialog, int i11) {
        if (TextUtils.equals(timeOffsetPickerDialog.getTag(), "tag_sunrise_offset")) {
            this.Z = i11;
            this.W = RuleTimeType.SUNRISE;
            this.f50039g.setOffset(y.q(this.f50033b, i11));
        } else if (TextUtils.equals(timeOffsetPickerDialog.getTag(), "tag_sunset_offset")) {
            this.f50045p0 = i11;
            this.W = RuleTimeType.SUNSET;
            this.f50040i.setOffset(y.q(this.f50033b, i11));
        }
        Ch();
    }

    @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
    public void R1() {
        this.Y = this.f50047q.getMinutesOfDay();
        Ch();
    }

    @Override // com.tplink.iot.base.BaseLocationActivity
    public void hh() {
        if (kh(this.P)) {
            int i11 = this.f50034b1;
            if (i11 != R.id.item_auto) {
                onClick(i11 == R.id.item_sunrise ? this.f50039g : i11 == R.id.item_sunset ? this.f50040i : this.f50042k);
            } else {
                this.A.f();
                this.B.j();
            }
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
            Nh(z11);
            this.Q = z11 ? "on" : "off";
        }
        Ch();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_delete /* 2131362413 */:
                this.f50048r.setVisibility(0);
                this.f50050v.setText("");
                this.f50050v.setClickable(false);
                this.f50051w.setVisibility(0);
                this.f50048r.startAnimation(this.f50049s);
                this.I.V(this.M);
                break;
            case R.id.item_custom /* 2131364701 */:
                this.W = RuleTimeType.NORMAL;
                Eh();
                Ch();
                break;
            case R.id.item_sunrise /* 2131364869 */:
                if (kh(this.P)) {
                    this.W = RuleTimeType.SUNRISE;
                } else {
                    this.W = RuleTimeType.NORMAL;
                    this.f50034b1 = R.id.item_sunrise;
                    fh(this.P);
                }
                Eh();
                Ch();
                break;
            case R.id.item_sunset /* 2131364872 */:
                if (kh(this.P)) {
                    this.W = RuleTimeType.SUNSET;
                } else {
                    this.W = RuleTimeType.NORMAL;
                    this.f50034b1 = R.id.item_sunset;
                    fh(this.P);
                }
                Eh();
                Ch();
                break;
        }
    }

    @Override // com.tplink.iot.base.BaseLocationActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_schedule_add_or_edit);
        if (getIntent() != null) {
            this.X = getIntent().getIntExtra("plug_page_mode", 1);
            this.P = getIntent().getStringExtra("device_id_md5");
        }
        this.I = (ScheduleViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.P)).get(ScheduleViewModel.class);
        initView();
        Eh();
        Mh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_plug_schedule_add_or_edit, menu);
        this.f50035c = menu.findItem(R.id.plug_schedule_add_edit);
        if (this.X != 1) {
            Ah(false);
            ScheduleRuleBean scheduleRuleBean = (ScheduleRuleBean) getIntent().getSerializableExtra("SCHEDULE_ITEM");
            this.M = scheduleRuleBean;
            Jh(scheduleRuleBean);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.iot.widget.ItemSunriseSunsetSetting.b
    public void onOffsetSettingClick(View view) {
        if (view.getId() == R.id.item_sunrise) {
            x.c(getSupportFragmentManager(), this.Z, this, "tag_sunrise_offset");
        } else if (view.getId() == R.id.item_sunset) {
            x.c(getSupportFragmentManager(), this.f50045p0, this, "tag_sunset_offset");
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.plug_schedule_add_edit) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.X == 1) {
            f0.w(this);
            ScheduleRuleBean scheduleRuleBeanZh = zh();
            this.I.u(scheduleRuleBeanZh);
            this.I.T(this.P, scheduleRuleBeanZh);
        } else {
            f0.w(this);
            ScheduleRuleBean scheduleRuleBeanZh2 = zh();
            this.I.w(scheduleRuleBeanZh2);
            this.I.T(this.P, scheduleRuleBeanZh2);
        }
        return true;
    }

    public ScheduleRuleBean zh() {
        this.M.setEnable(true);
        RuleTimeType ruleTimeType = this.W;
        if (ruleTimeType == null || ruleTimeType == RuleTimeType.NONE) {
            this.W = RuleTimeType.NORMAL;
        }
        this.M.setStartTimeType(this.W);
        RuleTimeType ruleTimeType2 = this.W;
        if (ruleTimeType2 == RuleTimeType.SUNRISE) {
            this.M.setTimeOffset(this.Z);
        } else if (ruleTimeType2 == RuleTimeType.SUNSET) {
            this.M.setTimeOffset(this.f50045p0);
        } else {
            this.M.setStartTimeMin(this.I.D(this.f50047q.getMinutesOfDay()));
        }
        this.M.setWeekOfDays((byte) this.f50044p.getWeekDay());
        this.M.setRepeat(this.f50044p.getWeekDay() != 0);
        if (this.I.Q()) {
            DesiredStatesBean desiredStatesBean = new DesiredStatesBean();
            Lh(desiredStatesBean);
            boolean zEquals = "on".equals(this.Q);
            if (this.f50046p1) {
                desiredStatesBean.setFrostProtectionOn(!zEquals);
                if (zEquals) {
                    desiredStatesBean.setTargetTemp(this.H.getTemperature());
                    desiredStatesBean.setTempUnit(this.H.getMTempUnit().getValue());
                }
            } else {
                desiredStatesBean.setOn(zEquals);
                if (zEquals) {
                    ScheduleViewModel scheduleViewModel = this.I;
                    if (scheduleViewModel.f58689w) {
                        DesiredStatesBean desiredStates = this.B.getDesiredStates();
                        desiredStatesBean.setLightingEffectData(desiredStates.getLightingEffectData());
                        desiredStatesBean.setHue(desiredStates.getHue());
                        desiredStatesBean.setSaturation(desiredStates.getSaturation());
                        desiredStatesBean.setBrightness(desiredStates.getBrightness());
                        desiredStatesBean.setColorTemp(desiredStates.getColorTemp());
                        desiredStatesBean.setAuto(desiredStates.isAuto());
                        desiredStatesBean.setAutoMode(desiredStates.getAutoMode());
                    } else if (this.f50041i1) {
                        DesiredStatesBean desireStates = this.A.getDesireStates();
                        if (desireStates != null) {
                            desiredStatesBean.setBrightness(desireStates.getBrightness());
                            desiredStatesBean.setColorTemp(desireStates.getColorTemp());
                            desiredStatesBean.setSaturation(desireStates.getSaturation());
                            desiredStatesBean.setHue(desireStates.getHue());
                            desiredStatesBean.setAuto(desireStates.isAuto());
                            desiredStatesBean.setAutoMode(desireStates.getAutoMode());
                        }
                    } else if (scheduleViewModel.f58686r) {
                        desiredStatesBean.setBrightness(this.f50054z.getBrightness());
                    }
                }
            }
            this.M.setDesiredStates(desiredStatesBean);
        } else {
            this.M.setStartAction(this.Q);
        }
        return this.M;
    }
}
