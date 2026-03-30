package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.libbaseui.base.widget.RippleLayout;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutVoiceTalkPanelBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f38474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f38475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RippleLayout f38476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f38477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageButton f38478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected TalkViewModel f38479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected f f38480g;

    protected LayoutVoiceTalkPanelBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, RippleLayout rippleLayout, ImageView imageView3, ImageButton imageButton) {
        super(obj, view, i11);
        this.f38474a = imageView;
        this.f38475b = imageView2;
        this.f38476c = rippleLayout;
        this.f38477d = imageView3;
        this.f38478e = imageButton;
    }

    public abstract void d(@Nullable f fVar);

    public abstract void e(@Nullable TalkViewModel talkViewModel);
}
