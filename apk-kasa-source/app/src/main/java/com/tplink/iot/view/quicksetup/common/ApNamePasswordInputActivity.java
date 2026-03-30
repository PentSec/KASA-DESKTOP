package com.tplink.iot.view.quicksetup.common;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.ble.BlePlugConnectAPActivity;
import com.tplink.iot.view.quicksetup.ble.kasa.BleConnectPlugKasaAPActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class ApNamePasswordInputActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f56163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DrawableEditText f56164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f56165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private QuickSetupInfoBean f56166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPMaterialDialogV2 f56167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPMaterialDialogV2 f56168f;

    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            ApNamePasswordInputActivity.this.jh();
        }
    }

    class d implements TPMaterialDialogV2.d {
        d() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            ApNamePasswordInputActivity.this.jh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hh() {
        return com.tplink.iot.view.quicksetup.base.j.i(this.f56163a.getText().toString(), this.f56164b.getText().toString());
    }

    private void ih() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56166d = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        this.f56163a = (DrawableEditText) findViewById(R.id.edit_name);
        this.f56164b = (DrawableEditText) findViewById(R.id.edit_password);
        Button button = (Button) findViewById(R.id.btn_bottom);
        this.f56165c = button;
        button.setText(getString(R.string.common_next));
        this.f56165c.setEnabled(false);
        this.f56165c.setOnClickListener(this);
        kh();
        lh();
        this.f56163a.getEditText().requestFocus();
        this.f56163a.getEditText().setFocusable(true);
        this.f56163a.getEditText().setFocusableInTouchMode(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh() {
        String string = this.f56163a.getText().toString();
        String string2 = this.f56164b.getText().toString();
        WirelessInfoParams wirelessInfoParams = new WirelessInfoParams();
        wirelessInfoParams.setSsid(string);
        if (TextUtils.isEmpty(string2)) {
            wirelessInfoParams.setKeyType("none");
        } else {
            wirelessInfoParams.setPassword(string2);
            wirelessInfoParams.setKeyType("wpa2_psk");
        }
        if (com.tplink.libbaseui.base.core.m.i()) {
            com.tplink.iot.view.quicksetup.base.j.I(this, BleConnectPlugKasaAPActivity.class, this.f56166d, wirelessInfoParams, BR.playbackViewModel);
        } else {
            com.tplink.iot.view.quicksetup.base.j.I(this, BlePlugConnectAPActivity.class, this.f56166d, wirelessInfoParams, BR.playbackViewModel);
        }
        mh();
    }

    private void kh() {
        this.f56163a.f(new a());
    }

    private void lh() {
        this.f56164b.f(new b());
    }

    private void mh() {
        QuickSetupInfoBean quickSetupInfoBean = this.f56166d;
        if (quickSetupInfoBean != null) {
            s.O(quickSetupInfoBean.getDeviceType(), this.f56166d.getDeviceModel(), this.f56166d.getDeviceIdMD5());
        }
    }

    private void nh() {
        String string = this.f56163a.getText().toString();
        String string2 = this.f56164b.getText().toString();
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_name_password, (ViewGroup) null, false);
        ((TextView) viewInflate.findViewById(R.id.tv_ssid)).setText(string);
        ((TextView) viewInflate.findViewById(R.id.tv_password)).setText(string2);
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).setView(viewInflate).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_next, R.color.common_iot_main_blue, new d()).g(8, 8).create();
        this.f56168f = tPMaterialDialogV2Create;
        tPMaterialDialogV2Create.show();
    }

    private void oh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).setMessage(R.string.quicksetup_ap_password_key_none).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.quicksetup_ap_password_key_none_continue, R.color.common_iot_main_blue, new c()).g(8, 8).create();
        this.f56167e = tPMaterialDialogV2Create;
        tPMaterialDialogV2Create.show();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 != 160) {
            super.onActivityResult(i11, i12, intent);
        }
        switch (i12) {
            case -1705:
                f0.E(this, getString(R.string.quicksetup_encryption_not_supported), 5000L);
                break;
            case -1704:
                f0.E(this, getString(R.string.quicksetup_can_not_find), 5000L);
                break;
            case -1703:
                f0.E(this, getString(R.string.quicksetup_double_check), 5000L);
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.btn_bottom) {
            if (id2 != R.id.img_back) {
                return;
            }
            finish();
        } else {
            com.tplink.iot.view.quicksetup.base.j.O(this);
            if (TextUtils.isEmpty(this.f56164b.getText().toString())) {
                oh();
            } else {
                nh();
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_qs_plug_input_name_password);
        ih();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tplink.iot.view.quicksetup.base.j.O(this);
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f56167e;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f56167e = null;
        }
        TPMaterialDialogV2 tPMaterialDialogV22 = this.f56168f;
        if (tPMaterialDialogV22 != null) {
            tPMaterialDialogV22.dismiss();
            this.f56168f = null;
        }
        f0.j();
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ApNamePasswordInputActivity.this.f56165c.setEnabled(ApNamePasswordInputActivity.this.hh());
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
            ApNamePasswordInputActivity.this.f56165c.setEnabled(ApNamePasswordInputActivity.this.hh());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
