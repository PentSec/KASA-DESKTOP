package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityGroupSmartControlSyncBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f27048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f27050c;

    protected ActivityGroupSmartControlSyncBinding(Object obj, View view, int i11, ImageView imageView, TextViewPlus textViewPlus, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f27048a = imageView;
        this.f27049b = textViewPlus;
        this.f27050c = recyclerView;
    }
}
