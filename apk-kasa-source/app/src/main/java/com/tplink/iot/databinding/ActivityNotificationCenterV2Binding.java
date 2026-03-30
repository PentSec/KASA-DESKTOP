package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.home.NotificationCenterViewModel;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityNotificationCenterV2Binding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f28512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f28515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f28516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28518g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28519i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28520k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final PullToRefreshContainer f28521o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f28522p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f28523q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f28524r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected NotificationCenterViewModel f28525s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28526v;

    protected ActivityNotificationCenterV2Binding(Object obj, View view, int i11, View view2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView recyclerView, RecyclerView recyclerView2, PullToRefreshContainer pullToRefreshContainer, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f28512a = view2;
        this.f28513b = constraintLayout;
        this.f28514c = constraintLayout2;
        this.f28515d = imageView;
        this.f28516e = imageView2;
        this.f28517f = linearLayout;
        this.f28518g = linearLayout2;
        this.f28519i = recyclerView;
        this.f28520k = recyclerView2;
        this.f28521o = pullToRefreshContainer;
        this.f28522p = textView;
        this.f28523q = textView2;
        this.f28524r = textView3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable NotificationCenterViewModel notificationCenterViewModel);
}
