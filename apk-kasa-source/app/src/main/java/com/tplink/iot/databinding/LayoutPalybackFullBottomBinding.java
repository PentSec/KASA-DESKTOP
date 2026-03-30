package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackVodViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutPalybackFullBottomBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f37630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f37631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f37632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TimeAxisLayout f37633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f37634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f37635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f37636g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f37637i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f37638k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f37639o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f37640p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected PlaybackVodViewModel f37641q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected PlaybackMainViewModel f37642r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected PlayBackControlViewModel f37643s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected TimeAxisLayout.b f37644v;

    protected LayoutPalybackFullBottomBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, ConstraintLayout constraintLayout, TimeAxisLayout timeAxisLayout, RelativeLayout relativeLayout, ImageView imageView2, ImageView imageView3, TextView textView2, TextView textView3, ImageView imageView4) {
        super(obj, view, i11);
        this.f37630a = imageView;
        this.f37631b = textView;
        this.f37632c = constraintLayout;
        this.f37633d = timeAxisLayout;
        this.f37634e = relativeLayout;
        this.f37635f = imageView2;
        this.f37636g = imageView3;
        this.f37637i = textView2;
        this.f37638k = textView3;
        this.f37639o = imageView4;
    }

    public abstract void d(@Nullable PlayBackControlViewModel playBackControlViewModel);

    public abstract void e(@Nullable f fVar);

    public abstract void f(@Nullable TimeAxisLayout.b bVar);

    public abstract void h(@Nullable PlaybackMainViewModel playbackMainViewModel);

    public abstract void i(@Nullable PlaybackVodViewModel playbackVodViewModel);
}
