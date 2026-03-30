package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class ViewTimeHourMinSecPickerBindingImpl extends ViewTimeHourMinSecPickerBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38783g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38784i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final FrameLayout f38785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f38786f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38784i = sparseIntArray;
        sparseIntArray.put(R.id.hour_picker, 1);
        sparseIntArray.put(R.id.tv_space_divider, 2);
        sparseIntArray.put(R.id.min_picker, 3);
        sparseIntArray.put(R.id.sec_picker, 4);
    }

    public ViewTimeHourMinSecPickerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f38783g, f38784i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f38786f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38786f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38786f = 1L;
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

    private ViewTimeHourMinSecPickerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (NumberPickerView) objArr[1], (NumberPickerView) objArr[3], (NumberPickerView) objArr[4], (TextView) objArr[2]);
        this.f38786f = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f38785e = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
