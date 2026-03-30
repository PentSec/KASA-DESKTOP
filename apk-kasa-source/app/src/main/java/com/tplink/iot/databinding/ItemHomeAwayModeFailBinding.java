package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfoWithConnectionError;
import gp.d;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemHomeAwayModeFailBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f36378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f36379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f36380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f36381g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected CameraPreviewInfoWithConnectionError f36382i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected d f36383k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected Integer f36384o;

    protected ItemHomeAwayModeFailBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f36375a = imageView;
        this.f36376b = imageView2;
        this.f36377c = imageView3;
        this.f36378d = imageView4;
        this.f36379e = imageView5;
        this.f36380f = textView;
        this.f36381g = textView2;
    }
}
