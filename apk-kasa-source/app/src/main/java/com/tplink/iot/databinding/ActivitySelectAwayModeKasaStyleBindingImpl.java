package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySelectAwayModeKasaStyleBindingImpl extends ActivitySelectAwayModeKasaStyleBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29610f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29611g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f29613e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29611g = sparseIntArray;
        sparseIntArray.put(R.id.selected_time_option_display, 2);
        sparseIntArray.put(R.id.selected_time_display, 3);
    }

    public ActivitySelectAwayModeKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f29610f, f29611g));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f29613e = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29613e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29613e = 1L;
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

    private ActivitySelectAwayModeKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[3], (TextView) objArr[2], (TimePickerSlidingPanelTapoStyle) objArr[1]);
        this.f29613e = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f29612d = linearLayout;
        linearLayout.setTag(null);
        this.f29609c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
