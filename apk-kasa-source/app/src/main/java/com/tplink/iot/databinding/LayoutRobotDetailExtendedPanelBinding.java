package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.yinglan.scrolllayout.content.ContentScrollView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutRobotDetailExtendedPanelBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final ImageView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextView M;

    @NonNull
    public final TextView P;

    @NonNull
    public final TextView Q;

    @NonNull
    public final RobotMapCleanConfigView W;

    @NonNull
    public final View X;

    @Bindable
    protected RobotDetailViewModel Y;

    @Bindable
    protected View.OnClickListener Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Barrier f37895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Barrier f37896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Barrier f37897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final View f37898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f37900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f37901g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f37902i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final FrameLayout f37903k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final FrameLayout f37904o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37905p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f37906q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f37907r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37908s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37909v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final RecyclerView f37910w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final ContentScrollView f37911x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f37912y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f37913z;

    protected LayoutRobotDetailExtendedPanelBinding(Object obj, View view, int i11, Barrier barrier, Barrier barrier2, Barrier barrier3, View view2, LinearLayout linearLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, FrameLayout frameLayout, FrameLayout frameLayout2, LinearLayout linearLayout2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, RecyclerView recyclerView, ContentScrollView contentScrollView, NestedScrollView nestedScrollView, TextView textView, TextView textView2, TextView textView3, ImageView imageView4, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, RobotMapCleanConfigView robotMapCleanConfigView, View view3) {
        super(obj, view, i11);
        this.f37895a = barrier;
        this.f37896b = barrier2;
        this.f37897c = barrier3;
        this.f37898d = view2;
        this.f37899e = linearLayout;
        this.f37900f = imageView;
        this.f37901g = imageView2;
        this.f37902i = imageView3;
        this.f37903k = frameLayout;
        this.f37904o = frameLayout2;
        this.f37905p = linearLayout2;
        this.f37906q = constraintLayout;
        this.f37907r = constraintLayout2;
        this.f37908s = linearLayout3;
        this.f37909v = linearLayout4;
        this.f37910w = recyclerView;
        this.f37911x = contentScrollView;
        this.f37912y = nestedScrollView;
        this.f37913z = textView;
        this.A = textView2;
        this.B = textView3;
        this.H = imageView4;
        this.I = textView4;
        this.L = textView5;
        this.M = textView6;
        this.P = textView7;
        this.Q = textView8;
        this.W = robotMapCleanConfigView;
        this.X = view3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable RobotDetailViewModel robotDetailViewModel);
}
