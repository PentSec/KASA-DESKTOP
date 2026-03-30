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
import org.libpag.PAGView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotCheckStatusBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PAGView f34040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f34041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34043g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f34044i;

    protected FragmentRobotCheckStatusBinding(Object obj, View view, int i11, Button button, ImageView imageView, LinearLayout linearLayout, PAGView pAGView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f34037a = button;
        this.f34038b = imageView;
        this.f34039c = linearLayout;
        this.f34040d = pAGView;
        this.f34041e = textView;
        this.f34042f = textView2;
    }
}
