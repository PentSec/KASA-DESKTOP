package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCameraAlarmDurationBindingImpl extends ActivityCameraAlarmDurationBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26016v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26017w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f26018q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26019r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f26020s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26017w = sparseIntArray;
        sparseIntArray.put(R.id.rl_duration_type, 2);
        sparseIntArray.put(R.id.layout_default_time, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.iv_default_check, 5);
        sparseIntArray.put(R.id.layout_custom_time, 6);
        sparseIntArray.put(R.id.tv_custom_title, 7);
        sparseIntArray.put(R.id.iv_custom_check, 8);
        sparseIntArray.put(R.id.view_space, 9);
        sparseIntArray.put(R.id.rv_durations, 10);
        sparseIntArray.put(R.id.ll_time_picker, 11);
        sparseIntArray.put(R.id.npv_duration_sec, 12);
    }

    public ActivityCameraAlarmDurationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f26016v, f26017w));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f26020s = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26020s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26020s = 1L;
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

    private ActivityCameraAlarmDurationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[8], (ImageView) objArr[5], (ConstraintLayout) objArr[6], (ConstraintLayout) objArr[3], (LinearLayout) objArr[11], (NumberPickerView) objArr[12], (RelativeLayout) objArr[2], (RecyclerView) objArr[10], (TextView) objArr[7], (TextView) objArr[4], (View) objArr[9]);
        this.f26020s = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f26018q = nestedScrollView;
        nestedScrollView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f26019r = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
