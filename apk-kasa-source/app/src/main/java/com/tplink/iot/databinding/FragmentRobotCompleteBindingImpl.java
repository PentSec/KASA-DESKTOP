package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotCompleteBindingImpl extends FragmentRobotCompleteBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34087q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34088r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ScrollView f34089o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f34090p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34088r = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_tip2, 4);
        sparseIntArray.put(R.id.image_device, 5);
        sparseIntArray.put(R.id.tv_tip_check, 6);
    }

    public FragmentRobotCompleteBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f34087q, f34088r));
    }

    public void d(@Nullable f fVar) {
        this.f34086k = fVar;
        synchronized (this) {
            this.f34090p |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34085i = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34090p;
            this.f34090p = 0L;
        }
        f fVar = this.f34086k;
        if ((j11 & 10) != 0) {
            this.f34080c.setOnClickListener(fVar);
        }
    }

    public void f(@Nullable RobotSetupFirmwareViewModel robotSetupFirmwareViewModel) {
        this.f34084g = robotSetupFirmwareViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34090p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34090p = 8L;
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
            f((RobotSetupFirmwareViewModel) obj);
        }
        return true;
    }

    private FragmentRobotCompleteBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[5], (LinearLayout) objArr[2], (TPRefreshableButton2) objArr[1], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[3]);
        this.f34090p = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f34089o = scrollView;
        scrollView.setTag(null);
        this.f34080c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
