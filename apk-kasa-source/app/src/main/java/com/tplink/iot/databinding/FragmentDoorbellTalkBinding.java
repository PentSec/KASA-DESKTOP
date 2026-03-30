package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.DoorbellViewModel;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentDoorbellTalkBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f32701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f32703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f32704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f32706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f32707g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f32708i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f32709k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f32710o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f32711p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f32712q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f32713r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f32714s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected f f32715v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected DoorbellViewModel f32716w;

    protected FragmentDoorbellTalkBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, TextView textView, ImageView imageView3, TextView textView2, ImageView imageView4, TextView textView3, ImageView imageView5, ImageView imageView6, TextView textView4, TextView textView5, TextView textView6, TextView textView7, ToastTipBarView toastTipBarView) {
        super(obj, view, i11);
        this.f32701a = imageView;
        this.f32702b = imageView2;
        this.f32703c = textView;
        this.f32704d = imageView3;
        this.f32705e = textView2;
        this.f32706f = imageView4;
        this.f32707g = textView3;
        this.f32708i = imageView5;
        this.f32709k = imageView6;
        this.f32710o = textView4;
        this.f32711p = textView5;
        this.f32712q = textView6;
        this.f32713r = textView7;
        this.f32714s = toastTipBarView;
    }

    public abstract void d(@Nullable f fVar);

    public abstract void e(@Nullable DoorbellViewModel doorbellViewModel);
}
