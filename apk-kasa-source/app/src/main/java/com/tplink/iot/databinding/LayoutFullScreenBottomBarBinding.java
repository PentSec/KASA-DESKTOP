package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutFullScreenBottomBarBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f37134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f37135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f37136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f37137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f37138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f37139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f37140g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f37141i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected MultiLiveVideoViewModel f37142k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected VideoPlayViewModel f37143o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected TalkViewModel f37144p;

    protected LayoutFullScreenBottomBarBinding(Object obj, View view, int i11, TextView textView, TextView textView2, TextView textView3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4) {
        super(obj, view, i11);
        this.f37134a = textView;
        this.f37135b = textView2;
        this.f37136c = textView3;
        this.f37137d = imageView;
        this.f37138e = imageView2;
        this.f37139f = imageView3;
        this.f37140g = imageView4;
    }

    public abstract void d(@Nullable MultiLiveVideoViewModel multiLiveVideoViewModel);

    public abstract void e(@Nullable VideoPlayViewModel videoPlayViewModel);

    public abstract void f(@Nullable f fVar);

    public abstract void h(@Nullable TalkViewModel talkViewModel);
}
