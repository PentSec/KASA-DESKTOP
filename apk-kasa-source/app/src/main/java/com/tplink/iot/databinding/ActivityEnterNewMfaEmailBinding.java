package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TPRefreshableButtonFullScreenWidth;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityEnterNewMfaEmailBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButtonFullScreenWidth f26751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CollapsingToolbarLayout f26752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextInputEditText f26753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f26754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Toolbar f26755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f26756f;

    protected ActivityEnterNewMfaEmailBinding(Object obj, View view, int i11, TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth, CollapsingToolbarLayout collapsingToolbarLayout, TextInputEditText textInputEditText, TextInputLayout textInputLayout, Toolbar toolbar, TextView textView) {
        super(obj, view, i11);
        this.f26751a = tPRefreshableButtonFullScreenWidth;
        this.f26752b = collapsingToolbarLayout;
        this.f26753c = textInputEditText;
        this.f26754d = textInputLayout;
        this.f26755e = toolbar;
        this.f26756f = textView;
    }
}
