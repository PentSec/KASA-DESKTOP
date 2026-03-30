package com.tplink.hellotp.ui.mvp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import q4.g;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractMvpDialogFragment<V extends c, P extends b<V>> extends DialogFragment implements q4.e<V, P>, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected q4.f<V, P> f22608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected P f22609b;

    @Override // q4.e
    /* JADX INFO: renamed from: Jc */
    public abstract P i1();

    @NonNull
    protected q4.f<V, P> Lc() {
        if (this.f22608a == null) {
            this.f22608a = new g(this);
        }
        return this.f22608a;
    }

    @Override // q4.e
    /* JADX INFO: renamed from: Rc, reason: merged with bridge method [inline-methods] */
    public void setPresenter(@NonNull P p11) {
        this.f22609b = p11;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        Lc().d(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        Lc().a(activity);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lc().onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Lc().onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Lc().onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        Lc().b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Lc().onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Lc().onResume();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Lc().onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Lc().onStart();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Lc().onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Lc().c(view, bundle);
    }

    @Override // q4.e
    public boolean ug() {
        FragmentActivity activity = getActivity();
        return getRetainInstance() && (activity != null && activity.isChangingConfigurations());
    }

    @Override // q4.e
    @NonNull
    public P getPresenter() {
        return this.f22609b;
    }

    @Override // q4.e
    @NonNull
    /* JADX INFO: renamed from: Pc, reason: merged with bridge method [inline-methods] */
    public V getMvpView() {
        return this;
    }
}
