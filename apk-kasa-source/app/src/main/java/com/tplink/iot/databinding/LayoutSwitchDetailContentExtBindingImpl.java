package com.tplink.iot.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusView;
import com.tplink.iot.devices.switches.viewmodel.SwitchDetailViewModel;
import com.tplink.iot.widget.DiffuseViewV2;
import com.tplink.iot.widget.LowBatteryView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutSwitchDetailContentExtBindingImpl extends LayoutSwitchDetailContentExtBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38170r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38171s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final FrameLayout f38172p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f38173q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38171s = sparseIntArray;
        sparseIntArray.put(R.id.diffuse_view, 5);
        sparseIntArray.put(R.id.ll_switch_bg, 6);
        sparseIntArray.put(R.id.firmware_error_status_view, 7);
        sparseIntArray.put(R.id.low_Battery_view, 8);
    }

    public LayoutSwitchDetailContentExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f38170r, f38171s));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38173q |= 1;
        }
        return true;
    }

    public void e(@Nullable SwitchDetailViewModel switchDetailViewModel) {
        this.f38168k = switchDetailViewModel;
        synchronized (this) {
            this.f38173q |= 2;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        String str;
        Resources resources;
        int i11;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.f38173q;
            this.f38173q = 0L;
        }
        SwitchDetailViewModel switchDetailViewModel = this.f38168k;
        View.OnClickListener onClickListener = this.f38169o;
        long j14 = j11 & 11;
        String string = null;
        if (j14 != 0) {
            ObservableBoolean isSwitchOn = switchDetailViewModel != null ? switchDetailViewModel.getIsSwitchOn() : null;
            updateRegistration(0, isSwitchOn);
            boolean z11 = isSwitchOn != null ? isSwitchOn.get() : false;
            if (j14 != 0) {
                if (z11) {
                    j12 = j11 | 32;
                    j13 = 128;
                } else {
                    j12 = j11 | 16;
                    j13 = 64;
                }
                j11 = j12 | j13;
            }
            String string2 = this.f38167i.getResources().getString(z11 ? R.string.tap_turn_off : R.string.tap_turn_on);
            if (z11) {
                resources = this.f38166g.getResources();
                i11 = R.string.common_on;
            } else {
                resources = this.f38166g.getResources();
                i11 = R.string.common_off;
            }
            string = resources.getString(i11);
            str = string2;
        } else {
            str = null;
        }
        if ((12 & j11) != 0) {
            this.f38162c.setOnClickListener(onClickListener);
            this.f38164e.setOnClickListener(onClickListener);
        }
        if ((j11 & 11) != 0) {
            TextViewBindingAdapter.setText(this.f38166g, string);
            TextViewBindingAdapter.setText(this.f38167i, str);
        }
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f38169o = onClickListener;
        synchronized (this) {
            this.f38173q |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38173q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38173q = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            e((SwitchDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            f((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutSwitchDetailContentExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (DiffuseViewV2) objArr[5], (FirmwareErrorStatusView) objArr[7], (ImageView) objArr[1], (LinearLayout) objArr[6], (LinearLayout) objArr[2], (LowBatteryView) objArr[8], (TextView) objArr[3], (TextView) objArr[4]);
        this.f38173q = -1L;
        this.f38162c.setTag(null);
        this.f38164e.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f38172p = frameLayout;
        frameLayout.setTag(null);
        this.f38166g.setTag(null);
        this.f38167i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
