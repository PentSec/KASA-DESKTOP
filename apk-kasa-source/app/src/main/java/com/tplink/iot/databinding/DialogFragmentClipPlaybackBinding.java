package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.timeaxis.ClipTimeAxisLayout;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackClipViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogFragmentClipPlaybackBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f30794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f30795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ClipTimeAxisLayout f30796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Button f30797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f30798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f30799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected PlayBackControlViewModel f30800g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected PlayBackClipViewModel f30801i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected f f30802k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected TimeAxisLayout.b f30803o;

    protected DialogFragmentClipPlaybackBinding(Object obj, View view, int i11, TextView textView, ImageView imageView, ClipTimeAxisLayout clipTimeAxisLayout, Button button, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f30794a = textView;
        this.f30795b = imageView;
        this.f30796c = clipTimeAxisLayout;
        this.f30797d = button;
        this.f30798e = textView2;
        this.f30799f = textView3;
    }

    public abstract void d(@Nullable PlayBackClipViewModel playBackClipViewModel);

    public abstract void e(@Nullable f fVar);

    public abstract void f(@Nullable TimeAxisLayout.b bVar);

    public abstract void h(@Nullable PlayBackControlViewModel playBackControlViewModel);
}
