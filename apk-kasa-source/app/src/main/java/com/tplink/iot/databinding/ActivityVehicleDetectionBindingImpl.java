package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.VehicleDetectionViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityVehicleDetectionBindingImpl extends ActivityVehicleDetectionBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts I = null;

    @Nullable
    private static final SparseIntArray L;

    @NonNull
    private final NestedScrollView B;
    private long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.vehicle_detection_toolbar, 2);
        sparseIntArray.put(R.id.vehicle_detection_title, 3);
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.vehicle_detection_area_content, 5);
        sparseIntArray.put(R.id.vehicle_detection_area_layout, 6);
        sparseIntArray.put(R.id.vehicle_detection_area_container, 7);
        sparseIntArray.put(R.id.vehicle_detection_area_image, 8);
        sparseIntArray.put(R.id.vehicle_detection_switch_layout, 9);
        sparseIntArray.put(R.id.vehicle_detection_switch_description, 10);
        sparseIntArray.put(R.id.divider1, 11);
        sparseIntArray.put(R.id.vehicle_detection_description, 12);
        sparseIntArray.put(R.id.vehicle_optional_layout, 13);
        sparseIntArray.put(R.id.vehicle_detection_option, 14);
        sparseIntArray.put(R.id.vehicle_seekbar, 15);
        sparseIntArray.put(R.id.divider2, 16);
        sparseIntArray.put(R.id.vehicle_detection_note, 17);
    }

    public ActivityVehicleDetectionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 18, I, L));
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityVehicleDetectionBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30464z = onClickListener;
        synchronized (this) {
            this.H |= 4;
        }
        notifyPropertyChanged(BR.viewListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityVehicleDetectionBinding
    public void e(@Nullable VehicleDetectionViewModel vehicleDetectionViewModel) {
        this.f30463y = vehicleDetectionViewModel;
        synchronized (this) {
            this.H |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.H;
            this.H = 0L;
        }
        View.OnClickListener onClickListener = this.f30464z;
        VehicleDetectionViewModel vehicleDetectionViewModel = this.f30463y;
        long j12 = 20 & j11;
        long j13 = j11 & 25;
        boolean zSafeUnbox = false;
        if (j13 != 0) {
            MutableLiveData<Boolean> mutableLiveData = vehicleDetectionViewModel != null ? vehicleDetectionViewModel.f60555g : null;
            updateLiveDataRegistration(0, mutableLiveData);
            zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
        }
        if (j13 != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f30456p, zSafeUnbox);
        }
        if (j12 != 0) {
            this.f30456p.setOnClickListener(onClickListener);
        }
    }

    public void h(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch) {
        this.A = onStopTrackingTouch;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.H != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.H = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (196 == i11) {
            h((SeekBarBindingAdapter.OnStopTrackingTouch) obj);
        } else if (220 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((VehicleDetectionViewModel) obj);
        }
        return true;
    }

    private ActivityVehicleDetectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (View) objArr[4], (View) objArr[11], (View) objArr[16], (FrameLayout) objArr[7], (ConstraintLayout) objArr[5], (ImageView) objArr[8], (LinearLayout) objArr[6], (TextView) objArr[12], (TextView) objArr[17], (TextView) objArr[14], (CheckBox) objArr[1], (TextView) objArr[10], (LinearLayout) objArr[9], (TextView) objArr[3], (Toolbar) objArr[2], (LinearLayout) objArr[13], (TPSeekbar) objArr[15]);
        this.H = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.B = nestedScrollView;
        nestedScrollView.setTag(null);
        this.f30456p.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
