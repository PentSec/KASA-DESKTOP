package com.tplink.iot.widget.plug;

import android.content.Context;
import android.graphics.Rect;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.timepicker.TimeModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.databinding.ViewEnergyCalendarBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Formatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.p;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.v;

/* JADX INFO: compiled from: EnergyCalendarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00044\u001856B'\b\u0007\u0012\u0006\u0010.\u001a\u00020-\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\b\b\u0002\u00101\u001a\u00020\u000b¢\u0006\u0004\b2\u00103J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\f\u0010\t\u001a\u00020\u0004*\u00020\u0002H\u0002J\f\u0010\n\u001a\u00020\u0004*\u00020\u0004H\u0002J4\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000bJ\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0004R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0017\u0010%\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$R\"\u0010*\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010+¨\u00067"}, d2 = {"Lcom/tplink/iot/widget/plug/EnergyCalendarView;", "Landroid/widget/FrameLayout;", "", "data", "", "unit", "Landroid/text/SpannableString;", "c", "getBillText", "e", "d", "", "year", "monthInCalendar", "", "energyDataList", "Ljava/util/TimeZone;", "timeZone", "bill", "Lpf0/j;", "setData", FirebaseAnalytics.Param.CURRENCY, "f", "Landroid/view/LayoutInflater;", "a", "Landroid/view/LayoutInflater;", "layoutInflater", "Lcom/tplink/iot/databinding/ViewEnergyCalendarBinding;", "b", "Lcom/tplink/iot/databinding/ViewEnergyCalendarBinding;", "mBinding", "Ljava/lang/String;", "unitEnergyStr", "Landroid/text/style/ForegroundColorSpan;", "Landroid/text/style/ForegroundColorSpan;", "getPurpleSpan", "()Landroid/text/style/ForegroundColorSpan;", "purpleSpan", "getMCurrency", "()Ljava/lang/String;", "setMCurrency", "(Ljava/lang/String;)V", "mCurrency", "F", "mBill", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "EnergyCalendarAdapter", "EnergyCalendarItemDecoration", "EnergyCalendarViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyCalendarView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ViewEnergyCalendarBinding mBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String unitEnergyStr;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ForegroundColorSpan purpleSpan;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mCurrency;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float mBill;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f63414g;

    /* JADX INFO: compiled from: EnergyCalendarView.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\b\b\u0086\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001c\u0010\b\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001c\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0014\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\b\u0010\u0011\u001a\u00020\u0006H\u0016R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/widget/plug/EnergyCalendarView$EnergyCalendarAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/widget/plug/EnergyCalendarView$EnergyCalendarViewHolder;", "Lcom/tplink/iot/widget/plug/EnergyCalendarView;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "n", "holder", "position", "Lpf0/j;", "m", "", "Lcom/tplink/iot/widget/plug/EnergyCalendarView$a;", "data", "o", "getItemCount", "", "a", "Ljava/util/List;", "getMData", "()Ljava/util/List;", "mData", "<init>", "(Lcom/tplink/iot/widget/plug/EnergyCalendarView;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class EnergyCalendarAdapter extends RecyclerView.Adapter<EnergyCalendarViewHolder> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final List<EnergyCalendarItemBean> mData = new ArrayList();

        public EnergyCalendarAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.mData.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(EnergyCalendarViewHolder holder, int i11) {
            String strE;
            kotlin.jvm.internal.j.h(holder, "holder");
            EnergyCalendarItemBean energyCalendarItemBean = this.mData.get(i11);
            if (energyCalendarItemBean.getDayOfMonth() == 0) {
                holder.getCardView().setVisibility(4);
                return;
            }
            holder.getCardView().setVisibility(0);
            Float energyUsage = energyCalendarItemBean.getEnergyUsage();
            int i12 = R.color.color_1F1D2529;
            if (energyUsage != null) {
                float fFloatValue = energyUsage.floatValue();
                if (fFloatValue >= 0.0f) {
                    i12 = (fFloatValue > 0.0f ? 1 : (fFloatValue == 0.0f ? 0 : -1)) == 0 ? R.color.color_661D2529 : fFloatValue <= 1.0f ? R.color.common_iot_main_blue : (fFloatValue <= 1.0f || fFloatValue > 2.0f) ? R.color.common_iot_red : R.color.common_iot_orange;
                }
            }
            holder.getCardView().setCardBackgroundColor(ContextCompat.getColor(EnergyCalendarView.this.getContext(), i12));
            Formatter formatter = new Formatter().format(TimeModel.NUMBER_FORMAT, Integer.valueOf(energyCalendarItemBean.getDayOfMonth()));
            String string = formatter.toString();
            kotlin.jvm.internal.j.g(string, "fmt.toString()");
            formatter.close();
            holder.getTvData().setText(string);
            if (energyCalendarItemBean.getEnergyUsage() == null || energyCalendarItemBean.getEnergyUsage().floatValue() <= 0.0f) {
                holder.getTvEnergyUsage().setText(EnergyCalendarView.this.e(0.001f));
                holder.getTvEnergyUsage().setVisibility(4);
                return;
            }
            TextView tvEnergyUsage = holder.getTvEnergyUsage();
            if (energyCalendarItemBean.getEnergyUsage().floatValue() > 10.0f) {
                p pVar = p.f81172a;
                strE = String.format("%.2f", Arrays.copyOf(new Object[]{energyCalendarItemBean.getEnergyUsage()}, 1));
                kotlin.jvm.internal.j.g(strE, "format(format, *args)");
            } else {
                strE = EnergyCalendarView.this.e(energyCalendarItemBean.getEnergyUsage().floatValue());
            }
            tvEnergyUsage.setText(strE);
            holder.getTvEnergyUsage().setVisibility(0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public EnergyCalendarViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            kotlin.jvm.internal.j.h(parent, "parent");
            EnergyCalendarView energyCalendarView = EnergyCalendarView.this;
            View viewInflate = energyCalendarView.layoutInflater.inflate(R.layout.item_energy_calendar, parent, false);
            kotlin.jvm.internal.j.g(viewInflate, "layoutInflater\n         …_calendar, parent, false)");
            return new EnergyCalendarViewHolder(energyCalendarView, viewInflate);
        }

        public final void o(List<EnergyCalendarItemBean> data) {
            kotlin.jvm.internal.j.h(data, "data");
            this.mData.clear();
            this.mData.addAll(data);
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: EnergyCalendarView.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/widget/plug/EnergyCalendarView$EnergyCalendarItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", DefaultStatesBean.KEY_STATE, "Lpf0/j;", "getItemOffsets", "", "a", "I", "decoration", "<init>", "(Lcom/tplink/iot/widget/plug/EnergyCalendarView;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class EnergyCalendarItemDecoration extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int decoration;

        public EnergyCalendarItemDecoration() {
            this.decoration = a30.d.a(6, EnergyCalendarView.this.getContext());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            kotlin.jvm.internal.j.h(outRect, "outRect");
            kotlin.jvm.internal.j.h(view, "view");
            kotlin.jvm.internal.j.h(parent, "parent");
            kotlin.jvm.internal.j.h(state, "state");
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            if (parent.getChildCount() > 0) {
                int i11 = this.decoration;
                outRect.left = i11 / 2;
                outRect.right = i11 / 2;
                if (childAdapterPosition >= parent.getChildCount() - (parent.getChildCount() % 7)) {
                    outRect.bottom = this.decoration;
                }
            }
        }
    }

    /* JADX INFO: compiled from: EnergyCalendarView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/widget/plug/EnergyCalendarView$EnergyCalendarViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/cardview/widget/CardView;", "a", "Landroidx/cardview/widget/CardView;", "k", "()Landroidx/cardview/widget/CardView;", "cardView", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "l", "()Landroid/widget/TextView;", "tvData", "c", "m", "tvEnergyUsage", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tplink/iot/widget/plug/EnergyCalendarView;Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class EnergyCalendarViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final CardView cardView;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final TextView tvData;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final TextView tvEnergyUsage;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ EnergyCalendarView f63422d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EnergyCalendarViewHolder(EnergyCalendarView energyCalendarView, View itemView) {
            super(itemView);
            kotlin.jvm.internal.j.h(itemView, "itemView");
            this.f63422d = energyCalendarView;
            View viewFindViewById = itemView.findViewById(R.id.card_view);
            kotlin.jvm.internal.j.g(viewFindViewById, "itemView.findViewById(R.id.card_view)");
            this.cardView = (CardView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.tv_date);
            kotlin.jvm.internal.j.g(viewFindViewById2, "itemView.findViewById(R.id.tv_date)");
            this.tvData = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.tv_energy_usage);
            kotlin.jvm.internal.j.g(viewFindViewById3, "itemView.findViewById(R.id.tv_energy_usage)");
            this.tvEnergyUsage = (TextView) viewFindViewById3;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final CardView getCardView() {
            return this.cardView;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final TextView getTvData() {
            return this.tvData;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final TextView getTvEnergyUsage() {
            return this.tvEnergyUsage;
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.widget.plug.EnergyCalendarView$a, reason: from toString */
    /* JADX INFO: compiled from: EnergyCalendarView.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/widget/plug/EnergyCalendarView$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "()I", "dayOfMonth", "", "b", "Ljava/lang/Float;", "()Ljava/lang/Float;", "energyUsage", "<init>", "(ILjava/lang/Float;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class EnergyCalendarItemBean {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int dayOfMonth;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final Float energyUsage;

        public EnergyCalendarItemBean(int i11, Float f11) {
            this.dayOfMonth = i11;
            this.energyUsage = f11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getDayOfMonth() {
            return this.dayOfMonth;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Float getEnergyUsage() {
            return this.energyUsage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EnergyCalendarItemBean)) {
                return false;
            }
            EnergyCalendarItemBean energyCalendarItemBean = (EnergyCalendarItemBean) other;
            return this.dayOfMonth == energyCalendarItemBean.dayOfMonth && kotlin.jvm.internal.j.c(this.energyUsage, energyCalendarItemBean.energyUsage);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.dayOfMonth) * 31;
            Float f11 = this.energyUsage;
            return iHashCode + (f11 == null ? 0 : f11.hashCode());
        }

        public String toString() {
            return "EnergyCalendarItemBean(dayOfMonth=" + this.dayOfMonth + ", energyUsage=" + this.energyUsage + ')';
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnergyCalendarView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final SpannableString c(float data, String unit) {
        String strE = e(data);
        SpannableString spannableString = new SpannableString(strE + unit);
        spannableString.setSpan(new AbsoluteSizeSpan(a30.d.a(34, getContext())), 0, strE.length(), 33);
        return spannableString;
    }

    private final String d(String str) {
        String strG0 = StringsKt__StringsKt.G0(str, '0');
        if (!(strG0.length() > 0) || Character.isDigit(v.J0(strG0))) {
            return strG0;
        }
        String strSubstring = strG0.substring(0, strG0.length() - 1);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String e(float f11) {
        if (f11 >= 0.001d) {
            p pVar = p.f81172a;
            String str = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f11)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('<');
        p pVar2 = p.f81172a;
        String str2 = String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(0.001d)}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        sb2.append(str2);
        return sb2.toString();
    }

    private final SpannableString getBillText() {
        String strD;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mCurrency);
        sb2.append(' ');
        float f11 = this.mBill;
        if (f11 < 0.01f) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append('<');
            p pVar = p.f81172a;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(0.01d)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            sb3.append(str);
            strD = sb3.toString();
        } else {
            p pVar2 = p.f81172a;
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f11)}, 1));
            kotlin.jvm.internal.j.g(str2, "format(format, *args)");
            strD = d(str2);
        }
        sb2.append(strD);
        SpannableString spannableString = new SpannableString(sb2.toString());
        spannableString.setSpan(new AbsoluteSizeSpan(a30.d.a(22, getContext())), 0, this.mCurrency.length() + 1, 33);
        return spannableString;
    }

    public final void f(String currency) {
        kotlin.jvm.internal.j.h(currency, "currency");
        this.mCurrency = currency;
        this.mBinding.f38634b.setText(getBillText());
    }

    public final String getMCurrency() {
        return this.mCurrency;
    }

    public final ForegroundColorSpan getPurpleSpan() {
        return this.purpleSpan;
    }

    public final void setData(int i11, int i12, List<Integer> energyDataList, TimeZone timeZone, int i13) {
        kotlin.jvm.internal.j.h(energyDataList, "energyDataList");
        kotlin.jvm.internal.j.h(timeZone, "timeZone");
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.set(1, i11);
        calendar.set(2, i12);
        calendar.set(5, 1);
        calendar.setFirstDayOfWeek(1);
        String displayName = calendar.getDisplayName(2, 2, Locale.getDefault());
        ArrayList arrayList = new ArrayList();
        int firstDayOfWeek = calendar.get(7) - calendar.getFirstDayOfWeek();
        for (int i14 = 0; i14 < firstDayOfWeek; i14++) {
            arrayList.add(new EnergyCalendarItemBean(0, null));
        }
        int size = energyDataList.size();
        int i15 = 0;
        while (i15 < size) {
            int i16 = i15 + 1;
            arrayList.add(new EnergyCalendarItemBean(i16, Float.valueOf(energyDataList.get(i15).floatValue() / 1000.0f)));
            i15 = i16;
        }
        int actualMaximum = calendar.getActualMaximum(5) - energyDataList.size();
        for (int i17 = 0; i17 < actualMaximum; i17++) {
            arrayList.add(new EnergyCalendarItemBean(energyDataList.size() + i17 + 1, null));
        }
        Formatter formatter = new Formatter().format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i11));
        String string = formatter.toString();
        kotlin.jvm.internal.j.g(string, "fmt.toString()");
        formatter.close();
        this.mBinding.f38635c.setText(displayName + ' ' + string);
        this.mBinding.f38636d.setText(c(((float) CollectionsKt___CollectionsKt.j0(energyDataList)) / 1000.0f, this.unitEnergyStr));
        RecyclerView.Adapter adapter = this.mBinding.f38633a.getAdapter();
        kotlin.jvm.internal.j.f(adapter, "null cannot be cast to non-null type com.tplink.iot.widget.plug.EnergyCalendarView.EnergyCalendarAdapter");
        ((EnergyCalendarAdapter) adapter).o(arrayList);
        this.mBill = i13 / 1000.0f;
        this.mBinding.f38634b.setText(getBillText());
    }

    public final void setMCurrency(String str) {
        kotlin.jvm.internal.j.h(str, "<set-?>");
        this.mCurrency = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnergyCalendarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnergyCalendarView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63414g = new LinkedHashMap();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        kotlin.jvm.internal.j.g(layoutInflaterFrom, "from(context)");
        this.layoutInflater = layoutInflaterFrom;
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(layoutInflaterFrom, R.layout.view_energy_calendar, this, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(layoutInflater,\n…rgy_calendar, this, true)");
        ViewEnergyCalendarBinding viewEnergyCalendarBinding = (ViewEnergyCalendarBinding) viewDataBindingInflate;
        this.mBinding = viewEnergyCalendarBinding;
        String string = context.getString(R.string.power_unit);
        kotlin.jvm.internal.j.g(string, "context.getString(R.string.power_unit)");
        this.unitEnergyStr = string;
        this.purpleSpan = new ForegroundColorSpan(ContextCompat.getColor(context, R.color.common_iot_purple));
        this.mCurrency = "";
        RecyclerView recyclerView = viewEnergyCalendarBinding.f38633a;
        recyclerView.setAdapter(new EnergyCalendarAdapter());
        recyclerView.setLayoutManager(new GridLayoutManager(context, 7));
        recyclerView.addItemDecoration(new EnergyCalendarItemDecoration());
    }

    public /* synthetic */ EnergyCalendarView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    public final void setData(int i11) {
        this.mBill = i11 / 1000.0f;
        this.mBinding.f38634b.setText(getBillText());
    }
}
