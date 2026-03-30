package com.tplink.iot.view.quicksetup.ble;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.common.PlugIconSelectActivity;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import java.util.ArrayList;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class PlugIoTLocationCustomActivity extends BaseActivity implements View.OnClickListener, FlowTagLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f55750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QuickSetupInfoBean f55751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f55752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f55753d;

    private void hh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55751b = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
        this.f55752c = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
    }

    private ArrayList<String> ih() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (EnumDeviceNicknameType enumDeviceNicknameType : EnumDeviceNicknameType.values()) {
            if (enumDeviceNicknameType != EnumDeviceNicknameType.CUSTOM) {
                arrayList.add(EnumDeviceNicknameType.fromType(enumDeviceNicknameType));
            }
        }
        return arrayList;
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        Button button = (Button) findViewById(R.id.btn_bottom);
        button.setText(getString(R.string.common_next));
        button.setOnClickListener(this);
        button.setEnabled(false);
        DrawableEditText drawableEditText = (DrawableEditText) findViewById(R.id.draw_edit_text);
        this.f55750a = drawableEditText;
        drawableEditText.f(new a(button));
        this.f55750a.getEditText().requestFocus();
        this.f55750a.getEditText().setFocusable(true);
        this.f55750a.getEditText().setFocusableInTouchMode(true);
        ((FlowTagLayout) findViewById(R.id.flow_tag_layout)).setFlowTagLayout(ih(), this);
    }

    private void jh() {
        String string = this.f55750a.getText().toString();
        this.f55752c.setLocation(string);
        j.G(this, PlugIconSelectActivity.class, this.f55751b, this.f55752c);
        kh(string);
    }

    private void kh(String str) {
        QuickSetupInfoBean quickSetupInfoBean = this.f55751b;
        if (quickSetupInfoBean != null) {
            s.m(quickSetupInfoBean.getDeviceType(), this.f55751b.getDeviceModel(), this.f55751b.getDeviceIdMD5(), str, true);
        }
    }

    @Override // com.tplink.iot.widget.FlowTagLayout.c
    public void gc(String str) {
        q.q(this.f55750a, str);
        j.O(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            jh();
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
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_qs_bulb_location_custom);
        hh();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j.O(this);
    }

    class a implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Button f55754a;

        a(Button button) {
            this.f55754a = button;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(PlugIoTLocationCustomActivity.this.f55753d.length() - 1, PlugIoTLocationCustomActivity.this.f55753d.length());
                PlugIoTLocationCustomActivity.this.f55750a.setText(editable);
                PlugIoTLocationCustomActivity.this.f55750a.setSelection(editable.length());
            }
            this.f55754a.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            PlugIoTLocationCustomActivity.this.f55753d = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
