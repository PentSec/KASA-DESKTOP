package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.InfoDialogFragment;
import com.tplink.hellotp.util.r;
import on.d;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class TPFragment extends Fragment implements TPActivity.d, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f21517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected View f21518b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f21519c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private d f21521e;

    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public void run() {
            if (TPFragment.this.f21520d || TPFragment.this.cd()) {
                TPFragment.this.f21520d = true;
                TPFragment tPFragment = TPFragment.this;
                tPFragment.L2(tPFragment, true);
            }
        }
    }

    private void Tc() {
        if (getView() != null) {
            getView().post(new a());
        }
    }

    private void Uc() {
        if (this.f21520d || cd()) {
            this.f21520d = false;
            L2(this, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cd() {
        return getView() != null && getView().getGlobalVisibleRect(new Rect());
    }

    @Override // on.d
    public void L2(Fragment fragment, boolean z11) {
        d dVar = this.f21521e;
        if (dVar != null) {
            dVar.L2(fragment, z11);
        }
    }

    protected void Rc(String str) {
        if (this.f21519c) {
            r.e(str, "cancelProgressDialog()");
            ln.b.g((AppCompatActivity) getActivity(), str);
        }
    }

    public String Vc() {
        return null;
    }

    protected void Wc() {
        if (getActivity() == null || ((AppCompatActivity) getActivity()).getSupportActionBar() == null) {
            return;
        }
        ((AppCompatActivity) getActivity()).getSupportActionBar().hide();
    }

    protected void Yc(View view) {
        if (view == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
        if (inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(view.getApplicationWindowToken(), 0);
        }
    }

    protected boolean Zc() {
        return this.f21519c;
    }

    protected void gd(boolean z11) {
        this.f21519c = z11;
    }

    public void jd(@Nullable d dVar) {
        this.f21521e = dVar;
    }

    protected void kd(View view) {
        InputMethodManager inputMethodManager;
        if (view == null || (inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method")) == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.toggleSoftInputFromWindow(view.getApplicationWindowToken(), 1, 0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (Vc() != null) {
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            if (appCompatActivity.getSupportActionBar() != null) {
                appCompatActivity.getSupportActionBar().setTitle(Vc());
            }
        }
        this.f21517a = i.u();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f21518b = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f21519c = false;
        Uc();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Tc();
        this.f21519c = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        this.f21519c = false;
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f21519c = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    protected void pd(String str, String str2, String str3) {
        r.e(str3, "show dialog - " + str);
        InfoDialogFragment infoDialogFragment = new InfoDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
        infoDialogFragment.setArguments(bundle);
        infoDialogFragment.setCancelable(false);
        infoDialogFragment.show(getChildFragmentManager(), str3);
    }

    protected void qd(String str, String str2) {
        rd(str, str2, true);
    }

    protected void rd(String str, String str2, boolean z11) {
        if (this.f21519c) {
            r.e(str2, "showProgressDialog() - Message: " + str);
            ln.b.f((AppCompatActivity) getActivity(), str2, str);
        }
    }

    protected boolean sd() {
        return this.f21517a.x();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        this.f21520d = z11;
        if (isResumed()) {
            L2(this, this.f21520d);
        }
    }

    @Override // androidx.fragment.app.Fragment, ub.b
    public void startActivity(Intent intent) {
        super.startActivity(intent);
        getActivity().overridePendingTransition(0, 0);
    }

    public void onWindowFocusChanged(boolean z11) {
    }

    public void l6() {
    }
}
