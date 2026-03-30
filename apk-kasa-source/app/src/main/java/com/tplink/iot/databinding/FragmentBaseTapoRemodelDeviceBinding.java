package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentBaseTapoRemodelDeviceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LayoutDeviceOverheatTipsKasaStyleBinding f31255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f31256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f31257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ScrollView f31258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f31259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f31260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f31261g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f31262i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f31263k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f31264o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f31265p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31266q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31267r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final View f31268s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TPSmartRefreshLayout f31269v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f31270w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f31271x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final View f31272y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31273z;

    protected FragmentBaseTapoRemodelDeviceBinding(Object obj, View view, int i11, LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding, CardView cardView, CardView cardView2, ScrollView scrollView, ImageView imageView, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout, LinearLayout linearLayout2, View view2, TPSmartRefreshLayout tPSmartRefreshLayout, TextView textView, TextView textView2, View view3) {
        super(obj, view, i11);
        this.f31255a = layoutDeviceOverheatTipsKasaStyleBinding;
        this.f31256b = cardView;
        this.f31257c = cardView2;
        this.f31258d = scrollView;
        this.f31259e = imageView;
        this.f31260f = frameLayout;
        this.f31261g = frameLayout2;
        this.f31262i = imageView2;
        this.f31263k = imageView3;
        this.f31264o = imageView4;
        this.f31265p = imageView5;
        this.f31266q = linearLayout;
        this.f31267r = linearLayout2;
        this.f31268s = view2;
        this.f31269v = tPSmartRefreshLayout;
        this.f31270w = textView;
        this.f31271x = textView2;
        this.f31272y = view3;
    }

    @NonNull
    public static FragmentBaseTapoRemodelDeviceBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentBaseTapoRemodelDeviceBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (FragmentBaseTapoRemodelDeviceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_base_tapo_remodel_device, viewGroup, z11, obj);
    }

    public abstract void f(@Nullable View.OnClickListener onClickListener);
}
