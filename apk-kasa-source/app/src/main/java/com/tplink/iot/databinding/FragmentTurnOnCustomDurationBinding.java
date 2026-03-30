package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.time.TimeMinSecSelectView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentTurnOnCustomDurationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f35960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f35961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TimeMinSecSelectView f35962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f35963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f35964e;

    protected FragmentTurnOnCustomDurationBinding(Object obj, View view, int i11, ImageView imageView, RecyclerView recyclerView, TimeMinSecSelectView timeMinSecSelectView, TextView textView) {
        super(obj, view, i11);
        this.f35960a = imageView;
        this.f35961b = recyclerView;
        this.f35962c = timeMinSecSelectView;
        this.f35963d = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
