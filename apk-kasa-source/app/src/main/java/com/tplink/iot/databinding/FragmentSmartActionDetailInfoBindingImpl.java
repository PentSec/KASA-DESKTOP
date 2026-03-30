package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSmartActionDetailInfoBindingImpl extends FragmentSmartActionDetailInfoBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34790y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34791z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34792w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f34793x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34791z = sparseIntArray;
        sparseIntArray.put(R.id.tv_name, 1);
        sparseIntArray.put(R.id.tv_condition_header, 2);
        sparseIntArray.put(R.id.tv_condition_type, 3);
        sparseIntArray.put(R.id.rv_conditions, 4);
        sparseIntArray.put(R.id.tv_task_delay, 5);
        sparseIntArray.put(R.id.rv_tasks, 6);
        sparseIntArray.put(R.id.divider_effective_time, 7);
        sparseIntArray.put(R.id.ll_effective_time, 8);
        sparseIntArray.put(R.id.tv_all_day, 9);
        sparseIntArray.put(R.id.rl_custom_time, 10);
        sparseIntArray.put(R.id.tv_start_time, 11);
        sparseIntArray.put(R.id.iv_arrow, 12);
        sparseIntArray.put(R.id.tv_end_time, 13);
        sparseIntArray.put(R.id.tv_next_day, 14);
        sparseIntArray.put(R.id.weekday_picker_view, 15);
    }

    public FragmentSmartActionDetailInfoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f34790y, f34791z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f34793x = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34793x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34793x = 1L;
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

    private FragmentSmartActionDetailInfoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[7], (ImageView) objArr[12], (LinearLayout) objArr[8], (RelativeLayout) objArr[10], (RecyclerView) objArr[4], (RecyclerView) objArr[6], (TextView) objArr[9], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[13], (TextView) objArr[1], (TextView) objArr[14], (TextView) objArr[11], (TextView) objArr[5], (WeekdayPickerView) objArr[15]);
        this.f34793x = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34792w = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
