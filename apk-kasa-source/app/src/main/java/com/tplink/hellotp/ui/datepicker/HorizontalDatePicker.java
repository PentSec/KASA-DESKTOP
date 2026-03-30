package com.tplink.hellotp.ui.datepicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.activitycenterold.list.index.DateIndexLayoutManager;
import com.tplink.hellotp.util.r;
import en.a;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.joda.time.DateTime;
import u7.f;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class HorizontalDatePicker extends LinearLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f22439k = "HorizontalDatePicker";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecyclerView f22440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DateIndexAdapter f22441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DateIndexLayoutManager f22442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f22443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f22444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DateIndexAdapterUIConfig f22445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Date f22446g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<com.tplink.hellotp.ui.datepicker.b> f22447i;

    class a implements a.d {
        a() {
        }

        @Override // en.a.d
        public void W9(RecyclerView recyclerView, int i11, View view) {
            com.tplink.hellotp.ui.datepicker.b bVarH = HorizontalDatePicker.this.h(i11);
            if (bVarH == null) {
                return;
            }
            if (!bVarH.b()) {
                if (HorizontalDatePicker.this.f22443d != null) {
                    HorizontalDatePicker.this.f22443d.W1(bVarH.a());
                    return;
                }
                return;
            }
            HorizontalDatePicker.this.l(i11);
            HorizontalDatePicker.this.f22441b.notifyDataSetChanged();
            HorizontalDatePicker.this.f22446g = bVarH.a();
            if (HorizontalDatePicker.this.f22443d != null) {
                HorizontalDatePicker.this.f22443d.S1(bVarH.a());
            }
        }
    }

    class b extends RecyclerView.OnScrollListener {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            super.onScrolled(recyclerView, i11, i12);
            com.tplink.hellotp.ui.datepicker.b bVarH = HorizontalDatePicker.this.h(HorizontalDatePicker.this.f22442c.findFirstCompletelyVisibleItemPosition());
            if (bVarH == null) {
                return;
            }
            HorizontalDatePicker.this.f22444e.setText(jn.b.c(HorizontalDatePicker.this.getResources(), bVarH.a()));
        }
    }

    public interface c {
        void S1(Date date);

        void W1(Date date);
    }

    public HorizontalDatePicker(Context context) {
        super(context);
        this.f22446g = DateTime.now().toDate();
        j(context, null, 0);
    }

    private List<com.tplink.hellotp.ui.datepicker.b> getDefaultViewModels() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 30; i11++) {
            DateTime dateTimeMinusDays = DateTime.now().minusDays(i11);
            arrayList.add(new com.tplink.hellotp.ui.datepicker.b(dateTimeMinusDays.toDate(), k(dateTimeMinusDays.toDate(), this.f22446g), true));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public com.tplink.hellotp.ui.datepicker.b h(int i11) {
        try {
            return this.f22447i.get(i11);
        } catch (IndexOutOfBoundsException e11) {
            r.c(f22439k, "Failed to get ViewModel ", e11);
            return null;
        }
    }

    private int i(Date date) {
        int i11 = -1;
        for (int i12 = 0; i12 < this.f22447i.size(); i12++) {
            if (k(this.f22447i.get(i12).a(), date)) {
                i11 = i12;
            }
        }
        return i11;
    }

    private void j(Context context, AttributeSet attributeSet, int i11) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u7.r.HorizontalDatePicker, i11, 0);
        try {
            try {
                this.f22445f = new DateIndexAdapterUIConfig(typedArrayObtainStyledAttributes.getColor(u7.r.HorizontalDatePicker_unSelectedDateTextColor, ContextCompat.getColor(getContext(), f.video_summary_date_text_normal)), typedArrayObtainStyledAttributes.getColor(u7.r.HorizontalDatePicker_unSelectedTodayTextColor, ContextCompat.getColor(getContext(), f.video_summary_date_text_teal)), typedArrayObtainStyledAttributes.getDrawable(u7.r.HorizontalDatePicker_unselectedTodayBackground));
            } catch (Exception e11) {
                r.b(f22439k, r.d(e11));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private boolean k(Date date, Date date2) {
        return DateTime.now().withMillis(date.getTime()).withTimeAtStartOfDay().equals(DateTime.now().withMillis(date2.getTime()).withTimeAtStartOfDay());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(int i11) {
        for (int i12 = 0; i12 < this.f22447i.size(); i12++) {
            com.tplink.hellotp.ui.datepicker.b bVar = this.f22447i.get(i12);
            if (i12 == i11) {
                bVar.d(true);
            } else {
                bVar.d(false);
            }
        }
    }

    private void m() {
        if (this.f22447i == null) {
            this.f22447i = getDefaultViewModels();
        }
        o();
        n();
    }

    private void n() {
        this.f22444e.setText(jn.b.c(getResources(), this.f22446g));
    }

    private void o() {
        this.f22442c = new DateIndexLayoutManager(getContext(), 0, true);
        this.f22441b = new DateIndexAdapter(this.f22447i, this.f22445f);
        this.f22440a.setLayoutManager(this.f22442c);
        this.f22440a.setAdapter(this.f22441b);
        en.a.f(this.f22440a).g(new a());
        this.f22440a.addOnScrollListener(new b());
    }

    public Date getCurrentSelectDate() {
        return this.f22446g;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f22440a = (RecyclerView) findViewById(i.date_picker);
        this.f22444e = (TextView) findViewById(i.month_view);
        m();
    }

    public void setCurrentSelectDate(Date date) {
        if (date == null) {
            return;
        }
        this.f22446g = date;
        int i11 = i(date);
        if (i11 == -1) {
            return;
        }
        l(i11);
        this.f22441b.notifyDataSetChanged();
    }

    public void setDatePickerSelectListener(c cVar) {
        this.f22443d = cVar;
    }

    public void setViewModes(List<com.tplink.hellotp.ui.datepicker.b> list) {
        this.f22447i = list;
        m();
        setCurrentSelectDate(this.f22446g);
    }

    public HorizontalDatePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22446g = DateTime.now().toDate();
        j(context, attributeSet, 0);
    }

    public HorizontalDatePicker(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22446g = DateTime.now().toDate();
        j(context, attributeSet, i11);
    }
}
