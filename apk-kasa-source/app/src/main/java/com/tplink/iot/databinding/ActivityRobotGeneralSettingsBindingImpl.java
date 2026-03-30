package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotGeneralSettingsBindingImpl extends ActivityRobotGeneralSettingsBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29182q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29183r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29184o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f29185p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29183r = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 6);
    }

    public ActivityRobotGeneralSettingsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f29182q, f29183r));
    }

    @Override // com.tplink.iot.databinding.ActivityRobotGeneralSettingsBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29179g = onClickListener;
        synchronized (this) {
            this.f29185p |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotGeneralSettingsBinding
    public void e(@Nullable Boolean bool) {
        this.f29181k = bool;
        synchronized (this) {
            this.f29185p |= 2;
        }
        notifyPropertyChanged(200);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e A[PHI: r2
  0x002e: PHI (r2v1 long) = (r2v0 long), (r2v7 long) binds: [B:7:0x0019, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f29185p     // Catch: java.lang.Throwable -> L7f
            r4 = 0
            r1.f29185p = r4     // Catch: java.lang.Throwable -> L7f
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L7f
            java.lang.Boolean r0 = r1.f29180i
            java.lang.Boolean r6 = r1.f29181k
            android.view.View$OnClickListener r7 = r1.f29179g
            r8 = 9
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 8
            r12 = 0
            if (r10 == 0) goto L2e
            boolean r0 = androidx.databinding.ViewDataBinding.safeUnbox(r0)
            if (r10 == 0) goto L29
            if (r0 == 0) goto L26
            r13 = 32
            goto L28
        L26:
            r13 = 16
        L28:
            long r2 = r2 | r13
        L29:
            if (r0 == 0) goto L2c
            goto L2e
        L2c:
            r0 = r11
            goto L2f
        L2e:
            r0 = r12
        L2f:
            r13 = 10
            long r15 = r2 & r13
            int r10 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r10 == 0) goto L49
            boolean r6 = androidx.databinding.ViewDataBinding.safeUnbox(r6)
            if (r10 == 0) goto L45
            if (r6 == 0) goto L42
            r15 = 128(0x80, double:6.3E-322)
            goto L44
        L42:
            r15 = 64
        L44:
            long r2 = r2 | r15
        L45:
            if (r6 == 0) goto L48
            r11 = r12
        L48:
            r12 = r11
        L49:
            r10 = 12
            long r10 = r10 & r2
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 == 0) goto L69
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r1.f29173a
            r6.setOnClickListener(r7)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r1.f29174b
            r6.setOnClickListener(r7)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r1.f29175c
            r6.setOnClickListener(r7)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r1.f29176d
            r6.setOnClickListener(r7)
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r1.f29177e
            r6.setOnClickListener(r7)
        L69:
            long r6 = r2 & r8
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto L74
            com.tplink.iot.widget.ItemSettingLayoutNew r6 = r1.f29176d
            r6.setVisibility(r0)
        L74:
            long r2 = r2 & r13
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L7e
            com.tplink.iot.widget.ItemSettingLayoutNew r0 = r1.f29177e
            r0.setVisibility(r12)
        L7e:
            return
        L7f:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L7f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityRobotGeneralSettingsBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ActivityRobotGeneralSettingsBinding
    public void f(@Nullable Boolean bool) {
        this.f29180i = bool;
        synchronized (this) {
            this.f29185p |= 1;
        }
        notifyPropertyChanged(BR.supportLanguage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29185p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29185p = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (201 == i11) {
            f((Boolean) obj);
        } else if (200 == i11) {
            e((Boolean) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityRobotGeneralSettingsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ItemSettingLayoutNew) objArr[4], (ItemSettingLayoutNew) objArr[1], (ItemSettingLayoutNew) objArr[5], (ItemSettingLayoutNew) objArr[3], (ItemSettingLayoutNew) objArr[2], (ToolBar) objArr[6]);
        this.f29185p = -1L;
        this.f29173a.setTag(null);
        this.f29174b.setTag(null);
        this.f29175c.setTag(null);
        this.f29176d.setTag(null);
        this.f29177e.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f29184o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
