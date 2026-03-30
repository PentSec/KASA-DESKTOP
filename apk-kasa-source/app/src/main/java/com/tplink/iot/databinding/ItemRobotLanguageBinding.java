package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VoicePackage;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRobotLanguageBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f36576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f36579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f36580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected VoicePackage f36581f;

    protected ItemRobotLanguageBinding(Object obj, View view, int i11, View view2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i11);
        this.f36576a = view2;
        this.f36577b = appCompatImageView;
        this.f36578c = appCompatImageView2;
        this.f36579d = appCompatTextView;
        this.f36580e = appCompatTextView2;
    }

    public abstract void d(@Nullable VoicePackage voicePackage);
}
