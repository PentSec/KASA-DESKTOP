package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackVodViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutPlaybackToolbarBottomBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Guideline f37666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Guideline f37667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Guideline f37668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Guideline f37669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Guideline f37670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Guideline f37671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f37672g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f37673i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f37674k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f37675o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f37676p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f37677q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected f f37678r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected PlaybackVodViewModel f37679s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected PlaybackMainViewModel f37680v;

    protected LayoutPlaybackToolbarBottomBinding(Object obj, View view, int i11, Guideline guideline, Guideline guideline2, Guideline guideline3, Guideline guideline4, Guideline guideline5, Guideline guideline6, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6) {
        super(obj, view, i11);
        this.f37666a = guideline;
        this.f37667b = guideline2;
        this.f37668c = guideline3;
        this.f37669d = guideline4;
        this.f37670e = guideline5;
        this.f37671f = guideline6;
        this.f37672g = imageView;
        this.f37673i = imageView2;
        this.f37674k = imageView3;
        this.f37675o = imageView4;
        this.f37676p = imageView5;
        this.f37677q = imageView6;
    }

    public abstract void d(@Nullable f fVar);

    public abstract void e(@Nullable PlaybackMainViewModel playbackMainViewModel);

    public abstract void f(@Nullable PlaybackVodViewModel playbackVodViewModel);
}
