package com.tplink.hellotp.ui.mvp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import q4.g;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractMvpFragment<V extends c, P extends b<V>> extends TPFragment implements q4.e<V, P>, c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected q4.f<V, P> f22610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected P f22611g;

    @Override // q4.e
    /* JADX INFO: renamed from: Ad, reason: merged with bridge method [inline-methods] */
    public void setPresenter(@NonNull P p11) {
        this.f22611g = p11;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        ud().d(bundle);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ud().a(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ud().onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ud().onDestroy();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ud().onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        ud().b();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ud().onPause();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ud().onResume();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ud().onSaveInstanceState(bundle);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ud().onStart();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ud().onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ud().c(view, bundle);
    }

    @Override // q4.e
    public abstract P td();

    @NonNull
    protected q4.f<V, P> ud() {
        if (this.f22610f == null) {
            this.f22610f = new g(this);
        }
        return this.f22610f;
    }

    @Override // q4.e
    public boolean ug() {
        FragmentActivity activity = getActivity();
        return getRetainInstance() && (activity != null && activity.isChangingConfigurations());
    }

    @Override // q4.e
    @NonNull
    public P getPresenter() {
        return this.f22611g;
    }

    @Override // q4.e
    @NonNull
    /* JADX INFO: renamed from: yd, reason: merged with bridge method [inline-methods] */
    public V getMvpView() {
        return this;
    }
}
