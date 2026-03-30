package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.devices.trv.viewmodel.TRVTemperatureCorrectionViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvTemperatureCorrectionBindingImpl extends ActivityKasaTrvTemperatureCorrectionBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27931s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27932v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27933q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f27934r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27932v = sparseIntArray;
        sparseIntArray.put(R.id.cv_not_data, 5);
        sparseIntArray.put(R.id.error_icon, 6);
        sparseIntArray.put(R.id.error_icon_sleep, 7);
        sparseIntArray.put(R.id.rg_sensor, 8);
        sparseIntArray.put(R.id.text_note, 9);
    }

    public ActivityKasaTrvTemperatureCorrectionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f27931s, f27932v));
    }

    private boolean e(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27934r |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityKasaTrvTemperatureCorrectionBinding
    public void d(@Nullable TRVTemperatureCorrectionViewModel tRVTemperatureCorrectionViewModel) {
        this.f27930p = tRVTemperatureCorrectionViewModel;
        synchronized (this) {
            this.f27934r |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        float f11;
        boolean z11;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.f27934r;
            this.f27934r = 0L;
        }
        TRVTemperatureCorrectionViewModel tRVTemperatureCorrectionViewModel = this.f27930p;
        long j14 = j11 & 13;
        if (j14 != 0) {
            LiveData<Boolean> liveDataR = tRVTemperatureCorrectionViewModel != null ? tRVTemperatureCorrectionViewModel.R() : null;
            updateLiveDataRegistration(0, liveDataR);
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(liveDataR != null ? liveDataR.getValue() : null);
            if (j14 != 0) {
                if (zSafeUnbox) {
                    j12 = j11 | 32 | 128;
                    j13 = 512;
                } else {
                    j12 = j11 | 16 | 64;
                    j13 = 256;
                }
                j11 = j12 | j13;
            }
            i = zSafeUnbox ? 0 : 8;
            z11 = !zSafeUnbox;
            f11 = zSafeUnbox ? 0.5f : 1.0f;
        } else {
            f11 = 0.0f;
            z11 = false;
        }
        if ((j11 & 13) != 0) {
            this.f27921b.setVisibility(i);
            this.f27924e.setEnabled(z11);
            this.f27925f.setEnabled(z11);
            this.f27926g.setEnabled(z11);
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f27924e.setAlpha(f11);
                this.f27925f.setAlpha(f11);
                this.f27926g.setAlpha(f11);
            }
        }
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f27929o = onClickListener;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27934r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27934r = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            f((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            d((TRVTemperatureCorrectionViewModel) obj);
        }
        return true;
    }

    private ActivityKasaTrvTemperatureCorrectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (CardView) objArr[5], (CardView) objArr[1], (ImageView) objArr[6], (ImageView) objArr[7], (TPRadioButton) objArr[2], (ItemSettingLayout2) objArr[4], (TPRadioButton) objArr[3], (RadioGroup) objArr[8], (TextView) objArr[9]);
        this.f27934r = -1L;
        this.f27921b.setTag(null);
        this.f27924e.setTag(null);
        this.f27925f.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27933q = linearLayout;
        linearLayout.setTag(null);
        this.f27926g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
