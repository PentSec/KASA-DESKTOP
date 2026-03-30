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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetRoomViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotRoomSelectBindingImpl extends FragmentRobotRoomSelectBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34488p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34489q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34490k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f34491o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34489q = sparseIntArray;
        sparseIntArray.put(R.id.location_title, 3);
        sparseIntArray.put(R.id.device_place_list, 4);
        sparseIntArray.put(R.id.bottom_layout, 5);
    }

    public FragmentRobotRoomSelectBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f34488p, f34489q));
    }

    public void d(@Nullable f fVar) {
        this.f34487i = fVar;
        synchronized (this) {
            this.f34491o |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34485f = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34491o;
            this.f34491o = 0L;
        }
        f fVar = this.f34487i;
        if ((j11 & 10) != 0) {
            this.f34481b.setOnClickListener(fVar);
            this.f34483d.setOnClickListener(fVar);
        }
    }

    public void f(@Nullable RobotSetRoomViewModel robotSetRoomViewModel) {
        this.f34486g = robotSetRoomViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34491o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34491o = 8L;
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

    private FragmentRobotRoomSelectBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[5], (TPRefreshableButton) objArr[2], (RecyclerView) objArr[4], (ImageView) objArr[1], (TextView) objArr[3]);
        this.f34491o = -1L;
        this.f34481b.setTag(null);
        this.f34483d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34490k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
