package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripSettingsViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutLightStripSettingsOtherExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f37490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f37491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f37492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected LightStripSettingsViewModel f37494e;

    protected LayoutLightStripSettingsOtherExtBinding(Object obj, View view, int i11, ItemInfoLayout itemInfoLayout, ItemInfoLayout itemInfoLayout2, ItemInfoLayout itemInfoLayout3) {
        super(obj, view, i11);
        this.f37490a = itemInfoLayout;
        this.f37491b = itemInfoLayout2;
        this.f37492c = itemInfoLayout3;
    }
}
