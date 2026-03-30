package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.tab.banner.Banner;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutBannerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f36838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Banner f36839c;

    protected LayoutBannerBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, FrameLayout frameLayout, Banner banner) {
        super(obj, view, i11);
        this.f36837a = appCompatImageView;
        this.f36838b = frameLayout;
        this.f36839c = banner;
    }
}
