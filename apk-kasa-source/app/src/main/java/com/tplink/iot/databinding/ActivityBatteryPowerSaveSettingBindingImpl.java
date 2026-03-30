package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.battery.BatterySettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBatteryPowerSaveSettingBindingImpl extends ActivityBatteryPowerSaveSettingBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25960x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25961y;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f25962r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25963s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final TextView f25964v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f25965w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25961y = sparseIntArray;
        sparseIntArray.put(R.id.bat_cam_power_save_always_on_check, 7);
        sparseIntArray.put(R.id.bat_cam_power_save_auto_check, 8);
        sparseIntArray.put(R.id.bat_cam_power_save_always_off_check, 9);
        sparseIntArray.put(R.id.tv_bat_cam_power_save_always_on, 10);
        sparseIntArray.put(R.id.tv_bat_cam_power_save_auto, 11);
        sparseIntArray.put(R.id.tv_bat_cam_power_save_always_off, 12);
    }

    public ActivityBatteryPowerSaveSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f25960x, f25961y));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25965w |= 2;
        }
        return true;
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25965w |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBatteryPowerSaveSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f25959q = onClickListener;
        synchronized (this) {
            this.f25965w |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityBatteryPowerSaveSettingBinding
    public void e(@Nullable BatterySettingsViewModel batterySettingsViewModel) {
        this.f25958p = batterySettingsViewModel;
        synchronized (this) {
            this.f25965w |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f25965w     // Catch: java.lang.Throwable -> L80
            r4 = 0
            r1.f25965w = r4     // Catch: java.lang.Throwable -> L80
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L80
            android.view.View$OnClickListener r0 = r1.f25959q
            com.tplink.iot.viewmodel.ipcamera.setting.battery.BatterySettingsViewModel r6 = r1.f25958p
            r7 = 20
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 27
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 25
            r11 = 26
            r13 = 0
            r14 = 0
            if (r8 == 0) goto L56
            long r15 = r2 & r9
            int r8 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r8 == 0) goto L38
            if (r6 == 0) goto L2b
            androidx.databinding.ObservableField<java.lang.String> r8 = r6.f60733e
            goto L2c
        L2b:
            r8 = r13
        L2c:
            r1.updateRegistration(r14, r8)
            if (r8 == 0) goto L38
            java.lang.Object r8 = r8.get()
            java.lang.String r8 = (java.lang.String) r8
            goto L39
        L38:
            r8 = r13
        L39:
            long r15 = r2 & r11
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L55
            if (r6 == 0) goto L43
            androidx.databinding.ObservableBoolean r13 = r6.f60732d
        L43:
            r6 = 1
            r1.updateRegistration(r6, r13)
            if (r13 == 0) goto L4d
            boolean r14 = r13.get()
        L4d:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r14)
            boolean r14 = androidx.databinding.ViewDataBinding.safeUnbox(r6)
        L55:
            r13 = r8
        L56:
            long r11 = r11 & r2
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 == 0) goto L64
            com.tplink.libbaseui.base.widget.CameraLoadingView r6 = r1.f25951d
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r14)
            vv.b.V(r6, r8)
        L64:
            long r2 = r2 & r9
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L6e
            android.widget.TextView r2 = r1.f25964v
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r2, r13)
        L6e:
            if (r7 == 0) goto L7f
            android.widget.RelativeLayout r2 = r1.f25952e
            r2.setOnClickListener(r0)
            android.widget.RelativeLayout r2 = r1.f25953f
            r2.setOnClickListener(r0)
            android.widget.RelativeLayout r2 = r1.f25954g
            r2.setOnClickListener(r0)
        L7f:
            return
        L80:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L80
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityBatteryPowerSaveSettingBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25965w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25965w = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableField) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((BatterySettingsViewModel) obj);
        }
        return true;
    }

    private ActivityBatteryPowerSaveSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ImageView) objArr[9], (ImageView) objArr[7], (ImageView) objArr[8], (CameraLoadingView) objArr[6], (RelativeLayout) objArr[5], (RelativeLayout) objArr[3], (RelativeLayout) objArr[4], (TextView) objArr[12], (TextView) objArr[10], (TextView) objArr[11]);
        this.f25965w = -1L;
        this.f25951d.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f25962r = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f25963s = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f25964v = textView;
        textView.setTag(null);
        this.f25952e.setTag(null);
        this.f25953f.setTag(null);
        this.f25954g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
