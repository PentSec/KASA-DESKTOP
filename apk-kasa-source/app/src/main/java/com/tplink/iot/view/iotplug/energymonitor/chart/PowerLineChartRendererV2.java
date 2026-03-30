package com.tplink.iot.view.iotplug.energymonitor.chart;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineScatterCandleRadarDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.renderer.LineChartRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PowerLineChartRendererV2.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010(\u001a\u00020#\u0012\u0006\u0010-\u001a\u00020)\u0012\u0006\u00102\u001a\u00020.¢\u0006\u0004\b\\\u0010]J\u0018\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\u000b\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0002J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\f\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002J\f\u0010\u0012\u001a\u00020\u0010*\u00020\u000fH\u0002J\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J4\u0010\u0019\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\f\u0010\u0018\u001a\b\u0018\u00010\u0016R\u00020\u0017H\u0014J%\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ,\u0010!\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\n\u0010 \u001a\u0006\u0012\u0002\b\u00030\u001fH\u0014J\u0018\u0010\"\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014R\u0017\u0010(\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010-\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010,R\u0017\u00102\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u00101R\u0017\u00107\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010:\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b9\u00106R\"\u0010@\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0017\u0010E\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b3\u0010DR\u001b\u0010I\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010G\u001a\u0004\b8\u0010HR\u001b\u0010L\u001a\u00020J8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010G\u001a\u0004\bB\u0010KR\"\u0010R\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bM\u0010QR\u0014\u0010U\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010TR\u0014\u0010W\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TR\u0014\u0010Y\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010TR\u0014\u0010[\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010T¨\u0006^"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartRendererV2;", "Lcom/github/mikephil/charting/renderer/LineChartRenderer;", "Landroid/graphics/Canvas;", "c", "Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;", "dataSet", "Lpf0/j;", "", "x", "y", "canvas", "b", "", "", "f", "Lcom/github/mikephil/charting/data/Entry;", "", "h", "i", "drawDataSet", "Lcom/github/mikephil/charting/utils/Transformer;", "trans", "Lcom/github/mikephil/charting/renderer/BarLineScatterCandleBubbleRenderer$XBounds;", "Lcom/github/mikephil/charting/renderer/BarLineScatterCandleBubbleRenderer;", "bounds", "drawLinearFill", "", "Lcom/github/mikephil/charting/highlight/Highlight;", "indices", "drawHighlighted", "(Landroid/graphics/Canvas;[Lcom/github/mikephil/charting/highlight/Highlight;)V", "Lcom/github/mikephil/charting/interfaces/datasets/ILineScatterCandleRadarDataSet;", "set", "drawHighlightLines", "drawLinear", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "a", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "getChart", "()Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "getAnimator", "()Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "getViewPortHandler", "()Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "d", "F", "getHighlightCircleInnerRadius", "()F", "highlightCircleInnerRadius", "e", "getHighlightCircleOuterWidth", "highlightCircleOuterWidth", "I", "getMProtectionPower", "()I", "k", "(I)V", "mProtectionPower", "Landroid/content/Context;", "g", "Landroid/content/Context;", "()Landroid/content/Context;", "context", "Lcom/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartV2;", "Lpf0/f;", "()Lcom/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartV2;", "mPowerlineChart", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "powerProtectionBitmap", "j", "Z", "getDrawPowerProtectionIcon", "()Z", "(Z)V", "drawPowerProtectionIcon", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "whitePaint", "l", "bluePaint", "m", "mHighlightLinePaint", "n", "mProtectionPowerLinePaint", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerLineChartRendererV2 extends LineChartRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LineDataProvider chart;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ChartAnimator animator;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ViewPortHandler viewPortHandler;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float highlightCircleInnerRadius;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float highlightCircleOuterWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mProtectionPower;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mPowerlineChart;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f powerProtectionBitmap;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean drawPowerProtectionIcon;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Paint whitePaint;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Paint bluePaint;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final Paint mHighlightLinePaint;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final Paint mProtectionPowerLinePaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerLineChartRendererV2(LineDataProvider chart, ChartAnimator animator, ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        j.h(chart, "chart");
        j.h(animator, "animator");
        j.h(viewPortHandler, "viewPortHandler");
        this.chart = chart;
        this.animator = animator;
        this.viewPortHandler = viewPortHandler;
        float fConvertDpToPixel = Utils.convertDpToPixel(3.0f);
        this.highlightCircleInnerRadius = fConvertDpToPixel;
        this.highlightCircleOuterWidth = fConvertDpToPixel;
        this.mProtectionPower = -1;
        j.f(chart, "null cannot be cast to non-null type com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartV2");
        Context context = ((PowerLineChartV2) chart).getContext();
        j.g(context, "chart as PowerLineChartV2).context");
        this.context = context;
        this.mPowerlineChart = kotlin.b.b(new yf0.a<PowerLineChartV2>() { // from class: com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartRendererV2$mPowerlineChart$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final PowerLineChartV2 invoke() {
                LineDataProvider lineDataProvider = ((LineChartRenderer) this.this$0).mChart;
                j.f(lineDataProvider, "null cannot be cast to non-null type com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartV2");
                return (PowerLineChartV2) lineDataProvider;
            }
        });
        this.powerProtectionBitmap = kotlin.b.b(new yf0.a<Bitmap>() { // from class: com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartRendererV2$powerProtectionBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Bitmap invoke() {
                return BitmapFactory.decodeResource(this.this$0.getContext().getResources(), R.mipmap.power_protection);
            }
        });
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        this.whitePaint = paint;
        Paint paint2 = new Paint();
        paint2.setFlags(1);
        paint2.setColor(m.i() ? -26051 : -14955521);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(fConvertDpToPixel);
        this.bluePaint = paint2;
        Paint paint3 = new Paint();
        paint3.setFlags(1);
        paint3.setColor(m.i() ? -26051 : -15021057);
        paint3.setStyle(Paint.Style.FILL_AND_STROKE);
        paint3.setStrokeWidth(4.0f);
        paint3.setPathEffect(new DashPathEffect(new float[]{12.0f, 10.0f}, 0.0f));
        this.mHighlightLinePaint = paint3;
        Paint paint4 = new Paint();
        paint4.setFlags(1);
        paint4.setColor(-54956);
        paint4.setStyle(Paint.Style.FILL_AND_STROKE);
        paint4.setStrokeWidth(4.0f);
        paint4.setPathEffect(new DashPathEffect(new float[]{12.0f, 10.0f}, 0.0f));
        this.mProtectionPowerLinePaint = paint4;
    }

    private final void b(float f11, float f12, Canvas canvas) {
        canvas.drawCircle(f11, f12, this.highlightCircleInnerRadius, this.whitePaint);
        canvas.drawCircle(f11, f12, this.highlightCircleInnerRadius * 1.5f, this.bluePaint);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0139  */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r7v10, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void c(android.graphics.Canvas r17, com.github.mikephil.charting.interfaces.datasets.ILineDataSet r18) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartRendererV2.c(android.graphics.Canvas, com.github.mikephil.charting.interfaces.datasets.ILineDataSet):void");
    }

    private final List<Integer> f(ILineDataSet dataSet) {
        ArrayList arrayList = new ArrayList();
        Entry firstEntry = dataSet.getEntryForIndex(this.mXBounds.min);
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        Entry lastEntry = dataSet.getEntryForIndex(xBounds.min + xBounds.range);
        j.g(firstEntry, "firstEntry");
        if (i(firstEntry)) {
            Entry entryForIndex = dataSet.getEntryForIndex(this.mXBounds.min + 1);
            j.g(entryForIndex, "dataSet.getEntryForIndex(mXBounds.min + 1)");
            if (h(entryForIndex)) {
                arrayList.add(Integer.valueOf(this.mXBounds.min));
            }
        }
        j.g(lastEntry, "lastEntry");
        if (i(lastEntry)) {
            BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
            Entry entryForIndex2 = dataSet.getEntryForIndex((xBounds2.min + xBounds2.range) - 1);
            j.g(entryForIndex2, "dataSet.getEntryForIndex…min + mXBounds.range - 1)");
            if (h(entryForIndex2)) {
                BarLineScatterCandleBubbleRenderer.XBounds xBounds3 = this.mXBounds;
                arrayList.add(Integer.valueOf(xBounds3.min + xBounds3.range));
            }
        }
        BarLineScatterCandleBubbleRenderer.XBounds xBounds4 = this.mXBounds;
        int i11 = xBounds4.min;
        int i12 = i11 + xBounds4.range;
        for (int i13 = i11 + 1; i13 < i12; i13++) {
            Entry entry = dataSet.getEntryForIndex(i13);
            j.g(entry, "entry");
            if (i(entry)) {
                Entry entryForIndex3 = dataSet.getEntryForIndex(i13 - 1);
                j.g(entryForIndex3, "dataSet.getEntryForIndex(i - 1)");
                if (h(entryForIndex3)) {
                    Entry entryForIndex4 = dataSet.getEntryForIndex(i13 + 1);
                    j.g(entryForIndex4, "dataSet.getEntryForIndex(i + 1)");
                    if (h(entryForIndex4)) {
                        arrayList.add(Integer.valueOf(i13));
                    }
                }
            }
        }
        return arrayList;
    }

    private final boolean h(Entry entry) {
        return entry.getY() < 0.0f;
    }

    private final boolean i(Entry entry) {
        return !h(entry);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    protected void drawDataSet(Canvas c11, ILineDataSet dataSet) {
        j.h(c11, "c");
        j.h(dataSet, "dataSet");
        super.drawDataSet(c11, dataSet);
        c(c11, dataSet);
    }

    @Override // com.github.mikephil.charting.renderer.LineScatterCandleRadarRenderer
    protected void drawHighlightLines(Canvas c11, float f11, float f12, ILineScatterCandleRadarDataSet<?> set) {
        j.h(c11, "c");
        j.h(set, "set");
        c11.drawLine(f11, this.mViewPortHandler.contentTop(), f11, f12, this.mHighlightLinePaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas c11, Highlight[] indices) {
        Highlight highlight;
        j.h(c11, "c");
        j.h(indices, "indices");
        LineData lineData = this.mChart.getLineData();
        Transformer transformer = this.mChart.getTransformer(YAxis.AxisDependency.LEFT);
        for (Highlight highlight2 : indices) {
            ILineDataSet iLineDataSet = (ILineDataSet) lineData.getDataSetByIndex(highlight2.getDataSetIndex());
            if (iLineDataSet != null && iLineDataSet.isHighlightEnabled()) {
                ?? entryForXValue = iLineDataSet.getEntryForXValue(highlight2.getX(), highlight2.getY());
                if (isInBoundsX(entryForXValue, iLineDataSet)) {
                    MPPointD pixelForValues = this.mChart.getTransformer(iLineDataSet.getAxisDependency()).getPixelForValues(entryForXValue.getX(), entryForXValue.getY() * this.mAnimator.getPhaseY());
                    highlight2.setDraw((float) pixelForValues.f3852x, (float) pixelForValues.f3853y);
                    drawHighlightLines(c11, (float) pixelForValues.f3852x, (float) pixelForValues.f3853y, iLineDataSet);
                    if (!(highlight2.getY() == -1.0f)) {
                        b((float) pixelForValues.f3852x, (float) pixelForValues.f3853y, c11);
                    }
                    if (highlight2.getY() >= this.mProtectionPower) {
                        float[] fArrM0 = CollectionsKt___CollectionsKt.m0(r.n(Float.valueOf(highlight2.getX()), Float.valueOf(highlight2.getY())));
                        transformer.pointValuesToPixel(fArrM0);
                        if (this.drawPowerProtectionIcon) {
                            Bitmap bitmapG = g();
                            float width = fArrM0[0] - (g().getWidth() / 2);
                            float height = fArrM0[1] - g().getHeight();
                            Highlight[] highlighted = e().getHighlighted();
                            c11.drawBitmap(bitmapG, width, height - ((highlighted == null || (highlight = (Highlight) kotlin.collections.m.t(highlighted)) == null || ((int) highlight.getX()) != ((int) highlight2.getX())) ? false : true ? 20.0f : 0.0f), this.bluePaint);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void drawLinear(android.graphics.Canvas r11, com.github.mikephil.charting.interfaces.datasets.ILineDataSet r12) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartRendererV2.drawLinear(android.graphics.Canvas, com.github.mikephil.charting.interfaces.datasets.ILineDataSet):void");
    }

    public final PowerLineChartV2 e() {
        return (PowerLineChartV2) this.mPowerlineChart.getValue();
    }

    public final Bitmap g() {
        Object value = this.powerProtectionBitmap.getValue();
        j.g(value, "<get-powerProtectionBitmap>(...)");
        return (Bitmap) value;
    }

    public final void j(boolean z11) {
        this.drawPowerProtectionIcon = z11;
    }

    public final void k(int i11) {
        this.mProtectionPower = i11;
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    protected void drawLinearFill(Canvas canvas, ILineDataSet iLineDataSet, Transformer transformer, BarLineScatterCandleBubbleRenderer.XBounds xBounds) {
    }
}
