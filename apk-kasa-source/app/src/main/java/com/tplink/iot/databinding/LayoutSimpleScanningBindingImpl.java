package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutSimpleScanningBindingImpl extends LayoutSimpleScanningBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38129f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38130g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f38131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f38132e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38130g = sparseIntArray;
        sparseIntArray.put(R.id.circle_progress_bar, 1);
        sparseIntArray.put(R.id.tv_hint, 2);
        sparseIntArray.put(R.id.tv_count, 3);
    }

    public LayoutSimpleScanningBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f38129f, f38130g));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f38132e = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38132e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38132e = 1L;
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

    private LayoutSimpleScanningBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPCircleProgressBar) objArr[1], (TextView) objArr[3], (TextView) objArr[2]);
        this.f38132e = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f38131d = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
