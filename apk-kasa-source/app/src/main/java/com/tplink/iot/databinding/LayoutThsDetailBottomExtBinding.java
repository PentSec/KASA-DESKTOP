package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.ths.viewmodel.THSDetailViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutThsDetailBottomExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f38219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f38220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected THSDetailViewModel f38222d;

    protected LayoutThsDetailBottomExtBinding(Object obj, View view, int i11, ImageView imageView, RelativeLayout relativeLayout) {
        super(obj, view, i11);
        this.f38219a = imageView;
        this.f38220b = relativeLayout;
    }
}
