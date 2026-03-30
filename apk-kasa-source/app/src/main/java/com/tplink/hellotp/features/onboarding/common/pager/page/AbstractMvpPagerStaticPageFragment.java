package com.tplink.hellotp.features.onboarding.common.pager.page;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import q4.e;
import q4.f;
import q4.g;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractMvpPagerStaticPageFragment<V extends c, P extends b<V>> extends PagerStaticPageFragment implements e<V, P>, c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected f<V, P> f18690o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected P f18691p;

    @Override // q4.e
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public abstract P td();

    @NonNull
    protected f<V, P> Sd() {
        if (this.f18690o == null) {
            this.f18690o = new g(this);
        }
        return this.f18690o;
    }

    @Override // q4.e
    /* JADX INFO: renamed from: ce, reason: merged with bridge method [inline-methods] */
    public void setPresenter(@NonNull P p11) {
        this.f18691p = p11;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        Sd().d(bundle);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        Sd().a(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Sd().onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Sd().onDestroy();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Sd().onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        Sd().b();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Sd().onPause();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Sd().onResume();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Sd().onSaveInstanceState(bundle);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Sd().onStart();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Sd().onStop();
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Sd().c(view, bundle);
    }

    @Override // q4.e
    public boolean ug() {
        FragmentActivity activity = getActivity();
        return getRetainInstance() && (activity != null && activity.isChangingConfigurations());
    }

    @Override // q4.e
    @NonNull
    public P getPresenter() {
        return this.f18691p;
    }

    @Override // q4.e
    @NonNull
    /* JADX INFO: renamed from: Wd, reason: merged with bridge method [inline-methods] */
    public V getMvpView() {
        return this;
    }
}
