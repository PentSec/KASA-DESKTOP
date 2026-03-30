package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemGroupSyncSmartControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f36363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f36366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f36367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f36368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f36369g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f36370i;

    protected ItemGroupSyncSmartControlBinding(Object obj, View view, int i11, View view2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, TextView textView) {
        super(obj, view, i11);
        this.f36363a = view2;
        this.f36364b = imageView;
        this.f36365c = imageView2;
        this.f36366d = imageView3;
        this.f36367e = imageView4;
        this.f36368f = textViewPlus;
        this.f36369g = textViewPlus2;
        this.f36370i = textView;
    }

    @NonNull
    public static ItemGroupSyncSmartControlBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemGroupSyncSmartControlBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (ItemGroupSyncSmartControlBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_group_sync_smart_control, viewGroup, z11, obj);
    }
}
