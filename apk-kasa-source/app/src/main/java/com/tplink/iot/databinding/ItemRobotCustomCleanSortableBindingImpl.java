package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import cu.RobotCustomCleanItem;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotCustomCleanSortableBindingImpl extends ItemRobotCustomCleanSortableBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36564p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36565q;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f36566o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36565q = sparseIntArray;
        sparseIntArray.put(R.id.iv_robot_custom_clean_item_icon, 4);
        sparseIntArray.put(R.id.tv_robot_custom_clean_item_category, 5);
    }

    public ItemRobotCustomCleanSortableBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f36564p, f36565q));
    }

    @Override // com.tplink.iot.databinding.ItemRobotCustomCleanSortableBinding
    public void d(@Nullable RobotCustomCleanItem robotCustomCleanItem) {
        this.f36561g = robotCustomCleanItem;
        synchronized (this) {
            this.f36566o |= 4;
        }
        notifyPropertyChanged(32);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ItemRobotCustomCleanSortableBinding
    public void e(boolean z11) {
        this.f36563k = z11;
        synchronized (this) {
            this.f36566o |= 1;
        }
        notifyPropertyChanged(BR.showDivider);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027 A[PHI: r0
  0x0027: PHI (r0v2 long) = (r0v1 long), (r0v10 long) binds: [B:6:0x0015, B:12:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f36566o     // Catch: java.lang.Throwable -> L73
            r2 = 0
            r15.f36566o = r2     // Catch: java.lang.Throwable -> L73
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L73
            boolean r4 = r15.f36563k
            boolean r5 = r15.f36562i
            cu.c r6 = r15.f36561g
            r7 = 9
            long r9 = r0 & r7
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L27
            if (r9 == 0) goto L21
            if (r4 == 0) goto L1e
            r11 = 32
            goto L20
        L1e:
            r11 = 16
        L20:
            long r0 = r0 | r11
        L21:
            if (r4 == 0) goto L24
            goto L27
        L24:
            r4 = 8
            goto L28
        L27:
            r4 = r10
        L28:
            r11 = 10
            long r13 = r0 & r11
            int r9 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r9 == 0) goto L44
            if (r9 == 0) goto L3a
            if (r5 == 0) goto L37
            r9 = 128(0x80, double:6.3E-322)
            goto L39
        L37:
            r9 = 64
        L39:
            long r0 = r0 | r9
        L3a:
            if (r5 == 0) goto L40
            r5 = 2131690180(0x7f0f02c4, float:1.9009396E38)
            goto L43
        L40:
            r5 = 2131235105(0x7f081121, float:1.8086395E38)
        L43:
            r10 = r5
        L44:
            r13 = 12
            long r13 = r13 & r0
            int r5 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r5 == 0) goto L52
            if (r6 == 0) goto L52
            java.lang.String r6 = r6.getName()
            goto L53
        L52:
            r6 = 0
        L53:
            long r11 = r11 & r0
            int r9 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r9 == 0) goto L61
            android.widget.ImageView r9 = r15.f36556b
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            bu.a.a(r9, r10)
        L61:
            if (r5 == 0) goto L68
            android.widget.TextView r5 = r15.f36559e
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r5, r6)
        L68:
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L72
            android.view.View r0 = r15.f36560f
            r0.setVisibility(r4)
        L72:
            return
        L73:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L73
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ItemRobotCustomCleanSortableBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ItemRobotCustomCleanSortableBinding
    public void f(boolean z11) {
        this.f36562i = z11;
        synchronized (this) {
            this.f36566o |= 2;
        }
        notifyPropertyChanged(BR.sortable);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36566o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36566o = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (184 == i11) {
            e(((Boolean) obj).booleanValue());
        } else if (189 == i11) {
            f(((Boolean) obj).booleanValue());
        } else {
            if (32 != i11) {
                return false;
            }
            d((RobotCustomCleanItem) obj);
        }
        return true;
    }

    private ItemRobotCustomCleanSortableBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[4], (ImageView) objArr[2], (ConstraintLayout) objArr[0], (TextView) objArr[5], (TextView) objArr[1], (View) objArr[3]);
        this.f36566o = -1L;
        this.f36556b.setTag(null);
        this.f36557c.setTag(null);
        this.f36559e.setTag(null);
        this.f36560f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
