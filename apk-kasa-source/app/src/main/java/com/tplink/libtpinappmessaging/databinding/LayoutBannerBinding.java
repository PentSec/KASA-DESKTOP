package com.tplink.libtpinappmessaging.databinding;

import a70.c;
import a70.d;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import com.tplink.libtpinappmessaging.view.banner.Banner;

/* JADX INFO: loaded from: classes6.dex */
public final class LayoutBannerBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final FrameLayout f69680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f69681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f69682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Banner f69683d;

    private LayoutBannerBinding(@NonNull FrameLayout frameLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull FrameLayout frameLayout2, @NonNull Banner banner) {
        this.f69680a = frameLayout;
        this.f69681b = appCompatImageView;
        this.f69682c = frameLayout2;
        this.f69683d = banner;
    }

    @NonNull
    public static LayoutBannerBinding a(@NonNull View view) {
        int i11 = c.iv_delete;
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i11);
        if (appCompatImageView != null) {
            i11 = c.layout_delete;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(i11);
            if (frameLayout != null) {
                i11 = c.view_banner;
                Banner banner = (Banner) view.findViewById(i11);
                if (banner != null) {
                    return new LayoutBannerBinding((FrameLayout) view, appCompatImageView, frameLayout, banner);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static LayoutBannerBinding c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(d.layout_banner, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f69680a;
    }
}
