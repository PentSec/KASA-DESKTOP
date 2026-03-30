package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.devices.sensor.viewmodel.SensorSettingViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutSensorSettingsFeatureExtKasaStyleBindingImpl extends LayoutSensorSettingsFeatureExtKasaStyleBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38114r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38115s = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f38116p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f38117q;

    public LayoutSensorSettingsFeatureExtKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f38114r, f38115s));
    }

    private boolean d(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38117q |= 32;
        }
        return true;
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38117q |= 2;
        }
        return true;
    }

    private boolean f(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38117q |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38117q |= 8;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38117q |= 4;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38117q |= 16;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ee  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutSensorSettingsFeatureExtKasaStyleBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38117q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38117q = 256L;
        }
        requestRebind();
    }

    public void l(@Nullable View.OnClickListener onClickListener) {
        this.f38112k = onClickListener;
        synchronized (this) {
            this.f38117q |= 128;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    public void m(@Nullable SensorSettingViewModel sensorSettingViewModel) {
        this.f38113o = sensorSettingViewModel;
        synchronized (this) {
            this.f38117q |= 64;
        }
        notifyPropertyChanged(BR.setting);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return e((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 3) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 4) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return d((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (181 == i11) {
            m((SensorSettingViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            l((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutSensorSettingsFeatureExtKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (ItemSettingLayout2) objArr[5], (ItemSettingLayout2) objArr[4], (ItemSettingLayout2) objArr[6], (ItemSettingLayout2) objArr[1], (ItemSettingLayout2) objArr[8], (ItemSettingLayout2) objArr[3], (ItemSettingLayout2) objArr[2], (ItemSettingLayout2) objArr[7]);
        this.f38117q = -1L;
        this.f38104a.setTag(null);
        this.f38105b.setTag(null);
        this.f38106c.setTag(null);
        this.f38107d.setTag(null);
        this.f38108e.setTag(null);
        this.f38109f.setTag(null);
        this.f38110g.setTag(null);
        this.f38111i.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f38116p = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
