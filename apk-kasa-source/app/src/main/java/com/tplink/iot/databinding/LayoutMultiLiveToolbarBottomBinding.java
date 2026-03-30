package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutMultiLiveToolbarBottomBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Guideline f37606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Guideline f37607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Guideline f37608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Guideline f37609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Guideline f37610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Guideline f37611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f37612g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f37613i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f37614k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f37615o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f37616p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f37617q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ImageView f37618r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected f f37619s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected VideoPlayViewModel f37620v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected MultiLiveVideoViewModel f37621w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected TalkViewModel f37622x;

    protected LayoutMultiLiveToolbarBottomBinding(Object obj, View view, int i11, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, Guideline guideline5, Guideline guideline6, TextView textView, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6) {
        super(obj, view, i11);
        this.f37606a = guideline;
        this.f37607b = guideline2;
        this.f37608c = guideline3;
        this.f37609d = guideline4;
        this.f37610e = guideline5;
        this.f37611f = guideline6;
        this.f37612g = textView;
        this.f37613i = imageView;
        this.f37614k = imageView2;
        this.f37615o = imageView3;
        this.f37616p = imageView4;
        this.f37617q = imageView5;
        this.f37618r = imageView6;
    }

    public abstract void d(@Nullable MultiLiveVideoViewModel multiLiveVideoViewModel);

    public abstract void e(@Nullable VideoPlayViewModel videoPlayViewModel);

    public abstract void f(@Nullable f fVar);

    public abstract void h(@Nullable TalkViewModel talkViewModel);
}
