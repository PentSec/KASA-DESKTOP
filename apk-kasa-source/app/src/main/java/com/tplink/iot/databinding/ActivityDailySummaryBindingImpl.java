package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.dailysummary.viewmodel.DailySummaryViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import eq.SummaryItem;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDailySummaryBindingImpl extends ActivityDailySummaryBinding {

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26292p1 = null;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26293v1;

    @NonNull
    private final ConstraintLayout X;

    @NonNull
    private final Group Y;

    @NonNull
    private final TextView Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    private final TextView f26294b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private long f26295i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    private final Group f26296p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26293v1 = sparseIntArray;
        sparseIntArray.put(R.id.toolbar_daily_summary, 20);
        sparseIntArray.put(R.id.btn_daily_summary_back, 21);
        sparseIntArray.put(R.id.toolbar_daily_summary_title, 22);
        sparseIntArray.put(R.id.btn_summary_question, 23);
        sparseIntArray.put(R.id.refresh_layout_summary_home, 24);
        sparseIntArray.put(R.id.iv_no_video, 25);
        sparseIntArray.put(R.id.guideline_horizontal, 26);
        sparseIntArray.put(R.id.iv_summary_create_failed_tips, 27);
        sparseIntArray.put(R.id.tv_summary_create_failed_tips, 28);
        sparseIntArray.put(R.id.tv_info_create_summary, 29);
        sparseIntArray.put(R.id.iv_summary_empty_list, 30);
        sparseIntArray.put(R.id.tv_summary_empty_list, 31);
    }

    public ActivityDailySummaryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 32, f26292p1, f26293v1));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26295i1 |= 32;
        }
        return true;
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26295i1 |= 1;
        }
        return true;
    }

    private boolean h(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26295i1 |= 8;
        }
        return true;
    }

    private boolean i(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26295i1 |= 64;
        }
        return true;
    }

    private boolean j(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26295i1 |= 4;
        }
        return true;
    }

    private boolean l(LiveData<SummaryItem> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26295i1 |= 2;
        }
        return true;
    }

    private boolean m(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26295i1 |= 16;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityDailySummaryBinding
    public void d(@Nullable DailySummaryViewModel dailySummaryViewModel) {
        this.W = dailySummaryViewModel;
        synchronized (this) {
            this.f26295i1 |= 128;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0195 A[PHI: r2
  0x0195: PHI (r2v13 long) = (r2v12 long), (r2v21 long) binds: [B:95:0x0162, B:109:0x018f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f2 A[PHI: r2
  0x01f2: PHI (r2v15 long) = (r2v14 long), (r2v19 long) binds: [B:123:0x01bc, B:137:0x01ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:215:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0164  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityDailySummaryBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26295i1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26295i1 = 256L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return f((MutableLiveData) obj, i12);
            case 1:
                return l((LiveData) obj, i12);
            case 2:
                return j((LiveData) obj, i12);
            case 3:
                return h((LiveData) obj, i12);
            case 4:
                return m((LiveData) obj, i12);
            case 5:
                return e((MutableLiveData) obj, i12);
            case 6:
                return i((LiveData) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((DailySummaryViewModel) obj);
        return true;
    }

    private ActivityDailySummaryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 7, (TextView) objArr[11], (TextView) objArr[13], (TextView) objArr[12], (ImageView) objArr[21], (ImageView) objArr[7], (TextView) objArr[17], (ImageView) objArr[23], (ImageView) objArr[1], (CardView) objArr[3], (Barrier) objArr[26], (ImageView) objArr[6], (ImageView) objArr[25], (ImageView) objArr[27], (ImageView) objArr[30], (ConstraintLayout) objArr[16], (ConstraintLayout) objArr[4], (RecyclerView) objArr[18], (TPSmartRefreshLayout) objArr[24], (ConstraintLayout) objArr[20], (TextView) objArr[22], (TextView) objArr[9], (TextView) objArr[8], (TextView) objArr[29], (TextView) objArr[15], (TextView) objArr[28], (TextView) objArr[31], (TextView) objArr[2]);
        this.f26295i1 = -1L;
        this.f26273a.setTag(null);
        this.f26274b.setTag(null);
        this.f26275c.setTag(null);
        this.f26277e.setTag(null);
        this.f26278f.setTag(null);
        this.f26280i.setTag(null);
        this.f26281k.setTag(null);
        this.f26283p.setTag(null);
        this.f26287v.setTag(null);
        this.f26288w.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.X = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[10];
        this.Y = group;
        group.setTag(null);
        TextView textView = (TextView) objArr[14];
        this.Z = textView;
        textView.setTag(null);
        Group group2 = (Group) objArr[19];
        this.f26296p0 = group2;
        group2.setTag(null);
        TextView textView2 = (TextView) objArr[5];
        this.f26294b1 = textView2;
        textView2.setTag(null);
        this.f26289x.setTag(null);
        this.B.setTag(null);
        this.H.setTag(null);
        this.L.setTag(null);
        this.Q.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
