package com.tplink.hellotp.features.device.detail.camera.cvr.eventlist;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.data.cvr.CVRSnapshotRepositoryImpl;
import com.tplink.hellotp.domain.cvr.snapshot.snapshotdownloader.SnapshotDownloader;
import com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.db.android.model.Location;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import en.a;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import u7.p;

/* JADX INFO: compiled from: CVREventListComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u00042\u00020\u00052\u00020\u0006B\u0013\b\u0016\u0012\b\u0010n\u001a\u0004\u0018\u00010m¢\u0006\u0004\bo\u0010pB\u001d\b\u0016\u0012\b\u0010n\u001a\u0004\u0018\u00010m\u0012\b\u0010r\u001a\u0004\u0018\u00010q¢\u0006\u0004\bo\u0010sB%\b\u0016\u0012\b\u0010n\u001a\u0004\u0018\u00010m\u0012\b\u0010r\u001a\u0004\u0018\u00010q\u0012\u0006\u0010t\u001a\u00020'¢\u0006\u0004\bo\u0010uJ\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\tH\u0002J\b\u0010\u0012\u001a\u00020\tH\u0014J\u001e\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\u0016\u0010\u001e\u001a\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u001e\u0010\"\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0007J\u0010\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u000fH\u0016J$\u0010+\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016J\u0010\u0010.\u001a\u00020\t2\u0006\u0010-\u001a\u00020,H\u0016J\u0018\u00101\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00100\u001a\u00020/H\u0016J\u0010\u00104\u001a\u00020\t2\u0006\u00103\u001a\u000202H\u0016J\u0016\u00105\u001a\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u000e\u00107\u001a\u00020\t2\u0006\u00106\u001a\u00020\rJ\u0012\u0010:\u001a\u00020\u00072\b\u00109\u001a\u0004\u0018\u000108H\u0016J\u0010\u0010=\u001a\u00020\t2\b\u0010<\u001a\u0004\u0018\u00010;R\u0018\u0010@\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010P\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010U\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010TR$\u0010]\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR \u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020/0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010!\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010l¨\u0006v"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventListComponentView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpConstraintLayout;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/c;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/b;", "Len/a$d;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/h;", "", "loading", "Lpf0/j;", "M", "emptyList", "K", "", "timestamp", "", "B", "N", "onFinishInflate", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lzd0/a;", "appConfig", ExifInterface.LONGITUDE_EAST, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/a;", "viewModels", "c2", "Ljava/util/Date;", "date", "resumeFromLandscape", "G", "string", "a", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "position", "Landroid/view/View;", "v", "W9", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onStop", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/i;", "downloadImageHandler", "k", "Lr8/b;", StreamControlType.RESPONSE, "T0", "Y3", "currentPlayTime", "setCurrentPlayTime", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "Ljava/util/TimeZone;", Location.TIMEZONE, AbstractSmartDevice.setTimeZone, "d", "Landroidx/recyclerview/widget/RecyclerView;", "clipsList", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventListAdapter;", "e", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventListAdapter;", "getAdapter", "()Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventListAdapter;", "setAdapter", "(Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventListAdapter;)V", "adapter", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/g;", "f", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/g;", "getEventCVREventListViewListener", "()Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/g;", "setEventCVREventListViewListener", "(Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/g;)V", "eventCVREventListViewListener", "g", "Ljava/util/List;", "i", "Landroid/view/View;", "emptyView", "loadingView", "o", "Ljava/util/Date;", "getCurrentDate", "()Ljava/util/Date;", "setCurrentDate", "(Ljava/util/Date;)V", "currentDate", "Lcom/tplink/hellotp/data/cvr/a;", "p", "Lcom/tplink/hellotp/data/cvr/a;", "snapshotRepository", "q", "Lcom/tplinkra/iot/devices/DeviceContext;", "", "r", "Ljava/util/Map;", "downloadImageHandlerMap", "Lq8/a;", "s", "Lq8/a;", "downloadSnapInteractor", "Z", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CVREventListComponentView extends AbstractMvpConstraintLayout<c, b> implements c, a.d, DefaultLifecycleObserver, h {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private RecyclerView clipsList;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public CVREventListAdapter adapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private g eventCVREventListViewListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<CVREventItemViewModel> viewModels;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private View emptyView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private View loadingView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private Date currentDate;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.data.cvr.a snapshotRepository;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Map<String, i> downloadImageHandlerMap;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private q8.a downloadSnapInteractor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean resumeFromLandscape;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f12983w = new LinkedHashMap();

    public CVREventListComponentView(Context context) {
        super(context);
        this.viewModels = r.i();
        this.downloadImageHandlerMap = new LinkedHashMap();
    }

    private final String B(long timestamp) {
        StringBuilder sb2 = new StringBuilder();
        DeviceContext deviceContext = this.deviceContext;
        sb2.append(deviceContext != null ? deviceContext.getDeviceId() : null);
        sb2.append('_');
        sb2.append(timestamp);
        return sb2.toString();
    }

    private final void K(boolean z11) {
        if (z11) {
            RecyclerView recyclerView = this.clipsList;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            View view = this.emptyView;
            if (view != null) {
                view.setVisibility(0);
            }
            N();
            return;
        }
        RecyclerView recyclerView2 = this.clipsList;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        View view2 = this.emptyView;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    private final void M(boolean z11) {
        if (z11) {
            RecyclerView recyclerView = this.clipsList;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            View view = this.emptyView;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.loadingView;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(0);
            return;
        }
        RecyclerView recyclerView2 = this.clipsList;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        View view3 = this.emptyView;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.loadingView;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(8);
    }

    private final void N() {
        String string = getResources().getString(p.camera_cvr_no_events_on_this_day_text);
        j.g(string, "resources.getString(R.st…_events_on_this_day_text)");
        a(string);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public b i1() {
        zd0.a appConfig = zd0.a.s(getContext());
        j.g(appConfig, "appConfig");
        return new CVREventListPresenter(appConfig, this.downloadSnapInteractor);
    }

    public final void E(DeviceContext deviceContext, Lifecycle lifecycle, zd0.a appConfig) {
        j.h(deviceContext, "deviceContext");
        j.h(lifecycle, "lifecycle");
        j.h(appConfig, "appConfig");
        this.deviceContext = deviceContext;
        lifecycle.addObserver(this);
        setAdapter(new CVREventListAdapter(this));
        RecyclerView recyclerView = this.clipsList;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
        }
        SnapshotDownloader snapshotDownloader = new SnapshotDownloader(appConfig);
        lifecycle.addObserver(snapshotDownloader);
        CVRSnapshotRepositoryImpl.Companion aVar = CVRSnapshotRepositoryImpl.INSTANCE;
        Context context = getContext();
        j.g(context, "context");
        CVRSnapshotRepositoryImpl cVRSnapshotRepositoryImpl = new CVRSnapshotRepositoryImpl(snapshotDownloader, aVar.a(context));
        this.snapshotRepository = cVRSnapshotRepositoryImpl;
        this.downloadSnapInteractor = new q8.b(cVRSnapshotRepositoryImpl);
        this.f22605a = td();
    }

    public final void G(DeviceContext deviceContext, Date date, boolean z11) {
        j.h(deviceContext, "deviceContext");
        j.h(date, "date");
        M(true);
        b bVar = (b) this.f22605a;
        if (bVar != null) {
            bVar.V3(deviceContext, date);
        }
        this.currentDate = date;
        this.resumeFromLandscape = z11;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.c
    public void T0(r8.b response) {
        j.h(response, "response");
        Long timestamp = response.getTimestamp();
        if (timestamp != null) {
            long jLongValue = timestamp.longValue();
            i iVar = this.downloadImageHandlerMap.get(B(jLongValue));
            if (iVar != null) {
                iVar.T0(response);
                this.downloadImageHandlerMap.remove(B(jLongValue));
            }
        }
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        g gVar = this.eventCVREventListViewListener;
        if (gVar == null || i11 < 0 || i11 >= this.viewModels.size()) {
            return;
        }
        gVar.c3(this.viewModels.get(i11).getStartTime());
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.c
    public void Y3(List<CVREventItemViewModel> viewModels) {
        j.h(viewModels, "viewModels");
        this.viewModels = viewModels;
        List<CVREventItemViewModel> list = viewModels;
        if (!list.isEmpty()) {
            getAdapter().submitList(CollectionsKt___CollectionsKt.q0(list));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.c
    public void a(String string) {
        j.h(string, "string");
        Snackbar.make(this, string, -1).show();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.c
    public void c2(List<CVREventItemViewModel> viewModels) {
        j.h(viewModels, "viewModels");
        this.viewModels = viewModels;
        M(false);
        getAdapter().submitList(CollectionsKt___CollectionsKt.q0(viewModels));
        if (this.resumeFromLandscape) {
            return;
        }
        K(viewModels.isEmpty());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        g gVar;
        if (ev2 != null && (gVar = this.eventCVREventListViewListener) != null) {
            gVar.s8(ev2);
        }
        return super.dispatchTouchEvent(ev2);
    }

    public final CVREventListAdapter getAdapter() {
        CVREventListAdapter cVREventListAdapter = this.adapter;
        if (cVREventListAdapter != null) {
            return cVREventListAdapter;
        }
        j.y("adapter");
        return null;
    }

    public final Date getCurrentDate() {
        return this.currentDate;
    }

    public final g getEventCVREventListViewListener() {
        return this.eventCVREventListViewListener;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.h
    public void k(long j11, i downloadImageHandler) {
        j.h(downloadImageHandler, "downloadImageHandler");
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            getPresenter().Q2(deviceContext, j11);
            this.downloadImageHandlerMap.put(B(j11), downloadImageHandler);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.clipsList = (RecyclerView) y(u7.i.clip_list);
        this.emptyView = y(u7.i.empty_view);
        this.loadingView = y(u7.i.loading_view);
        RecyclerView recyclerView = this.clipsList;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        en.a.f(this.clipsList).g(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner owner) {
        j.h(owner, "owner");
        this.downloadImageHandlerMap.clear();
    }

    public final void setAdapter(CVREventListAdapter cVREventListAdapter) {
        j.h(cVREventListAdapter, "<set-?>");
        this.adapter = cVREventListAdapter;
    }

    public final void setCurrentDate(Date date) {
        this.currentDate = date;
    }

    public final void setCurrentPlayTime(long j11) {
        getPresenter().C4(j11, this.viewModels);
    }

    public final void setEventCVREventListViewListener(g gVar) {
        this.eventCVREventListViewListener = gVar;
    }

    public final void setTimeZone(TimeZone timeZone) {
        if (timeZone != null) {
            getAdapter().o(timeZone);
        }
    }

    public View y(int i11) {
        Map<Integer, View> map = this.f12983w;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    public CVREventListComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.viewModels = r.i();
        this.downloadImageHandlerMap = new LinkedHashMap();
    }

    public CVREventListComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.viewModels = r.i();
        this.downloadImageHandlerMap = new LinkedHashMap();
    }
}
