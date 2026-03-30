package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.InnerTimePicker;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvSelectAntiBlockingScheduleBindingImpl extends ActivityKasaTrvSelectAntiBlockingScheduleBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27762v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27763w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27764r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f27765s;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(13);
        f27762v = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_toolbar_trv_left_arrow_center_title_right_save"}, new int[]{1}, new int[]{R.layout.layout_toolbar_trv_left_arrow_center_title_right_save});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27763w = sparseIntArray;
        sparseIntArray.put(R.id.tv_time_title, 2);
        sparseIntArray.put(R.id.tv_schedule_time, 3);
        sparseIntArray.put(R.id.time_picker, 4);
        sparseIntArray.put(R.id.rg_anti_block_day, 5);
        sparseIntArray.put(R.id.rb_sunday, 6);
        sparseIntArray.put(R.id.rb_monday, 7);
        sparseIntArray.put(R.id.rb_tuseday, 8);
        sparseIntArray.put(R.id.rb_wednesday, 9);
        sparseIntArray.put(R.id.rb_thursday, 10);
        sparseIntArray.put(R.id.rb_friday, 11);
        sparseIntArray.put(R.id.rb_saturday, 12);
    }

    public ActivityKasaTrvSelectAntiBlockingScheduleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f27762v, f27763w));
    }

    private boolean d(LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27765s |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27765s = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.f27759o);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f27765s != 0) {
                return true;
            }
            return this.f27759o.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27765s = 2L;
        }
        this.f27759o.invalidateAll();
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
        this.f27759o.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private ActivityKasaTrvSelectAntiBlockingScheduleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TPRadioButton) objArr[11], (TPRadioButton) objArr[7], (TPRadioButton) objArr[12], (TPRadioButton) objArr[6], (TPRadioButton) objArr[10], (TPRadioButton) objArr[8], (TPRadioButton) objArr[9], (RadioGroup) objArr[5], (InnerTimePicker) objArr[4], (LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding) objArr[1], (TextViewPlus) objArr[3], (TextViewPlus) objArr[2]);
        this.f27765s = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27764r = linearLayout;
        linearLayout.setTag(null);
        setContainedBinding(this.f27759o);
        setRootTag(view);
        invalidateAll();
    }
}
