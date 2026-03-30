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
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetRoomViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotRoomCustomBindingImpl extends FragmentRobotRoomCustomBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34476p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34477q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34478k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f34479o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34477q = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.draw_edit_text, 4);
        sparseIntArray.put(R.id.flow_tag_layout, 5);
    }

    public FragmentRobotRoomCustomBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f34476p, f34477q));
    }

    public void d(@Nullable f fVar) {
        this.f34475i = fVar;
        synchronized (this) {
            this.f34479o |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34473f = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34479o;
            this.f34479o = 0L;
        }
        f fVar = this.f34475i;
        if ((j11 & 10) != 0) {
            this.f34468a.setOnClickListener(fVar);
            this.f34471d.setOnClickListener(fVar);
        }
    }

    public void f(@Nullable RobotSetRoomViewModel robotSetRoomViewModel) {
        this.f34474g = robotSetRoomViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34479o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34479o = 8L;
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
            f((RobotSetRoomViewModel) obj);
        }
        return true;
    }

    private FragmentRobotRoomCustomBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRefreshableButton) objArr[2], (DrawableEditText) objArr[4], (FlowTagLayout) objArr[5], (ImageView) objArr[1], (TextView) objArr[3]);
        this.f34479o = -1L;
        this.f34468a.setTag(null);
        this.f34471d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34478k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
