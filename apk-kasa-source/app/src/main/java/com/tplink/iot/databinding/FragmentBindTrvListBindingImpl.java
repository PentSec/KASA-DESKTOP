package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentBindTrvListBindingImpl extends FragmentBindTrvListBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31444s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31445v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final FrameLayout f31446q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f31447r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31445v = sparseIntArray;
        sparseIntArray.put(R.id.view_home_diaplay, 2);
        sparseIntArray.put(R.id.rl_switch, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.switch_button, 5);
        sparseIntArray.put(R.id.tv_display_hint, 6);
        sparseIntArray.put(R.id.recycler_view, 7);
        sparseIntArray.put(R.id.view_toast, 8);
        sparseIntArray.put(R.id.iv_toast_icon, 9);
        sparseIntArray.put(R.id.tv_toast_des, 10);
        sparseIntArray.put(R.id.iv_toast_close, 11);
    }

    public FragmentBindTrvListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f31444s, f31445v));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f31447r = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31447r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31447r = 1L;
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

    private FragmentBindTrvListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[11], (ImageView) objArr[9], (RecyclerView) objArr[7], (RelativeLayout) objArr[3], (TPSwitchCompat) objArr[5], (TitleBarView) objArr[1], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[10], (LinearLayout) objArr[2], (ConstraintLayout) objArr[8]);
        this.f31447r = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f31446q = frameLayout;
        frameLayout.setTag(null);
        this.f31438f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
