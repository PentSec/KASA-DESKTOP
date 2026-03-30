package com.tplink.iot.view.iotplug.settings.led;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.j;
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
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedNightModeBean;
import uo.o;

/* JADX INFO: loaded from: classes5.dex */
public class LedStatusActivity extends BaseActivity implements View.OnClickListener, TPRadioButton.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RadioGroup f51682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f51683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ItemSettingLayout f51684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPRadioButton f51685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f51686e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LedStatusViewModel f51688g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f51690k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f51691o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LedNightModeBean f51687f = new LedNightModeBean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f51689i = false;

    class a implements Observer<LedInfoBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LedInfoBean ledInfoBean) {
            LedStatusActivity.this.sh(ledInfoBean);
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
                return;
            }
            if (num != null && num.intValue() == -1) {
                LedStatusActivity ledStatusActivity = LedStatusActivity.this;
                f0.C(ledStatusActivity, ledStatusActivity.getString(R.string.common_operation_failed));
            } else {
                if (num == null || num.intValue() != 0) {
                    return;
                }
                o.h(LedStatusActivity.this.f51686e, LedStatusActivity.this.f51688g.s().getValue());
            }
        }
    }

    private void hh() {
        if (oh(this.f51687f)) {
            if (!"sunrise_sunset".equals(this.f51687f.getNightModeType())) {
                return;
            }
            if (this.f51689i && this.f51688g.y()) {
                return;
            }
        }
        this.f51687f = new LedNightModeBean();
        if (this.f51689i && this.f51688g.y()) {
            this.f51687f.setNightModeType("sunrise_sunset");
            this.f51687f.setSunsetOffset(0);
            this.f51687f.setSunriseOffset(0);
        } else {
            this.f51687f.setNightModeType("custom");
            this.f51687f.setStartTime(Integer.valueOf(this.f51688g.q(1200)));
            this.f51687f.setEndTime(Integer.valueOf(this.f51688g.q(420)));
        }
    }

    private LedInfoBean ih() {
        LedInfoBean ledInfoBean = new LedInfoBean();
        ledInfoBean.setLedRule(this.f51691o);
        if (TextUtils.equals(this.f51691o, "night_mode")) {
            hh();
            if (TextUtils.equals(this.f51687f.getNightModeType(), "custom")) {
                this.f51687f.setSunriseOffset(null);
                this.f51687f.setSunsetOffset(null);
            } else {
                this.f51687f.setStartTime(null);
                this.f51687f.setEndTime(null);
            }
            ledInfoBean.setNightMode(this.f51687f);
        }
        return ledInfoBean;
    }

    private SpannableString jh(String str, String str2) {
        String str3 = String.format(getString(R.string.led_off_time_interval_desc), str, str2);
        SpannableString spannableString = new SpannableString(str3);
        int iIndexOf = str3.indexOf(str);
        int iIndexOf2 = str3.indexOf(str2);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.common_colorAccent)), iIndexOf, str.length() + iIndexOf, 17);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.common_colorAccent)), iIndexOf2, str2.length() + iIndexOf2, 17);
        return spannableString;
    }

    private int kh(String str) {
        return TextUtils.equals(str, "never") ? R.id.turn_off_rb : TextUtils.equals(str, "night_mode") ? R.id.rb_night_mode : R.id.turn_on_rb;
    }

    private void lh() {
        this.f51683b.setVisibility(8);
        hh();
        if (!TextUtils.equals("custom", this.f51687f.getNightModeType())) {
            this.f51684c.setItemInfo(jh(getString(R.string.sunset), getString(R.string.sunrise)));
            return;
        }
        this.f51684c.setItemInfo(jh(y.a(this, this.f51688g.r(this.f51687f.getStartTime().intValue())), y.a(this, this.f51688g.r(this.f51687f.getEndTime().intValue()))));
    }

    private void mh() {
        setToolbarTitle(getString(R.string.led_status_title));
        this.f51682a = (RadioGroup) findViewById(R.id.rg_led_rule);
        this.f51683b = findViewById(R.id.ll_schedule);
        ItemSettingLayout itemSettingLayout = (ItemSettingLayout) findViewById(R.id.item_night_mode_schedule);
        this.f51684c = itemSettingLayout;
        itemSettingLayout.setOnClickListener(this);
        this.f51685d = (TPRadioButton) findViewById(R.id.turn_on_rb);
        TPRadioButton tPRadioButton = (TPRadioButton) findViewById(R.id.turn_off_rb);
        TPRadioButton tPRadioButton2 = (TPRadioButton) findViewById(R.id.rb_night_mode);
        this.f51685d.setOnCheckedChangeListener(this);
        tPRadioButton.setOnCheckedChangeListener(this);
        tPRadioButton2.setOnCheckedChangeListener(this);
        nh();
    }

    private void nh() {
        BaseALIoTDevice baseALIoTDevice = this.f51688g.getBaseALIoTDevice();
        if (baseALIoTDevice != null && baseALIoTDevice.isTapoProtocolHub()) {
            this.f51685d.setText(R.string.common_on);
        }
    }

    private boolean oh(LedNightModeBean ledNightModeBean) {
        return ledNightModeBean != null && ("custom".equals(ledNightModeBean.getNightModeType()) || "sunrise_sunset".equals(ledNightModeBean.getNightModeType()));
    }

    public static void ph(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) LedStatusActivity.class);
        intent.putExtra("device_id_md5", str);
        activity.startActivity(intent);
    }

    private void qh(boolean z11) {
        BaseALIoTDevice baseALIoTDevice = this.f51688g.getBaseALIoTDevice();
        if (baseALIoTDevice != null && baseALIoTDevice.isTapoProtocolHub()) {
            this.f51685d.setText(R.string.common_on);
            return;
        }
        String string = getString(R.string.setting_auto);
        String string2 = getString(R.string.led_auto_explain);
        String str = string + "\n" + string2;
        if (!z11) {
            this.f51685d.setText(string);
            return;
        }
        int iIndexOf = str.indexOf(string2);
        int iIndexOf2 = str.indexOf(string2) + string2.length();
        SpannableString spannableString = new SpannableString(str);
        if (iIndexOf >= 0 && iIndexOf < iIndexOf2) {
            spannableString.setSpan(new TextAppearanceSpan("sans-serif", 0, j.i(this, 14.0f), ColorStateList.valueOf(ContextCompat.getColor(this, R.color.color_999999)), null), iIndexOf, iIndexOf2, 33);
        }
        this.f51685d.setText(spannableString);
    }

    private void rh() {
        this.f51688g.s().observe(this, new a());
        this.f51688g.u().observe(this, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh(LedInfoBean ledInfoBean) {
        if (ledInfoBean != null) {
            this.f51682a.check(kh(ledInfoBean.getLedRule()));
            this.f51683b.setVisibility(kh(ledInfoBean.getLedRule()) == R.id.rb_night_mode ? 0 : 8);
            if (kh(ledInfoBean.getLedRule()) == R.id.turn_on_rb) {
                qh(true);
            } else {
                qh(false);
            }
            if (ledInfoBean.getNightMode() == null || TextUtils.isEmpty(ledInfoBean.getNightMode().getNightModeType())) {
                return;
            }
            this.f51687f = ledInfoBean.getNightMode();
            hh();
            if (TextUtils.equals("custom", this.f51687f.getNightModeType())) {
                this.f51684c.setItemInfo(jh(y.a(this, this.f51688g.r(this.f51687f.getStartTime().intValue())), y.a(this, this.f51688g.r(this.f51687f.getEndTime().intValue()))));
            } else {
                this.f51684c.setItemInfo(jh(getString(R.string.sunset), getString(R.string.sunrise)));
            }
        }
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z12) {
            int id2 = compoundButton.getId();
            if (id2 == R.id.rb_night_mode) {
                this.f51691o = "night_mode";
                qh(false);
                this.f51683b.setVisibility(0);
            } else if (id2 == R.id.turn_off_rb) {
                this.f51691o = "never";
                qh(false);
                this.f51683b.setVisibility(8);
            } else if (id2 == R.id.turn_on_rb) {
                this.f51691o = "always";
                qh(true);
                this.f51683b.setVisibility(8);
            }
            this.f51688g.A(ih());
            f0.w(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.item_night_mode_schedule) {
            LedScheduleActivity.ph(this, this.f51686e, this.f51687f);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_led_status);
        this.f51690k = y.u(this);
        this.f51686e = getIntent().getStringExtra("device_id_md5");
        LedStatusViewModel ledStatusViewModel = (LedStatusViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f51686e)).get(LedStatusViewModel.class);
        this.f51688g = ledStatusViewModel;
        this.f51689i = ledStatusViewModel.v();
        mh();
        lh();
        rh();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.f51689i = this.f51688g.v();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        LedNightModeBean ledNightModeBean;
        super.onResume();
        if (this.f51690k == y.u(this) || (ledNightModeBean = this.f51687f) == null || !TextUtils.equals(ledNightModeBean.getNightModeType(), "custom")) {
            return;
        }
        this.f51684c.setItemInfo(jh(y.a(this, this.f51688g.r(this.f51687f.getStartTime().intValue())), y.a(this, this.f51688g.r(this.f51687f.getEndTime().intValue()))));
    }
}
