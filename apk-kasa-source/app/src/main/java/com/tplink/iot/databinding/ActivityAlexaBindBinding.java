package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtpnetwork.libwss.bean.LinkingInfoResult;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAlexaBindBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f25550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f25551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f25552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f25553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f25554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f25555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f25556g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<LinkingInfoResult> f25557i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Drawable> f25558k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<String> f25559o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<String> f25560p;

    protected ActivityAlexaBindBinding(Object obj, View view, int i11, TextView textView, Button button, ImageView imageView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f25550a = textView;
        this.f25551b = button;
        this.f25552c = imageView;
        this.f25553d = textView2;
        this.f25554e = textView3;
        this.f25555f = textView4;
        this.f25556g = textView5;
    }

    public abstract void d(@Nullable MutableLiveData<Drawable> mutableLiveData);

    public abstract void e(@Nullable MutableLiveData<String> mutableLiveData);

    public abstract void f(@Nullable MutableLiveData<String> mutableLiveData);

    public abstract void h(@Nullable MutableLiveData<LinkingInfoResult> mutableLiveData);
}
