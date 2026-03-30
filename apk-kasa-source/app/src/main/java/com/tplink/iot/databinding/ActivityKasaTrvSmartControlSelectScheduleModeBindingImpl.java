package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvSmartControlSelectScheduleModeBindingImpl extends ActivityKasaTrvSmartControlSelectScheduleModeBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27871k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27872o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27873g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f27874i;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(6);
        f27871k = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_toolbar_trv_left_arrow_center_title_right_save", "layout_item_trv_left_text_right_checkmark", "layout_item_trv_left_text_right_checkmark", "layout_item_trv_left_text_right_checkmark"}, new int[]{1, 2, 3, 4}, new int[]{R.layout.layout_toolbar_trv_left_arrow_center_title_right_save, R.layout.layout_item_trv_left_text_right_checkmark, R.layout.layout_item_trv_left_text_right_checkmark, R.layout.layout_item_trv_left_text_right_checkmark});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27872o = sparseIntArray;
        sparseIntArray.put(R.id.tips_tv, 5);
    }

    public ActivityKasaTrvSmartControlSelectScheduleModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f27871k, f27872o));
    }

    private boolean d(LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27874i |= 1;
        }
        return true;
    }

    private boolean e(LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27874i |= 2;
        }
        return true;
    }

    private boolean f(LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27874i |= 8;
        }
        return true;
    }

    private boolean h(LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27874i |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27874i = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.f27868d);
        ViewDataBinding.executeBindingsOn(this.f27865a);
        ViewDataBinding.executeBindingsOn(this.f27869e);
        ViewDataBinding.executeBindingsOn(this.f27866b);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f27874i != 0) {
                return true;
            }
            return this.f27868d.hasPendingBindings() || this.f27865a.hasPendingBindings() || this.f27869e.hasPendingBindings() || this.f27866b.hasPendingBindings();
        }
    }

    public void i(@Nullable TRVSmartControlScheduleViewModel tRVSmartControlScheduleViewModel) {
        this.f27870f = tRVSmartControlScheduleViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27874i = 32L;
        }
        this.f27868d.invalidateAll();
        this.f27865a.invalidateAll();
        this.f27869e.invalidateAll();
        this.f27866b.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return d((LayoutItemTrvLeftTextRightCheckmarkBinding) obj, i12);
        }
        if (i11 == 1) {
            return e((LayoutItemTrvLeftTextRightCheckmarkBinding) obj, i12);
        }
        if (i11 == 2) {
            return h((LayoutItemTrvLeftTextRightCheckmarkBinding) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return f((LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f27868d.setLifecycleOwner(lifecycleOwner);
        this.f27865a.setLifecycleOwner(lifecycleOwner);
        this.f27869e.setLifecycleOwner(lifecycleOwner);
        this.f27866b.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (227 != i11) {
            return false;
        }
        i((TRVSmartControlScheduleViewModel) obj);
        return true;
    }

    private ActivityKasaTrvSmartControlSelectScheduleModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (LayoutItemTrvLeftTextRightCheckmarkBinding) objArr[2], (LayoutItemTrvLeftTextRightCheckmarkBinding) objArr[4], (TextViewPlus) objArr[5], (LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding) objArr[1], (LayoutItemTrvLeftTextRightCheckmarkBinding) objArr[3]);
        this.f27874i = -1L;
        setContainedBinding(this.f27865a);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27873g = linearLayout;
        linearLayout.setTag(null);
        setContainedBinding(this.f27866b);
        setContainedBinding(this.f27868d);
        setContainedBinding(this.f27869e);
        setRootTag(view);
        invalidateAll();
    }
}
