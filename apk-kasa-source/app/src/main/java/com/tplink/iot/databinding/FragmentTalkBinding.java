package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.libbaseui.base.widget.RippleLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentTalkBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f35669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f35670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RippleLayout f35671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageButton f35672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected TalkViewModel f35673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f35674f;

    protected FragmentTalkBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, RippleLayout rippleLayout, ImageButton imageButton) {
        super(obj, view, i11);
        this.f35669a = imageView;
        this.f35670b = textView;
        this.f35671c = rippleLayout;
        this.f35672d = imageButton;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable TalkViewModel talkViewModel);
}
