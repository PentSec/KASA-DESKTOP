package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorBellRingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDoorBellRingBindingImpl extends ActivityDoorBellRingBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26557z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f26558x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f26559y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.doorbell_toolbar, 4);
        sparseIntArray.put(R.id.doorbell_title, 5);
        sparseIntArray.put(R.id.doorbell_switch_layout, 6);
        sparseIntArray.put(R.id.ring_switch_description, 7);
        sparseIntArray.put(R.id.divider1, 8);
        sparseIntArray.put(R.id.doorbell_ring_setting_description, 9);
        sparseIntArray.put(R.id.divider2, 10);
        sparseIntArray.put(R.id.hub_ring_setting_description, 11);
        sparseIntArray.put(R.id.tv_hub_ring_status, 12);
        sparseIntArray.put(R.id.divider3, 13);
        sparseIntArray.put(R.id.loading_view, 14);
    }

    public ActivityDoorBellRingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, f26557z, A));
    }

    @Override // com.tplink.iot.databinding.ActivityDoorBellRingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26555v = onClickListener;
        synchronized (this) {
            this.f26559y |= 1;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityDoorBellRingBinding
    public void e(@Nullable DoorBellRingViewModel doorBellRingViewModel) {
        this.f26556w = doorBellRingViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f26559y;
            this.f26559y = 0L;
        }
        View.OnClickListener onClickListener = this.f26555v;
        if ((j11 & 5) != 0) {
            this.f26544d.setOnClickListener(onClickListener);
            this.f26549k.setOnClickListener(onClickListener);
            this.f26552q.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26559y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26559y = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((DoorBellRingViewModel) obj);
        }
        return true;
    }

    private ActivityDoorBellRingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[8], (View) objArr[10], (View) objArr[13], (LinearLayout) objArr[2], (TextView) objArr[9], (LinearLayout) objArr[6], (TextView) objArr[5], (Toolbar) objArr[4], (LinearLayout) objArr[3], (TextView) objArr[11], (CameraLoadingView) objArr[14], (CheckBox) objArr[1], (TextView) objArr[7], (TextView) objArr[12]);
        this.f26559y = -1L;
        this.f26544d.setTag(null);
        this.f26549k.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f26558x = constraintLayout;
        constraintLayout.setTag(null);
        this.f26552q.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
