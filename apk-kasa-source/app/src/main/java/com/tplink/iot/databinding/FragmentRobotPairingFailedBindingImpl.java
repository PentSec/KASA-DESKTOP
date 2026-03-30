package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupEmptyViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import org.libpag.PAGView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotPairingFailedBindingImpl extends FragmentRobotPairingFailedBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34444v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34445w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34446q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34447r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f34448s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34445w = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 4);
        sparseIntArray.put(R.id.connect_to_wifi_title, 5);
        sparseIntArray.put(R.id.img_ble_state, 6);
        sparseIntArray.put(R.id.failed_to_connect_one, 7);
        sparseIntArray.put(R.id.tv_vac_reset_hint, 8);
        sparseIntArray.put(R.id.pag_robot_reset, 9);
    }

    public FragmentRobotPairingFailedBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f34444v, f34445w));
    }

    public void d(@Nullable f fVar) {
        this.f34443p = fVar;
        synchronized (this) {
            this.f34448s |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34442o = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34448s;
            this.f34448s = 0L;
        }
        f fVar = this.f34443p;
        if ((j11 & 10) != 0) {
            this.f34433a.setOnClickListener(fVar);
            this.f34437e.setOnClickListener(fVar);
        }
    }

    public void f(@Nullable RobotSetupEmptyViewModel robotSetupEmptyViewModel) {
        this.f34441k = robotSetupEmptyViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34448s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34448s = 8L;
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
        } else if (163 == i11) {
            d((f) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            f((RobotSetupEmptyViewModel) obj);
        }
        return true;
    }

    private FragmentRobotPairingFailedBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRefreshableButton2) objArr[3], (TextView) objArr[5], (TextView) objArr[7], (ImageView) objArr[6], (ImageView) objArr[1], (LinearLayout) objArr[4], (PAGView) objArr[9], (TextView) objArr[8]);
        this.f34448s = -1L;
        this.f34433a.setTag(null);
        this.f34437e.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34446q = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[2];
        this.f34447r = linearLayout2;
        linearLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
