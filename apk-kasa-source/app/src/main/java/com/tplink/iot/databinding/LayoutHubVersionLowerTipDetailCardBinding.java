package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutHubVersionLowerTipDetailCardBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f37272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f37273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f37274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f37275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37276e;

    protected LayoutHubVersionLowerTipDetailCardBinding(Object obj, View view, int i11, CardView cardView, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f37272a = cardView;
        this.f37273b = imageView;
        this.f37274c = textView;
        this.f37275d = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
