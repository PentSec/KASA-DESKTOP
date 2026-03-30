package com.tplink.hellotp.features.device.detail.camera.activitylist;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.hellotp.features.device.detail.camera.activitylist.items.ActivityPaddingItemDecoration;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplink.hellotp.ui.pagination.horizontal.TPPaginationHorizontalRecyclerView;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Date;
import java.util.List;
import org.joda.time.DateTime;
import u7.p;
import ub.c;
import ub.d;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class CameraActivityListView extends AbstractMvpFrameLayout<Object, tb.a> implements ea.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPPaginationHorizontalRecyclerView f12772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f12773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CameraActivityListAdapter f12774g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.tplink.hellotp.features.kasacare.featurechecker.a f12775i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f12776k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f12777o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f12778p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private t.b f12779q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private t.a f12780r;

    class a implements t.b {
        a() {
        }

        @Override // t.b
        public void onRefresh() {
            fa.b bVarM;
            if (CameraActivityListView.this.f12776k || (bVarM = CameraActivityListView.this.f12774g.m()) == null) {
                return;
            }
            CameraActivityListView.this.getPresenter().j4(new Date(Utils.L(Long.valueOf(bVarM.getViewModelTimeStamp()), System.currentTimeMillis())));
        }
    }

    class b implements t.a {
        b() {
        }

        @Override // t.a
        public void a() {
            if (CameraActivityListView.this.f12776k) {
                return;
            }
            CameraActivityListView.this.f12772e.getLoadMoreFooterView().setVisibility(0);
            fa.b bVarN = CameraActivityListView.this.f12774g.n();
            if (bVarN == null) {
                return;
            }
            CameraActivityListView.this.getPresenter().e7(new Date(Utils.L(Long.valueOf(bVarN.getViewModelTimeStamp()), System.currentTimeMillis())));
        }
    }

    public CameraActivityListView(@NonNull Context context) {
        super(context);
        this.f12776k = false;
        this.f12779q = new a();
        this.f12780r = new b();
    }

    @Nullable
    private d A(List<fa.b> list) {
        fa.b bVar = list.get(list.size() - 1);
        if (!(bVar instanceof c)) {
            return null;
        }
        c cVar = (c) bVar;
        d dVar = new d();
        dVar.l(cVar.getId() + "view_more");
        dVar.k(cVar.getEventId() + "view_more");
        dVar.m(cVar.m());
        dVar.o(cVar.getViewModelTimeStamp() - 1);
        dVar.n(y());
        dVar.j(this.f12777o);
        return dVar;
    }

    private void E() {
        this.f12775i = (com.tplink.hellotp.features.kasacare.featurechecker.a) i.u().h().get(com.tplink.hellotp.features.kasacare.featurechecker.a.class);
    }

    private void setData(List<fa.b> list) {
        w();
        if (list == null || list.isEmpty()) {
            this.f12773f.setVisibility(0);
            this.f12772e.setVisibility(8);
            K();
        } else {
            this.f12773f.setVisibility(8);
            this.f12772e.setVisibility(0);
            this.f12774g.r(list);
            this.f12774g.notifyDataSetChanged();
        }
    }

    private void w() {
        this.f12776k = false;
        this.f12772e.setRefreshing(false);
        this.f12772e.getLoadMoreFooterView().setVisibility(8);
    }

    private boolean y() {
        DeviceContext deviceContext = this.f12777o;
        if (deviceContext == null) {
            return false;
        }
        return this.f12775i.c(deviceContext, "kasacare.v3.features.cloud-storage.v1");
    }

    public void B(ub.b bVar) {
        this.f12774g = new CameraActivityListAdapter(bVar);
        this.f12772e.addItemDecoration(new ActivityPaddingItemDecoration(m1.a.a(8.0f, getResources())));
        this.f12772e.setLayoutManager(new LinearLayoutManager(getContext(), 0, true));
        this.f12772e.setIAdapter(this.f12774g);
        this.f12772e.setOnRefreshListener(this.f12779q);
        this.f12772e.setOnLoadMoreListener(this.f12780r);
        this.f12772e.getLoadMoreFooterView().setVisibility(8);
        E();
    }

    @Override // ea.b
    public void Bd(List<fa.b> list, Date date) {
        if (list != null && !list.isEmpty()) {
            list.add(A(list));
        }
        setData(list);
    }

    public void G(DeviceContext deviceContext) {
        this.f12777o = deviceContext;
        if (getPresenter() != null) {
            getPresenter().j5();
            getPresenter().H(deviceContext);
            getPresenter().e7(DateTime.now().toDate());
        }
    }

    public void K() {
        if (y()) {
            this.f12778p.setText(p.camera_detail_activity_list_empty_text);
        } else {
            this.f12778p.setText(p.goto_subscribe_kasacare);
        }
    }

    @Override // ea.b
    public void Na(List<fa.b> list, Date date) {
        setData(list);
    }

    @Override // ea.b
    public void f5() {
        this.f12773f.setVisibility(0);
        this.f12772e.setVisibility(8);
        this.f12778p.setText(p.text_something_went_wrong);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setPresenter(i1());
        this.f12772e = (TPPaginationHorizontalRecyclerView) findViewById(u7.i.notification_list);
        this.f12773f = findViewById(u7.i.camera_activity_list_empty);
        this.f12778p = (TextView) findViewById(u7.i.empty_list_text);
    }

    @Override // ea.b
    public void s6(List<fa.b> list, Date date) {
        setData(list);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public tb.a td() {
        return new tb.b(zd0.a.r(), i.u().j().b());
    }

    public CameraActivityListView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12776k = false;
        this.f12779q = new a();
        this.f12780r = new b();
    }

    public CameraActivityListView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f12776k = false;
        this.f12779q = new a();
        this.f12780r = new b();
    }
}
