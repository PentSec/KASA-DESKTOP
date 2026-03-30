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
import androidx.lifecycle.MutableLiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.dailysummary.viewmodel.SummaryClipListViewModel;
import com.tplink.iot.widget.playerview.TPExoPlayerView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySummaryClipListBindingLandImpl extends ActivitySummaryClipListBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29912y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29913z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29914w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f29915x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29913z = sparseIntArray;
        sparseIntArray.put(R.id.layout_summary_clip_player, 3);
        sparseIntArray.put(R.id.player_view_summary_clip, 4);
        sparseIntArray.put(R.id.iv_tap_refresh, 5);
        sparseIntArray.put(R.id.tv_tap_refresh, 6);
    }

    public ActivitySummaryClipListBindingLandImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f29912y, f29913z));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29915x |= 1;
        }
        return true;
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29915x |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivitySummaryClipListBinding
    public void d(@Nullable SummaryClipListViewModel summaryClipListViewModel) {
        this.f29907v = summaryClipListViewModel;
        synchronized (this) {
            this.f29915x |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049 A[PHI: r2
  0x0049: PHI (r2v5 long) = (r2v0 long), (r2v10 long) binds: [B:9:0x001f, B:23:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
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
            long r2 = r1.f29915x     // Catch: java.lang.Throwable -> L90
            r4 = 0
            r1.f29915x = r4     // Catch: java.lang.Throwable -> L90
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L90
            com.tplink.iot.dailysummary.viewmodel.SummaryClipListViewModel r0 = r1.f29907v
            r6 = 15
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 14
            r9 = 13
            r11 = 0
            if (r6 == 0) goto L7a
            long r12 = r2 & r9
            int r6 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 8
            r13 = 0
            if (r6 == 0) goto L49
            if (r0 == 0) goto L28
            androidx.lifecycle.MutableLiveData r14 = r0.f0()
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
            if (r14 == 0) goto L77
            if (r0 == 0) goto L57
            androidx.lifecycle.MutableLiveData r0 = r0.g0()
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
            if (r14 == 0) goto L73
            if (r0 == 0) goto L70
            r13 = 32
            goto L72
        L70:
            r13 = 16
        L72:
            long r2 = r2 | r13
        L73:
            if (r0 == 0) goto L76
            goto L77
        L76:
            r11 = r12
        L77:
            r0 = r11
            r11 = r6
            goto L7b
        L7a:
            r0 = r11
        L7b:
            long r9 = r9 & r2
            int r6 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r6 == 0) goto L85
            com.airbnb.lottie.LottieAnimationView r6 = r1.f29893a
            r6.setVisibility(r11)
        L85:
            long r2 = r2 & r7
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L8f
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f29894b
            r2.setVisibility(r0)
        L8f:
            return
        L90:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L90
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivitySummaryClipListBindingLandImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29915x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29915x = 8L;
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
        if (221 != i11) {
            return false;
        }
        d((SummaryClipListViewModel) obj);
        return true;
    }

    private ActivitySummaryClipListBindingLandImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (LottieAnimationView) objArr[1], (ConstraintLayout) objArr[2], null, null, null, null, (ImageView) objArr[5], (ConstraintLayout) objArr[3], null, null, (TPExoPlayerView) objArr[4], null, null, (TextView) objArr[6]);
        this.f29915x = -1L;
        this.f29893a.setTag(null);
        this.f29894b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29914w = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
