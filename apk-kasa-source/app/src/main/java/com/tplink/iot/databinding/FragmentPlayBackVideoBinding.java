package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.scollitem.ScrollPlayRatePicker;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.view.ipcamera.widget.touchlayout.TouchListenerRelativeLayout;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackVodViewModel;
import qw.a;
import r00.b;
import r00.c;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentPlayBackVideoBinding extends ViewDataBinding {

    @NonNull
    public final TouchListenerRelativeLayout A;

    @Bindable
    protected f B;

    @Bindable
    protected PlaybackMainViewModel H;

    @Bindable
    protected PlaybackVodViewModel I;

    @Bindable
    protected PlayBackControlViewModel L;

    @Bindable
    protected a.InterfaceC0693a M;

    @Bindable
    protected ScrollPlayRatePicker.a P;

    @Bindable
    protected b Q;

    @Bindable
    protected TimeAxisLayout.b W;

    @Bindable
    protected c X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f33752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f33753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f33754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f33755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f33756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f33757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f33758g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f33759i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f33760k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final FrameLayout f33761o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f33762p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f33763q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f33764r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ImageView f33765s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final LayoutPalybackFullBottomBinding f33766v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final LayoutPlayBackFullscreenCalendarBinding f33767w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final LayoutPlaybackToolbarBottomBinding f33768x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f33769y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final LayoutPlaybackToolbarPopupBinding f33770z;

    protected FragmentPlayBackVideoBinding(Object obj, View view, int i11, ImageView imageView, RelativeLayout relativeLayout, View view2, FrameLayout frameLayout, ImageView imageView2, ConstraintLayout constraintLayout, TextView textView, TextView textView2, ImageView imageView3, FrameLayout frameLayout2, ImageView imageView4, TextView textView3, TextView textView4, ImageView imageView5, LayoutPalybackFullBottomBinding layoutPalybackFullBottomBinding, LayoutPlayBackFullscreenCalendarBinding layoutPlayBackFullscreenCalendarBinding, LayoutPlaybackToolbarBottomBinding layoutPlaybackToolbarBottomBinding, RelativeLayout relativeLayout2, LayoutPlaybackToolbarPopupBinding layoutPlaybackToolbarPopupBinding, TouchListenerRelativeLayout touchListenerRelativeLayout) {
        super(obj, view, i11);
        this.f33752a = imageView;
        this.f33753b = relativeLayout;
        this.f33754c = view2;
        this.f33755d = frameLayout;
        this.f33756e = imageView2;
        this.f33757f = constraintLayout;
        this.f33758g = textView;
        this.f33759i = textView2;
        this.f33760k = imageView3;
        this.f33761o = frameLayout2;
        this.f33762p = imageView4;
        this.f33763q = textView3;
        this.f33764r = textView4;
        this.f33765s = imageView5;
        this.f33766v = layoutPalybackFullBottomBinding;
        this.f33767w = layoutPlayBackFullscreenCalendarBinding;
        this.f33768x = layoutPlaybackToolbarBottomBinding;
        this.f33769y = relativeLayout2;
        this.f33770z = layoutPlaybackToolbarPopupBinding;
        this.A = touchListenerRelativeLayout;
    }

    public abstract void d(@Nullable a.InterfaceC0693a interfaceC0693a);

    public abstract void e(@Nullable b bVar);

    public abstract void f(@Nullable c cVar);

    public abstract void h(@Nullable ScrollPlayRatePicker.a aVar);

    public abstract void i(@Nullable PlayBackControlViewModel playBackControlViewModel);

    public abstract void j(@Nullable f fVar);

    public abstract void l(@Nullable TimeAxisLayout.b bVar);

    public abstract void m(@Nullable PlaybackMainViewModel playbackMainViewModel);

    public abstract void o(@Nullable PlaybackVodViewModel playbackVodViewModel);
}
