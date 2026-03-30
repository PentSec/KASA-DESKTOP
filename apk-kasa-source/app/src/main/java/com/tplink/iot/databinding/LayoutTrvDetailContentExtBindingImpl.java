package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel;
import com.tplink.iot.widget.LowBatteryView;
import com.tplink.iot.widget.trv.TemperatureSlider;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutTrvDetailContentExtBindingImpl extends LayoutTrvDetailContentExtBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38364r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38365s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final FrameLayout f38366p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f38367q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38365s = sparseIntArray;
        sparseIntArray.put(R.id.tv_trv_state, 2);
        sparseIntArray.put(R.id.tv_trv_state_sub_title, 3);
        sparseIntArray.put(R.id.temperature_slider, 4);
        sparseIntArray.put(R.id.iv_state_icon, 5);
        sparseIntArray.put(R.id.tv_temperature, 6);
        sparseIntArray.put(R.id.low_Battery_view, 7);
        sparseIntArray.put(R.id.toast_tip_bar, 8);
    }

    public LayoutTrvDetailContentExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f38364r, f38365s));
    }

    public void d(@Nullable TRVDetailViewModel tRVDetailViewModel) {
        this.f38363o = tRVDetailViewModel;
    }

    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f38362k = onClickListener;
        synchronized (this) {
            this.f38367q |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f38367q;
            this.f38367q = 0L;
        }
        View.OnClickListener onClickListener = this.f38362k;
        if ((j11 & 6) != 0) {
            this.f38354a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38367q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38367q = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            d((TRVDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutTrvDetailContentExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (ImageView) objArr[5], (LowBatteryView) objArr[7], (TemperatureSlider) objArr[4], (ToastTipBarView) objArr[8], (TextView) objArr[6], (TextView) objArr[2], (TextView) objArr[3]);
        this.f38367q = -1L;
        this.f38354a.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f38366p = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
