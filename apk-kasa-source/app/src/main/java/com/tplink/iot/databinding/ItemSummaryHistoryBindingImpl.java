package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.dailysummary.network.bean.common.SummaryImage;
import com.tplink.iot.dailysummary.view.adapter.a;
import com.tplink.iot.dailysummary.view.adapter.s;
import com.tplink.iot.dailysummary.viewmodel.SummaryHistoryViewModel;
import com.tplink.kasa_android.R;
import eq.SummaryItem;

/* JADX INFO: loaded from: classes4.dex */
public class ItemSummaryHistoryBindingImpl extends ItemSummaryHistoryBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts M = null;

    @Nullable
    private static final SparseIntArray P;

    @NonNull
    private final ImageView A;

    @NonNull
    private final TextView B;

    @NonNull
    private final CardView H;

    @NonNull
    private final View I;
    private long L;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36779y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final Group f36780z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.summary_content, 15);
        sparseIntArray.put(R.id.card_daily_summary_thumbnail, 16);
        sparseIntArray.put(R.id.tv_summary_create_failed_tips, 17);
        sparseIntArray.put(R.id.iv_summary_create_failed_tips, 18);
        sparseIntArray.put(R.id.btn_summary_list_item_retry, 19);
        sparseIntArray.put(R.id.guideline_vertical, 20);
    }

    public ItemSummaryHistoryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 21, M, P));
    }

    @Override // com.tplink.iot.databinding.ItemSummaryHistoryBinding
    public void d(@Nullable SummaryItem summaryItem) {
        this.f36778x = summaryItem;
        synchronized (this) {
            this.L |= 1;
        }
        notifyPropertyChanged(BR.summary);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ItemSummaryHistoryBinding
    public void e(@Nullable SummaryHistoryViewModel summaryHistoryViewModel) {
        this.f36777w = summaryHistoryViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        Drawable drawable;
        String str;
        Integer numG;
        String str2;
        String str3;
        boolean z11;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z12;
        int i18;
        int i19;
        int i21;
        int i22;
        String date;
        SummaryImage thumbnail;
        String strE;
        boolean allStrategy;
        int status;
        int iM;
        int iH;
        boolean zC;
        int iB;
        boolean deletable;
        int momentsNum;
        boolean choosed;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.L;
            this.L = 0L;
        }
        SummaryItem summaryItem = this.f36778x;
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
                deletable = summaryItem.getDeletable();
                momentsNum = summaryItem.getMomentsNum();
                choosed = summaryItem.getChoosed();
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
                deletable = false;
                momentsNum = 0;
                choosed = false;
            }
            if (j14 != 0) {
                j11 |= allStrategy ? 16384L : 8192L;
            }
            if ((j11 & 5) != 0) {
                j11 |= zC ? PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : 512L;
            }
            if ((j11 & 5) != 0) {
                j11 |= deletable ? 16L : 8L;
            }
            if ((j11 & 5) != 0) {
                j11 |= choosed ? 256L : 128L;
            }
            String string = this.B.getResources().getString(allStrategy ? R.string.daily_summary_video_combination_all : R.string.daily_summary_video_combination_smart);
            boolean z13 = thumbnail == null;
            int i23 = zC ? 0 : 8;
            int i24 = deletable ? 0 : 8;
            drawable = choosed ? AppCompatResources.getDrawable(this.f36770k.getContext(), 2131235903) : AppCompatResources.getDrawable(this.f36770k.getContext(), 2131235889);
            z11 = status == 0;
            boolean z14 = status == -1;
            boolean z15 = status == 1;
            if ((j11 & 5) != 0) {
                if (z13) {
                    j12 = j11 | 64;
                    j13 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                } else {
                    j12 = j11 | 32;
                    j13 = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
                }
                j11 = j12 | j13;
            }
            if ((j11 & 5) != 0) {
                j11 |= z11 ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
            }
            if ((j11 & 5) != 0) {
                j11 |= z14 ? PlaybackStateCompat.ACTION_SET_REPEAT_MODE : PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
            }
            if ((j11 & 5) != 0) {
                j11 |= z15 ? PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED : PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
            }
            int i25 = z13 ? 8 : 0;
            i11 = z13 ? 0 : 8;
            int i26 = z14 ? 0 : 8;
            i12 = iM;
            i16 = i23;
            i18 = iH;
            i19 = momentsNum;
            i21 = z15 ? 0 : 8;
            z12 = z15;
            i17 = i26;
            i14 = iB;
            str = string;
            str3 = date;
            i15 = i24;
            i13 = i25;
            str2 = strE;
        } else {
            drawable = null;
            str = null;
            numG = null;
            str2 = null;
            str3 = null;
            z11 = false;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
            i17 = 0;
            z12 = false;
            i18 = 0;
            i19 = 0;
            i21 = 0;
        }
        long j15 = j11 & 5;
        if (j15 != 0) {
            boolean z16 = z11 ? true : z12;
            if (j15 != 0) {
                j11 |= z16 ? PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH : PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
            }
            i22 = z16 ? 0 : 8;
        } else {
            i22 = 0;
        }
        if ((j11 & 5) != 0) {
            this.f36762a.setVisibility(i14);
            this.f36763b.setVisibility(i16);
            this.f36765d.setVisibility(i12);
            this.f36768g.setVisibility(i13);
            a.b(this.f36768g, summaryItem);
            ImageViewBindingAdapter.setImageDrawable(this.f36770k, drawable);
            this.f36770k.setVisibility(i15);
            this.f36780z.setVisibility(i17);
            this.A.setVisibility(i11);
            TextViewBindingAdapter.setText(this.B, str);
            this.H.setVisibility(i21);
            this.I.setVisibility(i22);
            s.b(this.f36772p, str3);
            s.c(this.f36773q, i19);
            TextViewBindingAdapter.setText(this.f36774r, str2);
            this.f36774r.setVisibility(i12);
            s.d(this.f36776v, numG);
            this.f36776v.setVisibility(i18);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.L != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.L = 4L;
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
            e((SummaryHistoryViewModel) obj);
        }
        return true;
    }

    private ItemSummaryHistoryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[12], (TextView) objArr[11], (TextView) objArr[19], (TextView) objArr[13], (CardView) objArr[16], (Guideline) objArr[20], (ImageView) objArr[1], (ImageView) objArr[18], (ImageView) objArr[7], (CardView) objArr[15], (TextView) objArr[8], (TextView) objArr[9], (TextView) objArr[5], (TextView) objArr[17], (TextView) objArr[14]);
        this.L = -1L;
        this.f36762a.setTag(null);
        this.f36763b.setTag(null);
        this.f36765d.setTag(null);
        this.f36768g.setTag(null);
        this.f36770k.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36779y = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[10];
        this.f36780z = group;
        group.setTag(null);
        ImageView imageView = (ImageView) objArr[2];
        this.A = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.B = textView;
        textView.setTag(null);
        CardView cardView = (CardView) objArr[4];
        this.H = cardView;
        cardView.setTag(null);
        View view2 = (View) objArr[6];
        this.I = view2;
        view2.setTag(null);
        this.f36772p.setTag(null);
        this.f36773q.setTag(null);
        this.f36774r.setTag(null);
        this.f36776v.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
