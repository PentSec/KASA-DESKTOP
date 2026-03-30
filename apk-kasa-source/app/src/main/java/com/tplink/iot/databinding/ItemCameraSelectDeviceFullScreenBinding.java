package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.SelectDeviceViewModel;
import gp.d;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemCameraSelectDeviceFullScreenBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f36225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f36227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f36228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f36229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected SelectDeviceViewModel.a f36230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected d f36231g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected Integer f36232i;

    protected ItemCameraSelectDeviceFullScreenBinding(Object obj, View view, int i11, View view2, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2) {
        super(obj, view, i11);
        this.f36225a = view2;
        this.f36226b = imageView;
        this.f36227c = textView;
        this.f36228d = imageView2;
        this.f36229e = textView2;
    }
}
