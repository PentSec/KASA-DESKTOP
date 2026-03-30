package com.tplink.iot.kasadevices.kasatrv.view.chart;

import android.content.Context;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationManagerCompat;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempHumidityBarChartView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010,\u001a\u00020+\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\b\b\u0002\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102Jy\u0010\f\u001a\u00020\u000b2\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0081\u0001\u0010\u0015\u001a\u00020\u00142\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0015\u0010\u0016Jc\u0010\u001c\u001a\u00020\u000b\"\b\b\u0000\u0010\u0018*\u00020\u00172\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R'\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u00063"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityBarChartView;", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/BaseReportChartView;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "highList", "lowList", "highExceptionList", "lowExceptionList", "", "isCelsius", "Landroid/text/SpannableString;", "p", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Boolean;)Landroid/text/SpannableString;", "highestList", "lowestList", "highestExceptionList", "lowestExceptionList", "", "timeInMillis", "Lpf0/j;", "setHighAndLowData", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;JLjava/lang/Boolean;)V", "", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/github/mikephil/charting/data/Entry;", "entry", "q", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/github/mikephil/charting/data/Entry;Ljava/lang/Boolean;)Landroid/text/SpannableString;", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityBarChart;", "i1", "Lpf0/f;", "getChart", "()Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityBarChart;", "chart", "p1", "Z", "v1", "Ljava/util/ArrayList;", "getTempList", "()Ljava/util/ArrayList;", "tempList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHumidityBarChartView extends BaseReportChartView {

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f chart;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private boolean isCelsius;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<Float> tempList;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public Map<Integer, View> f43710x1;

    /* JADX INFO: compiled from: TempHumidityBarChartView.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityBarChartView$a", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "Lpf0/j;", "onValueSelected", "onNothingSelected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements OnChartValueSelectedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList<Float> f43712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ArrayList<Float> f43713c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList<Float> f43714d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ArrayList<Float> f43715e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Boolean f43716f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f43717g;

        a(ArrayList<Float> arrayList, ArrayList<Float> arrayList2, ArrayList<Float> arrayList3, ArrayList<Float> arrayList4, Boolean bool, int i11) {
            this.f43712b = arrayList;
            this.f43713c = arrayList2;
            this.f43714d = arrayList3;
            this.f43715e = arrayList4;
            this.f43716f = bool;
            this.f43717g = i11;
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            if (!TempHumidityBarChartView.this.getNoData()) {
                TempHumidityBarChartView.this.getLlInfo().setVisibility(0);
            }
            TempHumidityBarChartView.this.getCvMarkerView().setVisibility(8);
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry entry, Highlight highlight) {
            TempHumidityBarChartView.this.getTvMakerDataNoIcon().setText(TempHumidityBarChartView.this.q(this.f43712b, this.f43713c, this.f43714d, this.f43715e, !(highlight != null && ((int) highlight.getY()) == -1000) ? entry : null, this.f43716f));
            TempHumidityBarChartView.this.getTvMarkerTime().setText(TempHumidityBarChartView.this.g(this.f43717g, entry));
            TempHumidityBarChartView.this.getCvMarkerView().setVisibility(0);
            TempHumidityBarChartView.this.getLlInfo().setVisibility(4);
            if (highlight != null) {
                TempHumidityBarChartView.this.n(highlight.getXPx());
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempHumidityBarChartView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final TempHumidityBarChart getChart() {
        return (TempHumidityBarChart) this.chart.getValue();
    }

    private final SpannableString p(ArrayList<Float> highList, ArrayList<Float> lowList, ArrayList<Float> highExceptionList, ArrayList<Float> lowExceptionList, Boolean isCelsius) {
        int iIndexOf;
        int iH;
        if (isCelsius == null) {
            iIndexOf = highList.indexOf(Collections.max(highList));
            iH = h(lowList);
        } else {
            iIndexOf = highList.indexOf(Collections.max(highList));
            iH = h(lowList);
        }
        String str = isCelsius == null ? "%" : isCelsius.booleanValue() ? "℃" : "℉";
        return f(rr.a.c(lowList.get(iH)) + str, rr.a.c(highList.get(iIndexOf)) + str, !(lowExceptionList.get(iH).floatValue() == 0.0f), !(highExceptionList.get(iIndexOf).floatValue() == 0.0f));
    }

    public final ArrayList<Float> getTempList() {
        return this.tempList;
    }

    public final <T extends Number> SpannableString q(List<? extends T> highList, List<? extends T> lowList, List<? extends T> highExceptionList, List<? extends T> lowExceptionList, Entry entry, Boolean isCelsius) {
        j.h(highList, "highList");
        j.h(lowList, "lowList");
        j.h(highExceptionList, "highExceptionList");
        j.h(lowExceptionList, "lowExceptionList");
        if (entry == null) {
            return new SpannableString("--");
        }
        T t11 = highList.get((int) entry.getX());
        if (j.c(t11, Integer.valueOf(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED))) {
            return new SpannableString("--");
        }
        String str = j.c(isCelsius, Boolean.TRUE) ? " ℃" : j.c(isCelsius, Boolean.FALSE) ? " ℉" : " %";
        return f(rr.a.c(Float.valueOf(lowList.get((int) entry.getX()).floatValue())) + str, rr.a.c(Float.valueOf(t11.floatValue())) + str, !(lowExceptionList.get((int) entry.getX()).floatValue() == 0.0f), !(highExceptionList.get((int) entry.getX()).floatValue() == 0.0f));
    }

    public final void setHighAndLowData(ArrayList<Float> highestList, ArrayList<Float> lowestList, ArrayList<Float> highestExceptionList, ArrayList<Float> lowestExceptionList, long timeInMillis, Boolean isCelsius) {
        j.h(highestList, "highestList");
        j.h(lowestList, "lowestList");
        j.h(highestExceptionList, "highestExceptionList");
        j.h(lowestExceptionList, "lowestExceptionList");
        if (isCelsius == null) {
            getTvDataType().setText(getResources().getString(R.string.humidity) + "(%)");
        } else {
            TextView tvDataType = getTvDataType();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getResources().getString(R.string.temperature));
            sb2.append(isCelsius.booleanValue() ? "(℃)" : "(℉)");
            tvDataType.setText(sb2.toString());
        }
        int size = highestList.size();
        setLocalTimeInMillis(timeInMillis);
        if (isCelsius != null) {
            boolean zBooleanValue = isCelsius.booleanValue();
            this.isCelsius = zBooleanValue;
            if (!zBooleanValue) {
                ArrayList arrayList = new ArrayList(highestList);
                ArrayList arrayList2 = new ArrayList(lowestList);
                ArrayList arrayList3 = new ArrayList(highestExceptionList);
                ArrayList arrayList4 = new ArrayList(lowestExceptionList);
                for (int i11 = 0; i11 < size; i11++) {
                    if (((int) highestList.get(i11).floatValue()) != -1000) {
                        Float f11 = highestList.get(i11);
                        j.g(f11, "highestList[i]");
                        arrayList.set(i11, Float.valueOf(rr.a.a(f11.floatValue())));
                        arrayList3.set(i11, Float.valueOf(((Number) arrayList3.get(i11)).floatValue() * 1.8f));
                    }
                    if (((int) lowestList.get(i11).floatValue()) != -1000) {
                        Float f12 = lowestList.get(i11);
                        j.g(f12, "lowestList[i]");
                        arrayList2.set(i11, Float.valueOf(rr.a.a(f12.floatValue())));
                        arrayList4.set(i11, Float.valueOf(((Number) arrayList4.get(i11)).floatValue() * 1.8f));
                    }
                }
                highestList.clear();
                highestList.addAll(arrayList);
                highestExceptionList.clear();
                highestExceptionList.addAll(arrayList3);
                lowestList.clear();
                lowestList.addAll(arrayList2);
                lowestExceptionList.clear();
                lowestExceptionList.addAll(arrayList4);
            }
        }
        getTvRange().setText(p(highestList, lowestList, highestExceptionList, lowestExceptionList, isCelsius));
        getTvPeriod().setText(e(highestList.size()));
        d(highestList);
        getChart().setOnChartValueSelectedListener(new a(highestList, lowestList, highestExceptionList, lowestExceptionList, isCelsius, size));
        getChart().setTempOrHumidityData(highestList, lowestList, highestExceptionList, lowestExceptionList, timeInMillis, getTimeZone(), isCelsius);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempHumidityBarChartView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempHumidityBarChartView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f43710x1 = new LinkedHashMap();
        this.chart = kotlin.b.b(new yf0.a<TempHumidityBarChart>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.chart.TempHumidityBarChartView$chart$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final TempHumidityBarChart invoke() {
                return this.this$0.getBarChart();
            }
        });
        this.isCelsius = true;
        this.tempList = new ArrayList<>();
        getChart().setVisibility(0);
    }

    public /* synthetic */ TempHumidityBarChartView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
