package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotInheritAfterSetQsInfoBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f34294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f34295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34297g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f34298i;

    protected FragmentRobotInheritAfterSetQsInfoBinding(Object obj, View view, int i11, Button button, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f34291a = button;
        this.f34292b = imageView;
        this.f34293c = linearLayout;
        this.f34294d = textView;
        this.f34295e = textView2;
        this.f34296f = textView3;
    }
}
