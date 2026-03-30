package com.tplink.iot.kasadevices.kasatrv.view.chart;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.q;
import es.n;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: HeatingTimeBarChartView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\"B'\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b \u0010!J \u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0002J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bJ&\u0010\u000e\u001a\u00020\n2\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\r\u001a\u00020\fR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006#"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/HeatingTimeBarChartView;", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/BaseReportChartView;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "heatingTimeListInMin", "", "r", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/HeatingTimeBarChartView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "setOnChartHelpClickListener", "", "timeInMillis", "setData", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/HeatingTimeBarChart;", "i1", "Lpf0/f;", "getChart", "()Lcom/tplink/iot/kasadevices/kasatrv/view/chart/HeatingTimeBarChart;", "chart", "p1", "Ljava/lang/String;", "avgHeatingTimeStr", "v1", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/HeatingTimeBarChartView$a;", "callBack", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HeatingTimeBarChartView extends BaseReportChartView {

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f chart;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private String avgHeatingTimeStr;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private a callBack;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public Map<Integer, View> f43700x1;

    /* JADX INFO: compiled from: HeatingTimeBarChartView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/HeatingTimeBarChartView$a;", "", "Lpf0/j;", "k3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void k3();
    }

    /* JADX INFO: compiled from: HeatingTimeBarChartView.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/chart/HeatingTimeBarChartView$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "Lpf0/j;", "onValueSelected", "onNothingSelected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements OnChartValueSelectedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList<Integer> f43702b;

        b(ArrayList<Integer> arrayList) {
            this.f43702b = arrayList;
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            if (!HeatingTimeBarChartView.this.getNoData()) {
                HeatingTimeBarChartView.this.getLlInfo().setVisibility(0);
            }
            HeatingTimeBarChartView.this.getCvMarkerView().setVisibility(8);
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry entry, Highlight highlight) {
            if (j.b(entry != null ? Float.valueOf(entry.getY()) : null, -1000.0f) || entry == null) {
                return;
            }
            HeatingTimeBarChartView heatingTimeBarChartView = HeatingTimeBarChartView.this;
            ArrayList<Integer> arrayList = this.f43702b;
            TextView tvMakerDataNoIcon = heatingTimeBarChartView.getTvMakerDataNoIcon();
            Integer num = arrayList.get((int) entry.getX());
            j.g(num, "heatingTimeListInMin[e.x.toInt()]");
            tvMakerDataNoIcon.setText(n.b(num.intValue()));
            heatingTimeBarChartView.getTvMarkerTime().setText(heatingTimeBarChartView.g(arrayList.size(), entry));
            heatingTimeBarChartView.getCvMarkerView().setVisibility(0);
            heatingTimeBarChartView.getLlInfo().setVisibility(4);
            if (highlight != null) {
                heatingTimeBarChartView.n(highlight.getXPx());
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeatingTimeBarChartView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final HeatingTimeBarChart getChart() {
        return (HeatingTimeBarChart) this.chart.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(HeatingTimeBarChartView this$0, View view) {
        j.h(this$0, "this$0");
        a aVar = this$0.callBack;
        if (aVar != null) {
            aVar.k3();
        }
    }

    private final String r(ArrayList<Integer> heatingTimeListInMin) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = heatingTimeListInMin.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Number) next).intValue() != -1000) {
                arrayList.add(next);
            }
        }
        double dH = CollectionsKt___CollectionsKt.H(arrayList) / ((double) 60.0f);
        DecimalFormat decimalFormat = new DecimalFormat("#.#");
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
        String str = decimalFormat.format(dH);
        p pVar = p.f81172a;
        String str2 = this.avgHeatingTimeStr;
        if (str2 == null) {
            j.y("avgHeatingTimeStr");
            str2 = null;
        }
        String str3 = String.format(str2, Arrays.copyOf(new Object[]{str}, 1));
        j.g(str3, "format(format, *args)");
        return str3;
    }

    public final void setData(ArrayList<Integer> heatingTimeListInMin, long j11) {
        j.h(heatingTimeListInMin, "heatingTimeListInMin");
        setLocalTimeInMillis(j11);
        getTvRange().setText(r(heatingTimeListInMin));
        getTvPeriod().setText(e(heatingTimeListInMin.size()));
        d(heatingTimeListInMin);
        getChart().setOnChartValueSelectedListener(new b(heatingTimeListInMin));
        ArrayList<Float> arrayList = new ArrayList<>(s.s(heatingTimeListInMin, 10));
        Iterator<T> it = heatingTimeListInMin.iterator();
        while (it.hasNext()) {
            float fIntValue = ((Number) it.next()).intValue();
            float f11 = -1000.0f;
            if (!(fIntValue == -1000.0f)) {
                f11 = fIntValue / 60.0f;
            }
            arrayList.add(Float.valueOf(f11));
        }
        getChart().setHeatingTimeData(arrayList, j11, getTimeZone());
    }

    public final void setOnChartHelpClickListener(a listener) {
        j.h(listener, "listener");
        this.callBack = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeatingTimeBarChartView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeatingTimeBarChartView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f43700x1 = new LinkedHashMap();
        this.chart = kotlin.b.b(new yf0.a<HeatingTimeBarChart>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.chart.HeatingTimeBarChartView$chart$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final HeatingTimeBarChart invoke() {
                return this.this$0.getNormalBarChart();
            }
        });
        getChart().setVisibility(0);
        getIvQuestionIcon().setVisibility(0);
        getIvQuestionIcon().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.chart.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeatingTimeBarChartView.q(this.f43766a, view);
            }
        });
        if (isInEditMode()) {
            return;
        }
        getTvDataType().setText(q.b(R.string.heating_time_barchart_title) + '(' + q.b(R.string.time_h) + ')');
        p pVar = p.f81172a;
        String strB = q.b(R.string.avg_heating_time);
        j.g(strB, "getString(R.string.avg_heating_time)");
        String str = String.format(strB, Arrays.copyOf(new Object[]{"%s"}, 1));
        j.g(str, "format(format, *args)");
        this.avgHeatingTimeStr = str;
    }

    public /* synthetic */ HeatingTimeBarChartView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
