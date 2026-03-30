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
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.base.k;
import com.tplink.iot.view.quicksetup.bulb.kasa.SoftAPBulbConnectAPKasaActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import g80.m;
import uo.s;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApWiFiPasswordInputActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f44491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextViewPlus f44492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CheckBox f44493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private QuickSetupInfoBundle f44494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WirelessInfoParams f44495e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPMaterialDialogV2 f44496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private k f44497g;

    class b implements TPMaterialDialogV2.d {
        b() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            KasaSoftApWiFiPasswordInputActivity.this.hh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh() {
        if (this.f44494d.inNeedDisplayInherit()) {
            kh();
        } else {
            oh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ih(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 8 || str.length() > 64) {
            return false;
        }
        return vb0.b.b(str);
    }

    private void initView() {
        z.n(this, (ScrollView) findViewById(R.id.scrollview));
        this.f44497g = new k(this);
        ((ImageView) findViewById(R.id.image_nav_back)).setOnClickListener(this);
        ((TextView) findViewById(R.id.tv_name)).setText(this.f44495e.getSsid());
        ((TextView) findViewById(R.id.tv_select)).setOnClickListener(this);
        this.f44493c = (CheckBox) findViewById(R.id.cb_save_password);
        TextViewPlus textViewPlus = (TextViewPlus) findViewById(R.id.btn_bottom);
        this.f44492b = textViewPlus;
        textViewPlus.setText(getString(R.string.common_next));
        this.f44492b.setEnabled(false);
        this.f44492b.setOnClickListener(this);
        this.f44491a = (DrawableEditText) findViewById(R.id.edit_password);
        mh();
        this.f44491a.getEditText().requestFocus();
        this.f44491a.getEditText().setFocusable(true);
        this.f44491a.getEditText().setFocusableInTouchMode(true);
    }

    private void jh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44494d = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        this.f44495e = (WirelessInfoParams) extras.getSerializable("ap_ssid");
    }

    private void kh() {
        qh();
        KasaSoftApInheritBeforeSetQsInfoActivity.hh(this, this.f44494d, this.f44495e);
    }

    private void lh() {
        qh();
        if (yc0.c.D(this.f44494d.getDeviceModel())) {
            SoftAPBulbConnectAPKasaActivity.yh(this, this.f44494d, this.f44495e);
        } else {
            KasaSoftApPairDeviceActivity.rh(this, this.f44494d, this.f44495e);
        }
        s.O(this.f44494d.getDeviceType(), this.f44494d.getDeviceModel(), this.f44494d.getDeviceIdMD5());
        finish();
    }

    private void mh() {
        this.f44491a.f(new a());
        String strC = m.c(this.f44495e.getSsid());
        qb0.a.f("wireless", "wirelessPwd=" + strC);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        this.f44491a.setText(strC);
        this.f44491a.setSelection(strC.length());
        this.f44493c.setChecked(true);
    }

    public static void nh(Context context, QuickSetupInfoBundle quickSetupInfoBundle, WirelessInfoParams wirelessInfoParams) {
        Intent intent = new Intent(context, (Class<?>) KasaSoftApWiFiPasswordInputActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        if (wirelessInfoParams != null) {
            bundle.putSerializable("ap_ssid", wirelessInfoParams);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void oh() {
        if (ix.a.f(this, this.f44494d)) {
            lh();
        } else {
            this.f44497g.d(this.f44494d.getBulbSSID());
        }
    }

    private void ph() {
        String ssid = this.f44495e.getSsid();
        String string = this.f44491a.getText().toString();
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_name_password, (ViewGroup) null, false);
        ((TextView) viewInflate.findViewById(R.id.tv_ssid)).setText(ssid);
        ((TextView) viewInflate.findViewById(R.id.tv_password)).setText(string);
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).setView(viewInflate).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_next, R.color.common_iot_main_blue, new b()).g(8, 8).create();
        this.f44496f = tPMaterialDialogV2Create;
        tPMaterialDialogV2Create.show();
    }

    private void qh() {
        this.f44495e.setPassword(this.f44491a.getText().toString());
        ix.a.g(this.f44493c.isChecked(), this.f44495e);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            j.O(this);
            ph();
        } else if (id2 == R.id.image_nav_back || id2 == R.id.tv_select) {
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_kasa_softap_wifi_password_input);
        jh();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j.O(this);
        k kVar = this.f44497g;
        if (kVar != null) {
            kVar.b();
        }
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f44496f;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f44496f = null;
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            KasaSoftApWiFiPasswordInputActivity.this.f44492b.setEnabled(KasaSoftApWiFiPasswordInputActivity.this.ih(editable.toString()));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
