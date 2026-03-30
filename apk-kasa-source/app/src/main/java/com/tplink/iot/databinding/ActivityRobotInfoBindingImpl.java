package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotInfoBindingImpl extends ActivityRobotInfoBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29200x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29201y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29202v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f29203w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29201y = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 10);
        sparseIntArray.put(R.id.item_signal_strength, 11);
    }

    public ActivityRobotInfoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f29200x, f29201y));
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29203w |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotInfoBinding
    public void d(@Nullable RobotBaseDeviceInfo robotBaseDeviceInfo) {
        this.f29198r = robotBaseDeviceInfo;
        synchronized (this) {
            this.f29203w |= 2;
        }
        notifyPropertyChanged(63);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotInfoBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f29197q = onClickListener;
        synchronized (this) {
            this.f29203w |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r20 = this;
            r1 = r20
            monitor-enter(r20)
            long r2 = r1.f29203w     // Catch: java.lang.Throwable -> La6
            r4 = 0
            r1.f29203w = r4     // Catch: java.lang.Throwable -> La6
            monitor-exit(r20)     // Catch: java.lang.Throwable -> La6
            com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo r0 = r1.f29198r
            android.view.View$OnClickListener r6 = r1.f29197q
            com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel r7 = r1.f29199s
            r8 = 18
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 == 0) goto L3c
            if (r0 == 0) goto L3c
            java.lang.String r10 = r0.getMac()
            java.lang.String r11 = r0.getIp()
            java.lang.String r12 = r0.getRegion()
            java.lang.String r13 = r0.getSsid()
            java.lang.String r14 = r0.getHwVer()
            java.lang.String r15 = r0.getNickname()
            java.lang.String r16 = r0.getFwVer()
            java.lang.String r0 = r0.getModel()
            r9 = r16
            goto L44
        L3c:
            r0 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
        L44:
            r17 = 20
            long r17 = r2 & r17
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r18 = 25
            long r2 = r2 & r18
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L67
            if (r7 == 0) goto L59
            androidx.databinding.ObservableField r3 = r7.F0()
            goto L5a
        L59:
            r3 = 0
        L5a:
            r4 = 0
            r1.updateRegistration(r4, r3)
            if (r3 == 0) goto L67
            java.lang.Object r3 = r3.get()
            java.lang.String r3 = (java.lang.String) r3
            goto L68
        L67:
            r3 = 0
        L68:
            if (r8 == 0) goto L92
            com.tplink.iot.widget.ItemSettingLayoutNew r4 = r1.f29186a
            r4.setItemRightAnnotation(r9)
            com.tplink.iot.widget.ItemSettingLayoutNew r4 = r1.f29187b
            r4.setItemRightAnnotation(r14)
            com.tplink.iot.widget.ItemSettingLayoutNew r4 = r1.f29188c
            r4.setItemRightAnnotation(r11)
            com.tplink.iot.widget.ItemSettingLayoutNew r4 = r1.f29190e
            r4.setItemRightAnnotation(r10)
            com.tplink.iot.widget.ItemSettingLayoutNew r4 = r1.f29191f
            r4.setItemRightAnnotation(r0)
            com.tplink.iot.widget.ItemSettingLayoutNew r0 = r1.f29192g
            r0.setItemRightAnnotation(r15)
            com.tplink.iot.widget.ItemSettingLayoutNew r0 = r1.f29194k
            r0.setItemRightAnnotation(r12)
            com.tplink.iot.widget.ItemSettingLayoutNew r0 = r1.f29195o
            r0.setItemRightAnnotation(r13)
        L92:
            if (r2 == 0) goto L99
            com.tplink.iot.widget.ItemSettingLayoutNew r0 = r1.f29189d
            r0.setItemRightAnnotation(r3)
        L99:
            if (r17 == 0) goto La5
            com.tplink.iot.widget.ItemSettingLayoutNew r0 = r1.f29189d
            r0.setOnClickListener(r6)
            com.tplink.iot.widget.ItemSettingLayoutNew r0 = r1.f29192g
            r0.setOnClickListener(r6)
        La5:
            return
        La6:
            r0 = move-exception
            monitor-exit(r20)     // Catch: java.lang.Throwable -> La6
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityRobotInfoBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ActivityRobotInfoBinding
    public void f(@Nullable RobotSettingViewModel robotSettingViewModel) {
        this.f29199s = robotSettingViewModel;
        synchronized (this) {
            this.f29203w |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29203w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29203w = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return h((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (63 == i11) {
            d((RobotBaseDeviceInfo) obj);
        } else if (151 == i11) {
            e((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            f((RobotSettingViewModel) obj);
        }
        return true;
    }

    private ActivityRobotInfoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ItemSettingLayoutNew) objArr[9], (ItemSettingLayoutNew) objArr[8], (ItemSettingLayoutNew) objArr[5], (ItemSettingLayoutNew) objArr[2], (ItemSettingLayoutNew) objArr[6], (ItemSettingLayoutNew) objArr[7], (ItemSettingLayoutNew) objArr[1], (ItemSettingLayoutNew) objArr[11], (ItemSettingLayoutNew) objArr[3], (ItemSettingLayoutNew) objArr[4], (ToolBar) objArr[10]);
        this.f29203w = -1L;
        this.f29186a.setTag(null);
        this.f29187b.setTag(null);
        this.f29188c.setTag(null);
        this.f29189d.setTag(null);
        this.f29190e.setTag(null);
        this.f29191f.setTag(null);
        this.f29192g.setTag(null);
        this.f29194k.setTag(null);
        this.f29195o.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f29202v = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
