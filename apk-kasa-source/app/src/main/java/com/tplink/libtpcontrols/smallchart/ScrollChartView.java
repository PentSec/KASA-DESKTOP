package com.tplink.libtpcontrols.smallchart;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ScrollChartView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f69214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CurveLineView f69215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Integer> f69216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f69217d;

    public ScrollChartView(Context context) {
        super(context);
        this.f69215b = null;
        this.f69216c = new ArrayList();
        this.f69217d = new ArrayList();
    }

    private void a(List<Integer> list, String str) {
        if (str == null) {
            b(list);
        } else {
            c(list, str);
        }
    }

    private void b(List<Integer> list) {
        String str;
        this.f69217d.clear();
        this.f69217d.add("");
        for (int i11 = 1; i11 <= list.size(); i11++) {
            int i12 = i11 % 10;
            if (i12 == 1 && i11 != 11) {
                str = "" + i11 + "st";
            } else if (i12 == 2 && i11 != 12) {
                str = "" + i11 + "nd";
            } else if (i12 != 3 || i11 == 13) {
                str = "" + i11 + "th";
            } else {
                str = "" + i11 + "rd";
            }
            this.f69217d.add(str);
        }
    }

    private void c(List<Integer> list, String str) {
        this.f69217d.clear();
        this.f69217d.add("");
        for (int i11 = 1; i11 <= list.size(); i11++) {
            this.f69217d.add(str + i11);
        }
    }

    private void d(Context context) {
        this.f69214a = context;
        LayoutInflater.from(context).inflate(j.scroll_chart_layout, (ViewGroup) this, true);
        this.f69215b = (CurveLineView) findViewById(i.line_view);
    }

    private void e(List<String> list) {
        this.f69215b.setDrawDotLine(Boolean.TRUE);
        this.f69215b.setShowPopup(1);
        this.f69215b.setBottomTextList((ArrayList) this.f69217d);
        if (list == null || list.isEmpty()) {
            this.f69215b.setDataList(null, (ArrayList) this.f69216c);
        } else {
            this.f69215b.setDataList((ArrayList) list, (ArrayList) this.f69216c);
        }
    }

    @TargetApi(17)
    private boolean f(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public void setChartDataList(List<Integer> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f69216c.clear();
        this.f69216c.add(list.get(0));
        this.f69216c.addAll(list);
        a(list, null);
        if (f(this.f69214a)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int size = this.f69216c.size() - 1; size >= 0; size--) {
                arrayList.add(this.f69216c.get(size));
            }
            for (int size2 = this.f69217d.size() - 1; size2 >= 0; size2--) {
                arrayList2.add(this.f69217d.get(size2));
            }
            this.f69216c = arrayList;
            this.f69217d = arrayList2;
        }
        e(null);
    }

    public ScrollChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69215b = null;
        this.f69216c = new ArrayList();
        this.f69217d = new ArrayList();
        d(context);
    }

    public void setChartDataList(List<Integer> list, List<String> list2, String str) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f69216c.clear();
        this.f69216c.add(list.get(0));
        this.f69216c.addAll(list);
        a(list, str);
        if (f(this.f69214a)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int size = this.f69216c.size() - 1; size >= 0; size--) {
                arrayList.add(this.f69216c.get(size));
            }
            for (int size2 = this.f69217d.size() - 1; size2 >= 0; size2--) {
                arrayList2.add(this.f69217d.get(size2));
            }
            this.f69216c = arrayList;
            this.f69217d = arrayList2;
        }
        e(list2);
    }
}
