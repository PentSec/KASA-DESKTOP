package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.ViewPointSettingViewModel;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.CloudTerraceControlPanel;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentMarkPositionAddBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f33445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f33446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Toolbar f33447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f33448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Button f33449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CloudTerraceControlPanel f33450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33451g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final VideoSurfaceViewLayout f33452i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33453k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnLongClickListener f33454o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected ViewPointSettingViewModel f33455p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected PublishSubject<Integer> f33456q;

    protected FragmentMarkPositionAddBinding(Object obj, View view, int i11, FrameLayout frameLayout, CameraLoadingView cameraLoadingView, Toolbar toolbar, TextView textView, Button button, CloudTerraceControlPanel cloudTerraceControlPanel, RecyclerView recyclerView, VideoSurfaceViewLayout videoSurfaceViewLayout) {
        super(obj, view, i11);
        this.f33445a = frameLayout;
        this.f33446b = cameraLoadingView;
        this.f33447c = toolbar;
        this.f33448d = textView;
        this.f33449e = button;
        this.f33450f = cloudTerraceControlPanel;
        this.f33451g = recyclerView;
        this.f33452i = videoSurfaceViewLayout;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable PublishSubject<Integer> publishSubject);

    public abstract void f(@Nullable ViewPointSettingViewModel viewPointSettingViewModel);
}
