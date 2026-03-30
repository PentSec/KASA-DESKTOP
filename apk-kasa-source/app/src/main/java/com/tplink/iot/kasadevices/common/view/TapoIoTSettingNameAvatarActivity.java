package com.tplink.iot.kasadevices.common.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.hellotp.features.device.setdevicename.setting.DeviceSetNameHelper;
import com.tplink.hellotp.features.devicesettings.common.deviceiconview.DevicePortraitAliasView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.iot.kasadevices.common.DeviceBackgroundResolver;
import com.tplink.iot.viewmodel.iotcommon.IoTSettingNameViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public class TapoIoTSettingNameAvatarActivity extends BaseActivity implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f42432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DrawableEditText f42433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MenuItem f42434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IoTSettingNameViewModel f42435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f42436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f42437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AppSVGImageView f42438g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f42439i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DevicePortraitAliasView f42440k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextInputLayout f42441o;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TapoIoTSettingNameAvatarActivity.this.fh();
            uo.i.t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fh() {
        Intent intent = new Intent(this, (Class<?>) IoTSettingAvatarKasaUIActivity.class);
        intent.putExtra("device_id_md5", this.f42432a);
        startActivityForResult(intent, 122);
    }

    public static void gh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) TapoIoTSettingNameAvatarActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    private void hh() {
        this.f42433b.setLineColor(R.color.red);
        this.f42439i.setTextColor(getResources().getColor(R.color.red));
    }

    private void ih() {
        String strF = DeviceBackgroundResolver.f(this.f42435d.s(), this.f42435d.u());
        if (TextUtils.isEmpty(strF)) {
            strF = "svg/devicesetting/childdevicesetname/hs107/hs107_left_side.svg";
        }
        this.f42438g.setImageAsset(strF);
    }

    private void jh() {
        this.f42440k.a();
        this.f42440k.setDeviceIconAlias(this.f42435d.r());
        findViewById(R.id.device_icon_view).setOnClickListener(new a());
    }

    private boolean kh() {
        this.f42441o.setErrorEnabled(false);
        this.f42433b.setLineColor(R.color.common_iot_main_blue);
        this.f42439i.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
        int iC = com.tplink.common.i.c(this.f42433b.getText().toString().trim());
        switch (iC) {
            case 4000:
                this.f42441o.setError(getString(R.string.set_child_name_empty_error_message));
                hh();
                break;
            case PlaybackException.ERROR_CODE_DECODER_INIT_FAILED /* 4001 */:
                this.f42441o.setError(getString(R.string.setting_name_allowed_char_withLen, 64));
                hh();
                break;
            case PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED /* 4002 */:
                this.f42441o.setError(getString(R.string.setting_name_no_special_char));
                hh();
                break;
        }
        TextInputLayout textInputLayout = this.f42441o;
        textInputLayout.setHintTextAppearance(textInputLayout.isErrorEnabled() ? R.style.TextInputLayout_ErrorAppearance : R.style.TextInputLayout_HintAppearance);
        return iC == 0;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean zEquals = true;
        if (this.f42437f.toString().getBytes().length > 80) {
            editable.delete(this.f42437f.length() - 1, this.f42437f.length());
            this.f42433b.setText(editable);
            this.f42433b.setSelection(editable.length());
        }
        if (this.f42434c != null) {
            if (TextUtils.isEmpty(editable.toString()) || editable.length() > 64) {
                zEquals = false;
            } else if (!TextUtils.isEmpty(this.f42436e)) {
                zEquals = true ^ this.f42436e.equals(editable.toString());
            }
            this.f42434c.setEnabled(zEquals);
        }
        kh();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 != 122 || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("switch");
        this.f42440k.a();
        this.f42440k.setDeviceIconAlias(this.f42435d.p(stringExtra));
        ih();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_iot_setting_name_and_icon_kasa_style);
        this.f42432a = getIntent().getStringExtra("device_id_md5");
        this.f42435d = (IoTSettingNameViewModel) ViewModelProviders.of(this, new TPBaseDeviceViewModelFactory(this, this.f42432a)).get(IoTSettingNameViewModel.class);
        setToolbarTitle(R.string.setting_device_name);
        this.f42438g = (AppSVGImageView) findViewById(R.id.svg_image_background);
        this.f42440k = (DevicePortraitAliasView) findViewById(R.id.device_icon_view);
        this.f42439i = (TextView) findViewById(R.id.title_device_name);
        TextInputLayout textInputLayout = (TextInputLayout) findViewById(R.id.text_input_layout_name);
        this.f42441o = textInputLayout;
        textInputLayout.setHint(getString(DeviceSetNameHelper.c(this.f42440k.getDeviceContext())));
        DrawableEditText drawableEditText = (DrawableEditText) findViewById(R.id.edit_device_name);
        this.f42433b = drawableEditText;
        drawableEditText.m();
        this.f42433b.f(this);
        String strW = this.f42435d.w();
        this.f42436e = strW;
        if (TextUtils.isEmpty(strW)) {
            String strQ = this.f42435d.q(this);
            com.tplink.iot.Utils.iot.q.r(this.f42433b, strQ, this.f42435d.v());
            setToolbarTitle(getString(R.string.set_child_name_title, strQ));
        } else {
            this.f42433b.setText(this.f42436e);
            this.f42433b.setSelection(this.f42436e.length());
            setToolbarTitle(getString(R.string.set_child_name_title, this.f42436e));
        }
        jh();
        ih();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.f42434c = menu.findItem(R.id.common_save);
        this.f42434c.setEnabled(this.f42433b != null && ((TextUtils.isEmpty(this.f42436e) && !TextUtils.isEmpty(this.f42433b.getText())) || !TextUtils.equals(this.f42436e, this.f42433b.getText().toString())));
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        String string = this.f42433b.getText().toString();
        this.f42435d.A(string);
        uo.i.h(this.f42432a, string);
        finish();
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f42437f = charSequence;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
