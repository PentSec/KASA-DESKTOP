package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.AutoRebootSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAutoRebootBindingImpl extends ActivityAutoRebootBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25661o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25662p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25663i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f25664k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25662p = sparseIntArray;
        sparseIntArray.put(R.id.auto_reboot_switch, 2);
        sparseIntArray.put(R.id.layout_reboot_schedule, 3);
        sparseIntArray.put(R.id.item_reboot_time, 4);
        sparseIntArray.put(R.id.reboot_time, 5);
        sparseIntArray.put(R.id.time_picker_view, 6);
    }

    public ActivityAutoRebootBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f25661o, f25662p));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25664k |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityAutoRebootBinding
    public void d(@Nullable AutoRebootSettingViewModel autoRebootSettingViewModel) {
        this.f25660g = autoRebootSettingViewModel;
        synchronized (this) {
            this.f25664k |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f25664k;
            this.f25664k = 0L;
        }
        AutoRebootSettingViewModel autoRebootSettingViewModel = this.f25660g;
        long j12 = j11 & 7;
        if (j12 != 0) {
            ObservableBoolean observableBoolean = autoRebootSettingViewModel != null ? autoRebootSettingViewModel.f59834d : null;
            updateRegistration(0, observableBoolean);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
        }
        if (j12 != 0) {
            b.V(this.f25657d, Boolean.valueOf(zSafeUnbox));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25664k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25664k = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((AutoRebootSettingViewModel) obj);
        return true;
    }

    private ActivityAutoRebootBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (CheckBox) objArr[2], (RelativeLayout) objArr[4], (LinearLayout) objArr[3], (CameraLoadingView) objArr[1], (TextView) objArr[5], (NumberPickerView) objArr[6]);
        this.f25664k = -1L;
        this.f25657d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f25663i = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
