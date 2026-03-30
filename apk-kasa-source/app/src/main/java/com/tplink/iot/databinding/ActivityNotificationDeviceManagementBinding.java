package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityNotificationDeviceManagementBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f28547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f28548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f28552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f28553g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f28554i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f28555k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected MessagePushViewModel f28556o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28557p;

    protected ActivityNotificationDeviceManagementBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f28547a = imageView;
        this.f28548b = imageView2;
        this.f28549c = linearLayout;
        this.f28550d = linearLayout2;
        this.f28551e = recyclerView;
        this.f28552f = textView;
        this.f28553g = textView2;
        this.f28554i = textView3;
        this.f28555k = textView4;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable MessagePushViewModel messagePushViewModel);
}
