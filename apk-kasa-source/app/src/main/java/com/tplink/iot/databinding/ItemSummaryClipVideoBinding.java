package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.dailysummary.model.SummaryClipItem;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemSummaryClipVideoBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f36755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected SummaryClipItem f36756e;

    protected ItemSummaryClipVideoBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView) {
        super(obj, view, i11);
        this.f36752a = imageView;
        this.f36753b = imageView2;
        this.f36754c = imageView3;
        this.f36755d = textView;
    }

    public abstract void d(@Nullable SummaryClipItem summaryClipItem);
}
