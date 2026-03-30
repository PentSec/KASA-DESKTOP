package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.touchlayout.TouchListenerConstraintLayout;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.libbaseui.base.widget.MultiColorSeekBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogMicrophoneControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TouchListenerConstraintLayout f30925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f30926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final MultiColorSeekBar f30927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f30929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected TalkViewModel f30930f;

    protected DialogMicrophoneControlBinding(Object obj, View view, int i11, TouchListenerConstraintLayout touchListenerConstraintLayout, TextView textView, MultiColorSeekBar multiColorSeekBar, TextView textView2) {
        super(obj, view, i11);
        this.f30925a = touchListenerConstraintLayout;
        this.f30926b = textView;
        this.f30927c = multiColorSeekBar;
        this.f30928d = textView2;
    }

    public abstract void d(@Nullable ObservableBoolean observableBoolean);

    public abstract void e(@Nullable TalkViewModel talkViewModel);
}
