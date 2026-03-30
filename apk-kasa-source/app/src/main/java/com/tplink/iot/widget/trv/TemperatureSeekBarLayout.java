package com.tplink.iot.widget.trv;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.LayoutTemperatureSeekbarBinding;
import com.tplink.iot.widget.trv.TemperaturePresetsView;
import com.tplink.iot.widget.trv.TemperatureSeekBar;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: TemperatureSeekBarLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\u00020\u0001:\u0002%\u0003B'\b\u0007\u0012\u0006\u00102\u001a\u000201\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103\u0012\b\b\u0002\u00105\u001a\u00020\f¢\u0006\u0004\b6\u00107J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tJ\u001e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\fJ\u0006\u0010\u0013\u001a\u00020\fJ\u0006\u0010\u0014\u001a\u00020\fJ\u0010\u0010\u0015\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u0016\u001a\u00020\tJ\u0010\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00069"}, d2 = {"Lcom/tplink/iot/widget/trv/TemperatureSeekBarLayout;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "d", "", "visible", "setHeaderTextViewVisible", "Landroid/widget/TextView;", "getHeaderTextView", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "tempUnit", "setPresets", "", "minTemp", "maxTemp", "setTemperatureRange", "temp", "setTemperature", "getTemperature", "getMinTemperature", "getMaxTemperature", "setTemperatureUnit", "getTemperatureUnit", "Lcom/tplink/iot/widget/trv/TemperatureSeekBarLayout$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnProgressBarChangeListener", "Lcom/tplink/iot/databinding/LayoutTemperatureSeekbarBinding;", "a", "Lcom/tplink/iot/databinding/LayoutTemperatureSeekbarBinding;", "mBinding", "Lcom/tplink/iot/widget/trv/TemperatureSeekBar;", "b", "Lpf0/f;", "getMTempSeekBar", "()Lcom/tplink/iot/widget/trv/TemperatureSeekBar;", "mTempSeekBar", "Lcom/tplink/iot/widget/trv/TemperaturePresetsView;", "c", "getMPresetView", "()Lcom/tplink/iot/widget/trv/TemperaturePresetsView;", "mPresetView", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "e", "Lcom/tplink/iot/widget/trv/TemperatureSeekBarLayout$d;", "mChangeListener", "f", "Z", "mUseDefaultTemp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TemperatureSeekBarLayout extends FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final List<Integer> f63795k = kotlin.collections.r.l(5, 15, 20, 25, 30);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final List<Integer> f63796o = kotlin.collections.r.l(41, 59, 68, 77, 86);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutTemperatureSeekbarBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTempSeekBar;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mPresetView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private d mChangeListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mUseDefaultTemp;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f63803g;

    /* JADX INFO: compiled from: TemperatureSeekBarLayout.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/widget/trv/TemperatureSeekBarLayout$a", "Lcom/tplink/iot/widget/trv/TemperaturePresetsView$a;", "", EnumAutoLightControlType.TYPE_PRESET, "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TemperaturePresetsView.a {
        a() {
        }

        @Override // com.tplink.iot.widget.trv.TemperaturePresetsView.a
        public void a(int i11) {
            TemperatureSeekBarLayout.this.setTemperature(i11);
        }
    }

    /* JADX INFO: compiled from: TemperatureSeekBarLayout.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/widget/trv/TemperatureSeekBarLayout$d;", "", "Lpf0/j;", "onChange", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface d {
        void onChange();
    }

    /* JADX INFO: compiled from: TemperatureSeekBarLayout.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f63806a;

        static {
            int[] iArr = new int[EnumTemperatureUnit.values().length];
            try {
                iArr[EnumTemperatureUnit.CELSIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumTemperatureUnit.FAHRENHEIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f63806a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TemperatureSeekBarLayout(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void d() {
        int i11;
        int i12 = e.f63806a[this.mTempUnit.ordinal()];
        if (i12 == 1) {
            i11 = 22;
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = 72;
        }
        getMTempSeekBar().h(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TemperaturePresetsView getMPresetView() {
        return (TemperaturePresetsView) this.mPresetView.getValue();
    }

    private final TemperatureSeekBar getMTempSeekBar() {
        return (TemperatureSeekBar) this.mTempSeekBar.getValue();
    }

    public final TextView getHeaderTextView() {
        TextView textView = this.mBinding.f38214c;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvHeader");
        return textView;
    }

    public final int getMaxTemperature() {
        return getMTempSeekBar().getMMaxTemp();
    }

    public final int getMinTemperature() {
        return getMTempSeekBar().getMMinTemp();
    }

    public final int getTemperature() {
        return getMTempSeekBar().getMTemperature();
    }

    /* JADX INFO: renamed from: getTemperatureUnit, reason: from getter */
    public final EnumTemperatureUnit getMTempUnit() {
        return this.mTempUnit;
    }

    public final void setHeaderTextViewVisible(boolean z11) {
        TextView textView = this.mBinding.f38214c;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvHeader");
        textView.setVisibility(z11 ? 0 : 8);
    }

    public final void setOnProgressBarChangeListener(d dVar) {
        this.mChangeListener = dVar;
    }

    public final void setPresets(EnumTemperatureUnit tempUnit) {
        List<Integer> list;
        kotlin.jvm.internal.j.h(tempUnit, "tempUnit");
        int i11 = e.f63806a[tempUnit.ordinal()];
        if (i11 == 1) {
            list = f63795k;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            list = f63796o;
        }
        getMPresetView().setPresets(list, tempUnit);
    }

    public final void setTemperature(int i11) {
        this.mUseDefaultTemp = false;
        getMTempSeekBar().h(i11);
    }

    public final void setTemperatureRange(int i11, int i12, EnumTemperatureUnit tempUnit) {
        kotlin.jvm.internal.j.h(tempUnit, "tempUnit");
        this.mTempUnit = tempUnit;
        setPresets(tempUnit);
        getMTempSeekBar().setTemperatureRange(i11, i12, tempUnit);
        if (this.mUseDefaultTemp) {
            d();
        }
    }

    public final void setTemperatureUnit(EnumTemperatureUnit enumTemperatureUnit) {
        if (enumTemperatureUnit == null) {
            enumTemperatureUnit = EnumTemperatureUnit.CELSIUS;
        }
        this.mTempUnit = enumTemperatureUnit;
        getMTempSeekBar().setTemperatureUnit(this.mTempUnit);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TemperatureSeekBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemperatureSeekBarLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63803g = new LinkedHashMap();
        LayoutTemperatureSeekbarBinding layoutTemperatureSeekbarBindingD = LayoutTemperatureSeekbarBinding.d(LayoutInflater.from(context), this, true);
        kotlin.jvm.internal.j.g(layoutTemperatureSeekbarBindingD, "inflate(LayoutInflater.from(context), this, true)");
        this.mBinding = layoutTemperatureSeekbarBindingD;
        this.mTempSeekBar = kotlin.b.b(new yf0.a<TemperatureSeekBar>() { // from class: com.tplink.iot.widget.trv.TemperatureSeekBarLayout$mTempSeekBar$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final TemperatureSeekBar invoke() {
                TemperatureSeekBar temperatureSeekBar = this.this$0.mBinding.f38213b;
                kotlin.jvm.internal.j.g(temperatureSeekBar, "mBinding.tempSeekBar");
                return temperatureSeekBar;
            }
        });
        this.mPresetView = kotlin.b.b(new yf0.a<TemperaturePresetsView>() { // from class: com.tplink.iot.widget.trv.TemperatureSeekBarLayout$mPresetView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final TemperaturePresetsView invoke() {
                TemperaturePresetsView temperaturePresetsView = this.this$0.mBinding.f38212a;
                kotlin.jvm.internal.j.g(temperaturePresetsView, "mBinding.presetView");
                return temperaturePresetsView;
            }
        });
        this.mTempUnit = EnumTemperatureUnit.CELSIUS;
        this.mUseDefaultTemp = true;
        getMPresetView().setOnPresetItemCheckListener(new a());
        getMTempSeekBar().setOnSeekBarChangeListener(new b());
        d();
    }

    public /* synthetic */ TemperatureSeekBarLayout(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: compiled from: TemperatureSeekBarLayout.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\r\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/widget/trv/TemperatureSeekBarLayout$b", "Lcom/tplink/iot/widget/trv/TemperatureSeekBar$b;", "Landroid/widget/SeekBar;", "seekBar", "", "temperature", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "tempUnit", "", "fromUser", "Lpf0/j;", "a", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TemperatureSeekBar.b {
        b() {
        }

        @Override // com.tplink.iot.widget.trv.TemperatureSeekBar.b
        public void a(SeekBar seekBar, int i11, EnumTemperatureUnit tempUnit, boolean z11) {
            kotlin.jvm.internal.j.h(tempUnit, "tempUnit");
            d dVar = TemperatureSeekBarLayout.this.mChangeListener;
            if (dVar != null) {
                dVar.onChange();
            }
            if (z11) {
                TemperatureSeekBarLayout.this.getMPresetView().c();
            }
        }

        @Override // com.tplink.iot.widget.trv.TemperatureSeekBar.b
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // com.tplink.iot.widget.trv.TemperatureSeekBar.b
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
