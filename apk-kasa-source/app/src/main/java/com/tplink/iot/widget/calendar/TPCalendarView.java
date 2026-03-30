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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: TPCalendarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001H\u0018\u0000 S2\u00020\u0001:\u0001#B'\b\u0007\u0012\u0006\u0010M\u001a\u00020L\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N\u0012\b\b\u0002\u0010P\u001a\u00020\u0004¢\u0006\u0004\bQ\u0010RJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J \u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rJ\u0016\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011J\u0016\u0010\u0017\u001a\u00020\n2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014J\u0016\u0010\u0019\u001a\u00020\n2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014J\u000e\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004J\u0016\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dJ&\u0010 \u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dJ\u000e\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0015R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010*\u001a\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010/\u001a\n ,*\u0004\u0018\u00010+0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R8\u00103\u001a&\u0012\f\u0012\n ,*\u0004\u0018\u00010\r0\r ,*\u0012\u0012\u000e\b\u0001\u0012\n ,*\u0004\u0018\u00010\r0\r00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0016\u0010:\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00105R\u0016\u0010<\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0016\u0010?\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010>R\u0016\u0010A\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00105R\u0016\u0010C\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u00105R\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006T"}, d2 = {"Lcom/tplink/iot/widget/calendar/TPCalendarView;", "Landroid/widget/FrameLayout;", "Landroidx/recyclerview/widget/RecyclerView;", "i", "", "year", "month", "day", "j", "color", "Lpf0/j;", "setDayOfWeekTextColor", "setMonthOfYearTextColor", "", "zoneId", AbstractSmartDevice.setTimeZone, "dayNum", "Lhz/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnDateSelectListener", "", "Lcom/tplink/libbaseui/base/widget/calendar/a;", "markDays", "setMarkedDate", "enableDays", "setEnableDate", "setDayNormalTextColor", "", "timeInMillis", "", "smoothScroll", "l", "k", "oneDayInfo", "m", "a", "Lhz/a;", "Ljava/util/ArrayList;", "Lhz/b;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "dates", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "c", "Ljava/util/Calendar;", "calendar", "", "d", "[Ljava/lang/String;", "dayOfWeeks", "e", "I", "dayOfMonthNormalTextColor", "f", "dayOfWeekTextColor", "g", "monthOfYearTextColor", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mLinearLayoutManager", "o", "currentSelectPosition", "p", "mDayNum", "Lcom/tplink/iot/base/BaseAdapter$b;", "q", "Lcom/tplink/iot/base/BaseAdapter$b;", "clickListener", "com/tplink/iot/widget/calendar/TPCalendarView$adapter$1", "r", "Lcom/tplink/iot/widget/calendar/TPCalendarView$adapter$1;", "adapter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "v", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TPCalendarView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private a listener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<OneDayItem> dates;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Calendar calendar;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String[] dayOfWeeks;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int dayOfMonthNormalTextColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int dayOfWeekTextColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int monthOfYearTextColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RecyclerView mRecyclerView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private LinearLayoutManager mLinearLayoutManager;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int currentSelectPosition;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int mDayNum;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final BaseAdapter.b clickListener;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final TPCalendarView$adapter$1 adapter;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f62904s;

    /* JADX INFO: compiled from: TPCalendarView.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/widget/calendar/TPCalendarView$b", "Lcom/tplink/iot/base/BaseAdapter$b;", ExifInterface.GPS_DIRECTION_TRUE, "", "position", "Landroid/view/View;", "v", "Lpf0/j;", "r8", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements BaseAdapter.b {
        b() {
        }

        @Override // com.tplink.iot.base.BaseAdapter.b
        public <T> void r8(int i11, View view) {
            int size = TPCalendarView.this.dates.size();
            int i12 = 0;
            while (i12 < size) {
                ((OneDayItem) TPCalendarView.this.dates.get(i12)).l(i12 == i11);
                i12++;
            }
            notifyDataSetChanged();
            a aVar = TPCalendarView.this.listener;
            if (aVar != null) {
                aVar.Ee(((OneDayItem) TPCalendarView.this.dates.get(i11)).getYear(), ((OneDayItem) TPCalendarView.this.dates.get(i11)).getMonthOfYear(), ((OneDayItem) TPCalendarView.this.dates.get(i11)).getDayOfMonth());
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TPCalendarView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final RecyclerView i() {
        RecyclerView recyclerView = new RecyclerView(getContext());
        recyclerView.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.adapter);
        new LinearSnapHelper().attachToRecyclerView(recyclerView);
        return recyclerView;
    }

    private final int j(int year, int month, int day) {
        int size = this.dates.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.dates.get(i11).getYear() == year && this.dates.get(i11).getMonthOfYear() == month && this.dates.get(i11).getDayOfMonth() == day) {
                return i11;
            }
        }
        return this.dates.size() - 1;
    }

    public final void k(int i11, int i12, int i13, boolean z11) {
        int iJ = j(i11, i12, i13);
        if (iJ == this.currentSelectPosition) {
            return;
        }
        this.currentSelectPosition = iJ;
        int size = this.dates.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                break;
            }
            OneDayItem oneDayItem = this.dates.get(i14);
            if (i14 != iJ) {
                z = false;
            }
            oneDayItem.l(z);
            i14++;
        }
        notifyDataSetChanged();
        int iFindFirstCompletelyVisibleItemPosition = this.mLinearLayoutManager.findFirstCompletelyVisibleItemPosition();
        if (iFindFirstCompletelyVisibleItemPosition <= iJ && iJ <= this.mLinearLayoutManager.findLastCompletelyVisibleItemPosition()) {
            return;
        }
        int i15 = iJ < iFindFirstCompletelyVisibleItemPosition ? iJ - 6 : iJ + 6;
        if (z11) {
            this.mRecyclerView.smoothScrollToPosition(i15 >= 0 ? i15 > 30 ? 30 : i15 : 0);
        } else {
            this.mRecyclerView.scrollToPosition(i15 >= 0 ? i15 > 30 ? 30 : i15 : 0);
        }
    }

    public final void l(long j11, boolean z11) {
        Calendar calendar = this.calendar;
        calendar.setTimeInMillis(j11);
        k(calendar.get(1), calendar.get(2), calendar.get(5), z11);
    }

    public final void m(com.tplink.libbaseui.base.widget.calendar.a oneDayInfo) {
        j.h(oneDayInfo, "oneDayInfo");
        int iJ = j(oneDayInfo.e(), oneDayInfo.d() - 1, oneDayInfo.c());
        if (iJ != this.currentSelectPosition) {
            int size = this.dates.size();
            int i11 = 0;
            while (i11 < size) {
                this.dates.get(i11).l(i11 == iJ);
                i11++;
            }
            notifyDataSetChanged();
            this.mRecyclerView.scrollToPosition(Math.min(this.mLinearLayoutManager.getItemCount() - 1, Math.max(0, (iJ - this.dates.get(iJ).getDayOfWeek()) + 1)));
            this.currentSelectPosition = iJ;
        }
    }

    public final void setDayNormalTextColor(int i11) {
        this.dayOfMonthNormalTextColor = i11;
    }

    public final void setDayOfWeekTextColor(int i11) {
        this.dayOfWeekTextColor = i11;
    }

    public final void setEnableDate(List<? extends com.tplink.libbaseui.base.widget.calendar.a> list) {
        Object next;
        if (list != null) {
            Iterator<T> it = this.dates.iterator();
            while (it.hasNext()) {
                ((OneDayItem) it.next()).j(false);
            }
            if (!(!list.isEmpty())) {
                list = null;
            }
            if (list != null) {
                for (com.tplink.libbaseui.base.widget.calendar.a aVar : list) {
                    Iterator<T> it2 = this.dates.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (((OneDayItem) next).i(aVar)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    OneDayItem oneDayItem = (OneDayItem) next;
                    if (oneDayItem != null) {
                        oneDayItem.j(true);
                    }
                }
            }
        } else {
            Iterator<T> it3 = this.dates.iterator();
            while (it3.hasNext()) {
                ((OneDayItem) it3.next()).j(true);
            }
        }
        notifyDataSetChanged();
    }

    public final void setMarkedDate(List<? extends com.tplink.libbaseui.base.widget.calendar.a> list) {
        Object next;
        Iterator<T> it = this.dates.iterator();
        while (it.hasNext()) {
            ((OneDayItem) it.next()).k(false);
        }
        if (list != null) {
            if (!(!list.isEmpty())) {
                list = null;
            }
            if (list != null) {
                for (com.tplink.libbaseui.base.widget.calendar.a aVar : list) {
                    Iterator<T> it2 = this.dates.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (((OneDayItem) next).i(aVar)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    OneDayItem oneDayItem = (OneDayItem) next;
                    if (oneDayItem != null) {
                        oneDayItem.k(true);
                    }
                }
            }
        }
        notifyDataSetChanged();
    }

    public final void setMonthOfYearTextColor(int i11) {
        this.monthOfYearTextColor = i11;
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
    public TPCalendarView(Context context, AttributeSet attributeSet) {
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
    /* JADX WARN: Type inference failed for: r4v8, types: [com.tplink.iot.base.BaseAdapter, com.tplink.iot.widget.calendar.TPCalendarView$adapter$1] */
    public TPCalendarView(final Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f62904s = new LinkedHashMap();
        final ArrayList<OneDayItem> arrayList = new ArrayList<>();
        this.dates = arrayList;
        this.calendar = Calendar.getInstance();
        String[] stringArray = context.getResources().getStringArray(R.array.weekday_abbr_array);
        j.g(stringArray, "context.resources.getStr…array.weekday_abbr_array)");
        this.dayOfWeeks = stringArray;
        this.dayOfMonthNormalTextColor = R.color.camera_live_toolbar;
        this.dayOfWeekTextColor = R.color.common_gray_black_color_transparent_40;
        this.monthOfYearTextColor = R.color.common_gray_black_color_transparent_40;
        this.mDayNum = 30;
        this.clickListener = new b();
        ?? r42 = new BaseAdapter<OneDayItem>(arrayList) { // from class: com.tplink.iot.widget.calendar.TPCalendarView$adapter$1
            @Override // com.tplink.iot.base.BaseAdapter
            public int o(int viewType) {
                return R.layout.item_calendar_one_day;
            }

            @Override // com.tplink.iot.base.BaseAdapter
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public void m(BaseAdapter.VH holder, OneDayItem data, int i12) {
                j.h(holder, "holder");
                j.h(data, "data");
                TextView textView = (TextView) holder.m(R.id.tv_day_of_week, null);
                boolean z11 = true;
                if (textView != null) {
                    TPCalendarView tPCalendarView = this.f62905e;
                    Context context2 = context;
                    textView.setText(tPCalendarView.dayOfWeeks[data.getDayOfWeek() - 1]);
                    textView.setTextColor(ContextCompat.getColor(context2, tPCalendarView.dayOfWeekTextColor));
                }
                TextView textView2 = (TextView) holder.m(R.id.tv_month_of_year, null);
                if (textView2 != null) {
                    Context context3 = context;
                    TPCalendarView tPCalendarView2 = this.f62905e;
                    if (!data.getSelect() && data.getDayOfMonth() == 1) {
                        textView2.setVisibility(0);
                        String strL = e00.a.l(data.getMonthOfYear());
                        Locale locale = Locale.getDefault();
                        j.g(locale, "getDefault()");
                        String upperCase = strL.toUpperCase(locale);
                        j.g(upperCase, "this as java.lang.String).toUpperCase(locale)");
                        textView2.setText(upperCase);
                    } else {
                        textView2.setVisibility(4);
                    }
                    textView2.setTextColor(ContextCompat.getColor(context3, tPCalendarView2.monthOfYearTextColor));
                }
                TextView textView3 = (TextView) holder.m(R.id.tv_day_of_month, null);
                if (textView3 != null) {
                    Context context4 = context;
                    TPCalendarView tPCalendarView3 = this.f62905e;
                    p pVar = p.f81172a;
                    String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(data.getDayOfMonth())}, 1));
                    j.g(str, "format(format, *args)");
                    textView3.setText(str);
                    if (data.getSelect()) {
                        textView3.setTextColor(ContextCompat.getColor(context4, R.color.white));
                    } else if (data.getIsMarked()) {
                        textView3.setTextColor(ContextCompat.getColor(context4, R.color.common_iot_main_blue));
                    } else if (data.getEnable()) {
                        textView3.setTextColor(ContextCompat.getColor(context4, tPCalendarView3.dayOfMonthNormalTextColor));
                    } else {
                        textView3.setTextColor(ContextCompat.getColor(context4, R.color.common_gray_black_color_transparent_40));
                    }
                }
                TextView textView4 = (TextView) holder.m(R.id.tv_label, null);
                if (textView4 != null) {
                    textView4.setText(data.getLabel());
                    String label = data.getLabel();
                    if (label != null && label.length() != 0) {
                        z11 = false;
                    }
                    textView4.setVisibility(z11 ? 4 : 0);
                }
                View viewM = holder.m(R.id.tv_select, null);
                if (viewM != null) {
                    viewM.setVisibility(data.getSelect() ? 0 : 8);
                }
                holder.p(this.f62905e.clickListener);
            }
        };
        this.adapter = r42;
        r42.s(true);
        r42.r(7);
        RecyclerView recyclerViewI = i();
        this.mRecyclerView = recyclerViewI;
        RecyclerView.LayoutManager layoutManager = recyclerViewI.getLayoutManager();
        j.f(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        this.mLinearLayoutManager = (LinearLayoutManager) layoutManager;
        addView(recyclerViewI);
    }

    public /* synthetic */ TPCalendarView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
