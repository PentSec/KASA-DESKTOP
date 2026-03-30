package com.tplink.libbaseui.base.widget.plug;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyUsageResult;
import eg0.g;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.d0;
import kotlin.jvm.internal.p;
import pf0.j;
import rz.f;
import rz.i;
import rz.k;
import yf0.l;

/* JADX INFO: compiled from: EnergyMonitoringView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010B\u001a\u00020A\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C\u0012\b\b\u0002\u0010E\u001a\u00020\f¢\u0006\u0004\bF\u0010GJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u001a\u0010\u0014\u001a\u00020\u00032\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u0013J\u0010\u0010\u0017\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015R\u0016\u0010\u001a\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0019R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0004\u0010'R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0016\u0010,\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010'R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010'R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010'R\u0014\u00103\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00105\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u00107\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00102R$\u00109\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010?\u001a\u00020\b*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010>R\u0018\u0010@\u001a\u00020\b*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010>R\u0018\u0010\u000f\u001a\u00020\b*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010>¨\u0006H"}, d2 = {"Lcom/tplink/libbaseui/base/widget/plug/EnergyMonitoringView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "f", "g", "Landroid/widget/TextView;", "view", "", "value", "unit", "i", "", "inPower", "", "h", "Landroid/view/View;", "v", "onClick", "Lkotlin/Function1;", "setOnItemClickListener", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyUsageResult;", "data", "j", "a", "Landroid/view/View;", "mEnergyPage", "b", "mRuntimePage", "Lcom/google/android/material/tabs/TabLayout;", "c", "Lcom/google/android/material/tabs/TabLayout;", "mTabLayout", "Landroidx/viewpager/widget/ViewPager;", "d", "Landroidx/viewpager/widget/ViewPager;", "mViewPager", "e", "past7Layout", "Landroid/widget/TextView;", "mTodayPowerTv", "mMonthPowerTv", "mCurrentPowerTv", "k", "mTodayRuntimeTv", "o", "mPast7RuntimeTv", "p", "mMonthRuntimeTv", "q", "Ljava/lang/String;", "unitKWH", "r", "unitW", "s", "unitH", "Lyf0/l;", "mOnItemClickListener", "", "w", "Z", "mIsSupportPast7Runtime", "(I)Ljava/lang/String;", "kWh", ExifInterface.LONGITUDE_WEST, "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyMonitoringView extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private View mEnergyPage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private View mRuntimePage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TabLayout mTabLayout;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ViewPager mViewPager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private View past7Layout;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private TextView mTodayPowerTv;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private TextView mMonthPowerTv;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TextView mCurrentPowerTv;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TextView mTodayRuntimeTv;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private TextView mPast7RuntimeTv;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private TextView mMonthRuntimeTv;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final String unitKWH;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final String unitW;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final String unitH;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private l<? super Integer, j> mOnItemClickListener;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean mIsSupportPast7Runtime;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f65228x;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnergyMonitoringView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final String c(int i11) {
        p pVar = p.f81172a;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(i11 / 60.0f)}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        return str;
    }

    private final String d(int i11) {
        float f11 = i11 / 1000.0f;
        if (f11 < 0.1f) {
            return "<0.1";
        }
        p pVar = p.f81172a;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f11)}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        return str;
    }

    private final String e(int i11) {
        p pVar = p.f81172a;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(h(i11))}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        return str;
    }

    private final void f() {
        View view = this.mEnergyPage;
        kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        View viewFindViewById = viewGroup.findViewById(f.pem_electricity_today);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.pem_electricity_today)");
        this.mTodayPowerTv = (TextView) viewFindViewById;
        View viewFindViewById2 = viewGroup.findViewById(f.pem_electricity_month);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.pem_electricity_month)");
        this.mMonthPowerTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewGroup.findViewById(f.pem_electricity_current);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.pem_electricity_current)");
        this.mCurrentPowerTv = (TextView) viewFindViewById3;
        LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(f.pem_ll_energy);
        Iterator<Integer> it = g.i(0, linearLayout.getChildCount()).iterator();
        while (it.hasNext()) {
            linearLayout.getChildAt(((d0) it).nextInt()).setOnClickListener(this);
        }
        View view2 = this.mRuntimePage;
        kotlin.jvm.internal.j.f(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) view2;
        View viewFindViewById4 = viewGroup2.findViewById(f.pem_runtime_today);
        kotlin.jvm.internal.j.g(viewFindViewById4, "findViewById(R.id.pem_runtime_today)");
        this.mTodayRuntimeTv = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewGroup2.findViewById(f.pem_runtime_past7);
        kotlin.jvm.internal.j.g(viewFindViewById5, "findViewById(R.id.pem_runtime_past7)");
        this.mPast7RuntimeTv = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewGroup2.findViewById(f.pem_runtime_month);
        kotlin.jvm.internal.j.g(viewFindViewById6, "findViewById(R.id.pem_runtime_month)");
        this.mMonthRuntimeTv = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewGroup2.findViewById(f.fl_past7_runtime);
        this.past7Layout = viewFindViewById7;
        if (this.mIsSupportPast7Runtime) {
            if (viewFindViewById7 == null) {
                return;
            }
            viewFindViewById7.setVisibility(0);
        } else {
            if (viewFindViewById7 == null) {
                return;
            }
            viewFindViewById7.setVisibility(8);
        }
    }

    private final void g() {
        this.mViewPager.setAdapter(new PagerAdapter() { // from class: com.tplink.libbaseui.base.widget.plug.EnergyMonitoringView$initViewPager$pagerAdapter$1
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
                    context = this.f65229a.getContext();
                    i11 = i.usage;
                } else {
                    context = this.f65229a.getContext();
                    i11 = i.plug_runtime;
                }
                return context.getString(i11);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public Object instantiateItem(ViewGroup container, int position) {
                kotlin.jvm.internal.j.h(container, "container");
                View view = position == 0 ? this.f65229a.mEnergyPage : this.f65229a.mRuntimePage;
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

    private final float h(int inPower) {
        float f11 = inPower / 1000.0f;
        if (f11 < 0.1f) {
            return 0.0f;
        }
        return f11;
    }

    private final void i(TextView textView, String str, String str2) {
        SpannableString spannableString = new SpannableString(str + ' ' + str2);
        RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(1.6f);
        StyleSpan styleSpan = new StyleSpan(1);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(-13421773);
        spannableString.setSpan(relativeSizeSpan, 0, str.length(), 33);
        spannableString.setSpan(styleSpan, 0, str.length(), 33);
        spannableString.setSpan(foregroundColorSpan, 0, str.length(), 33);
        textView.setText(spannableString);
    }

    public final void j(EnergyUsageResult energyUsageResult) {
        String strC;
        if (energyUsageResult != null) {
            TextView textView = this.mTodayPowerTv;
            TextView textView2 = null;
            if (textView == null) {
                kotlin.jvm.internal.j.y("mTodayPowerTv");
                textView = null;
            }
            i(textView, d(energyUsageResult.getTodayEnergy()), this.unitKWH);
            TextView textView3 = this.mMonthPowerTv;
            if (textView3 == null) {
                kotlin.jvm.internal.j.y("mMonthPowerTv");
                textView3 = null;
            }
            i(textView3, d(energyUsageResult.getMonthEnergy()), this.unitKWH);
            TextView textView4 = this.mCurrentPowerTv;
            if (textView4 == null) {
                kotlin.jvm.internal.j.y("mCurrentPowerTv");
                textView4 = null;
            }
            i(textView4, e(energyUsageResult.getCurrentPower()), this.unitW);
            TextView textView5 = this.mTodayRuntimeTv;
            if (textView5 == null) {
                kotlin.jvm.internal.j.y("mTodayRuntimeTv");
                textView5 = null;
            }
            i(textView5, c(energyUsageResult.getTodayRuntime()), this.unitH);
            if (this.mIsSupportPast7Runtime) {
                TextView textView6 = this.mPast7RuntimeTv;
                if (textView6 == null) {
                    kotlin.jvm.internal.j.y("mPast7RuntimeTv");
                    textView6 = null;
                }
                Integer past7Runtime = energyUsageResult.getPast7Runtime();
                if (past7Runtime == null || (strC = c(past7Runtime.intValue())) == null) {
                    strC = "";
                }
                i(textView6, strC, this.unitH);
            }
            TextView textView7 = this.mMonthRuntimeTv;
            if (textView7 == null) {
                kotlin.jvm.internal.j.y("mMonthRuntimeTv");
            } else {
                textView2 = textView7;
            }
            i(textView2, c(energyUsageResult.getMonthRuntime()), this.unitH);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        kotlin.jvm.internal.j.h(v11, "v");
        l<? super Integer, j> lVar = this.mOnItemClickListener;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(v11.getId()));
        }
    }

    public final void setOnItemClickListener(l<? super Integer, j> onClick) {
        kotlin.jvm.internal.j.h(onClick, "onClick");
        this.mOnItemClickListener = onClick;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnergyMonitoringView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    public /* synthetic */ EnergyMonitoringView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnergyMonitoringView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f65228x = new LinkedHashMap();
        String string = context.getString(i.power_unit);
        kotlin.jvm.internal.j.g(string, "context.getString(R.string.power_unit)");
        this.unitKWH = string;
        String string2 = context.getString(i.power_unit_W);
        kotlin.jvm.internal.j.g(string2, "context.getString(R.string.power_unit_W)");
        this.unitW = string2;
        String string3 = context.getString(i.time_h);
        kotlin.jvm.internal.j.g(string3, "context.getString(R.string.time_h)");
        this.unitH = string3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.EnergyMonitoringView, i11, 0);
        kotlin.jvm.internal.j.g(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ingView, defStyleAttr, 0)");
        this.mIsSupportPast7Runtime = typedArrayObtainStyledAttributes.getBoolean(k.EnergyMonitoringView_isSupportPast7Runtime, false);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        layoutInflaterFrom.inflate(rz.g.view_energy_monitoring, (ViewGroup) this, true);
        int i12 = rz.g.view_energy_monitor_pager_layout;
        View viewInflate = layoutInflaterFrom.inflate(i12, (ViewGroup) this, false);
        viewInflate.findViewById(f.pem_ll_runtime).setVisibility(8);
        kotlin.jvm.internal.j.g(viewInflate, "inflater.inflate(R.layou…ity = View.GONE\n        }");
        this.mEnergyPage = viewInflate;
        View viewInflate2 = layoutInflaterFrom.inflate(i12, (ViewGroup) this, false);
        viewInflate2.findViewById(f.pem_ll_energy).setVisibility(8);
        kotlin.jvm.internal.j.g(viewInflate2, "inflater.inflate(R.layou…ity = View.GONE\n        }");
        this.mRuntimePage = viewInflate2;
        View viewFindViewById = findViewById(f.pem_tab_layout);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.pem_tab_layout)");
        this.mTabLayout = (TabLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(f.pem_viewpager);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.pem_viewpager)");
        this.mViewPager = (ViewPager) viewFindViewById2;
        f();
        g();
    }
}
