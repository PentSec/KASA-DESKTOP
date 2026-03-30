package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotAddCustomCleanBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f33944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f33945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Group f33946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Group f33947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f33948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f33949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f33950g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f33951i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33952k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f33953o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f33954p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f33955q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f33956r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f33957s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f33958v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f33959w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final RobotMapCleanConfigView f33960x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33961y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected RobotAddCustomCleanBottomFragment f33962z;

    protected FragmentRobotAddCustomCleanBinding(Object obj, View view, int i11, TextView textView, DrawableEditText drawableEditText, Group group, Group group2, ImageView imageView, ImageView imageView2, FrameLayout frameLayout, ConstraintLayout constraintLayout, RecyclerView recyclerView, NestedScrollView nestedScrollView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, RobotMapCleanConfigView robotMapCleanConfigView) {
        super(obj, view, i11);
        this.f33944a = textView;
        this.f33945b = drawableEditText;
        this.f33946c = group;
        this.f33947d = group2;
        this.f33948e = imageView;
        this.f33949f = imageView2;
        this.f33950g = frameLayout;
        this.f33951i = constraintLayout;
        this.f33952k = recyclerView;
        this.f33953o = nestedScrollView;
        this.f33954p = textView2;
        this.f33955q = textView3;
        this.f33956r = textView4;
        this.f33957s = textView5;
        this.f33958v = textView6;
        this.f33959w = textView7;
        this.f33960x = robotMapCleanConfigView;
    }

    public abstract void d(@Nullable RobotAddCustomCleanBottomFragment robotAddCustomCleanBottomFragment);

    public abstract void e(@Nullable View.OnClickListener onClickListener);
}
