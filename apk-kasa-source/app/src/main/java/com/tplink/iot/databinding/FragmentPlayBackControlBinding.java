package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import r00.b;
import r00.c;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentPlayBackControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f33736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PlayBackDateSelectorBinding f33737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final PlayBackRulerLayoutBinding f33738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PlayBackTopBarBinding f33739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f33740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f33741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f33742g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f33743i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected b f33744k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected PlayBackControlViewModel f33745o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected PlaybackMainViewModel f33746p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected TimeAxisLayout.b f33747q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected c f33748r;

    protected FragmentPlayBackControlBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, PlayBackDateSelectorBinding playBackDateSelectorBinding, PlayBackRulerLayoutBinding playBackRulerLayoutBinding, PlayBackTopBarBinding playBackTopBarBinding, View view2, RelativeLayout relativeLayout, View view3) {
        super(obj, view, i11);
        this.f33736a = cameraLoadingView;
        this.f33737b = playBackDateSelectorBinding;
        this.f33738c = playBackRulerLayoutBinding;
        this.f33739d = playBackTopBarBinding;
        this.f33740e = view2;
        this.f33741f = relativeLayout;
        this.f33742g = view3;
    }

    public abstract void d(@Nullable PlaybackMainViewModel playbackMainViewModel);

    public abstract void e(@Nullable b bVar);

    public abstract void f(@Nullable c cVar);

    public abstract void h(@Nullable f fVar);

    public abstract void i(@Nullable TimeAxisLayout.b bVar);

    public abstract void j(@Nullable PlayBackControlViewModel playBackControlViewModel);
}
