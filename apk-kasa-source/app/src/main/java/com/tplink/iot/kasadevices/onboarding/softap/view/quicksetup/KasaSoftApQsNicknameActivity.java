package com.tplink.iot.kasadevices.onboarding.softap.view.quicksetup;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.nameedittext.SetNameEditTextPlus;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.LayoutKasaOnboardingQsNicknameBinding;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import ix.b;
import java.util.List;
import uo.s;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApQsNicknameActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SetNameEditTextPlus f44550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ButtonWithProgress f44551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutKasaOnboardingQsNicknameBinding f44552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private QuickSetupInfoBundle f44553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f44554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BulbQuickSetupViewModel f44555f;

    private void ih() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44553d = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    private void initView() {
        this.f44552c.d(this);
        this.f44552c.f37404c.setVisibility(8);
        ButtonWithProgress buttonWithProgress = this.f44552c.f37403b;
        this.f44551b = buttonWithProgress;
        buttonWithProgress.setEnabled(true);
        this.f44551b.setButtonText(getString(R.string.common_next));
        SetNameEditTextPlus setNameEditTextPlus = this.f44552c.f37406e;
        this.f44550a = setNameEditTextPlus;
        setNameEditTextPlus.setText(b.j(this.f44553d.getDeviceType(), this.f44553d.getDeviceModel()));
        kh();
        this.f44550a.requestFocus();
        this.f44550a.setFocusable(true);
        this.f44550a.setFocusableInTouchMode(true);
    }

    private void jh() {
        Editable text = this.f44550a.getText();
        String string = text != null ? text.toString() : "";
        QuickSetupDeviceInfoBean quickSetupDeviceInfoBean = new QuickSetupDeviceInfoBean();
        quickSetupDeviceInfoBean.setNickname(string);
        List<RoomInfo> listN0 = this.f44555f.n0();
        if (listN0 == null || listN0.isEmpty()) {
            ix.a.b(this, KasaSoftApQsLocationCustomActivity.class, this.f44553d, quickSetupDeviceInfoBean);
        } else {
            ix.a.b(this, KasaSoftApQsLocationSelectActivity.class, this.f44553d, quickSetupDeviceInfoBean);
        }
        s.n(this.f44553d.getDeviceType(), this.f44553d.getDeviceModel(), this.f44553d.getDeviceIdMD5(), string);
    }

    private void kh() {
        this.f44550a.addTextChangedListener(new a());
    }

    public static void lh(Context context, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) KasaSoftApQsNicknameActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.button_with_progress) {
            return;
        }
        jh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        ih();
        this.f44552c = (LayoutKasaOnboardingQsNicknameBinding) DataBindingUtil.setContentView(this, R.layout.layout_kasa_onboarding_qs_nickname);
        QuickSetupInfoBundle quickSetupInfoBundle = this.f44553d;
        BulbQuickSetupViewModel bulbQuickSetupViewModel = (BulbQuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBundle == null ? "" : quickSetupInfoBundle.getDeviceIdMD5())).get(BulbQuickSetupViewModel.class);
        this.f44555f = bulbQuickSetupViewModel;
        bulbQuickSetupViewModel.i1(this.f44553d.getDeviceModel());
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j.O(this);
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
                editable.delete(KasaSoftApQsNicknameActivity.this.f44554e.length() - 1, KasaSoftApQsNicknameActivity.this.f44554e.length());
                KasaSoftApQsNicknameActivity.this.f44550a.setText(editable);
                KasaSoftApQsNicknameActivity.this.f44550a.setSelection(editable.length());
            }
            boolean z11 = !TextUtils.isEmpty(editable);
            KasaSoftApQsNicknameActivity.this.f44551b.setEnabled(z11);
            KasaSoftApQsNicknameActivity.this.f44551b.setAlpha(z11 ? 1.0f : 0.5f);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            KasaSoftApQsNicknameActivity.this.f44554e = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
