package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutSensorDetailBottomExtBindingImpl extends LayoutSensorDetailBottomExtBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38069g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38070i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f38071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f38072f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38070i = sparseIntArray;
        sparseIntArray.put(R.id.arrow_smart_scene, 2);
    }

    public LayoutSensorDetailBottomExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f38069g, f38070i));
    }

    private boolean d(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38072f |= 1;
        }
        return true;
    }

    public void e(@Nullable SensorDetailViewModel sensorDetailViewModel) {
        this.f38068d = sensorDetailViewModel;
        synchronized (this) {
            this.f38072f |= 2;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        float f11;
        synchronized (this) {
            j11 = this.f38072f;
            this.f38072f = 0L;
        }
        SensorDetailViewModel sensorDetailViewModel = this.f38068d;
        View.OnClickListener onClickListener = this.f38067c;
        long j12 = j11 & 11;
        boolean zSafeUnbox = false;
        if (j12 != 0) {
            LiveData<Boolean> liveDataT1 = sensorDetailViewModel != null ? sensorDetailViewModel.t1() : null;
            updateLiveDataRegistration(0, liveDataT1);
            zSafeUnbox = ViewDataBinding.safeUnbox(liveDataT1 != null ? liveDataT1.getValue() : null);
            if (j12 != 0) {
                j11 |= zSafeUnbox ? 32L : 16L;
            }
            f11 = zSafeUnbox ? 1.0f : 0.5f;
        } else {
            f11 = 0.0f;
        }
        if ((12 & j11) != 0) {
            this.f38066b.setOnClickListener(onClickListener);
        }
        if ((j11 & 11) != 0) {
            this.f38066b.setEnabled(zSafeUnbox);
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f38066b.setAlpha(f11);
            }
        }
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f38067c = onClickListener;
        synchronized (this) {
            this.f38072f |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38072f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38072f = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            e((SensorDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            f((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutSensorDetailBottomExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[2], (RelativeLayout) objArr[1]);
        this.f38072f = -1L;
        this.f38066b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f38071e = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
