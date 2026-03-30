package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaKe110BindDeviceListBindingImpl extends ActivityKasaKe110BindDeviceListBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27333o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27334p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final FrameLayout f27335i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f27336k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27334p = sparseIntArray;
        sparseIntArray.put(R.id.view_home_diaplay, 2);
        sparseIntArray.put(R.id.rl_switch, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.switch_button, 5);
        sparseIntArray.put(R.id.tv_display_hint, 6);
        sparseIntArray.put(R.id.recycler_view, 7);
    }

    public ActivityKasaKe110BindDeviceListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f27333o, f27334p));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27336k = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27336k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27336k = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private ActivityKasaKe110BindDeviceListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[7], (RelativeLayout) objArr[3], (TPSwitchCompat) objArr[5], (TitleBarView) objArr[1], (TextView) objArr[6], (TextView) objArr[4], (LinearLayout) objArr[2]);
        this.f27336k = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f27335i = frameLayout;
        frameLayout.setTag(null);
        this.f27329d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
