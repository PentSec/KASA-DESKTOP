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
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.base.k;
import com.tplink.iot.view.quicksetup.bulb.kasa.SoftAPBulbConnectAPKasaActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class BulbApPasswordInputActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f55847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f55848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CheckBox f55849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private QuickSetupInfoBundle f55850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WirelessInfoParams f55851e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPMaterialDialogV2 f55852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private k f55853g;

    class b implements TPMaterialDialogV2.d {
        b() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            BulbApPasswordInputActivity.this.hh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh() {
        if (this.f55850d.inNeedDisplayInherit()) {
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
        this.f55853g = new k(this);
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        ((TextView) findViewById(R.id.tv_name)).setText(this.f55851e.getSsid());
        ((TextView) findViewById(R.id.tv_select)).setOnClickListener(this);
        this.f55849c = (CheckBox) findViewById(R.id.cb_save_password);
        Button button = (Button) findViewById(R.id.btn_bottom);
        this.f55848b = button;
        button.setText(getString(R.string.common_next));
        this.f55848b.setEnabled(false);
        this.f55848b.setOnClickListener(this);
        this.f55847a = (DrawableEditText) findViewById(R.id.edit_password);
        mh();
        this.f55847a.getEditText().requestFocus();
        this.f55847a.getEditText().setFocusable(true);
        this.f55847a.getEditText().setFocusableInTouchMode(true);
    }

    private void jh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55850d = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        this.f55851e = (WirelessInfoParams) extras.getSerializable("ap_ssid");
    }

    private void kh() {
        qh();
        BulbInheritBeforeSetQsInfoActivity.ih(this, this.f55850d, this.f55851e);
    }

    private void lh() {
        qh();
        if (m.i()) {
            SoftAPBulbConnectAPKasaActivity.yh(this, this.f55850d, this.f55851e);
        } else {
            SoftAPBulbConnectAPActivity.Eh(this, this.f55850d, this.f55851e);
        }
        s.O(this.f55850d.getDeviceType(), this.f55850d.getDeviceModel(), this.f55850d.getDeviceIdMD5());
        finish();
    }

    private void mh() {
        this.f55847a.f(new a());
        String strC = g80.m.c(this.f55851e.getSsid());
        qb0.a.f("wireless", "wirelessPwd=" + strC);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        this.f55847a.setText(strC);
        this.f55847a.setSelection(strC.length());
        this.f55849c.setChecked(true);
    }

    public static void nh(Context context, QuickSetupInfoBundle quickSetupInfoBundle, WirelessInfoParams wirelessInfoParams) {
        Intent intent = new Intent(context, (Class<?>) BulbApPasswordInputActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        if (wirelessInfoParams != null) {
            bundle.putSerializable("ap_ssid", wirelessInfoParams);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void oh() {
        if (ix.a.f(this, this.f55850d)) {
            lh();
        } else {
            this.f55853g.d(this.f55850d.getBulbSSID());
        }
    }

    private void ph() {
        String ssid = this.f55851e.getSsid();
        String string = this.f55847a.getText().toString();
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.layout_name_password, (ViewGroup) null, false);
        ((TextView) viewInflate.findViewById(R.id.tv_ssid)).setText(ssid);
        ((TextView) viewInflate.findViewById(R.id.tv_password)).setText(string);
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).setView(viewInflate).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_next, R.color.common_iot_main_blue, new b()).g(8, 8).create();
        this.f55852f = tPMaterialDialogV2Create;
        tPMaterialDialogV2Create.show();
    }

    private void qh() {
        this.f55851e.setPassword(this.f55847a.getText().toString());
        ix.a.g(this.f55849c.isChecked(), this.f55851e);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            j.O(this);
            ph();
        } else if (id2 == R.id.img_back || id2 == R.id.tv_select) {
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_softap_bulb_input_ap_pwd);
        jh();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j.O(this);
        k kVar = this.f55853g;
        if (kVar != null) {
            kVar.b();
        }
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55852f;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f55852f = null;
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            BulbApPasswordInputActivity.this.f55848b.setEnabled(BulbApPasswordInputActivity.this.ih(editable.toString()));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
