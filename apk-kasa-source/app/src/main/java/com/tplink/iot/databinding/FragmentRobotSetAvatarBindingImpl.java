package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetAvatarViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotSetAvatarBindingImpl extends FragmentRobotSetAvatarBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34525r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34526s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f34527p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f34528q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34526s = sparseIntArray;
        sparseIntArray.put(R.id.tv_select, 3);
        sparseIntArray.put(R.id.tv_save_tile, 4);
        sparseIntArray.put(R.id.ll_bottom, 5);
        sparseIntArray.put(R.id.icon_list, 6);
        sparseIntArray.put(R.id.img_device, 7);
    }

    public FragmentRobotSetAvatarBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f34525r, f34526s));
    }

    public void d(@Nullable f fVar) {
        this.f34524o = fVar;
        synchronized (this) {
            this.f34528q |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34522i = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34528q;
            this.f34528q = 0L;
        }
        f fVar = this.f34524o;
        if ((j11 & 10) != 0) {
            this.f34515a.setOnClickListener(fVar);
            this.f34517c.setOnClickListener(fVar);
        }
    }

    public void f(@Nullable RobotSetAvatarViewModel robotSetAvatarViewModel) {
        this.f34523k = robotSetAvatarViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34528q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34528q = 8L;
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
            f((RobotSetAvatarViewModel) obj);
        }
        return true;
    }

    private FragmentRobotSetAvatarBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRefreshableButton2) objArr[2], (RecyclerView) objArr[6], (ImageView) objArr[1], (ImageView) objArr[7], (LinearLayout) objArr[5], (TextView) objArr[4], (TextView) objArr[3]);
        this.f34528q = -1L;
        this.f34515a.setTag(null);
        this.f34517c.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f34527p = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
