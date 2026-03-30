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
import com.tplink.iot.view.ipcamera.setting.battery.CircularProgressView;
import com.tplink.iot.viewmodel.ipcamera.setting.battery.BatterySettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBatterySettingBindingImpl extends ActivityBatterySettingBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25977y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25978z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f25979q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25980r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25981s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final TextView f25982v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final TextView f25983w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f25984x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25978z = sparseIntArray;
        sparseIntArray.put(R.id.charging_icon, 7);
        sparseIntArray.put(R.id.battery_percent, 8);
        sparseIntArray.put(R.id.battery_status_progress_view, 9);
        sparseIntArray.put(R.id.tv_battery_status, 10);
        sparseIntArray.put(R.id.rl_switch_show_on_live_view, 11);
        sparseIntArray.put(R.id.switch_show_on_live_view, 12);
        sparseIntArray.put(R.id.bat_cam_battery_setting_power_save_title, 13);
    }

    public ActivityBatterySettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f25977y, f25978z));
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25984x |= 1;
        }
        return true;
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25984x |= 2;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25984x |= 4;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25984x |= 8;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBatterySettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f25976p = onClickListener;
        synchronized (this) {
            this.f25984x |= 16;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityBatterySettingBinding
    public void e(@Nullable BatterySettingsViewModel batterySettingsViewModel) {
        this.f25975o = batterySettingsViewModel;
        synchronized (this) {
            this.f25984x |= 32;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0091  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityBatterySettingBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25984x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25984x = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableField) obj, i12);
        }
        if (i11 == 1) {
            return h((ObservableField) obj, i12);
        }
        if (i11 == 2) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return j((ObservableBoolean) obj, i12);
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

    private ActivityBatterySettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (TextView) objArr[13], (TextView) objArr[8], (CircularProgressView) objArr[9], (ImageView) objArr[7], (CameraLoadingView) objArr[6], (RelativeLayout) objArr[5], (RelativeLayout) objArr[11], (TPSwitchCompat) objArr[12], (TextView) objArr[10]);
        this.f25984x = -1L;
        this.f25970e.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f25979q = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f25980r = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[2];
        this.f25981s = linearLayout2;
        linearLayout2.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.f25982v = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[4];
        this.f25983w = textView2;
        textView2.setTag(null);
        this.f25971f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
