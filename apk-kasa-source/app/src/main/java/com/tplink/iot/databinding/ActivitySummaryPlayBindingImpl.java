package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.ui.PlayerView;
import com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel;
import com.tplink.iot.dailysummary.widget.SummaryTimeAxisLayout;
import com.tplink.iot.widget.calendar.TPCalendarView;
import com.tplink.kasa_android.R;
import eq.SummaryItem;
import eq.SummaryPlayerThumbnail;
import java.util.ArrayList;
import java.util.LinkedList;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySummaryPlayBindingImpl extends ActivitySummaryPlayBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29967q4 = null;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29968r4;

    @NonNull
    private final ConstraintLayout V2;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    @NonNull
    private final Group f29969m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f29970n4;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f29971o4;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    @NonNull
    private final TextView f29972p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private long f29973p4;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29974v3;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29968r4 = sparseIntArray;
        sparseIntArray.put(R.id.layout_summary_player_top_toolbar, 25);
        sparseIntArray.put(R.id.btn_summary_toolbar_back, 26);
        sparseIntArray.put(R.id.layout_summary_player_bottom_toolbar, 27);
        sparseIntArray.put(R.id.layout_summary_player, 28);
        sparseIntArray.put(R.id.iv_player_no_recording, 29);
        sparseIntArray.put(R.id.tv_player_create_failed, 30);
        sparseIntArray.put(R.id.calendar_summary_player_portrait, 31);
    }

    public ActivitySummaryPlayBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 32, f29967q4, f29968r4));
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= 32;
        }
        return true;
    }

    private boolean h(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean i(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= 1;
        }
        return true;
    }

    private boolean j(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= 16;
        }
        return true;
    }

    private boolean l(MutableLiveData<Long> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= 8192;
        }
        return true;
    }

    private boolean m(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= 128;
        }
        return true;
    }

    private boolean o(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= 4;
        }
        return true;
    }

    private boolean p(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= 8;
        }
        return true;
    }

    private boolean q(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean s(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= 256;
        }
        return true;
    }

    private boolean t(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= 2;
        }
        return true;
    }

    private boolean u(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= 512;
        }
        return true;
    }

    private boolean v(MutableLiveData<ArrayList<Long>> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= 16384;
        }
        return true;
    }

    private boolean w(MutableLiveData<Long> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= 64;
        }
        return true;
    }

    private boolean x(MutableLiveData<SummaryItem> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean y(MutableLiveData<LinkedList<SummaryPlayerThumbnail>> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29973p4 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            SummaryPlayViewModel summaryPlayViewModel = this.f29962x2;
            if (summaryPlayViewModel != null) {
                summaryPlayViewModel.M2();
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        SummaryPlayViewModel summaryPlayViewModel2 = this.f29962x2;
        if (summaryPlayViewModel2 != null) {
            summaryPlayViewModel2.y2();
        }
    }

    @Override // com.tplink.iot.databinding.ActivitySummaryPlayBinding
    public void d(@Nullable SummaryTimeAxisLayout.b bVar) {
        this.f29965y2 = bVar;
        synchronized (this) {
            this.f29973p4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.onTimeChangedListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivitySummaryPlayBinding
    public void e(@Nullable SummaryPlayViewModel summaryPlayViewModel) {
        this.f29962x2 = summaryPlayViewModel;
        synchronized (this) {
            this.f29973p4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0504 A[PHI: r2
  0x0504: PHI (r2v3 long) = (r2v2 long), (r2v41 long) binds: [B:276:0x04ec, B:284:0x04ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0597 A[PHI: r2
  0x0597: PHI (r2v7 long) = (r2v6 long), (r2v36 long) binds: [B:321:0x0577, B:330:0x0591] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x06aa A[PHI: r2
  0x06aa: PHI (r2v11 long) = (r2v10 long), (r2v27 long) binds: [B:394:0x0690, B:403:0x06a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x06ca A[PHI: r2
  0x06ca: PHI (r2v13 long) = (r2v12 long), (r2v25 long) binds: [B:408:0x06b1, B:417:0x06c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x07e3  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0822  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0857  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x08ab  */
    /* JADX WARN: Removed duplicated region for block: B:531:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0175  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 2230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivitySummaryPlayBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29973p4 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29973p4 = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return i((LiveData) obj, i12);
            case 1:
                return t((LiveData) obj, i12);
            case 2:
                return o((MutableLiveData) obj, i12);
            case 3:
                return p((MutableLiveData) obj, i12);
            case 4:
                return j((MutableLiveData) obj, i12);
            case 5:
                return f((MutableLiveData) obj, i12);
            case 6:
                return w((MutableLiveData) obj, i12);
            case 7:
                return m((MutableLiveData) obj, i12);
            case 8:
                return s((MutableLiveData) obj, i12);
            case 9:
                return u((MutableLiveData) obj, i12);
            case 10:
                return y((MutableLiveData) obj, i12);
            case 11:
                return q((MutableLiveData) obj, i12);
            case 12:
                return h((LiveData) obj, i12);
            case 13:
                return l((MutableLiveData) obj, i12);
            case 14:
                return v((MutableLiveData) obj, i12);
            case 15:
                return x((MutableLiveData) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (154 == i11) {
            d((SummaryTimeAxisLayout.b) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((SummaryPlayViewModel) obj);
        }
        return true;
    }

    private ActivitySummaryPlayBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 16, (LottieAnimationView) objArr[9], (TextView) objArr[18], (TextView) objArr[15], (TextView) objArr[17], null, null, null, null, null, null, (ImageView) objArr[26], null, null, (ImageView) objArr[4], (ImageView) objArr[2], (ImageView) objArr[7], (ImageView) objArr[5], (ImageView) objArr[3], (ImageView) objArr[6], (ConstraintLayout) objArr[10], (TextView) objArr[22], (TPCalendarView) objArr[31], (ImageView) objArr[29], (ImageView) objArr[20], (ImageView) objArr[11], null, null, null, (ConstraintLayout) objArr[28], (LinearLayout) objArr[27], null, null, (ConstraintLayout) objArr[25], (SummaryTimeAxisLayout) objArr[21], (PlayerView) objArr[8], (TextView) objArr[23], (TextView) objArr[19], (TextView) objArr[30], (TextView) objArr[14], null, (TextView) objArr[12], (TextView) objArr[24], null, null);
        this.f29973p4 = -1L;
        this.f29935a.setTag(null);
        this.f29936b.setTag(null);
        this.f29939c.setTag(null);
        this.f29940d.setTag(null);
        this.f29955s.setTag(null);
        this.f29956v.setTag(null);
        this.f29959w.setTag(null);
        this.f29960x.setTag(null);
        this.f29963y.setTag(null);
        this.f29966z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.f29945i1.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.V2 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.f29972p3 = textView;
        textView.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[13];
        this.f29974v3 = constraintLayout2;
        constraintLayout2.setTag(null);
        Group group = (Group) objArr[16];
        this.f29969m4 = group;
        group.setTag(null);
        this.f29951p1.setTag(null);
        this.f29957v1.setTag(null);
        this.f29961x1.setTag(null);
        this.M1.setTag(null);
        this.f29938b2.setTag(null);
        this.f29946i2.setTag(null);
        setRootTag(view);
        this.f29970n4 = new a(this, 2);
        this.f29971o4 = new a(this, 1);
        invalidateAll();
    }
}
