package com.tplink.iot.kasadevices.tapoplug.view.ledcontrol;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.n0;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.iotplug.LedStatusViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;

/* JADX INFO: loaded from: classes4.dex */
public class TapoLedStatusKasaStyleV3Activity extends BaseActivity implements TPRadioButton.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RadioGroup f45112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPRadioButton f45113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPRadioButton f45114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPRadioButton f45115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPRadioButton f45116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f45117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f45118g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f45119i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LedInfoBean f45120k = new LedInfoBean();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LedStatusViewModel f45121o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f45122p;

    class a implements Observer<LedInfoBean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LedInfoBean ledInfoBean) {
            TapoLedStatusKasaStyleV3Activity.this.lh(ledInfoBean);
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
                TapoLedStatusKasaStyleV3Activity tapoLedStatusKasaStyleV3Activity = TapoLedStatusKasaStyleV3Activity.this;
                f0.C(tapoLedStatusKasaStyleV3Activity, tapoLedStatusKasaStyleV3Activity.getString(R.string.common_operation_failed));
            }
        }
    }

    private LedInfoBean fh() {
        LedInfoBean ledInfoBean = new LedInfoBean();
        ledInfoBean.setLedRule(this.f45122p);
        return ledInfoBean;
    }

    private int gh(String str) {
        str.hashCode();
        switch (str) {
            case "always":
                return R.id.turn_always_on;
            case "auto":
                return R.id.turn_auto;
            case "never":
                return R.id.turn_always_off;
            default:
                return R.id.turn_auto_reverse;
        }
    }

    private void hh() {
        setToolbarTitle(getString(R.string.led_status_title));
        this.f45112a = (RadioGroup) findViewById(R.id.rg_led_rule);
        this.f45113b = (TPRadioButton) findViewById(R.id.turn_auto);
        this.f45114c = (TPRadioButton) findViewById(R.id.turn_auto_reverse);
        this.f45115d = (TPRadioButton) findViewById(R.id.turn_always_on);
        this.f45116e = (TPRadioButton) findViewById(R.id.turn_always_off);
        this.f45117f = (TextView) findViewById(R.id.turn_auto_des);
        this.f45118g = (TextView) findViewById(R.id.turn_auto_reverse_des);
        this.f45113b.setOnCheckedChangeListener(this);
        this.f45114c.setOnCheckedChangeListener(this);
        this.f45115d.setOnCheckedChangeListener(this);
        this.f45116e.setOnCheckedChangeListener(this);
    }

    public static void ih(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) TapoLedStatusKasaStyleV3Activity.class);
        intent.putExtra("device_id_md5", str);
        activity.startActivity(intent);
    }

    private void jh() {
        this.f45121o.s().observe(this, new a());
        this.f45121o.u().observe(this, new b());
    }

    private void kh(String str) {
        str.hashCode();
        switch (str) {
            case "always":
                this.f45117f.setVisibility(8);
                this.f45118g.setVisibility(8);
                break;
            case "toggle":
                this.f45117f.setVisibility(8);
                this.f45118g.setVisibility(0);
                break;
            case "auto":
                this.f45117f.setVisibility(0);
                this.f45118g.setVisibility(8);
                break;
            case "never":
                this.f45117f.setVisibility(8);
                this.f45118g.setVisibility(8);
                break;
            default:
                this.f45117f.setVisibility(8);
                this.f45118g.setVisibility(0);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh(LedInfoBean ledInfoBean) {
        if (ledInfoBean != null) {
            this.f45120k = ledInfoBean;
            this.f45112a.check(gh(ledInfoBean.getLedRule()));
            kh(ledInfoBean.getLedRule());
        }
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z12) {
            switch (compoundButton.getId()) {
                case R.id.turn_always_off /* 2131368862 */:
                    this.f45122p = "never";
                    break;
                case R.id.turn_always_on /* 2131368863 */:
                    this.f45122p = "always";
                    break;
                case R.id.turn_auto /* 2131368864 */:
                    this.f45122p = CurrentSmartMode.AUTO_MODE;
                    break;
                case R.id.turn_auto_reverse /* 2131368866 */:
                    this.f45122p = "toggle";
                    break;
            }
            kh(this.f45122p);
            this.f45121o.A(fh());
            f0.w(this);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f45119i = getIntent().getStringExtra("device_id_md5");
        j.P(this, findViewById(R.id.toolbar));
        this.f45121o = (LedStatusViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f45119i)).get(LedStatusViewModel.class);
        setContentView(R.layout.activity_led_status_old_kasa_style_v3);
        hh();
        jh();
    }
}
