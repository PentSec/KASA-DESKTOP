package com.hannesdorfmann.mosby.mvp;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import p4.a;
import p4.b;
import q4.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MvpActivity<V extends b, P extends a<V>> extends AppCompatActivity implements q4.b<V, P>, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected q4.a f9573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected P f9574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f9575c;

    @NonNull
    protected q4.a<V, P> eh() {
        if (this.f9573a == null) {
            this.f9573a = new c(this);
        }
        return this.f9573a;
    }

    @Override // q4.e
    @NonNull
    public P getPresenter() {
        return this.f9574b;
    }

    @Override // q4.b
    public Object md() {
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        super.onContentChanged();
        eh().onContentChanged();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        eh().onCreate(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        eh().onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        eh().onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        eh().b(bundle);
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        eh().c();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        eh().onResume();
    }

    @Override // androidx.view.ComponentActivity
    public final Object onRetainCustomNonConfigurationInstance() {
        return eh().a();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        eh().onSaveInstanceState(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        eh().onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        eh().onStop();
    }

    @Override // q4.e
    public void setPresenter(@NonNull P p11) {
        this.f9574b = p11;
    }

    @Override // q4.e
    public boolean ug() {
        return this.f9575c && isChangingConfigurations();
    }

    @Override // q4.e
    @NonNull
    public V getMvpView() {
        return this;
    }
}
