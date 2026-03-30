package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityQsPlugIconSelectIconBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f28919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f28921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f28923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f28924f;

    protected ActivityQsPlugIconSelectIconBinding(Object obj, View view, int i11, TPRefreshableButton2 tPRefreshableButton2, RecyclerView recyclerView, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f28919a = tPRefreshableButton2;
        this.f28920b = recyclerView;
        this.f28921c = imageView;
        this.f28922d = linearLayout;
        this.f28923e = textView;
        this.f28924f = textView2;
    }
}
