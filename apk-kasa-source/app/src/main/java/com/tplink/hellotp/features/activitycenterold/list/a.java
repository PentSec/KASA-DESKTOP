package com.tplink.hellotp.features.activitycenterold.list;

import android.content.res.Resources;
import com.tplink.hellotp.features.activitycenterold.list.index.SectionedNotificationListAdapter;
import com.tplink.libtpmediastatistics.SSLClient;
import fa.b;
import java.text.Format;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.joda.time.DateTime;
import u7.p;

/* JADX INFO: compiled from: ActivitySections.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Resources f11533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Format f11534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, AtomicInteger> f11535c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, Date> f11536d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Set<String> f11537e = new HashSet();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.activitycenterold.list.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivitySections.java */
    class C0232a implements Comparator<b> {
        C0232a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            if (bVar.getViewModelTimeStamp() > bVar2.getViewModelTimeStamp()) {
                return -1;
            }
            return bVar.getViewModelTimeStamp() == bVar2.getViewModelTimeStamp() ? 0 : 1;
        }
    }

    public a(Resources resources, Format format) {
        this.f11533a = resources;
        this.f11534b = format;
    }

    private void a(String str) {
        if (this.f11535c.containsKey(str)) {
            this.f11535c.get(str).incrementAndGet();
        } else {
            this.f11535c.put(str, new AtomicInteger(1));
        }
    }

    private void b(String str, b bVar) {
        if (this.f11536d.containsKey(str)) {
            return;
        }
        this.f11536d.put(str, new DateTime(bVar.getViewModelTimeStamp()).toDate());
    }

    private void c(String str, b bVar) {
        if (bVar instanceof y9.a) {
            this.f11537e.add(str);
        }
    }

    private void e(b bVar) {
        String strJ = j(bVar.getViewModelTimeStamp());
        a(strJ);
        b(strJ, bVar);
        c(strJ, bVar);
    }

    private String f(Calendar calendar) {
        return o(calendar.get(7)) + SSLClient.WHITE_SPACE + this.f11534b.format(calendar.getTime());
    }

    private SectionedNotificationListAdapter.a i(String str, int i11) {
        SectionedNotificationListAdapter.a aVar = new SectionedNotificationListAdapter.a(i11, str, this.f11536d.get(str));
        if (this.f11537e.contains(str)) {
            aVar.f(true);
        }
        return aVar;
    }

    private String j(long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        return m(calendar) ? k() : n(calendar) ? l() : f(calendar);
    }

    private String k() {
        return this.f11533a.getString(p.statistics_today);
    }

    private String l() {
        return this.f11533a.getString(p.text_yesterday);
    }

    private boolean m(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance();
        return calendar2.get(1) == calendar.get(1) && calendar2.get(6) == calendar.get(6);
    }

    private boolean n(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(6, -1);
        return calendar2.get(1) == calendar.get(1) && calendar2.get(6) == calendar.get(6);
    }

    private String o(int i11) {
        Resources resources = this.f11533a;
        if (resources == null) {
            return "";
        }
        switch (i11) {
        }
        return "";
    }

    private void p(List<b> list) {
        Collections.sort(list, new C0232a());
    }

    public List<SectionedNotificationListAdapter.a> d() {
        ArrayList<SectionedNotificationListAdapter.a> arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        for (String str : this.f11535c.keySet()) {
            arrayList.add(i(str, i12));
            i12 += this.f11535c.get(str).get();
        }
        for (SectionedNotificationListAdapter.a aVar : arrayList) {
            aVar.c(aVar.a() + i11);
            i11++;
        }
        return arrayList;
    }

    public Map<String, Date> g(int i11, long j11) {
        HashMap map = new HashMap();
        for (int i12 = 0; i12 < i11; i12++) {
            DateTime dateTimeWithTimeAtStartOfDay = new DateTime(j11).minusDays(i12).withTimeAtStartOfDay();
            map.put(j(dateTimeWithTimeAtStartOfDay.getMillis()), dateTimeWithTimeAtStartOfDay.toDate());
        }
        return map;
    }

    public List<b> h(List<b> list, Map<String, Date> map) {
        Iterator<b> it = list.iterator();
        while (it.hasNext()) {
            String strJ = j(it.next().getViewModelTimeStamp());
            if (map.containsKey(strJ)) {
                map.remove(strJ);
            }
        }
        ArrayList arrayList = new ArrayList(list);
        Iterator<Date> it2 = map.values().iterator();
        while (it2.hasNext()) {
            arrayList.add(new y9.a(it2.next().getTime()));
        }
        p(arrayList);
        return arrayList;
    }

    public void q(List<b> list) {
        this.f11535c.clear();
        this.f11536d.clear();
        this.f11537e.clear();
        p(list);
        Iterator<b> it = list.iterator();
        while (it.hasNext()) {
            e(it.next());
        }
    }
}
