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
import com.tplink.iot.dailysummary.viewmodel.SummaryHistoryViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySummaryHistoryBindingImpl extends ActivitySummaryHistoryBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29930z = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29931v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29932w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final View f29933x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f29934y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.btn_summary_history_back, 11);
        sparseIntArray.put(R.id.toolbar_summary_history_title, 12);
        sparseIntArray.put(R.id.btn_summary_edit_close, 13);
        sparseIntArray.put(R.id.refresh_layout_summary_history, 14);
        sparseIntArray.put(R.id.btn_delete_summary, 15);
    }

    public ActivitySummaryHistoryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f29930z, A));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29934y |= 1;
        }
        return true;
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29934y |= 32;
        }
        return true;
    }

    private boolean h(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29934y |= 8;
        }
        return true;
    }

    private boolean i(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29934y |= 2;
        }
        return true;
    }

    private boolean j(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29934y |= 16;
        }
        return true;
    }

    private boolean l(MutableLiveData<Integer> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29934y |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivitySummaryHistoryBinding
    public void d(@Nullable SummaryHistoryViewModel summaryHistoryViewModel) {
        this.f29929s = summaryHistoryViewModel;
        synchronized (this) {
            this.f29934y |= 64;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0111  */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 596
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivitySummaryHistoryBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29934y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29934y = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return i((MutableLiveData) obj, i12);
        }
        if (i11 == 2) {
            return l((MutableLiveData) obj, i12);
        }
        if (i11 == 3) {
            return h((LiveData) obj, i12);
        }
        if (i11 == 4) {
            return j((MutableLiveData) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return f((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((SummaryHistoryViewModel) obj);
        return true;
    }

    private ActivitySummaryHistoryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (LinearLayout) objArr[15], (TextView) objArr[2], (ImageView) objArr[13], (ImageView) objArr[5], (ImageView) objArr[11], (ImageView) objArr[9], (RecyclerView) objArr[7], (TPSmartRefreshLayout) objArr[14], (ConstraintLayout) objArr[3], (TextView) objArr[4], (ConstraintLayout) objArr[1], (TextView) objArr[12], (TextView) objArr[6]);
        this.f29934y = -1L;
        this.f29917b.setTag(null);
        this.f29919d.setTag(null);
        this.f29921f.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29931v = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[10];
        this.f29932w = constraintLayout2;
        constraintLayout2.setTag(null);
        View view2 = (View) objArr[8];
        this.f29933x = view2;
        view2.setTag(null);
        this.f29922g.setTag(null);
        this.f29924k.setTag(null);
        this.f29925o.setTag(null);
        this.f29926p.setTag(null);
        this.f29928r.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
