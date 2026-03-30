package com.tplink.hellotp.features.device.setdevicename;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.common.i;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.ClearableEditTextPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.j;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractSetDeviceNameFragment extends AbstractMvpFragment<te.b, te.a> implements te.b, pn.d {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f15755z = AbstractSetDeviceNameFragment.class.getSimpleName() + "_TAG_PROGRESS_DIALOG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected View f15756i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected ButtonWithProgress f15757k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected TextView f15758o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private EditText f15759p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected TextInputLayout f15760q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected DeviceContext f15761r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f15762s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f15763v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnClickListener f15764w = new c();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextWatcher f15765x = new d();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView.OnEditorActionListener f15766y = new e();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractSetDeviceNameFragment.this.getActivity() == null || AbstractSetDeviceNameFragment.this.getFragmentManager() == null) {
                return;
            }
            FragmentManager fragmentManager = AbstractSetDeviceNameFragment.this.getFragmentManager();
            if (fragmentManager.getBackStackEntryCount() > 0) {
                if (AbstractSetDeviceNameFragment.this.getFragmentManager().findFragmentByTag(fragmentManager.getBackStackEntryAt(fragmentManager.getBackStackEntryCount() - 1).getName()) instanceof AbstractSetDeviceNameFragment) {
                    AbstractSetDeviceNameFragment abstractSetDeviceNameFragment = AbstractSetDeviceNameFragment.this;
                    abstractSetDeviceNameFragment.De(abstractSetDeviceNameFragment.f15759p);
                }
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractSetDeviceNameFragment.this.Yc(view);
            AbstractSetDeviceNameFragment.this.fe();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractSetDeviceNameFragment.this.le();
        }
    }

    class e implements TextView.OnEditorActionListener {
        e() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 6) {
                return false;
            }
            AbstractSetDeviceNameFragment.this.le();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void De(View view) {
        InputMethodManager inputMethodManager;
        if (!view.requestFocus() || (inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.showSoftInput(view, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fe(boolean z11) {
        this.f15757k.setEnabled(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ke() {
        this.f15760q.setErrorEnabled(false);
        int iB = i.b(this.f15759p.getText().toString().trim());
        switch (iB) {
            case 4000:
                this.f15760q.setError(getString(p.set_child_name_empty_error_message));
                break;
            case PlaybackException.ERROR_CODE_DECODER_INIT_FAILED /* 4001 */:
                this.f15760q.setError(getString(p.setting_name_allowed_char));
                break;
            case PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED /* 4002 */:
                this.f15760q.setError(getString(p.setting_name_no_special_char));
                break;
        }
        TextInputLayout textInputLayout = this.f15760q;
        textInputLayout.setHintTextAppearance(textInputLayout.isErrorEnabled() ? q.TextInputLayout_ErrorAppearance : q.TextInputLayout_HintAppearance);
        return iB == 0;
    }

    private boolean ce() {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("EXTRA_KEY_IS_ONBOARDING")) {
            return arguments.getBoolean("EXTRA_KEY_IS_ONBOARDING", false);
        }
        return false;
    }

    private DeviceContext de() {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("EXTRA_KEY_DEVICE_CONTEXT")) {
            return (DeviceContextImpl) arguments.getSerializable("EXTRA_KEY_DEVICE_CONTEXT");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fe() {
        if (getActivity() == null) {
            return;
        }
        getActivity().onBackPressed();
    }

    private void je(View view) {
        this.f15759p.clearFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void le() {
        if (Ke()) {
            getPresenter().z(this.f15761r, this.f15759p.getText().toString().trim());
            L(true);
            je(this.f15759p);
        }
    }

    private void me() {
        if (TextUtils.isEmpty(this.f15759p.getText())) {
            return;
        }
        this.f15759p.selectAll();
    }

    private void pe() {
        this.f15759p.postDelayed(new a(), 300L);
    }

    private void ve(DeviceContext deviceContext) {
        String deviceAlias = deviceContext.getDeviceAlias();
        if (TextUtils.isEmpty(deviceAlias) || com.tplink.hellotp.features.device.setdevicename.a.a(deviceContext)) {
            deviceAlias = "";
        }
        if (TextUtils.isEmpty(deviceAlias)) {
            return;
        }
        this.f15759p.setText(deviceAlias);
    }

    @Override // te.b
    public void Ib(DeviceContext deviceContext) {
        com.tplink.hellotp.features.onboarding.settingsetup.a aVar = this.f15763v;
        if (aVar != null) {
            aVar.a(deviceContext);
        }
    }

    @Override // te.b
    public void L(boolean z11) {
        if (z11) {
            ln.b.b((AppCompatActivity) getActivity(), f15755z);
            this.f15757k.c(true);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), f15755z);
            this.f15757k.b();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Wd, reason: merged with bridge method [inline-methods] */
    public te.a td() {
        return new te.c((u8.a) this.f21517a.h().get(u8.a.class), this.f21517a.c());
    }

    @Override // te.b
    public void bd(IOTResponse iOTResponse) {
        if (getView() == null) {
            return;
        }
        Snackbar.make(getView(), getString(p.text_something_went_wrong), 0).show();
        com.tplink.hellotp.features.onboarding.settingsetup.a aVar = this.f15763v;
        if (aVar != null) {
            aVar.a(this.f15761r);
        }
    }

    public void ne(DeviceContext deviceContext) {
        this.f15758o.setText(com.tplink.hellotp.features.device.setdevicename.a.c(getContext(), deviceContext));
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return this.f15762s;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    @Nullable
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f15761r = de();
        this.f15762s = ce();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_set_device_name, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f15756i = view.findViewById(u7.i.image_nav_back);
        this.f15758o = (TextView) view.findViewById(u7.i.text_subtitle);
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(u7.i.text_input_layout_name);
        this.f15760q = textInputLayout;
        textInputLayout.setHintAnimationEnabled(false);
        EditText editText = (EditText) view.findViewById(u7.i.text_device_name);
        this.f15759p = editText;
        if (editText instanceof ClearableEditTextPlus) {
            ((ClearableEditTextPlus) editText).d();
        }
        this.f15759p.addTextChangedListener(this.f15765x);
        this.f15759p.setOnEditorActionListener(this.f15766y);
        ButtonWithProgress buttonWithProgress = (ButtonWithProgress) view.findViewById(u7.i.button_with_progress);
        this.f15757k = buttonWithProgress;
        buttonWithProgress.setButtonText(getString(this.f15762s ? p.button_next : p.button_save));
        this.f15757k.setOnClickListener(this.f15764w);
        ve(this.f15761r);
        this.f15757k.setEnabled(!TextUtils.isEmpty(this.f15759p.getText()));
        me();
        this.f15760q.setHintAnimationEnabled(true);
        ne(this.f15761r);
        xe();
        pe();
    }

    public void re(com.tplink.hellotp.features.onboarding.settingsetup.a aVar) {
        this.f15763v = aVar;
    }

    protected void xe() {
        this.f15756i.setVisibility(this.f15762s ? 4 : 0);
        this.f15756i.setOnClickListener(new b());
    }

    class d implements TextWatcher {
        d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AbstractSetDeviceNameFragment.this.Fe(AbstractSetDeviceNameFragment.this.Ke());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
