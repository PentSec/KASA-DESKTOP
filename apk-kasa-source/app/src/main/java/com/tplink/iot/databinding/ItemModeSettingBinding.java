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
public abstract class ItemModeSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f36418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f36419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected CameraPreviewInfo f36420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected String f36421g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected Integer f36422i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected d f36423k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected Boolean f36424o;

    protected ItemModeSettingBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f36415a = imageView;
        this.f36416b = imageView2;
        this.f36417c = imageView3;
        this.f36418d = textView;
        this.f36419e = textView2;
    }
}
