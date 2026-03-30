package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutRobotMapManagerPanelBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f37928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f37929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f37930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f37931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f37932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f37933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37934g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected RobotDetailViewModel f37935i;

    protected LayoutRobotMapManagerPanelBinding(Object obj, View view, int i11, ImageView imageView, View view2, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f37928a = imageView;
        this.f37929b = view2;
        this.f37930c = recyclerView;
        this.f37931d = textView;
        this.f37932e = textView2;
        this.f37933f = textView3;
    }
}
