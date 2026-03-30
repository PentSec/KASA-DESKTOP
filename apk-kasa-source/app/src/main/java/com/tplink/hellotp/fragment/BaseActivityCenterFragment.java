package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.ProgressDialogFragment;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.core.BaseFragment;
import on.d;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class BaseActivityCenterFragment extends BaseFragment implements TPActivity.d, d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected i f21237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected View f21238d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f21239e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private d f21241g;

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
            if (BaseActivityCenterFragment.this.f21240f || BaseActivityCenterFragment.this.jd()) {
                BaseActivityCenterFragment.this.f21240f = true;
                BaseActivityCenterFragment baseActivityCenterFragment = BaseActivityCenterFragment.this;
                baseActivityCenterFragment.L2(baseActivityCenterFragment, true);
            }
        }
    }

    private void Zc() {
        if (getView() != null) {
            getView().post(new a());
        }
    }

    private void cd() {
        if (this.f21240f || jd()) {
            this.f21240f = false;
            L2(this, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean jd() {
        return getView() != null && getView().getGlobalVisibleRect(new Rect());
    }

    public void L2(Fragment fragment, boolean z11) {
        d dVar = this.f21241g;
        if (dVar != null) {
            dVar.L2(fragment, z11);
        }
    }

    protected void Yc(String str) {
        if (this.f21239e) {
            r.e(str, "cancelProgressDialog()");
            ProgressDialogFragment progressDialogFragment = (ProgressDialogFragment) getChildFragmentManager().findFragmentByTag(str);
            if (progressDialogFragment != null) {
                progressDialogFragment.dismissAllowingStateLoss();
            }
        }
    }

    public String gd() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void kd(String str, String str2) {
        pd(str, str2, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (gd() != null) {
            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            if (appCompatActivity.getSupportActionBar() != null) {
                appCompatActivity.getSupportActionBar().setTitle(gd());
            }
        }
        this.f21237c = i.u();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f21238d = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f21239e = false;
        cd();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Zc();
        this.f21239e = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        this.f21239e = false;
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f21239e = true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    protected void pd(String str, String str2, boolean z11) {
        if (this.f21239e) {
            r.e(str2, "showProgressDialog() - Message: " + str);
            if (((ProgressDialogFragment) getChildFragmentManager().findFragmentByTag(str2)) == null) {
                ProgressDialogFragment progressDialogFragment = new ProgressDialogFragment();
                Bundle bundle = new Bundle();
                bundle.putString("ProgressDialogFragment.args_message", str);
                progressDialogFragment.setArguments(bundle);
                progressDialogFragment.setCancelable(z11);
                progressDialogFragment.show(getChildFragmentManager(), str2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        this.f21240f = z11;
        if (isResumed()) {
            L2(this, this.f21240f);
        }
    }

    @Override // androidx.fragment.app.Fragment, ub.b
    public void startActivity(Intent intent) {
        super.startActivity(intent);
        getActivity().overridePendingTransition(0, 0);
    }

    @Override // com.tplink.hellotp.activity.TPActivity.d
    public void onWindowFocusChanged(boolean z11) {
    }

    @Override // com.tplink.hellotp.activity.TPActivity.d
    public void l6() {
    }
}
