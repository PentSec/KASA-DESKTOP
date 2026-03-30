package com.tplink.libbaseui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.lightstrip.LightStripDetailBgView;
import com.tplink.libbaseui.base.widget.lightstrip.RippleRevealFrameLayout;
import rz.f;

/* JADX INFO: loaded from: classes6.dex */
public class LayoutLightStripDetailBgBindingImpl extends LayoutLightStripDetailBgBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f65352g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f65353i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final FrameLayout f65354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f65355f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f65353i = sparseIntArray;
        sparseIntArray.put(f.bg_view_bottom, 1);
        sparseIntArray.put(f.bg_ripple_layout, 2);
        sparseIntArray.put(f.light_strip_bg, 3);
        sparseIntArray.put(f.mask_view, 4);
    }

    public LayoutLightStripDetailBgBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f65352g, f65353i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f65355f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f65355f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f65355f = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private LayoutLightStripDetailBgBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RippleRevealFrameLayout) objArr[2], (View) objArr[1], (LightStripDetailBgView) objArr[3], (View) objArr[4]);
        this.f65355f = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f65354e = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
