package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVTempRecordViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvTempOverallReportsBindingImpl extends ActivityKasaTrvTempOverallReportsBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27916o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27917p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27918i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f27919k;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(7);
        f27916o = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_toolbar_trv_left_arrow_center_title_right_iv"}, new int[]{1}, new int[]{R.layout.layout_toolbar_trv_left_arrow_center_title_right_iv});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27917p = sparseIntArray;
        sparseIntArray.put(R.id.calendar_scroll_view, 2);
        sparseIntArray.put(R.id.last_month_tv, 3);
        sparseIntArray.put(R.id.last_month_rcv, 4);
        sparseIntArray.put(R.id.current_month_tv, 5);
        sparseIntArray.put(R.id.current_month_rcv, 6);
    }

    public ActivityKasaTrvTempOverallReportsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f27916o, f27917p));
    }

    private boolean d(LayoutToolbarTrvLeftArrowCenterTitleRightIvBinding layoutToolbarTrvLeftArrowCenterTitleRightIvBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27919k |= 1;
        }
        return true;
    }

    public void e(@Nullable TRVTempRecordViewModel tRVTempRecordViewModel) {
        this.f27915g = tRVTempRecordViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27919k = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.f27914f);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f27919k != 0) {
                return true;
            }
            return this.f27914f.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27919k = 4L;
        }
        this.f27914f.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((LayoutToolbarTrvLeftArrowCenterTitleRightIvBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f27914f.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (227 != i11) {
            return false;
        }
        e((TRVTempRecordViewModel) obj);
        return true;
    }

    private ActivityKasaTrvTempOverallReportsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (NestedScrollView) objArr[2], (RecyclerView) objArr[6], (TextViewPlus) objArr[5], (RecyclerView) objArr[4], (TextViewPlus) objArr[3], (LayoutToolbarTrvLeftArrowCenterTitleRightIvBinding) objArr[1]);
        this.f27919k = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27918i = linearLayout;
        linearLayout.setTag(null);
        setContainedBinding(this.f27914f);
        setRootTag(view);
        invalidateAll();
    }
}
