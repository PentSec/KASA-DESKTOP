package com.tplink.iot.view.authflip;

import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.y0;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ForgetPasswordFragment extends BaseAppFlipFragment implements View.OnClickListener, TextWatcher {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DrawableEditText f49366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Button f49367e;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FragmentActivity activity = ForgetPasswordFragment.this.getActivity();
            Objects.requireNonNull(activity);
            activity.onBackPressed();
        }
    }

    class b implements Observer<p20.a<Integer>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Integer> aVar) {
            Integer numA = aVar.a();
            if (numA == null) {
                return;
            }
            ForgetPasswordFragment.this.Zc(numA);
        }
    }

    class c implements Observer<p20.a<Integer>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Integer> aVar) {
            Integer numA = aVar.a();
            if (numA == null) {
                return;
            }
            ForgetPasswordFragment.this.Yc(numA);
        }
    }

    class d implements f0.g {
        d() {
        }

        @Override // com.tplink.libbaseui.base.utils.f0.g
        public void onDismiss() {
            ForgetPasswordFragment forgetPasswordFragment = ForgetPasswordFragment.this;
            if (forgetPasswordFragment.f49360b != null) {
                forgetPasswordFragment.f49361c.w0(forgetPasswordFragment.f49366d.getText().toString().trim());
                ForgetPasswordFragment.this.f49360b.Od("LoginFragment", null);
            }
        }
    }

    private void Tc() {
        setHasOptionsMenu(true);
        ((Toolbar) this.f49359a.findViewById(R.id.toolbar)).setNavigationOnClickListener(new a());
        this.f49366d = (DrawableEditText) this.f49359a.findViewById(R.id.reset_email_et);
        Button button = (Button) this.f49359a.findViewById(R.id.reset_pwd_button);
        this.f49367e = button;
        button.setOnClickListener(this);
        this.f49366d.f(this);
        this.f49366d.setEmailList(Arrays.asList(getResources().getStringArray(R.array.email)));
        this.f49367e.setEnabled(false);
        this.f49366d.setText(this.f49361c.Y());
        Selection.setSelection(this.f49366d.getText(), this.f49366d.getText().length());
        this.f49366d.m();
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity);
        wb0.a.i(activity);
    }

    private void Uc() {
        this.f49361c.W().observe(this, new b());
        this.f49361c.M().observe(this, new c());
    }

    private void Vc() {
        TSnackbar.B(this, R.string.cloud_account_login_not_reg, -1).O();
    }

    private void Wc() {
        TSnackbar.B(this, R.string.email_not_activated, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Yc(Integer num) {
        f0.j();
        int iIntValue = num.intValue();
        if (iIntValue == -20200) {
            f0.C(getActivity(), getString(R.string.account_login_incorrect_email_or_psw_tip_v2));
        }
        switch (iIntValue) {
            case 16:
            case 17:
                f0.y(getActivity(), getString(R.string.common_waiting));
                this.f49361c.p0(this.f49366d.getText().toString().trim());
                break;
            case 18:
                Vc();
                break;
            case 19:
                Wc();
                break;
            default:
                f0.C(getActivity(), getString(R.string.account_check_email_common_failed_tip));
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zc(Integer num) {
        if (num == null) {
            f0.y(getActivity(), getString(R.string.common_waiting));
            return;
        }
        f0.j();
        int iIntValue = num.intValue();
        if (iIntValue == -21002) {
            com.tplink.iot.Utils.e.k(getActivity());
            return;
        }
        if (iIntValue == -20600) {
            Vc();
        } else if (iIntValue != -20200) {
            if (iIntValue != 0) {
                f0.C(getActivity(), getString(R.string.common_operation_failed));
                return;
            } else {
                f0.P(getActivity(), new d());
                return;
            }
        }
        f0.C(getActivity(), getString(R.string.account_login_incorrect_email_or_psw_tip_v2));
    }

    private void cd() {
        if (TextUtils.isEmpty(this.f49366d.getText().toString())) {
            this.f49367e.setEnabled(false);
        } else if (ac0.b.c(this.f49366d.getText().toString())) {
            this.f49367e.setEnabled(true);
        } else {
            this.f49367e.setEnabled(false);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (y0.d(this.f49366d.getText().toString())) {
            this.f49366d.setErrorText(R.string.account_invalid_email_address);
        } else {
            this.f49366d.setErrorText((CharSequence) null);
        }
        cd();
    }

    @Override // com.tplink.iot.view.authflip.BaseAppFlipFragment
    public int getLayoutId() {
        return R.layout.fragment_forget_password;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.reset_pwd_button) {
            return;
        }
        Jc();
        f0.w(getActivity());
        this.f49361c.G(this.f49366d.getText().toString().trim());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Tc();
        Uc();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
