package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.devices.switches.viewmodel.SwitchSetDelayOffViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySwitchSetDelayOffKasaStyleBindingImpl extends ActivitySwitchSetDelayOffKasaStyleBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30003r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30004s;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30005k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final TextView f30006o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private InverseBindingListener f30007p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f30008q;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zB = b.b(ActivitySwitchSetDelayOffKasaStyleBindingImpl.this.f30001g);
            SwitchSetDelayOffViewModel switchSetDelayOffViewModel = ActivitySwitchSetDelayOffKasaStyleBindingImpl.this.f30002i;
            if (switchSetDelayOffViewModel != null) {
                ObservableBoolean isSwitchChecked = switchSetDelayOffViewModel.getIsSwitchChecked();
                if (isSwitchChecked != null) {
                    isSwitchChecked.set(zB);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30004s = sparseIntArray;
        sparseIntArray.put(R.id.rv_delay_time, 5);
        sparseIntArray.put(R.id.rg_trigger, 6);
        sparseIntArray.put(R.id.double_tap, 7);
        sparseIntArray.put(R.id.long_press, 8);
    }

    public ActivitySwitchSetDelayOffKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f30003r, f30004s));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30008q |= 2;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30008q |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivitySwitchSetDelayOffKasaStyleBinding
    public void d(@Nullable SwitchSetDelayOffViewModel switchSetDelayOffViewModel) {
        this.f30002i = switchSetDelayOffViewModel;
        synchronized (this) {
            this.f30008q |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        String string;
        boolean z11;
        boolean z12;
        synchronized (this) {
            j11 = this.f30008q;
            this.f30008q = 0L;
        }
        SwitchSetDelayOffViewModel switchSetDelayOffViewModel = this.f30002i;
        long j12 = j11 & 15;
        if (j12 != 0) {
            ObservableBoolean isSwitchChecked = switchSetDelayOffViewModel != null ? switchSetDelayOffViewModel.getIsSwitchChecked() : null;
            updateRegistration(0, isSwitchChecked);
            z12 = isSwitchChecked != null ? isSwitchChecked.get() : false;
            if (j12 != 0) {
                j11 = z12 ? j11 | 32 : j11 | 16;
            }
            long j13 = j11 & 14;
            if (j13 != 0) {
                ObservableBoolean isSupportDelayOffV2 = switchSetDelayOffViewModel != null ? switchSetDelayOffViewModel.getIsSupportDelayOffV2() : null;
                updateRegistration(1, isSupportDelayOffV2);
                boolean z13 = isSupportDelayOffV2 != null ? isSupportDelayOffV2.get() : false;
                if (j13 != 0) {
                    j11 = z13 ? j11 | 128 : j11 | 64;
                }
                string = this.f30006o.getResources().getString(z13 ? R.string.switch_delay_off_desc_v2 : R.string.switch_delay_off_desc);
                boolean z14 = z13;
                isSupportDelayOffV2 = isSupportDelayOffV2;
                z11 = z14;
            } else {
                string = null;
                z11 = false;
            }
        } else {
            string = null;
            z11 = false;
            z12 = false;
        }
        if ((j11 & 32) != 0) {
            if (switchSetDelayOffViewModel != null) {
                isSupportDelayOffV2 = switchSetDelayOffViewModel.getIsSupportDelayOffV2();
            }
            ObservableBoolean observableBoolean = isSupportDelayOffV2;
            updateRegistration(1, observableBoolean);
            if (observableBoolean != null) {
                z11 = observableBoolean.get();
            }
            if ((j11 & 14) != 0) {
                j11 |= z11 ? 128L : 64L;
            }
        }
        long j14 = 15 & j11;
        if (j14 == 0 || !z12) {
            z11 = false;
        }
        if (j14 != 0) {
            b.k(this.f29995a, z11);
        }
        if ((13 & j11) != 0) {
            vv.b.f0(this.f29997c, z12);
            b.j(this.f30001g, z12);
        }
        if ((j11 & 14) != 0) {
            TextViewBindingAdapter.setText(this.f30006o, string);
        }
        if ((j11 & 8) != 0) {
            b.c(this.f30001g, this.f30007p);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30008q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30008q = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((SwitchSetDelayOffViewModel) obj);
        return true;
    }

    private ActivitySwitchSetDelayOffKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (LinearLayout) objArr[4], (TPRadioButton) objArr[7], (LinearLayout) objArr[3], (TPRadioButton) objArr[8], (RadioGroup) objArr[6], (ItemSettingLayout2) objArr[5], (TPSwitchCompat) objArr[1]);
        this.f30007p = new a();
        this.f30008q = -1L;
        this.f29995a.setTag(null);
        this.f29997c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30005k = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f30006o = textView;
        textView.setTag(null);
        this.f30001g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
