package com.tplink.iot.view.quicksetup.common;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;

/* JADX INFO: loaded from: classes5.dex */
public class PlugLocationCustomActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f56214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QuickSetupInfoBean f56215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f56216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f56217d;

    private void hh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56215b = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
        this.f56216c = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
    }

    private void ih() {
        this.f56216c.setLocation(ac0.a.c(this.f56214a.getText().toString()));
        com.tplink.iot.view.quicksetup.base.j.G(this, PlugIconSelectActivity.class, this.f56215b, this.f56216c);
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        Button button = (Button) findViewById(R.id.btn_bottom);
        button.setText(getString(R.string.common_next));
        button.setOnClickListener(this);
        button.setEnabled(false);
        DrawableEditText drawableEditText = (DrawableEditText) findViewById(R.id.draw_edit_text);
        this.f56214a = drawableEditText;
        drawableEditText.f(new a(button));
        this.f56214a.getEditText().requestFocus();
        this.f56214a.getEditText().setFocusable(true);
        this.f56214a.getEditText().setFocusableInTouchMode(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            ih();
        } else {
            if (id2 != R.id.img_back) {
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
        setContentView(R.layout.activity_qs_plug_location_custom);
        hh();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tplink.iot.view.quicksetup.base.j.O(this);
    }

    class a implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Button f56218a;

        a(Button button) {
            this.f56218a = button;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(PlugLocationCustomActivity.this.f56217d.length() - 1, PlugLocationCustomActivity.this.f56217d.length());
                PlugLocationCustomActivity.this.f56214a.setText(editable);
                PlugLocationCustomActivity.this.f56214a.setSelection(editable.length());
            }
            this.f56218a.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            PlugLocationCustomActivity.this.f56217d = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
