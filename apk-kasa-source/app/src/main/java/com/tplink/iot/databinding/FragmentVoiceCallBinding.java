package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentVoiceCallBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f35980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f35982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Guideline f35983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Guideline f35984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f35985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f35986g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f35987i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f35988k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f35989o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected TalkViewModel f35990p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f35991q;

    protected FragmentVoiceCallBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, TextView textView, Guideline guideline, Guideline guideline2, TextView textView2, ImageView imageView3, TextView textView3, ImageView imageView4, TextView textView4) {
        super(obj, view, i11);
        this.f35980a = imageView;
        this.f35981b = imageView2;
        this.f35982c = textView;
        this.f35983d = guideline;
        this.f35984e = guideline2;
        this.f35985f = textView2;
        this.f35986g = imageView3;
        this.f35987i = textView3;
        this.f35988k = imageView4;
        this.f35989o = textView4;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable TalkViewModel talkViewModel);
}
