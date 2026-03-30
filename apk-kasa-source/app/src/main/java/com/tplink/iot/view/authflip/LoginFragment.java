package com.tplink.iot.view.authflip;

import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.iot.mfa.login.view.CodeMethod;
import com.tplink.iot.mfa.login.view.RequestTooMuchCodDialog;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplinkra.iot.ErrorConstants;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class LoginFragment extends BaseAppFlipFragment implements View.OnClickListener, TextWatcher {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f49380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DrawableEditText f49381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DrawableEditText f49382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f49383g;

    class a implements Observer<p20.a<zy.n<LoginV2Result>>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<zy.n<LoginV2Result>> aVar) {
            zy.n<LoginV2Result> nVarA = aVar.a();
            if (nVarA == null) {
                return;
            }
            LoginFragment.this.Rc(nVarA);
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
            if (numA.intValue() == 5) {
                LoginFragment.this.f49361c.d0();
                return;
            }
            if (numA.intValue() == 6) {
                RequestTooMuchCodDialog.INSTANCE.a(LoginFragment.this.getParentFragmentManager());
                f0.j();
                return;
            }
            f0.j();
            if (numA.intValue() == 1) {
                LoginFragment.this.f49361c.r0(CodeMethod.PUSH);
                LoginFragment.this.f49361c.s0(true);
            } else if (numA.intValue() == 2) {
                LoginFragment.this.f49361c.r0(CodeMethod.PUSH);
                LoginFragment.this.f49361c.s0(false);
            } else if (numA.intValue() == 3) {
                LoginFragment.this.f49361c.r0(CodeMethod.EMAIL);
                LoginFragment.this.f49361c.s0(true);
            } else if (numA.intValue() == 4) {
                LoginFragment.this.f49361c.r0(CodeMethod.EMAIL);
                LoginFragment.this.f49361c.s0(false);
            }
            if (LoginFragment.this.f49360b != null) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("bundle_anim_tag", true);
                LoginFragment.this.f49360b.Od("VerifyLoginCodeFragment", bundle);
            }
        }
    }

    private String Pc() {
        return Zc() ? this.f49381e.getText().toString().trim() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rc(zy.n<LoginV2Result> nVar) {
        if (nVar.b() != 0 || nVar.a() == null) {
            f0.C(getActivity(), getString(R.string.account_login_common_failed_tip));
            return;
        }
        LoginV2Result loginV2ResultA = nVar.a();
        int iD = r10.a.d(loginV2ResultA.getErrorCode());
        int lockedMinutes = loginV2ResultA.getLockedMinutes();
        if (iD == -20212) {
            this.f49361c.n0(this.f49381e.getText().toString().trim(), this.f49382f.getText().toString());
        }
        if (iD == -20677) {
            String mfaProcessId = loginV2ResultA.getMfaProcessId();
            String strTrim = this.f49381e.getText().toString().trim();
            String string = this.f49382f.getText().toString();
            this.f49361c.w0(strTrim);
            this.f49361c.x0(string);
            this.f49361c.u0(mfaProcessId);
            this.f49361c.t0(loginV2ResultA.getMfaEmail());
            this.f49361c.c0(strTrim, string);
            return;
        }
        f0.j();
        if (iD == -23003) {
            com.tplink.iot.Utils.e.m(getActivity());
            return;
        }
        if (iD == -20661) {
            com.tplink.iot.Utils.e.g(getActivity(), lockedMinutes, Pc());
            return;
        }
        if (iD == -20615 || iD == -20200) {
            Yc();
            return;
        }
        if (iD == 0) {
            h2 h2Var = this.f49360b;
            if (h2Var != null) {
                h2Var.Od("AuthFragment", null);
                return;
            }
            return;
        }
        switch (iD) {
            case ErrorConstants.APP_ACCOUNT_INACTIVE /* -20602 */:
                Wc();
                break;
            case ErrorConstants.APP_CREDENTIAL_MISMATCH /* -20601 */:
                int failedAttempts = loginV2ResultA.getFailedAttempts();
                int remainAttempts = loginV2ResultA.getRemainAttempts();
                int remainAttempts2 = loginV2ResultA.getRemainAttempts() + loginV2ResultA.getFailedAttempts();
                if (failedAttempts == remainAttempts2) {
                    com.tplink.iot.Utils.e.g(getActivity(), lockedMinutes, Pc());
                } else if (remainAttempts != 1) {
                    Yc();
                } else {
                    com.tplink.iot.Utils.e.i(getActivity(), remainAttempts, remainAttempts2, lockedMinutes);
                }
                break;
            case -20600:
                Vc();
                break;
            default:
                f0.C(getActivity(), getString(R.string.account_login_common_failed_tip));
                break;
        }
    }

    private void Tc() {
        this.f49380d = (TextView) this.f49359a.findViewById(R.id.tv_incorrect_info);
        this.f49381e = (DrawableEditText) this.f49359a.findViewById(R.id.et_account_email);
        this.f49382f = (DrawableEditText) this.f49359a.findViewById(R.id.et_account_password);
        TextView textView = (TextView) this.f49359a.findViewById(R.id.btn_login);
        this.f49383g = textView;
        textView.setOnClickListener(this);
        this.f49381e.f(this);
        this.f49382f.f(this);
        this.f49359a.findViewById(R.id.tv_login_forget).setOnClickListener(this);
        this.f49381e.setText(this.f49361c.Y());
        Selection.setSelection(this.f49381e.getText(), this.f49381e.getText().length());
    }

    private void Uc() {
        this.f49361c.T().observe(this, new a());
        this.f49361c.a0().observe(this, new b());
    }

    private void Vc() {
        TSnackbar.B(this, R.string.cloud_account_login_not_reg, 0).G(R.string.register_sign_up, new c()).J(getResources().getColor(R.color.common_iot_main_blue)).O();
    }

    private void Wc() {
        new TPMaterialDialogV2.Builder(getActivity()).i(R.string.resend_activation_email_confirm, R.color.common_iot_dark_black).o(R.string.common_resend, R.color.common_iot_main_blue, new d()).l(R.string.common_cancel, R.color.common_iot_light_black, null).setCancelable(false).c(false).g(8, 8).show();
    }

    private void Yc() {
        this.f49380d.setVisibility(0);
        this.f49380d.setText(R.string.account_login_incorrect_email_or_psw_tip_v2);
    }

    private boolean Zc() {
        return this.f49381e.getText().toString().length() > 0;
    }

    private boolean cd() {
        return Zc() && gd();
    }

    private boolean gd() {
        return this.f49382f.getText().toString().length() > 0;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.f49383g.setEnabled(cd());
        this.f49380d.setVisibility(8);
    }

    @Override // com.tplink.iot.view.authflip.BaseAppFlipFragment
    public int getLayoutId() {
        return R.layout.fragment_login;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.btn_login) {
            if (id2 != R.id.tv_login_forget) {
                return;
            }
            this.f49361c.w0(this.f49381e.getText().toString().trim());
            h2 h2Var = this.f49360b;
            if (h2Var != null) {
                h2Var.Od("ForgetPasswordFragment", null);
                return;
            }
            return;
        }
        com.tplink.iot.view.quicksetup.base.j.O(getActivity());
        this.f49380d.setVisibility(8);
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity);
        if (!wb0.b.g(activity)) {
            f0.C(getActivity(), getString(R.string.no_internet_connection_tip));
        } else {
            f0.w(getActivity());
            this.f49361c.n0(this.f49381e.getText().toString().trim(), this.f49382f.getText().toString());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Tc();
        Uc();
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    class d implements TPMaterialDialogV2.d {
        d() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
