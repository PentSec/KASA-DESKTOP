package com.tplink.hellotp.ui.mvp;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractMvpActivity<V extends c, P extends b<V>> extends TPActivity implements q4.b<V, P> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected q4.a f22602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected P f22603g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f22604i;

    @Override // q4.b
    public Object md() {
        return null;
    }

    @Override // q4.e
    @NonNull
    /* JADX INFO: renamed from: oh, reason: merged with bridge method [inline-methods] */
    public abstract P td();

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        super.onContentChanged();
        ph().onContentChanged();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ph().onCreate(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ph().onDestroy();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        ph().onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ph().b(bundle);
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        ph().c();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        ph().onResume();
    }

    @Override // androidx.view.ComponentActivity
    public final Object onRetainCustomNonConfigurationInstance() {
        return ph().a();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ph().onSaveInstanceState(bundle);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        ph().onStart();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        ph().onStop();
    }

    @NonNull
    protected q4.a<V, P> ph() {
        if (this.f22602f == null) {
            this.f22602f = new q4.c(this);
        }
        return this.f22602f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q4.e
    @NonNull
    /* JADX INFO: renamed from: qh, reason: merged with bridge method [inline-methods] */
    public V getMvpView() {
        return (V) this;
    }

    @Override // q4.e
    @NonNull
    /* JADX INFO: renamed from: rh, reason: merged with bridge method [inline-methods] */
    public P getPresenter() {
        return this.f22603g;
    }

    @Override // q4.e
    /* JADX INFO: renamed from: sh, reason: merged with bridge method [inline-methods] */
    public void setPresenter(@NonNull P p11) {
        this.f22603g = p11;
    }

    @Override // q4.e
    public boolean ug() {
        return this.f22604i && isChangingConfigurations();
    }
}
