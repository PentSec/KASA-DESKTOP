package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.kasadevicescommon.widget.KasaProgressBarButton;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityWifiSwitchDimmingTestBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final KasaProgressBarButton f30657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f30658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final PAGView f30659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30660d;

    protected ActivityWifiSwitchDimmingTestBinding(Object obj, View view, int i11, KasaProgressBarButton kasaProgressBarButton, ImageView imageView, PAGView pAGView, TextView textView) {
        super(obj, view, i11);
        this.f30657a = kasaProgressBarButton;
        this.f30658b = imageView;
        this.f30659c = pAGView;
        this.f30660d = textView;
    }
}
