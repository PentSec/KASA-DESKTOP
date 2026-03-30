package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSmartShortcutListBindingImpl extends FragmentSmartShortcutListBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34844q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34845r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34846k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final Group f34847o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f34848p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34845r = sparseIntArray;
        sparseIntArray.put(R.id.tv_shortcut_empty_tips, 4);
        sparseIntArray.put(R.id.btn_shortcut_empty_add, 5);
        sparseIntArray.put(R.id.refresh_layout_shortcut_list, 6);
        sparseIntArray.put(R.id.cv_smart_history, 7);
        sparseIntArray.put(R.id.tv_smart_history, 8);
    }

    public FragmentSmartShortcutListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f34844q, f34845r));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f34848p |= 1;
        }
        return true;
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f34848p |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentSmartShortcutListBinding
    public void d(@Nullable SmartActionViewModel smartActionViewModel) {
        this.f34843i = smartActionViewModel;
        synchronized (this) {
            this.f34848p |= 4;
        }
        notifyPropertyChanged(3);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0086 A[PHI: r2
  0x0086: PHI (r2v4 long) = (r2v3 long), (r2v5 long) binds: [B:31:0x005b, B:44:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r19 = this;
            r1 = r19
            monitor-enter(r19)
            long r2 = r1.f34848p     // Catch: java.lang.Throwable -> La5
            r4 = 0
            r1.f34848p = r4     // Catch: java.lang.Throwable -> La5
            monitor-exit(r19)     // Catch: java.lang.Throwable -> La5
            com.tplink.iot.viewmodel.smart.SmartActionViewModel r0 = r1.f34843i
            r6 = 15
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 13
            r9 = 14
            r11 = 0
            if (r6 == 0) goto L88
            long r12 = r2 & r7
            int r6 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 8
            r13 = 0
            if (r6 == 0) goto L55
            if (r0 == 0) goto L28
            androidx.lifecycle.MutableLiveData r14 = r0.g0()
            goto L29
        L28:
            r14 = r13
        L29:
            r1.updateLiveDataRegistration(r11, r14)
            if (r14 == 0) goto L35
            java.lang.Object r14 = r14.getValue()
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            goto L36
        L35:
            r14 = r13
        L36:
            boolean r14 = androidx.databinding.ViewDataBinding.safeUnbox(r14)
            if (r6 == 0) goto L4a
            if (r14 == 0) goto L44
            r15 = 32
            long r2 = r2 | r15
            r15 = 512(0x200, double:2.53E-321)
            goto L49
        L44:
            r15 = 16
            long r2 = r2 | r15
            r15 = 256(0x100, double:1.265E-321)
        L49:
            long r2 = r2 | r15
        L4a:
            if (r14 == 0) goto L4e
            r6 = r12
            goto L4f
        L4e:
            r6 = r11
        L4f:
            if (r14 == 0) goto L53
            r14 = r11
            goto L57
        L53:
            r14 = r12
            goto L57
        L55:
            r6 = r11
            r14 = r6
        L57:
            long r15 = r2 & r9
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L86
            if (r0 == 0) goto L64
            androidx.lifecycle.MutableLiveData r0 = r0.i0()
            goto L65
        L64:
            r0 = r13
        L65:
            r11 = 1
            r1.updateLiveDataRegistration(r11, r0)
            if (r0 == 0) goto L72
            java.lang.Object r0 = r0.getValue()
            r13 = r0
            java.lang.Boolean r13 = (java.lang.Boolean) r13
        L72:
            boolean r0 = androidx.databinding.ViewDataBinding.safeUnbox(r13)
            if (r15 == 0) goto L81
            if (r0 == 0) goto L7d
            r17 = 128(0x80, double:6.3E-322)
            goto L7f
        L7d:
            r17 = 64
        L7f:
            long r2 = r2 | r17
        L81:
            if (r0 == 0) goto L84
            goto L86
        L84:
            r11 = r12
            goto L8b
        L86:
            r11 = 0
            goto L8b
        L88:
            r6 = 0
            r11 = 0
            r14 = 0
        L8b:
            long r9 = r9 & r2
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 == 0) goto L95
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f34838c
            r0.setVisibility(r11)
        L95:
            long r2 = r2 & r7
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto La4
            androidx.constraintlayout.widget.Group r0 = r1.f34847o
            r0.setVisibility(r14)
            androidx.recyclerview.widget.RecyclerView r0 = r1.f34839d
            r0.setVisibility(r6)
        La4:
            return
        La5:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> La5
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentSmartShortcutListBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34848p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34848p = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((MutableLiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (3 != i11) {
            return false;
        }
        d((SmartActionViewModel) obj);
        return true;
    }

    private FragmentSmartShortcutListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (TextView) objArr[5], (CardView) objArr[7], (ConstraintLayout) objArr[3], (RecyclerView) objArr[2], (PullToRefreshContainer) objArr[6], (TextView) objArr[4], (TextView) objArr[8]);
        this.f34848p = -1L;
        this.f34838c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f34846k = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[1];
        this.f34847o = group;
        group.setTag(null);
        this.f34839d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
