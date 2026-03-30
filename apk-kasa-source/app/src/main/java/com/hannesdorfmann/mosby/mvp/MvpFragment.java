package com.hannesdorfmann.mosby.mvp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import p4.a;
import p4.b;
import q4.e;
import q4.f;
import q4.g;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MvpFragment<V extends b, P extends a<V>> extends Fragment implements e<V, P>, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected f<V, P> f9576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected P f9577b;

    @NonNull
    protected f<V, P> Jc() {
        if (this.f9576a == null) {
            this.f9576a = new g(this);
        }
        return this.f9576a;
    }

    @Override // q4.e
    @NonNull
    public P getPresenter() {
        return this.f9577b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        Jc().d(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        Jc().a(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Jc().onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Jc().onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Jc().onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        Jc().b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Jc().onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Jc().onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Jc().onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Jc().onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Jc().onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Jc().c(view, bundle);
    }

    @Override // q4.e
    public void setPresenter(@NonNull P p11) {
        this.f9577b = p11;
    }

    @Override // q4.e
    public boolean ug() {
        FragmentActivity activity = getActivity();
        return getRetainInstance() && (activity != null && activity.isChangingConfigurations());
    }

    @Override // q4.e
    @NonNull
    public V getMvpView() {
        return this;
    }
}
