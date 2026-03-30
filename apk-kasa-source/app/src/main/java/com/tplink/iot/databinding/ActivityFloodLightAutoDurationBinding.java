package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoDurationViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityFloodLightAutoDurationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f26808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f26809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f26810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected FloodLightAutoDurationViewModel f26811d;

    protected ActivityFloodLightAutoDurationBinding(Object obj, View view, int i11, RecyclerView recyclerView, View view2, TextView textView) {
        super(obj, view, i11);
        this.f26808a = recyclerView;
        this.f26809b = view2;
        this.f26810c = textView;
    }
}
