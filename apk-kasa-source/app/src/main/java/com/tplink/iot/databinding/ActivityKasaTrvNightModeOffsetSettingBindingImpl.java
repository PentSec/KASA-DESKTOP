package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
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
public class ActivityKasaTrvNightModeOffsetSettingBindingImpl extends ActivityKasaTrvNightModeOffsetSettingBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27713o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27714p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27715i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f27716k;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(6);
        f27713o = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_toolbar_trv_left_arrow_center_title_right_save"}, new int[]{3}, new int[]{R.layout.layout_toolbar_trv_left_arrow_center_title_right_save});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27714p = sparseIntArray;
        sparseIntArray.put(R.id.sunset_offset_tv, 4);
        sparseIntArray.put(R.id.sunrise_offset_tv, 5);
    }

    public ActivityKasaTrvNightModeOffsetSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f27713o, f27714p));
    }

    private boolean d(LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27716k |= 1;
        }
        return true;
    }

    public void e(@Nullable TRVSettingsViewModel tRVSettingsViewModel) {
        this.f27712g = tRVSettingsViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27716k;
            this.f27716k = 0L;
        }
        View.OnClickListener onClickListener = this.f27711f;
        if ((j11 & 12) != 0) {
            this.f27706a.setOnClickListener(onClickListener);
            this.f27708c.setOnClickListener(onClickListener);
        }
        ViewDataBinding.executeBindingsOn(this.f27710e);
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f27711f = onClickListener;
        synchronized (this) {
            this.f27716k |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f27716k != 0) {
                return true;
            }
            return this.f27710e.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27716k = 8L;
        }
        this.f27710e.invalidateAll();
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
        this.f27710e.setLifecycleOwner(lifecycleOwner);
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

    private ActivityKasaTrvNightModeOffsetSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ConstraintLayout) objArr[2], (TextViewPlus) objArr[5], (ConstraintLayout) objArr[1], (TextViewPlus) objArr[4], (LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding) objArr[3]);
        this.f27716k = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27715i = linearLayout;
        linearLayout.setTag(null);
        this.f27706a.setTag(null);
        this.f27708c.setTag(null);
        setContainedBinding(this.f27710e);
        setRootTag(view);
        invalidateAll();
    }
}
