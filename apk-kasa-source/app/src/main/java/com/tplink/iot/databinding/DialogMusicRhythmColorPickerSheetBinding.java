package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.colorbulb.TPCircleColorView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogMusicRhythmColorPickerSheetBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPCircleColorView f30947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f30948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CheckBox f30949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f30951e;

    protected DialogMusicRhythmColorPickerSheetBinding(Object obj, View view, int i11, TPCircleColorView tPCircleColorView, FrameLayout frameLayout, CheckBox checkBox, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f30947a = tPCircleColorView;
        this.f30948b = frameLayout;
        this.f30949c = checkBox;
        this.f30950d = textView;
        this.f30951e = textView2;
    }
}
