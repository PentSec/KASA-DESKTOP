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
import com.tplink.iot.viewmodel.ipcamera.basic.RegionEditViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityPrivacyMaskZonesBindingImpl extends ActivityPrivacyMaskZonesBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Q = null;

    @Nullable
    private static final SparseIntArray W;
    private long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 9);
        sparseIntArray.put(R.id.title, 10);
        sparseIntArray.put(R.id.setting_area_title_tv, 11);
        sparseIntArray.put(R.id.setting_area_container, 12);
        sparseIntArray.put(R.id.setting_cover_iv, 13);
        sparseIntArray.put(R.id.action_region, 14);
    }

    public ActivityPrivacyMaskZonesBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, Q, W));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 4;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 1;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 2;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 8;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityPrivacyMaskZonesBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.M = onClickListener;
        synchronized (this) {
            this.P |= 16;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityPrivacyMaskZonesBinding
    public void e(@Nullable RegionEditViewModel regionEditViewModel) {
        this.L = regionEditViewModel;
        synchronized (this) {
            this.P |= 32;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0045 A[PHI: r2
  0x0045: PHI (r2v4 long) = (r2v0 long), (r2v13 long) binds: [B:9:0x0022, B:22:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e A[PHI: r2
  0x006e: PHI (r2v6 long) = (r2v5 long), (r2v11 long) binds: [B:26:0x004a, B:39:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityPrivacyMaskZonesBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.P != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.P = 64L;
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
        if (i11 == 2) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return j((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((RegionEditViewModel) obj);
        }
        return true;
    }

    private ActivityPrivacyMaskZonesBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (View) objArr[14], (View) objArr[6], null, (FrameLayout) objArr[5], null, (FrameLayout) objArr[4], null, (View) objArr[3], null, null, (FrameLayout) objArr[2], null, null, null, (CameraLoadingView) objArr[8], (ImageView) objArr[1], (View) objArr[0], (FrameLayout) objArr[12], (TextView) objArr[11], (ImageView) objArr[13], (TextView) objArr[7], (TextView) objArr[10], (Toolbar) objArr[9]);
        this.P = -1L;
        this.f28862b.setTag(null);
        this.f28864d.setTag(null);
        this.f28866f.setTag(null);
        this.f28868i.setTag(null);
        this.f28871p.setTag(null);
        this.f28875v.setTag(null);
        this.f28876w.setTag(null);
        this.f28877x.setTag(null);
        this.B.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
