package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotWifiListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f34606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Toolbar f34609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f34611g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f34612i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f34613k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f34614o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34615p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected f f34616q;

    protected FragmentRobotWifiListBinding(Object obj, View view, int i11, Button button, Button button2, LinearLayout linearLayout, RecyclerView recyclerView, Toolbar toolbar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f34605a = button;
        this.f34606b = button2;
        this.f34607c = linearLayout;
        this.f34608d = recyclerView;
        this.f34609e = toolbar;
        this.f34610f = textView;
        this.f34611g = textView2;
        this.f34612i = textView3;
        this.f34613k = textView4;
        this.f34614o = textView5;
    }
}
