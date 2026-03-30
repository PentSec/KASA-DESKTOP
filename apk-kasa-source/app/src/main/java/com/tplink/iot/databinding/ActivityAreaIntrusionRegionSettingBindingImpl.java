package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.AreaIntrusionViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAreaIntrusionRegionSettingBindingImpl extends ActivityAreaIntrusionRegionSettingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts P = null;

    @Nullable
    private static final SparseIntArray Q;
    private long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 8);
        sparseIntArray.put(R.id.title, 9);
        sparseIntArray.put(R.id.setting_area_title_tv, 10);
        sparseIntArray.put(R.id.setting_area_container, 11);
        sparseIntArray.put(R.id.setting_cover_iv, 12);
        sparseIntArray.put(R.id.action_region, 13);
    }

    public ActivityAreaIntrusionRegionSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, P, Q));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 4;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 1;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityAreaIntrusionRegionSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.L = onClickListener;
        synchronized (this) {
            this.M |= 8;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityAreaIntrusionRegionSettingBinding
    public void e(@Nullable AreaIntrusionViewModel areaIntrusionViewModel) {
        this.I = areaIntrusionViewModel;
        synchronized (this) {
            this.M |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0046 A[PHI: r2
  0x0046: PHI (r2v4 long) = (r2v0 long), (r2v12 long) binds: [B:9:0x0022, B:22:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070 A[PHI: r2
  0x0070: PHI (r2v6 long) = (r2v5 long), (r2v10 long) binds: [B:26:0x004b, B:39:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityAreaIntrusionRegionSettingBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.M != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.M = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((AreaIntrusionViewModel) obj);
        }
        return true;
    }

    private ActivityAreaIntrusionRegionSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (View) objArr[13], (View) objArr[6], null, (FrameLayout) objArr[5], null, (FrameLayout) objArr[4], null, (View) objArr[3], null, null, (FrameLayout) objArr[2], null, null, null, (ImageView) objArr[1], (View) objArr[0], (FrameLayout) objArr[11], (TextView) objArr[10], (ImageView) objArr[12], (TextView) objArr[7], (TextView) objArr[9], (Toolbar) objArr[8]);
        this.M = -1L;
        this.f25586b.setTag(null);
        this.f25588d.setTag(null);
        this.f25590f.setTag(null);
        this.f25592i.setTag(null);
        this.f25595p.setTag(null);
        this.f25599v.setTag(null);
        this.f25600w.setTag(null);
        this.A.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
