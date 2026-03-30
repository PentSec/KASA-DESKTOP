package com.tplink.iot.kasadevices.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.tplink.iot.cloud.bean.thing.common.ThingEnergyUsage;
import com.tplink.iot.cloud.bean.thing.common.ThingUsage;
import com.tplink.iot.cloud.bean.thing.common.ThingUsageDetail;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyUsageResult;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RuntimeUsageView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 :2\u00020\u0001:\u0001\u0013B'\b\u0007\u0012\u0006\u00104\u001a\u000203\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\b\b\u0002\u00107\u001a\u00020\f¢\u0006\u0004\b8\u00109J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\u000e\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fJ\u0018\u0010\u0011\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\fR\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\u0016\u0010\"\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0016\u0010$\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0016\u0010&\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0016\u0010(\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0016\u0010*\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010\u001fR\u0016\u0010,\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010\u001fR\u0016\u0010.\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010\u001fR\u0016\u00100\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010\u001fR\u0016\u00102\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010\u001f¨\u0006;"}, d2 = {"Lcom/tplink/iot/kasadevices/common/view/RuntimeUsageView;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "e", "f", "", "val", "", "c", "d", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyUsageResult;", "data", "", "past7dRuntime", "h", "Lcom/tplink/iot/cloud/bean/thing/common/ThingUsage;", "currentEnergyPower", "g", "Landroid/view/View;", "a", "Landroid/view/View;", "mEnergyPage", "b", "mRuntimePage", "Lcom/google/android/material/tabs/TabLayout;", "Lcom/google/android/material/tabs/TabLayout;", "mTabLayout", "Landroidx/viewpager/widget/ViewPager;", "Landroidx/viewpager/widget/ViewPager;", "mViewPager", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mTodayRuntimeTv", "mPast7TotalRuntimeTv", "mMonthTotalRuntimeTv", "i", "mPast7DailyRuntimeTv", "k", "mMonthDailyRuntimeTv", "o", "mTodayEnergyTv", "p", "mPast7TotalEnergyTv", "q", "mMonthTotalEnergyTv", "r", "mCurrentEnergyTv", "s", "mPast7DailyEnergyTv", "v", "mMonthDailyEnergyTv", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "x", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RuntimeUsageView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private View mEnergyPage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private View mRuntimePage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TabLayout mTabLayout;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ViewPager mViewPager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TextView mTodayRuntimeTv;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private TextView mPast7TotalRuntimeTv;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private TextView mMonthTotalRuntimeTv;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TextView mPast7DailyRuntimeTv;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TextView mMonthDailyRuntimeTv;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private TextView mTodayEnergyTv;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private TextView mPast7TotalEnergyTv;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private TextView mMonthTotalEnergyTv;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private TextView mCurrentEnergyTv;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private TextView mPast7DailyEnergyTv;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private TextView mMonthDailyEnergyTv;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f42366w;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RuntimeUsageView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final String c(double val) {
        DecimalFormat decimalFormat = val >= 100.0d ? new DecimalFormat("000") : val >= 10.0d ? new DecimalFormat(IdManager.DEFAULT_VERSION_NAME) : new DecimalFormat("0.00");
        decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
        String str = decimalFormat.format(val);
        kotlin.jvm.internal.j.g(str, "nf.format(`val`)");
        return str;
    }

    private final double d(double val) {
        BigDecimal bigDecimal = new BigDecimal(val);
        return val >= 100.0d ? bigDecimal.setScale(0, 4).doubleValue() : val >= 10.0d ? bigDecimal.setScale(1, 4).doubleValue() : bigDecimal.setScale(2, 4).doubleValue();
    }

    private final void e() {
        View view = this.mRuntimePage;
        kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        View viewFindViewById = viewGroup.findViewById(R.id.today_total_runtime);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.today_total_runtime)");
        this.mTodayRuntimeTv = (TextView) viewFindViewById;
        View viewFindViewById2 = viewGroup.findViewById(R.id.past_7_total_runtime_tv);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.past_7_total_runtime_tv)");
        this.mPast7TotalRuntimeTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewGroup.findViewById(R.id.past_30_total_runtime_tv);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.past_30_total_runtime_tv)");
        this.mMonthTotalRuntimeTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewGroup.findViewById(R.id.past_7_daily_tv);
        kotlin.jvm.internal.j.g(viewFindViewById4, "findViewById(R.id.past_7_daily_tv)");
        this.mPast7DailyRuntimeTv = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewGroup.findViewById(R.id.past_30_daily_tv);
        kotlin.jvm.internal.j.g(viewFindViewById5, "findViewById(R.id.past_30_daily_tv)");
        this.mMonthDailyRuntimeTv = (TextView) viewFindViewById5;
        View view2 = this.mEnergyPage;
        kotlin.jvm.internal.j.f(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) view2;
        View viewFindViewById6 = viewGroup2.findViewById(R.id.today_total_energy);
        kotlin.jvm.internal.j.g(viewFindViewById6, "findViewById(R.id.today_total_energy)");
        this.mTodayEnergyTv = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewGroup2.findViewById(R.id.past_7_total_energy_tv);
        kotlin.jvm.internal.j.g(viewFindViewById7, "findViewById(R.id.past_7_total_energy_tv)");
        this.mPast7TotalEnergyTv = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewGroup2.findViewById(R.id.past_30_total_energy_tv);
        kotlin.jvm.internal.j.g(viewFindViewById8, "findViewById(R.id.past_30_total_energy_tv)");
        this.mMonthTotalEnergyTv = (TextView) viewFindViewById8;
        View viewFindViewById9 = viewGroup2.findViewById(R.id.current_energy);
        kotlin.jvm.internal.j.g(viewFindViewById9, "findViewById(R.id.current_energy)");
        this.mCurrentEnergyTv = (TextView) viewFindViewById9;
        View viewFindViewById10 = viewGroup2.findViewById(R.id.past_7_daily_energy_tv);
        kotlin.jvm.internal.j.g(viewFindViewById10, "findViewById(R.id.past_7_daily_energy_tv)");
        this.mPast7DailyEnergyTv = (TextView) viewFindViewById10;
        View viewFindViewById11 = viewGroup2.findViewById(R.id.past_30_daily_energy_tv);
        kotlin.jvm.internal.j.g(viewFindViewById11, "findViewById(R.id.past_30_daily_energy_tv)");
        this.mMonthDailyEnergyTv = (TextView) viewFindViewById11;
    }

    private final void f() {
        this.mViewPager.setAdapter(new PagerAdapter() { // from class: com.tplink.iot.kasadevices.common.view.RuntimeUsageView$initViewPager$pagerAdapter$1
            @Override // androidx.viewpager.widget.PagerAdapter
            public void destroyItem(ViewGroup container, int i11, Object object) {
                kotlin.jvm.internal.j.h(container, "container");
                kotlin.jvm.internal.j.h(object, "object");
                container.removeView((View) object);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public int getCount() {
                return 2;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public CharSequence getPageTitle(int position) {
                Context context;
                int i11;
                if (position == 0) {
                    context = this.f42367a.getContext();
                    i11 = R.string.plug_runtime;
                } else {
                    context = this.f42367a.getContext();
                    i11 = R.string.usage;
                }
                return context.getString(i11);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public Object instantiateItem(ViewGroup container, int position) {
                kotlin.jvm.internal.j.h(container, "container");
                View view = position == 0 ? this.f42367a.mRuntimePage : this.f42367a.mEnergyPage;
                container.addView(view);
                return view;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public boolean isViewFromObject(View view, Object object) {
                kotlin.jvm.internal.j.h(view, "view");
                kotlin.jvm.internal.j.h(object, "object");
                return kotlin.jvm.internal.j.c(view, object);
            }
        });
        this.mTabLayout.setupWithViewPager(this.mViewPager);
    }

    public final void g(ThingUsage thingUsage, int i11) {
        TextView textView = null;
        if (thingUsage != null) {
            ThingUsageDetail timeUsage = thingUsage.getTimeUsage();
            if (timeUsage != null) {
                kotlin.jvm.internal.j.g(timeUsage, "timeUsage");
                TextView textView2 = this.mTodayRuntimeTv;
                if (textView2 == null) {
                    kotlin.jvm.internal.j.y("mTodayRuntimeTv");
                    textView2 = null;
                }
                double d11 = 60;
                textView2.setText(c(((double) timeUsage.getToday()) / d11));
                TextView textView3 = this.mPast7TotalRuntimeTv;
                if (textView3 == null) {
                    kotlin.jvm.internal.j.y("mPast7TotalRuntimeTv");
                    textView3 = null;
                }
                textView3.setText(c(((double) timeUsage.getPast7()) / d11));
                TextView textView4 = this.mPast7DailyRuntimeTv;
                if (textView4 == null) {
                    kotlin.jvm.internal.j.y("mPast7DailyRuntimeTv");
                    textView4 = null;
                }
                textView4.setText(c(d(((double) timeUsage.getPast7()) / d11) / ((double) 7)));
                TextView textView5 = this.mMonthTotalRuntimeTv;
                if (textView5 == null) {
                    kotlin.jvm.internal.j.y("mMonthTotalRuntimeTv");
                    textView5 = null;
                }
                textView5.setText(c(((double) timeUsage.getPast30()) / d11));
                TextView textView6 = this.mMonthDailyRuntimeTv;
                if (textView6 == null) {
                    kotlin.jvm.internal.j.y("mMonthDailyRuntimeTv");
                    textView6 = null;
                }
                textView6.setText(c(d(((double) timeUsage.getPast30()) / d11) / ((double) 30)));
            }
            ThingEnergyUsage energyUsage = thingUsage.getEnergyUsage();
            if (energyUsage != null) {
                kotlin.jvm.internal.j.g(energyUsage, "energyUsage");
                TextView textView7 = this.mCurrentEnergyTv;
                if (textView7 == null) {
                    kotlin.jvm.internal.j.y("mCurrentEnergyTv");
                    textView7 = null;
                }
                textView7.setText(c(((double) energyUsage.getCurrentPower()) / ((double) 1000)));
            }
            ThingUsageDetail powerUsage = thingUsage.getPowerUsage();
            if (powerUsage != null) {
                kotlin.jvm.internal.j.g(powerUsage, "powerUsage");
                TextView textView8 = this.mTodayEnergyTv;
                if (textView8 == null) {
                    kotlin.jvm.internal.j.y("mTodayEnergyTv");
                    textView8 = null;
                }
                double d12 = 1000;
                textView8.setText(c(((double) powerUsage.getToday()) / d12));
                TextView textView9 = this.mPast7TotalEnergyTv;
                if (textView9 == null) {
                    kotlin.jvm.internal.j.y("mPast7TotalEnergyTv");
                    textView9 = null;
                }
                textView9.setText(c(((double) powerUsage.getPast7()) / d12));
                TextView textView10 = this.mPast7DailyEnergyTv;
                if (textView10 == null) {
                    kotlin.jvm.internal.j.y("mPast7DailyEnergyTv");
                    textView10 = null;
                }
                textView10.setText(c(d(((double) powerUsage.getPast7()) / d12) / ((double) 7)));
                TextView textView11 = this.mMonthTotalEnergyTv;
                if (textView11 == null) {
                    kotlin.jvm.internal.j.y("mMonthTotalEnergyTv");
                    textView11 = null;
                }
                textView11.setText(c(((double) powerUsage.getPast30()) / d12));
                TextView textView12 = this.mMonthDailyEnergyTv;
                if (textView12 == null) {
                    kotlin.jvm.internal.j.y("mMonthDailyEnergyTv");
                    textView12 = null;
                }
                textView12.setText(c(d(((double) powerUsage.getPast30()) / d12) / ((double) 30)));
            }
        }
        TextView textView13 = this.mCurrentEnergyTv;
        if (textView13 == null) {
            kotlin.jvm.internal.j.y("mCurrentEnergyTv");
        } else {
            textView = textView13;
        }
        textView.setText(c(((double) i11) / ((double) 1000)));
    }

    public final void h(EnergyUsageResult energyUsageResult, int i11) {
        if (energyUsageResult != null) {
            TextView textView = this.mTodayRuntimeTv;
            TextView textView2 = null;
            if (textView == null) {
                kotlin.jvm.internal.j.y("mTodayRuntimeTv");
                textView = null;
            }
            double d11 = 60;
            textView.setText(c(((double) energyUsageResult.getTodayRuntime()) / d11));
            TextView textView3 = this.mPast7TotalRuntimeTv;
            if (textView3 == null) {
                kotlin.jvm.internal.j.y("mPast7TotalRuntimeTv");
                textView3 = null;
            }
            double d12 = ((double) i11) / d11;
            textView3.setText(c(d12));
            TextView textView4 = this.mPast7DailyRuntimeTv;
            if (textView4 == null) {
                kotlin.jvm.internal.j.y("mPast7DailyRuntimeTv");
                textView4 = null;
            }
            double d13 = 7;
            textView4.setText(c(d(d12) / d13));
            TextView textView5 = this.mMonthTotalRuntimeTv;
            if (textView5 == null) {
                kotlin.jvm.internal.j.y("mMonthTotalRuntimeTv");
                textView5 = null;
            }
            textView5.setText(c(((double) energyUsageResult.getMonthRuntime()) / d11));
            TextView textView6 = this.mMonthDailyRuntimeTv;
            if (textView6 == null) {
                kotlin.jvm.internal.j.y("mMonthDailyRuntimeTv");
                textView6 = null;
            }
            double d14 = d(((double) energyUsageResult.getMonthRuntime()) / d11);
            double d15 = 30;
            textView6.setText(c(d14 / d15));
            TextView textView7 = this.mCurrentEnergyTv;
            if (textView7 == null) {
                kotlin.jvm.internal.j.y("mCurrentEnergyTv");
                textView7 = null;
            }
            double d16 = 1000;
            textView7.setText(c(((double) energyUsageResult.getCurrentPower()) / d16));
            TextView textView8 = this.mTodayEnergyTv;
            if (textView8 == null) {
                kotlin.jvm.internal.j.y("mTodayEnergyTv");
                textView8 = null;
            }
            textView8.setText(c(((double) energyUsageResult.getTodayEnergy()) / d16));
            TextView textView9 = this.mPast7TotalEnergyTv;
            if (textView9 == null) {
                kotlin.jvm.internal.j.y("mPast7TotalEnergyTv");
                textView9 = null;
            }
            textView9.setText(c(((double) yr.f.a(energyUsageResult.getPast30d())) / d16));
            TextView textView10 = this.mPast7DailyEnergyTv;
            if (textView10 == null) {
                kotlin.jvm.internal.j.y("mPast7DailyEnergyTv");
                textView10 = null;
            }
            textView10.setText(c(d(((double) yr.f.a(energyUsageResult.getPast30d())) / d16) / d13));
            TextView textView11 = this.mMonthTotalEnergyTv;
            if (textView11 == null) {
                kotlin.jvm.internal.j.y("mMonthTotalEnergyTv");
                textView11 = null;
            }
            textView11.setText(c(((double) energyUsageResult.getMonthEnergy()) / d16));
            TextView textView12 = this.mMonthDailyEnergyTv;
            if (textView12 == null) {
                kotlin.jvm.internal.j.y("mMonthDailyEnergyTv");
            } else {
                textView2 = textView12;
            }
            textView2.setText(c(d(((double) energyUsageResult.getMonthEnergy()) / d16) / d15));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RuntimeUsageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RuntimeUsageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f42366w = new LinkedHashMap();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        layoutInflaterFrom.inflate(R.layout.view_runtime_energy_kasa_style, (ViewGroup) this, true);
        View viewInflate = layoutInflaterFrom.inflate(R.layout.layout_view_energy, (ViewGroup) this, false);
        kotlin.jvm.internal.j.g(viewInflate, "inflater.inflate(R.layou…view_energy, this, false)");
        this.mEnergyPage = viewInflate;
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.layout_view_runtime, (ViewGroup) this, false);
        kotlin.jvm.internal.j.g(viewInflate2, "inflater.inflate(R.layou…iew_runtime, this, false)");
        this.mRuntimePage = viewInflate2;
        View viewFindViewById = findViewById(R.id.pem_tab_layout);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.pem_tab_layout)");
        this.mTabLayout = (TabLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.pem_viewpager);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.pem_viewpager)");
        this.mViewPager = (ViewPager) viewFindViewById2;
        e();
        f();
    }

    public /* synthetic */ RuntimeUsageView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
