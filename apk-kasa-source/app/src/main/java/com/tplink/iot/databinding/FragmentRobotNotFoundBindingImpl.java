package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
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
public class FragmentRobotNotFoundBindingImpl extends FragmentRobotNotFoundBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34428r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34429s;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34430o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final FrameLayout f34431p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f34432q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34429s = sparseIntArray;
        sparseIntArray.put(R.id.robot_no_found_tips_content, 4);
        sparseIntArray.put(R.id.ll_content, 5);
        sparseIntArray.put(R.id.img_ble_state, 6);
        sparseIntArray.put(R.id.tv_bottom_tip, 7);
    }

    public FragmentRobotNotFoundBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f34428r, f34429s));
    }

    public void d(@Nullable f fVar) {
        this.f34426i = fVar;
        synchronized (this) {
            this.f34432q |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34425g = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34432q;
            this.f34432q = 0L;
        }
        f fVar = this.f34426i;
        if ((j11 & 10) != 0) {
            this.f34419a.setOnClickListener(fVar);
            this.f34421c.setOnClickListener(fVar);
        }
    }

    public void f(@Nullable View view) {
        this.f34427k = view;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34432q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34432q = 8L;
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

    private FragmentRobotNotFoundBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (ImageView) objArr[6], (ImageView) objArr[1], (LinearLayout) objArr[5], (View) objArr[4], (TextView) objArr[7]);
        this.f34432q = -1L;
        this.f34419a.setTag(null);
        this.f34421c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34430o = linearLayout;
        linearLayout.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[2];
        this.f34431p = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
