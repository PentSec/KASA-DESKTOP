package com.tplink.hellotp.features.activitycenterold.list.activitylistview;

import android.content.Context;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.activitycenterold.list.ActivityListAdapter;
import com.tplink.hellotp.features.activitycenterold.list.filterpicker.ActivityCenterFilterPickerActivity;
import com.tplink.hellotp.features.activitycenterold.list.index.DateIndexLayoutManager;
import com.tplink.hellotp.features.activitycenterold.list.index.DateIndexesAdapter;
import com.tplink.hellotp.features.activitycenterold.list.index.SectionedNotificationListAdapter;
import com.tplink.hellotp.features.activitycenterold.view.FloatingFilterView;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplink.hellotp.ui.pagination.TPPaginationLinearLayoutManager;
import com.tplink.hellotp.ui.pagination.TPPaginationRecyclerView;
import com.tplink.hellotp.util.a0;
import com.tplinkra.common.listing.DateFilter;
import i9.e;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.joda.time.DateTime;
import u7.j;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityListView extends AbstractMvpLinearLayout<i9.c, i9.b> implements i9.c, DateIndexesAdapter.d {
    private t.a A;
    private View.OnClickListener B;
    private View.OnClickListener H;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPPaginationRecyclerView f11539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView f11540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SectionedNotificationListAdapter f11541g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DateIndexesAdapter f11542i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ActivityListAdapter f11543k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TPPaginationLinearLayoutManager f11544o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DateIndexLayoutManager f11545p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.tplink.hellotp.features.activitycenterold.list.a f11546q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f11547r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List<z9.a> f11548s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private FloatingFilterView f11549v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private i9.a f11550w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f11551x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f11552y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private t.b f11553z;

    class a implements t.b {
        a() {
        }

        @Override // t.b
        public void onRefresh() {
            ActivityListView.this.Z();
        }
    }

    class b implements t.a {
        b() {
        }

        @Override // t.a
        public void a() {
            ActivityListView.this.Y();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityListView.this.f11550w.L8();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ActivityListView.this.f11550w != null) {
                ActivityListView.this.f11550w.W(ActivityListView.this.f11548s == null ? ActivityCenterFilterPickerActivity.ph(ActivityListView.this.getContext()) : ActivityCenterFilterPickerActivity.qh(ActivityListView.this.getContext(), ActivityListView.this.f11548s), ActivityCenterFilterPickerActivity.f11558g);
            }
        }
    }

    public ActivityListView(Context context) {
        super(context);
        this.f11546q = new com.tplink.hellotp.features.activitycenterold.list.a(getResources(), DateFormat.getDateFormat(getContext()));
        this.f11551x = false;
        this.f11553z = new a();
        this.A = new b();
        this.B = new c();
        this.H = new d();
    }

    private void A() {
        if (getPresenter() != null) {
            getPresenter().j5();
            setData(new ArrayList());
        }
    }

    private void B() {
        this.f11539e.setRefreshing(false);
        this.f11539e.getLoadMoreFooterView().setVisibility(8);
        this.f11539e.setVisibility(0);
        this.f11547r.setVisibility(8);
        this.f11551x = false;
    }

    private int G(List<fa.b> list, long j11) {
        Iterator<fa.b> it = list.iterator();
        int i11 = 0;
        while (it.hasNext() && it.next().getViewModelTimeStamp() != j11) {
            i11++;
        }
        return i11;
    }

    private Date K(List<fa.b> list) {
        return list.isEmpty() ? getMaxHistoryDate() : new Date(list.get(list.size() - 1).getViewModelTimeStamp());
    }

    private Date M(List<fa.b> list) {
        return this.f11543k.v() != null ? new Date(this.f11543k.v().getViewModelTimeStamp()) : !list.isEmpty() ? new Date(list.get(list.size() - 1).getViewModelTimeStamp()) : getMaxHistoryDate();
    }

    private Date N(List<fa.b> list, Date date) {
        if (list.isEmpty()) {
            return date;
        }
        long viewModelTimeStamp = list.get(0).getViewModelTimeStamp();
        return viewModelTimeStamp > date.getTime() ? new Date(viewModelTimeStamp) : date;
    }

    private Date O(List<fa.b> list, Date date) {
        if (this.f11543k.u() != null) {
            Date date2 = new Date(this.f11543k.u().getViewModelTimeStamp());
            return date2.getTime() > date.getTime() ? date2 : date;
        }
        if (!list.isEmpty()) {
            long viewModelTimeStamp = list.get(0).getViewModelTimeStamp();
            if (viewModelTimeStamp > date.getTime()) {
                return new Date(viewModelTimeStamp);
            }
        }
        return date;
    }

    @Nullable
    private Date P(List<z9.a> list) {
        Date date = null;
        if (list == null) {
            return null;
        }
        for (z9.a aVar : list) {
            if (aVar != null && "Time_Range_Filter".equalsIgnoreCase(aVar.b()) && aVar.a() != null && !aVar.a().isEmpty()) {
                date = new Date(((DateFilter) aVar.a().get(0)).getLte().longValue());
            }
        }
        return date;
    }

    @Nullable
    private Date S(List<z9.a> list) {
        Date date = null;
        if (list == null) {
            return null;
        }
        for (z9.a aVar : list) {
            if ("Time_Range_Filter".equalsIgnoreCase(aVar.b())) {
                date = new Date(((DateFilter) aVar.a().get(0)).getGte().longValue());
            }
        }
        return date;
    }

    private List<fa.b> V(List<fa.b> list, long j11, long j12) {
        return this.f11546q.h(list, this.f11546q.g(x(j11, j12), j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        if (getPresenter() == null || this.f11543k.u() == null || this.f11551x) {
            return;
        }
        this.f11551x = true;
        this.f11539e.getLoadMoreFooterView().setVisibility(0);
        getPresenter().e7(new Date(this.f11543k.v().getViewModelTimeStamp()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        if (getPresenter() == null || this.f11543k.u() == null || this.f11551x) {
            return;
        }
        this.f11551x = true;
        getPresenter().j4(new Date(this.f11543k.u().getViewModelTimeStamp()));
    }

    private void e0(List<z9.a> list) {
        if (getPresenter() != null) {
            this.f11551x = true;
            A();
            Date dateP = P(list);
            if (dateP == null) {
                getPresenter().e7(new Date(System.currentTimeMillis()));
            } else {
                getPresenter().b7(dateP);
            }
            this.f11547r.setVisibility(0);
            this.f11539e.setVisibility(8);
        }
    }

    private Date getMaxHistoryDate() {
        return S(this.f11548s) == null ? DateTime.now().minusDays(h9.b.c()).withTimeAtStartOfDay().toDate() : S(this.f11548s);
    }

    private void s0() {
        if (this.f11548s == null) {
            this.f11549v.setVisibility(8);
            return;
        }
        this.f11549v.setVisibility(0);
        List<z9.a> list = this.f11548s;
        if (list != null) {
            this.f11549v.setFilterCount(String.valueOf(list.size()));
        }
    }

    private void setData(List<fa.b> list) {
        this.f11546q.q(list);
        List<SectionedNotificationListAdapter.a> listD = this.f11546q.d();
        this.f11541g.r((SimpleSectionedRecyclerViewAdapter.c[]) listD.toArray(new SimpleSectionedRecyclerViewAdapter.c[listD.size()]));
        this.f11543k.D(list);
        this.f11542i.P(listD);
        B();
        this.f11541g.notifyDataSetChanged();
        this.f11542i.notifyDataSetChanged();
        String str = this.f11552y;
        if (str != null) {
            int iR = this.f11543k.r(str);
            if (iR != -1) {
                this.f11539e.scrollToPosition(this.f11541g.p(iR));
            }
            this.f11552y = null;
        }
    }

    private int x(long j11, long j12) {
        int i11 = (int) ((j11 - j12) / 86400000);
        if (i11 < 0) {
            i11 *= -1;
        }
        return i11 + 1;
    }

    @Override // ea.b
    public void Bd(List<fa.b> list, Date date) {
        setData(V(list, O(list, date).getTime(), getMaxHistoryDate().getTime()));
    }

    public void D0() {
        getPresenter().x1(this.f11543k.s());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public i9.b i1() {
        i iVarU = i.u();
        return new i9.d(zd0.a.r(), iVarU.j().b(), iVarU.j().a());
    }

    public void E0() {
        this.f11543k.C();
    }

    public void F0() {
        this.f11543k.F(true);
    }

    @Override // i9.c
    public void K0(String str) {
        Toast.makeText(getContext(), str, 1).show();
        i9.a aVar = this.f11550w;
        if (aVar != null) {
            aVar.n3(false);
        }
    }

    @Override // ea.b
    public void Na(List<fa.b> list, Date date) {
        setData(V(list, O(list, date).getTime(), K(list).getTime()));
    }

    public void W(i9.a aVar) {
        this.f11550w = aVar;
        List<fa.b> listH = this.f11546q.h(new ArrayList(), this.f11546q.g(h9.b.c() + 1, System.currentTimeMillis()));
        this.f11546q.q(listH);
        this.f11544o = new TPPaginationLinearLayoutManager(getContext());
        this.f11545p = new DateIndexLayoutManager(getContext(), 0, true);
        if (this.f11543k == null) {
            this.f11543k = new ActivityListAdapter(listH, aVar);
        }
        if (this.f11541g == null) {
            this.f11541g = new SectionedNotificationListAdapter(getContext(), j.view_notification_header_list_item, u7.i.header, this.f11543k);
        }
        if (this.f11542i == null) {
            this.f11542i = new DateIndexesAdapter(this.f11546q.d(), this.f11544o, this.f11545p, this, (z9.d) i.u().h().get(z9.d.class));
        }
        List<SectionedNotificationListAdapter.a> listD = this.f11546q.d();
        this.f11541g.r((SimpleSectionedRecyclerViewAdapter.c[]) listD.toArray(new SimpleSectionedRecyclerViewAdapter.c[listD.size()]));
        this.f11539e.setLayoutManager(this.f11544o);
        this.f11539e.addOnScrollListener(this.f11542i.C());
        this.f11539e.setIAdapter(this.f11541g);
        this.f11539e.setOnRefreshListener(this.f11553z);
        this.f11539e.setOnLoadMoreListener(this.A);
        this.f11540f.setAdapter(this.f11542i);
        this.f11540f.setLayoutManager(this.f11545p);
    }

    public void a0() {
        if (getPresenter() != null) {
            this.f11551x = true;
            Date date = new Date(System.currentTimeMillis());
            A();
            getPresenter().e7(date);
            this.f11547r.setVisibility(0);
            this.f11539e.setVisibility(8);
        }
    }

    @Override // i9.c
    public void bh(List<fa.b> list, Date date) {
        setData(V(list, date.getTime(), K(list).getTime()));
        this.f11544o.l(0, 0);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.index.DateIndexesAdapter.d
    public void c(View view, Date date) {
        if (getPresenter() == null || this.f11551x) {
            return;
        }
        this.f11551x = true;
        this.f11539e.setVisibility(8);
        this.f11547r.setVisibility(0);
        getPresenter().b7(date);
    }

    @Override // i9.c
    public void df(List<String> list) {
        List<fa.b> listT = this.f11543k.t();
        long viewModelTimeStamp = listT.get(listT.size() - 1).getViewModelTimeStamp();
        this.f11551x = true;
        this.f11547r.setVisibility(0);
        this.f11539e.setVisibility(8);
        getPresenter().Z7(new Date(viewModelTimeStamp - 1));
        i9.a aVar = this.f11550w;
        if (aVar != null) {
            aVar.n3(true);
        }
    }

    @Override // ea.b
    public void f5() {
        B();
    }

    public List<String> getSelectedActivityList() {
        return this.f11543k.w();
    }

    public void i0(@Nullable List<z9.a> list) {
        if (getPresenter() != null) {
            this.f11551x = true;
            this.f11548s = list;
            getPresenter().W(list);
            e0(list);
            s0();
        }
    }

    public void n0() {
        if (this.f11551x || getPresenter() == null) {
            return;
        }
        this.f11551x = true;
        this.f11547r.setVisibility(0);
        this.f11539e.setVisibility(8);
        if (this.f11543k.u() == null) {
            getPresenter().Z7(new Date(System.currentTimeMillis()));
        } else {
            getPresenter().Z7(new Date(this.f11543k.u().getViewModelTimeStamp()));
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f11539e = (TPPaginationRecyclerView) findViewById(u7.i.notification_list);
        this.f11540f = (RecyclerView) findViewById(u7.i.date_picker);
        this.f11547r = findViewById(u7.i.loading_notification_view);
        FloatingFilterView floatingFilterView = (FloatingFilterView) findViewById(u7.i.floating_filter_view);
        this.f11549v = floatingFilterView;
        floatingFilterView.setCloseButtonClickListener(this.B);
    }

    public void r0(String str, long j11) {
        if (this.f11551x) {
            return;
        }
        int iR = this.f11543k.r(str);
        if (iR != -1) {
            this.f11539e.scrollToPosition(this.f11541g.p(iR));
        } else if (getPresenter() != null) {
            this.f11551x = true;
            this.f11552y = str;
            this.f11547r.setVisibility(0);
            this.f11539e.setVisibility(8);
            i.u().j().b().d();
            getPresenter().Z7(new Date(j11));
        }
    }

    @Override // ea.b
    public void s6(List<fa.b> list, Date date) {
        List<fa.b> listV = V(list, N(list, date).getTime(), M(list).getTime());
        setData(listV);
        this.f11544o.l(this.f11541g.p(G(listV, date.getTime())), 0);
        this.f11539e.smoothScrollBy(0, -((int) a0.a(60.0f, getContext())));
    }

    public void setFilterOnClicked() {
        this.H.onClick(this);
    }

    public void setNotificationSelectListener(e eVar) {
        this.f11543k.E(eVar);
    }

    public void y() {
        this.f11543k.F(false);
    }

    public ActivityListView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11546q = new com.tplink.hellotp.features.activitycenterold.list.a(getResources(), DateFormat.getDateFormat(getContext()));
        this.f11551x = false;
        this.f11553z = new a();
        this.A = new b();
        this.B = new c();
        this.H = new d();
    }

    public ActivityListView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f11546q = new com.tplink.hellotp.features.activitycenterold.list.a(getResources(), DateFormat.getDateFormat(getContext()));
        this.f11551x = false;
        this.f11553z = new a();
        this.A = new b();
        this.B = new c();
        this.H = new d();
    }
}
