package com.tplink.iot.kasadevices.tapoplug.view.ledcontrol;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.ui.NumberSeekBarPlus;
import com.tplink.hellotp.util.z;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.iotplug.LedStatusViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.BrightnessConfigBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedNightModeBean;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import g80.v;

/* JADX INFO: loaded from: classes4.dex */
public class TapoLedStatusV2KasaStyleActivity extends BaseActivity implements View.OnClickListener, TPRadioButton.a {
    private LedStatusViewModel A;
    private boolean H;
    private String I;
    private String L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RadioGroup f45125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPRadioButton f45126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPRadioButton f45127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPRadioButton f45128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ItemSettingLayout2 f45129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ItemSettingLayout2 f45130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ItemSettingLayout2 f45131g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ItemSettingLayout2 f45132i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ItemSettingLayout2 f45133k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private NumberSeekBarPlus f45134o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private NumberSeekBarPlus f45135p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private NumberSeekBarPlus f45136q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f45137r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f45138s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f45139v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f45140w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f45141x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private LedNightModeBean f45142y = new LedNightModeBean();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private LedInfoBean f45143z = new LedInfoBean();
    private boolean B = false;

    class d implements Observer<LedInfoBean> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LedInfoBean ledInfoBean) {
            TapoLedStatusV2KasaStyleActivity.this.yh(ledInfoBean);
        }
    }

    class e implements Observer<Integer> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            f0.j();
            if (num != null && num.intValue() == -1012) {
                n0.f();
            } else {
                if (num == null || num.intValue() != -1) {
                    return;
                }
                TapoLedStatusV2KasaStyleActivity tapoLedStatusV2KasaStyleActivity = TapoLedStatusV2KasaStyleActivity.this;
                f0.C(tapoLedStatusV2KasaStyleActivity, tapoLedStatusV2KasaStyleActivity.getString(R.string.common_operation_failed));
            }
        }
    }

    private void lh() {
        this.I = "always";
        this.f45143z.setLedRule("always");
        this.L = "overall";
        BrightnessConfigBean brightnessConfigBean = new BrightnessConfigBean();
        brightnessConfigBean.setBrightnessType("overall");
        brightnessConfigBean.setOverallBrightness(50);
        this.f45143z.setBriConfig(brightnessConfigBean);
        mh();
        this.f45143z.setNightMode(this.f45142y);
    }

    private void mh() {
        if (th(this.f45142y)) {
            return;
        }
        this.f45142y.setNightModeType("custom");
        this.f45142y.setStartTime(Integer.valueOf(this.A.q(1200)));
        this.f45142y.setEndTime(Integer.valueOf(this.A.q(420)));
    }

    private LedInfoBean nh() {
        LedInfoBean ledInfoBean = new LedInfoBean();
        ledInfoBean.setLedRule(this.I);
        BrightnessConfigBean brightnessConfigBean = new BrightnessConfigBean();
        if (!TextUtils.equals(this.I, "never")) {
            if (this.L.equals("scheduled")) {
                brightnessConfigBean.setBrightnessType("scheduled");
                brightnessConfigBean.setDayBrightness(Integer.valueOf(this.f45135p.getNumber()));
                brightnessConfigBean.setNightBrightness(Integer.valueOf(this.f45136q.getNumber()));
            } else {
                brightnessConfigBean.setBrightnessType("overall");
                brightnessConfigBean.setOverallBrightness(Integer.valueOf(this.f45134o.getNumber()));
            }
            ledInfoBean.setBriConfig(brightnessConfigBean);
            mh();
            if (TextUtils.equals(this.f45142y.getNightModeType(), "custom")) {
                this.f45142y.setSunriseOffset(null);
                this.f45142y.setSunsetOffset(null);
            } else {
                this.f45142y.setStartTime(null);
                this.f45142y.setEndTime(null);
            }
            ledInfoBean.setNightMode(this.f45142y);
        }
        return ledInfoBean;
    }

    private String oh(String str, String str2, int i11, int i12) {
        StringBuilder sb2;
        if (i11 > i12) {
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

    private int ph(String str) {
        return TextUtils.equals(str, "never") ? R.id.turn_off_rb : TextUtils.equals(str, CurrentSmartMode.AUTO_MODE) ? R.id.auto_rb : R.id.always_on_rb;
    }

    private void qh() {
        lh();
        if (TextUtils.equals("custom", this.f45142y.getNightModeType())) {
            int iR = this.A.r(this.f45142y.getStartTime().intValue());
            int iR2 = this.A.r(this.f45142y.getEndTime().intValue());
            this.f45133k.setRightAnnotationTv(oh(y.a(this, iR), y.a(this, iR2), iR, iR2));
        } else {
            if (!TextUtils.equals("sunrise_sunset", this.f45142y.getNightModeType())) {
                this.f45133k.setRightAnnotationTv(getString(R.string.always_off));
                return;
            }
            LedStatusViewModel ledStatusViewModel = this.A;
            z.Companion companion = z.INSTANCE;
            this.f45133k.setRightAnnotationTv(oh(getString(R.string.sunset), getString(R.string.sunrise), ledStatusViewModel.r(companion.g(this.f45142y.getSunsetOffset())), this.A.r(companion.c(this.f45142y.getSunriseOffset()))));
        }
    }

    private void rh(NumberSeekBarPlus numberSeekBarPlus) {
        numberSeekBarPlus.setActivated(true);
        numberSeekBarPlus.d(true);
        numberSeekBarPlus.setDisplayMode(0);
        numberSeekBarPlus.setMinValue(1);
        numberSeekBarPlus.setMaxValue(100);
        numberSeekBarPlus.setMyPadding(0, 14, 0, 0);
    }

    private void sh() {
        setToolbarTitle(getString(R.string.led_status_title));
        this.f45125a = (RadioGroup) findViewById(R.id.rg_led_rule);
        this.f45126b = (TPRadioButton) findViewById(R.id.always_on_rb);
        this.f45127c = (TPRadioButton) findViewById(R.id.turn_off_rb);
        this.f45128d = (TPRadioButton) findViewById(R.id.auto_rb);
        this.f45126b.setOnCheckedChangeListener(this);
        this.f45127c.setOnCheckedChangeListener(this);
        this.f45128d.setOnCheckedChangeListener(this);
        this.f45140w = findViewById(R.id.layout_brightness_setting);
        this.f45129e = (ItemSettingLayout2) findViewById(R.id.item_brightness_setting);
        this.f45130f = (ItemSettingLayout2) findViewById(R.id.item_overall_brightness);
        this.f45131g = (ItemSettingLayout2) findViewById(R.id.item_daytime_brightness);
        this.f45132i = (ItemSettingLayout2) findViewById(R.id.item_night_brightness);
        this.f45133k = (ItemSettingLayout2) findViewById(R.id.item_night_time);
        this.f45130f.setRightAnnotationColor(ContextCompat.getColor(this, R.color.blue_robins_egg));
        this.f45131g.setRightAnnotationColor(ContextCompat.getColor(this, R.color.blue_robins_egg));
        this.f45132i.setRightAnnotationColor(ContextCompat.getColor(this, R.color.blue_robins_egg));
        this.f45129e.setOnClickListener(this);
        this.f45130f.setOnClickListener(this);
        this.f45131g.setOnClickListener(this);
        this.f45132i.setOnClickListener(this);
        this.f45133k.setOnClickListener(this);
        this.f45134o = (NumberSeekBarPlus) findViewById(R.id.overall_brightness_picker);
        this.f45135p = (NumberSeekBarPlus) findViewById(R.id.daytime_brightness_picker);
        this.f45136q = (NumberSeekBarPlus) findViewById(R.id.night_brightness_picker);
        this.f45137r = findViewById(R.id.overall_brightness_picker_divider);
        this.f45138s = findViewById(R.id.daytime_brightness_picker_divider);
        this.f45139v = findViewById(R.id.night_brightness_picker_divider);
        rh(this.f45134o);
        rh(this.f45135p);
        rh(this.f45136q);
        this.f45134o.setOnSeekBarChangeListener(new a());
        this.f45135p.setOnSeekBarChangeListener(new b());
        this.f45136q.setOnSeekBarChangeListener(new c());
        this.f45134o.setNumber(50);
        this.f45135p.setNumber(80);
        this.f45136q.setNumber(25);
    }

    private boolean th(LedNightModeBean ledNightModeBean) {
        return ledNightModeBean != null && ("custom".equals(ledNightModeBean.getNightModeType()) || "sunrise_sunset".equals(ledNightModeBean.getNightModeType()));
    }

    public static void uh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) TapoLedStatusV2KasaStyleActivity.class);
        intent.putExtra("device_id_md5", str);
        activity.startActivity(intent);
    }

    private void vh(View view) {
        if (view.getVisibility() == 0) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
    }

    private boolean wh(String str) {
        return !TextUtils.equals(str, "never");
    }

    private void xh() {
        this.A.s().observe(this, new d());
        this.A.u().observe(this, new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yh(LedInfoBean ledInfoBean) {
        if (ledInfoBean != null) {
            this.f45143z = ledInfoBean;
            this.I = ledInfoBean.getLedRule();
            this.f45125a.check(ph(ledInfoBean.getLedRule()));
            this.f45140w.setVisibility(wh(ledInfoBean.getLedRule()) ? 0 : 8);
            BrightnessConfigBean briConfig = ledInfoBean.getBriConfig();
            if (briConfig != null) {
                if ("scheduled".equals(briConfig.getBrightnessType())) {
                    this.L = "scheduled";
                    this.f45129e.setRightAnnotationTv(getString(R.string.text_scheduled));
                    int iA = v.a(ledInfoBean.getBriConfig().getDayBrightness(), 80);
                    int iA2 = v.a(ledInfoBean.getBriConfig().getNightBrightness(), 25);
                    this.f45130f.setVisibility(8);
                    this.f45134o.setVisibility(8);
                    this.f45137r.setVisibility(8);
                    this.f45131g.setVisibility(0);
                    this.f45138s.setVisibility(0);
                    this.f45131g.setRightAnnotationTv(iA + "%");
                    this.f45135p.setNumber(iA);
                    this.f45132i.setVisibility(0);
                    this.f45139v.setVisibility(0);
                    this.f45132i.setRightAnnotationTv(iA2 + "%");
                    this.f45136q.setNumber(iA2);
                    this.f45133k.setVisibility(0);
                } else {
                    this.L = "overall";
                    this.f45129e.setRightAnnotationTv(getString(R.string.text_constant));
                    int iA3 = v.a(ledInfoBean.getBriConfig().getOverallBrightness(), 50);
                    this.f45130f.setVisibility(0);
                    this.f45130f.setRightAnnotationTv(iA3 + "%");
                    this.f45134o.setNumber(iA3);
                    this.f45134o.setVisibility(0);
                    this.f45137r.setVisibility(0);
                    this.f45131g.setVisibility(8);
                    this.f45135p.setVisibility(8);
                    this.f45138s.setVisibility(8);
                    this.f45132i.setVisibility(8);
                    this.f45136q.setVisibility(8);
                    this.f45139v.setVisibility(8);
                    this.f45133k.setVisibility(8);
                }
            }
            if (ledInfoBean.getNightMode() != null) {
                this.f45142y = ledInfoBean.getNightMode();
            }
            mh();
            if (TextUtils.equals("custom", this.f45142y.getNightModeType())) {
                int iR = this.A.r(this.f45142y.getStartTime().intValue());
                int iR2 = this.A.r(this.f45142y.getEndTime().intValue());
                this.f45133k.setRightAnnotationTv(oh(y.a(this, iR), y.a(this, iR2), iR, iR2));
            } else {
                LedStatusViewModel ledStatusViewModel = this.A;
                z.Companion companion = z.INSTANCE;
                this.f45133k.setRightAnnotationTv(oh(getString(R.string.sunset), getString(R.string.sunrise), ledStatusViewModel.r(companion.g(this.f45142y.getSunsetOffset())), this.A.r(companion.c(this.f45142y.getSunriseOffset()))));
            }
        }
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z12) {
            int id2 = compoundButton.getId();
            if (id2 == R.id.always_on_rb) {
                this.I = "always";
                this.f45140w.setVisibility(0);
            } else if (id2 == R.id.auto_rb) {
                this.I = CurrentSmartMode.AUTO_MODE;
                this.f45140w.setVisibility(0);
            } else {
                if (id2 != R.id.turn_off_rb) {
                    return;
                }
                this.I = "never";
                this.f45140w.setVisibility(8);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        LedNightModeBean ledNightModeBean;
        super.onActivityResult(i11, i12, intent);
        if (i12 != -1 || intent == null) {
            return;
        }
        if (i11 != 16) {
            if (i11 != 17 || (ledNightModeBean = (LedNightModeBean) intent.getSerializableExtra("night_mode_info")) == null) {
                return;
            }
            this.f45142y = ledNightModeBean;
            if (TextUtils.equals("custom", ledNightModeBean.getNightModeType())) {
                int iR = this.A.r(this.f45142y.getStartTime().intValue());
                int iR2 = this.A.r(this.f45142y.getEndTime().intValue());
                this.f45133k.setRightAnnotationTv(oh(y.a(this, iR), y.a(this, iR2), iR, iR2));
                return;
            } else {
                LedStatusViewModel ledStatusViewModel = this.A;
                z.Companion companion = z.INSTANCE;
                this.f45133k.setRightAnnotationTv(oh(getString(R.string.sunset), getString(R.string.sunrise), ledStatusViewModel.r(companion.g(this.f45142y.getSunsetOffset())), this.A.r(companion.c(this.f45142y.getSunriseOffset()))));
                return;
            }
        }
        String stringExtra = intent.getStringExtra("BRIGHTNESS_TYPE");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.L = stringExtra;
        if (stringExtra.equals("scheduled")) {
            this.f45129e.setRightAnnotationTv(getString(R.string.text_scheduled));
            this.f45130f.setVisibility(8);
            this.f45134o.setVisibility(8);
            this.f45137r.setVisibility(8);
            this.f45131g.setVisibility(0);
            this.f45138s.setVisibility(0);
            this.f45132i.setVisibility(0);
            this.f45139v.setVisibility(0);
            this.f45133k.setVisibility(0);
            return;
        }
        this.f45129e.setRightAnnotationTv(getString(R.string.text_constant));
        this.f45130f.setVisibility(0);
        this.f45134o.setVisibility(0);
        this.f45137r.setVisibility(0);
        this.f45131g.setVisibility(8);
        this.f45135p.setVisibility(8);
        this.f45138s.setVisibility(8);
        this.f45132i.setVisibility(8);
        this.f45136q.setVisibility(8);
        this.f45139v.setVisibility(8);
        this.f45133k.setVisibility(8);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        this.A.A(nh());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.item_overall_brightness) {
            vh(this.f45134o);
            return;
        }
        if (view.getId() == R.id.item_daytime_brightness) {
            vh(this.f45135p);
            return;
        }
        if (view.getId() == R.id.item_night_brightness) {
            vh(this.f45136q);
        } else if (view.getId() == R.id.item_night_time) {
            startActivityForResult(TapoLedScheduleV2KasaStyleActivity.Hh(this, this.f45141x, this.f45142y), 17);
        } else if (view.getId() == R.id.item_brightness_setting) {
            startActivityForResult(TapoLedBrightnessTypeActivity.INSTANCE.a(this, this.L), 16);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.H = y.u(this);
        this.f45141x = getIntent().getStringExtra("device_id_md5");
        j.P(this, findViewById(R.id.toolbar));
        this.A = (LedStatusViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f45141x)).get(LedStatusViewModel.class);
        setContentView(R.layout.activity_led_status_old_kasa_style_v2);
        this.B = this.A.v();
        sh();
        qh();
        xh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            this.A.A(nh());
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.B = this.A.v();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        LedNightModeBean ledNightModeBean;
        super.onResume();
        if (this.H == y.u(this) || (ledNightModeBean = this.f45142y) == null || !TextUtils.equals(ledNightModeBean.getNightModeType(), "custom")) {
            return;
        }
        int iR = this.A.r(this.f45142y.getStartTime().intValue());
        int iR2 = this.A.r(this.f45142y.getEndTime().intValue());
        this.f45133k.setRightAnnotationTv(oh(y.a(this, iR), y.a(this, iR2), iR, iR2));
    }

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            TapoLedStatusV2KasaStyleActivity.this.f45130f.setRightAnnotationTv(TapoLedStatusV2KasaStyleActivity.this.f45134o.getNumber() + "%");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    class b implements SeekBar.OnSeekBarChangeListener {
        b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            TapoLedStatusV2KasaStyleActivity.this.f45131g.setRightAnnotationTv(TapoLedStatusV2KasaStyleActivity.this.f45135p.getNumber() + "%");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    class c implements SeekBar.OnSeekBarChangeListener {
        c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            TapoLedStatusV2KasaStyleActivity.this.f45132i.setRightAnnotationTv(TapoLedStatusV2KasaStyleActivity.this.f45136q.getNumber() + "%");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
