package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutTssScanningBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPCircleProgressBar f38435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f38436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f38437c;

    protected LayoutTssScanningBinding(Object obj, View view, int i11, TPCircleProgressBar tPCircleProgressBar, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f38435a = tPCircleProgressBar;
        this.f38436b = textView;
        this.f38437c = textView2;
    }

    @NonNull
    public static LayoutTssScanningBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutTssScanningBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (LayoutTssScanningBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_tss_scanning, viewGroup, z11, obj);
    }
}
