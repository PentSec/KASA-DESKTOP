package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PlayBackRulerLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final PlayBackTimeRulerBinding f38586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected PlayBackControlViewModel f38587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected f f38588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected TimeAxisLayout.b f38589d;

    protected PlayBackRulerLayoutBinding(Object obj, View view, int i11, PlayBackTimeRulerBinding playBackTimeRulerBinding) {
        super(obj, view, i11);
        this.f38586a = playBackTimeRulerBinding;
    }

    public abstract void d(@Nullable f fVar);

    public abstract void e(@Nullable TimeAxisLayout.b bVar);

    public abstract void f(@Nullable PlayBackControlViewModel playBackControlViewModel);
}
