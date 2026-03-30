package com.tplink.iot.view.quicksetup.bulb;

import android.content.Context;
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
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.base.k;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class BulbApNamePasswordInputActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f55834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DrawableEditText f55835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f55836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private QuickSetupInfoBundle f55837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f55838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPMaterialDialogV2 f55839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TPMaterialDialogV2 f55840g;

    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            BulbApNamePasswordInputActivity.this.hh();
        }
    }

    class d implements TPMaterialDialogV2.d {
        d() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            BulbApNamePasswordInputActivity.this.hh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh() {
        if (this.f55837d.inNeedDisplayInherit()) {
            lh();
        } else {
            qh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ih() {
        return j.i(this.f55834a.getText().toString(), this.f55835b.getText().toString());
    }

    private void initView() {
        this.f55838e = new k(this);
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        this.f55834a = (DrawableEditText) findViewById(R.id.edit_name);
        this.f55835b = (DrawableEditText) findViewById(R.id.edit_password);
        Button button = (Button) findViewById(R.id.btn_bottom);
        this.f55836c = button;
        button.setText(getString(R.string.common_next));
        this.f55836c.setEnabled(false);
        this.f55836c.setOnClickListener(this);
        nh();
        oh();
        this.f55834a.getEditText().requestFocus();
        this.f55834a.getEditText().setFocusable(true);
        this.f55834a.getEditText().setFocusableInTouchMode(true);
    }

    private void jh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55837d = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    private WirelessInfoParams kh() {
        String string = this.f55834a.getText().toString();
        String string2 = this.f55835b.getText().toString();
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
        BulbInheritBeforeSetQsInfoActivity.ih(this, this.f55837d, kh());
    }

    private void mh() {
        SoftAPBulbConnectAPActivity.Eh(this, this.f55837d, kh());
        s.O(this.f55837d.getDeviceType(), this.f55837d.getDeviceModel(), this.f55837d.getDeviceIdMD5());
        finish();
    }

    private void nh() {
        this.f55834a.f(new a());
    }

    private void oh() {
        this.f55835b.f(new b());
    }

    public static void ph(Context context, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) BulbApNamePasswordInputActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void qh() {
        if (ix.a.f(this, this.f55837d)) {
            mh();
        } else {
            this.f55838e.d(this.f55837d.getBulbSSID());
        }
    }

    private void rh() {
        String string = this.f55834a.getText().toString();
        String string2 = this.f55835b.getText().toString();
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_name_password, (ViewGroup) null, false);
        ((TextView) viewInflate.findViewById(R.id.tv_ssid)).setText(string);
        ((TextView) viewInflate.findViewById(R.id.tv_password)).setText(string2);
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).setView(viewInflate).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_next, R.color.common_iot_main_blue, new d()).g(8, 8).create();
        this.f55840g = tPMaterialDialogV2Create;
        tPMaterialDialogV2Create.show();
    }

    private void sh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).setMessage(R.string.quicksetup_ap_password_key_none).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.quicksetup_ap_password_key_none_continue, R.color.common_iot_main_blue, new c()).g(8, 8).create();
        this.f55839f = tPMaterialDialogV2Create;
        tPMaterialDialogV2Create.show();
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
            j.O(this);
            if (TextUtils.isEmpty(this.f55835b.getText().toString())) {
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
        setContentView(R.layout.activity_softap_bulb_input_ap_name_pwd);
        jh();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j.O(this);
        k kVar = this.f55838e;
        if (kVar != null) {
            kVar.b();
        }
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55839f;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f55839f = null;
        }
        TPMaterialDialogV2 tPMaterialDialogV22 = this.f55840g;
        if (tPMaterialDialogV22 != null) {
            tPMaterialDialogV22.dismiss();
            this.f55840g = null;
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            BulbApNamePasswordInputActivity.this.f55836c.setEnabled(BulbApNamePasswordInputActivity.this.ih());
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
            BulbApNamePasswordInputActivity.this.f55836c.setEnabled(BulbApNamePasswordInputActivity.this.ih());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
