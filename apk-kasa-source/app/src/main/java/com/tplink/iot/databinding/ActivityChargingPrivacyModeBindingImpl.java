package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.ChargingPrivacyModeViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityChargingPrivacyModeBindingImpl extends ActivityChargingPrivacyModeBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26177y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26178z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f26179w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f26180x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26178z = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 5);
        sparseIntArray.put(R.id.switch_layout, 6);
        sparseIntArray.put(R.id.detection_switch_description, 7);
        sparseIntArray.put(R.id.divider1, 8);
        sparseIntArray.put(R.id.ll_charging_mode, 9);
        sparseIntArray.put(R.id.charging_mode_switch_layout, 10);
        sparseIntArray.put(R.id.charging_mode_description, 11);
        sparseIntArray.put(R.id.divider2, 12);
        sparseIntArray.put(R.id.loading_view, 13);
    }

    public ActivityChargingPrivacyModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f26177y, f26178z));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26180x |= 8;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26180x |= 2;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26180x |= 1;
        }
        return true;
    }

    private boolean j(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26180x |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityChargingPrivacyModeBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26175s = onClickListener;
        synchronized (this) {
            this.f26180x |= 16;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityChargingPrivacyModeBinding
    public void e(@Nullable ChargingPrivacyModeViewModel chargingPrivacyModeViewModel) {
        this.f26176v = chargingPrivacyModeViewModel;
        synchronized (this) {
            this.f26180x |= 32;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0084  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityChargingPrivacyModeBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26180x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26180x = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return j((ObservableField) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((ChargingPrivacyModeViewModel) obj);
        }
        return true;
    }

    private ActivityChargingPrivacyModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (TextView) objArr[11], (CheckBox) objArr[4], (LinearLayout) objArr[10], (CheckBox) objArr[3], (TextView) objArr[7], (View) objArr[8], (View) objArr[12], (LinearLayout) objArr[9], (LinearLayout) objArr[2], (CameraLoadingView) objArr[13], (Toolbar) objArr[5], (LinearLayout) objArr[6], (TextView) objArr[1]);
        this.f26180x = -1L;
        this.f26163b.setTag(null);
        this.f26165d.setTag(null);
        this.f26170k.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f26179w = constraintLayout;
        constraintLayout.setTag(null);
        this.f26174r.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
