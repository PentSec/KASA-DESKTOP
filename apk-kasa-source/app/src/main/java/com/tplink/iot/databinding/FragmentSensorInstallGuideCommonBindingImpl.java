package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devices.sensor.viewmodel.SensorInstallGuideSelectWayViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSensorInstallGuideCommonBindingImpl extends FragmentSensorInstallGuideCommonBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34708k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34709o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f34710i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34709o = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 3);
        sparseIntArray.put(R.id.ll_bottom, 4);
    }

    public FragmentSensorInstallGuideCommonBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f34708k, f34709o));
    }

    @Override // com.tplink.iot.databinding.FragmentSensorInstallGuideCommonBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f34706f = onClickListener;
        synchronized (this) {
            this.f34710i |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentSensorInstallGuideCommonBinding
    public void e(@Nullable SensorInstallGuideSelectWayViewModel sensorInstallGuideSelectWayViewModel) {
        this.f34707g = sensorInstallGuideSelectWayViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34710i;
            this.f34710i = 0L;
        }
        View.OnClickListener onClickListener = this.f34706f;
        if ((j11 & 5) != 0) {
            this.f34701a.setOnClickListener(onClickListener);
            this.f34702b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34710i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34710i = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((SensorInstallGuideSelectWayViewModel) obj);
        }
        return true;
    }

    private FragmentSensorInstallGuideCommonBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (LinearLayout) objArr[4], (LinearLayout) objArr[3], (LinearLayout) objArr[0]);
        this.f34710i = -1L;
        this.f34701a.setTag(null);
        this.f34702b.setTag(null);
        this.f34705e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
