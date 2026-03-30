package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.InnerTimeOffsetPicker;
import com.tplink.libbaseui.base.widget.InnerTimePicker;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityLedOffsetTimeKasaUiBindingImpl extends ActivityLedOffsetTimeKasaUiBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27987g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27988i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f27990f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27988i = sparseIntArray;
        sparseIntArray.put(R.id.selected_time_option_display, 1);
        sparseIntArray.put(R.id.selected_time_display, 2);
        sparseIntArray.put(R.id.time_picker, 3);
        sparseIntArray.put(R.id.time_offset_picker, 4);
    }

    public ActivityLedOffsetTimeKasaUiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f27987g, f27988i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27990f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27990f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27990f = 1L;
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

    private ActivityLedOffsetTimeKasaUiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[2], (TextView) objArr[1], (InnerTimeOffsetPicker) objArr[4], (InnerTimePicker) objArr[3]);
        this.f27990f = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27989e = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
