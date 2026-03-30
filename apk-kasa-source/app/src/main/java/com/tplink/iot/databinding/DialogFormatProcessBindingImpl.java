package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.setting.battery.CircularProgressView;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class DialogFormatProcessBindingImpl extends DialogFormatProcessBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30790g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30791i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f30792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f30793f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30791i = sparseIntArray;
        sparseIntArray.put(R.id.fl_progress_bar, 1);
        sparseIntArray.put(R.id.progress, 2);
        sparseIntArray.put(R.id.tv_progress, 3);
    }

    public DialogFormatProcessBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f30790g, f30791i));
    }

    @Override // com.tplink.iot.databinding.DialogFormatProcessBinding
    public void d(@Nullable StoreManageViewModel storeManageViewModel) {
        this.f30789d = storeManageViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f30793f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30793f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30793f = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (223 != i11) {
            return false;
        }
        d((StoreManageViewModel) obj);
        return true;
    }

    private DialogFormatProcessBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[1], (CircularProgressView) objArr[2], (TextView) objArr[3]);
        this.f30793f = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f30792e = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
