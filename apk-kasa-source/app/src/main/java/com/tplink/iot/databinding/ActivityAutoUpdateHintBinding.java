package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAutoUpdateHintBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f25665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f25666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f25667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f25670f;

    protected ActivityAutoUpdateHintBinding(Object obj, View view, int i11, TextView textView, Button button, TextView textView2, RelativeLayout relativeLayout, LinearLayout linearLayout, TextView textView3) {
        super(obj, view, i11);
        this.f25665a = textView;
        this.f25666b = button;
        this.f25667c = textView2;
        this.f25668d = relativeLayout;
        this.f25669e = linearLayout;
        this.f25670f = textView3;
    }
}
