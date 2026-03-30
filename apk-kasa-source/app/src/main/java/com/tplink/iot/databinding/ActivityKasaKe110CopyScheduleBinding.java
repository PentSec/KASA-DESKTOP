package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaKe110CopyScheduleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f27341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TitleBarView f27342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f27343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27345e;

    protected ActivityKasaKe110CopyScheduleBinding(Object obj, View view, int i11, RecyclerView recyclerView, TitleBarView titleBarView, ToastTipBarView toastTipBarView, TextViewPlus textViewPlus, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f27341a = recyclerView;
        this.f27342b = titleBarView;
        this.f27343c = toastTipBarView;
        this.f27344d = textViewPlus;
        this.f27345e = textViewPlus2;
    }
}
