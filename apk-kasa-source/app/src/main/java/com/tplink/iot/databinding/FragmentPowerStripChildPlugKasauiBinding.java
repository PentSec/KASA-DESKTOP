package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.SpotlightView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentPowerStripChildPlugKasauiBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f33869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f33870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final MultiFeaturesGridView f33871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final SpotlightView f33872d;

    protected FragmentPowerStripChildPlugKasauiBinding(Object obj, View view, int i11, View view2, AppSVGImageView appSVGImageView, MultiFeaturesGridView multiFeaturesGridView, SpotlightView spotlightView) {
        super(obj, view, i11);
        this.f33869a = view2;
        this.f33870b = appSVGImageView;
        this.f33871c = multiFeaturesGridView;
        this.f33872d = spotlightView;
    }
}
