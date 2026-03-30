package com.tplink.iot.view.login;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes5.dex */
public class RetrieveAccountByEmailActivity_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RetrieveAccountByEmailActivity f55433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f55434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f55435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f55436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f55437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextWatcher f55438g;

    class a implements View.OnFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RetrieveAccountByEmailActivity f55439a;

        a(RetrieveAccountByEmailActivity retrieveAccountByEmailActivity) {
            this.f55439a = retrieveAccountByEmailActivity;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            this.f55439a.onResetEmailFocusChange(view, z11);
        }
    }

    class b extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ RetrieveAccountByEmailActivity f55441c;

        b(RetrieveAccountByEmailActivity retrieveAccountByEmailActivity) {
            this.f55441c = retrieveAccountByEmailActivity;
        }

        @Override // b.b
        public void b(View view) {
            this.f55441c.resetPwd();
        }
    }

    class c extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ RetrieveAccountByEmailActivity f55443c;

        c(RetrieveAccountByEmailActivity retrieveAccountByEmailActivity) {
            this.f55443c = retrieveAccountByEmailActivity;
        }

        @Override // b.b
        public void b(View view) {
            this.f55443c.onContainerClicked();
        }
    }

    @UiThread
    public RetrieveAccountByEmailActivity_ViewBinding(RetrieveAccountByEmailActivity retrieveAccountByEmailActivity, View view) {
        this.f55433b = retrieveAccountByEmailActivity;
        View viewC = b.c.c(view, R.id.reset_email_et, "field 'mResetEmailEt' and method 'onResetEmailFocusChange'");
        retrieveAccountByEmailActivity.mResetEmailEt = (DrawableEditText) b.c.b(viewC, R.id.reset_email_et, "field 'mResetEmailEt'", DrawableEditText.class);
        this.f55434c = viewC;
        viewC.setOnFocusChangeListener(new a(retrieveAccountByEmailActivity));
        View viewC2 = b.c.c(view, R.id.reset_pwd_button, "field 'mResetPwdButton' and method 'resetPwd'");
        retrieveAccountByEmailActivity.mResetPwdButton = (Button) b.c.b(viewC2, R.id.reset_pwd_button, "field 'mResetPwdButton'", Button.class);
        this.f55435d = viewC2;
        viewC2.setOnClickListener(new b(retrieveAccountByEmailActivity));
        View viewC3 = b.c.c(view, R.id.activity_retrieve_account_container, "method 'onContainerClicked'");
        this.f55436e = viewC3;
        viewC3.setOnClickListener(new c(retrieveAccountByEmailActivity));
        View viewC4 = b.c.c(view, R.id.edit_text, "method 'EditTextChanged'");
        this.f55437f = viewC4;
        d dVar = new d(retrieveAccountByEmailActivity);
        this.f55438g = dVar;
        ((TextView) viewC4).addTextChangedListener(dVar);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        RetrieveAccountByEmailActivity retrieveAccountByEmailActivity = this.f55433b;
        if (retrieveAccountByEmailActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f55433b = null;
        retrieveAccountByEmailActivity.mResetEmailEt = null;
        retrieveAccountByEmailActivity.mResetPwdButton = null;
        this.f55434c.setOnFocusChangeListener(null);
        this.f55434c = null;
        this.f55435d.setOnClickListener(null);
        this.f55435d = null;
        this.f55436e.setOnClickListener(null);
        this.f55436e = null;
        ((TextView) this.f55437f).removeTextChangedListener(this.f55438g);
        this.f55438g = null;
        this.f55437f = null;
    }

    class d implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RetrieveAccountByEmailActivity f55445a;

        d(RetrieveAccountByEmailActivity retrieveAccountByEmailActivity) {
            this.f55445a = retrieveAccountByEmailActivity;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.f55445a.EditTextChanged();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
