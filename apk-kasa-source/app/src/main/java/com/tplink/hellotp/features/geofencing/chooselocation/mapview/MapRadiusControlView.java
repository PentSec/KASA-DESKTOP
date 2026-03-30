package com.tplink.hellotp.features.geofencing.chooselocation.mapview;

import ag0.c;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.SeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.geofencing.chooselocation.mapview.MapRadiusControlView;
import com.tplink.hellotp.ui.NumberSeekBarPlus;
import com.tplink.kasa_android.R;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.t;

/* JADX INFO: compiled from: MapRadiusControlView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0012B\u0011\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 B\u001b\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001f\u0010#B#\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\u0006\u0010$\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010%J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0014J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006&"}, d2 = {"Lcom/tplink/hellotp/features/geofencing/chooselocation/mapview/MapRadiusControlView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", NotificationCompat.CATEGORY_PROGRESS, "Lpf0/j;", "O", "N", "G", "radiusInMeter", "K", "", ExifInterface.LONGITUDE_EAST, "onFinishInflate", "Lcom/tplink/hellotp/features/geofencing/chooselocation/mapview/MapRadiusControlView$a;", "onRadiusChangeListener", "setOnRadiusChangeListener", "setRadiusMeter", "Lcom/tplink/hellotp/ui/NumberSeekBarPlus;", "a", "Lcom/tplink/hellotp/ui/NumberSeekBarPlus;", "seekBar", "b", "Lcom/tplink/hellotp/features/geofencing/chooselocation/mapview/MapRadiusControlView$a;", "", "c", "D", "RADIUS_MIN_METER", "d", "RADIUS_MAX_METER", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MapRadiusControlView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private NumberSeekBarPlus seekBar;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a onRadiusChangeListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final double RADIUS_MIN_METER;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final double RADIUS_MAX_METER;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f17770e;

    /* JADX INFO: compiled from: MapRadiusControlView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/hellotp/features/geofencing/chooselocation/mapview/MapRadiusControlView$a;", "", "", "radiusInMeter", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i11);

        void b(int i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapRadiusControlView(Context context) {
        this(context, null);
        j.h(context, "context");
    }

    private final String E(int radiusInMeter) {
        if (!t.r("US", Locale.getDefault().getCountry(), true)) {
            if (radiusInMeter < 1000) {
                String string = getContext().getString(R.string.geofencing_radius_meter, Integer.valueOf(radiusInMeter));
                j.g(string, "{\n                contex…iusInMeter)\n            }");
                return string;
            }
            String string2 = getContext().getString(R.string.geofencing_radius_kilometer, Float.valueOf(new BigDecimal(((double) radiusInMeter) / ((double) 1000)).setScale(1, 4).floatValue()));
            j.g(string2, "{\n                contex….toFloat())\n            }");
            return string2;
        }
        double d11 = ((double) radiusInMeter) * 3.28084d;
        if (d11 < 900.0d) {
            String string3 = getContext().getString(R.string.geofencing_radius_foot, Integer.valueOf(c.a(d11)));
            j.g(string3, "{\n                contex…undToInt())\n            }");
            return string3;
        }
        if (d11 < 2640.0d) {
            String string4 = getContext().getString(R.string.geofencing_radius_yard, Float.valueOf(new BigDecimal(d11 / ((double) 3)).setScale(1, 4).floatValue()));
            j.g(string4, "{\n                contex….toFloat())\n            }");
            return string4;
        }
        String string5 = getContext().getString(R.string.geofencing_radius_mile, Float.valueOf(new BigDecimal(d11 / ((double) 5280)).setScale(1, 4).floatValue()));
        j.g(string5, "{\n                contex….toFloat())\n            }");
        return string5;
    }

    private final int G(int progress) {
        double d11 = 100;
        double d12 = progress;
        NumberSeekBarPlus numberSeekBarPlus = this.seekBar;
        if (numberSeekBarPlus == null) {
            j.y("seekBar");
            numberSeekBarPlus = null;
        }
        return c.a(d11 + ((d12 / ((double) numberSeekBarPlus.getMax())) * (this.RADIUS_MAX_METER - this.RADIUS_MIN_METER)));
    }

    private final int K(int radiusInMeter) {
        double d11 = radiusInMeter - 100;
        NumberSeekBarPlus numberSeekBarPlus = this.seekBar;
        if (numberSeekBarPlus == null) {
            j.y("seekBar");
            numberSeekBarPlus = null;
        }
        return c.a((d11 * ((double) numberSeekBarPlus.getMax())) / (this.RADIUS_MAX_METER - this.RADIUS_MIN_METER));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String M(MapRadiusControlView this$0, int i11) {
        j.h(this$0, "this$0");
        return this$0.E(this$0.G(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(int i11) {
        int iG = G(i11);
        a aVar = this.onRadiusChangeListener;
        if (aVar != null) {
            aVar.b(iG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(int i11) {
        int iG = G(i11);
        a aVar = this.onRadiusChangeListener;
        if (aVar != null) {
            aVar.a(iG);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.seekbar_radius);
        j.g(viewFindViewById, "findViewById(R.id.seekbar_radius)");
        NumberSeekBarPlus numberSeekBarPlus = (NumberSeekBarPlus) viewFindViewById;
        this.seekBar = numberSeekBarPlus;
        NumberSeekBarPlus numberSeekBarPlus2 = null;
        if (numberSeekBarPlus == null) {
            j.y("seekBar");
            numberSeekBarPlus = null;
        }
        O(numberSeekBarPlus.getProgress());
        NumberSeekBarPlus numberSeekBarPlus3 = this.seekBar;
        if (numberSeekBarPlus3 == null) {
            j.y("seekBar");
            numberSeekBarPlus3 = null;
        }
        numberSeekBarPlus3.d(true);
        NumberSeekBarPlus numberSeekBarPlus4 = this.seekBar;
        if (numberSeekBarPlus4 == null) {
            j.y("seekBar");
            numberSeekBarPlus4 = null;
        }
        numberSeekBarPlus4.setTextColor(ContextCompat.getColor(getContext(), R.color.blue_robins_egg));
        NumberSeekBarPlus numberSeekBarPlus5 = this.seekBar;
        if (numberSeekBarPlus5 == null) {
            j.y("seekBar");
            numberSeekBarPlus5 = null;
        }
        numberSeekBarPlus5.setDisplayMode(4);
        NumberSeekBarPlus numberSeekBarPlus6 = this.seekBar;
        if (numberSeekBarPlus6 == null) {
            j.y("seekBar");
            numberSeekBarPlus6 = null;
        }
        numberSeekBarPlus6.setStringResolver(new NumberSeekBarPlus.a() { // from class: kh.a
            @Override // com.tplink.hellotp.ui.NumberSeekBarPlus.a
            public final String a(int i11) {
                return MapRadiusControlView.M(this.f80829a, i11);
            }
        });
        NumberSeekBarPlus numberSeekBarPlus7 = this.seekBar;
        if (numberSeekBarPlus7 == null) {
            j.y("seekBar");
            numberSeekBarPlus7 = null;
        }
        numberSeekBarPlus7.setMinValue(0);
        NumberSeekBarPlus numberSeekBarPlus8 = this.seekBar;
        if (numberSeekBarPlus8 == null) {
            j.y("seekBar");
            numberSeekBarPlus8 = null;
        }
        numberSeekBarPlus8.setTextPadding(6);
        NumberSeekBarPlus numberSeekBarPlus9 = this.seekBar;
        if (numberSeekBarPlus9 == null) {
            j.y("seekBar");
            numberSeekBarPlus9 = null;
        }
        numberSeekBarPlus9.setMyPadding(0, 20, 0, 0);
        NumberSeekBarPlus numberSeekBarPlus10 = this.seekBar;
        if (numberSeekBarPlus10 == null) {
            j.y("seekBar");
            numberSeekBarPlus10 = null;
        }
        numberSeekBarPlus10.setActivated(true);
        NumberSeekBarPlus numberSeekBarPlus11 = this.seekBar;
        if (numberSeekBarPlus11 == null) {
            j.y("seekBar");
        } else {
            numberSeekBarPlus2 = numberSeekBarPlus11;
        }
        numberSeekBarPlus2.setOnSeekBarChangeListener(new b());
    }

    public final void setOnRadiusChangeListener(a onRadiusChangeListener) {
        j.h(onRadiusChangeListener, "onRadiusChangeListener");
        this.onRadiusChangeListener = onRadiusChangeListener;
    }

    public final void setRadiusMeter(int i11) {
        NumberSeekBarPlus numberSeekBarPlus = this.seekBar;
        if (numberSeekBarPlus == null) {
            j.y("seekBar");
            numberSeekBarPlus = null;
        }
        numberSeekBarPlus.setProgress(K(i11));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapRadiusControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapRadiusControlView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f17770e = new LinkedHashMap();
        this.RADIUS_MIN_METER = 100.0d;
        this.RADIUS_MAX_METER = 2000.0d;
    }

    /* JADX INFO: compiled from: MapRadiusControlView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/hellotp/features/geofencing/chooselocation/mapview/MapRadiusControlView$b", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/SeekBar;", "p0", "", "p1", "", "p2", "Lpf0/j;", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SeekBar.OnSeekBarChangeListener {
        b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            MapRadiusControlView.this.O(i11);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            MapRadiusControlView mapRadiusControlView = MapRadiusControlView.this;
            NumberSeekBarPlus numberSeekBarPlus = mapRadiusControlView.seekBar;
            if (numberSeekBarPlus == null) {
                j.y("seekBar");
                numberSeekBarPlus = null;
            }
            mapRadiusControlView.N(numberSeekBarPlus.getProgress());
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
