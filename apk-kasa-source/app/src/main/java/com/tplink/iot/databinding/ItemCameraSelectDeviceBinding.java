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
public abstract class ItemCameraSelectDeviceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f36215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected SelectDeviceViewModel.a f36216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected d f36217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected Integer f36218g;

    protected ItemCameraSelectDeviceBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, ImageView imageView2, TextView textView2) {
        super(obj, view, i11);
        this.f36212a = imageView;
        this.f36213b = textView;
        this.f36214c = imageView2;
        this.f36215d = textView2;
    }
}
