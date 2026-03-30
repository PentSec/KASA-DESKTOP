package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import gp.d;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemModeAddCameraBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f36397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f36400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f36401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f36402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected CameraPreviewInfo f36403g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected String f36404i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected Integer f36405k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected d f36406o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected Boolean f36407p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected Integer f36408q;

    protected ItemModeAddCameraBinding(Object obj, View view, int i11, View view2, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f36397a = view2;
        this.f36398b = imageView;
        this.f36399c = imageView2;
        this.f36400d = imageView3;
        this.f36401e = textView;
        this.f36402f = textView2;
    }
}
