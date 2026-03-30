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
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.dailysummary.network.bean.common.SummaryImage;
import com.tplink.iot.dailysummary.view.adapter.a;
import com.tplink.iot.dailysummary.view.adapter.s;
import com.tplink.iot.dailysummary.viewmodel.DailySummaryViewModel;
import com.tplink.kasa_android.R;
import eq.SummaryItem;

/* JADX INFO: loaded from: classes4.dex */
public class ItemSummaryHomeBindingImpl extends ItemSummaryHomeBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts L = null;

    @Nullable
    private static final SparseIntArray M;

    @NonNull
    private final CardView A;

    @NonNull
    private final View B;

    @NonNull
    private final Group H;
    private long I;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final CardView f36797x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final ImageView f36798y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final TextView f36799z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.layout_summary_item, 14);
        sparseIntArray.put(R.id.card_daily_summary_thumbnail, 15);
        sparseIntArray.put(R.id.tv_summary_create_failed_tips, 16);
        sparseIntArray.put(R.id.iv_summary_create_failed_tips, 17);
        sparseIntArray.put(R.id.btn_summary_list_item_retry, 18);
        sparseIntArray.put(R.id.guideline_vertical, 19);
    }

    public ItemSummaryHomeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, L, M));
    }

    @Override // com.tplink.iot.databinding.ItemSummaryHomeBinding
    public void d(@Nullable SummaryItem summaryItem) {
        this.f36796w = summaryItem;
        synchronized (this) {
            this.I |= 1;
        }
        notifyPropertyChanged(BR.summary);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ItemSummaryHomeBinding
    public void e(@Nullable DailySummaryViewModel dailySummaryViewModel) {
        this.f36795v = dailySummaryViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        String str;
        Integer numG;
        String str2;
        String str3;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z11;
        boolean z12;
        int momentsNum;
        int i18;
        int i19;
        int i21;
        String date;
        SummaryImage thumbnail;
        String strE;
        boolean allStrategy;
        int status;
        int iM;
        int iH;
        boolean zC;
        int iB;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.I;
            this.I = 0L;
        }
        SummaryItem summaryItem = this.f36796w;
        long j14 = j11 & 5;
        if (j14 != 0) {
            if (summaryItem != null) {
                allStrategy = summaryItem.getAllStrategy();
                date = summaryItem.getDate();
                iM = summaryItem.m();
                thumbnail = summaryItem.getThumbnail();
                strE = summaryItem.e();
                iH = summaryItem.h();
                numG = summaryItem.g();
                zC = summaryItem.c();
                iB = summaryItem.b();
                momentsNum = summaryItem.getMomentsNum();
                status = summaryItem.getStatus();
            } else {
                date = null;
                thumbnail = null;
                strE = null;
                numG = null;
                allStrategy = false;
                status = 0;
                iM = 0;
                iH = 0;
                zC = false;
                iB = 0;
                momentsNum = 0;
            }
            if (j14 != 0) {
                j11 |= allStrategy ? PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : 512L;
            }
            if ((j11 & 5) != 0) {
                j11 |= zC ? 64L : 32L;
            }
            String string = this.f36799z.getResources().getString(allStrategy ? R.string.daily_summary_video_combination_all : R.string.daily_summary_video_combination_smart);
            boolean z13 = thumbnail == null;
            int i22 = zC ? 0 : 8;
            z12 = status == 0;
            boolean z14 = status == -1;
            boolean z15 = status == 1;
            if ((j11 & 5) != 0) {
                if (z13) {
                    j12 = j11 | 16;
                    j13 = PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
                } else {
                    j12 = j11 | 8;
                    j13 = PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
                }
                j11 = j12 | j13;
            }
            if ((j11 & 5) != 0) {
                j11 |= z12 ? 256L : 128L;
            }
            if ((j11 & 5) != 0) {
                j11 |= z14 ? 16384L : 8192L;
            }
            if ((j11 & 5) != 0) {
                j11 |= z15 ? PlaybackStateCompat.ACTION_SET_REPEAT_MODE : PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
            }
            int i23 = z13 ? 8 : 0;
            i11 = z13 ? 0 : 8;
            int i24 = z14 ? 0 : 8;
            int i25 = z15 ? 0 : 8;
            i14 = iM;
            i16 = i22;
            i18 = iH;
            z11 = z15;
            i17 = i24;
            i13 = i23;
            str = string;
            str3 = date;
            i15 = iB;
            i12 = i25;
            str2 = strE;
        } else {
            str = null;
            numG = null;
            str2 = null;
            str3 = null;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
            i17 = 0;
            z11 = false;
            z12 = false;
            momentsNum = 0;
            i18 = 0;
        }
        long j15 = j11 & 5;
        if (j15 != 0) {
            boolean z16 = z12 ? true : z11;
            if (j15 != 0) {
                j11 |= z16 ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
            }
            int i26 = z16 ? 0 : 8;
            i19 = i17;
            i21 = i26;
        } else {
            i19 = i17;
            i21 = 0;
        }
        if ((j11 & 5) != 0) {
            this.f36781a.setVisibility(i15);
            this.f36782b.setVisibility(i16);
            this.f36784d.setVisibility(i14);
            this.f36787g.setVisibility(i13);
            a.b(this.f36787g, summaryItem);
            this.f36798y.setVisibility(i11);
            TextViewBindingAdapter.setText(this.f36799z, str);
            this.A.setVisibility(i12);
            this.B.setVisibility(i21);
            this.H.setVisibility(i19);
            s.b(this.f36790o, str3);
            s.c(this.f36791p, momentsNum);
            TextViewBindingAdapter.setText(this.f36792q, str2);
            this.f36792q.setVisibility(i14);
            s.d(this.f36794s, numG);
            this.f36794s.setVisibility(i18);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.I != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.I = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (199 == i11) {
            d((SummaryItem) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((DailySummaryViewModel) obj);
        }
        return true;
    }

    private ItemSummaryHomeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[11], (TextView) objArr[10], (TextView) objArr[18], (TextView) objArr[12], (CardView) objArr[15], (Guideline) objArr[19], (ImageView) objArr[1], (ImageView) objArr[17], (ConstraintLayout) objArr[14], (TextView) objArr[7], (TextView) objArr[8], (TextView) objArr[5], (TextView) objArr[16], (TextView) objArr[13]);
        this.I = -1L;
        this.f36781a.setTag(null);
        this.f36782b.setTag(null);
        this.f36784d.setTag(null);
        this.f36787g.setTag(null);
        CardView cardView = (CardView) objArr[0];
        this.f36797x = cardView;
        cardView.setTag(null);
        ImageView imageView = (ImageView) objArr[2];
        this.f36798y = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.f36799z = textView;
        textView.setTag(null);
        CardView cardView2 = (CardView) objArr[4];
        this.A = cardView2;
        cardView2.setTag(null);
        View view2 = (View) objArr[6];
        this.B = view2;
        view2.setTag(null);
        Group group = (Group) objArr[9];
        this.H = group;
        group.setTag(null);
        this.f36790o.setTag(null);
        this.f36791p.setTag(null);
        this.f36792q.setTag(null);
        this.f36794s.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
