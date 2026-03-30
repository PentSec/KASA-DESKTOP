package com.tplink.iot.widget.trv;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WeekDaySelectView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0011B'\b\u0007\u0012\u0006\u0010+\u001a\u00020*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\b\b\u0002\u0010.\u001a\u00020\u0005¢\u0006\u0004\b/\u00100J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0005H\u0002J\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eR\u0016\u0010\u0013\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0018\u0010!\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u0017R\u001e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0017¨\u00061"}, d2 = {"Lcom/tplink/iot/widget/trv/WeekDaySelectView;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "b", "c", "", FirebaseAnalytics.Param.INDEX, "e", "selectedIndex", "g", "f", "Lcom/tplink/iot/widget/trv/WeekDaySelectView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnWeekdaySelectListener", "", RtspHeaders.Values.MODE, AbstractSmartPlug.setMode, "a", "Ljava/lang/String;", "mMode", "I", "mCurrentIndex", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mSundayTv", "d", "mMondayTv", "mTuesdayTv", "mWednesdayTv", "mThursdayTv", "i", "mFridayTv", "k", "mSaturdayTv", "", "o", "Ljava/util/List;", "mDayList", "p", "mWorkdayList", "q", "mWeekDayTv", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WeekDaySelectView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mMode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mCurrentIndex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TextView mSundayTv;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private TextView mMondayTv;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TextView mTuesdayTv;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private TextView mWednesdayTv;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private TextView mThursdayTv;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TextView mFridayTv;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TextView mSaturdayTv;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private List<TextView> mDayList;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private List<TextView> mWorkdayList;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private TextView mWeekDayTv;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f63847r;

    /* JADX INFO: compiled from: WeekDaySelectView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/tplink/iot/widget/trv/WeekDaySelectView$a;", "", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WeekDaySelectView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void b() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_week_day_select, (ViewGroup) this, true);
        this.mSundayTv = (TextView) findViewById(R.id.sunday_tv);
        this.mMondayTv = (TextView) findViewById(R.id.monday_tv);
        this.mTuesdayTv = (TextView) findViewById(R.id.tuesday_tv);
        this.mWednesdayTv = (TextView) findViewById(R.id.wednesday_tv);
        this.mThursdayTv = (TextView) findViewById(R.id.thursday_tv);
        this.mFridayTv = (TextView) findViewById(R.id.friday_tv);
        this.mSaturdayTv = (TextView) findViewById(R.id.saturday_tv);
        this.mWeekDayTv = (TextView) findViewById(R.id.week_day_tv);
    }

    private final void c() {
        final int i11 = 0;
        for (Object obj : this.mDayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            TextView textView = (TextView) obj;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.trv.d0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WeekDaySelectView.d(this.f63858a, i11, view);
                    }
                });
            }
            i11 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(WeekDaySelectView this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.e(i11);
    }

    private final void e(int i11) {
        String str = this.mMode;
        if (kotlin.jvm.internal.j.c(str, SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN)) {
            g(i11);
        } else if (kotlin.jvm.internal.j.c(str, SmartControlScheduleInfo.MODE_SINGLE_DAY)) {
            f(i11);
        }
    }

    private final void f(int i11) {
        TextView textView = this.mWeekDayTv;
        if (textView != null) {
            textView.setBackground(null);
        }
        int i12 = 0;
        for (Object obj : this.mDayList) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                kotlin.collections.r.r();
            }
            TextView textView2 = (TextView) obj;
            kotlin.jvm.internal.j.f(textView2, "null cannot be cast to non-null type android.widget.TextView");
            if (i12 == i11) {
                textView2.setTextColor(ContextCompat.getColor(getContext(), R.color.white));
                textView2.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_oval_00ccb4));
            } else {
                textView2.setTextColor(ContextCompat.getColor(getContext(), R.color.color_00CCB4));
                textView2.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_oval_stroke_00ccb4_1dp));
            }
            i12 = i13;
        }
        this.mCurrentIndex = i11;
    }

    private final void g(int i11) {
        int i12 = 0;
        for (Object obj : this.mDayList) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                kotlin.collections.r.r();
            }
            TextView textView = (TextView) obj;
            if (i12 == i11) {
                if (i12 == 1) {
                    if (textView != null) {
                        textView.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_00ccb4_17_5dp));
                    }
                    for (TextView textView2 : this.mWorkdayList) {
                        if (textView2 != null) {
                            textView2.setBackground(null);
                        }
                        if (textView2 != null) {
                            textView2.setTextColor(ContextCompat.getColor(getContext(), R.color.white));
                        }
                    }
                } else {
                    if (textView != null) {
                        textView.setTextColor(ContextCompat.getColor(getContext(), R.color.white));
                    }
                    if (textView != null) {
                        textView.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_oval_00ccb4));
                    }
                }
            } else if (i12 == 1) {
                if (textView != null) {
                    textView.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_transparent_17_5dp_stroke_00ccb4_1dp));
                }
                for (TextView textView3 : this.mWorkdayList) {
                    if (textView3 != null) {
                        textView3.setBackground(null);
                    }
                    if (textView3 != null) {
                        textView3.setTextColor(ContextCompat.getColor(getContext(), R.color.color_00CCB4));
                    }
                }
            } else {
                if (textView != null) {
                    textView.setTextColor(ContextCompat.getColor(getContext(), R.color.color_00CCB4));
                }
                if (textView != null) {
                    textView.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_oval_stroke_00ccb4_1dp));
                }
            }
            i12 = i13;
        }
        this.mCurrentIndex = i11;
    }

    public final void setMode(String mode) {
        kotlin.jvm.internal.j.h(mode, "mode");
        this.mMode = mode;
        this.mCurrentIndex = 0;
        if (kotlin.jvm.internal.j.c(mode, SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN)) {
            this.mDayList = kotlin.collections.r.n(this.mSundayTv, this.mWeekDayTv, this.mSaturdayTv);
            List<TextView> listN = kotlin.collections.r.n(this.mMondayTv, this.mTuesdayTv, this.mWednesdayTv, this.mThursdayTv, this.mFridayTv);
            this.mWorkdayList = listN;
            for (TextView textView : listN) {
                if (textView != null) {
                    textView.setOnClickListener(null);
                }
                if (textView != null) {
                    textView.setClickable(false);
                }
            }
        } else {
            this.mDayList = kotlin.collections.r.n(this.mSundayTv, this.mMondayTv, this.mTuesdayTv, this.mWednesdayTv, this.mThursdayTv, this.mFridayTv, this.mSaturdayTv);
            for (TextView textView2 : this.mWorkdayList) {
                if (textView2 != null) {
                    textView2.setClickable(true);
                }
            }
        }
        e(this.mCurrentIndex);
        c();
    }

    public final void setOnWeekdaySelectListener(a listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WeekDaySelectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekDaySelectView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63847r = new LinkedHashMap();
        this.mMode = SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN;
        this.mDayList = new ArrayList();
        this.mWorkdayList = new ArrayList();
        b();
    }

    public /* synthetic */ WeekDaySelectView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
