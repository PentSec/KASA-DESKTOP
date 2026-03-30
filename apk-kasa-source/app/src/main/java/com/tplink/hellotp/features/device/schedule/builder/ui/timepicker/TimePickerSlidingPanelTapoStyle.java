package com.tplink.hellotp.features.device.schedule.builder.ui.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.features.device.schedule.builder.ui.a;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanelTapoStyle;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView;
import com.tplink.hellotp.ui.NonSwipeableViewPager;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplink.iot.cloud.enumerate.RuleTimeType;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ScheduleRuleBean;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import u7.i;
import u7.j;

/* JADX INFO: compiled from: TimePickerSlidingPanelTapoStyle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0004048<B\u0013\b\u0016\u0012\b\u0010b\u001a\u0004\u0018\u00010a¢\u0006\u0004\bc\u0010dB\u001d\b\u0016\u0012\b\u0010b\u001a\u0004\u0018\u00010a\u0012\b\u0010f\u001a\u0004\u0018\u00010e¢\u0006\u0004\bc\u0010gB%\b\u0016\u0012\b\u0010b\u001a\u0004\u0018\u00010a\u0012\b\u0010f\u001a\u0004\u0018\u00010e\u0012\u0006\u0010h\u001a\u00020\u001a¢\u0006\u0004\bc\u0010iJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0014JV\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u000bJ\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001aH\u0016J \u0010\"\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001aH\u0016J\u0016\u0010#\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010%\u001a\u00020$J\u0006\u0010&\u001a\u00020\u001aJ\u0006\u0010'\u001a\u00020\u001aJ\u000e\u0010)\u001a\u00020\u00032\u0006\u0010(\u001a\u00020$J\u000e\u0010+\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u001aJ\u0016\u0010,\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020$J\u000e\u0010.\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u001aR\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010=R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001c\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001a0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010IR\u0016\u0010M\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010\u0018\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010I¨\u0006j"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle;", "Landroid/widget/LinearLayout;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "Lpf0/j;", "h", "Landroid/view/View;", "pickerView", "setupTimePickerView", "setupSunriseOffsetPickerView", "setupSunsetOffsetPickerView", "onFinishInflate", "", "isSupportOffset", "isSupportSunriseSunset", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/ScheduleRuleBean;", "schedule", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle$a;", "locationRequiredListener", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle$d;", "onTimeChangedListener", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle$b;", "onSunriseOffsetChangedListener", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle$c;", "onSunsetOffsetChangedListener", "isSupportMinInterval", "e", "", "position", "onPageSelected", DefaultStatesBean.KEY_STATE, "onPageScrollStateChanged", "", "positionOffset", "positionOffsetPixels", "onPageScrolled", "setupView", "Lcom/tplink/iot/cloud/enumerate/RuleTimeType;", "getTimeOption", "getMinutes", "getOffsetMins", "timeType", "setTimeOption", "offset", "setOffset", "setAwayModeOffset", "customTime", "setTpTime", "Lcom/tplink/hellotp/ui/tab/SlidingSelectorTabLayout;", "a", "Lcom/tplink/hellotp/ui/tab/SlidingSelectorTabLayout;", "tabLayout", "Lcom/tplink/hellotp/ui/NonSwipeableViewPager;", "b", "Lcom/tplink/hellotp/ui/NonSwipeableViewPager;", "viewPager", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerPageAdapterTapoStyle;", "c", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerPageAdapterTapoStyle;", "timePickerPageAdapter", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/OffsetTimePickerViewTapoStyle;", "d", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/OffsetTimePickerViewTapoStyle;", "sunrisePickerView", "sunsetPickerView", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerView;", "f", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerView;", "timePickerView", "", "g", "Ljava/util/List;", "pageLayouts", "i", "Z", "k", "o", "I", "offsetMin", "p", "Lcom/tplink/iot/cloud/enumerate/RuleTimeType;", "timeOption", "Lcom/tplink/smarthome/model/TpTime;", "q", "Lcom/tplink/smarthome/model/TpTime;", "tpTime", "r", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle$a;", "s", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle$d;", "timeChangedListener", "v", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle$b;", "sunriseOffsetChangedListener", "w", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle$c;", "sunsetOffsetChangedListener", "x", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TimePickerSlidingPanelTapoStyle extends LinearLayout implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private SlidingSelectorTabLayout tabLayout;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private NonSwipeableViewPager viewPager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TimePickerPageAdapterTapoStyle timePickerPageAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private OffsetTimePickerViewTapoStyle sunrisePickerView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private OffsetTimePickerViewTapoStyle sunsetPickerView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private TimePickerView timePickerView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<Integer> pageLayouts;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportSunriseSunset;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportOffset;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int offsetMin;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private RuleTimeType timeOption;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private TpTime tpTime;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private a locationRequiredListener;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private d timeChangedListener;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private b sunriseOffsetChangedListener;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private c sunsetOffsetChangedListener;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportMinInterval;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f15663y = new LinkedHashMap();

    /* JADX INFO: compiled from: TimePickerSlidingPanelTapoStyle.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle$a;", "", "Lcom/tplink/iot/cloud/enumerate/RuleTimeType;", "timeOption", "Lpf0/j;", "r9", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void r9(RuleTimeType ruleTimeType);
    }

    /* JADX INFO: compiled from: TimePickerSlidingPanelTapoStyle.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle$b;", "", "", "offsetInMin", "Lpf0/j;", "ng", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void ng(int i11);
    }

    /* JADX INFO: compiled from: TimePickerSlidingPanelTapoStyle.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle$c;", "", "", "offsetInMin", "Lpf0/j;", "D4", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface c {
        void D4(int i11);
    }

    /* JADX INFO: compiled from: TimePickerSlidingPanelTapoStyle.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle$d;", "", "", "timeInMin", "Lpf0/j;", "me", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface d {
        void me(int i11);
    }

    /* JADX INFO: compiled from: TimePickerSlidingPanelTapoStyle.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15664a;

        static {
            int[] iArr = new int[RuleTimeType.values().length];
            try {
                iArr[RuleTimeType.SUNRISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RuleTimeType.SUNSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15664a = iArr;
        }
    }

    public TimePickerSlidingPanelTapoStyle(Context context) {
        super(context);
        int i11 = j.view_offset_hour_min_picker;
        this.pageLayouts = r.n(Integer.valueOf(j.view_time_picker), Integer.valueOf(i11), Integer.valueOf(i11));
        this.tpTime = new TpTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(TimePickerSlidingPanelTapoStyle this$0, OffsetTimePickerViewTapoStyle it, ScheduleWheelView scheduleWheelView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "$it");
        b bVar = this$0.sunriseOffsetChangedListener;
        if (bVar != null) {
            bVar.ng(it.getOffsetMins());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(TimePickerSlidingPanelTapoStyle this$0, OffsetTimePickerViewTapoStyle it, ScheduleWheelView scheduleWheelView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "$it");
        c cVar = this$0.sunsetOffsetChangedListener;
        if (cVar != null) {
            cVar.D4(it.getOffsetMins());
        }
    }

    private final void h() {
        SlidingSelectorTabLayout slidingSelectorTabLayout = this.tabLayout;
        if (slidingSelectorTabLayout != null) {
            int i11 = 0;
            if (!this.isSupportSunriseSunset) {
                this.pageLayouts = r.n(Integer.valueOf(j.view_time_picker));
                slidingSelectorTabLayout.setVisibility(8);
            }
            Context context = getContext();
            kotlin.jvm.internal.j.g(context, "context");
            TimePickerPageAdapterTapoStyle timePickerPageAdapterTapoStyle = new TimePickerPageAdapterTapoStyle(context, this.pageLayouts, this);
            this.timePickerPageAdapter = timePickerPageAdapterTapoStyle;
            NonSwipeableViewPager nonSwipeableViewPager = this.viewPager;
            if (nonSwipeableViewPager != null) {
                nonSwipeableViewPager.setAdapter(timePickerPageAdapterTapoStyle);
                slidingSelectorTabLayout.setupWithViewPager(nonSwipeableViewPager);
                RuleTimeType ruleTimeType = this.timeOption;
                int i12 = ruleTimeType == null ? -1 : e.f15664a[ruleTimeType.ordinal()];
                if (i12 == 1) {
                    i11 = 1;
                } else if (i12 == 2) {
                    i11 = 2;
                }
                nonSwipeableViewPager.setCurrentItem(i11);
                nonSwipeableViewPager.addOnPageChangeListener(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(TimePickerSlidingPanelTapoStyle this$0, TimePickerView it, ScheduleWheelView scheduleWheelView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "$it");
        d dVar = this$0.timeChangedListener;
        if (dVar != null) {
            dVar.me(it.getMinutes());
        }
    }

    private final void setupSunriseOffsetPickerView(View view) {
        kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.OffsetTimePickerViewTapoStyle");
        final OffsetTimePickerViewTapoStyle offsetTimePickerViewTapoStyle = (OffsetTimePickerViewTapoStyle) view;
        this.sunrisePickerView = offsetTimePickerViewTapoStyle;
        if (offsetTimePickerViewTapoStyle != null) {
            offsetTimePickerViewTapoStyle.e(this.isSupportOffset, this.timeOption == RuleTimeType.SUNRISE ? this.offsetMin : 0, Schedule.TimeOption.SUNRISE);
            if (this.sunriseOffsetChangedListener != null) {
                offsetTimePickerViewTapoStyle.d(new am.a() { // from class: qe.f
                    @Override // am.a
                    public final void a6(ScheduleWheelView scheduleWheelView, int i11, int i12) {
                        TimePickerSlidingPanelTapoStyle.f(this.f87110a, offsetTimePickerViewTapoStyle, scheduleWheelView, i11, i12);
                    }
                });
            }
            b bVar = this.sunriseOffsetChangedListener;
            if (bVar != null) {
                bVar.ng(offsetTimePickerViewTapoStyle.getOffsetMins());
            }
        }
    }

    private final void setupSunsetOffsetPickerView(View view) {
        kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.OffsetTimePickerViewTapoStyle");
        final OffsetTimePickerViewTapoStyle offsetTimePickerViewTapoStyle = (OffsetTimePickerViewTapoStyle) view;
        this.sunsetPickerView = offsetTimePickerViewTapoStyle;
        if (offsetTimePickerViewTapoStyle != null) {
            offsetTimePickerViewTapoStyle.e(this.isSupportOffset, this.timeOption == RuleTimeType.SUNSET ? this.offsetMin : 0, Schedule.TimeOption.SUNSET);
            if (this.sunsetOffsetChangedListener != null) {
                offsetTimePickerViewTapoStyle.d(new am.a() { // from class: qe.h
                    @Override // am.a
                    public final void a6(ScheduleWheelView scheduleWheelView, int i11, int i12) {
                        TimePickerSlidingPanelTapoStyle.g(this.f87114a, offsetTimePickerViewTapoStyle, scheduleWheelView, i11, i12);
                    }
                });
            }
            c cVar = this.sunsetOffsetChangedListener;
            if (cVar != null) {
                cVar.D4(offsetTimePickerViewTapoStyle.getOffsetMins());
            }
        }
    }

    private final void setupTimePickerView(View view) {
        kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerView");
        final TimePickerView timePickerView = (TimePickerView) view;
        this.timePickerView = timePickerView;
        if (timePickerView != null) {
            timePickerView.o(this.tpTime, this.isSupportMinInterval);
            if (this.timeChangedListener != null) {
                timePickerView.i(new am.a() { // from class: qe.g
                    @Override // am.a
                    public final void a6(ScheduleWheelView scheduleWheelView, int i11, int i12) {
                        TimePickerSlidingPanelTapoStyle.i(this.f87112a, timePickerView, scheduleWheelView, i11, i12);
                    }
                });
            }
            d dVar = this.timeChangedListener;
            if (dVar != null) {
                dVar.me(timePickerView.getMinutes());
            }
        }
    }

    public View d(int i11) {
        Map<Integer, View> map = this.f15663y;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    public final void e(boolean z11, boolean z12, ScheduleRuleBean scheduleRuleBean, a aVar, d dVar, b bVar, c cVar, boolean z13) {
        RuleTimeType startTimeType;
        this.isSupportOffset = z11;
        this.isSupportSunriseSunset = z12;
        this.offsetMin = scheduleRuleBean != null ? scheduleRuleBean.getTimeOffset() : 0;
        if (scheduleRuleBean == null || (startTimeType = scheduleRuleBean.getStartTimeType()) == null) {
            startTimeType = RuleTimeType.NORMAL;
        }
        this.timeOption = startTimeType;
        a.Companion companion = com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE;
        Context context = getContext();
        kotlin.jvm.internal.j.g(context, "context");
        this.tpTime = companion.d(scheduleRuleBean, context);
        this.locationRequiredListener = aVar;
        this.timeChangedListener = dVar;
        this.sunriseOffsetChangedListener = bVar;
        this.sunsetOffsetChangedListener = cVar;
        this.isSupportMinInterval = z13;
        h();
    }

    public final int getMinutes() {
        TimePickerView timePickerView = this.timePickerView;
        if (timePickerView != null) {
            return timePickerView.getMinutes();
        }
        return 0;
    }

    public final int getOffsetMins() {
        OffsetTimePickerViewTapoStyle offsetTimePickerViewTapoStyle;
        NonSwipeableViewPager nonSwipeableViewPager = this.viewPager;
        Integer numValueOf = nonSwipeableViewPager != null ? Integer.valueOf(nonSwipeableViewPager.getCurrentItem()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            OffsetTimePickerViewTapoStyle offsetTimePickerViewTapoStyle2 = this.sunrisePickerView;
            if (offsetTimePickerViewTapoStyle2 != null) {
                return offsetTimePickerViewTapoStyle2.getOffsetMins();
            }
            return 0;
        }
        if (numValueOf == null || numValueOf.intValue() != 2 || (offsetTimePickerViewTapoStyle = this.sunsetPickerView) == null) {
            return 0;
        }
        return offsetTimePickerViewTapoStyle.getOffsetMins();
    }

    public final RuleTimeType getTimeOption() {
        NonSwipeableViewPager nonSwipeableViewPager = this.viewPager;
        Integer numValueOf = nonSwipeableViewPager != null ? Integer.valueOf(nonSwipeableViewPager.getCurrentItem()) : null;
        return (numValueOf != null && numValueOf.intValue() == 0) ? RuleTimeType.NORMAL : (numValueOf != null && numValueOf.intValue() == 1) ? RuleTimeType.SUNRISE : (numValueOf != null && numValueOf.intValue() == 2) ? RuleTimeType.SUNSET : RuleTimeType.NORMAL;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.tabLayout = (SlidingSelectorTabLayout) d(i.layout_sliding_selector_tab);
        this.viewPager = (NonSwipeableViewPager) d(i.view_pager);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        a aVar;
        if (i11 == 0) {
            a aVar2 = this.locationRequiredListener;
            if (aVar2 != null) {
                aVar2.r9(RuleTimeType.NORMAL);
                return;
            }
            return;
        }
        if (i11 != 1) {
            if (i11 == 2 && (aVar = this.locationRequiredListener) != null) {
                aVar.r9(RuleTimeType.SUNSET);
                return;
            }
            return;
        }
        a aVar3 = this.locationRequiredListener;
        if (aVar3 != null) {
            aVar3.r9(RuleTimeType.SUNRISE);
        }
    }

    public final void setAwayModeOffset(int i11, RuleTimeType timeType) {
        OffsetTimePickerViewTapoStyle offsetTimePickerViewTapoStyle;
        kotlin.jvm.internal.j.h(timeType, "timeType");
        this.offsetMin = i11;
        int i12 = e.f15664a[timeType.ordinal()];
        if (i12 != 1) {
            if (i12 == 2 && (offsetTimePickerViewTapoStyle = this.sunsetPickerView) != null) {
                offsetTimePickerViewTapoStyle.setOffset(i11);
                return;
            }
            return;
        }
        OffsetTimePickerViewTapoStyle offsetTimePickerViewTapoStyle2 = this.sunrisePickerView;
        if (offsetTimePickerViewTapoStyle2 != null) {
            offsetTimePickerViewTapoStyle2.setOffset(i11);
        }
    }

    public final void setOffset(int i11) {
        OffsetTimePickerViewTapoStyle offsetTimePickerViewTapoStyle;
        this.offsetMin = i11;
        RuleTimeType ruleTimeType = this.timeOption;
        int i12 = ruleTimeType == null ? -1 : e.f15664a[ruleTimeType.ordinal()];
        if (i12 != 1) {
            if (i12 == 2 && (offsetTimePickerViewTapoStyle = this.sunsetPickerView) != null) {
                offsetTimePickerViewTapoStyle.setOffset(i11);
                return;
            }
            return;
        }
        OffsetTimePickerViewTapoStyle offsetTimePickerViewTapoStyle2 = this.sunrisePickerView;
        if (offsetTimePickerViewTapoStyle2 != null) {
            offsetTimePickerViewTapoStyle2.setOffset(i11);
        }
    }

    public final void setTimeOption(RuleTimeType timeType) {
        kotlin.jvm.internal.j.h(timeType, "timeType");
        this.timeOption = timeType;
        NonSwipeableViewPager nonSwipeableViewPager = this.viewPager;
        if (nonSwipeableViewPager == null) {
            return;
        }
        int i11 = timeType == null ? -1 : e.f15664a[timeType.ordinal()];
        int i12 = 1;
        if (i11 != 1) {
            i12 = 2;
            if (i11 != 2) {
                i12 = 0;
            }
        }
        nonSwipeableViewPager.setCurrentItem(i12);
    }

    public final void setTpTime(int i11) {
        TpTime tpTimeC = TpTime.c(i11, getContext());
        kotlin.jvm.internal.j.g(tpTimeC, "getTimeFromMin(customTime.toLong(), context)");
        this.tpTime = tpTimeC;
        TimePickerView timePickerView = this.timePickerView;
        if (timePickerView != null) {
            timePickerView.r(tpTimeC);
        }
    }

    public final void setupView(View pickerView, int i11) {
        kotlin.jvm.internal.j.h(pickerView, "pickerView");
        if (i11 == 0) {
            setupTimePickerView(pickerView);
        } else if (i11 == 1) {
            setupSunriseOffsetPickerView(pickerView);
        } else {
            if (i11 != 2) {
                return;
            }
            setupSunsetOffsetPickerView(pickerView);
        }
    }

    public TimePickerSlidingPanelTapoStyle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i11 = j.view_offset_hour_min_picker;
        this.pageLayouts = r.n(Integer.valueOf(j.view_time_picker), Integer.valueOf(i11), Integer.valueOf(i11));
        this.tpTime = new TpTime();
    }

    public TimePickerSlidingPanelTapoStyle(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        int i12 = j.view_offset_hour_min_picker;
        this.pageLayouts = r.n(Integer.valueOf(j.view_time_picker), Integer.valueOf(i12), Integer.valueOf(i12));
        this.tpTime = new TpTime();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
    }
}
