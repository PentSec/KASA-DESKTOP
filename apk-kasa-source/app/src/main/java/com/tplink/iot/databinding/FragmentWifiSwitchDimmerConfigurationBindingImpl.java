package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentWifiSwitchDimmerConfigurationBindingImpl extends FragmentWifiSwitchDimmerConfigurationBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36039q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36040r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36041o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f36042p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36040r = sparseIntArray;
        sparseIntArray.put(R.id.view_row_fade_on, 3);
        sparseIntArray.put(R.id.view_row_fade_off, 4);
        sparseIntArray.put(R.id.view_row_double_tap, 5);
        sparseIntArray.put(R.id.view_row_long_press, 6);
        sparseIntArray.put(R.id.view_row_gentle_on, 7);
        sparseIntArray.put(R.id.view_row_gentle_off, 8);
        sparseIntArray.put(R.id.double_tap_long_press_title, 9);
    }

    public FragmentWifiSwitchDimmerConfigurationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f36039q, f36040r));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f36042p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36042p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36042p = 1L;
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

    private FragmentWifiSwitchDimmerConfigurationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[9], (LinearLayout) objArr[2], (TitleBarView) objArr[1], (View) objArr[5], (View) objArr[4], (View) objArr[3], (View) objArr[8], (View) objArr[7], (View) objArr[6]);
        this.f36042p = -1L;
        this.f36031b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36041o = linearLayout;
        linearLayout.setTag(null);
        this.f36032c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
