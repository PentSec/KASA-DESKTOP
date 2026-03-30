package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import io.reactivex.subjects.PublishSubject;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubCameraInstallPreviewBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f35041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f35043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f35044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f35045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final VideoSurfaceViewLayout f35046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected f f35047g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected PublishSubject<Integer> f35048i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected String f35049k;

    protected FragmentSubCameraInstallPreviewBinding(Object obj, View view, int i11, Button button, ImageView imageView, ImageView imageView2, TextView textView, ImageView imageView3, VideoSurfaceViewLayout videoSurfaceViewLayout) {
        super(obj, view, i11);
        this.f35041a = button;
        this.f35042b = imageView;
        this.f35043c = imageView2;
        this.f35044d = textView;
        this.f35045e = imageView3;
        this.f35046f = videoSurfaceViewLayout;
    }

    public abstract void d(@Nullable PublishSubject<Integer> publishSubject);

    public abstract void e(@Nullable String str);
}
