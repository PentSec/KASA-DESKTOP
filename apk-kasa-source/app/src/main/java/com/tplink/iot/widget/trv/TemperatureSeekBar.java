package com.tplink.iot.widget.trv;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TemperatureSeekBar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001 B'\b\u0007\u0012\u0006\u00105\u001a\u000204\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u0012\b\b\u0002\u00108\u001a\u00020\u0002¢\u0006\u0004\b9\u0010:J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nJ\u001e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J0\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0014J\u0006\u0010\u0019\u001a\u00020\u0002J\u0006\u0010\u001a\u001a\u00020\u0002J\u0006\u0010\u001b\u001a\u00020\u0002R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00103\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010.¨\u0006;"}, d2 = {"Lcom/tplink/iot/widget/trv/TemperatureSeekBar;", "Landroid/widget/FrameLayout;", "", "temp", "Lpf0/j;", "j", "setTemperatureInternal", "Lcom/tplink/iot/widget/trv/TemperatureSeekBar$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnSeekBarChangeListener", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "tempUnit", "setTemperatureUnit", "minTemp", "maxTemp", "setTemperatureRange", "setTemperature", "h", "", EventConstants.ClientConnection.NAME_CHANGED, MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "onLayout", "getMinTemperature", "getMaxTemperature", "getTemperature", "a", "Lcom/tplink/iot/widget/trv/TemperatureSeekBar$b;", "mListener", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "mTempTv", "Landroid/widget/SeekBar;", "c", "Landroid/widget/SeekBar;", "mSeekBar", "d", "Z", "mIsOnLayoutCalled", "e", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "f", "I", "mMinTemp", "g", "mMaxTemp", "i", "mTemperature", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TemperatureSeekBar extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b mListener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextView mTempTv;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final SeekBar mSeekBar;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mIsOnLayoutCalled;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mMinTemp;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mMaxTemp;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mTemperature;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f63792k;

    /* JADX INFO: compiled from: TemperatureSeekBar.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/widget/trv/TemperatureSeekBar$a", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/SeekBar;", "seekBar", "", NotificationCompat.CATEGORY_PROGRESS, "", "fromUser", "Lpf0/j;", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (z11) {
                TemperatureSeekBar temperatureSeekBar = TemperatureSeekBar.this;
                temperatureSeekBar.mTemperature = i11 + temperatureSeekBar.mMinTemp;
                TemperatureSeekBar temperatureSeekBar2 = TemperatureSeekBar.this;
                temperatureSeekBar2.j(temperatureSeekBar2.mTemperature);
                b bVar = TemperatureSeekBar.this.mListener;
                if (bVar != null) {
                    bVar.a(seekBar, TemperatureSeekBar.this.mTemperature, TemperatureSeekBar.this.mTempUnit, z11);
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            b bVar = TemperatureSeekBar.this.mListener;
            if (bVar != null) {
                bVar.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            b bVar = TemperatureSeekBar.this.mListener;
            if (bVar != null) {
                bVar.onStopTrackingTouch(seekBar);
            }
        }
    }

    /* JADX INFO: compiled from: TemperatureSeekBar.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J*\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&J\u0012\u0010\f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u0012\u0010\r\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/widget/trv/TemperatureSeekBar$b;", "", "Landroid/widget/SeekBar;", "seekBar", "", "temperature", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "tempUnit", "", "fromUser", "Lpf0/j;", "a", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(SeekBar seekBar, int i11, EnumTemperatureUnit enumTemperatureUnit, boolean z11);

        void onStartTrackingTouch(SeekBar seekBar);

        void onStopTrackingTouch(SeekBar seekBar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TemperatureSeekBar(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(TemperatureSeekBar this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.setTemperatureInternal(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    public final void j(int i11) {
        this.mTempTv.setText(tr.a.d(i11, this.mTempUnit));
        this.mTempTv.measure(0, 0);
        int iMax = Math.max(Math.min(Math.max(0, (int) (((((this.mSeekBar.getWidth() - this.mSeekBar.getPaddingLeft()) - this.mSeekBar.getPaddingRight()) * (this.mSeekBar.getProgress() / this.mSeekBar.getMax())) + this.mSeekBar.getPaddingLeft()) - (this.mTempTv.getMeasuredWidth() / 2.0f))), this.mSeekBar.getWidth() - this.mTempTv.getMeasuredWidth()), 0);
        TextView textView = this.mTempTv;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginStart(iMax);
        textView.setLayoutParams(layoutParams2);
    }

    private final void setTemperatureInternal(int i11) {
        int i12 = this.mMinTemp;
        if (i11 <= this.mMaxTemp && i12 <= i11) {
            this.mTemperature = i11;
            this.mSeekBar.setProgress(i11 - i12, true);
            j(this.mTemperature);
            b bVar = this.mListener;
            if (bVar != null) {
                bVar.a(this.mSeekBar, this.mTemperature, this.mTempUnit, false);
            }
        }
    }

    /* JADX INFO: renamed from: getMaxTemperature, reason: from getter */
    public final int getMMaxTemp() {
        return this.mMaxTemp;
    }

    /* JADX INFO: renamed from: getMinTemperature, reason: from getter */
    public final int getMMinTemp() {
        return this.mMinTemp;
    }

    /* JADX INFO: renamed from: getTemperature, reason: from getter */
    public final int getMTemperature() {
        return this.mTemperature;
    }

    public final void h(final int i11) {
        this.mSeekBar.post(new Runnable() { // from class: com.tplink.iot.widget.trv.u
            @Override // java.lang.Runnable
            public final void run() {
                TemperatureSeekBar.i(this.f63882a, i11);
            }
        });
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.mIsOnLayoutCalled) {
            return;
        }
        this.mIsOnLayoutCalled = true;
        j(this.mTemperature);
    }

    public final void setOnSeekBarChangeListener(b listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        listener.a(this.mSeekBar, getMTemperature(), this.mTempUnit, false);
        this.mListener = listener;
    }

    public final void setTemperature(int i11) {
        setTemperatureInternal(i11);
    }

    public final void setTemperatureRange(int i11, int i12, EnumTemperatureUnit tempUnit) {
        kotlin.jvm.internal.j.h(tempUnit, "tempUnit");
        this.mTempUnit = tempUnit;
        this.mMinTemp = i11;
        this.mMaxTemp = i12;
        this.mSeekBar.setMax(i12 - i11);
        h(this.mTemperature);
    }

    public final void setTemperatureUnit(EnumTemperatureUnit tempUnit) {
        kotlin.jvm.internal.j.h(tempUnit, "tempUnit");
        this.mTempUnit = tempUnit;
        j(this.mTemperature);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TemperatureSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemperatureSeekBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63792k = new LinkedHashMap();
        this.mTempUnit = EnumTemperatureUnit.CELSIUS;
        this.mMaxTemp = 100;
        this.mTemperature = this.mMinTemp;
        LayoutInflater.from(context).inflate(R.layout.view_temperature_seekbar, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.tv_text);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.tv_text)");
        this.mTempTv = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.seekBar);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.seekBar)");
        SeekBar seekBar = (SeekBar) viewFindViewById2;
        this.mSeekBar = seekBar;
        seekBar.setOnSeekBarChangeListener(new a());
        setTemperatureRange(this.mMinTemp, this.mMaxTemp, this.mTempUnit);
    }

    public /* synthetic */ TemperatureSeekBar(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
