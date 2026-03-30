package com.tplink.iot.view.quicksetup.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.ble.PlugIoTLocationCustomActivity;
import com.tplink.iot.view.quicksetup.ble.PlugIoTLocationSelectActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import java.util.List;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class PlugNickNameInputActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DrawableEditText f56225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f56226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickSetupInfoBean f56227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f56228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickSetupViewModel f56229e;

    private void ih() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56227c = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
    }

    private void initView() {
        Button button = (Button) findViewById(R.id.btn_bottom);
        this.f56226b = button;
        button.setText(getString(R.string.common_next));
        this.f56226b.setEnabled(true);
        this.f56226b.setOnClickListener(this);
        this.f56225a = (DrawableEditText) findViewById(R.id.draw_edit_name);
        mh();
        this.f56225a.getEditText().requestFocus();
        this.f56225a.getEditText().setFocusable(true);
        this.f56225a.getEditText().setFocusableInTouchMode(true);
    }

    private void jh() {
        String string = this.f56225a.getText().toString();
        QuickSetupDeviceInfoBean quickSetupDeviceInfoBean = new QuickSetupDeviceInfoBean();
        quickSetupDeviceInfoBean.setNickname(string);
        if (com.tplink.iot.view.quicksetup.base.j.d0(this.f56227c)) {
            kh(quickSetupDeviceInfoBean);
        } else {
            lh(quickSetupDeviceInfoBean);
        }
        nh(string);
    }

    private void kh(QuickSetupDeviceInfoBean quickSetupDeviceInfoBean) {
        List<RoomInfo> listY0 = this.f56229e.y0();
        if (listY0 == null || listY0.isEmpty()) {
            s.t(this.f56227c);
            com.tplink.iot.view.quicksetup.base.j.G(this, PlugIoTLocationCustomActivity.class, this.f56227c, quickSetupDeviceInfoBean);
        } else {
            s.t(this.f56227c);
            com.tplink.iot.view.quicksetup.base.j.G(this, PlugIoTLocationSelectActivity.class, this.f56227c, quickSetupDeviceInfoBean);
        }
    }

    private void lh(QuickSetupDeviceInfoBean quickSetupDeviceInfoBean) {
        s.t(this.f56227c);
        com.tplink.iot.view.quicksetup.base.j.G(this, PlugLocationSelectActivity.class, this.f56227c, quickSetupDeviceInfoBean);
    }

    private void mh() {
        String strT = com.tplink.iot.view.quicksetup.base.j.t(this.f56227c);
        this.f56225a.setText(ix.b.j(com.tplink.iot.view.quicksetup.base.j.x(this.f56227c), strT));
        this.f56225a.f(new a());
    }

    private void nh(String str) {
        QuickSetupInfoBean quickSetupInfoBean = this.f56227c;
        if (quickSetupInfoBean != null) {
            s.n(quickSetupInfoBean.getDeviceType(), this.f56227c.getDeviceModel(), this.f56227c.getDeviceIdMD5(), str);
        }
    }

    public static void oh(Context context, QuickSetupInfoBean quickSetupInfoBean) {
        Intent intent = new Intent(context, (Class<?>) PlugNickNameInputActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("device_info_bean", quickSetupInfoBean);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_bottom) {
            return;
        }
        jh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        ih();
        if (com.tplink.iot.view.quicksetup.base.j.R(this.f56227c)) {
            QuickSetupInfoBean quickSetupInfoBean = this.f56227c;
            this.f56229e = (QuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBean == null ? "" : quickSetupInfoBean.getDeviceIdMD5())).get(QuickSetupViewModel.class);
        } else {
            this.f56229e = (QuickSetupViewModel) ViewModelProviders.of(this).get(QuickSetupViewModel.class);
        }
        setContentView(R.layout.activity_qs_plug_name_input);
        initView();
        s.w(this.f56227c);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tplink.iot.view.quicksetup.base.j.O(this);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(PlugNickNameInputActivity.this.f56228d.length() - 1, PlugNickNameInputActivity.this.f56228d.length());
                PlugNickNameInputActivity.this.f56225a.setText(editable);
                PlugNickNameInputActivity.this.f56225a.setSelection(editable.length());
            }
            PlugNickNameInputActivity.this.f56226b.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            PlugNickNameInputActivity.this.f56228d = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
