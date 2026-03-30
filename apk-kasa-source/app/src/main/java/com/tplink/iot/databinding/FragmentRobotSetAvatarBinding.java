package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetAvatarViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotSetAvatarBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f34515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f34517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f34518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f34521g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34522i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected RobotSetAvatarViewModel f34523k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected f f34524o;

    protected FragmentRobotSetAvatarBinding(Object obj, View view, int i11, TPRefreshableButton2 tPRefreshableButton2, RecyclerView recyclerView, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f34515a = tPRefreshableButton2;
        this.f34516b = recyclerView;
        this.f34517c = imageView;
        this.f34518d = imageView2;
        this.f34519e = linearLayout;
        this.f34520f = textView;
        this.f34521g = textView2;
    }
}
