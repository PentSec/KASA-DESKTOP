package com.tplink.hellotp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentKasaBulbFadeOnOffBindingImpl extends FragmentKasaBulbFadeOnOffBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f10871r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f10872s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f10873p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f10874q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10872s = sparseIntArray;
        sparseIntArray.put(i.rl_light_on_gradually, 2);
        sparseIntArray.put(i.switch_light_on_gradually, 3);
        sparseIntArray.put(i.rl_light_on_duration, 4);
        sparseIntArray.put(i.view_duration, 5);
        sparseIntArray.put(i.tv_light_on_duration, 6);
        sparseIntArray.put(i.rl_light_off_gradually, 7);
        sparseIntArray.put(i.switch_light_off_gradually, 8);
        sparseIntArray.put(i.rl_light_off_duration, 9);
        sparseIntArray.put(i.tv_light_off_duration, 10);
    }

    public FragmentKasaBulbFadeOnOffBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f10871r, f10872s));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f10874q = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f10874q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10874q = 1L;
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

    private FragmentKasaBulbFadeOnOffBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[9], (RelativeLayout) objArr[7], (RelativeLayout) objArr[4], (RelativeLayout) objArr[2], (TPSwitchCompat) objArr[8], (TPSwitchCompat) objArr[3], (TitleBarView) objArr[1], (TextView) objArr[10], (TextView) objArr[6], (RelativeLayout) objArr[5]);
        this.f10874q = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f10873p = linearLayout;
        linearLayout.setTag(null);
        this.f10867g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
