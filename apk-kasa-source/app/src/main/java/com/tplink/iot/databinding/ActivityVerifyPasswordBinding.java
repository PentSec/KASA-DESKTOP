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
public abstract class ActivityVerifyPasswordBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButtonFullScreenWidth f30524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CollapsingToolbarLayout f30525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextInputEditText f30526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextInputEditText f30527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f30528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f30529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Toolbar f30530g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f30531i;

    protected ActivityVerifyPasswordBinding(Object obj, View view, int i11, TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth, CollapsingToolbarLayout collapsingToolbarLayout, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, Toolbar toolbar, TextView textView) {
        super(obj, view, i11);
        this.f30524a = tPRefreshableButtonFullScreenWidth;
        this.f30525b = collapsingToolbarLayout;
        this.f30526c = textInputEditText;
        this.f30527d = textInputEditText2;
        this.f30528e = textInputLayout;
        this.f30529f = textInputLayout2;
        this.f30530g = toolbar;
        this.f30531i = textView;
    }
}
