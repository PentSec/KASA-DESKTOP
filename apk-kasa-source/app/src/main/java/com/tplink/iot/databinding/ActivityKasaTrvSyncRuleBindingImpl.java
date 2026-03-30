package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvSyncRuleBindingImpl extends ActivityKasaTrvSyncRuleBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27885s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27886v;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27887p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27888q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f27889r;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(11);
        f27885s = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"layout_toolbar_trv_left_arrow_center_title_right_save", "layout_item_trv_left_text_right_checkmark", "layout_item_trv_left_text_right_checkmark", "layout_item_trv_left_text_right_checkmark", "layout_item_trv_left_text_right_checkmark", "layout_item_trv_left_text_right_checkmark", "layout_item_trv_left_text_right_checkmark"}, new int[]{2, 3, 4, 5, 6, 7, 8}, new int[]{R.layout.layout_toolbar_trv_left_arrow_center_title_right_save, R.layout.layout_item_trv_left_text_right_checkmark, R.layout.layout_item_trv_left_text_right_checkmark, R.layout.layout_item_trv_left_text_right_checkmark, R.layout.layout_item_trv_left_text_right_checkmark, R.layout.layout_item_trv_left_text_right_checkmark, R.layout.layout_item_trv_left_text_right_checkmark});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27886v = sparseIntArray;
        sparseIntArray.put(R.id.tips_tv, 9);
        sparseIntArray.put(R.id.sync_tv, 10);
    }

    public ActivityKasaTrvSyncRuleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f27885s, f27886v));
    }

    private boolean d(LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27889r |= 32;
        }
        return true;
    }

    private boolean e(LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27889r |= 16;
        }
        return true;
    }

    private boolean f(LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27889r |= 1;
        }
        return true;
    }

    private boolean h(LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27889r |= 2;
        }
        return true;
    }

    private boolean i(LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27889r |= 8;
        }
        return true;
    }

    private boolean j(LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27889r |= 4;
        }
        return true;
    }

    private boolean l(LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27889r |= 64;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27889r = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.f27883k);
        ViewDataBinding.executeBindingsOn(this.f27875a);
        ViewDataBinding.executeBindingsOn(this.f27876b);
        ViewDataBinding.executeBindingsOn(this.f27877c);
        ViewDataBinding.executeBindingsOn(this.f27878d);
        ViewDataBinding.executeBindingsOn(this.f27879e);
        ViewDataBinding.executeBindingsOn(this.f27880f);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f27889r != 0) {
                return true;
            }
            return this.f27883k.hasPendingBindings() || this.f27875a.hasPendingBindings() || this.f27876b.hasPendingBindings() || this.f27877c.hasPendingBindings() || this.f27878d.hasPendingBindings() || this.f27879e.hasPendingBindings() || this.f27880f.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27889r = 256L;
        }
        this.f27883k.invalidateAll();
        this.f27875a.invalidateAll();
        this.f27876b.invalidateAll();
        this.f27877c.invalidateAll();
        this.f27878d.invalidateAll();
        this.f27879e.invalidateAll();
        this.f27880f.invalidateAll();
        requestRebind();
    }

    public void m(@Nullable TRVSmartControlScheduleViewModel tRVSmartControlScheduleViewModel) {
        this.f27884o = tRVSmartControlScheduleViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return f((LayoutItemTrvLeftTextRightCheckmarkBinding) obj, i12);
            case 1:
                return h((LayoutItemTrvLeftTextRightCheckmarkBinding) obj, i12);
            case 2:
                return j((LayoutItemTrvLeftTextRightCheckmarkBinding) obj, i12);
            case 3:
                return i((LayoutItemTrvLeftTextRightCheckmarkBinding) obj, i12);
            case 4:
                return e((LayoutItemTrvLeftTextRightCheckmarkBinding) obj, i12);
            case 5:
                return d((LayoutItemTrvLeftTextRightCheckmarkBinding) obj, i12);
            case 6:
                return l((LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f27883k.setLifecycleOwner(lifecycleOwner);
        this.f27875a.setLifecycleOwner(lifecycleOwner);
        this.f27876b.setLifecycleOwner(lifecycleOwner);
        this.f27877c.setLifecycleOwner(lifecycleOwner);
        this.f27878d.setLifecycleOwner(lifecycleOwner);
        this.f27879e.setLifecycleOwner(lifecycleOwner);
        this.f27880f.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (227 != i11) {
            return false;
        }
        m((TRVSmartControlScheduleViewModel) obj);
        return true;
    }

    private ActivityKasaTrvSyncRuleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 7, (LayoutItemTrvLeftTextRightCheckmarkBinding) objArr[3], (LayoutItemTrvLeftTextRightCheckmarkBinding) objArr[4], (LayoutItemTrvLeftTextRightCheckmarkBinding) objArr[5], (LayoutItemTrvLeftTextRightCheckmarkBinding) objArr[6], (LayoutItemTrvLeftTextRightCheckmarkBinding) objArr[7], (LayoutItemTrvLeftTextRightCheckmarkBinding) objArr[8], (TextViewPlus) objArr[10], (TextViewPlus) objArr[9], (LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding) objArr[2]);
        this.f27889r = -1L;
        setContainedBinding(this.f27875a);
        setContainedBinding(this.f27876b);
        setContainedBinding(this.f27877c);
        setContainedBinding(this.f27878d);
        setContainedBinding(this.f27879e);
        setContainedBinding(this.f27880f);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f27887p = constraintLayout;
        constraintLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f27888q = linearLayout;
        linearLayout.setTag(null);
        setContainedBinding(this.f27883k);
        setRootTag(view);
        invalidateAll();
    }
}
