package com.tplink.iot.widget.calendar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.base.BaseAdapter;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import hz.OneDayItem;
import hz.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: EventsLogCalendarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001D\u0018\u0000 O2\u00020\u0001:\u0001!B'\b\u0007\u0012\u0006\u0010I\u001a\u00020H\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J\u0012\b\b\u0002\u0010L\u001a\u00020\n¢\u0006\u0004\bM\u0010NJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002J\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0016\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\nJ\u000e\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013J\u0014\u0010\u0018\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016J\u000e\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\nJ\u0016\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dJ&\u0010 \u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u00060#j\b\u0012\u0004\u0012\u00020\u0006`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010,\u001a\n )*\u0004\u0018\u00010(0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010;R\u0016\u0010=\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00105R\u0016\u0010?\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00105R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006P"}, d2 = {"Lcom/tplink/iot/widget/calendar/EventsLogCalendarView;", "Landroid/widget/FrameLayout;", "Landroidx/recyclerview/widget/RecyclerView;", "h", "Lcom/tplink/libbaseui/base/widget/calendar/a;", "oneDayInfo", "Lhz/b;", "oneDayItem", "Lpf0/j;", "j", "", "year", "month", "day", "i", "", "zoneId", AbstractSmartDevice.setTimeZone, "dayNum", "Lhz/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnDateSelectListener", "", "markDays", "setMarkedDate", "color", "setDayNormalTextColor", "", "timeInMillis", "", "smoothScroll", "l", "k", "a", "Lhz/a;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "dates", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "c", "Ljava/util/Calendar;", "calendar", "", "d", "[Ljava/lang/Integer;", "dayOfWeeks", "e", "[Ljava/lang/String;", "monthOfYears", "f", "I", "dayOfMonthNormalTextColor", "g", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mLinearLayoutManager", "currentSelectPosition", "o", "mDayNum", "Lcom/tplink/iot/base/BaseAdapter$b;", "p", "Lcom/tplink/iot/base/BaseAdapter$b;", "clickListener", "com/tplink/iot/widget/calendar/EventsLogCalendarView$adapter$1", "q", "Lcom/tplink/iot/widget/calendar/EventsLogCalendarView$adapter$1;", "adapter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "s", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EventsLogCalendarView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private a listener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<OneDayItem> dates;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Calendar calendar;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Integer[] dayOfWeeks;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String[] monthOfYears;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int dayOfMonthNormalTextColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private RecyclerView mRecyclerView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private LinearLayoutManager mLinearLayoutManager;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int currentSelectPosition;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int mDayNum;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final BaseAdapter.b clickListener;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final EventsLogCalendarView$adapter$1 adapter;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f62886r;

    /* JADX INFO: compiled from: EventsLogCalendarView.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/widget/calendar/EventsLogCalendarView$b", "Lcom/tplink/iot/base/BaseAdapter$b;", ExifInterface.GPS_DIRECTION_TRUE, "", "position", "Landroid/view/View;", "v", "Lpf0/j;", "r8", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements BaseAdapter.b {
        b() {
        }

        @Override // com.tplink.iot.base.BaseAdapter.b
        public <T> void r8(int i11, View view) {
            int size = EventsLogCalendarView.this.dates.size();
            int i12 = 0;
            while (i12 < size) {
                ((OneDayItem) EventsLogCalendarView.this.dates.get(i12)).l(i12 == i11);
                i12++;
            }
            notifyDataSetChanged();
            a aVar = EventsLogCalendarView.this.listener;
            if (aVar != null) {
                aVar.Ee(((OneDayItem) EventsLogCalendarView.this.dates.get(i11)).getYear(), ((OneDayItem) EventsLogCalendarView.this.dates.get(i11)).getMonthOfYear(), ((OneDayItem) EventsLogCalendarView.this.dates.get(i11)).getDayOfMonth());
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EventsLogCalendarView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final RecyclerView h() {
        RecyclerView recyclerView = new RecyclerView(getContext());
        recyclerView.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.adapter);
        new LinearSnapHelper().attachToRecyclerView(recyclerView);
        return recyclerView;
    }

    private final int i(int year, int month, int day) {
        int size = this.dates.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.dates.get(i11).getYear() == year && this.dates.get(i11).getMonthOfYear() == month && this.dates.get(i11).getDayOfMonth() == day) {
                return i11;
            }
        }
        return this.dates.size() - 1;
    }

    private final void j(com.tplink.libbaseui.base.widget.calendar.a aVar, OneDayItem oneDayItem) {
        if (aVar.e() == oneDayItem.getYear() && aVar.d() == oneDayItem.getMonthOfYear() + 1 && aVar.c() == oneDayItem.getDayOfMonth()) {
            oneDayItem.k(true);
        }
    }

    public final void k(int i11, int i12, int i13, boolean z11) {
        int i14 = i(i11, i12, i13);
        if (i14 == this.currentSelectPosition) {
            return;
        }
        this.currentSelectPosition = i14;
        int size = this.dates.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size) {
                break;
            }
            OneDayItem oneDayItem = this.dates.get(i15);
            if (i15 != i14) {
                z = false;
            }
            oneDayItem.l(z);
            i15++;
        }
        notifyDataSetChanged();
        int iFindFirstCompletelyVisibleItemPosition = this.mLinearLayoutManager.findFirstCompletelyVisibleItemPosition();
        if (iFindFirstCompletelyVisibleItemPosition <= i14 && i14 <= this.mLinearLayoutManager.findLastCompletelyVisibleItemPosition()) {
            return;
        }
        int i16 = i14 < iFindFirstCompletelyVisibleItemPosition ? i14 - 6 : i14 + 6;
        if (z11) {
            this.mRecyclerView.smoothScrollToPosition(i16 >= 0 ? i16 > 30 ? 30 : i16 : 0);
        } else {
            this.mRecyclerView.scrollToPosition(i16 >= 0 ? i16 > 30 ? 30 : i16 : 0);
        }
    }

    public final void l(long j11, boolean z11) {
        Calendar calendar = this.calendar;
        calendar.setTimeInMillis(j11);
        k(calendar.get(1), calendar.get(2), calendar.get(5), z11);
    }

    public final void setDayNormalTextColor(int i11) {
        this.dayOfMonthNormalTextColor = i11;
    }

    public final void setMarkedDate(List<? extends com.tplink.libbaseui.base.widget.calendar.a> markDays) {
        j.h(markDays, "markDays");
        if (markDays.isEmpty()) {
            return;
        }
        for (com.tplink.libbaseui.base.widget.calendar.a aVar : markDays) {
            for (OneDayItem data : this.dates) {
                j.g(data, "data");
                j(aVar, data);
            }
        }
        notifyDataSetChanged();
    }

    public final void setOnDateSelectListener(a listener) {
        j.h(listener, "listener");
        this.listener = listener;
    }

    public final void setTimeZone(String zoneId) {
        j.h(zoneId, "zoneId");
        setTimeZone(zoneId, 30);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EventsLogCalendarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    public final void setTimeZone(String zoneId, int i11) {
        j.h(zoneId, "zoneId");
        this.dates.clear();
        this.calendar.setTimeZone(TimeZone.getTimeZone(zoneId));
        this.mDayNum = i11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (long j11 = jCurrentTimeMillis - (((long) i11) * 86400000); j11 <= jCurrentTimeMillis; j11 += 86400000) {
            this.calendar.setTimeInMillis(j11);
            this.dates.add(new OneDayItem(this.calendar.get(7), this.calendar.get(2), this.calendar.get(5), "", false, this.calendar.get(1), false, false, BR.speedTagValue, null));
        }
        ArrayList<OneDayItem> arrayList = this.dates;
        arrayList.get(arrayList.size() - 1).l(true);
        notifyDataSetChanged();
        l(jCurrentTimeMillis, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.tplink.iot.base.BaseAdapter, com.tplink.iot.widget.calendar.EventsLogCalendarView$adapter$1] */
    public EventsLogCalendarView(final Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f62886r = new LinkedHashMap();
        final ArrayList<OneDayItem> arrayList = new ArrayList<>();
        this.dates = arrayList;
        this.calendar = Calendar.getInstance();
        this.dayOfWeeks = new Integer[]{Integer.valueOf(R.string.week_abbreviation_sunday), Integer.valueOf(R.string.week_abbreviation_monday), Integer.valueOf(R.string.week_abbreviation_tuesday), Integer.valueOf(R.string.week_abbreviation_wednesday), Integer.valueOf(R.string.week_abbreviation_thursday), Integer.valueOf(R.string.week_abbreviation_friday), Integer.valueOf(R.string.week_abbreviation_saturday)};
        this.monthOfYears = e00.a.m();
        this.dayOfMonthNormalTextColor = R.color.camera_live_toolbar;
        this.mDayNum = 30;
        this.clickListener = new b();
        ?? r02 = new BaseAdapter<OneDayItem>(arrayList) { // from class: com.tplink.iot.widget.calendar.EventsLogCalendarView$adapter$1
            @Override // com.tplink.iot.base.BaseAdapter
            public int o(int viewType) {
                return R.layout.item_events_log_calendar_one_day;
            }

            @Override // com.tplink.iot.base.BaseAdapter
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public void m(BaseAdapter.VH holder, OneDayItem data, int i12) {
                j.h(holder, "holder");
                j.h(data, "data");
                TextView textView = (TextView) holder.m(R.id.tv_day_of_week, null);
                if (textView != null) {
                    textView.setText(this.f62887e.dayOfWeeks[data.getDayOfWeek() - 1].intValue());
                }
                TextView textView2 = (TextView) holder.m(R.id.tv_month_of_year, null);
                if (textView2 != null) {
                    EventsLogCalendarView eventsLogCalendarView = this.f62887e;
                    Context context2 = context;
                    if (data.getDayOfMonth() == 1) {
                        textView2.setVisibility(0);
                        String str = eventsLogCalendarView.monthOfYears[data.getMonthOfYear()];
                        Locale locale = Locale.getDefault();
                        j.g(locale, "getDefault()");
                        String upperCase = str.toUpperCase(locale);
                        j.g(upperCase, "this as java.lang.String).toUpperCase(locale)");
                        textView2.setText(upperCase);
                        if (data.getSelect()) {
                            textView2.setTextColor(ContextCompat.getColor(context2, R.color.white));
                            textView2.setAlpha(1.0f);
                        } else {
                            textView2.setTextColor(ContextCompat.getColor(context2, R.color.common_iot_dark_black));
                            textView2.setAlpha(0.4f);
                        }
                    } else {
                        textView2.setVisibility(8);
                    }
                }
                TextView textView3 = (TextView) holder.m(R.id.tv_day_of_month, null);
                if (textView3 != null) {
                    Context context3 = context;
                    EventsLogCalendarView eventsLogCalendarView2 = this.f62887e;
                    p pVar = p.f81172a;
                    String str2 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(data.getDayOfMonth())}, 1));
                    j.g(str2, "format(format, *args)");
                    textView3.setText(str2);
                    if (data.getSelect()) {
                        textView3.setTextColor(ContextCompat.getColor(context3, R.color.white));
                    } else if (data.getIsMarked()) {
                        textView3.setTextColor(ContextCompat.getColor(context3, R.color.common_iot_main_blue));
                    } else {
                        textView3.setTextColor(ContextCompat.getColor(context3, eventsLogCalendarView2.dayOfMonthNormalTextColor));
                    }
                }
                TextView textView4 = (TextView) holder.m(R.id.tv_select, null);
                if (textView4 != null) {
                    textView4.setVisibility(data.getSelect() ? 0 : 4);
                }
                TextView textView5 = (TextView) holder.m(R.id.tv_month_of_year_padding, null);
                if (textView5 != null) {
                    if (data.getDayOfMonth() != 1 || data.getSelect()) {
                        textView5.setVisibility(8);
                    } else {
                        textView5.setVisibility(4);
                    }
                }
                holder.p(this.f62887e.clickListener);
            }
        };
        this.adapter = r02;
        r02.s(true);
        r02.r(7);
        RecyclerView recyclerViewH = h();
        this.mRecyclerView = recyclerViewH;
        RecyclerView.LayoutManager layoutManager = recyclerViewH.getLayoutManager();
        j.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        this.mLinearLayoutManager = (LinearLayoutManager) layoutManager;
        addView(recyclerViewH);
    }

    public /* synthetic */ EventsLogCalendarView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
