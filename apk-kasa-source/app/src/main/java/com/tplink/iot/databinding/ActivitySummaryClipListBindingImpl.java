package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.dailysummary.viewmodel.SummaryClipListViewModel;
import com.tplink.iot.widget.playerview.TPExoPlayerView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySummaryClipListBindingImpl extends ActivitySummaryClipListBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29908z = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29909w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final TextView f29910x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f29911y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.layout_summary_clip_player_top_toolbar, 5);
        sparseIntArray.put(R.id.btn_toolbar_back, 6);
        sparseIntArray.put(R.id.layout_summary_clip_player, 7);
        sparseIntArray.put(R.id.player_view_summary_clip, 8);
        sparseIntArray.put(R.id.iv_tap_refresh, 9);
        sparseIntArray.put(R.id.tv_tap_refresh, 10);
        sparseIntArray.put(R.id.layout_summary_player_bottom_toolbar, 11);
        sparseIntArray.put(R.id.iv_capture, 12);
        sparseIntArray.put(R.id.iv_summary_clip_download, 13);
        sparseIntArray.put(R.id.tv_summary_date, 14);
        sparseIntArray.put(R.id.recycle_summary_clip_list, 15);
    }

    public ActivitySummaryClipListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f29908z, A));
    }

    private boolean e(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29911y |= 8;
        }
        return true;
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29911y |= 1;
        }
        return true;
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29911y |= 2;
        }
        return true;
    }

    private boolean i(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29911y |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivitySummaryClipListBinding
    public void d(@Nullable SummaryClipListViewModel summaryClipListViewModel) {
        this.f29907v = summaryClipListViewModel;
        synchronized (this) {
            this.f29911y |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0054 A[PHI: r2
  0x0054: PHI (r2v3 long) = (r2v0 long), (r2v12 long) binds: [B:9:0x0024, B:23:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0088 A[PHI: r2
  0x0088: PHI (r2v5 long) = (r2v4 long), (r2v10 long) binds: [B:28:0x0059, B:42:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivitySummaryClipListBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29911y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29911y = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return h((MutableLiveData) obj, i12);
        }
        if (i11 == 2) {
            return i((MutableLiveData) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return e((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((SummaryClipListViewModel) obj);
        return true;
    }

    private ActivitySummaryClipListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (LottieAnimationView) objArr[2], (ConstraintLayout) objArr[3], (ImageView) objArr[6], (ImageView) objArr[12], (ImageView) objArr[4], (ImageView) objArr[13], (ImageView) objArr[9], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[5], (LinearLayout) objArr[11], (TPExoPlayerView) objArr[8], (RecyclerView) objArr[15], (TextView) objArr[14], (TextView) objArr[10]);
        this.f29911y = -1L;
        this.f29893a.setTag(null);
        this.f29894b.setTag(null);
        this.f29897e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29909w = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.f29910x = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
