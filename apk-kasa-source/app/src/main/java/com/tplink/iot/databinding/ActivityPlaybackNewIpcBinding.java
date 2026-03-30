package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.tipsbar.TipsBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPlaybackNewIpcBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TipsBar f28730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f28731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f28733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28734g;

    protected ActivityPlaybackNewIpcBinding(Object obj, View view, int i11, FrameLayout frameLayout, RelativeLayout relativeLayout, TipsBar tipsBar, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, FrameLayout frameLayout2) {
        super(obj, view, i11);
        this.f28728a = frameLayout;
        this.f28729b = relativeLayout;
        this.f28730c = tipsBar;
        this.f28731d = imageView;
        this.f28732e = constraintLayout;
        this.f28733f = textView;
        this.f28734g = frameLayout2;
    }
}
