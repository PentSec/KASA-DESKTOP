package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.devices.sensor.viewmodel.SensorSetSensitivityViewModel;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;
import nr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySensorSetSensitivityBindingImpl extends ActivitySensorSetSensitivityBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29739k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29740o;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final TextView f29742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final TextView f29743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final TextView f29744g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f29745i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29740o = sparseIntArray;
        sparseIntArray.put(R.id.sensitivity_hints, 4);
        sparseIntArray.put(R.id.sensitivity_seekbar, 5);
    }

    public ActivitySensorSetSensitivityBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f29739k, f29740o));
    }

    private boolean e(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29745i |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivitySensorSetSensitivityBinding
    public void d(@Nullable SensorSetSensitivityViewModel sensorSetSensitivityViewModel) {
        this.f29738c = sensorSetSensitivityViewModel;
        synchronized (this) {
            this.f29745i |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f29745i;
            this.f29745i = 0L;
        }
        SensorSetSensitivityViewModel sensorSetSensitivityViewModel = this.f29738c;
        long j12 = j11 & 7;
        int i11 = 0;
        if (j12 != 0) {
            ObservableInt sensitivityProgress = sensorSetSensitivityViewModel != null ? sensorSetSensitivityViewModel.getSensitivityProgress() : null;
            updateRegistration(0, sensitivityProgress);
            if (sensitivityProgress != null) {
                i11 = sensitivityProgress.get();
            }
        }
        if (j12 != 0) {
            a.b(this.f29742e, Integer.valueOf(i11));
            a.b(this.f29743f, Integer.valueOf(i11));
            a.b(this.f29744g, Integer.valueOf(i11));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29745i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29745i = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((ObservableInt) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((SensorSetSensitivityViewModel) obj);
        return true;
    }

    private ActivitySensorSetSensitivityBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (FrameLayout) objArr[4], (SmoothSeekbar) objArr[5]);
        this.f29745i = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f29741d = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.f29742e = textView;
        textView.setTag("0");
        TextView textView2 = (TextView) objArr[2];
        this.f29743f = textView2;
        textView2.setTag("1");
        TextView textView3 = (TextView) objArr[3];
        this.f29744g = textView3;
        textView3.setTag(ExifInterface.GPS_MEASUREMENT_2D);
        setRootTag(view);
        invalidateAll();
    }
}
