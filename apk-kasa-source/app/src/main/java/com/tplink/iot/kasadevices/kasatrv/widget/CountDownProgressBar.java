package com.tplink.iot.kasadevices.kasatrv.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.util.a0;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.q;
import com.tplinkra.iot.events.EventConstants;
import es.n;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: CountDownProgressBar.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 X2\u00020\u0001:\u0002\u0016\u0007B!\u0012\u0006\u0010P\u001a\u00020O\u0012\b\u0010R\u001a\u0004\u0018\u00010Q\u0012\u0006\u0010S\u001a\u00020\u0004¢\u0006\u0004\bT\u0010UB\u0011\b\u0016\u0012\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bT\u0010VB\u001b\b\u0016\u0012\u0006\u0010P\u001a\u00020O\u0012\b\u0010R\u001a\u0004\u0018\u00010Q¢\u0006\u0004\bT\u0010WJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J \u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u000e\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017J\u0018\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0014J\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0016\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 J\u001e\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020 J\u000e\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u000bR\u0016\u0010#\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010)R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u0016\u0010,\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010)R\u0016\u0010-\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010)R\u0016\u0010.\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0016\u0010/\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010)R\u0014\u00101\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010:\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00100R\u0016\u0010<\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u00104R\u0016\u0010?\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010>R\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010ER\u0014\u0010J\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010ER\u0014\u0010L\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010ER\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006Y"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/widget/CountDownProgressBar;", "Landroid/view/View;", "Landroid/graphics/Canvas;", "canvas", "", "center", "Lpf0/j;", "b", "d", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "g", "h", "radius", "c", "e", "bitmapId", "Landroid/graphics/Bitmap;", "f", "", "dipValue", "a", "Lcom/tplink/iot/kasadevices/kasatrv/widget/CountDownProgressBar$b;", "callback", "setOnCountdownCircleClickListener", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "onDraw", "onTouchEvent", "timeToEnd", "", "countdownTimeStr", "j", "totalTimeSec", "boostRemainTime", "untilToTime", "i", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "setChildProtectionEnabled", "I", "countdownTime", "cycleBgColor", "progressColor", "centerTextColor", "centerTextSize", "circleWidth", "Landroid/graphics/Bitmap;", "childProtection", "Landroid/graphics/RectF;", "k", "Landroid/graphics/RectF;", "childProtectionBounds", "o", "Z", "childProtectionEnabled", "p", "editIcon", "q", "editIconBounds", "r", "Ljava/lang/String;", "untilTimeStr", "s", "heatingToStr", "v", "Landroid/graphics/Paint;", "w", "Landroid/graphics/Paint;", "countdownTextPaint", "x", "textPaint", "y", "circlePaint", "z", "bgCirclePaint", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/iot/kasadevices/kasatrv/widget/CountDownProgressBar$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "H", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CountDownProgressBar extends View {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private b callback;
    public Map<Integer, View> B;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int totalTimeSec;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int countdownTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int cycleBgColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int progressColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int centerTextColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int centerTextSize;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int circleWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Bitmap childProtection;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private RectF childProtectionBounds;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean childProtectionEnabled;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Bitmap editIcon;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private RectF editIconBounds;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private String untilTimeStr;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final String heatingToStr;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private String countdownTimeStr;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final Paint countdownTextPaint;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Paint textPaint;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final Paint circlePaint;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final Paint bgCirclePaint;

    /* JADX INFO: compiled from: CountDownProgressBar.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/widget/CountDownProgressBar$b;", "", "Lpf0/j;", "B", "I0", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void B();

        void I0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownProgressBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.B = new LinkedHashMap();
        this.totalTimeSec = 1800;
        this.countdownTime = 1800;
        this.cycleBgColor = -7829368;
        this.progressColor = InputDeviceCompat.SOURCE_ANY;
        this.centerTextColor = 1910057;
        this.centerTextSize = 48;
        this.circleWidth = (int) a(10.0f);
        this.countdownTimeStr = "30:00";
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, oo.b.CountDownProgressBar, i11, 0);
        j.g(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…defStyleAttr, 0\n        )");
        this.cycleBgColor = typedArrayObtainStyledAttributes.getColor(4, -7829368);
        this.progressColor = typedArrayObtainStyledAttributes.getColor(6, InputDeviceCompat.SOURCE_ANY);
        this.centerTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, (int) a(40.0f));
        this.circleWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, (int) a(10.0f));
        this.centerTextColor = typedArrayObtainStyledAttributes.getColor(1, ViewCompat.MEASURED_STATE_MASK);
        typedArrayObtainStyledAttributes.recycle();
        this.editIcon = f(R.drawable.ic_kasa_ke110_edit);
        String string = getContext().getString(R.string.until_to_time_str);
        j.g(string, "getContext().getString(R.string.until_to_time_str)");
        this.untilTimeStr = string;
        StringBuilder sb2 = new StringBuilder();
        p pVar = p.f81172a;
        String strB = q.b(R.string.trv_heating_to_v2);
        j.g(strB, "getString(R.string.trv_heating_to_v2)");
        String str = String.format(strB, Arrays.copyOf(new Object[]{30}, 1));
        j.g(str, "format(format, *args)");
        sb2.append(str);
        sb2.append((char) 8451);
        this.heatingToStr = sb2.toString();
        this.childProtection = f(R.drawable.ic_child_protection);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setTextSize(this.centerTextSize);
        paint.setColor(this.centerTextColor);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Regular.ttf"));
        this.countdownTextPaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        paint2.setColor(getResources().getColor(R.color.color_999999));
        paint2.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Light.ttf"));
        paint2.setTextAlign(Paint.Align.CENTER);
        this.textPaint = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setDither(true);
        paint3.setStrokeWidth(this.circleWidth);
        this.circlePaint = paint3;
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setDither(true);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(-1);
        this.bgCirclePaint = paint4;
    }

    private final float a(float dipValue) {
        return a0.d(dipValue);
    }

    private final void b(Canvas canvas, int i11) {
        int width = i11 - (this.childProtection.getWidth() / 2);
        float fA = i11 - a(90.0f);
        float f11 = width;
        this.childProtectionBounds = new RectF(f11, fA, width + this.childProtection.getWidth(), this.childProtection.getHeight() + fA);
        canvas.drawBitmap(this.childProtection, f11, fA, (Paint) null);
    }

    private final void c(Canvas canvas, int i11, int i12) {
        this.circlePaint.setColor(this.cycleBgColor);
        this.circlePaint.setStyle(Paint.Style.STROKE);
        float f11 = i11;
        canvas.drawCircle(f11, f11, i12, this.circlePaint);
        float f12 = i11 - i12;
        float f13 = i11 + i12;
        RectF rectF = new RectF(f12, f12, f13, f13);
        this.circlePaint.setColor(this.progressColor);
        this.circlePaint.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawArc(rectF, -90.0f, (this.countdownTime * 360.0f) / this.totalTimeSec, false, this.circlePaint);
    }

    private final void d(Canvas canvas, int i11) {
        this.textPaint.setTextSize(a(14.0f));
        float f11 = i11;
        canvas.drawText(this.untilTimeStr, f11, (f11 - this.textPaint.getFontMetrics().bottom) - a(30.0f), this.textPaint);
        this.textPaint.setTextSize(a(16.0f));
        canvas.drawText(this.heatingToStr, f11, (a(50.0f) + f11) - this.textPaint.getFontMetrics().bottom, this.textPaint);
    }

    private final void e(Canvas canvas, int i11) {
        Paint.FontMetrics fontMetrics = this.countdownTextPaint.getFontMetrics();
        float f11 = i11;
        float f12 = fontMetrics.bottom;
        float f13 = 2;
        float f14 = (((f12 - fontMetrics.top) / f13) + f11) - f12;
        canvas.drawText(this.countdownTimeStr, f11, f14, this.countdownTextPaint);
        float fMeasureText = f11 + (this.countdownTextPaint.measureText(this.countdownTime >= 3600 ? "00:00:00" : "00:00") / f13) + a(6.0f);
        float height = f14 - this.editIcon.getHeight();
        this.editIconBounds = new RectF(fMeasureText, height, this.editIcon.getWidth() + fMeasureText, this.editIcon.getHeight() + height);
        canvas.drawBitmap(this.editIcon, fMeasureText, height, (Paint) null);
    }

    private final Bitmap f(int bitmapId) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), bitmapId);
        j.e(drawable);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        j.g(bitmapCreateBitmap, "createBitmap(\n          …onfig.ARGB_8888\n        )");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private final boolean g(MotionEvent event) {
        b bVar;
        float x11 = event.getX();
        float y11 = event.getY();
        RectF rectF = this.childProtectionBounds;
        if (rectF == null) {
            j.y("childProtectionBounds");
            rectF = null;
        }
        if (!rectF.contains(x11, y11)) {
            return false;
        }
        if (event.getAction() == 1 && (bVar = this.callback) != null) {
            bVar.B();
        }
        return true;
    }

    private final boolean h(MotionEvent event) {
        b bVar;
        float x11 = event.getX();
        float y11 = event.getY();
        RectF rectF = this.editIconBounds;
        if (rectF == null) {
            j.y("editIconBounds");
            rectF = null;
        }
        if (!rectF.contains(x11, y11)) {
            return false;
        }
        if (event.getAction() == 1 && (bVar = this.callback) != null) {
            bVar.I0();
        }
        return true;
    }

    public final void i(int i11, int i12, String untilToTime) {
        j.h(untilToTime, "untilToTime");
        this.totalTimeSec = i11;
        this.untilTimeStr = untilToTime;
        j(i12, n.i(i12));
    }

    public final void j(int i11, String countdownTimeStr) {
        j.h(countdownTimeStr, "countdownTimeStr");
        this.countdownTime = i11;
        this.countdownTimeStr = countdownTimeStr;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        j.h(canvas, "canvas");
        int width = getWidth() / 2;
        int i11 = this.circleWidth;
        float f11 = width;
        canvas.drawCircle(f11, f11, width - i11, this.bgCirclePaint);
        c(canvas, width, width - (i11 / 2));
        e(canvas, width);
        d(canvas, width);
        if (this.childProtectionEnabled) {
            b(canvas, width);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i11, int i12) {
        int i13 = getResources().getDisplayMetrics().widthPixels;
        int i14 = getResources().getDisplayMetrics().heightPixels;
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        double dMin = (int) Math.min(i13, size);
        double dMin2 = (int) Math.min(i14, size2);
        setMeasuredDimension((int) Math.min(dMin, dMin2), (int) Math.min(dMin, dMin2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        j.h(event, "event");
        if (h(event)) {
            return true;
        }
        if (this.childProtectionEnabled && g(event)) {
            return true;
        }
        return super.onTouchEvent(event);
    }

    public final void setChildProtectionEnabled(boolean z11) {
        this.childProtectionEnabled = z11;
        invalidate();
    }

    public final void setOnCountdownCircleClickListener(b callback) {
        j.h(callback, "callback");
        this.callback = callback;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CountDownProgressBar(Context context) {
        this(context, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CountDownProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        j.h(context, "context");
    }
}
