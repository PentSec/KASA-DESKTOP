package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.tplink.iot.base.BaseAdapter;
import com.tplink.iot.databinding.FragmentBillCustomizePeriodKasaStyleBinding;
import com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.SeasonConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.TimeOfUseConfig;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: BillCustomizePeriodKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b*\u00014\u0018\u0000 c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004defgB\u0007¢\u0006\u0004\ba\u0010bJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\u0019\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\u0012\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016R\u0016\u0010\u001e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0017\u0010(\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u00103\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010;\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010*\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010*\u001a\u0004\b>\u0010?R\u001b\u0010B\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\bA\u0010?R\u001b\u0010D\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\bC\u0010,R\u001b\u0010G\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010*\u001a\u0004\bF\u0010,R\u001b\u0010J\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010*\u001a\u0004\bI\u0010,R\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00070K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020P0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010!R\u0016\u0010S\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001dR\u0016\u0010U\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010\u001dR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020V0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010!R\u0018\u0010\\\u001a\u00060YR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010`\u001a\u0004\u0018\u00010]8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006h"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment;", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillBaseFragment;", "Lcom/tplink/iot/databinding/FragmentBillCustomizePeriodKasaStyleBinding;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/SeasonConfig;", "seasonConfig", "Lpf0/j;", "Bf", "", "x", "y", "jf", "validPosition", "", "isSelected", "qf", "tf", "Ze", "billType", "nf", "(Ljava/lang/Integer;)V", "getLayoutId", "kd", "initView", "td", "jd", "Landroid/view/View;", "v", "onClick", "k", "I", "mPosition", "", "o", "Ljava/util/List;", "hours", "Ljava/text/SimpleDateFormat;", "p", "Ljava/text/SimpleDateFormat;", "Ve", "()Ljava/text/SimpleDateFormat;", "sdf", "q", "Lpf0/f;", "De", "()I", "itemHeight", "Ljava/util/Calendar;", "r", "Ljava/util/Calendar;", "re", "()Ljava/util/Calendar;", "calendar", "com/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment$hourAdapter$1", "s", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment$hourAdapter$1;", "hourAdapter", "", "ve", "()F", "configLayoutTranslationY", "Landroid/animation/ObjectAnimator;", "w", "Ye", "()Landroid/animation/ObjectAnimator;", "showAnimator", "xe", "hideAnimator", "Le", "onPeakColor", "z", "Fe", "midPeakColor", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ke", "offPeakColor", "", "B", "Ljava/util/Set;", "selectedPeriodArray", "", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment$a;", "H", "billingPeriod", "prevPosition", "L", "curPosition", "Landroid/graphics/Rect;", "M", "rectList", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment$BillingPeriodsAdapter;", "P", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment$BillingPeriodsAdapter;", "periodsAdapter", "Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "Zc", "()Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "mOnMenuItemClickListener", "<init>", "()V", ExifInterface.LONGITUDE_WEST, "a", "BillingPeriodsAdapter", "BillingPeriodsHolder", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BillCustomizePeriodKasaStyleFragment extends BillBaseFragment<FragmentBillCustomizePeriodKasaStyleBinding> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final pf0.f offPeakColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Set<Integer> selectedPeriodArray;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final List<BillingItemBean> billingPeriod;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private int prevPosition;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private int curPosition;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final List<Rect> rectList;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final BillingPeriodsAdapter periodsAdapter;
    public Map<Integer, View> Q = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> hours;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat sdf;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f itemHeight;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Calendar calendar;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final BillCustomizePeriodKasaStyleFragment$hourAdapter$1 hourAdapter;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f configLayoutTranslationY;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showAnimator;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f hideAnimator;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f onPeakColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f midPeakColor;

    /* JADX INFO: compiled from: BillCustomizePeriodKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001c\u0010\b\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001c\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0014\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0017\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment$BillingPeriodsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment$BillingPeriodsHolder;", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "n", "holder", "position", "Lpf0/j;", "m", "getItemCount", "", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment$a;", "data", "o", "p", "(Ljava/lang/Integer;)V", "", "a", "Ljava/util/List;", "mDataList", "<init>", "(Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class BillingPeriodsAdapter extends RecyclerView.Adapter<BillingPeriodsHolder> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final List<BillingItemBean> mDataList = new ArrayList();

        public BillingPeriodsAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.mDataList.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(BillingPeriodsHolder holder, int i11) {
            kotlin.jvm.internal.j.h(holder, "holder");
            BillingItemBean billingItemBean = this.mDataList.get(i11);
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            layoutParams.height = BillCustomizePeriodKasaStyleFragment.this.De();
            holder.itemView.setLayoutParams(layoutParams);
            if (billingItemBean.getIsSelected()) {
                holder.getShadow().setVisibility(0);
            } else {
                holder.getShadow().setVisibility(8);
            }
            CardView cardView = holder.getCardView();
            int billing = billingItemBean.getBilling();
            cardView.setCardBackgroundColor(billing != 0 ? billing != 2 ? BillCustomizePeriodKasaStyleFragment.this.Fe() : BillCustomizePeriodKasaStyleFragment.this.Le() : BillCustomizePeriodKasaStyleFragment.this.Ke());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public BillingPeriodsHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            kotlin.jvm.internal.j.h(parent, "parent");
            BillCustomizePeriodKasaStyleFragment billCustomizePeriodKasaStyleFragment = BillCustomizePeriodKasaStyleFragment.this;
            View viewInflate = LayoutInflater.from(billCustomizePeriodKasaStyleFragment.Wc()).inflate(R.layout.item_billing_period, parent, false);
            kotlin.jvm.internal.j.g(viewInflate, "from(activity)\n         …ng_period, parent, false)");
            return new BillingPeriodsHolder(billCustomizePeriodKasaStyleFragment, viewInflate);
        }

        public final void o(List<BillingItemBean> data) {
            kotlin.jvm.internal.j.h(data, "data");
            this.mDataList.clear();
            this.mDataList.addAll(data);
            notifyDataSetChanged();
        }

        public final void p(Integer data) {
            Iterator it = BillCustomizePeriodKasaStyleFragment.this.selectedPeriodArray.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                this.mDataList.get(iIntValue).d(false);
                if (data != null) {
                    this.mDataList.get(iIntValue).c(data.intValue());
                }
            }
            BillCustomizePeriodKasaStyleFragment.this.selectedPeriodArray.clear();
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: BillCustomizePeriodKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment$BillingPeriodsHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/cardview/widget/CardView;", "a", "Landroidx/cardview/widget/CardView;", "k", "()Landroidx/cardview/widget/CardView;", "cardView", "Landroid/view/View;", "b", "Landroid/view/View;", "l", "()Landroid/view/View;", "shadow", "itemView", "<init>", "(Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment;Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class BillingPeriodsHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final CardView cardView;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final View shadow;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ BillCustomizePeriodKasaStyleFragment f45167c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BillingPeriodsHolder(BillCustomizePeriodKasaStyleFragment billCustomizePeriodKasaStyleFragment, View itemView) {
            super(itemView);
            kotlin.jvm.internal.j.h(itemView, "itemView");
            this.f45167c = billCustomizePeriodKasaStyleFragment;
            View viewFindViewById = itemView.findViewById(R.id.card_view);
            kotlin.jvm.internal.j.g(viewFindViewById, "itemView.findViewById(R.id.card_view)");
            this.cardView = (CardView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.shadow_view);
            kotlin.jvm.internal.j.g(viewFindViewById2, "itemView.findViewById(R.id.shadow_view)");
            this.shadow = viewFindViewById2;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final CardView getCardView() {
            return this.cardView;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final View getShadow() {
            return this.shadow;
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillCustomizePeriodKasaStyleFragment$a, reason: from toString */
    /* JADX INFO: compiled from: BillCustomizePeriodKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "()I", "c", "(I)V", "billing", "b", "Z", "()Z", "d", "(Z)V", "isSelected", "<init>", "(IZ)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class BillingItemBean {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private int billing;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private boolean isSelected;

        public BillingItemBean(int i11, boolean z11) {
            this.billing = i11;
            this.isSelected = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getBilling() {
            return this.billing;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        public final void c(int i11) {
            this.billing = i11;
        }

        public final void d(boolean z11) {
            this.isSelected = z11;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BillingItemBean)) {
                return false;
            }
            BillingItemBean billingItemBean = (BillingItemBean) other;
            return this.billing == billingItemBean.billing && this.isSelected == billingItemBean.isSelected;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public int hashCode() {
            int iHashCode = Integer.hashCode(this.billing) * 31;
            boolean z11 = this.isSelected;
            ?? r12 = z11;
            if (z11) {
                r12 = 1;
            }
            return iHashCode + r12;
        }

        public String toString() {
            return "BillingItemBean(billing=" + this.billing + ", isSelected=" + this.isSelected + ')';
        }
    }

    /* JADX INFO: compiled from: BillCustomizePeriodKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/kasadevices/tapoplug/view/monitoring/BillCustomizePeriodKasaStyleFragment$c", "Landroid/view/View$OnTouchListener;", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements View.OnTouchListener {
        c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            kotlin.jvm.internal.j.h(v11, "v");
            kotlin.jvm.internal.j.h(event, "event");
            int action = event.getAction();
            if (action == 0) {
                BillCustomizePeriodKasaStyleFragment billCustomizePeriodKasaStyleFragment = BillCustomizePeriodKasaStyleFragment.this;
                billCustomizePeriodKasaStyleFragment.curPosition = billCustomizePeriodKasaStyleFragment.jf((int) event.getX(), (int) event.getY());
                if (BillCustomizePeriodKasaStyleFragment.this.curPosition == -1) {
                    BillCustomizePeriodKasaStyleFragment.this.prevPosition = 0;
                    BillCustomizePeriodKasaStyleFragment.this.curPosition = 0;
                } else {
                    BillCustomizePeriodKasaStyleFragment billCustomizePeriodKasaStyleFragment2 = BillCustomizePeriodKasaStyleFragment.this;
                    billCustomizePeriodKasaStyleFragment2.prevPosition = billCustomizePeriodKasaStyleFragment2.curPosition;
                    if (BillCustomizePeriodKasaStyleFragment.this.selectedPeriodArray.contains(Integer.valueOf(BillCustomizePeriodKasaStyleFragment.this.curPosition))) {
                        BillCustomizePeriodKasaStyleFragment.this.selectedPeriodArray.remove(Integer.valueOf(BillCustomizePeriodKasaStyleFragment.this.curPosition));
                        BillCustomizePeriodKasaStyleFragment billCustomizePeriodKasaStyleFragment3 = BillCustomizePeriodKasaStyleFragment.this;
                        billCustomizePeriodKasaStyleFragment3.qf(billCustomizePeriodKasaStyleFragment3.curPosition, false);
                    } else {
                        BillCustomizePeriodKasaStyleFragment.this.selectedPeriodArray.add(Integer.valueOf(BillCustomizePeriodKasaStyleFragment.this.curPosition));
                        BillCustomizePeriodKasaStyleFragment billCustomizePeriodKasaStyleFragment4 = BillCustomizePeriodKasaStyleFragment.this;
                        billCustomizePeriodKasaStyleFragment4.qf(billCustomizePeriodKasaStyleFragment4.curPosition, true);
                    }
                }
            } else if (action == 1) {
                BillCustomizePeriodKasaStyleFragment.this.curPosition = 0;
                BillCustomizePeriodKasaStyleFragment.this.prevPosition = 0;
                if (!BillCustomizePeriodKasaStyleFragment.this.selectedPeriodArray.isEmpty()) {
                    BillCustomizePeriodKasaStyleFragment.this.tf();
                } else {
                    BillCustomizePeriodKasaStyleFragment.this.Ze();
                }
            } else if (action == 2) {
                BillCustomizePeriodKasaStyleFragment billCustomizePeriodKasaStyleFragment5 = BillCustomizePeriodKasaStyleFragment.this;
                billCustomizePeriodKasaStyleFragment5.curPosition = billCustomizePeriodKasaStyleFragment5.jf((int) event.getX(), (int) event.getY());
                if (BillCustomizePeriodKasaStyleFragment.this.curPosition != -1 && BillCustomizePeriodKasaStyleFragment.this.curPosition != BillCustomizePeriodKasaStyleFragment.this.prevPosition) {
                    if (BillCustomizePeriodKasaStyleFragment.this.selectedPeriodArray.contains(Integer.valueOf(BillCustomizePeriodKasaStyleFragment.this.curPosition))) {
                        BillCustomizePeriodKasaStyleFragment.this.selectedPeriodArray.remove(Integer.valueOf(BillCustomizePeriodKasaStyleFragment.this.curPosition));
                        BillCustomizePeriodKasaStyleFragment billCustomizePeriodKasaStyleFragment6 = BillCustomizePeriodKasaStyleFragment.this;
                        billCustomizePeriodKasaStyleFragment6.qf(billCustomizePeriodKasaStyleFragment6.curPosition, false);
                    } else {
                        BillCustomizePeriodKasaStyleFragment.this.selectedPeriodArray.add(Integer.valueOf(BillCustomizePeriodKasaStyleFragment.this.curPosition));
                        BillCustomizePeriodKasaStyleFragment billCustomizePeriodKasaStyleFragment7 = BillCustomizePeriodKasaStyleFragment.this;
                        billCustomizePeriodKasaStyleFragment7.qf(billCustomizePeriodKasaStyleFragment7.curPosition, true);
                    }
                    BillCustomizePeriodKasaStyleFragment billCustomizePeriodKasaStyleFragment8 = BillCustomizePeriodKasaStyleFragment.this;
                    billCustomizePeriodKasaStyleFragment8.prevPosition = billCustomizePeriodKasaStyleFragment8.curPosition;
                }
            }
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillCustomizePeriodKasaStyleFragment$hourAdapter$1] */
    public BillCustomizePeriodKasaStyleFragment() {
        final ArrayList arrayList = new ArrayList(25);
        for (int i11 = 0; i11 < 25; i11++) {
            arrayList.add(Integer.valueOf(i11));
        }
        this.hours = arrayList;
        this.sdf = new SimpleDateFormat("H:mm");
        this.itemHeight = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillCustomizePeriodKasaStyleFragment$itemHeight$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Integer invoke() {
                return Integer.valueOf((this.this$0.getResources().getDisplayMetrics().heightPixels - a30.d.a(BR.onBoardingViewModel, this.this$0.getContext())) / 25);
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        kotlin.jvm.internal.j.g(calendar, "getInstance().apply {\n  …Calendar.MINUTE, 0)\n    }");
        this.calendar = calendar;
        this.hourAdapter = new BaseAdapter<Integer>(arrayList) { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillCustomizePeriodKasaStyleFragment$hourAdapter$1
            @Override // com.tplink.iot.base.BaseAdapter
            public /* bridge */ /* synthetic */ void m(BaseAdapter.VH vh2, Integer num, int i12) {
                u(vh2, num.intValue(), i12);
            }

            @Override // com.tplink.iot.base.BaseAdapter
            public int o(int viewType) {
                return R.layout.item_billing_period_hour;
            }

            public void u(BaseAdapter.VH holder, int i12, int i13) {
                kotlin.jvm.internal.j.h(holder, "holder");
                ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
                layoutParams.height = this.f45171e.De();
                holder.itemView.setLayoutParams(layoutParams);
                this.f45171e.getCalendar().set(11, i12);
                ((TextView) holder.itemView.findViewById(R.id.tv_hour)).setText(i13 == 24 ? "24:00" : this.f45171e.getSdf().format(this.f45171e.getCalendar().getTime()));
                View view = holder.itemView;
                BillCustomizePeriodKasaStyleFragment billCustomizePeriodKasaStyleFragment = this.f45171e;
                view.layout(view.getLeft(), view.getTop() - (billCustomizePeriodKasaStyleFragment.De() / 2), view.getRight(), view.getBottom() - (billCustomizePeriodKasaStyleFragment.De() / 2));
            }
        };
        this.configLayoutTranslationY = kotlin.b.b(new yf0.a<Float>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillCustomizePeriodKasaStyleFragment$configLayoutTranslationY$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Float invoke() {
                return Float.valueOf(0.0f - a30.d.a(BR.maybeLater, this.this$0.Wc()));
            }
        });
        this.showAnimator = kotlin.b.b(new yf0.a<ObjectAnimator>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillCustomizePeriodKasaStyleFragment$showAnimator$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ObjectAnimator invoke() {
                return ObjectAnimator.ofFloat(this.this$0.getMBinding().f31304f, "translationY", this.this$0.ve(), 0.0f);
            }
        });
        this.hideAnimator = kotlin.b.b(new yf0.a<ObjectAnimator>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillCustomizePeriodKasaStyleFragment$hideAnimator$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ObjectAnimator invoke() {
                return ObjectAnimator.ofFloat(this.this$0.getMBinding().f31304f, "translationY", 0.0f, this.this$0.ve());
            }
        });
        this.onPeakColor = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillCustomizePeriodKasaStyleFragment$onPeakColor$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Integer invoke() {
                return Integer.valueOf(ContextCompat.getColor(this.this$0.Wc(), R.color.color_on_peak));
            }
        });
        this.midPeakColor = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillCustomizePeriodKasaStyleFragment$midPeakColor$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Integer invoke() {
                return Integer.valueOf(ContextCompat.getColor(this.this$0.Wc(), R.color.color_mid_peak));
            }
        });
        this.offPeakColor = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillCustomizePeriodKasaStyleFragment$offPeakColor$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Integer invoke() {
                return Integer.valueOf(ContextCompat.getColor(this.this$0.Wc(), R.color.color_off_peak));
            }
        });
        this.selectedPeriodArray = new LinkedHashSet();
        this.billingPeriod = new ArrayList();
        this.rectList = new ArrayList();
        this.periodsAdapter = new BillingPeriodsAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bf(SeasonConfig seasonConfig) {
        this.billingPeriod.clear();
        for (int i11 = 0; i11 < 24; i11++) {
            List<BillingItemBean> list = this.billingPeriod;
            Integer num = seasonConfig.getWeekdayConfig().get(i11);
            kotlin.jvm.internal.j.g(num, "seasonConfig.weekdayConfig[i]");
            list.add(new BillingItemBean(num.intValue(), false));
            List<BillingItemBean> list2 = this.billingPeriod;
            Integer num2 = seasonConfig.getWeekendConfig().get(i11);
            kotlin.jvm.internal.j.g(num2, "seasonConfig.weekendConfig[i]");
            list2.add(new BillingItemBean(num2.intValue(), false));
            this.periodsAdapter.o(this.billingPeriod);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int De() {
        return ((Number) this.itemHeight.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Fe() {
        return ((Number) this.midPeakColor.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Ke() {
        return ((Number) this.offPeakColor.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Le() {
        return ((Number) this.onPeakColor.getValue()).intValue();
    }

    private final ObjectAnimator Ye() {
        Object value = this.showAnimator.getValue();
        kotlin.jvm.internal.j.g(value, "<get-showAnimator>(...)");
        return (ObjectAnimator) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ze() {
        if (getMBinding().f31304f.getTranslationY() == 0.0f) {
            xe().start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ff(FragmentBillCustomizePeriodKasaStyleBinding this_apply, BillCustomizePeriodKasaStyleFragment this$0) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int childCount = this_apply.f31309p.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            Rect rect = new Rect();
            this_apply.f31309p.getChildAt(i11).getHitRect(rect);
            this$0.rectList.add(rect);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int jf(int x11, int y11) {
        int size = this.rectList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.rectList.get(i11).contains(x11, y11)) {
                return i11;
            }
        }
        return -1;
    }

    private final void nf(Integer billType) {
        this.periodsAdapter.p(billType);
        if (billType != null) {
            int i11 = 0;
            if (kotlin.jvm.internal.j.c(cd().Y().getValue(), Boolean.TRUE)) {
                if (this.mPosition == 0) {
                    TimeOfUseConfig timeOfUseConfig = cd().getTempElectricityPriceConfig().getTimeOfUseConfig();
                    if (timeOfUseConfig != null) {
                        winterConfig = timeOfUseConfig.getSummerConfig();
                    }
                } else {
                    TimeOfUseConfig timeOfUseConfig2 = cd().getTempElectricityPriceConfig().getTimeOfUseConfig();
                    if (timeOfUseConfig2 != null) {
                        winterConfig = timeOfUseConfig2.getWinterConfig();
                    }
                }
                if (winterConfig != null) {
                    int iB = tf0.c.b(0, this.billingPeriod.size() - 1, 2);
                    if (iB >= 0) {
                        while (true) {
                            int i12 = i11 / 2;
                            winterConfig.getWeekdayConfig().set(i12, Integer.valueOf(this.billingPeriod.get(i11).getBilling()));
                            winterConfig.getWeekendConfig().set(i12, Integer.valueOf(this.billingPeriod.get(i11 + 1).getBilling()));
                            if (i11 == iB) {
                                break;
                            } else {
                                i11 += 2;
                            }
                        }
                    }
                    cd().g0();
                    return;
                }
                return;
            }
            TimeOfUseConfig timeOfUseConfig3 = cd().getTempElectricityPriceConfig().getTimeOfUseConfig();
            SeasonConfig summerConfig = timeOfUseConfig3 != null ? timeOfUseConfig3.getSummerConfig() : null;
            TimeOfUseConfig timeOfUseConfig4 = cd().getTempElectricityPriceConfig().getTimeOfUseConfig();
            winterConfig = timeOfUseConfig4 != null ? timeOfUseConfig4.getWinterConfig() : null;
            if (summerConfig != null) {
                int iB2 = tf0.c.b(0, this.billingPeriod.size() - 1, 2);
                if (iB2 >= 0) {
                    while (true) {
                        int i13 = i11 / 2;
                        summerConfig.getWeekdayConfig().set(i13, Integer.valueOf(this.billingPeriod.get(i11).getBilling()));
                        summerConfig.getWeekendConfig().set(i13, Integer.valueOf(this.billingPeriod.get(i11 + 1).getBilling()));
                        if (i11 == iB2) {
                            break;
                        } else {
                            i11 += 2;
                        }
                    }
                }
                if (winterConfig != null) {
                    winterConfig.setWeekdayConfig(summerConfig.getWeekdayConfig());
                }
                if (winterConfig != null) {
                    winterConfig.setWeekendConfig(summerConfig.getWeekendConfig());
                }
                cd().g0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qf(int i11, boolean z11) {
        this.billingPeriod.get(i11).d(z11);
        this.periodsAdapter.notifyItemChanged(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tf() {
        if (getMBinding().f31304f.getVisibility() != 0) {
            getMBinding().f31304f.setVisibility(0);
        }
        if (getMBinding().f31304f.getTranslationY() == ve()) {
            Ye().start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float ve() {
        return ((Number) this.configLayoutTranslationY.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ObjectAnimator xe() {
        Object value = this.hideAnimator.getValue();
        kotlin.jvm.internal.j.g(value, "<get-hideAnimator>(...)");
        return (ObjectAnimator) value;
    }

    /* JADX INFO: renamed from: Ve, reason: from getter */
    public final SimpleDateFormat getSdf() {
        return this.sdf;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public Toolbar.OnMenuItemClickListener Zc() {
        return null;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.Q.clear();
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_bill_customize_period_kasa_style;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void initView() {
        super.initView();
        final FragmentBillCustomizePeriodKasaStyleBinding mBinding = getMBinding();
        View viewGd = getSaveItemView();
        if (viewGd != null) {
            viewGd.setVisibility(8);
        }
        mBinding.f31308o.setAdapter(this.hourAdapter);
        ViewGroup.LayoutParams layoutParams = mBinding.f31303e.getLayoutParams();
        layoutParams.height = De() / 2;
        mBinding.f31303e.setLayoutParams(layoutParams);
        mBinding.f31309p.setAdapter(this.periodsAdapter);
        RecyclerView.ItemAnimator itemAnimator = mBinding.f31309p.getItemAnimator();
        kotlin.jvm.internal.j.f(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        mBinding.f31309p.setLayoutManager(new GridLayoutManager(Wc(), 2));
        mBinding.f31300b.setOnClickListener(this);
        mBinding.f31301c.setOnClickListener(this);
        mBinding.f31302d.setOnClickListener(this);
        mBinding.f31299a.setOnClickListener(this);
        mBinding.f31304f.setTranslationY(ve());
        mBinding.f31309p.setOnTouchListener(new c());
        mBinding.getRoot().post(new Runnable() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.e
            @Override // java.lang.Runnable
            public final void run() {
                BillCustomizePeriodKasaStyleFragment.ff(mBinding, this);
            }
        });
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int jd() {
        return R.string.set_time_of_use;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void kd() {
        Bundle arguments = getArguments();
        this.mPosition = arguments != null ? arguments.getInt("position") : 0;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.ll_off_peak) {
            Ze();
            nf(0);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.ll_mid_peak) {
            Ze();
            nf(1);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.ll_on_peak) {
            Ze();
            nf(2);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.iv_close) {
            nf(null);
            Ze();
        }
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: renamed from: re, reason: from getter */
    public final Calendar getCalendar() {
        return this.calendar;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void td() {
        MediatorLiveData<ElectricityPriceConfig> mediatorLiveDataT = cd().T();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<ElectricityPriceConfig, pf0.j> lVar = new yf0.l<ElectricityPriceConfig, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillCustomizePeriodKasaStyleFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ElectricityPriceConfig electricityPriceConfig) {
                invoke2(electricityPriceConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ElectricityPriceConfig electricityPriceConfig) {
                TimeOfUseConfig timeOfUseConfig;
                if (electricityPriceConfig == null || (timeOfUseConfig = electricityPriceConfig.getTimeOfUseConfig()) == null) {
                    return;
                }
                BillCustomizePeriodKasaStyleFragment billCustomizePeriodKasaStyleFragment = this.this$0;
                billCustomizePeriodKasaStyleFragment.Bf(billCustomizePeriodKasaStyleFragment.mPosition == 0 ? timeOfUseConfig.getSummerConfig() : timeOfUseConfig.getWinterConfig());
                billCustomizePeriodKasaStyleFragment.Ze();
            }
        };
        mediatorLiveDataT.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillCustomizePeriodKasaStyleFragment.wf(lVar, obj);
            }
        });
    }
}
