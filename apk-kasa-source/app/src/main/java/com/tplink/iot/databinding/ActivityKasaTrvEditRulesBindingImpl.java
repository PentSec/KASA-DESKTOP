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
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.widget.trv.CircleScheduleEditView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvEditRulesBindingImpl extends ActivityKasaTrvEditRulesBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27666q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27667r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f27668k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27669o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f27670p;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(9);
        f27666q = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"layout_toolbar_trv_left_arrow_center_title_right_save", "view_kasa_trv_current_select_rule_card"}, new int[]{2, 3}, new int[]{R.layout.layout_toolbar_trv_left_arrow_center_title_right_save, R.layout.view_kasa_trv_current_select_rule_card});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27667r = sparseIntArray;
        sparseIntArray.put(R.id.edit_day_tv, 4);
        sparseIntArray.put(R.id.circle_schedule_edit_view, 5);
        sparseIntArray.put(R.id.not_full_schedule_tips_tv, 6);
        sparseIntArray.put(R.id.add_rule_tv, 7);
        sparseIntArray.put(R.id.current_select_rule_tv, 8);
    }

    public ActivityKasaTrvEditRulesBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f27666q, f27667r));
    }

    private boolean d(ViewKasaTrvCurrentSelectRuleCardBinding viewKasaTrvCurrentSelectRuleCardBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27670p |= 1;
        }
        return true;
    }

    private boolean e(LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27670p |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27670p = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.f27664g);
        ViewDataBinding.executeBindingsOn(this.f27660c);
    }

    public void f(@Nullable TRVSmartControlScheduleViewModel tRVSmartControlScheduleViewModel) {
        this.f27665i = tRVSmartControlScheduleViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f27670p != 0) {
                return true;
            }
            return this.f27664g.hasPendingBindings() || this.f27660c.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27670p = 8L;
        }
        this.f27664g.invalidateAll();
        this.f27660c.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return d((ViewKasaTrvCurrentSelectRuleCardBinding) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return e((LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f27664g.setLifecycleOwner(lifecycleOwner);
        this.f27660c.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (227 != i11) {
            return false;
        }
        f((TRVSmartControlScheduleViewModel) obj);
        return true;
    }

    private ActivityKasaTrvEditRulesBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (TextViewPlus) objArr[7], (CircleScheduleEditView) objArr[5], (ViewKasaTrvCurrentSelectRuleCardBinding) objArr[3], (TextViewPlus) objArr[8], (TextViewPlus) objArr[4], (TextViewPlus) objArr[6], (LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding) objArr[2]);
        this.f27670p = -1L;
        setContainedBinding(this.f27660c);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f27668k = nestedScrollView;
        nestedScrollView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f27669o = linearLayout;
        linearLayout.setTag(null);
        setContainedBinding(this.f27664g);
        setRootTag(view);
        invalidateAll();
    }
}
