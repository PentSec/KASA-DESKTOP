package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutFailedToLoadDataBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f37128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37130c;

    protected LayoutFailedToLoadDataBinding(Object obj, View view, int i11, TextView textView, LinearLayout linearLayout) {
        super(obj, view, i11);
        this.f37128a = textView;
        this.f37129b = linearLayout;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
