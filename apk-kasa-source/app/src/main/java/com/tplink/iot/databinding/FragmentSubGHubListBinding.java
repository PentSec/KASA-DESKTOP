package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.iot.widget.ItemSmartSettingLayout;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubGHubListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f35186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSmartSettingLayout f35188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f35190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RecyclerView f35191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f35192g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35193i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected f f35194k;

    protected FragmentSubGHubListBinding(Object obj, View view, int i11, FrameLayout frameLayout, ImageView imageView, ItemSmartSettingLayout itemSmartSettingLayout, LinearLayout linearLayout, RecyclerView recyclerView, RecyclerView recyclerView2, TextView textView) {
        super(obj, view, i11);
        this.f35186a = frameLayout;
        this.f35187b = imageView;
        this.f35188c = itemSmartSettingLayout;
        this.f35189d = linearLayout;
        this.f35190e = recyclerView;
        this.f35191f = recyclerView2;
        this.f35192g = textView;
    }
}
