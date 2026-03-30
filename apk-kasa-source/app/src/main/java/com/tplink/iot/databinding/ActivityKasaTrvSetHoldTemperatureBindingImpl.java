package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvSetHoldTemperatureBindingImpl extends ActivityKasaTrvSetHoldTemperatureBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27802k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27803o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27804g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f27805i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27803o = sparseIntArray;
        sparseIntArray.put(R.id.rg_sensor, 2);
        sparseIntArray.put(R.id.next_schedule_sensor, 3);
        sparseIntArray.put(R.id.set_time_sensor, 4);
        sparseIntArray.put(R.id.picker_view, 5);
        sparseIntArray.put(R.id.manually_resume_sensor, 6);
    }

    public ActivityKasaTrvSetHoldTemperatureBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f27802k, f27803o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27805i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27805i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27805i = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private ActivityKasaTrvSetHoldTemperatureBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRadioButton) objArr[6], (TPRadioButton) objArr[3], (NumberPickerView) objArr[5], (RadioGroup) objArr[2], (TPRadioButton) objArr[4], (TitleBarView) objArr[1]);
        this.f27805i = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27804g = linearLayout;
        linearLayout.setTag(null);
        this.f27801f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
