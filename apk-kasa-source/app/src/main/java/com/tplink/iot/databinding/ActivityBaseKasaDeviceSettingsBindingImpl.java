package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBaseKasaDeviceSettingsBindingImpl extends ActivityBaseKasaDeviceSettingsBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25838z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25839x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f25840y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.item_name, 8);
        sparseIntArray.put(R.id.item_location, 9);
        sparseIntArray.put(R.id.item_icon_hint, 10);
        sparseIntArray.put(R.id.right_arrow, 11);
        sparseIntArray.put(R.id.fl_feature_ext, 12);
        sparseIntArray.put(R.id.fl_other_ext, 13);
        sparseIntArray.put(R.id.toast_tip_bar, 14);
    }

    public ActivityBaseKasaDeviceSettingsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, f25838z, A));
    }

    private boolean f(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25840y |= 1;
        }
        return true;
    }

    private boolean h(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25840y |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBaseKasaDeviceSettingsBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f25836v = onClickListener;
        synchronized (this) {
            this.f25840y |= 8;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityBaseKasaDeviceSettingsBinding
    public void e(@Nullable IoTSettingsBaseViewModel ioTSettingsBaseViewModel) {
        this.f25837w = ioTSettingsBaseViewModel;
        synchronized (this) {
            this.f25840y |= 4;
        }
        notifyPropertyChanged(BR.setting);
        super.requestRebind();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        int iSafeUnbox;
        synchronized (this) {
            j11 = this.f25840y;
            this.f25840y = 0L;
        }
        IoTSettingsBaseViewModel ioTSettingsBaseViewModel = this.f25837w;
        View.OnClickListener onClickListener = this.f25836v;
        int i11 = 0;
        boolean zSafeUnbox = false;
        float f11 = 0.0f;
        if ((23 & j11) != 0) {
            if ((j11 & 21) != 0) {
                LiveData<Integer> liveDataK = ioTSettingsBaseViewModel != null ? ioTSettingsBaseViewModel.K() : null;
                updateLiveDataRegistration(0, liveDataK);
                iSafeUnbox = ViewDataBinding.safeUnbox(liveDataK != null ? liveDataK.getValue() : null);
            } else {
                iSafeUnbox = 0;
            }
            long j12 = j11 & 22;
            if (j12 != 0) {
                LiveData<Boolean> liveDataH0 = ioTSettingsBaseViewModel != null ? ioTSettingsBaseViewModel.h0() : null;
                updateLiveDataRegistration(1, liveDataH0);
                boolean zSafeUnbox2 = ViewDataBinding.safeUnbox(liveDataH0 != null ? liveDataH0.getValue() : null);
                if (j12 != 0) {
                    j11 |= zSafeUnbox2 ? 64L : 32L;
                }
                boolean z12 = !zSafeUnbox2;
                f11 = zSafeUnbox2 ? 0.5f : 1.0f;
                zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(z12));
            }
            z11 = zSafeUnbox;
            i11 = iSafeUnbox;
        } else {
            z11 = false;
        }
        if ((24 & j11) != 0) {
            this.f25822a.setOnClickListener(onClickListener);
            this.f25825d.setOnClickListener(onClickListener);
            this.f25826e.setOnClickListener(onClickListener);
            this.f25828g.setOnClickListener(onClickListener);
            this.f25829i.setOnClickListener(onClickListener);
            this.f25830k.setOnClickListener(onClickListener);
            this.f25831o.setOnClickListener(onClickListener);
        }
        if ((j11 & 22) != 0) {
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f25825d.setAlpha(f11);
                this.f25829i.setAlpha(f11);
                this.f25830k.setAlpha(f11);
            }
            this.f25825d.setEnabled(z11);
            this.f25829i.setEnabled(z11);
            this.f25830k.setEnabled(z11);
        }
        if ((j11 & 21) != 0) {
            this.f25833q.setImageResource(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25840y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25840y = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (181 == i11) {
            e((IoTSettingsBaseViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityBaseKasaDeviceSettingsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (TextViewPlus) objArr[7], (FrameLayout) objArr[12], (FrameLayout) objArr[13], (ConstraintLayout) objArr[2], (ItemSettingLayout2) objArr[6], (TextViewPlus) objArr[10], (ItemSettingLayout2) objArr[5], (View) objArr[9], (View) objArr[8], (ItemSettingLayout2) objArr[4], (LinearLayout) objArr[1], (ImageView) objArr[3], (ImageView) objArr[11], (ToastTipBarView) objArr[14]);
        this.f25840y = -1L;
        this.f25822a.setTag(null);
        this.f25825d.setTag(null);
        this.f25826e.setTag(null);
        this.f25828g.setTag(null);
        this.f25831o.setTag(null);
        this.f25832p.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f25839x = linearLayout;
        linearLayout.setTag(null);
        this.f25833q.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
