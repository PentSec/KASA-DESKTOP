package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import io.reactivex.subjects.PublishSubject;
import org.libpag.PAGView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubCameraInstallPreviewAndTestSignalBinding extends ViewDataBinding {

    @Bindable
    protected ObservableInt A;

    @Bindable
    protected ObservableInt B;

    @Bindable
    protected ObservableField<String> H;

    @Bindable
    protected ObservableBoolean I;

    @Bindable
    protected ObservableBoolean L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f35021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f35022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f35023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f35024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f35025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35026g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35027i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f35028k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final PAGView f35029o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35030p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f35031q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f35032r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f35033s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final VideoSurfaceViewLayout f35034v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected f f35035w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected PublishSubject<Integer> f35036x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected String f35037y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected ObservableField<String> f35038z;

    protected FragmentSubCameraInstallPreviewAndTestSignalBinding(Object obj, View view, int i11, LinearLayout linearLayout, Button button, Button button2, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout2, LinearLayout linearLayout3, ImageView imageView4, PAGView pAGView, LinearLayout linearLayout4, TextView textView, TextView textView2, TextView textView3, VideoSurfaceViewLayout videoSurfaceViewLayout) {
        super(obj, view, i11);
        this.f35020a = linearLayout;
        this.f35021b = button;
        this.f35022c = button2;
        this.f35023d = imageView;
        this.f35024e = imageView2;
        this.f35025f = imageView3;
        this.f35026g = linearLayout2;
        this.f35027i = linearLayout3;
        this.f35028k = imageView4;
        this.f35029o = pAGView;
        this.f35030p = linearLayout4;
        this.f35031q = textView;
        this.f35032r = textView2;
        this.f35033s = textView3;
        this.f35034v = videoSurfaceViewLayout;
    }

    public abstract void d(@Nullable ObservableInt observableInt);

    public abstract void e(@Nullable ObservableInt observableInt);

    public abstract void f(@Nullable ObservableField<String> observableField);

    public abstract void h(@Nullable ObservableBoolean observableBoolean);

    public abstract void i(@Nullable ObservableBoolean observableBoolean);

    public abstract void j(@Nullable PublishSubject<Integer> publishSubject);

    public abstract void l(@Nullable ObservableField<String> observableField);

    public abstract void m(@Nullable String str);
}
