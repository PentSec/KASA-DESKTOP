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
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotGuideRemoveStripsBindingImpl extends FragmentRobotGuideRemoveStripsBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34276o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34277p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34278i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f34279k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34277p = sparseIntArray;
        sparseIntArray.put(R.id.ll_info, 3);
        sparseIntArray.put(R.id.tv_guide_desc, 4);
        sparseIntArray.put(R.id.iv_remove_strips, 5);
    }

    public FragmentRobotGuideRemoveStripsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f34276o, f34277p));
    }

    public void d(@Nullable f fVar) {
        this.f34275g = fVar;
        synchronized (this) {
            this.f34279k |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34274f = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34279k;
            this.f34279k = 0L;
        }
        f fVar = this.f34275g;
        if ((j11 & 6) != 0) {
            this.f34269a.setOnClickListener(fVar);
            this.f34270b.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34279k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34279k = 4L;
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
        } else {
            if (163 != i11) {
                return false;
            }
            d((f) obj);
        }
        return true;
    }

    private FragmentRobotGuideRemoveStripsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (ImageView) objArr[5], (LinearLayout) objArr[3], (TextView) objArr[4]);
        this.f34279k = -1L;
        this.f34269a.setTag(null);
        this.f34270b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34278i = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
