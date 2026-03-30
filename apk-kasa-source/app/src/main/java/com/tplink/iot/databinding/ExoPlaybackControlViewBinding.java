package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ExoPlaybackControlViewBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f31030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f31031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f31033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f31034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f31035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f31036g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final DefaultTimeBar f31037i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f31038k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f31039o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f31040p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected f f31041q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected MemoriesViewModel f31042r;

    protected ExoPlaybackControlViewBinding(Object obj, View view, int i11, ImageView imageView, RelativeLayout relativeLayout, LinearLayout linearLayout, TextView textView, ImageView imageView2, ImageView imageView3, TextView textView2, DefaultTimeBar defaultTimeBar, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4) {
        super(obj, view, i11);
        this.f31030a = imageView;
        this.f31031b = relativeLayout;
        this.f31032c = linearLayout;
        this.f31033d = textView;
        this.f31034e = imageView2;
        this.f31035f = imageView3;
        this.f31036g = textView2;
        this.f31037i = defaultTimeBar;
        this.f31038k = relativeLayout2;
        this.f31039o = relativeLayout3;
        this.f31040p = relativeLayout4;
    }

    public abstract void d(@Nullable MemoriesViewModel memoriesViewModel);

    public abstract void e(@Nullable f fVar);
}
