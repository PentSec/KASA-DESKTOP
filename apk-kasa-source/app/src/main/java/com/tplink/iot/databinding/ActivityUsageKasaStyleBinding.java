package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.kasadevices.common.view.RuntimeUsageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityUsageKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RuntimeUsageView f30441a;

    protected ActivityUsageKasaStyleBinding(Object obj, View view, int i11, RuntimeUsageView runtimeUsageView) {
        super(obj, view, i11);
        this.f30441a = runtimeUsageView;
    }
}
