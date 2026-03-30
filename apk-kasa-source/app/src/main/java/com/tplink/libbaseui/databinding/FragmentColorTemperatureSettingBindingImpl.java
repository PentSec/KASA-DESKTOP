package com.tplink.libbaseui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libbaseui.base.widget.colorbulb.ColorTempWrapView;
import rz.f;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentColorTemperatureSettingBindingImpl extends FragmentColorTemperatureSettingBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f65305e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f65306f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f65307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f65308d;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f65306f = sparseIntArray;
        sparseIntArray.put(f.color_temperature_wrap_view, 1);
        sparseIntArray.put(f.brightness_seek_bar, 2);
    }

    public FragmentColorTemperatureSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f65305e, f65306f));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f65308d = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f65308d != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f65308d = 1L;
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

    private FragmentColorTemperatureSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (BrightnessSeekBar) objArr[2], (ColorTempWrapView) objArr[1]);
        this.f65308d = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f65307c = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
