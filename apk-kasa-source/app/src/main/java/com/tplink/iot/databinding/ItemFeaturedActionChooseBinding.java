package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import yq.FeaturedActionChooseItem;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemFeaturedActionChooseBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Barrier f36314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f36315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f36317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f36318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected FeaturedActionChooseItem f36319f;

    protected ItemFeaturedActionChooseBinding(Object obj, View view, int i11, Barrier barrier, CardView cardView, ImageView imageView, ImageView imageView2, TextView textView) {
        super(obj, view, i11);
        this.f36314a = barrier;
        this.f36315b = cardView;
        this.f36316c = imageView;
        this.f36317d = imageView2;
        this.f36318e = textView;
    }

    @NonNull
    public static ItemFeaturedActionChooseBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemFeaturedActionChooseBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (ItemFeaturedActionChooseBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_featured_action_choose, viewGroup, z11, obj);
    }

    public abstract void f(@Nullable FeaturedActionChooseItem featuredActionChooseItem);
}
