package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.Utils.extension.b;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentDimmerDefaultStatesBindingImpl extends FragmentDimmerDefaultStatesBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32672o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32673p;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f32674g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32675i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f32676k;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(7);
        f32672o = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"layout_re_power_setting_kasa_style"}, new int[]{5}, new int[]{R.layout.layout_re_power_setting_kasa_style});
        includedLayouts.setIncludes(3, new String[]{"layout_default_states_setting_kasa_style"}, new int[]{4}, new int[]{R.layout.layout_default_states_setting_kasa_style});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32673p = sparseIntArray;
        sparseIntArray.put(R.id.brightness_setting_view, 6);
    }

    public FragmentDimmerDefaultStatesBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f32672o, f32673p));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32676k |= 2;
        }
        return true;
    }

    private boolean f(LayoutDefaultStatesSettingKasaStyleBinding layoutDefaultStatesSettingKasaStyleBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32676k |= 1;
        }
        return true;
    }

    private boolean h(LayoutRePowerSettingKasaStyleBinding layoutRePowerSettingKasaStyleBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32676k |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentDimmerDefaultStatesBinding
    public void d(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f32671f = observableBoolean;
        synchronized (this) {
            this.f32676k |= 2;
        }
        notifyPropertyChanged(105);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32676k;
            this.f32676k = 0L;
        }
        ObservableBoolean observableBoolean = this.f32671f;
        long j12 = j11 & 10;
        boolean z11 = (j12 == 0 || observableBoolean == null) ? false : observableBoolean.get();
        if (j12 != 0) {
            b.k(this.f32667b.getRoot(), z11);
            b.k(this.f32670e, z11);
        }
        ViewDataBinding.executeBindingsOn(this.f32667b);
        ViewDataBinding.executeBindingsOn(this.f32668c);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f32676k != 0) {
                return true;
            }
            return this.f32667b.hasPendingBindings() || this.f32668c.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32676k = 8L;
        }
        this.f32667b.invalidateAll();
        this.f32668c.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LayoutDefaultStatesSettingKasaStyleBinding) obj, i12);
        }
        if (i11 == 1) {
            return e((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return h((LayoutRePowerSettingKasaStyleBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f32667b.setLifecycleOwner(lifecycleOwner);
        this.f32668c.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (105 != i11) {
            return false;
        }
        d((ObservableBoolean) obj);
        return true;
    }

    private FragmentDimmerDefaultStatesBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (BulbBrightnessView2) objArr[6], (LayoutDefaultStatesSettingKasaStyleBinding) objArr[4], (LayoutRePowerSettingKasaStyleBinding) objArr[5], (LinearLayout) objArr[1], (TextView) objArr[2]);
        this.f32676k = -1L;
        setContainedBinding(this.f32667b);
        setContainedBinding(this.f32668c);
        this.f32669d.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f32674g = nestedScrollView;
        nestedScrollView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[3];
        this.f32675i = linearLayout;
        linearLayout.setTag(null);
        this.f32670e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
