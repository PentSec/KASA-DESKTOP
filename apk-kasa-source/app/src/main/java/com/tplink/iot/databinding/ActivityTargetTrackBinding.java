package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.targettrack.TargetTrackViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTargetTrackBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f30151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CheckBox f30152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final NoninteractiveCheckBox f30153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f30154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f30155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected TargetTrackViewModel f30156g;

    protected ActivityTargetTrackBinding(Object obj, View view, int i11, RelativeLayout relativeLayout, TextView textView, CheckBox checkBox, NoninteractiveCheckBox noninteractiveCheckBox, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f30150a = relativeLayout;
        this.f30151b = textView;
        this.f30152c = checkBox;
        this.f30153d = noninteractiveCheckBox;
        this.f30154e = textView2;
        this.f30155f = textView3;
    }

    public abstract void d(@Nullable TargetTrackViewModel targetTrackViewModel);
}
