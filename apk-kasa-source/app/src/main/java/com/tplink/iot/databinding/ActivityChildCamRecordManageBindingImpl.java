package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityChildCamRecordManageBindingImpl extends ActivityChildCamRecordManageBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26208q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26209r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f26210k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26211o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f26212p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26209r = sparseIntArray;
        sparseIntArray.put(R.id.tv_used_space, 5);
        sparseIntArray.put(R.id.record_plan_setting, 6);
        sparseIntArray.put(R.id.record_switch, 7);
    }

    public ActivityChildCamRecordManageBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f26208q, f26209r));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26212p |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityChildCamRecordManageBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26207i = onClickListener;
        synchronized (this) {
            this.f26212p |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityChildCamRecordManageBinding
    public void e(@Nullable StoreManageViewModel storeManageViewModel) {
        this.f26206g = storeManageViewModel;
        synchronized (this) {
            this.f26212p |= 4;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f26212p;
            this.f26212p = 0L;
        }
        View.OnClickListener onClickListener = this.f26207i;
        StoreManageViewModel storeManageViewModel = this.f26206g;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        if (j13 != 0) {
            ObservableBoolean observableBoolean = storeManageViewModel != null ? storeManageViewModel.f60284a : null;
            updateRegistration(0, observableBoolean);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
        }
        if (j12 != 0) {
            this.f26200a.setOnClickListener(onClickListener);
            this.f26204e.setOnClickListener(onClickListener);
        }
        if (j13 != 0) {
            b.V(this.f26201b, Boolean.valueOf(zSafeUnbox));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26212p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26212p = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((StoreManageViewModel) obj);
        }
        return true;
    }

    private ActivityChildCamRecordManageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ItemSettingLayout) objArr[2], (CameraLoadingView) objArr[3], (FrameLayout) objArr[6], (CheckBox) objArr[7], (TextView) objArr[4], (TextView) objArr[5]);
        this.f26212p = -1L;
        this.f26200a.setTag(null);
        this.f26201b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f26210k = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f26211o = linearLayout;
        linearLayout.setTag(null);
        this.f26204e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
