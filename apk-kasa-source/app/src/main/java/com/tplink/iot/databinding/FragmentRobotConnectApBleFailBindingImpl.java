package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotConnectApBleFailBindingImpl extends FragmentRobotConnectApBleFailBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34116v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34117w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34118r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f34119s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34117w = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 3);
        sparseIntArray.put(R.id.img_ble_state, 4);
        sparseIntArray.put(R.id.view_double_check, 5);
        sparseIntArray.put(R.id.failed_to_connect_one, 6);
        sparseIntArray.put(R.id.view_wpa_check, 7);
        sparseIntArray.put(R.id.tv_error_code, 8);
        sparseIntArray.put(R.id.tv_bottom_tip, 9);
    }

    public FragmentRobotConnectApBleFailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f34116v, f34117w));
    }

    public void d(@Nullable f fVar) {
        this.f34114p = fVar;
        synchronized (this) {
            this.f34119s |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34113o = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34119s;
            this.f34119s = 0L;
        }
        f fVar = this.f34114p;
        if ((j11 & 10) != 0) {
            this.f34104a.setOnClickListener(fVar);
            this.f34107d.setOnClickListener(fVar);
        }
    }

    public void f(@Nullable View view) {
        this.f34115q = view;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34119s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34119s = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (176 == i11) {
            e((RobotSetupViewModel) obj);
            return true;
        }
        if (163 == i11) {
            d((f) obj);
            return true;
        }
        if (1 != i11) {
            return false;
        }
        f((View) obj);
        return true;
    }

    private FragmentRobotConnectApBleFailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (TextView) objArr[6], (ImageView) objArr[4], (ImageView) objArr[1], (LinearLayout) objArr[3], (TextView) objArr[9], (TextView) objArr[8], (LinearLayout) objArr[5], (PointTextView) objArr[7]);
        this.f34119s = -1L;
        this.f34104a.setTag(null);
        this.f34107d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34118r = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
