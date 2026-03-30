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
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.Utils.extension.z;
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
public class ApPasswordInputActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f56173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f56174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CheckBox f56175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPMaterialDialogV2 f56176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickSetupInfoBean f56177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WirelessInfoParams f56178f = null;

    class b implements TPMaterialDialogV2.d {
        b() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            ApPasswordInputActivity.this.jh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hh(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 8 || str.length() > 64) {
            return false;
        }
        return vb0.b.b(str);
    }

    private void ih() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56177e = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
        this.f56178f = (WirelessInfoParams) extras.getSerializable("ap_ssid");
    }

    private void initView() {
        z.n(this, (ScrollView) findViewById(R.id.scrollview));
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        ((TextView) findViewById(R.id.tv_name)).setText(this.f56178f.getSsid());
        ((TextView) findViewById(R.id.tv_select)).setOnClickListener(this);
        this.f56175c = (CheckBox) findViewById(R.id.cb_save_password);
        Button button = (Button) findViewById(R.id.btn_bottom);
        this.f56174b = button;
        button.setText(getString(R.string.common_next));
        this.f56174b.setEnabled(false);
        this.f56174b.setOnClickListener(this);
        this.f56173a = (DrawableEditText) findViewById(R.id.edit_password);
        kh();
        this.f56173a.getEditText().requestFocus();
        this.f56173a.getEditText().setFocusable(true);
        this.f56173a.getEditText().setFocusableInTouchMode(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh() {
        this.f56178f.setPassword(this.f56173a.getText().toString());
        ix.a.g(this.f56175c.isChecked(), this.f56178f);
        if (com.tplink.libbaseui.base.core.m.i()) {
            com.tplink.iot.view.quicksetup.base.j.I(this, BleConnectPlugKasaAPActivity.class, this.f56177e, this.f56178f, BR.playbackViewModel);
        } else {
            com.tplink.iot.view.quicksetup.base.j.I(this, BlePlugConnectAPActivity.class, this.f56177e, this.f56178f, BR.playbackViewModel);
        }
        lh();
    }

    private void kh() {
        this.f56173a.f(new a());
        String strC = g80.m.c(this.f56178f.getSsid());
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        this.f56173a.setText(strC);
        this.f56173a.setSelection(strC.length());
        this.f56175c.setChecked(true);
    }

    private void lh() {
        QuickSetupInfoBean quickSetupInfoBean = this.f56177e;
        if (quickSetupInfoBean != null) {
            s.O(quickSetupInfoBean.getDeviceType(), this.f56177e.getDeviceModel(), this.f56177e.getDeviceIdMD5());
        }
    }

    private void mh() {
        String ssid = this.f56178f.getSsid();
        String string = this.f56173a.getText().toString();
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_name_password, (ViewGroup) null, false);
        ((TextView) viewInflate.findViewById(R.id.tv_ssid)).setText(ssid);
        ((TextView) viewInflate.findViewById(R.id.tv_password)).setText(string);
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).setView(viewInflate).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_next, R.color.common_iot_main_blue, new b()).g(8, 8).create();
        this.f56176d = tPMaterialDialogV2Create;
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
        if (id2 == R.id.btn_bottom) {
            com.tplink.iot.view.quicksetup.base.j.O(this);
            mh();
        } else if (id2 == R.id.img_back) {
            finish();
        } else {
            if (id2 != R.id.tv_select) {
                return;
            }
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_qs_plug_network_input);
        ih();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tplink.iot.view.quicksetup.base.j.O(this);
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f56176d;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f56176d = null;
        }
        f0.j();
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ApPasswordInputActivity.this.f56174b.setEnabled(ApPasswordInputActivity.this.hh(editable.toString()));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
