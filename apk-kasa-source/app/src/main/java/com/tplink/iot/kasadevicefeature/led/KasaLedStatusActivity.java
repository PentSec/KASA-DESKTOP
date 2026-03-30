package com.tplink.iot.kasadevicefeature.led;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.viewmodel.iotplug.LedStatusViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedNightModeBean;

/* JADX INFO: loaded from: classes4.dex */
public class KasaLedStatusActivity extends BaseActivity implements View.OnClickListener, TPRadioButton.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RadioGroup f42134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f42135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ItemSettingLayout f42136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPRadioButton f42137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f42138e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LedStatusViewModel f42140g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f42142k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f42143o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LedNightModeBean f42139f = new LedNightModeBean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f42141i = false;

    class a implements Observer<LedInfoBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LedInfoBean ledInfoBean) {
            KasaLedStatusActivity.this.ph(ledInfoBean);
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
                KasaLedStatusActivity kasaLedStatusActivity = KasaLedStatusActivity.this;
                f0.C(kasaLedStatusActivity, kasaLedStatusActivity.getString(R.string.common_operation_failed));
            }
        }
    }

    private void fh() {
        if (nh(this.f42139f)) {
            if (!"sunrise_sunset".equals(this.f42139f.getNightModeType())) {
                return;
            }
            if (this.f42141i && this.f42140g.y()) {
                return;
            }
        }
        this.f42139f = new LedNightModeBean();
        if (this.f42141i && this.f42140g.y()) {
            this.f42139f.setNightModeType("sunrise_sunset");
            this.f42139f.setSunsetOffset(0);
            this.f42139f.setSunriseOffset(0);
        } else {
            this.f42139f.setNightModeType("custom");
            this.f42139f.setStartTime(Integer.valueOf(this.f42140g.q(1200)));
            this.f42139f.setEndTime(Integer.valueOf(this.f42140g.q(420)));
        }
    }

    private LedInfoBean gh() {
        LedInfoBean ledInfoBean = new LedInfoBean();
        ledInfoBean.setLedRule(this.f42143o);
        if (TextUtils.equals(this.f42143o, "night_mode")) {
            fh();
            if (TextUtils.equals(this.f42139f.getNightModeType(), "custom")) {
                this.f42139f.setSunriseOffset(null);
                this.f42139f.setSunsetOffset(null);
            } else {
                this.f42139f.setStartTime(null);
                this.f42139f.setEndTime(null);
            }
            ledInfoBean.setNightMode(this.f42139f);
        }
        return ledInfoBean;
    }

    private SpannableString hh(String str, String str2, boolean z11) {
        String str3 = String.format(getString(R.string.led_off_time_interval_desc), str, str2);
        String string = getString(R.string.smart_action_motion_sensing_create_plus_one_day);
        if (z11) {
            str3 = str3 + SSLClient.WHITE_SPACE + string;
        }
        SpannableString spannableString = new SpannableString(str3);
        int iIndexOf = str3.indexOf(str);
        int iIndexOf2 = str3.indexOf(str2);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.common_colorAccent)), iIndexOf, str.length() + iIndexOf, 17);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.common_colorAccent)), iIndexOf2, str2.length() + iIndexOf2, 17);
        if (z11) {
            int iIndexOf3 = str3.indexOf(string);
            spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.plus_one_day_color)), iIndexOf3, string.length() + iIndexOf3, 33);
        }
        return spannableString;
    }

    private int ih(String str) {
        return TextUtils.equals(str, "never") ? R.id.turn_off_rb : TextUtils.equals(str, "night_mode") ? R.id.rb_night_mode : R.id.turn_on_rb;
    }

    private void jh() {
        this.f42135b.setVisibility(8);
        fh();
        if (!TextUtils.equals("custom", this.f42139f.getNightModeType())) {
            this.f42136c.setItemInfo(hh(getString(R.string.sunset), getString(R.string.sunrise), false));
            return;
        }
        int iR = this.f42140g.r(this.f42139f.getStartTime().intValue());
        int iR2 = this.f42140g.r(this.f42139f.getEndTime().intValue());
        this.f42136c.setItemInfo(hh(y.a(this, iR), y.a(this, iR2), mh(iR, iR2)));
    }

    private void kh() {
        this.f42134a = (RadioGroup) findViewById(R.id.rg_led_rule);
        this.f42135b = findViewById(R.id.ll_schedule);
        ItemSettingLayout itemSettingLayout = (ItemSettingLayout) findViewById(R.id.item_night_mode_schedule);
        this.f42136c = itemSettingLayout;
        itemSettingLayout.setOnClickListener(this);
        this.f42137d = (TPRadioButton) findViewById(R.id.turn_on_rb);
        TPRadioButton tPRadioButton = (TPRadioButton) findViewById(R.id.turn_off_rb);
        TPRadioButton tPRadioButton2 = (TPRadioButton) findViewById(R.id.rb_night_mode);
        this.f42137d.setOnCheckedChangeListener(this);
        tPRadioButton.setOnCheckedChangeListener(this);
        tPRadioButton2.setOnCheckedChangeListener(this);
        lh();
    }

    private void lh() {
        BaseALIoTDevice baseALIoTDevice = this.f42140g.getBaseALIoTDevice();
        if (baseALIoTDevice != null && baseALIoTDevice.isTapoProtocolHub()) {
            this.f42137d.setText(R.string.common_on);
        }
    }

    private boolean mh(int i11, int i12) {
        return i12 < i11;
    }

    private boolean nh(LedNightModeBean ledNightModeBean) {
        return ledNightModeBean != null && ("custom".equals(ledNightModeBean.getNightModeType()) || "sunrise_sunset".equals(ledNightModeBean.getNightModeType()));
    }

    private void oh() {
        this.f42140g.s().observe(this, new a());
        this.f42140g.u().observe(this, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph(LedInfoBean ledInfoBean) {
        if (ledInfoBean != null) {
            this.f42134a.check(ih(ledInfoBean.getLedRule()));
            this.f42135b.setVisibility(ih(ledInfoBean.getLedRule()) == R.id.rb_night_mode ? 0 : 8);
            if (ledInfoBean.getNightMode() == null || TextUtils.isEmpty(ledInfoBean.getNightMode().getNightModeType())) {
                return;
            }
            this.f42139f = ledInfoBean.getNightMode();
            fh();
            if (!TextUtils.equals("custom", this.f42139f.getNightModeType())) {
                this.f42136c.setItemInfo(hh(getString(R.string.sunset), getString(R.string.sunrise), false));
                return;
            }
            int iR = this.f42140g.r(this.f42139f.getStartTime().intValue());
            int iR2 = this.f42140g.r(this.f42139f.getEndTime().intValue());
            this.f42136c.setItemInfo(hh(y.a(this, iR), y.a(this, iR2), mh(iR, iR2)));
        }
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z12) {
            int id2 = compoundButton.getId();
            if (id2 == R.id.rb_night_mode) {
                this.f42143o = "night_mode";
                this.f42135b.setVisibility(0);
            } else if (id2 == R.id.turn_off_rb) {
                this.f42143o = "never";
                this.f42135b.setVisibility(8);
            } else if (id2 == R.id.turn_on_rb) {
                this.f42143o = "always";
                this.f42135b.setVisibility(8);
            }
            this.f42140g.A(gh());
            f0.w(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.item_night_mode_schedule) {
            KasaLedScheduleActivity.ph(this, this.f42138e, this.f42139f);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_kasa_led_status);
        this.f42142k = y.u(this);
        this.f42138e = getIntent().getStringExtra("device_id_md5");
        LedStatusViewModel ledStatusViewModel = (LedStatusViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f42138e)).get(LedStatusViewModel.class);
        this.f42140g = ledStatusViewModel;
        this.f42141i = ledStatusViewModel.v();
        kh();
        jh();
        oh();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.f42141i = this.f42140g.v();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        LedNightModeBean ledNightModeBean;
        super.onResume();
        if (this.f42142k == y.u(this) || (ledNightModeBean = this.f42139f) == null || !TextUtils.equals(ledNightModeBean.getNightModeType(), "custom")) {
            return;
        }
        int iR = this.f42140g.r(this.f42139f.getStartTime().intValue());
        int iR2 = this.f42140g.r(this.f42139f.getEndTime().intValue());
        this.f42136c.setItemInfo(hh(y.a(this, iR), y.a(this, iR2), mh(iR, iR2)));
    }
}
