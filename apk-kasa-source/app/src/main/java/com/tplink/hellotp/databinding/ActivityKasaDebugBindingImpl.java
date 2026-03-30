package com.tplink.hellotp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import u7.a;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityKasaDebugBindingImpl extends ActivityKasaDebugBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts I = null;

    @Nullable
    private static final SparseIntArray L;

    @NonNull
    private final LinearLayout B;
    private long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(i.tv_header_switch_cloud_env, 7);
        sparseIntArray.put(i.ll_tp_cloud_env, 8);
        sparseIntArray.put(i.tv_tp_cloud_env, 9);
        sparseIntArray.put(i.ll_iot_cloud_env, 10);
        sparseIntArray.put(i.tv_iot_cloud_env, 11);
        sparseIntArray.put(i.ll_tapo_care_env, 12);
        sparseIntArray.put(i.tv_tapo_care_env, 13);
        sparseIntArray.put(i.tv_header_save_log, 14);
        sparseIntArray.put(i.ll_log_path, 15);
        sparseIntArray.put(i.tv_log_path, 16);
        sparseIntArray.put(i.group_navigation, 17);
        sparseIntArray.put(i.tv_header_navigation, 18);
    }

    public ActivityKasaDebugBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, I, L));
    }

    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f10830z = onClickListener;
        synchronized (this) {
            this.H |= 2;
        }
        notifyPropertyChanged(a.f90662a);
        super.requestRebind();
    }

    public void e(@Nullable View.OnLongClickListener onLongClickListener) {
        this.A = onLongClickListener;
        synchronized (this) {
            this.H |= 1;
        }
        notifyPropertyChanged(a.f90663b);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.H;
            this.H = 0L;
        }
        View.OnLongClickListener onLongClickListener = this.A;
        View.OnClickListener onClickListener = this.f10830z;
        long j12 = 5 & j11;
        if ((j11 & 6) != 0) {
            this.f10812a.setOnClickListener(onClickListener);
            this.f10813b.setOnClickListener(onClickListener);
            this.f10814c.setOnClickListener(onClickListener);
            this.f10816e.setOnClickListener(onClickListener);
            this.f10817f.setOnClickListener(onClickListener);
        }
        if (j12 != 0) {
            this.f10815d.setOnLongClickListener(onLongClickListener);
        }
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
            this.H = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (a.f90663b == i11) {
            e((View.OnLongClickListener) obj);
        } else {
            if (a.f90662a != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityKasaDebugBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[4], (Button) objArr[5], (Button) objArr[6], (Button) objArr[3], (Button) objArr[1], (Button) objArr[2], (Group) objArr[17], (LinearLayout) objArr[10], (LinearLayout) objArr[15], (LinearLayout) objArr[12], (LinearLayout) objArr[8], (TextView) objArr[18], (TextView) objArr[14], (TextView) objArr[7], (TextView) objArr[11], (TextView) objArr[16], (TextView) objArr[13], (TextView) objArr[9]);
        this.H = -1L;
        this.f10812a.setTag(null);
        this.f10813b.setTag(null);
        this.f10814c.setTag(null);
        this.f10815d.setTag(null);
        this.f10816e.setTag(null);
        this.f10817f.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.B = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
