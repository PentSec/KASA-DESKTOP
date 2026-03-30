package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.TPLongThreeMaterialDialog;
import com.tplink.iot.databinding.ActivityChargingPrivacyModeBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.ChargingPrivacyModeViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class ChargingPrivacyModeActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ChargingPrivacyModeViewModel f53304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActivityChargingPrivacyModeBinding f53305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53306c;

    class a implements TPLongThreeMaterialDialog.d {
        a() {
        }

        @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.d
        public void a(final TPLongThreeMaterialDialog tPLongThreeMaterialDialog, View view) {
            TextView textView = (TextView) view.findViewById(R.id.btn_got_it);
            if (textView == null) {
                tPLongThreeMaterialDialog.dismiss();
            } else {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.v2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        tPLongThreeMaterialDialog.dismiss();
                    }
                });
            }
        }
    }

    class b implements TPLongThreeMaterialDialog.d {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(TPLongThreeMaterialDialog tPLongThreeMaterialDialog, View view) {
            tPLongThreeMaterialDialog.dismiss();
            ChargingPrivacyModeActivity.this.f53304a.N();
        }

        @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.d
        public void a(final TPLongThreeMaterialDialog tPLongThreeMaterialDialog, View view) {
            TextView textView = (TextView) view.findViewById(R.id.btn_got_it);
            if (textView == null) {
                tPLongThreeMaterialDialog.dismiss();
            } else {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.w2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        this.f54789a.c(tPLongThreeMaterialDialog, view2);
                    }
                });
            }
        }
    }

    private void initData() {
        this.f53306c = getIntent().getStringExtra("device_id_md5");
        String str = this.f53306c;
        if (str == null) {
            str = "";
        }
        ChargingPrivacyModeViewModel chargingPrivacyModeViewModel = (ChargingPrivacyModeViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(ChargingPrivacyModeViewModel.class);
        this.f53304a = chargingPrivacyModeViewModel;
        chargingPrivacyModeViewModel.r0();
    }

    private void initView() {
        ActivityChargingPrivacyModeBinding activityChargingPrivacyModeBinding = (ActivityChargingPrivacyModeBinding) DataBindingUtil.setContentView(this, R.layout.activity_charging_privacy_mode);
        this.f53305b = activityChargingPrivacyModeBinding;
        activityChargingPrivacyModeBinding.d(this);
        this.f53305b.e(this.f53304a);
        this.f53305b.f26172p.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.r2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54626a.nh(view);
            }
        });
    }

    private void jh() {
        this.f53304a.f59859i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.s2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54677a.kh((Boolean) obj);
            }
        });
        this.f53304a.f59860k.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.t2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54694a.lh((Boolean) obj);
            }
        });
        this.f53304a.f59861o.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.u2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54746a.mh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f53305b.f26171o.b();
        } else {
            this.f53305b.f26171o.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(Boolean bool) {
        if (bool.booleanValue()) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            ph();
        } else {
            qh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(View view) {
        finish();
    }

    public static void oh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) ChargingPrivacyModeActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void ph() {
        new TPLongThreeMaterialDialog.Builder(this).d(0, 8).g(getString(R.string.battery_not_in_charging_description)).w(R.layout.layout_get_it_text_view, 8).y(new a()).setCancelable(true).show();
    }

    private void qh() {
        new TPLongThreeMaterialDialog.Builder(this).d(0, 8).g(getString(R.string.battery_secondary_confirmation_description)).w(R.layout.layout_get_it_text_view, 8).y(new b()).setCancelable(true).show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.charging_mode_switch) {
            if (id2 != R.id.charging_privacy_mode_switch) {
                return;
            }
            uo.h.c(this.f53306c, !this.f53304a.f59856e.get());
            this.f53305b.f26165d.setChecked(this.f53304a.f59856e.get());
            this.f53304a.O();
            return;
        }
        this.f53305b.f26163b.setChecked(this.f53304a.f59857f.get());
        if (this.f53304a.f59857f.get()) {
            this.f53304a.N();
        } else {
            this.f53304a.R();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        jh();
    }
}
