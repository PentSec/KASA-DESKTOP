package com.tplink.iot.kasadevices.onboarding.softap.view.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.base.k;
import com.tplink.iot.view.quicksetup.bulb.kasa.SoftAPBulbConnectAPKasaActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import uo.s;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApWiFiNamePasswordInputActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f44480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DrawableEditText f44481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextViewPlus f44482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private QuickSetupInfoBundle f44483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f44484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPMaterialDialogV2 f44485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TPMaterialDialogV2 f44486g;

    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            KasaSoftApWiFiNamePasswordInputActivity.this.hh();
        }
    }

    class d implements TPMaterialDialogV2.d {
        d() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            KasaSoftApWiFiNamePasswordInputActivity.this.hh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh() {
        if (this.f44483d.inNeedDisplayInherit()) {
            lh();
        } else {
            qh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ih() {
        return j.i(this.f44480a.getText().toString(), this.f44481b.getText().toString());
    }

    private void initView() {
        this.f44484e = new k(this);
        ((ImageView) findViewById(R.id.image_nav_back)).setOnClickListener(this);
        this.f44480a = (DrawableEditText) findViewById(R.id.edit_name);
        this.f44481b = (DrawableEditText) findViewById(R.id.edit_password);
        TextViewPlus textViewPlus = (TextViewPlus) findViewById(R.id.btn_bottom);
        this.f44482c = textViewPlus;
        textViewPlus.setText(getString(R.string.common_next));
        this.f44482c.setEnabled(false);
        this.f44482c.setOnClickListener(this);
        nh();
        oh();
        this.f44480a.getEditText().requestFocus();
        this.f44480a.getEditText().setFocusable(true);
        this.f44480a.getEditText().setFocusableInTouchMode(true);
    }

    private void jh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44483d = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    private WirelessInfoParams kh() {
        String string = this.f44480a.getText().toString();
        String string2 = this.f44481b.getText().toString();
        WirelessInfoParams wirelessInfoParams = new WirelessInfoParams();
        wirelessInfoParams.setSsid(string);
        if (TextUtils.isEmpty(string2)) {
            wirelessInfoParams.setKeyType("none");
        } else {
            wirelessInfoParams.setPassword(string2);
            wirelessInfoParams.setKeyType("wpa2_psk");
        }
        return wirelessInfoParams;
    }

    private void lh() {
        KasaSoftApInheritBeforeSetQsInfoActivity.hh(this, this.f44483d, kh());
    }

    private void mh() {
        if (yc0.c.D(this.f44483d.getDeviceModel())) {
            SoftAPBulbConnectAPKasaActivity.yh(this, this.f44483d, kh());
        } else {
            KasaSoftApPairDeviceActivity.rh(this, this.f44483d, kh());
        }
        s.O(this.f44483d.getDeviceType(), this.f44483d.getDeviceModel(), this.f44483d.getDeviceIdMD5());
        finish();
    }

    private void nh() {
        this.f44480a.f(new a());
    }

    private void oh() {
        this.f44481b.f(new b());
    }

    public static void ph(Context context, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) KasaSoftApWiFiNamePasswordInputActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void qh() {
        if (ix.a.f(this, this.f44483d)) {
            mh();
        } else {
            this.f44484e.d(this.f44483d.getBulbSSID());
        }
    }

    private void rh() {
        String string = this.f44480a.getText().toString();
        String string2 = this.f44481b.getText().toString();
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_name_password, (ViewGroup) null, false);
        ((TextView) viewInflate.findViewById(R.id.tv_ssid)).setText(string);
        ((TextView) viewInflate.findViewById(R.id.tv_password)).setText(string2);
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).setView(viewInflate).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_next, R.color.common_iot_main_blue, new d()).g(8, 8).create();
        this.f44486g = tPMaterialDialogV2Create;
        tPMaterialDialogV2Create.show();
    }

    private void sh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).setMessage(R.string.quicksetup_ap_password_key_none).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.quicksetup_ap_password_key_none_continue, R.color.common_iot_main_blue, new c()).g(8, 8).create();
        this.f44485f = tPMaterialDialogV2Create;
        tPMaterialDialogV2Create.show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.btn_bottom) {
            if (id2 != R.id.image_nav_back) {
                return;
            }
            finish();
        } else {
            j.O(this);
            if (TextUtils.isEmpty(this.f44481b.getText().toString())) {
                sh();
            } else {
                rh();
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_kasa_softap_wifi_name_password_input);
        jh();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j.O(this);
        k kVar = this.f44484e;
        if (kVar != null) {
            kVar.b();
        }
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f44485f;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f44485f = null;
        }
        TPMaterialDialogV2 tPMaterialDialogV22 = this.f44486g;
        if (tPMaterialDialogV22 != null) {
            tPMaterialDialogV22.dismiss();
            this.f44486g = null;
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            KasaSoftApWiFiNamePasswordInputActivity.this.f44482c.setEnabled(KasaSoftApWiFiNamePasswordInputActivity.this.ih());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            KasaSoftApWiFiNamePasswordInputActivity.this.f44482c.setEnabled(KasaSoftApWiFiNamePasswordInputActivity.this.ih());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
