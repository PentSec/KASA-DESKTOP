package ea;

import android.text.TextUtils;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.hellotp.util.r;
import com.tplinkra.activitycenter.impl.ListActivitiesRequest;
import com.tplinkra.activitycenter.impl.ListActivitiesResponse;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.activities.Activity;
import ea.b;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: CommonActivityListPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c<V extends ea.b> extends com.tplink.hellotp.ui.mvp.a<V> implements ea.a<V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f75012e = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected zd0.a f75013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected da.b f75014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Paginator f75015d = Paginator.getDefault();

    /* JADX INFO: compiled from: CommonActivityListPresenter.java */
    class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Date f75016a;

        a(Date date) {
            this.f75016a = date;
        }

        @Override // ea.c.e
        public void a(List<fa.b> list) {
            if (c.this.C8()) {
                ((ea.b) c.this.B8()).s6(list, this.f75016a);
            }
        }
    }

    /* JADX INFO: compiled from: CommonActivityListPresenter.java */
    class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Date f75018a;

        b(Date date) {
            this.f75018a = date;
        }

        @Override // ea.c.e
        public void a(List<fa.b> list) {
            if (c.this.C8()) {
                ((ea.b) c.this.B8()).Na(list, this.f75018a);
            }
        }
    }

    /* JADX INFO: renamed from: ea.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CommonActivityListPresenter.java */
    class C0464c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f75020c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ListActivitiesRequest f75021d;

        C0464c(e eVar, ListActivitiesRequest listActivitiesRequest) {
            this.f75020c = eVar;
            this.f75021d = listActivitiesRequest;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, ListActivitiesResponse.class)) {
                ListActivitiesResponse listActivitiesResponse = (ListActivitiesResponse) iOTResponse.getData();
                c.this.K8(listActivitiesResponse);
                List<fa.b> listI8 = c.this.I8(c.this.f75014c.e());
                c.this.L8(listI8);
                if (c.this.C8()) {
                    this.f75020c.a(listI8);
                }
                if (listActivitiesResponse.getPaginator() == null || this.f75021d.getSortBy() == null || !NotificationMsgParam.MessageQueryDirection.DESC.equalsIgnoreCase(this.f75021d.getSortBy().getValue())) {
                    return;
                }
                c.this.f75015d = listActivitiesResponse.getPaginator();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null) {
                return;
            }
            r.c(c.f75012e, "Load notification failed", iOTResponse.getException());
            if (c.this.C8()) {
                ((ea.b) c.this.B8()).f5();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                return;
            }
            r.b(c.f75012e, "Load notifications failed " + iOTResponse.getMsg());
            if (c.this.C8()) {
                ((ea.b) c.this.B8()).f5();
            }
        }
    }

    /* JADX INFO: compiled from: CommonActivityListPresenter.java */
    class d implements Comparator<fa.b> {
        d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(fa.b bVar, fa.b bVar2) {
            if (bVar.getViewModelTimeStamp() > bVar2.getViewModelTimeStamp()) {
                return -1;
            }
            return bVar.getViewModelTimeStamp() == bVar2.getViewModelTimeStamp() ? 0 : 1;
        }
    }

    /* JADX INFO: compiled from: CommonActivityListPresenter.java */
    public interface e {
        void a(List<fa.b> list);
    }

    public c(zd0.a aVar, da.b bVar) {
        this.f75013b = aVar;
        this.f75014c = bVar;
    }

    private String H8() {
        return TimeZone.getDefault().getID();
    }

    private boolean J8() {
        return (Utils.L(this.f75015d.getFrom(), 0L) == 0 && Utils.L(this.f75015d.getTotal(), 0L) == 1) ? false : true;
    }

    protected void D8(ListActivitiesRequest listActivitiesRequest, e eVar) {
        this.f75014c.f(IOTRequest.builder().withRequest(listActivitiesRequest).withUserContext(td0.c.o(this.f75013b)).withTimezoneId(H8()).build(), new C0464c(eVar, listActivitiesRequest));
    }

    protected abstract ListActivitiesRequest F8(Date date, Date date2, boolean z11);

    protected Date G8() {
        return DateTime.now().minusDays(h9.b.c()).withTimeAtStartOfDay().toDate();
    }

    protected abstract List<fa.b> I8(List<Activity> list);

    protected void L8(List<fa.b> list) {
        Collections.sort(list, new d());
    }

    @Override // ea.a
    public void e7(Date date) {
        if (this.f75015d == null) {
            return;
        }
        if (J8()) {
            D8(F8(G8(), date, false), new b(date));
        } else if (C8()) {
            List<fa.b> listI8 = I8(this.f75014c.e());
            L8(listI8);
            B8().Bd(listI8, date);
        }
    }

    @Override // ea.a
    public void j4(Date date) {
        D8(F8(date, Calendar.getInstance().getTime(), true), new a(date));
    }

    @Override // ea.a
    public void j5() {
        if (this.f75014c != null) {
            this.f75015d = Paginator.getDefault();
            this.f75014c.d();
        }
    }

    protected void K8(ListActivitiesResponse listActivitiesResponse) {
    }
}
