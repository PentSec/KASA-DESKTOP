package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotSettingBindingImpl extends ActivityRobotSettingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Y = null;

    @Nullable
    private static final SparseIntArray Z;

    @NonNull
    private final ConstraintLayout W;
    private long X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Z = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 15);
        sparseIntArray.put(R.id.layout_info, 16);
        sparseIntArray.put(R.id.iv_avatar, 17);
        sparseIntArray.put(R.id.tv_name, 18);
        sparseIntArray.put(R.id.tv_location, 19);
        sparseIntArray.put(R.id.right_arrow, 20);
        sparseIntArray.put(R.id.layout3, 21);
        sparseIntArray.put(R.id.layout4, 22);
        sparseIntArray.put(R.id.live_loading_view, 23);
    }

    public ActivityRobotSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 24, Y, Z));
    }

    @Override // com.tplink.iot.databinding.ActivityRobotSettingBinding
    public void d(@Nullable Boolean bool) {
        this.P = bool;
        synchronized (this) {
            this.X |= 4;
        }
        notifyPropertyChanged(93);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotSettingBinding
    public void e(@Nullable Boolean bool) {
        this.Q = bool;
        synchronized (this) {
            this.X |= 2;
        }
        notifyPropertyChanged(106);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b A[PHI: r0
  0x002b: PHI (r0v2 long) = (r0v1 long), (r0v9 long) binds: [B:6:0x0015, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.X     // Catch: java.lang.Throwable -> L9b
            r2 = 0
            r13.X = r2     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L9b
            android.view.View$OnClickListener r4 = r13.M
            java.lang.Boolean r5 = r13.Q
            java.lang.Boolean r6 = r13.P
            r7 = 18
            long r9 = r0 & r7
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L2b
            boolean r5 = androidx.databinding.ViewDataBinding.safeUnbox(r5)
            if (r9 == 0) goto L25
            if (r5 == 0) goto L22
            r11 = 64
            goto L24
        L22:
            r11 = 32
        L24:
            long r0 = r0 | r11
        L25:
            if (r5 == 0) goto L28
            goto L2b
        L28:
            r5 = 8
            goto L2c
        L2b:
            r5 = r10
        L2c:
            r11 = 20
            long r11 = r11 & r0
            int r9 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r9 == 0) goto L37
            boolean r10 = androidx.databinding.ViewDataBinding.safeUnbox(r6)
        L37:
            r11 = 17
            long r11 = r11 & r0
            int r6 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r6 == 0) goto L84
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r13.f29468a
            r6.setOnClickListener(r4)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r13.f29469b
            r6.setOnClickListener(r4)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r13.f29470c
            r6.setOnClickListener(r4)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r13.f29471d
            r6.setOnClickListener(r4)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r13.f29472e
            r6.setOnClickListener(r4)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r13.f29473f
            r6.setOnClickListener(r4)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r13.f29474g
            r6.setOnClickListener(r4)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r13.f29475i
            r6.setOnClickListener(r4)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r13.f29476k
            r6.setOnClickListener(r4)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r13.f29477o
            r6.setOnClickListener(r4)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r13.f29478p
            r6.setOnClickListener(r4)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r13.f29479q
            r6.setOnClickListener(r4)
            androidx.constraintlayout.widget.ConstraintLayout r6 = r13.f29480r
            r6.setOnClickListener(r4)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r13.f29481s
            r6.setOnClickListener(r4)
        L84:
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L8e
            com.tplink.iot.widget.ItemSettingLayoutNew r0 = r13.f29468a
            r0.setVisibility(r5)
        L8e:
            if (r9 == 0) goto L9a
            com.tplink.iot.widget.ItemSettingLayoutNew r0 = r13.f29471d
            r0.setItemEnabled(r10)
            com.tplink.iot.widget.ItemSettingLayoutNew r0 = r13.f29474g
            r0.setItemEnabled(r10)
        L9a:
            return
        L9b:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L9b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityRobotSettingBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ActivityRobotSettingBinding
    public void f(@Nullable View.OnClickListener onClickListener) {
        this.M = onClickListener;
        synchronized (this) {
            this.X |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    public void h(@Nullable Boolean bool) {
        this.L = bool;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.X != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.X = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            f((View.OnClickListener) obj);
        } else if (106 == i11) {
            e((Boolean) obj);
        } else if (93 == i11) {
            d((Boolean) obj);
        } else {
            if (202 != i11) {
                return false;
            }
            h((Boolean) obj);
        }
        return true;
    }

    private ActivityRobotSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ItemSettingLayoutNew) objArr[7], (ItemSettingLayoutNew) objArr[8], (ItemSettingLayoutNew) objArr[5], (ItemSettingLayoutNew) objArr[11], (ItemSettingLayoutNew) objArr[6], (ItemSettingLayoutNew) objArr[12], (ItemSettingLayoutNew) objArr[10], (ItemSettingLayoutNew) objArr[2], (ItemSettingLayoutNew) objArr[13], (ItemSettingLayoutNew) objArr[9], (ItemSettingLayoutNew) objArr[3], (ItemSettingLayoutNew) objArr[14], (ConstraintLayout) objArr[1], (ItemSettingLayoutNew) objArr[4], (ImageView) objArr[17], (LinearLayout) objArr[21], (LinearLayout) objArr[22], (FrameLayout) objArr[16], (ToolBar) objArr[15], (CameraLoadingView) objArr[23], (AppCompatImageView) objArr[20], (AppCompatTextView) objArr[19], (AppCompatTextView) objArr[18]);
        this.X = -1L;
        this.f29468a.setTag(null);
        this.f29469b.setTag(null);
        this.f29470c.setTag(null);
        this.f29471d.setTag(null);
        this.f29472e.setTag(null);
        this.f29473f.setTag(null);
        this.f29474g.setTag(null);
        this.f29475i.setTag(null);
        this.f29476k.setTag(null);
        this.f29477o.setTag(null);
        this.f29478p.setTag(null);
        this.f29479q.setTag(null);
        this.f29480r.setTag(null);
        this.f29481s.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.W = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
