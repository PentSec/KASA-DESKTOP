package com.tplink.iot.devices.ths.view.chart;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.renderer.LineChartRenderer;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.m;
import kotlin.collections.s;
import kotlin.collections.v;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;

/* JADX INFO: compiled from: TempHumidityBaseChartRenderer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010$\u001a\u00020 \u0012\u0006\u0010)\u001a\u00020%\u0012\u0006\u0010.\u001a\u00020*¢\u0006\u0004\bS\u0010TJ\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002J\f\u0010\u0005\u001a\u00020\u0003*\u00020\u0002H\u0002J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J(\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J0\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\fH\u0002J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J$\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tR\u0017\u0010$\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010)\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b\u0014\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010.\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u0018\u00101\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010/R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u00103\u001a\u0004\b4\u00105R\u001b\u00109\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u00103\u001a\u0004\b7\u00108R\u0017\u0010>\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b\u000b\u0010;\u001a\u0004\b<\u0010=R$\u0010B\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010;\u001a\u0004\b?\u0010=\"\u0004\b@\u0010AR\u001b\u0010D\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\bC\u00108R\u001b\u0010F\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u00103\u001a\u0004\bE\u00108R\u001b\u0010H\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\bG\u00108R\u0014\u0010I\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010;R\u0014\u0010K\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010JR\u0014\u0010L\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010JR\u0014\u0010N\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010JR\u0014\u0010P\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010JR\u0014\u0010R\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\bQ\u0010J¨\u0006U"}, d2 = {"Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseChartRenderer;", "Lcom/github/mikephil/charting/renderer/LineChartRenderer;", "Lcom/github/mikephil/charting/data/Entry;", "", "m", "o", "Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;", "dataSet", "", "", "l", "h", "Landroid/graphics/Canvas;", "c", "Lpf0/j;", "e", "Landroid/graphics/Path;", "path", "isHigh", "isTemp", "b", "n", "start", "end", "", "phaseY", "g", "canvas", "d", "drawHorizontalBezier", "drawData", "a", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "f", "()Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;", "chart", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "getAnimator", "()Lcom/github/mikephil/charting/animation/ChartAnimator;", "animator", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "getViewPortHandler", "()Lcom/github/mikephil/charting/utils/ViewPortHandler;", "viewPortHandler", "Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;", "higherSet", "lowerSet", "Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseChart;", "Lpf0/f;", "j", "()Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseChart;", "mTHSChart", "i", "()I", "exceptionColor", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "getExceptionPathPaint", "()Landroid/graphics/Paint;", "exceptionPathPaint", "getGradientPaint", "setGradientPaint", "(Landroid/graphics/Paint;)V", "gradientPaint", "k", "noDataPathColor", "getNoDataFillPathGradientStartColor", "noDataFillPathGradientStartColor", "getWhiteGradientStartColor", "whiteGradientStartColor", "noDataPathPaint", "I", "highTempFillStartColor", "highTempFillEndColor", "p", "highHumidityFillStartColor", "q", "highHumidityFillEndColor", "r", "whiteFillStartColor", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/LineDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHumidityBaseChartRenderer extends LineChartRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LineDataProvider chart;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ChartAnimator animator;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ViewPortHandler viewPortHandler;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ILineDataSet higherSet;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ILineDataSet lowerSet;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTHSChart;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f exceptionColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Paint exceptionPathPaint;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Paint gradientPaint;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final pf0.f noDataPathColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f noDataFillPathGradientStartColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final pf0.f whiteGradientStartColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final Paint noDataPathPaint;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final int highTempFillStartColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int highTempFillEndColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int highHumidityFillStartColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int highHumidityFillEndColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int whiteFillStartColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempHumidityBaseChartRenderer(LineDataProvider chart, ChartAnimator animator, ViewPortHandler viewPortHandler) {
        super(chart, animator, viewPortHandler);
        kotlin.jvm.internal.j.h(chart, "chart");
        kotlin.jvm.internal.j.h(animator, "animator");
        kotlin.jvm.internal.j.h(viewPortHandler, "viewPortHandler");
        this.chart = chart;
        this.animator = animator;
        this.viewPortHandler = viewPortHandler;
        this.mTHSChart = kotlin.b.b(new yf0.a<TempHumidityBaseChart>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChartRenderer$mTHSChart$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final TempHumidityBaseChart invoke() {
                LineDataProvider chart2 = this.this$0.getChart();
                kotlin.jvm.internal.j.f(chart2, "null cannot be cast to non-null type com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChart");
                return (TempHumidityBaseChart) chart2;
            }
        });
        this.exceptionColor = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChartRenderer$exceptionColor$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Integer invoke() {
                return Integer.valueOf(ContextCompat.getColor(AppContext.f64084c, R.color.common_iot_red));
            }
        });
        Paint paint = new Paint();
        paint.setColor(i());
        paint.setFlags(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(Utils.convertDpToPixel(2.0f));
        this.exceptionPathPaint = paint;
        this.noDataPathColor = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChartRenderer$noDataPathColor$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Integer invoke() {
                return Integer.valueOf(ContextCompat.getColor(AppContext.f64084c, R.color.ths_no_data_path_color));
            }
        });
        this.noDataFillPathGradientStartColor = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChartRenderer$noDataFillPathGradientStartColor$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Integer invoke() {
                return Integer.valueOf(ContextCompat.getColor(AppContext.f64084c, R.color.ths_no_data_gradient_fill_color));
            }
        });
        this.whiteGradientStartColor = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChartRenderer$whiteGradientStartColor$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Integer invoke() {
                return Integer.valueOf(ContextCompat.getColor(AppContext.f64084c, R.color.common_white_color_transparent_80));
            }
        });
        Paint paint2 = new Paint();
        paint2.setColor(k());
        paint2.setFlags(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(Utils.convertDpToPixel(2.0f));
        paint2.setPathEffect(new DashPathEffect(m.K(new Float[]{Float.valueOf(Utils.convertDpToPixel(2.0f)), Float.valueOf(Utils.convertDpToPixel(2.0f))}), 0.0f));
        this.noDataPathPaint = paint2;
        this.highTempFillStartColor = 1728029466;
        this.highTempFillEndColor = 184525594;
        this.highHumidityFillStartColor = com.tplink.libbaseui.base.core.m.i() ? 1711328436 : 1713032191;
        this.highHumidityFillEndColor = com.tplink.libbaseui.base.core.m.i() ? 167824564 : 169528319;
        this.whiteFillStartColor = -855638017;
    }

    private final void b(Canvas canvas, Path path, boolean z11, boolean z12) {
        RectF rectF = new RectF();
        int i11 = 0;
        path.computeBounds(rectF, false);
        float f11 = rectF.left;
        float f12 = rectF.top;
        float f13 = rectF.bottom;
        int i12 = (z11 && z12) ? this.highTempFillStartColor : (!z11 || z12) ? this.whiteFillStartColor : this.highHumidityFillStartColor;
        if (z11 && z12) {
            i11 = this.highTempFillEndColor;
        } else if (z11 && !z12) {
            i11 = this.highHumidityFillEndColor;
        }
        LinearGradient linearGradient = new LinearGradient(f11, f12, f11, f13, i12, i11, Shader.TileMode.CLAMP);
        Paint paint = this.gradientPaint;
        if (paint == null) {
            Paint paint2 = new Paint();
            paint2.setFlags(1);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setShader(linearGradient);
            this.gradientPaint = paint2;
        } else {
            kotlin.jvm.internal.j.e(paint);
            paint.setShader(linearGradient);
        }
        canvas.save();
        canvas.clipPath(path);
        Paint paint3 = this.gradientPaint;
        kotlin.jvm.internal.j.e(paint3);
        canvas.drawPath(path, paint3);
        canvas.restore();
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r0v28, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r1v16, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r1v26, types: [com.github.mikephil.charting.data.Entry] */
    private final void c(Canvas canvas) {
        ILineDataSet iLineDataSet;
        Path path;
        Path path2;
        Path path3;
        Transformer transformer;
        Paint paint;
        Paint paint2;
        int i11;
        float f11;
        Path path4;
        Canvas canvas2;
        Path path5;
        Transformer transformer2;
        TempHumidityBaseChartRenderer tempHumidityBaseChartRenderer;
        int i12;
        int i13;
        Path path6;
        TempHumidityBaseChartRenderer tempHumidityBaseChartRenderer2 = this;
        float phaseY = tempHumidityBaseChartRenderer2.mAnimator.getPhaseY();
        ILineDataSet iLineDataSet2 = tempHumidityBaseChartRenderer2.higherSet;
        kotlin.jvm.internal.j.e(iLineDataSet2);
        ILineDataSet iLineDataSet3 = tempHumidityBaseChartRenderer2.lowerSet;
        kotlin.jvm.internal.j.e(iLineDataSet3);
        List listQ0 = CollectionsKt___CollectionsKt.q0(tempHumidityBaseChartRenderer2.h(iLineDataSet2));
        Path path7 = new Path();
        Path path8 = new Path();
        Path path9 = new Path();
        Path path10 = new Path();
        Path path11 = new Path();
        Path path12 = new Path();
        float f12 = j().getAxisLeft().mAxisMinimum;
        new Path().addRect(0.0f, j().getAxisLeft().mAxisMaximum, j().getXAxis().mAxisMaximum, f12, Path.Direction.CW);
        Transformer transformer3 = tempHumidityBaseChartRenderer2.mChart.getTransformer(iLineDataSet2.getAxisDependency());
        Paint paint3 = new Paint();
        paint3.setColor(iLineDataSet2.getColor());
        Transformer transformer4 = transformer3;
        paint3.setStrokeWidth(Utils.convertDpToPixel(2.0f));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setFlags(1);
        Paint paint4 = new Paint();
        Paint paint5 = paint3;
        paint4.setColor(iLineDataSet3.getColor());
        paint4.setStrokeWidth(Utils.convertDpToPixel(2.0f));
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setFlags(1);
        Paint paint6 = paint4;
        tempHumidityBaseChartRenderer2.mXBounds.set(tempHumidityBaseChartRenderer2.mChart, tempHumidityBaseChartRenderer2.higherSet);
        int iB = tf0.c.b(0, listQ0.size() - 1, 2);
        if (iB >= 0) {
            int i14 = 0;
            while (true) {
                int iIntValue = ((Number) listQ0.get(i14)).intValue();
                int i15 = iB;
                int iIntValue2 = ((Number) listQ0.get(i14 + 1)).intValue();
                path3 = path9;
                List listQ02 = CollectionsKt___CollectionsKt.q0(tempHumidityBaseChartRenderer2.a(iLineDataSet2, iIntValue, iIntValue2));
                List listQ03 = CollectionsKt___CollectionsKt.q0(tempHumidityBaseChartRenderer2.a(iLineDataSet3, iIntValue, iIntValue2));
                int i16 = i14;
                boolean z11 = false;
                int iB2 = tf0.c.b(0, listQ02.size() - 1, 2);
                if (iB2 >= 0) {
                    int i17 = 0;
                    while (true) {
                        int iIntValue3 = ((Number) listQ02.get(i17)).intValue();
                        int iIntValue4 = ((Number) listQ02.get(i17 + 1)).intValue();
                        path8.reset();
                        path11.reset();
                        int i18 = i15;
                        List list = listQ02;
                        int i19 = iB2;
                        i13 = i18;
                        path2 = path8;
                        paint = paint5;
                        i12 = i16;
                        path = path7;
                        i11 = 2;
                        ILineDataSet iLineDataSet4 = iLineDataSet2;
                        iLineDataSet = iLineDataSet2;
                        transformer = transformer4;
                        paint2 = paint6;
                        f11 = f12;
                        path4 = path12;
                        g(iLineDataSet4, iIntValue3, iIntValue4, phaseY, path11);
                        path4.addPath(path11);
                        if (i17 == i19) {
                            break;
                        }
                        i17 += 2;
                        path12 = path4;
                        iB2 = i19;
                        f12 = f11;
                        path7 = path;
                        listQ02 = list;
                        iLineDataSet2 = iLineDataSet;
                        paint5 = paint;
                        paint6 = paint2;
                        transformer4 = transformer;
                        z11 = false;
                        i15 = i13;
                        i16 = i12;
                        path8 = path2;
                    }
                } else {
                    iLineDataSet = iLineDataSet2;
                    path2 = path8;
                    transformer = transformer4;
                    paint = paint5;
                    paint2 = paint6;
                    i12 = i16;
                    i13 = i15;
                    f11 = f12;
                    path4 = path12;
                    path = path7;
                    i11 = 2;
                }
                int iB3 = tf0.c.b(0, listQ03.size() - 1, i11);
                if (iB3 >= 0) {
                    List list2 = listQ03;
                    int i21 = 0;
                    while (true) {
                        int iIntValue5 = ((Number) list2.get(i21)).intValue();
                        int iIntValue6 = ((Number) list2.get(i21 + 1)).intValue();
                        Float fG = j().g(iLineDataSet3, iLineDataSet3.getEntryForIndex(iIntValue6).getX());
                        kotlin.jvm.internal.j.e(fG);
                        fG.floatValue();
                        path10.reset();
                        path11.reset();
                        List list3 = list2;
                        g(iLineDataSet3, iIntValue5, iIntValue6, phaseY, path11);
                        path6 = path11;
                        path4.addPath(path6);
                        if (i21 == iB3) {
                            break;
                        }
                        i21 += 2;
                        path11 = path6;
                        list2 = list3;
                    }
                } else {
                    path6 = path11;
                }
                if (i12 == i13) {
                    break;
                }
                i14 = i12 + 2;
                path11 = path6;
                iB = i13;
                path12 = path4;
                f12 = f11;
                path8 = path2;
                path7 = path;
                path9 = path3;
                iLineDataSet2 = iLineDataSet;
                paint5 = paint;
                paint6 = paint2;
                transformer4 = transformer;
                tempHumidityBaseChartRenderer2 = this;
            }
        } else {
            iLineDataSet = iLineDataSet2;
            path = path7;
            path2 = path8;
            path3 = path9;
            transformer = transformer4;
            paint = paint5;
            paint2 = paint6;
            i11 = 2;
            f11 = f12;
            path4 = path12;
        }
        int iB4 = tf0.c.b(0, listQ0.size() - 1, i11);
        if (iB4 >= 0) {
            int i22 = 0;
            while (true) {
                int iIntValue7 = ((Number) listQ0.get(i22)).intValue();
                int iIntValue8 = ((Number) listQ0.get(i22 + 1)).intValue();
                path.reset();
                path2.reset();
                g(iLineDataSet, iIntValue7, iIntValue8, phaseY, path);
                Path path13 = path2;
                Path path14 = path;
                path13.set(path14);
                ILineDataSet iLineDataSet5 = iLineDataSet;
                float f13 = f11 * phaseY;
                path13.lineTo(iLineDataSet5.getEntryForIndex(iIntValue8).getX(), f13);
                path13.lineTo(iLineDataSet5.getEntryForIndex(iIntValue7).getX(), f13);
                path13.close();
                Transformer transformer5 = transformer;
                transformer5.pathValueToPixel(path13);
                path5 = path4;
                List list4 = listQ0;
                canvas2 = canvas;
                b(canvas2, path13, true, n(this.higherSet));
                path3.reset();
                path10.reset();
                tempHumidityBaseChartRenderer = this;
                int i23 = iB4;
                transformer2 = transformer5;
                int i24 = i22;
                g(iLineDataSet3, iIntValue7, iIntValue8, phaseY, path3);
                Path path15 = path3;
                path10.set(path15);
                path10.lineTo(iLineDataSet3.getEntryForIndex(iIntValue8).getX(), f13);
                path10.lineTo(iLineDataSet3.getEntryForIndex(iIntValue7).getX(), f13);
                path10.close();
                transformer2.pathValueToPixel(path10);
                tempHumidityBaseChartRenderer.b(canvas2, path10, false, tempHumidityBaseChartRenderer.n(tempHumidityBaseChartRenderer.lowerSet));
                transformer2.pathValueToPixel(path14);
                Paint paint7 = paint;
                canvas2.drawPath(path14, paint7);
                transformer2.pathValueToPixel(path15);
                Paint paint8 = paint2;
                canvas2.drawPath(path15, paint8);
                if (i24 == i23) {
                    break;
                }
                i22 = i24 + 2;
                path3 = path15;
                paint = paint7;
                paint2 = paint8;
                transformer = transformer2;
                path = path14;
                listQ0 = list4;
                path4 = path5;
                iLineDataSet = iLineDataSet5;
                path2 = path13;
                iB4 = i23;
            }
        } else {
            canvas2 = canvas;
            path5 = path4;
            transformer2 = transformer;
            tempHumidityBaseChartRenderer = this;
        }
        Path path16 = path5;
        transformer2.pathValueToPixel(path16);
        canvas2.drawPath(path16, tempHumidityBaseChartRenderer.exceptionPathPaint);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0127  */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void d(android.graphics.Canvas r17) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChartRenderer.d(android.graphics.Canvas):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v8 */
    private final void e(Canvas canvas, ILineDataSet iLineDataSet) {
        Paint paint;
        float f11;
        Path path;
        Path path2;
        ?? r13;
        TempHumidityBaseChartRenderer tempHumidityBaseChartRenderer;
        Canvas canvas2;
        int i11;
        int i12;
        TempHumidityBaseChartRenderer tempHumidityBaseChartRenderer2 = this;
        ILineDataSet iLineDataSet2 = iLineDataSet;
        float phaseY = tempHumidityBaseChartRenderer2.mAnimator.getPhaseY();
        ?? Q0 = CollectionsKt___CollectionsKt.q0(tempHumidityBaseChartRenderer2.h(iLineDataSet2));
        Path path3 = new Path();
        Path path4 = new Path();
        Path path5 = new Path();
        Path path6 = new Path();
        Transformer transformer = tempHumidityBaseChartRenderer2.mChart.getTransformer(iLineDataSet.getAxisDependency());
        float f12 = j().getAxisLeft().mAxisMinimum;
        Paint paint2 = new Paint();
        paint2.setColor(iLineDataSet.getColor());
        paint2.setStrokeWidth(Utils.convertDpToPixel(2.0f));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setFlags(1);
        int iB = tf0.c.b(0, Q0.size() - 1, 2);
        if (iB >= 0) {
            int i13 = 0;
            while (true) {
                List listQ0 = CollectionsKt___CollectionsKt.q0(tempHumidityBaseChartRenderer2.a(iLineDataSet2, ((Number) Q0.get(i13)).intValue(), ((Number) Q0.get(i13 + 1)).intValue()));
                int i14 = i13;
                Paint paint3 = paint2;
                boolean z11 = false;
                int iB2 = tf0.c.b(0, listQ0.size() - 1, 2);
                if (iB2 >= 0) {
                    int i15 = 0;
                    while (true) {
                        int iIntValue = ((Number) listQ0.get(i15)).intValue();
                        int iIntValue2 = ((Number) listQ0.get(i15 + 1)).intValue();
                        path3.reset();
                        i11 = iB;
                        i12 = i14;
                        path2 = path6;
                        int i16 = iB2;
                        List list = listQ0;
                        path = path5;
                        paint = paint3;
                        r13 = z11;
                        f11 = f12;
                        g(iLineDataSet, iIntValue, iIntValue2, phaseY, path3);
                        transformer.pathValueToPixel(path3);
                        path4.addPath(path3);
                        if (i15 == i16) {
                            break;
                        }
                        i15 += 2;
                        iB = i11;
                        z11 = r13 == true ? 1 : 0;
                        iB2 = i16;
                        path6 = path2;
                        listQ0 = list;
                        path5 = path;
                        f12 = f11;
                        paint3 = paint;
                        i14 = i12;
                    }
                } else {
                    i11 = iB;
                    path = path5;
                    i12 = i14;
                    paint = paint3;
                    r13 = 0;
                    f11 = f12;
                    path2 = path6;
                }
                if (i12 == i11) {
                    break;
                }
                i13 = i12 + 2;
                tempHumidityBaseChartRenderer2 = this;
                iLineDataSet2 = iLineDataSet;
                iB = i11;
                boolean z12 = r13 == true ? 1 : 0;
                path6 = path2;
                path5 = path;
                f12 = f11;
                paint2 = paint;
            }
        } else {
            paint = paint2;
            f11 = f12;
            path = path5;
            path2 = path6;
            r13 = 0;
        }
        int iB3 = tf0.c.b(r13, Q0.size() - 1, 2);
        if (iB3 >= 0) {
            ?? r72 = r13;
            while (true) {
                int iIntValue3 = ((Number) Q0.get(r72)).intValue();
                int iIntValue4 = ((Number) Q0.get(r72 + 1)).intValue();
                path.reset();
                g(iLineDataSet, iIntValue3, iIntValue4, phaseY, path);
                Path path7 = path2;
                Path path8 = path;
                path7.set(path8);
                float f13 = f11 * phaseY;
                path7.lineTo(iLineDataSet.getEntryForIndex(iIntValue4).getX(), f13);
                path7.lineTo(iLineDataSet.getEntryForIndex(iIntValue3).getX(), f13);
                path7.close();
                transformer.pathValueToPixel(path7);
                String label = iLineDataSet.getLabel();
                kotlin.jvm.internal.j.g(label, "dataSet.label");
                tempHumidityBaseChartRenderer = this;
                canvas2 = canvas;
                tempHumidityBaseChartRenderer.b(canvas2, path7, true, StringsKt__StringsKt.F(label, "Temperature", r13, 2, null));
                transformer.pathValueToPixel(path8);
                Paint paint4 = paint;
                canvas2.drawPath(path8, paint4);
                if (r72 == iB3) {
                    break;
                }
                path = path8;
                path2 = path7;
                paint = paint4;
                r72 += 2;
            }
        } else {
            tempHumidityBaseChartRenderer = this;
            canvas2 = canvas;
        }
        canvas2.drawPath(path4, tempHumidityBaseChartRenderer.exceptionPathPaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    private final void g(ILineDataSet iLineDataSet, int i11, int i12, float f11, Path path) {
        ?? entryForIndex = iLineDataSet.getEntryForIndex(i11);
        path.moveTo(entryForIndex.getX(), entryForIndex.getY() * f11);
        int i13 = i11 + 1;
        if (i13 > i12) {
            return;
        }
        ?? r12 = entryForIndex;
        while (true) {
            ?? entryForIndex2 = iLineDataSet.getEntryForIndex(i13);
            float x11 = r12.getX() + ((entryForIndex2.getX() - r12.getX()) / 2.0f);
            path.cubicTo(x11, r12.getY() * f11, x11, entryForIndex2.getY() * f11, entryForIndex2.getX(), entryForIndex2.getY() * f11);
            if (i13 == i12) {
                return;
            }
            i13++;
            r12 = entryForIndex2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.util.List<java.lang.Integer> h(com.github.mikephil.charting.interfaces.datasets.ILineDataSet r11) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChartRenderer.h(com.github.mikephil.charting.interfaces.datasets.ILineDataSet):java.util.List");
    }

    private final int i() {
        return ((Number) this.exceptionColor.getValue()).intValue();
    }

    private final TempHumidityBaseChart j() {
        return (TempHumidityBaseChart) this.mTHSChart.getValue();
    }

    private final int k() {
        return ((Number) this.noDataPathColor.getValue()).intValue();
    }

    private final List<Integer> l(ILineDataSet dataSet) {
        ArrayList arrayList = new ArrayList();
        Entry firstEntry = dataSet.getEntryForIndex(this.mXBounds.min);
        BarLineScatterCandleBubbleRenderer.XBounds xBounds = this.mXBounds;
        Entry lastEntry = dataSet.getEntryForIndex(xBounds.min + xBounds.range);
        kotlin.jvm.internal.j.g(firstEntry, "firstEntry");
        if (o(firstEntry)) {
            Entry entryForIndex = dataSet.getEntryForIndex(this.mXBounds.min + 1);
            kotlin.jvm.internal.j.g(entryForIndex, "dataSet.getEntryForIndex(mXBounds.min + 1)");
            if (m(entryForIndex)) {
                arrayList.add(Integer.valueOf(this.mXBounds.min));
            }
        }
        kotlin.jvm.internal.j.g(lastEntry, "lastEntry");
        if (o(lastEntry)) {
            BarLineScatterCandleBubbleRenderer.XBounds xBounds2 = this.mXBounds;
            Entry entryForIndex2 = dataSet.getEntryForIndex((xBounds2.min + xBounds2.range) - 1);
            kotlin.jvm.internal.j.g(entryForIndex2, "dataSet.getEntryForIndex…min + mXBounds.range - 1)");
            if (m(entryForIndex2)) {
                BarLineScatterCandleBubbleRenderer.XBounds xBounds3 = this.mXBounds;
                arrayList.add(Integer.valueOf(xBounds3.min + xBounds3.range));
            }
        }
        BarLineScatterCandleBubbleRenderer.XBounds xBounds4 = this.mXBounds;
        int i11 = xBounds4.min;
        int i12 = i11 + xBounds4.range;
        for (int i13 = i11 + 1; i13 < i12; i13++) {
            Entry entry = dataSet.getEntryForIndex(i13);
            kotlin.jvm.internal.j.g(entry, "entry");
            if (o(entry)) {
                Entry entryForIndex3 = dataSet.getEntryForIndex(i13 - 1);
                kotlin.jvm.internal.j.g(entryForIndex3, "dataSet.getEntryForIndex(i - 1)");
                if (m(entryForIndex3)) {
                    Entry entryForIndex4 = dataSet.getEntryForIndex(i13 + 1);
                    kotlin.jvm.internal.j.g(entryForIndex4, "dataSet.getEntryForIndex(i + 1)");
                    if (m(entryForIndex4)) {
                        arrayList.add(Integer.valueOf(i13));
                    }
                }
            }
        }
        return arrayList;
    }

    private final boolean m(Entry entry) {
        return ((int) entry.getY()) == -1000;
    }

    private final boolean n(ILineDataSet dataSet) {
        if (dataSet == null) {
            return false;
        }
        String label = dataSet.getLabel();
        kotlin.jvm.internal.j.g(label, "dataSet.label");
        return StringsKt__StringsKt.F(label, "Temperature", false, 2, null);
    }

    private final boolean o(Entry entry) {
        return ((int) entry.getY()) != -1000;
    }

    public final List<Integer> a(ILineDataSet dataSet, int start, int end) {
        kotlin.jvm.internal.j.h(dataSet, "dataSet");
        ArrayList arrayList = new ArrayList();
        List<Number> list = j().getExceptionListMap().get(dataSet.getLabel());
        if (list != null) {
            List<Number> list2 = list;
            ArrayList arrayList2 = new ArrayList(s.s(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(Float.valueOf(((Number) it.next()).floatValue()));
            }
            if ((end - start) + 1 != 2) {
                if (!(((Number) arrayList2.get(start)).floatValue() == 0.0f)) {
                    if (!(((Number) arrayList2.get(start + 1)).floatValue() == 0.0f)) {
                        arrayList.add(Integer.valueOf(start));
                    }
                }
                if (!(((Number) arrayList2.get(end)).floatValue() == 0.0f)) {
                    if (!(((Number) arrayList2.get(end + (-1))).floatValue() == 0.0f)) {
                        arrayList.add(Integer.valueOf(end));
                    }
                }
                for (int i11 = start + 1; i11 < end; i11++) {
                    if (!(((Number) arrayList2.get(i11)).floatValue() == 0.0f)) {
                        if ((!(((Number) arrayList2.get(i11 + (-1))).floatValue() == 0.0f)) ^ (!(((Number) arrayList2.get(i11 + 1)).floatValue() == 0.0f))) {
                            arrayList.add(Integer.valueOf(i11));
                        }
                    }
                }
            } else if (!(((Number) arrayList2.get(start)).floatValue() == 0.0f)) {
                if (!(((Number) arrayList2.get(end)).floatValue() == 0.0f)) {
                    arrayList.add(Integer.valueOf(start));
                    arrayList.add(Integer.valueOf(end));
                }
            }
            v.v(arrayList);
        }
        return arrayList;
    }

    @Override // com.github.mikephil.charting.renderer.LineChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawData(Canvas c11) {
        kotlin.jvm.internal.j.h(c11, "c");
        int chartWidth = (int) this.mViewPortHandler.getChartWidth();
        int chartHeight = (int) this.mViewPortHandler.getChartHeight();
        WeakReference<Bitmap> weakReference = this.mDrawBitmap;
        Bitmap bitmapCreateBitmap = weakReference == null ? null : weakReference.get();
        if (bitmapCreateBitmap == null || bitmapCreateBitmap.getWidth() != chartWidth || bitmapCreateBitmap.getHeight() != chartHeight) {
            if (chartWidth <= 0 || chartHeight <= 0) {
                return;
            }
            bitmapCreateBitmap = Bitmap.createBitmap(chartWidth, chartHeight, this.mBitmapConfig);
            this.mDrawBitmap = new WeakReference<>(bitmapCreateBitmap);
            this.mBitmapCanvas = new Canvas(bitmapCreateBitmap);
        }
        kotlin.jvm.internal.j.e(bitmapCreateBitmap);
        bitmapCreateBitmap.eraseColor(0);
        LineData lineData = this.mChart.getLineData();
        c11.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.mRenderPaint);
        if (lineData.getDataSets().size() == 1) {
            Object obj = lineData.getDataSets().get(0);
            kotlin.jvm.internal.j.g(obj, "lineData.dataSets[0]");
            e(c11, (ILineDataSet) obj);
        } else {
            for (T t11 : lineData.getDataSets()) {
                drawDataSet(c11, t11);
                String label = t11.getLabel();
                kotlin.jvm.internal.j.g(label, "set.label");
                if (t.C(label, "highest", false, 2, null)) {
                    this.higherSet = t11;
                } else {
                    this.lowerSet = t11;
                }
            }
            c(c11);
        }
        d(c11);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005c  */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    @Override // com.github.mikephil.charting.renderer.LineChartRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void drawHorizontalBezier(com.github.mikephil.charting.interfaces.datasets.ILineDataSet r22) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChartRenderer.drawHorizontalBezier(com.github.mikephil.charting.interfaces.datasets.ILineDataSet):void");
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final LineDataProvider getChart() {
        return this.chart;
    }
}
