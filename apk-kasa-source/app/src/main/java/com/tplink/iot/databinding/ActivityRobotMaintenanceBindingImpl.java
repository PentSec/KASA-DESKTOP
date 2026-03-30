package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.robot.setting.viewmodel.RobotMaintenanceViewModel;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotMaintenanceBindingImpl extends ActivityRobotMaintenanceBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts A;

    @Nullable
    private static final SparseIntArray B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29244y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f29245z;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(16);
        A = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"item_robot_maintenance", "item_robot_maintenance", "item_robot_maintenance"}, new int[]{5, 6, 7}, new int[]{R.layout.item_robot_maintenance, R.layout.item_robot_maintenance, R.layout.item_robot_maintenance});
        includedLayouts.setIncludes(2, new String[]{"item_robot_maintenance"}, new int[]{8}, new int[]{R.layout.item_robot_maintenance});
        includedLayouts.setIncludes(3, new String[]{"item_robot_maintenance", "item_robot_maintenance", "item_robot_maintenance"}, new int[]{9, 10, 11}, new int[]{R.layout.item_robot_maintenance, R.layout.item_robot_maintenance, R.layout.item_robot_maintenance});
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 12);
        sparseIntArray.put(R.id.layout_state, 13);
        sparseIntArray.put(R.id.iv_state, 14);
        sparseIntArray.put(R.id.tv_state, 15);
    }

    public ActivityRobotMaintenanceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, A, B));
    }

    private boolean f(ItemRobotMaintenanceBinding itemRobotMaintenanceBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29245z |= 1;
        }
        return true;
    }

    private boolean h(ItemRobotMaintenanceBinding itemRobotMaintenanceBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29245z |= 64;
        }
        return true;
    }

    private boolean i(ItemRobotMaintenanceBinding itemRobotMaintenanceBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29245z |= 8;
        }
        return true;
    }

    private boolean j(ItemRobotMaintenanceBinding itemRobotMaintenanceBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29245z |= 2;
        }
        return true;
    }

    private boolean l(ItemRobotMaintenanceBinding itemRobotMaintenanceBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29245z |= 32;
        }
        return true;
    }

    private boolean m(ItemRobotMaintenanceBinding itemRobotMaintenanceBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29245z |= 16;
        }
        return true;
    }

    private boolean o(ItemRobotMaintenanceBinding itemRobotMaintenanceBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29245z |= 4;
        }
        return true;
    }

    private boolean p(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29245z |= 128;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotMaintenanceBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29242w = onClickListener;
        synchronized (this) {
            this.f29245z |= 256;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotMaintenanceBinding
    public void e(@Nullable RobotMaintenanceViewModel robotMaintenanceViewModel) {
        this.f29243x = robotMaintenanceViewModel;
        synchronized (this) {
            this.f29245z |= 512;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r9 = this;
            monitor-enter(r9)
            long r0 = r9.f29245z     // Catch: java.lang.Throwable -> L9c
            r2 = 0
            r9.f29245z = r2     // Catch: java.lang.Throwable -> L9c
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L9c
            android.view.View$OnClickListener r4 = r9.f29242w
            com.tplink.iot.robot.setting.viewmodel.RobotMaintenanceViewModel r5 = r9.f29243x
            r6 = 1280(0x500, double:6.324E-321)
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 1664(0x680, double:8.22E-321)
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L2b
            if (r5 == 0) goto L1f
            androidx.databinding.ObservableBoolean r1 = r5.getIsLoading()
            goto L20
        L1f:
            r1 = 0
        L20:
            r2 = 7
            r9.updateRegistration(r2, r1)
            if (r1 == 0) goto L2b
            boolean r1 = r1.get()
            goto L2c
        L2b:
            r1 = 0
        L2c:
            if (r6 == 0) goto L6d
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r2 = r9.f29231e
            android.view.View r2 = r2.getRoot()
            r2.setOnClickListener(r4)
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r2 = r9.f29232f
            android.view.View r2 = r2.getRoot()
            r2.setOnClickListener(r4)
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r2 = r9.f29233g
            android.view.View r2 = r2.getRoot()
            r2.setOnClickListener(r4)
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r2 = r9.f29234i
            android.view.View r2 = r2.getRoot()
            r2.setOnClickListener(r4)
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r2 = r9.f29235k
            android.view.View r2 = r2.getRoot()
            r2.setOnClickListener(r4)
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r2 = r9.f29236o
            android.view.View r2 = r2.getRoot()
            r2.setOnClickListener(r4)
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r2 = r9.f29237p
            android.view.View r2 = r2.getRoot()
            r2.setOnClickListener(r4)
        L6d:
            if (r0 == 0) goto L78
            com.tplink.libbaseui.base.widget.CameraLoadingView r0 = r9.f29240s
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            vv.b.V(r0, r1)
        L78:
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r0 = r9.f29234i
            androidx.databinding.ViewDataBinding.executeBindingsOn(r0)
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r0 = r9.f29237p
            androidx.databinding.ViewDataBinding.executeBindingsOn(r0)
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r0 = r9.f29233g
            androidx.databinding.ViewDataBinding.executeBindingsOn(r0)
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r0 = r9.f29236o
            androidx.databinding.ViewDataBinding.executeBindingsOn(r0)
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r0 = r9.f29232f
            androidx.databinding.ViewDataBinding.executeBindingsOn(r0)
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r0 = r9.f29235k
            androidx.databinding.ViewDataBinding.executeBindingsOn(r0)
            com.tplink.iot.databinding.ItemRobotMaintenanceBinding r0 = r9.f29231e
            androidx.databinding.ViewDataBinding.executeBindingsOn(r0)
            return
        L9c:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L9c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityRobotMaintenanceBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f29245z != 0) {
                return true;
            }
            return this.f29234i.hasPendingBindings() || this.f29237p.hasPendingBindings() || this.f29233g.hasPendingBindings() || this.f29236o.hasPendingBindings() || this.f29232f.hasPendingBindings() || this.f29235k.hasPendingBindings() || this.f29231e.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29245z = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        this.f29234i.invalidateAll();
        this.f29237p.invalidateAll();
        this.f29233g.invalidateAll();
        this.f29236o.invalidateAll();
        this.f29232f.invalidateAll();
        this.f29235k.invalidateAll();
        this.f29231e.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return f((ItemRobotMaintenanceBinding) obj, i12);
            case 1:
                return j((ItemRobotMaintenanceBinding) obj, i12);
            case 2:
                return o((ItemRobotMaintenanceBinding) obj, i12);
            case 3:
                return i((ItemRobotMaintenanceBinding) obj, i12);
            case 4:
                return m((ItemRobotMaintenanceBinding) obj, i12);
            case 5:
                return l((ItemRobotMaintenanceBinding) obj, i12);
            case 6:
                return h((ItemRobotMaintenanceBinding) obj, i12);
            case 7:
                return p((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f29234i.setLifecycleOwner(lifecycleOwner);
        this.f29237p.setLifecycleOwner(lifecycleOwner);
        this.f29233g.setLifecycleOwner(lifecycleOwner);
        this.f29236o.setLifecycleOwner(lifecycleOwner);
        this.f29232f.setLifecycleOwner(lifecycleOwner);
        this.f29235k.setLifecycleOwner(lifecycleOwner);
        this.f29231e.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (23 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((RobotMaintenanceViewModel) obj);
        }
        return true;
    }

    private ActivityRobotMaintenanceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 8, (AppCompatImageView) objArr[14], (LinearLayout) objArr[1], (LinearLayout) objArr[2], (LinearLayout) objArr[3], (ItemRobotMaintenanceBinding) objArr[11], (ItemRobotMaintenanceBinding) objArr[9], (ItemRobotMaintenanceBinding) objArr[7], (ItemRobotMaintenanceBinding) objArr[5], (ItemRobotMaintenanceBinding) objArr[10], (ItemRobotMaintenanceBinding) objArr[8], (ItemRobotMaintenanceBinding) objArr[6], (LinearLayout) objArr[13], (ToolBar) objArr[12], (CameraLoadingView) objArr[4], (AppCompatTextView) objArr[15]);
        this.f29245z = -1L;
        this.f29228b.setTag(null);
        this.f29229c.setTag(null);
        this.f29230d.setTag(null);
        setContainedBinding(this.f29231e);
        setContainedBinding(this.f29232f);
        setContainedBinding(this.f29233g);
        setContainedBinding(this.f29234i);
        setContainedBinding(this.f29235k);
        setContainedBinding(this.f29236o);
        setContainedBinding(this.f29237p);
        this.f29240s.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29244y = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
