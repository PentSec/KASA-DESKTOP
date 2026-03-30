package com.tplink.iot.kasadevices.onboarding.softap.view.quicksetup;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.databinding.LayoutKasaOnboardingQsLocationCustomBinding;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import java.util.ArrayList;
import uo.s;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApQsLocationCustomActivity extends BaseActivity implements View.OnClickListener, FlowTagLayout.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LayoutKasaOnboardingQsLocationCustomBinding f44537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DrawableEditText f44538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ButtonWithProgress f44539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private QuickSetupInfoBundle f44540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickSetupDeviceInfoBean f44541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f44542f;

    private void ih() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44540d = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        this.f44541e = (QuickSetupDeviceInfoBean) extras.getSerializable("device_info");
    }

    private void initView() {
        this.f44537a.d(this);
        ButtonWithProgress buttonWithProgress = this.f44537a.f37379b;
        this.f44539c = buttonWithProgress;
        buttonWithProgress.setEnabled(false);
        DrawableEditText drawableEditText = this.f44537a.f37380c;
        this.f44538b = drawableEditText;
        drawableEditText.f(new a());
        this.f44538b.getEditText().requestFocus();
        this.f44538b.getEditText().setFocusable(true);
        this.f44538b.getEditText().setFocusableInTouchMode(true);
        this.f44537a.f37381d.setFlowTagLayout(jh(), this);
    }

    private ArrayList<String> jh() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (EnumDeviceNicknameType enumDeviceNicknameType : EnumDeviceNicknameType.values()) {
            if (enumDeviceNicknameType != EnumDeviceNicknameType.CUSTOM) {
                arrayList.add(EnumDeviceNicknameType.fromType(enumDeviceNicknameType));
            }
        }
        return arrayList;
    }

    private void kh() {
        String string = this.f44538b.getText().toString();
        this.f44541e.setLocation(string);
        ix.a.b(this, KasaSoftApQsAvatarActivity.class, this.f44540d, this.f44541e);
        s.m(this.f44540d.getDeviceType(), this.f44540d.getDeviceModel(), this.f44540d.getDeviceIdMD5(), string, true);
    }

    @Override // com.tplink.iot.widget.FlowTagLayout.c
    public void gc(String str) {
        q.q(this.f44538b, str);
        j.O(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.button_with_progress) {
            kh();
        } else {
            if (id2 != R.id.image_nav_back) {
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
        this.f44537a = (LayoutKasaOnboardingQsLocationCustomBinding) DataBindingUtil.setContentView(this, R.layout.layout_kasa_onboarding_qs_location_custom);
        ih();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j.O(this);
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().getBytes().length > 64) {
                editable.delete(KasaSoftApQsLocationCustomActivity.this.f44542f.length() - 1, KasaSoftApQsLocationCustomActivity.this.f44542f.length());
                KasaSoftApQsLocationCustomActivity.this.f44538b.setText(editable);
                KasaSoftApQsLocationCustomActivity.this.f44538b.setSelection(editable.length());
            }
            KasaSoftApQsLocationCustomActivity.this.f44539c.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            KasaSoftApQsLocationCustomActivity.this.f44542f = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
