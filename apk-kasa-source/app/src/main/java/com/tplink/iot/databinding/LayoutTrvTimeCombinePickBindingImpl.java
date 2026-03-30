package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutTrvTimeCombinePickBindingImpl extends LayoutTrvTimeCombinePickBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38431f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38432g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final LinearLayout f38433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f38434e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38432g = sparseIntArray;
        sparseIntArray.put(R.id.hour_picker_view, 1);
        sparseIntArray.put(R.id.min_picker_view, 2);
        sparseIntArray.put(R.id.am_pm_picker_view, 3);
    }

    public LayoutTrvTimeCombinePickBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f38431f, f38432g));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f38434e = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38434e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38434e = 1L;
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

    private LayoutTrvTimeCombinePickBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (NumberPickerView) objArr[3], (NumberPickerView) objArr[1], (NumberPickerView) objArr[2]);
        this.f38434e = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f38433d = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
