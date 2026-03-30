package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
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
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.calendar.WeekdayView;
import com.tplink.libbaseui.base.widget.calendar.scrollCalendar.ScrollCalendar;
import eq.SummaryItem;
import eq.SummaryPlayerThumbnail;
import java.util.ArrayList;
import java.util.LinkedList;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySummaryPlayBindingLandImpl extends ActivitySummaryPlayBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29975s4 = null;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29976t4;

    @NonNull
    private final ConstraintLayout V2;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29977m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    @NonNull
    private final Group f29978n4;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f29979o4;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29980p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f29981p4;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private long f29982q4;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private long f29983r4;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    @NonNull
    private final ImageView f29984v3;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29976t4 = sparseIntArray;
        sparseIntArray.put(R.id.btn_summary_toolbar_back_full, 25);
        sparseIntArray.put(R.id.btn_summary_toolbar_download, 26);
        sparseIntArray.put(R.id.btn_summary_toolbar_calendar, 27);
        sparseIntArray.put(R.id.btn_summary_toolbar_share, 28);
        sparseIntArray.put(R.id.layout_summary_data_selector_calendar, 29);
        sparseIntArray.put(R.id.btn_summary_date_selector_last_month, 30);
        sparseIntArray.put(R.id.view_summary_date_selector_weekday, 31);
        sparseIntArray.put(R.id.layout_summary_data_selector_scroll_calendar, 32);
        sparseIntArray.put(R.id.btn_summary_player_float_indicator, 33);
        sparseIntArray.put(R.id.iv_tap_refresh, 34);
        sparseIntArray.put(R.id.tv_tap_refresh, 35);
        sparseIntArray.put(R.id.iv_player_no_recording, 36);
        sparseIntArray.put(R.id.btn_player_view_other_date, 37);
        sparseIntArray.put(R.id.tv_player_create_failed, 38);
    }

    public ActivitySummaryPlayBindingLandImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 39, f29975s4, f29976t4));
    }

    private boolean A(MutableLiveData<ArrayList<Long>> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean B(MutableLiveData<Long> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= 128;
        }
        return true;
    }

    private boolean F(MutableLiveData<SummaryItem> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        return true;
    }

    private boolean G(MutableLiveData<LinkedList<SummaryPlayerThumbnail>> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= 64;
        }
        return true;
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= 32;
        }
        return true;
    }

    private boolean i(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= 16384;
        }
        return true;
    }

    private boolean j(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= 1;
        }
        return true;
    }

    private boolean l(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= 16;
        }
        return true;
    }

    private boolean m(MutableLiveData<Long> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean o(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= 256;
        }
        return true;
    }

    private boolean p(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= 4;
        }
        return true;
    }

    private boolean q(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= 8;
        }
        return true;
    }

    private boolean s(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean t(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= 512;
        }
        return true;
    }

    private boolean u(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean v(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean w(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= 8192;
        }
        return true;
    }

    private boolean x(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= 2;
        }
        return true;
    }

    private boolean y(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29982q4 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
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
            this.f29982q4 |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        notifyPropertyChanged(BR.onTimeChangedListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivitySummaryPlayBinding
    public void e(@Nullable SummaryPlayViewModel summaryPlayViewModel) {
        this.f29962x2 = summaryPlayViewModel;
        synchronized (this) {
            this.f29982q4 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x068a A[PHI: r2
  0x068a: PHI (r2v3 long) = (r2v2 long), (r2v38 long) binds: [B:357:0x066d, B:365:0x0684] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x06a7 A[PHI: r2
  0x06a7: PHI (r2v5 long) = (r2v4 long), (r2v36 long) binds: [B:370:0x0691, B:378:0x06a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:384:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x06eb A[PHI: r2
  0x06eb: PHI (r2v8 long) = (r2v7 long), (r2v33 long) binds: [B:394:0x06d1, B:402:0x06e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0765 A[PHI: r2
  0x0765: PHI (r2v14 long) = (r2v13 long), (r2v31 long) binds: [B:432:0x074c, B:441:0x075f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x07e9  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0826 A[PHI: r2
  0x0826: PHI (r2v18 long) = (r2v17 long), (r2v25 long) binds: [B:491:0x080d, B:500:0x0820] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:506:0x082f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0857  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x08a6  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x08c2  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0921  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x092e  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x093b  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0946  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x0964  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0973  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x0982  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0991  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x099e  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x09bf  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x09ce  */
    /* JADX WARN: Removed duplicated region for block: B:596:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017a  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 2521
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivitySummaryPlayBindingLandImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f29982q4 == 0 && this.f29983r4 == 0) {
                return false;
            }
            return true;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29982q4 = PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
            this.f29983r4 = 0L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return j((LiveData) obj, i12);
            case 1:
                return x((LiveData) obj, i12);
            case 2:
                return p((MutableLiveData) obj, i12);
            case 3:
                return q((MutableLiveData) obj, i12);
            case 4:
                return l((MutableLiveData) obj, i12);
            case 5:
                return h((MutableLiveData) obj, i12);
            case 6:
                return f((MutableLiveData) obj, i12);
            case 7:
                return B((MutableLiveData) obj, i12);
            case 8:
                return o((MutableLiveData) obj, i12);
            case 9:
                return t((MutableLiveData) obj, i12);
            case 10:
                return y((MutableLiveData) obj, i12);
            case 11:
                return G((MutableLiveData) obj, i12);
            case 12:
                return s((MutableLiveData) obj, i12);
            case 13:
                return w((MutableLiveData) obj, i12);
            case 14:
                return i((MutableLiveData) obj, i12);
            case 15:
                return u((MutableLiveData) obj, i12);
            case 16:
                return m((MutableLiveData) obj, i12);
            case 17:
                return v((MutableLiveData) obj, i12);
            case 18:
                return A((MutableLiveData) obj, i12);
            case 19:
                return F((MutableLiveData) obj, i12);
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

    private ActivitySummaryPlayBindingLandImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 20, (LottieAnimationView) objArr[16], (TextView) objArr[23], (TextView) objArr[20], (TextView) objArr[22], (TextView) objArr[37], (ImageView) objArr[30], (ImageView) objArr[10], (TextView) objArr[11], (CardView) objArr[14], (ImageView) objArr[33], null, (ImageView) objArr[25], (ImageView) objArr[27], null, (ImageView) objArr[26], null, (ImageView) objArr[4], (ImageView) objArr[3], (ImageView) objArr[28], (ConstraintLayout) objArr[17], (TextView) objArr[5], null, (ImageView) objArr[36], null, (ImageView) objArr[34], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[29], (ScrollCalendar) objArr[32], null, null, (ConstraintLayout) objArr[2], (ConstraintLayout) objArr[0], null, (SummaryTimeAxisLayout) objArr[7], (PlayerView) objArr[15], null, (TextView) objArr[6], (TextView) objArr[38], (TextView) objArr[19], (TextView) objArr[9], (TextView) objArr[35], null, (TextView) objArr[24], (WeekdayView) objArr[31]);
        this.f29982q4 = -1L;
        this.f29983r4 = -1L;
        this.f29935a.setTag(null);
        this.f29936b.setTag(null);
        this.f29939c.setTag(null);
        this.f29940d.setTag(null);
        this.f29943g.setTag(null);
        this.f29944i.setTag(null);
        this.f29947k.setTag(null);
        this.f29960x.setTag(null);
        this.f29963y.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.P.setTag(null);
        this.Z.setTag(null);
        this.f29950p0.setTag(null);
        this.f29945i1.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.V2 = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[12];
        this.f29980p3 = constraintLayout2;
        constraintLayout2.setTag(null);
        ImageView imageView = (ImageView) objArr[13];
        this.f29984v3 = imageView;
        imageView.setTag(null);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArr[18];
        this.f29977m4 = constraintLayout3;
        constraintLayout3.setTag(null);
        Group group = (Group) objArr[21];
        this.f29978n4 = group;
        group.setTag(null);
        this.f29951p1.setTag(null);
        this.f29961x1.setTag(null);
        this.M1.setTag(null);
        this.V1.setTag(null);
        this.f29952p2.setTag(null);
        setRootTag(view);
        this.f29979o4 = new a(this, 1);
        this.f29981p4 = new a(this, 2);
        invalidateAll();
    }
}
