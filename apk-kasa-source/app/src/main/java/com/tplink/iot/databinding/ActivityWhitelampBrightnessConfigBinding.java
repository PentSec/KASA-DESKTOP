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
import com.tplink.iot.viewmodel.ipcamera.setting.WhitelampConfigV3ViewModel;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityWhitelampBrightnessConfigBinding extends ViewDataBinding {

    @Bindable
    protected WhitelampConfigV3ViewModel A;

    @Bindable
    protected View.OnClickListener B;

    @Bindable
    protected String H;

    @Bindable
    protected ObservableBoolean I;

    @Bindable
    protected PublishSubject<Integer> L;

    @Bindable
    protected MutableLiveData<String> M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f30607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f30608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f30611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f30612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f30613g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f30614i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30615k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30616o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30617p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30618q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final SmoothSeekbar f30619r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final SmoothSeekbar f30620s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f30621v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f30622w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f30623x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f30624y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final VideoSurfaceViewLayout f30625z;

    protected ActivityWhitelampBrightnessConfigBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, ImageView imageView2, CameraLoadingView cameraLoadingView, LinearLayout linearLayout, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, SmoothSeekbar smoothSeekbar, SmoothSeekbar smoothSeekbar2, TextView textView6, TextView textView7, TextView textView8, TextView textView9, VideoSurfaceViewLayout videoSurfaceViewLayout) {
        super(obj, view, i11);
        this.f30607a = imageView;
        this.f30608b = textView;
        this.f30609c = textView2;
        this.f30610d = textView3;
        this.f30611e = textView4;
        this.f30612f = textView5;
        this.f30613g = imageView2;
        this.f30614i = cameraLoadingView;
        this.f30615k = linearLayout;
        this.f30616o = relativeLayout;
        this.f30617p = relativeLayout2;
        this.f30618q = relativeLayout3;
        this.f30619r = smoothSeekbar;
        this.f30620s = smoothSeekbar2;
        this.f30621v = textView6;
        this.f30622w = textView7;
        this.f30623x = textView8;
        this.f30624y = textView9;
        this.f30625z = videoSurfaceViewLayout;
    }

    public abstract void d(@Nullable String str);

    public abstract void e(@Nullable View.OnClickListener onClickListener);

    public abstract void f(@Nullable PublishSubject<Integer> publishSubject);

    public abstract void h(@Nullable WhitelampConfigV3ViewModel whitelampConfigV3ViewModel);
}
