package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.view.ipcamera.widget.tipsbar.TipsBar;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.libbaseui.base.widget.CloudTerraceControlPanel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentMultiLiveVideoBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f33573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LayoutFullScreenBottomBarBinding f33574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LayoutFullScreenControlBinding f33575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LayoutDayNightModeBinding f33576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LayoutFullScreenQualityBinding f33577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LayoutVoiceTalkPanelBinding f33578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33579g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f33580i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final CloudTerraceControlPanel f33581k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TipsBar f33582o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LayoutMultiLiveToolbarBottomBinding f33583p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected f f33584q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected VideoPlayViewModel f33585r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected TalkViewModel f33586s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected MultiLiveVideoViewModel f33587v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected CloudTerraceControlViewModel f33588w;

    protected FragmentMultiLiveVideoBinding(Object obj, View view, int i11, ImageView imageView, LayoutFullScreenBottomBarBinding layoutFullScreenBottomBarBinding, LayoutFullScreenControlBinding layoutFullScreenControlBinding, LayoutDayNightModeBinding layoutDayNightModeBinding, LayoutFullScreenQualityBinding layoutFullScreenQualityBinding, LayoutVoiceTalkPanelBinding layoutVoiceTalkPanelBinding, RecyclerView recyclerView, TextView textView, CloudTerraceControlPanel cloudTerraceControlPanel, TipsBar tipsBar, LayoutMultiLiveToolbarBottomBinding layoutMultiLiveToolbarBottomBinding) {
        super(obj, view, i11);
        this.f33573a = imageView;
        this.f33574b = layoutFullScreenBottomBarBinding;
        this.f33575c = layoutFullScreenControlBinding;
        this.f33576d = layoutDayNightModeBinding;
        this.f33577e = layoutFullScreenQualityBinding;
        this.f33578f = layoutVoiceTalkPanelBinding;
        this.f33579g = recyclerView;
        this.f33580i = textView;
        this.f33581k = cloudTerraceControlPanel;
        this.f33582o = tipsBar;
        this.f33583p = layoutMultiLiveToolbarBottomBinding;
    }

    public abstract void d(@Nullable CloudTerraceControlViewModel cloudTerraceControlViewModel);

    public abstract void e(@Nullable MultiLiveVideoViewModel multiLiveVideoViewModel);

    public abstract void f(@Nullable VideoPlayViewModel videoPlayViewModel);

    public abstract void h(@Nullable f fVar);

    public abstract void i(@Nullable TalkViewModel talkViewModel);
}
