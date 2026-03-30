package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityNotificationAboutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f28489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f28490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected MessagePushViewModel f28492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28493e;

    protected ActivityNotificationAboutBinding(Object obj, View view, int i11, CardView cardView, ImageView imageView, LinearLayout linearLayout) {
        super(obj, view, i11);
        this.f28489a = cardView;
        this.f28490b = imageView;
        this.f28491c = linearLayout;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable MessagePushViewModel messagePushViewModel);
}
