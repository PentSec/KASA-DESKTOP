package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityNotificationTypeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Toolbar f28599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f28601c;

    protected ActivityNotificationTypeBinding(Object obj, View view, int i11, Toolbar toolbar, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i11);
        this.f28599a = toolbar;
        this.f28600b = recyclerView;
        this.f28601c = textView;
    }
}
