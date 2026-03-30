package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSwitchGentleOnOffSettingBindingImpl extends FragmentSwitchGentleOnOffSettingBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35622r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35623s;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f35624o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35625p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f35626q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35623s = sparseIntArray;
        sparseIntArray.put(R.id.three_seconds, 3);
        sparseIntArray.put(R.id.ten_seconds, 4);
        sparseIntArray.put(R.id.thirty_seconds, 5);
        sparseIntArray.put(R.id.one_minute, 6);
        sparseIntArray.put(R.id.five_minutes, 7);
        sparseIntArray.put(R.id.custom_settings, 8);
        sparseIntArray.put(R.id.gentle_off_picker, 9);
        sparseIntArray.put(R.id.gentle_on_off_description, 10);
    }

    public FragmentSwitchGentleOnOffSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f35622r, f35623s));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f35626q = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35626q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35626q = 1L;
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

    private FragmentSwitchGentleOnOffSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[8], (View) objArr[7], (View) objArr[9], (TextViewPlus) objArr[10], (View) objArr[6], (View) objArr[4], (View) objArr[5], (View) objArr[3], (TitleBarView) objArr[1]);
        this.f35626q = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f35624o = constraintLayout;
        constraintLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[2];
        this.f35625p = linearLayout;
        linearLayout.setTag(null);
        this.f35621k.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
