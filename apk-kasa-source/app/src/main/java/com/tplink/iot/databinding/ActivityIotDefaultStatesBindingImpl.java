package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.Utils.extension.b;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityIotDefaultStatesBindingImpl extends ActivityIotDefaultStatesBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27169i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27170k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f27173g;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(5);
        f27169i = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"layout_default_states_setting", "layout_re_power_setting"}, new int[]{3, 4}, new int[]{R.layout.layout_default_states_setting, R.layout.layout_re_power_setting});
        f27170k = null;
    }

    public ActivityIotDefaultStatesBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f27169i, f27170k));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27173g |= 4;
        }
        return true;
    }

    private boolean f(LayoutDefaultStatesSettingBinding layoutDefaultStatesSettingBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27173g |= 2;
        }
        return true;
    }

    private boolean h(LayoutRePowerSettingBinding layoutRePowerSettingBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27173g |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityIotDefaultStatesBinding
    public void d(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.f27168d = observableBoolean;
        synchronized (this) {
            this.f27173g |= 4;
        }
        notifyPropertyChanged(105);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27173g;
            this.f27173g = 0L;
        }
        ObservableBoolean observableBoolean = this.f27168d;
        long j12 = j11 & 12;
        boolean z11 = (j12 == 0 || observableBoolean == null) ? false : observableBoolean.get();
        if (j12 != 0) {
            b.k(this.f27165a, z11);
            b.k(this.f27166b.getRoot(), z11);
        }
        ViewDataBinding.executeBindingsOn(this.f27166b);
        ViewDataBinding.executeBindingsOn(this.f27167c);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f27173g != 0) {
                return true;
            }
            return this.f27166b.hasPendingBindings() || this.f27167c.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27173g = 8L;
        }
        this.f27166b.invalidateAll();
        this.f27167c.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((LayoutRePowerSettingBinding) obj, i12);
        }
        if (i11 == 1) {
            return f((LayoutDefaultStatesSettingBinding) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f27166b.setLifecycleOwner(lifecycleOwner);
        this.f27167c.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (105 != i11) {
            return false;
        }
        d((ObservableBoolean) obj);
        return true;
    }

    private ActivityIotDefaultStatesBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (BulbBrightnessView) objArr[2], (LayoutDefaultStatesSettingBinding) objArr[3], (LayoutRePowerSettingBinding) objArr[4]);
        this.f27173g = -1L;
        this.f27165a.setTag(null);
        setContainedBinding(this.f27166b);
        setContainedBinding(this.f27167c);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27171e = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[1];
        this.f27172f = linearLayout2;
        linearLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
