package com.tplink.iot.kasadevices.kasatrv.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.SeekBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libbaseui.base.utils.q;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import es.n;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.v;
import kotlin.jvm.internal.j;
import pf0.f;

/* JADX INFO: compiled from: DiscreteSeekBar.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0017B'\b\u0007\u0012\u0006\u0010-\u001a\u00020,\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\b\b\u0002\u00100\u001a\u00020\u0007¢\u0006\u0004\b1\u00102J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0014\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007J\u0010\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u001d\u0010!\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\u001b\u0010)\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010%R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u00063"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/widget/DiscreteSeekBar;", "Landroidx/appcompat/widget/AppCompatSeekBar;", "Landroid/graphics/Canvas;", "canvas", "Lpf0/j;", "d", "", "", "presetDurationValues", "setDefaultTimes", "time", "c", "color", "setLineColor", "defaultDuration", "setUpWithSeekBar", "Lcom/tplink/iot/kasadevices/kasatrv/widget/DiscreteSeekBar$b;", "callback", "setProgressCallback", "onDraw", "a", "Ljava/util/List;", "processMapToValue", "b", "I", "scheduleProgress", "", "Z", "showForeverText", "Landroid/graphics/drawable/Drawable;", "Lpf0/f;", "getSmartControlIcon", "()Landroid/graphics/drawable/Drawable;", "smartControlIcon", "Landroid/graphics/Paint;", "e", "getLinePaint", "()Landroid/graphics/Paint;", "linePaint", "f", "getTextPaint", "textPaint", "g", "Lcom/tplink/iot/kasadevices/kasatrv/widget/DiscreteSeekBar$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DiscreteSeekBar extends AppCompatSeekBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> processMapToValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int scheduleProgress;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean showForeverText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f smartControlIcon;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f linePaint;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final f textPaint;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private b callback;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f44304i;

    /* JADX INFO: compiled from: DiscreteSeekBar.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/widget/DiscreteSeekBar$a", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/SeekBar;", "seekBar", "", NotificationCompat.CATEGORY_PROGRESS, "", "fromUser", "Lpf0/j;", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f44306b;

        a(Context context) {
            this.f44306b = context;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (i11 < 1) {
                DiscreteSeekBar.this.setProgress(1);
            }
            if (z11) {
                h0.a(this.f44306b, 30L);
                b bVar = DiscreteSeekBar.this.callback;
                if (bVar != null) {
                    bVar.E(((Number) DiscreteSeekBar.this.processMapToValue.get(DiscreteSeekBar.this.getProgress() - 1)).intValue());
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            b bVar = DiscreteSeekBar.this.callback;
            if (bVar != null) {
                bVar.Ka();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            b bVar = DiscreteSeekBar.this.callback;
            if (bVar != null) {
                bVar.j3(((Number) DiscreteSeekBar.this.processMapToValue.get(DiscreteSeekBar.this.getProgress() - 1)).intValue());
            }
        }
    }

    /* JADX INFO: compiled from: DiscreteSeekBar.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0007\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/widget/DiscreteSeekBar$b;", "", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Lpf0/j;", ExifInterface.LONGITUDE_EAST, "j3", "Ka", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void E(int i11);

        void Ka();

        void j3(int i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiscreteSeekBar(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void d(Canvas canvas) {
        Drawable smartControlIcon;
        if (this.scheduleProgress >= 1 && (smartControlIcon = getSmartControlIcon()) != null) {
            int intrinsicWidth = smartControlIcon.getIntrinsicWidth();
            int intrinsicHeight = smartControlIcon.getIntrinsicHeight();
            float paddingTop = (getPaddingTop() - intrinsicHeight) - n.d(3);
            int paddingStart = getPaddingStart() + ((this.scheduleProgress * ((getWidth() - getPaddingStart()) - getPaddingEnd())) / getMax());
            int i11 = paddingStart - (intrinsicWidth / 2);
            smartControlIcon.setBounds(i11, (int) paddingTop, intrinsicWidth + i11, (int) (paddingTop + intrinsicHeight));
            smartControlIcon.draw(canvas);
            float f11 = paddingStart;
            canvas.drawLine(f11, getBottom(), f11, getPaddingTop(), getLinePaint());
        }
    }

    private final Paint getLinePaint() {
        return (Paint) this.linePaint.getValue();
    }

    private final Drawable getSmartControlIcon() {
        return (Drawable) this.smartControlIcon.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.textPaint.getValue();
    }

    public static /* synthetic */ void setUpWithSeekBar$default(DiscreteSeekBar discreteSeekBar, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 30;
        }
        discreteSeekBar.setUpWithSeekBar(i11);
    }

    public final void c(int i11) {
        if (!this.processMapToValue.contains(Integer.valueOf(i11))) {
            this.processMapToValue.add(Integer.valueOf(i11));
        }
        v.v(this.processMapToValue);
        this.scheduleProgress = this.processMapToValue.indexOf(Integer.valueOf(i11)) + 1;
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onDraw(Canvas canvas) {
        j.h(canvas, "canvas");
        super.onDraw(canvas);
        d(canvas);
        if (this.showForeverText) {
            canvas.drawText(q.b(R.string.hold_on_sustained), getWidth() - getPaddingEnd(), (getPaddingTop() - getTextPaint().getFontMetricsInt().bottom) - n.d(3), getTextPaint());
        }
    }

    public final void setDefaultTimes(List<Integer> presetDurationValues) {
        j.h(presetDurationValues, "presetDurationValues");
        this.processMapToValue.addAll(presetDurationValues);
    }

    public final void setLineColor(int i11) {
        getLinePaint().setColor(i11);
    }

    public final void setProgressCallback(b callback) {
        j.h(callback, "callback");
        this.callback = callback;
    }

    public final void setUpWithSeekBar(int i11) {
        v.v(this.processMapToValue);
        setMax(this.processMapToValue.size());
        setProgress(this.processMapToValue.contains(Integer.valueOf(i11)) ? this.processMapToValue.indexOf(Integer.valueOf(i11)) + 1 : this.scheduleProgress);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiscreteSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscreteSeekBar(final Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f44304i = new LinkedHashMap();
        this.processMapToValue = new ArrayList();
        this.scheduleProgress = -1;
        this.smartControlIcon = kotlin.b.b(new yf0.a<Drawable>() { // from class: com.tplink.iot.kasadevices.kasatrv.widget.DiscreteSeekBar$smartControlIcon$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Drawable invoke() {
                return AppCompatResources.getDrawable(context, R.drawable.ic_kasa_ke110_smart_control_33x24);
            }
        });
        this.linePaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.iot.kasadevices.kasatrv.widget.DiscreteSeekBar$linePaint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setColor(522003753);
                paint.setStrokeWidth(n.d(1));
                return paint;
            }
        });
        this.textPaint = kotlin.b.b(new yf0.a<Paint>() { // from class: com.tplink.iot.kasadevices.kasatrv.widget.DiscreteSeekBar$textPaint$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Paint invoke() {
                Paint paint = new Paint();
                DiscreteSeekBar discreteSeekBar = this.this$0;
                paint.setAntiAlias(true);
                paint.setDither(true);
                paint.setTextSize(n.m(14));
                paint.setColor(-6710887);
                paint.setTypeface(Typeface.createFromAsset(discreteSeekBar.getContext().getAssets(), "Roboto/Roboto-Regular.ttf"));
                paint.setTextAlign(Paint.Align.RIGHT);
                return paint;
            }
        });
        setOnSeekBarChangeListener(new a(context));
    }

    public /* synthetic */ DiscreteSeekBar(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
