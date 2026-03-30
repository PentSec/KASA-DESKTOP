package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetRoomViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotRoomSelectBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton f34481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f34483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f34484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected RobotSetRoomViewModel f34486g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f34487i;

    protected FragmentRobotRoomSelectBinding(Object obj, View view, int i11, LinearLayout linearLayout, TPRefreshableButton tPRefreshableButton, RecyclerView recyclerView, ImageView imageView, TextView textView) {
        super(obj, view, i11);
        this.f34480a = linearLayout;
        this.f34481b = tPRefreshableButton;
        this.f34482c = recyclerView;
        this.f34483d = imageView;
        this.f34484e = textView;
    }
}
