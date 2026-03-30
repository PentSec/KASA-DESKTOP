package com.tplink.iot.widget.ths;

import a30.d;
import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tplink.iot.widget.progress.MultistageProgress;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import n00.a;

/* JADX INFO: compiled from: ComfortRangeView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010:\u001a\u000209\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>J.\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J&\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007J&\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0007R\"\u0010\u0013\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001e\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010'\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u00102\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u00108\u001a\u0002038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u0006?"}, d2 = {"Lcom/tplink/iot/widget/ths/ComfortRangeView;", "Landroid/widget/RelativeLayout;", "", "min", "max", "lower", "higher", "", "unit", "Lpf0/j;", "setValue", "b", "a", "Lcom/tplink/iot/widget/progress/MultistageProgress;", "Lcom/tplink/iot/widget/progress/MultistageProgress;", "getProgressView", "()Lcom/tplink/iot/widget/progress/MultistageProgress;", "setProgressView", "(Lcom/tplink/iot/widget/progress/MultistageProgress;)V", "progressView", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "getTvLower", "()Landroid/widget/TextView;", "setTvLower", "(Landroid/widget/TextView;)V", "tvLower", "c", "getTvHigher", "setTvHigher", "tvHigher", "Landroid/widget/RelativeLayout$LayoutParams;", "d", "Landroid/widget/RelativeLayout$LayoutParams;", "getLowerLayoutParams", "()Landroid/widget/RelativeLayout$LayoutParams;", "lowerLayoutParams", "e", "getHigherLayoutParams", "higherLayoutParams", "", "f", "[I", "getColors", "()[I", "colors", "g", "I", "getMinMargin", "()I", "minMargin", "Landroid/graphics/Paint;", "i", "Landroid/graphics/Paint;", "getMeasurePaint", "()Landroid/graphics/Paint;", "measurePaint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ComfortRangeView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private MultistageProgress progressView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TextView tvLower;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TextView tvHigher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final RelativeLayout.LayoutParams lowerLayoutParams;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final RelativeLayout.LayoutParams higherLayoutParams;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int[] colors;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int minMargin;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Paint measurePaint;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f63577k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComfortRangeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f63577k = new LinkedHashMap();
        this.lowerLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(21);
        this.higherLayoutParams = layoutParams;
        this.colors = m.i() ? kotlin.collections.m.L(new Integer[]{-44714, -16724812, -44714}) : kotlin.collections.m.L(new Integer[]{-54956, -14955521, -54956});
        this.minMargin = d.a(12, context);
        Paint paint = new Paint();
        this.measurePaint = paint;
        LayoutInflater.from(context).inflate(R.layout.view_ths_comfort_range, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.progress);
        j.g(viewFindViewById, "findViewById(R.id.progress)");
        this.progressView = (MultistageProgress) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tv_lower);
        j.g(viewFindViewById2, "findViewById(R.id.tv_lower)");
        this.tvLower = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tv_higher);
        j.g(viewFindViewById3, "findViewById(R.id.tv_higher)");
        this.tvHigher = (TextView) viewFindViewById3;
        this.progressView.a(0);
        paint.setTextSize(this.tvLower.getTextSize());
    }

    public final int a(int min, int max, int higher, String lower) {
        j.h(lower, "lower");
        float width = (((this.progressView.getWidth() / (max - min)) * (max - higher)) + d.a(24, getContext())) - this.tvHigher.getWidth();
        int width2 = this.progressView.getWidth() - ((int) this.measurePaint.measureText(lower));
        int i11 = this.minMargin;
        return width < ((float) i11) ? i11 : width > ((float) width2) ? width2 : (int) width;
    }

    public final int b(int min, int max, int lower, String higher) {
        j.h(higher, "higher");
        float width = (((this.progressView.getWidth() / (max - min)) * (lower - min)) + d.a(24, getContext())) - this.tvLower.getWidth();
        int width2 = this.progressView.getWidth() - ((int) this.measurePaint.measureText(higher));
        int i11 = this.minMargin;
        return width < ((float) i11) ? i11 : width > ((float) width2) ? width2 : (int) width;
    }

    public final int[] getColors() {
        return this.colors;
    }

    public final RelativeLayout.LayoutParams getHigherLayoutParams() {
        return this.higherLayoutParams;
    }

    public final RelativeLayout.LayoutParams getLowerLayoutParams() {
        return this.lowerLayoutParams;
    }

    public final Paint getMeasurePaint() {
        return this.measurePaint;
    }

    public final int getMinMargin() {
        return this.minMargin;
    }

    public final MultistageProgress getProgressView() {
        return this.progressView;
    }

    public final TextView getTvHigher() {
        return this.tvHigher;
    }

    public final TextView getTvLower() {
        return this.tvLower;
    }

    public final void setProgressView(MultistageProgress multistageProgress) {
        j.h(multistageProgress, "<set-?>");
        this.progressView = multistageProgress;
    }

    public final void setTvHigher(TextView textView) {
        j.h(textView, "<set-?>");
        this.tvHigher = textView;
    }

    public final void setTvLower(TextView textView) {
        j.h(textView, "<set-?>");
        this.tvLower = textView;
    }

    public final void setValue(int i11, int i12, int i13, int i14, String unit) {
        j.h(unit, "unit");
        float f11 = i13;
        float f12 = i14;
        this.progressView.setColors(this.colors, (Float[]) r.e(Float.valueOf(f11 - i11), Float.valueOf(f12 - f11), Float.valueOf(i12 - f12)).toArray(new Float[0]));
        this.progressView.setElevation(0.0f);
        TextView textView = this.tvLower;
        p pVar = p.f81172a;
        String str = String.format("%d%s", Arrays.copyOf(new Object[]{Integer.valueOf(i13), unit}, 2));
        j.g(str, "format(format, *args)");
        textView.setText(str);
        TextView textView2 = this.tvHigher;
        String str2 = String.format("%d%s", Arrays.copyOf(new Object[]{Integer.valueOf(i14), unit}, 2));
        j.g(str2, "format(format, *args)");
        textView2.setText(str2);
        this.lowerLayoutParams.setMargins(b(i11, i12, i13, i14 + unit), 0, 0, 0);
        if (a.d(getContext())) {
            this.lowerLayoutParams.setMargins(0, 0, b(i11, i12, i13, i14 + unit), 0);
        }
        this.tvLower.setLayoutParams(this.lowerLayoutParams);
        this.higherLayoutParams.setMargins(0, 0, a(i11, i12, i14, i13 + unit), 0);
        if (a.d(getContext())) {
            this.higherLayoutParams.setMargins(a(i11, i12, i14, i13 + unit), 0, 0, 0);
        }
        this.tvHigher.setLayoutParams(this.higherLayoutParams);
    }
}
