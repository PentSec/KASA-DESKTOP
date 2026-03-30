package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.Utils.extension.b;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityIotDefaultStatesKasaStyleBindingImpl extends ActivityIotDefaultStatesKasaStyleBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27179o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27180p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27182g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27183i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f27184k;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(7);
        f27179o = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"layout_re_power_setting_kasa_style"}, new int[]{6}, new int[]{R.layout.layout_re_power_setting_kasa_style});
        includedLayouts.setIncludes(3, new String[]{"layout_default_states_setting_kasa_style"}, new int[]{5}, new int[]{R.layout.layout_default_states_setting_kasa_style});
        f27180p = null;
    }

    public ActivityIotDefaultStatesKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f27179o, f27180p));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27184k |= 4;
        }
        return true;
    }

    private boolean f(LayoutDefaultStatesSettingKasaStyleBinding layoutDefaultStatesSettingKasaStyleBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27184k |= 2;
        }
        return true;
    }

    private boolean h(LayoutRePowerSettingKasaStyleBinding layoutRePowerSettingKasaStyleBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27184k |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityIotDefaultStatesKasaStyleBinding
    public void d(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.f27178e = observableBoolean;
        synchronized (this) {
            this.f27184k |= 4;
        }
        notifyPropertyChanged(105);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27184k;
            this.f27184k = 0L;
        }
        ObservableBoolean observableBoolean = this.f27178e;
        long j12 = j11 & 12;
        boolean z11 = (j12 == 0 || observableBoolean == null) ? false : observableBoolean.get();
        if (j12 != 0) {
            b.k(this.f27174a, z11);
            b.k(this.f27175b.getRoot(), z11);
            b.k(this.f27177d, z11);
        }
        ViewDataBinding.executeBindingsOn(this.f27175b);
        ViewDataBinding.executeBindingsOn(this.f27176c);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f27184k != 0) {
                return true;
            }
            return this.f27175b.hasPendingBindings() || this.f27176c.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27184k = 8L;
        }
        this.f27175b.invalidateAll();
        this.f27176c.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((LayoutRePowerSettingKasaStyleBinding) obj, i12);
        }
        if (i11 == 1) {
            return f((LayoutDefaultStatesSettingKasaStyleBinding) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f27175b.setLifecycleOwner(lifecycleOwner);
        this.f27176c.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (105 != i11) {
            return false;
        }
        d((ObservableBoolean) obj);
        return true;
    }

    private ActivityIotDefaultStatesKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (BulbBrightnessView2) objArr[4], (LayoutDefaultStatesSettingKasaStyleBinding) objArr[5], (LayoutRePowerSettingKasaStyleBinding) objArr[6], (TextView) objArr[2]);
        this.f27184k = -1L;
        this.f27174a.setTag(null);
        setContainedBinding(this.f27175b);
        setContainedBinding(this.f27176c);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27181f = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[1];
        this.f27182g = linearLayout2;
        linearLayout2.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArr[3];
        this.f27183i = linearLayout3;
        linearLayout3.setTag(null);
        this.f27177d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
