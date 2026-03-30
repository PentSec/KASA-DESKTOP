package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.widget.RobotMapShortcutListView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotMapSelectorBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f34378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f34379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f34380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f34381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f34382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RobotMapShortcutListView f34383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f34384g;

    protected FragmentRobotMapSelectorBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, TextView textView2, TextView textView3, AppCompatTextView appCompatTextView, RobotMapShortcutListView robotMapShortcutListView) {
        super(obj, view, i11);
        this.f34378a = imageView;
        this.f34379b = textView;
        this.f34380c = textView2;
        this.f34381d = textView3;
        this.f34382e = appCompatTextView;
        this.f34383f = robotMapShortcutListView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
