package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.devices.ths.viewmodel.TemperatureUnitsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTemperatureUnitsBindingImpl extends ActivityTemperatureUnitsBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30167k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30168o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final TextView f30170g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f30171i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30168o = sparseIntArray;
        sparseIntArray.put(R.id.schedule_mode, 3);
        sparseIntArray.put(R.id.celsius_item, 4);
        sparseIntArray.put(R.id.fahrenheit_item, 5);
    }

    public ActivityTemperatureUnitsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f30167k, f30168o));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30171i |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityTemperatureUnitsBinding
    public void d(@Nullable TemperatureUnitsViewModel temperatureUnitsViewModel) {
        this.f30166e = temperatureUnitsViewModel;
        synchronized (this) {
            this.f30171i |= 2;
        }
        notifyPropertyChanged(BR.setting);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f30171i;
            this.f30171i = 0L;
        }
        TemperatureUnitsViewModel temperatureUnitsViewModel = this.f30166e;
        long j12 = j11 & 7;
        boolean z11 = false;
        if (j12 != 0) {
            ObservableBoolean showTips = temperatureUnitsViewModel != null ? temperatureUnitsViewModel.getShowTips() : null;
            updateRegistration(0, showTips);
            if (showTips != null) {
                z11 = showTips.get();
            }
        }
        if (j12 != 0) {
            b.f0(this.f30164c, z11);
            b.f0(this.f30170g, z11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30171i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30171i = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (181 != i11) {
            return false;
        }
        d((TemperatureUnitsViewModel) obj);
        return true;
    }

    private ActivityTemperatureUnitsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TPRadioButton) objArr[4], (TPRadioButton) objArr[5], (VariousImageViewLayout) objArr[2], (RadioGroup) objArr[3]);
        this.f30171i = -1L;
        this.f30164c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30169f = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.f30170g = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
