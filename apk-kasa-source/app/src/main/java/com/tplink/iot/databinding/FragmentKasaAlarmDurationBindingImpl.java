package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaAlarmDurationBindingImpl extends FragmentKasaAlarmDurationBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32941g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32942i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f32943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f32944f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32942i = sparseIntArray;
        sparseIntArray.put(R.id.rv_durations, 1);
        sparseIntArray.put(R.id.ll_time_picker, 2);
        sparseIntArray.put(R.id.npv_duration_min, 3);
        sparseIntArray.put(R.id.npv_duration_sec, 4);
    }

    public FragmentKasaAlarmDurationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f32941g, f32942i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f32944f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32944f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32944f = 1L;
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

    private FragmentKasaAlarmDurationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[2], (NumberPickerView) objArr[3], (NumberPickerView) objArr[4], (RecyclerView) objArr[1]);
        this.f32944f = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f32943e = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
