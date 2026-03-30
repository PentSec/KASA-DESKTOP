package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripSettingsViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutLightStripSettingsOtherExtBindingImpl extends LayoutLightStripSettingsOtherExtBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37495i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37496k = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f37498g;

    public LayoutLightStripSettingsOtherExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f37495i, f37496k));
    }

    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f37493d = onClickListener;
        synchronized (this) {
            this.f37498g |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    public void e(@Nullable LightStripSettingsViewModel lightStripSettingsViewModel) {
        this.f37494e = lightStripSettingsViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37498g;
            this.f37498g = 0L;
        }
        View.OnClickListener onClickListener = this.f37493d;
        if ((j11 & 5) != 0) {
            this.f37490a.setOnClickListener(onClickListener);
            this.f37491b.setOnClickListener(onClickListener);
            this.f37492c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37498g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37498g = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (181 != i11) {
                return false;
            }
            e((LightStripSettingsViewModel) obj);
        }
        return true;
    }

    private LayoutLightStripSettingsOtherExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ItemInfoLayout) objArr[3], (ItemInfoLayout) objArr[1], (ItemInfoLayout) objArr[2]);
        this.f37498g = -1L;
        this.f37490a.setTag(null);
        this.f37491b.setTag(null);
        this.f37492c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37497f = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
