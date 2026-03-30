package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightBrightnessConfigViewModel;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityFloodlightBrightnessConfigBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f26841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f26844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final BrightnessSeekBar f26846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f26847g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f26848i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final VideoSurfaceViewLayout f26849k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected FloodLightBrightnessConfigViewModel f26850o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26851p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected String f26852q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f26853r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected PublishSubject<Integer> f26854s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<String> f26855v;

    protected ActivityFloodlightBrightnessConfigBinding(Object obj, View view, int i11, ImageView imageView, CameraLoadingView cameraLoadingView, LinearLayout linearLayout, RecyclerView recyclerView, RelativeLayout relativeLayout, BrightnessSeekBar brightnessSeekBar, TextView textView, TextView textView2, VideoSurfaceViewLayout videoSurfaceViewLayout) {
        super(obj, view, i11);
        this.f26841a = imageView;
        this.f26842b = cameraLoadingView;
        this.f26843c = linearLayout;
        this.f26844d = recyclerView;
        this.f26845e = relativeLayout;
        this.f26846f = brightnessSeekBar;
        this.f26847g = textView;
        this.f26848i = textView2;
        this.f26849k = videoSurfaceViewLayout;
    }

    public abstract void d(@Nullable String str);

    public abstract void e(@Nullable PublishSubject<Integer> publishSubject);

    public abstract void f(@Nullable FloodLightBrightnessConfigViewModel floodLightBrightnessConfigViewModel);
}
