package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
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
public class FragmentRobotUpdateFwSuccessBindingImpl extends FragmentRobotUpdateFwSuccessBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34572q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34573r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ScrollView f34574o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f34575p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34573r = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_tip2, 5);
        sparseIntArray.put(R.id.image_device, 6);
        sparseIntArray.put(R.id.btn_precaution_use, 7);
    }

    public FragmentRobotUpdateFwSuccessBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f34572q, f34573r));
    }

    public void d(@Nullable f fVar) {
        this.f34571k = fVar;
        synchronized (this) {
            this.f34575p |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34570i = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34575p;
            this.f34575p = 0L;
        }
        f fVar = this.f34571k;
        if ((j11 & 6) != 0) {
            this.f34563a.setOnClickListener(fVar);
            this.f34567e.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34575p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34575p = 4L;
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

    private FragmentRobotUpdateFwSuccessBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[1], (Button) objArr[7], (ImageView) objArr[6], (LinearLayout) objArr[3], (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[4]);
        this.f34575p = -1L;
        this.f34563a.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f34574o = scrollView;
        scrollView.setTag(null);
        this.f34567e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
