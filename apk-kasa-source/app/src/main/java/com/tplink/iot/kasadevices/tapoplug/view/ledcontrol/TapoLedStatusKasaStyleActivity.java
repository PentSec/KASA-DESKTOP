package com.tplink.iot.kasadevices.tapoplug.view.ledcontrol;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.util.z;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.iotplug.LedStatusViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedNightModeBean;

/* JADX INFO: loaded from: classes4.dex */
public class TapoLedStatusKasaStyleActivity extends BaseActivity implements View.OnClickListener, TPRadioButton.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f45096s = "TapoLedStatusKasaStyleActivity";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RadioGroup f45097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ItemSettingLayout2 f45098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f45099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPRadioButton f45100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPRadioButton f45101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f45102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f45103g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LedStatusViewModel f45106o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f45108q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f45109r;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LedNightModeBean f45104i = new LedNightModeBean();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LedInfoBean f45105k = new LedInfoBean();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f45107p = false;

    class a implements Observer<LedInfoBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LedInfoBean ledInfoBean) {
            TapoLedStatusKasaStyleActivity.this.qh(ledInfoBean);
        }
    }

    class b implements Observer<Integer> {
        b() {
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
                TapoLedStatusKasaStyleActivity tapoLedStatusKasaStyleActivity = TapoLedStatusKasaStyleActivity.this;
                f0.C(tapoLedStatusKasaStyleActivity, tapoLedStatusKasaStyleActivity.getString(R.string.common_operation_failed));
            }
        }
    }

    private void fh() {
        if (mh(this.f45104i)) {
            if (!"sunrise_sunset".equals(this.f45104i.getNightModeType())) {
                return;
            }
            if (this.f45107p && this.f45106o.y()) {
                return;
            }
        }
        this.f45104i = new LedNightModeBean();
        if (this.f45107p && this.f45106o.y()) {
            this.f45104i.setNightModeType("sunrise_sunset");
            this.f45104i.setSunsetOffset(0);
            this.f45104i.setSunriseOffset(0);
        } else {
            this.f45104i.setNightModeType("custom");
            this.f45104i.setStartTime(Integer.valueOf(this.f45106o.q(1200)));
            this.f45104i.setEndTime(Integer.valueOf(this.f45106o.q(420)));
        }
    }

    private LedInfoBean gh() {
        LedInfoBean ledInfoBean = new LedInfoBean();
        ledInfoBean.setLedRule(this.f45109r);
        if (TextUtils.equals(this.f45109r, "night_mode")) {
            fh();
            if (TextUtils.equals(this.f45104i.getNightModeType(), "custom")) {
                this.f45104i.setSunriseOffset(null);
                this.f45104i.setSunsetOffset(null);
            } else {
                this.f45104i.setStartTime(null);
                this.f45104i.setEndTime(null);
            }
            ledInfoBean.setNightMode(this.f45104i);
        }
        return ledInfoBean;
    }

    private String hh(String str, String str2, int i11, int i12) {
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

    private int ih(String str) {
        return oh(str) ? R.id.turn_off_rb : R.id.turn_on_rb;
    }

    private void jh() {
        this.f45098b.setVisibility(8);
        this.f45099c.setVisibility(8);
        fh();
        if (TextUtils.equals("custom", this.f45104i.getNightModeType())) {
            int iR = this.f45106o.r(this.f45104i.getStartTime().intValue());
            int iR2 = this.f45106o.r(this.f45104i.getEndTime().intValue());
            this.f45098b.setRightAnnotationTv(hh(y.a(this, iR), y.a(this, iR2), iR, iR2));
        } else {
            if (!TextUtils.equals("sunrise_sunset", this.f45104i.getNightModeType())) {
                this.f45098b.setRightAnnotationTv(getString(R.string.always_off));
                return;
            }
            LedStatusViewModel ledStatusViewModel = this.f45106o;
            z.Companion companion = z.INSTANCE;
            this.f45098b.setRightAnnotationTv(hh(getString(R.string.sunset), getString(R.string.sunrise), ledStatusViewModel.r(companion.g(this.f45104i.getSunsetOffset())), this.f45106o.r(companion.c(this.f45104i.getSunriseOffset()))));
        }
    }

    private void kh() {
        setToolbarTitle(getString(R.string.led_status_title));
        this.f45097a = (RadioGroup) findViewById(R.id.rg_led_rule);
        this.f45099c = findViewById(R.id.dvider_schedule);
        ItemSettingLayout2 itemSettingLayout2 = (ItemSettingLayout2) findViewById(R.id.item_night_mode_schedule);
        this.f45098b = itemSettingLayout2;
        itemSettingLayout2.setOnClickListener(this);
        this.f45100d = (TPRadioButton) findViewById(R.id.turn_on_rb);
        this.f45101e = (TPRadioButton) findViewById(R.id.turn_off_rb);
        this.f45100d.setOnCheckedChangeListener(this);
        this.f45101e.setOnCheckedChangeListener(this);
        this.f45102f = (TextView) findViewById(R.id.tv_turn_on);
        if (this.f45106o.z()) {
            this.f45102f.setText(getString(R.string.switch_led_auto_off_text));
        } else {
            this.f45102f.setText(getString(R.string.tapo_led_auto_off_text));
        }
        lh();
    }

    private void lh() {
        BaseALIoTDevice baseALIoTDevice = this.f45106o.getBaseALIoTDevice();
        if (baseALIoTDevice != null && baseALIoTDevice.isTapoProtocolHub()) {
            this.f45100d.setText(R.string.common_on);
        }
    }

    private boolean mh(LedNightModeBean ledNightModeBean) {
        return ledNightModeBean != null && ("custom".equals(ledNightModeBean.getNightModeType()) || "sunrise_sunset".equals(ledNightModeBean.getNightModeType()));
    }

    public static void nh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) TapoLedStatusKasaStyleActivity.class);
        intent.putExtra("device_id_md5", str);
        activity.startActivity(intent);
    }

    private boolean oh(String str) {
        return TextUtils.equals(str, "never") || TextUtils.equals(str, "night_mode");
    }

    private void ph() {
        this.f45106o.s().observe(this, new a());
        this.f45106o.u().observe(this, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh(LedInfoBean ledInfoBean) {
        if (ledInfoBean != null) {
            this.f45105k = ledInfoBean;
            this.f45097a.check(ih(ledInfoBean.getLedRule()));
            this.f45098b.setVisibility(oh(ledInfoBean.getLedRule()) ? 0 : 8);
            this.f45099c.setVisibility(oh(ledInfoBean.getLedRule()) ? 0 : 8);
            this.f45102f.setVisibility(oh(ledInfoBean.getLedRule()) ? 8 : 0);
            if (TextUtils.equals("never", ledInfoBean.getLedRule())) {
                this.f45098b.setRightAnnotationTv(getString(R.string.always_off));
                return;
            }
            if (ledInfoBean.getNightMode() == null || TextUtils.isEmpty(ledInfoBean.getNightMode().getNightModeType())) {
                return;
            }
            this.f45104i = ledInfoBean.getNightMode();
            fh();
            if (TextUtils.equals("custom", this.f45104i.getNightModeType())) {
                int iR = this.f45106o.r(this.f45104i.getStartTime().intValue());
                int iR2 = this.f45106o.r(this.f45104i.getEndTime().intValue());
                this.f45098b.setRightAnnotationTv(hh(y.a(this, iR), y.a(this, iR2), iR, iR2));
            } else {
                LedStatusViewModel ledStatusViewModel = this.f45106o;
                z.Companion companion = z.INSTANCE;
                this.f45098b.setRightAnnotationTv(hh(getString(R.string.sunset), getString(R.string.sunrise), ledStatusViewModel.r(companion.g(this.f45104i.getSunsetOffset())), this.f45106o.r(companion.c(this.f45104i.getSunriseOffset()))));
            }
        }
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z12) {
            int id2 = compoundButton.getId();
            if (id2 == R.id.turn_off_rb) {
                qb0.a.d(f45096s, "push turn_off_rb");
                this.f45102f.setVisibility(8);
                this.f45098b.setVisibility(0);
                this.f45099c.setVisibility(0);
                if (TextUtils.equals("night_mode", this.f45105k.getLedRule())) {
                    this.f45109r = "night_mode";
                } else {
                    this.f45109r = "never";
                }
            } else if (id2 == R.id.turn_on_rb) {
                this.f45109r = "always";
                this.f45102f.setVisibility(0);
                this.f45098b.setVisibility(8);
                this.f45099c.setVisibility(8);
            }
            this.f45106o.A(gh());
            f0.w(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.item_night_mode_schedule) {
            TapoLedScheduleKasaStyleActivity.Oh(this, this.f45103g, this.f45104i);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f45108q = y.u(this);
        this.f45103g = getIntent().getStringExtra("device_id_md5");
        j.P(this, findViewById(R.id.toolbar));
        LedStatusViewModel ledStatusViewModel = (LedStatusViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f45103g)).get(LedStatusViewModel.class);
        this.f45106o = ledStatusViewModel;
        if (ledStatusViewModel.w()) {
            setContentView(R.layout.activity_led_status_old_kasa_style);
        } else {
            setContentView(R.layout.activity_led_status_kasa_style);
        }
        this.f45107p = this.f45106o.v();
        kh();
        jh();
        ph();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.f45107p = this.f45106o.v();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        LedNightModeBean ledNightModeBean;
        super.onResume();
        if (this.f45108q == y.u(this) || (ledNightModeBean = this.f45104i) == null || !TextUtils.equals(ledNightModeBean.getNightModeType(), "custom")) {
            return;
        }
        int iR = this.f45106o.r(this.f45104i.getStartTime().intValue());
        int iR2 = this.f45106o.r(this.f45104i.getEndTime().intValue());
        this.f45098b.setRightAnnotationTv(hh(y.a(this, iR), y.a(this, iR2), iR, iR2));
    }
}
