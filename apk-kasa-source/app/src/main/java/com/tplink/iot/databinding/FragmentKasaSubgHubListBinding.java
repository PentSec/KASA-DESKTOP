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
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaSubgHubListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f33128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f33129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f33134g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f33135i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f33136k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected f f33137o;

    protected FragmentKasaSubgHubListBinding(Object obj, View view, int i11, FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout, RecyclerView recyclerView, RecyclerView recyclerView2, TextViewPlus textViewPlus, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f33128a = frameLayout;
        this.f33129b = imageView;
        this.f33130c = linearLayout;
        this.f33131d = recyclerView;
        this.f33132e = recyclerView2;
        this.f33133f = textViewPlus;
        this.f33134g = textView;
        this.f33135i = textView2;
    }
}
