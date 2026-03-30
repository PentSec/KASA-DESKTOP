package com.tplink.libbaseui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import rz.f;

/* JADX INFO: loaded from: classes6.dex */
public class LayoutHourMinPickerViewBindingImpl extends LayoutHourMinPickerViewBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f65336f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f65337g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final FrameLayout f65338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f65339e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f65337g = sparseIntArray;
        sparseIntArray.put(f.hour_picker, 1);
        sparseIntArray.put(f.tv_space_divider, 2);
        sparseIntArray.put(f.min_picker, 3);
    }

    public LayoutHourMinPickerViewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f65336f, f65337g));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f65339e = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f65339e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f65339e = 1L;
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

    private LayoutHourMinPickerViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (NumberPickerView) objArr[1], (NumberPickerView) objArr[3], (TextView) objArr[2]);
        this.f65339e = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f65338d = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
