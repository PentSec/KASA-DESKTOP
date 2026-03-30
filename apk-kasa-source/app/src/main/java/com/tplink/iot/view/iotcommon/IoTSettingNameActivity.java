package com.tplink.iot.view.iotcommon;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.viewmodel.iotcommon.IoTSettingNameViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes5.dex */
public class IoTSettingNameActivity extends BaseActivity implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f51015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DrawableEditText f51016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MenuItem f51017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IoTSettingNameViewModel f51018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f51019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f51020f;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean zEquals = true;
        if (this.f51020f.toString().getBytes().length > this.f51018d.v()) {
            editable.delete(this.f51020f.length() - 1, this.f51020f.length());
            this.f51016b.setText(editable);
            this.f51016b.setSelection(editable.length());
        }
        if (this.f51017c != null) {
            if (TextUtils.isEmpty(editable.toString())) {
                zEquals = false;
            } else if (!TextUtils.isEmpty(this.f51019e)) {
                zEquals = true ^ this.f51019e.equals(editable.toString());
            }
            this.f51017c.setEnabled(zEquals);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_iot_setting_name);
        this.f51015a = getIntent().getStringExtra("device_id_md5");
        this.f51018d = (IoTSettingNameViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, this.f51015a)).get(IoTSettingNameViewModel.class);
        setToolbarTitle(R.string.setting_device_name);
        DrawableEditText drawableEditText = (DrawableEditText) findViewById(R.id.edit_device_name);
        this.f51016b = drawableEditText;
        drawableEditText.m();
        this.f51016b.f(this);
        String strW = this.f51018d.w();
        this.f51019e = strW;
        if (TextUtils.isEmpty(strW)) {
            q.r(this.f51016b, this.f51018d.q(this), this.f51018d.v());
        } else {
            this.f51016b.setText(this.f51019e);
            this.f51016b.setSelection(this.f51019e.length());
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.f51017c = menu.findItem(R.id.common_save);
        this.f51017c.setEnabled(this.f51016b != null && ((TextUtils.isEmpty(this.f51019e) && !TextUtils.isEmpty(this.f51016b.getText())) || !TextUtils.equals(this.f51019e, this.f51016b.getText().toString())));
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        String string = this.f51016b.getText().toString();
        this.f51018d.A(string);
        uo.i.h(this.f51015a, string);
        finish();
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f51020f = charSequence;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
