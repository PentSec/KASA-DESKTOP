package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType;
import com.tplink.libtpnetwork.libwss.bean.LinkingInfoResult;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityThirdPartLinkAppSelectBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f30182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f30183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Group f30184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f30187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f30188g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f30189i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f30190k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> f30191o;

    protected ActivityThirdPartLinkAppSelectBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, Group group, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f30182a = imageView;
        this.f30183b = imageView2;
        this.f30184c = group;
        this.f30185d = constraintLayout;
        this.f30186e = constraintLayout2;
        this.f30187f = textView;
        this.f30188g = textView2;
        this.f30189i = textView3;
        this.f30190k = textView4;
    }

    public abstract void d(@Nullable MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveData);
}
