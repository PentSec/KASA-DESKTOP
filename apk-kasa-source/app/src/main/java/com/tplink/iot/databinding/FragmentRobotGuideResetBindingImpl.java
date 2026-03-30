package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import org.libpag.PAGView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotGuideResetBindingImpl extends FragmentRobotGuideResetBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34287o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34288p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34289i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f34290k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34288p = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 1);
        sparseIntArray.put(R.id.layout_camera_reset, 2);
        sparseIntArray.put(R.id.point_tv_press_button, 3);
        sparseIntArray.put(R.id.tv_vac_reset_hint, 4);
        sparseIntArray.put(R.id.pag_robot_reset, 5);
    }

    public FragmentRobotGuideResetBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f34287o, f34288p));
    }

    public void d(@Nullable f fVar) {
        this.f34286g = fVar;
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34285f = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f34290k = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34290k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34290k = 4L;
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

    private FragmentRobotGuideResetBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[2], (PAGView) objArr[5], (PointTextView) objArr[3], (Toolbar) objArr[1], (TextView) objArr[4]);
        this.f34290k = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34289i = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
