package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTriggerSmartActionListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f30309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f30310b;

    protected ActivityTriggerSmartActionListBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f30309a = textViewPlus;
        this.f30310b = recyclerView;
    }
}
