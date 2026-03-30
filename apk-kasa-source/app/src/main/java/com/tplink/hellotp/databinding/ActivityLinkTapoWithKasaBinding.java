package com.tplink.hellotp.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityLinkTapoWithKasaBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f10831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PointTextView f10832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TitleBarView f10833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f10834d;

    protected ActivityLinkTapoWithKasaBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, PointTextView pointTextView, TitleBarView titleBarView, TextView textView) {
        super(obj, view, i11);
        this.f10831a = textViewPlus;
        this.f10832b = pointTextView;
        this.f10833c = titleBarView;
        this.f10834d = textView;
    }
}
