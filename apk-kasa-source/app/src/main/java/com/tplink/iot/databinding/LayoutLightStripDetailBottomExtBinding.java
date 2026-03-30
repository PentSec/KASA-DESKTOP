package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripDetailViewModel;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutLightStripDetailBottomExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final MultiFeaturesGridView f37443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ThingNextEventView f37444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ThingUsageView f37445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected LightStripDetailViewModel f37447e;

    protected LayoutLightStripDetailBottomExtBinding(Object obj, View view, int i11, MultiFeaturesGridView multiFeaturesGridView, ThingNextEventView thingNextEventView, ThingUsageView thingUsageView) {
        super(obj, view, i11);
        this.f37443a = multiFeaturesGridView;
        this.f37444b = thingNextEventView;
        this.f37445c = thingUsageView;
    }
}
