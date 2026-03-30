package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityIotFirmwareLoadingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPCircleProgressBar f27234a;

    protected ActivityIotFirmwareLoadingBinding(Object obj, View view, int i11, TPCircleProgressBar tPCircleProgressBar) {
        super(obj, view, i11);
        this.f27234a = tPCircleProgressBar;
    }
}
