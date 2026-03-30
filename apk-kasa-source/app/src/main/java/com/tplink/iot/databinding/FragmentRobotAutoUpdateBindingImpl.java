package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotAutoUpdateBindingImpl extends FragmentRobotAutoUpdateBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33998o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33999p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ScrollView f34000i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f34001k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33999p = sparseIntArray;
        sparseIntArray.put(R.id.ll_info, 1);
        sparseIntArray.put(R.id.item_reboot_time, 2);
        sparseIntArray.put(R.id.auto_update_time, 3);
        sparseIntArray.put(R.id.btn_got_it, 4);
    }

    public FragmentRobotAutoUpdateBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f33998o, f33999p));
    }

    public void d(@Nullable f fVar) {
        this.f33997g = fVar;
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f33996f = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f34001k = 0L;
        }
    }

    public void f(@Nullable RobotSetupFirmwareViewModel robotSetupFirmwareViewModel) {
        this.f33995e = robotSetupFirmwareViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34001k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34001k = 8L;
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

    private FragmentRobotAutoUpdateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[3], (TPRefreshableButton) objArr[4], (RelativeLayout) objArr[2], (LinearLayout) objArr[1]);
        this.f34001k = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f34000i = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
