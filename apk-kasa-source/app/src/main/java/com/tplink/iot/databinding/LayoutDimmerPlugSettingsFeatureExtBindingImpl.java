package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutDimmerPlugSettingsFeatureExtBindingImpl extends LayoutDimmerPlugSettingsFeatureExtBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37120q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37121r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37122o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f37123p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37121r = sparseIntArray;
        sparseIntArray.put(R.id.divider, 7);
    }

    public LayoutDimmerPlugSettingsFeatureExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f37120q, f37121r));
    }

    private boolean d(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37123p |= 64;
        }
        return true;
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37123p |= 16;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37123p |= 8;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37123p |= 1;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37123p |= 2;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37123p |= 4;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37123p |= 32;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010c  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutDimmerPlugSettingsFeatureExtBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37123p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37123p = 512L;
        }
        requestRebind();
    }

    public void m(@Nullable View.OnClickListener onClickListener) {
        this.f37118i = onClickListener;
        synchronized (this) {
            this.f37123p |= 256;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    public void o(@Nullable DimmerPlugSettingsViewModel dimmerPlugSettingsViewModel) {
        this.f37119k = dimmerPlugSettingsViewModel;
        synchronized (this) {
            this.f37123p |= 128;
        }
        notifyPropertyChanged(BR.setting);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return h((ObservableBoolean) obj, i12);
            case 1:
                return i((ObservableBoolean) obj, i12);
            case 2:
                return j((ObservableBoolean) obj, i12);
            case 3:
                return f((ObservableBoolean) obj, i12);
            case 4:
                return e((ObservableBoolean) obj, i12);
            case 5:
                return l((ObservableBoolean) obj, i12);
            case 6:
                return d((LiveData) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (181 == i11) {
            o((DimmerPlugSettingsViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            m((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutDimmerPlugSettingsFeatureExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 7, (View) objArr[7], (ItemSettingLayout) objArr[1], (ItemSettingLayout) objArr[2], (ItemSettingLayout) objArr[4], (ItemSettingLayout) objArr[6], (ItemSettingLayout) objArr[5], (ItemSettingLayout) objArr[3]);
        this.f37123p = -1L;
        this.f37112b.setTag(null);
        this.f37113c.setTag(null);
        this.f37114d.setTag(null);
        this.f37115e.setTag(null);
        this.f37116f.setTag(null);
        this.f37117g.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37122o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
