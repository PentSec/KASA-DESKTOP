package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentAclAuthSuccessBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f31136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPCircleProgressBar f31137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f31138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f31139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31140e;

    protected FragmentAclAuthSuccessBinding(Object obj, View view, int i11, Button button, TPCircleProgressBar tPCircleProgressBar, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i11);
        this.f31136a = button;
        this.f31137b = tPCircleProgressBar;
        this.f31138c = recyclerView;
        this.f31139d = textView;
    }
}
