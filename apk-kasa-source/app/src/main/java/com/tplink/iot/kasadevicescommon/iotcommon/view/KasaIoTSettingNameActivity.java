package com.tplink.iot.kasadevicescommon.iotcommon.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.ui.ClearableEditTextPlus;
import com.tplink.iot.viewmodel.iotcommon.IoTSettingNameViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes4.dex */
public class KasaIoTSettingNameActivity extends BaseActivity implements TextWatcher, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f45452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IoTSettingNameViewModel f45453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f45454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f45455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f45456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ClearableEditTextPlus f45457f;

    private void eh() {
        View viewFindViewById = findViewById(R.id.btn_save);
        this.f45456e = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        ClearableEditTextPlus clearableEditTextPlus = (ClearableEditTextPlus) findViewById(R.id.text_device_name);
        this.f45457f = clearableEditTextPlus;
        clearableEditTextPlus.addTextChangedListener(this);
        String strW = this.f45453b.w();
        this.f45454c = strW;
        if (TextUtils.isEmpty(strW)) {
            ss.a.a(this.f45457f, this.f45453b.q(this), this.f45453b.v());
            gh(true);
        } else {
            this.f45457f.setText(this.f45454c);
            this.f45457f.setSelection(this.f45454c.length());
            gh(false);
        }
    }

    private void fh() {
        String string = this.f45457f.getText().toString();
        this.f45453b.A(string);
        uo.i.h(this.f45452a, string);
        finish();
    }

    private void gh(boolean z11) {
        this.f45456e.setEnabled(z11);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean zEquals = true;
        if (this.f45455d.toString().getBytes().length > this.f45453b.v()) {
            editable.delete(this.f45455d.length() - 1, this.f45455d.length());
            this.f45457f.setText(editable);
            this.f45457f.setSelection(editable.length());
        }
        if (this.f45456e != null) {
            if (TextUtils.isEmpty(editable.toString())) {
                zEquals = false;
            } else if (!TextUtils.isEmpty(this.f45454c)) {
                zEquals = true ^ this.f45454c.equals(editable.toString());
            }
            gh(zEquals);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_save) {
            fh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_kasa_iot_setting_name);
        this.f45452a = getIntent().getStringExtra("device_id_md5");
        this.f45453b = (IoTSettingNameViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, this.f45452a)).get(IoTSettingNameViewModel.class);
        eh();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f45455d = charSequence;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
