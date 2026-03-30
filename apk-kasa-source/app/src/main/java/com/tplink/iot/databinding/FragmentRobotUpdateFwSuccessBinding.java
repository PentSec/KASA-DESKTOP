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
public abstract class FragmentRobotUpdateFwSuccessBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f34564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f34565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f34567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f34569g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34570i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected f f34571k;

    protected FragmentRobotUpdateFwSuccessBinding(Object obj, View view, int i11, Button button, Button button2, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f34563a = button;
        this.f34564b = button2;
        this.f34565c = imageView;
        this.f34566d = linearLayout;
        this.f34567e = textView;
        this.f34568f = textView2;
        this.f34569g = textView3;
    }
}
