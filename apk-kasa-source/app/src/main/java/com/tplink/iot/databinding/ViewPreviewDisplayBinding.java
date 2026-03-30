package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.widget.camerapreview.DisplayViewState;
import com.tplink.libbaseui.base.widget.RoundImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ViewPreviewDisplayBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RoundImageView f38742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f38743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f38744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f38745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f38746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RoundImageView f38747g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final FrameLayout f38748i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f38749k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f38750o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final View f38751p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f38752q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f38753r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f38754s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<DisplayViewState> f38755v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f38756w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f38757x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<String> f38758y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f38759z;

    protected ViewPreviewDisplayBinding(Object obj, View view, int i11, LinearLayout linearLayout, RoundImageView roundImageView, ImageView imageView, TextView textView, TextView textView2, TextView textView3, RoundImageView roundImageView2, FrameLayout frameLayout, TextView textView4, TextView textView5, View view2, ImageView imageView2, TextView textView6, TextView textView7) {
        super(obj, view, i11);
        this.f38741a = linearLayout;
        this.f38742b = roundImageView;
        this.f38743c = imageView;
        this.f38744d = textView;
        this.f38745e = textView2;
        this.f38746f = textView3;
        this.f38747g = roundImageView2;
        this.f38748i = frameLayout;
        this.f38749k = textView4;
        this.f38750o = textView5;
        this.f38751p = view2;
        this.f38752q = imageView2;
        this.f38753r = textView6;
        this.f38754s = textView7;
    }

    public abstract void d(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void e(@Nullable MutableLiveData<String> mutableLiveData);

    public abstract void f(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void h(@Nullable MutableLiveData<Boolean> mutableLiveData);

    public abstract void i(@Nullable MutableLiveData<DisplayViewState> mutableLiveData);
}
