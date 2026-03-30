package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.kasadevicescommon.widget.KasaProgressBarButton;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentWifiSwitchDimmingSecondTestBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f36051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final KasaProgressBarButton f36052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final PAGView f36053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f36054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f36055e;

    protected FragmentWifiSwitchDimmingSecondTestBinding(Object obj, View view, int i11, TextView textView, KasaProgressBarButton kasaProgressBarButton, PAGView pAGView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f36051a = textView;
        this.f36052b = kasaProgressBarButton;
        this.f36053c = pAGView;
        this.f36054d = textView2;
        this.f36055e = textView3;
    }
}
