package com.tplink.hellotp.features.device.schedule.builder.ui.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.features.device.schedule.builder.ui.a;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanel;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView;
import com.tplink.hellotp.ui.NonSwipeableViewPager;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import u7.i;
import u7.j;

/* JADX INFO: compiled from: TimePickerSlidingPanel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002&*B\u0013\b\u0016\u0012\b\u0010P\u001a\u0004\u0018\u00010O¢\u0006\u0004\bQ\u0010RB\u001d\b\u0016\u0012\b\u0010P\u001a\u0004\u0018\u00010O\u0012\b\u0010T\u001a\u0004\u0018\u00010S¢\u0006\u0004\bQ\u0010UB%\b\u0016\u0012\b\u0010P\u001a\u0004\u0018\u00010O\u0012\b\u0010T\u001a\u0004\u0018\u00010S\u0012\u0006\u0010V\u001a\u00020\u0017¢\u0006\u0004\bQ\u0010WJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0014J.\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010JB\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u000bJ\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0017H\u0016J \u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0017H\u0016J\u0016\u0010 \u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\"\u001a\u00020!J\u0006\u0010#\u001a\u00020\u0017J\u0006\u0010$\u001a\u00020\u0017R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010.R\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00101R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u00101R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0017088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010=R\u0016\u0010A\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010\u0015\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010=¨\u0006X"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanel;", "Landroid/widget/LinearLayout;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "Lpf0/j;", "e", "Landroid/view/View;", "pickerView", "setupTimePickerView", "setupSunriseOffsetPickerView", "setupSunsetOffsetPickerView", "onFinishInflate", "", "isSupportOffset", "isSupportSunriseSunset", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanel$a;", "locationRequiredListener", "c", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanel$b;", "onTimeChangedListener", "isSupportMinInterval", "d", "", "position", "onPageSelected", DefaultStatesBean.KEY_STATE, "onPageScrollStateChanged", "", "positionOffset", "positionOffsetPixels", "onPageScrolled", "setupView", "Lcom/tplinkra/iot/devices/common/Schedule$TimeOption;", "getTimeOption", "getMinutes", "getOffsetMins", "Lcom/tplink/hellotp/ui/tab/SlidingSelectorTabLayout;", "a", "Lcom/tplink/hellotp/ui/tab/SlidingSelectorTabLayout;", "tabLayout", "Lcom/tplink/hellotp/ui/NonSwipeableViewPager;", "b", "Lcom/tplink/hellotp/ui/NonSwipeableViewPager;", "viewPager", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerPageAdapter;", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerPageAdapter;", "timePickerPageAdapter", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/OffsetTimePickerView;", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/OffsetTimePickerView;", "sunrisePickerView", "sunsetPickerView", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerView;", "f", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerView;", "timePickerView", "", "g", "Ljava/util/List;", "pageLayouts", "i", "Z", "k", "o", "I", "offsetMin", "p", "Lcom/tplinkra/iot/devices/common/Schedule$TimeOption;", "timeOption", "Lcom/tplink/smarthome/model/TpTime;", "q", "Lcom/tplink/smarthome/model/TpTime;", "tpTime", "r", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanel$a;", "s", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanel$b;", "timeChangedListener", "v", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TimePickerSlidingPanel extends LinearLayout implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private SlidingSelectorTabLayout tabLayout;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private NonSwipeableViewPager viewPager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TimePickerPageAdapter timePickerPageAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private OffsetTimePickerView sunrisePickerView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private OffsetTimePickerView sunsetPickerView;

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
    private Schedule.TimeOption timeOption;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private TpTime tpTime;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private a locationRequiredListener;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private b timeChangedListener;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportMinInterval;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f15644w = new LinkedHashMap();

    /* JADX INFO: compiled from: TimePickerSlidingPanel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanel$a;", "", "Lcom/tplinkra/iot/devices/common/Schedule$TimeOption;", "timeOption", "Lpf0/j;", "z9", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void z9(Schedule.TimeOption timeOption);
    }

    /* JADX INFO: compiled from: TimePickerSlidingPanel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanel$b;", "", "", "timeInMin", "Lpf0/j;", "v4", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void v4(int i11);
    }

    /* JADX INFO: compiled from: TimePickerSlidingPanel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15645a;

        static {
            int[] iArr = new int[Schedule.TimeOption.values().length];
            try {
                iArr[Schedule.TimeOption.SUNRISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Schedule.TimeOption.SUNSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15645a = iArr;
        }
    }

    public TimePickerSlidingPanel(Context context) {
        super(context);
        int i11 = j.view_offset_time_picker;
        this.pageLayouts = r.n(Integer.valueOf(j.view_time_picker), Integer.valueOf(i11), Integer.valueOf(i11));
        this.tpTime = new TpTime();
    }

    private final void e() {
        SlidingSelectorTabLayout slidingSelectorTabLayout = this.tabLayout;
        if (slidingSelectorTabLayout != null) {
            int i11 = 0;
            if (!this.isSupportSunriseSunset) {
                this.pageLayouts = r.n(Integer.valueOf(j.view_time_picker));
                slidingSelectorTabLayout.setVisibility(8);
            }
            Context context = getContext();
            kotlin.jvm.internal.j.g(context, "context");
            TimePickerPageAdapter timePickerPageAdapter = new TimePickerPageAdapter(context, this.pageLayouts, this);
            this.timePickerPageAdapter = timePickerPageAdapter;
            NonSwipeableViewPager nonSwipeableViewPager = this.viewPager;
            if (nonSwipeableViewPager != null) {
                nonSwipeableViewPager.setAdapter(timePickerPageAdapter);
                slidingSelectorTabLayout.setupWithViewPager(nonSwipeableViewPager);
                Schedule.TimeOption timeOption = this.timeOption;
                int i12 = timeOption == null ? -1 : c.f15645a[timeOption.ordinal()];
                if (i12 == 1) {
                    i11 = 1;
                } else if (i12 == 2) {
                    i11 = 2;
                }
                nonSwipeableViewPager.setCurrentItem(i11);
                nonSwipeableViewPager.setImportantForAccessibility(2);
                nonSwipeableViewPager.addOnPageChangeListener(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(TimePickerSlidingPanel this$0, TimePickerView it, ScheduleWheelView scheduleWheelView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "$it");
        b bVar = this$0.timeChangedListener;
        if (bVar == null || bVar == null) {
            return;
        }
        bVar.v4(it.getMinutes());
    }

    private final void setupSunriseOffsetPickerView(View view) {
        kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.OffsetTimePickerView");
        OffsetTimePickerView offsetTimePickerView = (OffsetTimePickerView) view;
        this.sunrisePickerView = offsetTimePickerView;
        if (offsetTimePickerView != null) {
            Schedule.TimeOption timeOption = this.timeOption;
            Schedule.TimeOption timeOption2 = Schedule.TimeOption.SUNRISE;
            offsetTimePickerView.i(this.isSupportOffset, timeOption == timeOption2 ? this.offsetMin : 0, timeOption2);
        }
    }

    private final void setupSunsetOffsetPickerView(View view) {
        kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.OffsetTimePickerView");
        OffsetTimePickerView offsetTimePickerView = (OffsetTimePickerView) view;
        this.sunsetPickerView = offsetTimePickerView;
        if (offsetTimePickerView != null) {
            Schedule.TimeOption timeOption = this.timeOption;
            Schedule.TimeOption timeOption2 = Schedule.TimeOption.SUNSET;
            offsetTimePickerView.i(this.isSupportOffset, timeOption == timeOption2 ? this.offsetMin : 0, timeOption2);
        }
    }

    private final void setupTimePickerView(View view) {
        kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerView");
        final TimePickerView timePickerView = (TimePickerView) view;
        this.timePickerView = timePickerView;
        if (timePickerView != null) {
            timePickerView.i(new am.a() { // from class: qe.e
                @Override // am.a
                public final void a6(ScheduleWheelView scheduleWheelView, int i11, int i12) {
                    TimePickerSlidingPanel.f(this.f87108a, timePickerView, scheduleWheelView, i11, i12);
                }
            });
            timePickerView.o(this.tpTime, this.isSupportMinInterval);
            b bVar = this.timeChangedListener;
            if (bVar != null) {
                bVar.v4(timePickerView.getMinutes());
            }
        }
    }

    public View b(int i11) {
        Map<Integer, View> map = this.f15644w;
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

    public final void c(boolean z11, boolean z12, Schedule schedule, a aVar) {
        Schedule.TimeOption timeOption;
        this.isSupportOffset = z11;
        this.isSupportSunriseSunset = z12;
        Integer soffset = schedule != null ? schedule.getSoffset() : null;
        this.offsetMin = soffset == null ? 0 : soffset.intValue();
        if (schedule == null || (timeOption = schedule.getTimeOption()) == null) {
            timeOption = Schedule.TimeOption.TIME;
        }
        this.timeOption = timeOption;
        a.Companion companion = com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE;
        Context context = getContext();
        kotlin.jvm.internal.j.g(context, "context");
        this.tpTime = companion.e(schedule, context);
        this.locationRequiredListener = aVar;
        e();
    }

    public final void d(boolean z11, boolean z12, Schedule schedule, a aVar, b bVar, boolean z13) {
        Schedule.TimeOption timeOption;
        this.isSupportOffset = z11;
        this.isSupportSunriseSunset = z12;
        Integer soffset = schedule != null ? schedule.getSoffset() : null;
        this.offsetMin = soffset == null ? 0 : soffset.intValue();
        if (schedule == null || (timeOption = schedule.getTimeOption()) == null) {
            timeOption = Schedule.TimeOption.TIME;
        }
        this.timeOption = timeOption;
        a.Companion companion = com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE;
        Context context = getContext();
        kotlin.jvm.internal.j.g(context, "context");
        this.tpTime = companion.e(schedule, context);
        this.locationRequiredListener = aVar;
        this.timeChangedListener = bVar;
        this.isSupportMinInterval = z13;
        e();
    }

    public final int getMinutes() {
        TimePickerView timePickerView = this.timePickerView;
        if (timePickerView != null) {
            return timePickerView.getMinutes();
        }
        return 0;
    }

    public final int getOffsetMins() {
        OffsetTimePickerView offsetTimePickerView;
        NonSwipeableViewPager nonSwipeableViewPager = this.viewPager;
        Integer numValueOf = nonSwipeableViewPager != null ? Integer.valueOf(nonSwipeableViewPager.getCurrentItem()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            OffsetTimePickerView offsetTimePickerView2 = this.sunrisePickerView;
            if (offsetTimePickerView2 != null) {
                return offsetTimePickerView2.getOffsetMins();
            }
            return 0;
        }
        if (numValueOf == null || numValueOf.intValue() != 2 || (offsetTimePickerView = this.sunsetPickerView) == null) {
            return 0;
        }
        return offsetTimePickerView.getOffsetMins();
    }

    public final Schedule.TimeOption getTimeOption() {
        NonSwipeableViewPager nonSwipeableViewPager = this.viewPager;
        Integer numValueOf = nonSwipeableViewPager != null ? Integer.valueOf(nonSwipeableViewPager.getCurrentItem()) : null;
        return (numValueOf != null && numValueOf.intValue() == 0) ? Schedule.TimeOption.TIME : (numValueOf != null && numValueOf.intValue() == 1) ? Schedule.TimeOption.SUNRISE : (numValueOf != null && numValueOf.intValue() == 2) ? Schedule.TimeOption.SUNSET : Schedule.TimeOption.TIME;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.tabLayout = (SlidingSelectorTabLayout) b(i.layout_sliding_selector_tab);
        this.viewPager = (NonSwipeableViewPager) b(i.view_pager);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        a aVar;
        if (i11 == 0) {
            a aVar2 = this.locationRequiredListener;
            if (aVar2 != null) {
                aVar2.z9(Schedule.TimeOption.TIME);
                return;
            }
            return;
        }
        if (i11 != 1) {
            if (i11 == 2 && (aVar = this.locationRequiredListener) != null) {
                aVar.z9(Schedule.TimeOption.SUNSET);
                return;
            }
            return;
        }
        a aVar3 = this.locationRequiredListener;
        if (aVar3 != null) {
            aVar3.z9(Schedule.TimeOption.SUNRISE);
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

    public TimePickerSlidingPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i11 = j.view_offset_time_picker;
        this.pageLayouts = r.n(Integer.valueOf(j.view_time_picker), Integer.valueOf(i11), Integer.valueOf(i11));
        this.tpTime = new TpTime();
    }

    public TimePickerSlidingPanel(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        int i12 = j.view_offset_time_picker;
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
