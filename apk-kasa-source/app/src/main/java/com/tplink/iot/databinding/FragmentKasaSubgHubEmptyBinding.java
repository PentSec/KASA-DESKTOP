package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaSubgHubEmptyBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f33118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f33119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f33122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected f f33123f;

    protected FragmentKasaSubgHubEmptyBinding(Object obj, View view, int i11, FrameLayout frameLayout, ImageView imageView, RecyclerView recyclerView, TextViewPlus textViewPlus) {
        super(obj, view, i11);
        this.f33118a = frameLayout;
        this.f33119b = imageView;
        this.f33120c = recyclerView;
        this.f33121d = textViewPlus;
    }
}
