package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.SpotlightView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentPowerStripChildPlugKasauiBindingImpl extends FragmentPowerStripChildPlugKasauiBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33873g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33874i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f33876f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33874i = sparseIntArray;
        sparseIntArray.put(R.id.button_device_power, 1);
        sparseIntArray.put(R.id.image_device_background, 2);
        sparseIntArray.put(R.id.view_spotlight, 3);
        sparseIntArray.put(R.id.multi_features_grid, 4);
    }

    public FragmentPowerStripChildPlugKasauiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f33873g, f33874i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33876f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33876f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33876f = 1L;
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

    private FragmentPowerStripChildPlugKasauiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[1], (AppSVGImageView) objArr[2], (MultiFeaturesGridView) objArr[4], (SpotlightView) objArr[3]);
        this.f33876f = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33875e = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
