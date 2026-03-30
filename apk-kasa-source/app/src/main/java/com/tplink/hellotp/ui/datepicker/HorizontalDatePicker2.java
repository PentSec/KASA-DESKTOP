package com.tplink.hellotp.ui.datepicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.util.r;
import en.a;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.joda.time.DateTime;
import u7.f;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class HorizontalDatePicker2 extends LinearLayout {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f22450o = "HorizontalDatePicker2";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecyclerView f22451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DateIndexAdapter2 f22452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DateIndexCenterLayoutManager f22453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f22454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DateIndexAdapterUIConfig f22455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Date f22456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f22457g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<com.tplink.hellotp.ui.datepicker.b> f22458i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f22459k;

    class a implements a.d {
        a() {
        }

        @Override // en.a.d
        public void W9(RecyclerView recyclerView, int i11, View view) {
            if (HorizontalDatePicker2.this.f22459k) {
                return;
            }
            HorizontalDatePicker2.this.m(recyclerView, i11);
        }
    }

    class b extends RecyclerView.OnScrollListener {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            super.onScrolled(recyclerView, i11, i12);
            com.tplink.hellotp.ui.datepicker.b bVarG = HorizontalDatePicker2.this.g(HorizontalDatePicker2.this.f22453c.findFirstCompletelyVisibleItemPosition());
            if (bVarG == null) {
                return;
            }
            HorizontalDatePicker2 horizontalDatePicker2 = HorizontalDatePicker2.this;
            horizontalDatePicker2.f22457g = jn.b.c(horizontalDatePicker2.getResources(), bVarG.a());
        }
    }

    public interface c {
        void S1(Date date);

        void W1(Date date);
    }

    public HorizontalDatePicker2(Context context) {
        super(context);
        this.f22456f = DateTime.now().toDate();
        this.f22457g = "";
        this.f22459k = false;
        i(context, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public com.tplink.hellotp.ui.datepicker.b g(int i11) {
        try {
            return this.f22458i.get(i11);
        } catch (IndexOutOfBoundsException e11) {
            r.c(f22450o, "Failed to get ViewModel ", e11);
            return null;
        }
    }

    private List<com.tplink.hellotp.ui.datepicker.b> getDefaultViewModels() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 30; i11++) {
            DateTime dateTimeMinusDays = DateTime.now().minusDays(i11);
            arrayList.add(new com.tplink.hellotp.ui.datepicker.b(dateTimeMinusDays.toDate(), j(dateTimeMinusDays.toDate(), this.f22456f), true));
        }
        return arrayList;
    }

    private int h(Date date) {
        int i11 = -1;
        for (int i12 = 0; i12 < this.f22458i.size(); i12++) {
            if (j(this.f22458i.get(i12).a(), date)) {
                i11 = i12;
            }
        }
        return i11;
    }

    private void i(Context context, AttributeSet attributeSet, int i11) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u7.r.HorizontalDatePicker, i11, 0);
        try {
            try {
                this.f22455e = new DateIndexAdapterUIConfig(typedArrayObtainStyledAttributes.getColor(u7.r.HorizontalDatePicker_unSelectedDateTextColor, ContextCompat.getColor(getContext(), f.video_summary_date_text_normal)), typedArrayObtainStyledAttributes.getColor(u7.r.HorizontalDatePicker_unSelectedTodayTextColor, ContextCompat.getColor(getContext(), f.video_summary_date_text_teal)), typedArrayObtainStyledAttributes.getDrawable(u7.r.HorizontalDatePicker_unselectedTodayBackground));
            } catch (Exception e11) {
                r.b(f22450o, r.d(e11));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static boolean j(Date date, Date date2) {
        return DateTime.now().withMillis(date.getTime()).withTimeAtStartOfDay().equals(DateTime.now().withMillis(date2.getTime()).withTimeAtStartOfDay());
    }

    private void k(int i11) {
        for (int i12 = 0; i12 < this.f22458i.size(); i12++) {
            com.tplink.hellotp.ui.datepicker.b bVar = this.f22458i.get(i12);
            if (i12 == i11) {
                bVar.d(true);
            } else {
                bVar.d(false);
            }
        }
    }

    private void l() {
        if (this.f22458i == null) {
            this.f22458i = getDefaultViewModels();
        }
        n();
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(RecyclerView recyclerView, int i11) {
        recyclerView.smoothScrollToPosition(i11);
        com.tplink.hellotp.ui.datepicker.b bVarG = g(i11);
        if (bVarG == null) {
            return;
        }
        if (!bVarG.b()) {
            c cVar = this.f22454d;
            if (cVar != null) {
                cVar.W1(bVarG.a());
                return;
            }
            return;
        }
        k(i11);
        this.f22452b.notifyDataSetChanged();
        this.f22456f = bVarG.a();
        c cVar2 = this.f22454d;
        if (cVar2 != null) {
            cVar2.S1(bVarG.a());
        }
    }

    private void n() {
        this.f22457g = jn.b.c(getResources(), this.f22456f);
    }

    private void o() {
        this.f22453c = new DateIndexCenterLayoutManager(getContext(), 0, true);
        this.f22452b = new DateIndexAdapter2(this.f22458i, this.f22455e);
        this.f22451a.setLayoutManager(this.f22453c);
        this.f22451a.setAdapter(this.f22452b);
        en.a.f(this.f22451a).g(new a());
        this.f22451a.addOnScrollListener(new b());
    }

    public int f(Date date) {
        return h(date);
    }

    public Date getCurrentSelectDate() {
        return this.f22456f;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f22451a = (RecyclerView) findViewById(i.date_picker);
        l();
    }

    public void setCurrentSelectDate(Date date) {
        if (date == null || this.f22459k) {
            return;
        }
        this.f22456f = date;
        int iH = h(date);
        if (iH == -1) {
            return;
        }
        m(this.f22451a, iH);
    }

    public void setDatePickerSelectListener(c cVar) {
        this.f22454d = cVar;
    }

    public void setLoading(boolean z11) {
        this.f22459k = z11;
    }

    public void setViewModes(List<com.tplink.hellotp.ui.datepicker.b> list) {
        this.f22458i = list;
        l();
        setCurrentSelectDate(this.f22456f);
    }

    public HorizontalDatePicker2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22456f = DateTime.now().toDate();
        this.f22457g = "";
        this.f22459k = false;
        i(context, attributeSet, 0);
    }

    public HorizontalDatePicker2(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22456f = DateTime.now().toDate();
        this.f22457g = "";
        this.f22459k = false;
        i(context, attributeSet, i11);
    }
}
