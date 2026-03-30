package com.tplink.hellotp.features.activitycenterold.list.index;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.activitycenterold.list.index.SectionedNotificationListAdapter;
import com.tplink.hellotp.ui.pagination.TPPaginationLinearLayoutManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.listing.DateFilter;
import com.tplinkra.common.utils.Utils;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.joda.time.DateTime;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DateIndexesAdapter extends RecyclerView.Adapter<e> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f11815r = "DateIndexesAdapter";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<SectionedNotificationListAdapter.a> f11816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<com.tplink.hellotp.features.activitycenterold.list.index.a> f11817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RecyclerView f11818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPPaginationLinearLayoutManager f11819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DateIndexLayoutManager f11820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Resources f11821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f11822g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f11823i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private z9.d f11824k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Format f11825o = new SimpleDateFormat("yyyyMMdd");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f11826p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RecyclerView.OnScrollListener f11827q = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int childLayoutPosition = DateIndexesAdapter.this.f11818c.getChildLayoutPosition(view);
            if (childLayoutPosition == -1) {
                return;
            }
            com.tplink.hellotp.features.activitycenterold.list.index.a aVar = (com.tplink.hellotp.features.activitycenterold.list.index.a) DateIndexesAdapter.this.f11817b.get(childLayoutPosition);
            if (aVar.e()) {
                DateIndexesAdapter.this.O(childLayoutPosition);
                DateIndexesAdapter.this.notifyDataSetChanged();
                if (aVar.f()) {
                    DateIndexesAdapter.this.J(aVar);
                } else if (DateIndexesAdapter.this.f11823i != null) {
                    DateIndexesAdapter.this.f11823i.c(view, aVar.c());
                }
            }
        }
    }

    class b extends RecyclerView.OnScrollListener {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            super.onScrollStateChanged(recyclerView, i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            super.onScrolled(recyclerView, i11, i12);
            try {
                int iA = DateIndexesAdapter.this.A();
                if (Utils.w(DateIndexesAdapter.this.f11822g, Integer.valueOf(iA))) {
                    return;
                }
                DateIndexesAdapter.this.O(iA);
                DateIndexesAdapter.this.notifyDataSetChanged();
            } catch (IndexOutOfBoundsException e11) {
                r.c(DateIndexesAdapter.f11815r, "Failed to find position", e11);
            }
        }
    }

    class c implements Comparator<com.tplink.hellotp.features.activitycenterold.list.index.a> {
        c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(com.tplink.hellotp.features.activitycenterold.list.index.a aVar, com.tplink.hellotp.features.activitycenterold.list.index.a aVar2) {
            if (aVar.c().getTime() > aVar2.c().getTime()) {
                return -1;
            }
            return aVar.c().getTime() == aVar2.c().getTime() ? 0 : 1;
        }
    }

    public interface d {
        void c(View view, Date date);
    }

    class e extends RecyclerView.ViewHolder {
        public e(View view) {
            super(view);
        }
    }

    public DateIndexesAdapter(List<SectionedNotificationListAdapter.a> list, TPPaginationLinearLayoutManager tPPaginationLinearLayoutManager, DateIndexLayoutManager dateIndexLayoutManager, d dVar, z9.d dVar2) {
        this.f11816a = list;
        this.f11819d = tPPaginationLinearLayoutManager;
        this.f11817b = E(list);
        this.f11820e = dateIndexLayoutManager;
        this.f11823i = dVar;
        this.f11824k = dVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int A() {
        Date dateY = y();
        for (com.tplink.hellotp.features.activitycenterold.list.index.a aVar : this.f11817b) {
            if (I(aVar.c(), dateY)) {
                return this.f11817b.indexOf(aVar);
            }
        }
        return 0;
    }

    private int B() {
        int iK = this.f11819d.k();
        Iterator<SectionedNotificationListAdapter.a> it = this.f11816a.iterator();
        int i11 = 0;
        while (it.hasNext() && iK >= it.next().b()) {
            i11++;
        }
        int i12 = i11 - 1;
        if (i12 > 0) {
            return i12;
        }
        return 0;
    }

    @Nullable
    private DateFilter D(List<z9.a> list) {
        for (z9.a aVar : list) {
            if ("Time_Range_Filter".equalsIgnoreCase(aVar.b())) {
                return (DateFilter) aVar.a().get(0);
            }
        }
        return null;
    }

    private List<com.tplink.hellotp.features.activitycenterold.list.index.a> E(List<SectionedNotificationListAdapter.a> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<SectionedNotificationListAdapter.a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(com.tplink.hellotp.features.activitycenterold.list.index.a.a(it.next()));
        }
        u(arrayList);
        v(arrayList);
        return arrayList;
    }

    private int F() {
        return this.f11820e.l();
    }

    private void G(Context context, ViewGroup viewGroup) {
        this.f11821f = context.getResources();
        this.f11818c = (RecyclerView) viewGroup;
        O(this.f11820e.k());
    }

    private boolean H(List<z9.a> list) {
        Iterator<z9.a> it = list.iterator();
        while (it.hasNext()) {
            if ("Time_Range_Filter".equalsIgnoreCase(it.next().b())) {
                return true;
            }
        }
        return false;
    }

    private boolean I(Date date, Date date2) {
        Format format = this.f11825o;
        if (format == null) {
            return false;
        }
        return format.format(date).equals(this.f11825o.format(date2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(com.tplink.hellotp.features.activitycenterold.list.index.a aVar) {
        try {
            this.f11819d.l(aVar.d(), 0);
        } catch (IndexOutOfBoundsException e11) {
            r.c(f11815r, "Get section failed ", e11);
        }
    }

    private void K(int i11) {
        RecyclerView recyclerView = this.f11818c;
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(z(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(int i11) {
        for (int i12 = 0; i12 < this.f11817b.size(); i12++) {
            com.tplink.hellotp.features.activitycenterold.list.index.a aVar = this.f11817b.get(i12);
            if (aVar.g()) {
                aVar.i(false);
            }
            if (i11 == i12) {
                aVar.i(true);
            }
        }
        this.f11820e.m(i11);
        this.f11822g = Integer.valueOf(i11);
        K(i11);
    }

    private void Q(List<com.tplink.hellotp.features.activitycenterold.list.index.a> list) {
        Collections.sort(list, new c());
    }

    private void u(List<com.tplink.hellotp.features.activitycenterold.list.index.a> list) {
        for (int i11 = 0; i11 < h9.b.c() + 1; i11++) {
            DateTime dateTimeX = x(DateTime.now().minusDays(i11));
            if (!w(dateTimeX.toDate(), list)) {
                list.add(com.tplink.hellotp.features.activitycenterold.list.index.a.b(dateTimeX.toDate(), false));
            }
        }
        Q(list);
    }

    private void v(List<com.tplink.hellotp.features.activitycenterold.list.index.a> list) {
        List<z9.a> listA;
        DateFilter dateFilterD;
        z9.d dVar = this.f11824k;
        if (dVar == null || (listA = dVar.a()) == null || !H(listA) || (dateFilterD = D(listA)) == null) {
            return;
        }
        long time = new DateTime(dateFilterD.getGte()).withTimeAtStartOfDay().toDate().getTime();
        long time2 = new DateTime(dateFilterD.getLte()).withTime(23, 59, 59, 999).toDate().getTime();
        for (com.tplink.hellotp.features.activitycenterold.list.index.a aVar : list) {
            long time3 = aVar.c().getTime();
            if (time3 < time || time3 > time2) {
                aVar.h(false);
            }
        }
    }

    private boolean w(Date date, List<com.tplink.hellotp.features.activitycenterold.list.index.a> list) {
        Iterator<com.tplink.hellotp.features.activitycenterold.list.index.a> it = list.iterator();
        while (it.hasNext()) {
            if (I(it.next().c(), date)) {
                return true;
            }
        }
        return false;
    }

    private DateTime x(DateTime dateTime) {
        return dateTime.plusDays(1).withTimeAtStartOfDay().minusMillis(1);
    }

    private Date y() {
        return this.f11816a.get(B()).d();
    }

    private int z(int i11) {
        int iF = i11 - (F() % 2 == 0 ? F() / 2 : (F() / 2) + 1);
        if (iF < 1) {
            return 0;
        }
        return iF;
    }

    public RecyclerView.OnScrollListener C() {
        return this.f11827q;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(e eVar, int i11) {
        try {
            ((DateIndexItemView) eVar.itemView).a(this.f11817b.get(i11));
        } catch (ClassCastException | IndexOutOfBoundsException e11) {
            r.c(f11815r, "bind view failed ", e11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public e onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Context context = viewGroup.getContext();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.f11821f == null || this.f11818c == null) {
            G(context, viewGroup);
        }
        View viewInflate = layoutInflaterFrom.inflate(j.view_notification_date_index_item, viewGroup, false);
        viewInflate.setOnClickListener(this.f11826p);
        return new e(viewInflate);
    }

    public void P(List<SectionedNotificationListAdapter.a> list) {
        this.f11816a = list;
        this.f11817b = E(list);
        O(this.f11820e.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f11817b.size();
    }
}
