package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotMapHintBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f34336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f34337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PointTextView f34338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final PointTextView f34339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final PointTextView f34340g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final PointTextView f34341i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final PointTextView f34342k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f34343o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f34344p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34345q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected f f34346r;

    protected FragmentRobotMapHintBinding(Object obj, View view, int i11, Button button, ImageView imageView, ImageView imageView2, TextView textView, PointTextView pointTextView, PointTextView pointTextView2, PointTextView pointTextView3, PointTextView pointTextView4, PointTextView pointTextView5, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f34334a = button;
        this.f34335b = imageView;
        this.f34336c = imageView2;
        this.f34337d = textView;
        this.f34338e = pointTextView;
        this.f34339f = pointTextView2;
        this.f34340g = pointTextView3;
        this.f34341i = pointTextView4;
        this.f34342k = pointTextView5;
        this.f34343o = textView2;
        this.f34344p = textView3;
    }
}
