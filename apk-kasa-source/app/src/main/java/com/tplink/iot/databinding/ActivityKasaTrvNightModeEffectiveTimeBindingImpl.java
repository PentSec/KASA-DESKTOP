package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvNightModeEffectiveTimeBindingImpl extends ActivityKasaTrvNightModeEffectiveTimeBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27702w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27703x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27704s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f27705v;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(12);
        f27702w = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_toolbar_trv_left_arrow_center_title_right_save"}, new int[]{8}, new int[]{R.layout.layout_toolbar_trv_left_arrow_center_title_right_save});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27703x = sparseIntArray;
        sparseIntArray.put(R.id.custom_time_duration_cl, 9);
        sparseIntArray.put(R.id.right_arrow_iv, 10);
        sparseIntArray.put(R.id.plus_one_day_tv, 11);
    }

    public ActivityKasaTrvNightModeEffectiveTimeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f27702w, f27703x));
    }

    private boolean d(LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27705v |= 1;
        }
        return true;
    }

    public void e(@Nullable TRVSettingsViewModel tRVSettingsViewModel) {
        this.f27701r = tRVSettingsViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27705v;
            this.f27705v = 0L;
        }
        View.OnClickListener onClickListener = this.f27700q;
        if ((j11 & 12) != 0) {
            this.f27689a.setOnClickListener(onClickListener);
            this.f27690b.setOnClickListener(onClickListener);
            this.f27692d.setOnClickListener(onClickListener);
            this.f27693e.setOnClickListener(onClickListener);
            this.f27694f.setOnClickListener(onClickListener);
            this.f27697k.setOnClickListener(onClickListener);
            this.f27698o.setOnClickListener(onClickListener);
        }
        ViewDataBinding.executeBindingsOn(this.f27699p);
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f27700q = onClickListener;
        synchronized (this) {
            this.f27705v |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f27705v != 0) {
                return true;
            }
            return this.f27699p.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27705v = 8L;
        }
        this.f27699p.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f27699p.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (149 == i11) {
            e((TRVSettingsViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            f((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityKasaTrvNightModeEffectiveTimeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextViewPlus) objArr[6], (ImageView) objArr[4], (ConstraintLayout) objArr[9], (TextViewPlus) objArr[7], (TextViewPlus) objArr[5], (ImageView) objArr[3], (TextViewPlus) objArr[11], (ImageView) objArr[10], (ImageView) objArr[1], (TextViewPlus) objArr[2], (LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding) objArr[8]);
        this.f27705v = -1L;
        this.f27689a.setTag(null);
        this.f27690b.setTag(null);
        this.f27692d.setTag(null);
        this.f27693e.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27704s = linearLayout;
        linearLayout.setTag(null);
        this.f27694f.setTag(null);
        this.f27697k.setTag(null);
        this.f27698o.setTag(null);
        setContainedBinding(this.f27699p);
        setRootTag(view);
        invalidateAll();
    }
}
