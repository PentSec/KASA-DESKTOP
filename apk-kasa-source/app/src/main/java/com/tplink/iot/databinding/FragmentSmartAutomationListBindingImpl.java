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
public class FragmentSmartAutomationListBindingImpl extends FragmentSmartAutomationListBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34821q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34822r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34823k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final Group f34824o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f34825p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34822r = sparseIntArray;
        sparseIntArray.put(R.id.tv_automation_empty_tips, 4);
        sparseIntArray.put(R.id.btn_automation_empty_add, 5);
        sparseIntArray.put(R.id.refresh_layout_automation_list, 6);
        sparseIntArray.put(R.id.cv_smart_history, 7);
        sparseIntArray.put(R.id.tv_smart_history, 8);
    }

    public FragmentSmartAutomationListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f34821q, f34822r));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f34825p |= 2;
        }
        return true;
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f34825p |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentSmartAutomationListBinding
    public void d(@Nullable SmartActionViewModel smartActionViewModel) {
        this.f34820i = smartActionViewModel;
        synchronized (this) {
            this.f34825p |= 4;
        }
        notifyPropertyChanged(3);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049 A[PHI: r2
  0x0049: PHI (r2v6 long) = (r2v0 long), (r2v14 long) binds: [B:9:0x001f, B:23:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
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
            long r2 = r1.f34825p     // Catch: java.lang.Throwable -> La3
            r4 = 0
            r1.f34825p = r4     // Catch: java.lang.Throwable -> La3
            monitor-exit(r17)     // Catch: java.lang.Throwable -> La3
            com.tplink.iot.viewmodel.smart.SmartActionViewModel r0 = r1.f34820i
            r6 = 15
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 14
            r9 = 13
            r11 = 0
            if (r6 == 0) goto L87
            long r12 = r2 & r9
            int r6 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 8
            r13 = 0
            if (r6 == 0) goto L49
            if (r0 == 0) goto L28
            androidx.lifecycle.MutableLiveData r14 = r0.i0()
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
            if (r6 == 0) goto L44
            if (r14 == 0) goto L41
            r15 = 128(0x80, double:6.3E-322)
            goto L43
        L41:
            r15 = 64
        L43:
            long r2 = r2 | r15
        L44:
            if (r14 == 0) goto L47
            goto L49
        L47:
            r6 = r12
            goto L4a
        L49:
            r6 = r11
        L4a:
            long r14 = r2 & r7
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L83
            if (r0 == 0) goto L57
            androidx.lifecycle.MutableLiveData r0 = r0.P()
            goto L58
        L57:
            r0 = r13
        L58:
            r15 = 1
            r1.updateLiveDataRegistration(r15, r0)
            if (r0 == 0) goto L65
            java.lang.Object r0 = r0.getValue()
            r13 = r0
            java.lang.Boolean r13 = (java.lang.Boolean) r13
        L65:
            boolean r0 = androidx.databinding.ViewDataBinding.safeUnbox(r13)
            if (r14 == 0) goto L79
            if (r0 == 0) goto L73
            r13 = 32
            long r2 = r2 | r13
            r13 = 512(0x200, double:2.53E-321)
            goto L78
        L73:
            r13 = 16
            long r2 = r2 | r13
            r13 = 256(0x100, double:1.265E-321)
        L78:
            long r2 = r2 | r13
        L79:
            if (r0 == 0) goto L7d
            r13 = r11
            goto L7e
        L7d:
            r13 = r12
        L7e:
            if (r0 == 0) goto L81
            r11 = r12
        L81:
            r0 = r11
            goto L85
        L83:
            r0 = r11
            r13 = r0
        L85:
            r11 = r6
            goto L89
        L87:
            r0 = r11
            r13 = r0
        L89:
            long r9 = r9 & r2
            int r6 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r6 == 0) goto L93
            androidx.constraintlayout.widget.ConstraintLayout r6 = r1.f34815c
            r6.setVisibility(r11)
        L93:
            long r2 = r2 & r7
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto La2
            androidx.constraintlayout.widget.Group r2 = r1.f34824o
            r2.setVisibility(r13)
            androidx.recyclerview.widget.RecyclerView r2 = r1.f34816d
            r2.setVisibility(r0)
        La2:
            return
        La3:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> La3
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentSmartAutomationListBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34825p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34825p = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((MutableLiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return e((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (3 != i11) {
            return false;
        }
        d((SmartActionViewModel) obj);
        return true;
    }

    private FragmentSmartAutomationListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (TextView) objArr[5], (CardView) objArr[7], (ConstraintLayout) objArr[3], (RecyclerView) objArr[2], (PullToRefreshContainer) objArr[6], (TextView) objArr[4], (TextView) objArr[8]);
        this.f34825p = -1L;
        this.f34815c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f34823k = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[1];
        this.f34824o = group;
        group.setTag(null);
        this.f34816d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
