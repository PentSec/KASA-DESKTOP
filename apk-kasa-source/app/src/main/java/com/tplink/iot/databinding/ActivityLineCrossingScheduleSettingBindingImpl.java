package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.iot.view.ipcamera.setting.RecordCustomSettingView;
import com.tplink.iot.viewmodel.ipcamera.setting.LineCrossingScheduleViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityLineCrossingScheduleSettingBindingImpl extends ActivityLineCrossingScheduleSettingBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28180z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f28181x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f28182y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.toolbar_layout, 8);
        sparseIntArray.put(R.id.toolbar, 9);
        sparseIntArray.put(R.id.record_plan_custom_setting_view, 10);
        sparseIntArray.put(R.id.record_plan_custom_type_layout, 11);
        sparseIntArray.put(R.id.record_custom_type_timing_tv, 12);
        sparseIntArray.put(R.id.record_custom_type_none_tv, 13);
    }

    public ActivityLineCrossingScheduleSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f28180z, A));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28182y |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28182y |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityLineCrossingScheduleSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28178v = onClickListener;
        synchronized (this) {
            this.f28182y |= 8;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityLineCrossingScheduleSettingBinding
    public void e(@Nullable LineCrossingScheduleViewModel lineCrossingScheduleViewModel) {
        this.f28177s = lineCrossingScheduleViewModel;
        synchronized (this) {
            this.f28182y |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityLineCrossingScheduleSettingBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28182y != 0;
        }
    }

    public void i(@Nullable RadioGroup.OnCheckedChangeListener onCheckedChangeListener) {
        this.f28179w = onCheckedChangeListener;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28182y = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (18 == i11) {
            i((RadioGroup.OnCheckedChangeListener) obj);
        } else if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((LineCrossingScheduleViewModel) obj);
        }
        return true;
    }

    private ActivityLineCrossingScheduleSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (TextView) objArr[2], (CameraLoadingView) objArr[7], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[13], (TextView) objArr[12], (RecordCustomSettingView) objArr[10], (LinearLayout) objArr[3], (LinearLayout) objArr[4], (LinearLayout) objArr[11], (AppCompatImageView) objArr[1], (Toolbar) objArr[9], (AppBarLayout) objArr[8]);
        this.f28182y = -1L;
        this.f28164a.setTag(null);
        this.f28165b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f28181x = constraintLayout;
        constraintLayout.setTag(null);
        this.f28166c.setTag(null);
        this.f28167d.setTag(null);
        this.f28171i.setTag(null);
        this.f28172k.setTag(null);
        this.f28174p.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
