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
import org.libpag.PAGView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotCheckStatusBindingImpl extends FragmentRobotCheckStatusBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34045p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34046q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34047k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f34048o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34046q = sparseIntArray;
        sparseIntArray.put(R.id.ll_info, 4);
        sparseIntArray.put(R.id.tv_guide_desc, 5);
        sparseIntArray.put(R.id.pag_setup_mode, 6);
    }

    public FragmentRobotCheckStatusBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f34045p, f34046q));
    }

    public void d(@Nullable f fVar) {
        this.f34044i = fVar;
        synchronized (this) {
            this.f34048o |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34043g = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34048o;
            this.f34048o = 0L;
        }
        f fVar = this.f34044i;
        if ((j11 & 6) != 0) {
            this.f34037a.setOnClickListener(fVar);
            this.f34038b.setOnClickListener(fVar);
            this.f34041e.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34048o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34048o = 4L;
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

    private FragmentRobotCheckStatusBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (LinearLayout) objArr[4], (PAGView) objArr[6], (TextView) objArr[3], (TextView) objArr[5]);
        this.f34048o = -1L;
        this.f34037a.setTag(null);
        this.f34038b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34047k = linearLayout;
        linearLayout.setTag(null);
        this.f34041e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
