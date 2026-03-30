package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.privacymask.PrivacyMaskViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityPrivacyMaskBindingImpl extends ActivityPrivacyMaskBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28856w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28857x;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f28858r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final View f28859s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f28860v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28857x = sparseIntArray;
        sparseIntArray.put(R.id.textView9, 8);
        sparseIntArray.put(R.id.privacy_mask_zones_arrow_iv, 9);
    }

    public ActivityPrivacyMaskBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f28856w, f28857x));
    }

    private boolean f(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28860v |= 1;
        }
        return true;
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28860v |= 4;
        }
        return true;
    }

    private boolean i(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28860v |= 8;
        }
        return true;
    }

    private boolean j(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28860v |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityPrivacyMaskBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28854p = onClickListener;
        synchronized (this) {
            this.f28860v |= 32;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityPrivacyMaskBinding
    public void e(@Nullable PrivacyMaskViewModel privacyMaskViewModel) {
        this.f28852k = privacyMaskViewModel;
        synchronized (this) {
            this.f28860v |= 64;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityPrivacyMaskBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28860v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28860v = 128L;
        }
        requestRebind();
    }

    public void l(@Nullable LiveData<Boolean> liveData) {
        this.f28853o = liveData;
    }

    public void m(@Nullable String str) {
        this.f28855q = str;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return j((MutableLiveData) obj, i12);
        }
        if (i11 == 2) {
            return h((MutableLiveData) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return i((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (128 == i11) {
            l((LiveData) obj);
        } else if (131 == i11) {
            m((String) obj);
        } else if (23 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((PrivacyMaskViewModel) obj);
        }
        return true;
    }

    private ActivityPrivacyMaskBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (CameraLoadingView) objArr[7], (TextView) objArr[6], (FrameLayout) objArr[4], (ImageView) objArr[5], (CheckBox) objArr[1], (ImageView) objArr[9], (RelativeLayout) objArr[3], (TextView) objArr[8]);
        this.f28860v = -1L;
        this.f28844a.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f28858r = relativeLayout;
        relativeLayout.setTag(null);
        View view2 = (View) objArr[2];
        this.f28859s = view2;
        view2.setTag(null);
        this.f28845b.setTag(null);
        this.f28846c.setTag(null);
        this.f28847d.setTag(null);
        this.f28848e.setTag(null);
        this.f28850g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
