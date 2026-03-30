package com.tplink.iot.view.iotplug.energymonitor.land;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.tplink.iot.databinding.FragmentEnergyDataSingleChartLandBinding;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyPowerDataResult;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.p;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;
import kotlin.text.v;

/* JADX INFO: compiled from: EnergyDataSingleChartLandFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 y2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001zB\u0007¢\u0006\u0004\bw\u0010xJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0002J)\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0003H\u0002J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00112\u0006\u0010\u0017\u001a\u00020\nH\u0002J\b\u0010\u0019\u001a\u00020\bH\u0002J\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002J\f\u0010\u001f\u001a\u00020\u001a*\u00020\u0003H\u0002J\f\u0010 \u001a\u00020\u001a*\u00020\u001aH\u0002J\b\u0010!\u001a\u00020\u0006H\u0002J\b\u0010\"\u001a\u00020\u000eH\u0016J\b\u0010#\u001a\u00020\bH\u0016J\b\u0010$\u001a\u00020\bH\u0016R\u0016\u0010'\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010&R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010/\u001a\u0004\b?\u0010@R\u001b\u0010E\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010/\u001a\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010/\u001a\u0004\bH\u0010IR\u0017\u0010M\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b\u0004\u0010K\u001a\u0004\bL\u0010@R\u001b\u0010O\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\bN\u0010IR\u001b\u0010R\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bP\u0010/\u001a\u0004\bQ\u0010IR\u001b\u0010U\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bS\u0010/\u001a\u0004\bT\u0010IR\u001b\u0010X\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bV\u0010/\u001a\u0004\bW\u0010IR\u001b\u0010[\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bY\u0010/\u001a\u0004\bZ\u0010IR\u001b\u0010^\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\b\\\u0010]R\u0016\u0010a\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010`R\u0016\u0010e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010`R\u0016\u0010h\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010j\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010gR\u0016\u0010l\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010gR\u001b\u0010q\u001a\u00020m8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bn\u0010/\u001a\u0004\bo\u0010pR\u001b\u0010v\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010/\u001a\u0004\bt\u0010u¨\u0006{"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/land/EnergyDataSingleChartLandFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentEnergyDataSingleChartLandBinding;", "", "x", "y", "", "showCard", "Lpf0/j;", "Vf", "", "timestamp", "energyData", "Xf", "", "Wf", "(JLjava/lang/Integer;F)V", "", "past7dEnergy", "pe", "drawX", "Ff", "past3MonthEnergy", "startTimestampInSeconds", "Ye", "Lf", "", "dataStr", "unit", "Landroid/text/SpannableString;", "jf", "Sf", "If", "Bf", "getLayoutId", "initView", "Zc", "i", "I", "mPosition", "k", "Ljava/lang/String;", "mTag", "o", "mItemCount", "Landroidx/cardview/widget/CardView;", "p", "Lpf0/f;", "Fe", "()Landroidx/cardview/widget/CardView;", "mMarkerView", "Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "q", "Ke", "()Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "mViewModel", "Ljava/util/TimeZone;", "r", "re", "()Ljava/util/TimeZone;", "deviceTimeZone", "Ljava/util/Calendar;", "s", "De", "()Ljava/util/Calendar;", "localCalendar", "v", "ve", "()Ljava/lang/String;", "energyUnit", "Ljava/text/SimpleDateFormat;", "w", "xe", "()Ljava/text/SimpleDateFormat;", "hourSdfm", "Ljava/util/Calendar;", "getCalendar24h", "calendar24h", "ff", "shortMonthYearSdfm", "z", "Ve", "monthDayYearSdfm", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Le", "monthDaySdfm", "B", "Ze", "monthYearSdfm", "H", "tf", "yearSdfm", "ne", "()F", "cardElevation", "L", "J", "dayEnergyStartTimestamp", "M", "currentMonthStartTimestamp", "P", "yearEnergyStartTimestamp", "Q", "F", "dayTotal", ExifInterface.LONGITUDE_WEST, "monthTotal", "X", "yearTotal", "Landroid/text/style/AbsoluteSizeSpan;", "Y", "qf", "()Landroid/text/style/AbsoluteSizeSpan;", "textSizeSpan", "Landroid/text/style/ForegroundColorSpan;", "Z", "nf", "()Landroid/text/style/ForegroundColorSpan;", "textColorSpan", "<init>", "()V", "b1", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyDataSingleChartLandFragment extends IoTMVVMBaseFragment<FragmentEnergyDataSingleChartLandBinding> {

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final pf0.f monthDaySdfm;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final pf0.f monthYearSdfm;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final pf0.f yearSdfm;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final pf0.f cardElevation;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private long dayEnergyStartTimestamp;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private long currentMonthStartTimestamp;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private long yearEnergyStartTimestamp;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private float dayTotal;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private float monthTotal;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private float yearTotal;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final pf0.f textSizeSpan;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final pf0.f textColorSpan;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Calendar calendar24h;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f shortMonthYearSdfm;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f monthDayYearSdfm;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Map<Integer, View> f51526p0 = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mTag = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int mItemCount = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMarkerView = kotlin.b.b(new yf0.a<CardView>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$mMarkerView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CardView invoke() {
            CardView cardView = this.this$0.getMBinding().f32787b;
            kotlin.jvm.internal.j.g(cardView, "mBinding.pemMarkerView");
            return cardView;
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugEnergyMonitorViewModel>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugEnergyMonitorViewModel invoke() {
            EnergyDataSingleChartLandFragment energyDataSingleChartLandFragment = this.this$0;
            String mDeviceIdMD5 = energyDataSingleChartLandFragment.getMDeviceIdMD5();
            FragmentActivity fragmentActivityRequireActivity = energyDataSingleChartLandFragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (PlugEnergyMonitorViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(energyDataSingleChartLandFragment.requireActivity(), mDeviceIdMD5)).get(PlugEnergyMonitorViewModel.class));
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f deviceTimeZone = kotlin.b.b(new yf0.a<TimeZone>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$deviceTimeZone$2
        {
            super(0);
        }

        @Override // yf0.a
        public final TimeZone invoke() {
            return z.d(this.this$0.Ke().getDeviceRegion());
        }
    });

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f localCalendar = kotlin.b.b(new yf0.a<Calendar>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$localCalendar$2
        {
            super(0);
        }

        @Override // yf0.a
        public final Calendar invoke() {
            return Calendar.getInstance(this.this$0.re());
        }
    });

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f energyUnit = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$energyUnit$2
        {
            super(0);
        }

        @Override // yf0.a
        public final String invoke() {
            String string = this.this$0.getString(R.string.power_unit);
            kotlin.jvm.internal.j.g(string, "getString(R.string.power_unit)");
            return string;
        }
    });

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f hourSdfm = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$hourSdfm$2
        {
            super(0);
        }

        @Override // yf0.a
        public final SimpleDateFormat invoke() {
            SimpleDateFormat simpleDateFormat = y.u(this.this$0.getContext()) ? new SimpleDateFormat("HH:mm") : new SimpleDateFormat("hh:mm a");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
            return simpleDateFormat;
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnergyDataSingleChartLandFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/land/EnergyDataSingleChartLandFragment$a;", "", "", "deviceIdMD5", "", "position", "tag", "itemCount", "Lcom/tplink/iot/view/iotplug/energymonitor/land/EnergyDataSingleChartLandFragment;", "a", "ITEM_COUNT", "Ljava/lang/String;", "POSITION", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final EnergyDataSingleChartLandFragment a(String deviceIdMD5, int position, String tag, int itemCount) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(tag, "tag");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putInt("position", position);
            bundle.putString("tag", tag);
            bundle.putInt("item_count", itemCount);
            EnergyDataSingleChartLandFragment energyDataSingleChartLandFragment = new EnergyDataSingleChartLandFragment();
            energyDataSingleChartLandFragment.setArguments(bundle);
            return energyDataSingleChartLandFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: EnergyDataSingleChartLandFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/land/EnergyDataSingleChartLandFragment$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "Lpf0/j;", "onValueSelected", "onNothingSelected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements OnChartValueSelectedListener {
        b() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            EnergyDataSingleChartLandFragment.this.Lf();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e11, Highlight h11) {
            kotlin.jvm.internal.j.h(e11, "e");
            kotlin.jvm.internal.j.h(h11, "h");
            EnergyDataSingleChartLandFragment.this.Vf(e11.getX(), e11.getY(), true);
        }
    }

    public EnergyDataSingleChartLandFragment() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Shanghai"));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        kotlin.jvm.internal.j.g(calendar, "getInstance(TimeZone.get…Calendar.SECOND, 0)\n    }");
        this.calendar24h = calendar;
        this.shortMonthYearSdfm = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$shortMonthYearSdfm$2
            {
                super(0);
            }

            @Override // yf0.a
            public final SimpleDateFormat invoke() {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/yyyy");
                simpleDateFormat.setTimeZone(this.this$0.re());
                return simpleDateFormat;
            }
        });
        this.monthDayYearSdfm = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$monthDayYearSdfm$2
            {
                super(0);
            }

            @Override // yf0.a
            public final SimpleDateFormat invoke() {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy");
                simpleDateFormat.setTimeZone(this.this$0.re());
                return simpleDateFormat;
            }
        });
        this.monthDaySdfm = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$monthDaySdfm$2
            {
                super(0);
            }

            @Override // yf0.a
            public final SimpleDateFormat invoke() {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM dd");
                simpleDateFormat.setTimeZone(this.this$0.re());
                return simpleDateFormat;
            }
        });
        this.monthYearSdfm = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$monthYearSdfm$2
            {
                super(0);
            }

            @Override // yf0.a
            public final SimpleDateFormat invoke() {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM yyyy");
                simpleDateFormat.setTimeZone(this.this$0.re());
                return simpleDateFormat;
            }
        });
        this.yearSdfm = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$yearSdfm$2
            {
                super(0);
            }

            @Override // yf0.a
            public final SimpleDateFormat invoke() {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy");
                simpleDateFormat.setTimeZone(this.this$0.re());
                return simpleDateFormat;
            }
        });
        this.cardElevation = kotlin.b.b(new yf0.a<Float>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$cardElevation$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Float invoke() {
                return Float.valueOf(a30.d.a(4, this.this$0.requireContext()));
            }
        });
        this.textSizeSpan = kotlin.b.b(new yf0.a<AbsoluteSizeSpan>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$textSizeSpan$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final AbsoluteSizeSpan invoke() {
                return new AbsoluteSizeSpan(a30.d.a(34, this.this$0.requireContext()));
            }
        });
        this.textColorSpan = kotlin.b.b(new yf0.a<ForegroundColorSpan>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$textColorSpan$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ForegroundColorSpan invoke() {
                return new ForegroundColorSpan(ContextCompat.getColor(this.this$0.requireContext(), R.color.common_black));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Bf() {
        return this.mItemCount == 2 && this.mPosition == 0;
    }

    private final Calendar De() {
        Object value = this.localCalendar.getValue();
        kotlin.jvm.internal.j.g(value, "<get-localCalendar>(...)");
        return (Calendar) value;
    }

    private final CardView Fe() {
        return (CardView) this.mMarkerView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ff(float f11) {
        if (n00.a.d(requireContext())) {
            Fe().setTranslationX((Math.min(Math.max(f11 - (Fe().getWidth() / 2.0f), 0.0f), getMBinding().f32786a.getWidth() - Fe().getWidth()) - getMBinding().f32786a.getWidth()) + Fe().getWidth());
        } else {
            Fe().setTranslationX(Math.min(Math.max(f11 - (Fe().getWidth() / 2.0f), 0.0f), getMBinding().f32786a.getWidth() - Fe().getWidth()));
        }
    }

    private final String If(String str) {
        String strG0 = StringsKt__StringsKt.G0(str, '0');
        if (!(strG0.length() > 0) || Character.isDigit(v.J0(strG0))) {
            return strG0;
        }
        String strSubstring = strG0.substring(0, strG0.length() - 1);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlugEnergyMonitorViewModel Ke() {
        return (PlugEnergyMonitorViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Lf() {
        String string;
        getMBinding().f32787b.setCardElevation(0.0f);
        getMBinding().f32787b.setTranslationX(0.0f);
        getMBinding().f32787b.setVisibility(0);
        String str = this.mTag;
        if (kotlin.jvm.internal.j.c(str, "day_energy")) {
            De().setTimeInMillis(this.dayEnergyStartTimestamp * ((long) 1000));
            De().add(5, this.mPosition);
            if (this.mPosition == 6) {
                string = getString(R.string.todays_total);
            } else {
                string = Le().format(De().getTime()) + ' ' + getString(R.string.common_total);
            }
            kotlin.jvm.internal.j.g(string, "if (mPosition == 6) getS…g(R.string.common_total))");
            getMBinding().f32789d.setText(string);
            getMBinding().f32788c.setText(jf(Sf(this.dayTotal), ve()));
            return;
        }
        if (kotlin.jvm.internal.j.c(str, "month_energy")) {
            De().setTimeInMillis(this.currentMonthStartTimestamp * ((long) 1000));
            getMBinding().f32789d.setText(Ze().format(De().getTime()) + ' ' + getString(R.string.common_total));
            getMBinding().f32788c.setText(jf(Sf(this.monthTotal), ve()));
            return;
        }
        De().setTimeInMillis(this.yearEnergyStartTimestamp * ((long) 1000));
        getMBinding().f32789d.setText(tf().format(De().getTime()) + ' ' + getString(R.string.common_total));
        getMBinding().f32788c.setText(jf(Sf(this.yearTotal), ve()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final String Sf(float f11) {
        if (f11 >= 0.001d) {
            p pVar = p.f81172a;
            String str = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f11)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            return If(str);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('<');
        p pVar2 = p.f81172a;
        String str2 = String.format("%.3f", Arrays.copyOf(new Object[]{Double.valueOf(0.001d)}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        sb2.append(str2);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Vf(float f11, float f12, boolean z11) {
        getMBinding().f32787b.setVisibility(0);
        getMBinding().f32787b.setCardElevation(ne());
        String str = this.mTag;
        int iHashCode = str.hashCode();
        if (iHashCode == -2082521817) {
            if (str.equals("month_energy")) {
                Calendar calendarDe = De();
                long j11 = 1000;
                calendarDe.setTimeInMillis(this.currentMonthStartTimestamp * j11);
                calendarDe.add(5, (int) f11);
                Wf(De().getTimeInMillis() / j11, null, f12);
                return;
            }
            return;
        }
        if (iHashCode == -2058528566) {
            if (str.equals("year_energy")) {
                Xf(this.yearEnergyStartTimestamp, f11, f12);
            }
        } else if (iHashCode == 135505035 && str.equals("day_energy")) {
            Calendar calendarDe2 = De();
            long j12 = 1000;
            calendarDe2.setTimeInMillis(this.dayEnergyStartTimestamp * j12);
            calendarDe2.add(5, this.mPosition);
            Wf(De().getTimeInMillis() / j12, Integer.valueOf((int) f11), f12);
        }
    }

    private final void Wf(long timestamp, Integer x11, float energyData) {
        String str;
        De().setTimeInMillis(timestamp * ((long) 1000));
        TextView textView = getMBinding().f32789d;
        if (x11 != null) {
            this.calendar24h.set(11, x11.intValue());
            String str2 = Le().format(De().getTime()) + ' ' + xe().format(this.calendar24h.getTime());
            this.calendar24h.add(11, 1);
            String strY = xe().format(this.calendar24h.getTime());
            kotlin.jvm.internal.j.g(strY, "hourSdfm.format(calendar24h.time)");
            if (y.u(getContext()) && t.C(strY, "00", false, 2, null)) {
                strY = t.y(strY, "00:", "24:", false, 4, null);
            }
            str = str2 + '~' + strY;
        } else {
            str = Ve().format(De().getTime());
        }
        textView.setText(str);
        if (energyData < 0.0f) {
            getMBinding().f32788c.setText(jf("-", ""));
        } else {
            getMBinding().f32788c.setText(jf(Sf(energyData), ve()));
        }
    }

    private final void Xf(long j11, float f11, float f12) {
        De().setTimeInMillis(j11 * ((long) 1000));
        De().add(2, (int) f11);
        getMBinding().f32789d.setText(ff().format(De().getTime()));
        if (f12 < 0.0f) {
            getMBinding().f32788c.setText(jf("-", ""));
        } else {
            getMBinding().f32788c.setText(jf(Sf(f12), ve()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Integer> Ye(List<Integer> past3MonthEnergy, long startTimestampInSeconds) {
        Calendar calendar = Calendar.getInstance(re());
        calendar.setTimeInMillis(startTimestampInSeconds * ((long) 1000));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(calendar.getActualMaximum(5)));
        for (int i11 = 0; i11 < 2; i11++) {
            calendar.add(2, 1);
            arrayList.add(Integer.valueOf(calendar.getActualMaximum(5)));
        }
        int i12 = this.mPosition;
        return i12 != 0 ? i12 != 1 ? past3MonthEnergy.subList(((Number) arrayList.get(1)).intValue() + ((Number) arrayList.get(0)).intValue(), past3MonthEnergy.size()) : past3MonthEnergy.subList(((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(1)).intValue() + ((Number) arrayList.get(0)).intValue()) : past3MonthEnergy.subList(0, ((Number) arrayList.get(0)).intValue());
    }

    private final SpannableString jf(String dataStr, String unit) {
        SpannableString spannableString = new SpannableString(dataStr + ' ' + unit);
        spannableString.setSpan(qf(), 0, dataStr.length(), 33);
        spannableString.setSpan(nf(), 0, spannableString.length(), 34);
        return spannableString;
    }

    private final float ne() {
        return ((Number) this.cardElevation.getValue()).floatValue();
    }

    private final ForegroundColorSpan nf() {
        return (ForegroundColorSpan) this.textColorSpan.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Integer> pe(List<Integer> past7dEnergy) {
        int i11 = this.mPosition;
        return past7dEnergy.subList(i11 * 24, (i11 + 1) * 24);
    }

    private final AbsoluteSizeSpan qf() {
        return (AbsoluteSizeSpan) this.textSizeSpan.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TimeZone re() {
        Object value = this.deviceTimeZone.getValue();
        kotlin.jvm.internal.j.g(value, "<get-deviceTimeZone>(...)");
        return (TimeZone) value;
    }

    private final String ve() {
        return (String) this.energyUnit.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wf(EnergyDataSingleChartLandFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMBinding().f32786a.highlightValue((Highlight) null, true);
    }

    public final SimpleDateFormat Le() {
        return (SimpleDateFormat) this.monthDaySdfm.getValue();
    }

    public final SimpleDateFormat Ve() {
        return (SimpleDateFormat) this.monthDayYearSdfm.getValue();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        MutableLiveData<EnergyPowerDataResult> mutableLiveDataE = Ke().E(this.mTag);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<EnergyPowerDataResult, pf0.j> lVar = new yf0.l<EnergyPowerDataResult, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(EnergyPowerDataResult energyPowerDataResult) {
                invoke2(energyPowerDataResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(EnergyPowerDataResult energyPowerDataResult) {
                if (energyPowerDataResult != null) {
                    EnergyDataSingleChartLandFragment energyDataSingleChartLandFragment = this.this$0;
                    String str = energyDataSingleChartLandFragment.mTag;
                    if (kotlin.jvm.internal.j.c(str, "day_energy")) {
                        energyDataSingleChartLandFragment.dayEnergyStartTimestamp = energyPowerDataResult.getStartTimestamp();
                        List<Integer> listPe = energyDataSingleChartLandFragment.pe(energyPowerDataResult.getData());
                        energyDataSingleChartLandFragment.dayTotal = 0.0f;
                        Iterator<Integer> it = listPe.iterator();
                        while (it.hasNext()) {
                            int iIntValue = it.next().intValue();
                            if (iIntValue >= 0) {
                                energyDataSingleChartLandFragment.dayTotal += iIntValue;
                            }
                        }
                        energyDataSingleChartLandFragment.dayTotal /= 1000.0f;
                        energyDataSingleChartLandFragment.getMBinding().f32786a.highlightValue((Highlight) null, true);
                        Calendar calendar = Calendar.getInstance(energyDataSingleChartLandFragment.re());
                        long j11 = 1000;
                        calendar.setTimeInMillis(energyDataSingleChartLandFragment.dayEnergyStartTimestamp * j11);
                        calendar.add(5, energyDataSingleChartLandFragment.mPosition);
                        energyDataSingleChartLandFragment.getMBinding().f32786a.g(listPe, energyDataSingleChartLandFragment.re(), calendar.getTimeInMillis() / j11);
                        qb0.a.d("updateEnergyDataDay", "position:" + energyDataSingleChartLandFragment.mPosition + ",dayEnergyStartTimestamp:" + energyDataSingleChartLandFragment.dayEnergyStartTimestamp + ",data:" + xc0.b.g(listPe));
                        return;
                    }
                    if (!kotlin.jvm.internal.j.c(str, "month_energy")) {
                        if (energyDataSingleChartLandFragment.Bf()) {
                            energyDataSingleChartLandFragment.yearEnergyStartTimestamp = energyPowerDataResult.getStartTimestamp();
                        } else {
                            Calendar calendar2 = Calendar.getInstance(energyDataSingleChartLandFragment.re());
                            long j12 = 1000;
                            calendar2.setTimeInMillis(energyPowerDataResult.getStartTimestamp() * j12);
                            calendar2.add(1, 1);
                            energyDataSingleChartLandFragment.yearEnergyStartTimestamp = calendar2.getTimeInMillis() / j12;
                        }
                        boolean zBf = energyDataSingleChartLandFragment.Bf();
                        List<Integer> data = energyPowerDataResult.getData();
                        List<Integer> listSubList = zBf ? data.subList(0, 12) : data.subList(12, 24);
                        energyDataSingleChartLandFragment.yearTotal = 0.0f;
                        Iterator<Integer> it2 = listSubList.iterator();
                        while (it2.hasNext()) {
                            energyDataSingleChartLandFragment.yearTotal += it2.next().intValue();
                        }
                        energyDataSingleChartLandFragment.yearTotal /= 1000.0f;
                        energyDataSingleChartLandFragment.getMBinding().f32786a.highlightValue((Highlight) null, true);
                        energyDataSingleChartLandFragment.getMBinding().f32786a.g(listSubList, energyDataSingleChartLandFragment.re(), energyDataSingleChartLandFragment.yearEnergyStartTimestamp);
                        qb0.a.d("updateEnergyDataYear", "yearEnergyStartTimestamp:" + energyDataSingleChartLandFragment.yearEnergyStartTimestamp);
                        return;
                    }
                    Calendar calendar3 = Calendar.getInstance(energyDataSingleChartLandFragment.re());
                    long j13 = 1000;
                    calendar3.setTimeInMillis(energyPowerDataResult.getStartTimestamp() * j13);
                    calendar3.add(2, energyDataSingleChartLandFragment.mPosition);
                    energyDataSingleChartLandFragment.currentMonthStartTimestamp = calendar3.getTimeInMillis() / j13;
                    List<Integer> listYe = energyDataSingleChartLandFragment.Ye(energyPowerDataResult.getData(), energyPowerDataResult.getStartTimestamp());
                    energyDataSingleChartLandFragment.monthTotal = 0.0f;
                    Iterator<Integer> it3 = listYe.iterator();
                    while (it3.hasNext()) {
                        int iIntValue2 = it3.next().intValue();
                        if (iIntValue2 >= 0) {
                            energyDataSingleChartLandFragment.monthTotal += iIntValue2;
                        }
                    }
                    energyDataSingleChartLandFragment.monthTotal /= 1000.0f;
                    energyDataSingleChartLandFragment.getMBinding().f32786a.highlightValue((Highlight) null, true);
                    energyDataSingleChartLandFragment.getMBinding().f32786a.g(listYe, energyDataSingleChartLandFragment.re(), energyDataSingleChartLandFragment.currentMonthStartTimestamp);
                    qb0.a.d("updateEnergyDataMonth", "position:" + energyDataSingleChartLandFragment.mPosition + ",currentMonthStartTimestamp:" + energyDataSingleChartLandFragment.currentMonthStartTimestamp + ",monthData:" + xc0.b.g(listYe));
                }
            }
        };
        mutableLiveDataE.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnergyDataSingleChartLandFragment.Pf(lVar, obj);
            }
        });
    }

    public final SimpleDateFormat Ze() {
        return (SimpleDateFormat) this.monthYearSdfm.getValue();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f51526p0.clear();
    }

    public final SimpleDateFormat ff() {
        return (SimpleDateFormat) this.shortMonthYearSdfm.getValue();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_energy_data_single_chart_land;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        Bundle arguments = getArguments();
        this.mPosition = arguments != null ? arguments.getInt("position") : 0;
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("tag") : null;
        if (string == null) {
            string = "";
        }
        this.mTag = string;
        Bundle arguments3 = getArguments();
        this.mItemCount = arguments3 != null ? arguments3.getInt("item_count") : 1;
        getMBinding().f32786a.setOnDrawHighlightLineListener(new yf0.l<Float, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.EnergyDataSingleChartLandFragment.initView.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Float f11) {
                invoke(f11.floatValue());
                return pf0.j.f86523a;
            }

            public final void invoke(float f11) {
                EnergyDataSingleChartLandFragment.this.Ff(f11);
            }
        });
        getMBinding().f32786a.setOnChartValueSelectedListener(new b());
        getMBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnergyDataSingleChartLandFragment.wf(this.f51567a, view);
            }
        });
        if (kotlin.jvm.internal.j.c(this.mTag, "day_energy")) {
            getMBinding().f32786a.setXAxisLabelCount(13);
        }
        getMBinding().f32786a.setOnChartGestureListener(new c());
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final SimpleDateFormat tf() {
        return (SimpleDateFormat) this.yearSdfm.getValue();
    }

    public final SimpleDateFormat xe() {
        return (SimpleDateFormat) this.hourSdfm.getValue();
    }

    /* JADX INFO: compiled from: EnergyDataSingleChartLandFragment.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J,\u0010\u0011\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016J\"\u0010\u0014\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\"\u0010\u0017\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016¨\u0006\u0018"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/land/EnergyDataSingleChartLandFragment$c", "Lcom/github/mikephil/charting/listener/OnChartGestureListener;", "Landroid/view/MotionEvent;", "me", "Lcom/github/mikephil/charting/listener/ChartTouchListener$ChartGesture;", "lastPerformedGesture", "Lpf0/j;", "onChartGestureStart", "onChartGestureEnd", "onChartLongPressed", "onChartDoubleTapped", "onChartSingleTapped", "me1", "me2", "", "velocityX", "velocityY", "onChartFling", "scaleX", "scaleY", "onChartScale", "dX", "dY", "onChartTranslate", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements OnChartGestureListener {
        c() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartGestureEnd(MotionEvent motionEvent, ChartTouchListener.ChartGesture chartGesture) {
            if (kotlin.jvm.internal.j.c(EnergyDataSingleChartLandFragment.this.Ke().B().getValue(), Boolean.FALSE)) {
                EnergyDataSingleChartLandFragment.this.Ke().B().postValue(Boolean.TRUE);
            }
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartLongPressed(MotionEvent motionEvent) {
            if (kotlin.jvm.internal.j.c(EnergyDataSingleChartLandFragment.this.Ke().B().getValue(), Boolean.TRUE)) {
                EnergyDataSingleChartLandFragment.this.Ke().B().postValue(Boolean.FALSE);
            }
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartDoubleTapped(MotionEvent motionEvent) {
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartSingleTapped(MotionEvent motionEvent) {
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartGestureStart(MotionEvent motionEvent, ChartTouchListener.ChartGesture chartGesture) {
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartScale(MotionEvent motionEvent, float f11, float f12) {
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartTranslate(MotionEvent motionEvent, float f11, float f12) {
        }

        @Override // com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        }
    }
}
