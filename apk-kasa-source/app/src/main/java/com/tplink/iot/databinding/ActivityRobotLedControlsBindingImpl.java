package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotLedControlsBindingImpl extends ActivityRobotLedControlsBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29217i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29218k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f29220g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29218k = sparseIntArray;
        sparseIntArray.put(R.id.switch_button_led, 3);
        sparseIntArray.put(R.id.switch_status_led, 4);
    }

    public ActivityRobotLedControlsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f29217i, f29218k));
    }

    @Override // com.tplink.iot.databinding.ActivityRobotLedControlsBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29216e = onClickListener;
        synchronized (this) {
            this.f29220g |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f29220g;
            this.f29220g = 0L;
        }
        View.OnClickListener onClickListener = this.f29216e;
        if ((j11 & 3) != 0) {
            this.f29212a.setOnClickListener(onClickListener);
            this.f29213b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29220g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29220g = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ActivityRobotLedControlsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[1], (FrameLayout) objArr[2], (SwitchCompat) objArr[3], (SwitchCompat) objArr[4]);
        this.f29220g = -1L;
        this.f29212a.setTag(null);
        this.f29213b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f29219f = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
