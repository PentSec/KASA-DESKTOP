package com.tplink.hellotp.features.device.detail.camera.videosummary;

import an.h;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.ui.x0;
import com.google.android.material.snackbar.Snackbar;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c;
import com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper;
import com.tplink.hellotp.features.device.camera.mediaplayer.CameraMediaData;
import com.tplink.hellotp.features.device.camera.mediaplayer.MediaPlayerActivity;
import com.tplink.hellotp.features.device.detail.camera.videosummary.cliplist.VideoSummaryClipListAdapter;
import com.tplink.hellotp.features.device.detail.camera.videosummary.cliplist.VideoSummaryClipModel;
import com.tplink.hellotp.features.device.detail.camera.videosummary.cliplist.VideoSummaryClipViewHolder;
import com.tplink.hellotp.features.device.detail.camera.videosummary.create.CreateSummaryComponentView;
import com.tplink.hellotp.features.featuretutorial.appfeature.AppFeatureTutorialActivity;
import com.tplink.hellotp.features.media.hls.HlsPlayerView;
import com.tplink.hellotp.ui.datepicker.HorizontalDatePicker;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.c0;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.listing.StringFilter;
import com.tplinkra.common.media.Media;
import com.tplinkra.common.media.Video;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.events.data.CameraEventData;
import en.a;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class VideoSummaryActivity extends AbstractMvpActivity<com.tplink.hellotp.features.device.detail.camera.videosummary.b, com.tplink.hellotp.features.device.detail.camera.videosummary.a> implements com.tplink.hellotp.features.device.detail.camera.videosummary.b, a.d {
    private static final String V2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public static final int f13360i2 = pn.a.a();

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private static final String f13361m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private static final String f13362n4;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private static final String f13363o4;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final String f13364p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private static final String f13365p3;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private static final String f13366v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private static final String f13367v3;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private static final String f13368x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final String f13369y2;
    private Long A;
    private VideoSummaryClipListAdapter B;
    private LinearLayoutManager H;
    private List<VideoSummaryClipModel> I;
    private RecyclerView.SmoothScroller L;
    private ic.c M;
    private Handler P;
    private View X;
    private String Y;
    private String Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private jh.a f13370b1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f13373k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private HlsPlayerView f13374o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f13375p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RecyclerView f13378q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SlidingUpPanelLayout f13379r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f13380s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ImageView f13381v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private HorizontalDatePicker f13383w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CreateSummaryComponentView f13384x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Date f13386y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f13388z;
    private boolean Q = false;
    private boolean W = false;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f13376p0 = false;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    View.OnTouchListener f13372i1 = new k();

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    View.OnTouchListener f13377p1 = new l();

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    VideoSummaryClipViewHolder.b f13382v1 = new m();

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    RecyclerView.OnScrollListener f13385x1 = new n();

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    x0.a f13387y1 = new a();
    private Runnable M1 = new b();
    private CreateSummaryComponentView.c V1 = new c();

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private c.a f13371b2 = new d();

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoSummaryActivity.this.pi();
            int iVh = VideoSummaryActivity.this.Vh(VideoSummaryActivity.this.f13374o.getCurrentPositionOnTimeline());
            if (iVh >= 0) {
                if (VideoSummaryActivity.this.ki(iVh)) {
                    VideoSummaryActivity.this.mi(iVh, true);
                    VideoSummaryActivity.this.qi(iVh);
                    r.f(VideoSummaryActivity.f13364p2, "Summary list: UI updates AdapterPosition --> " + iVh);
                }
                String str = VideoSummaryActivity.f13364p2;
                r.f(str, "*************************************** Summary list: refresh starts: ***************************************");
                r.f(str, "Summary list: refresh timeBar at time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.ENGLISH).format(Calendar.getInstance().getTime()));
                VideoSummaryActivity.this.oi(100);
            }
        }
    }

    class c implements CreateSummaryComponentView.c {
        c() {
        }

        @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.create.CreateSummaryComponentView.c
        public void a(String str, String str2, String str3) {
            VideoSummaryActivity.this.getPresenter().N4(str3, str, str2, 0L);
        }
    }

    class e implements h.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ an.c f13394a;

        e(an.c cVar) {
            this.f13394a = cVar;
        }

        @Override // an.h.c
        public void we() {
            an.c cVar = this.f13394a;
            if (cVar != null) {
                cVar.b(null);
            }
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoSummaryActivity.this.li();
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SlidingUpPanelLayout.PanelState panelState = VideoSummaryActivity.this.f13379r.getPanelState();
            SlidingUpPanelLayout.PanelState panelState2 = SlidingUpPanelLayout.PanelState.EXPANDED;
            if (panelState == panelState2) {
                VideoSummaryActivity.this.f13379r.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
            } else if (panelState == SlidingUpPanelLayout.PanelState.COLLAPSED) {
                VideoSummaryActivity.this.f13379r.setPanelState(panelState2);
            }
        }
    }

    class j extends LinearSmoothScroller {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f13400a;

        j(Context context) {
            super(context);
            this.f13400a = 100.0f;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected int getVerticalSnapPreference() {
            return -1;
        }
    }

    class k implements View.OnTouchListener {
        k() {
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouch(android.view.View r3, android.view.MotionEvent r4) {
            /*
                r2 = this;
                int r3 = r4.getAction()
                r4 = 0
                r0 = 1
                if (r3 == 0) goto L1b
                if (r3 == r0) goto Le
                r1 = 2
                if (r3 == r1) goto L1b
                goto L25
            Le:
                com.tplink.hellotp.features.device.detail.camera.videosummary.VideoSummaryActivity r3 = com.tplink.hellotp.features.device.detail.camera.videosummary.VideoSummaryActivity.this
                r0 = 1000(0x3e8, float:1.401E-42)
                com.tplink.hellotp.features.device.detail.camera.videosummary.VideoSummaryActivity.Qh(r3, r0)
                com.tplink.hellotp.features.device.detail.camera.videosummary.VideoSummaryActivity r3 = com.tplink.hellotp.features.device.detail.camera.videosummary.VideoSummaryActivity.this
                com.tplink.hellotp.features.device.detail.camera.videosummary.VideoSummaryActivity.wh(r3, r4)
                goto L25
            L1b:
                com.tplink.hellotp.features.device.detail.camera.videosummary.VideoSummaryActivity r3 = com.tplink.hellotp.features.device.detail.camera.videosummary.VideoSummaryActivity.this
                com.tplink.hellotp.features.device.detail.camera.videosummary.VideoSummaryActivity.Mh(r3)
                com.tplink.hellotp.features.device.detail.camera.videosummary.VideoSummaryActivity r3 = com.tplink.hellotp.features.device.detail.camera.videosummary.VideoSummaryActivity.this
                com.tplink.hellotp.features.device.detail.camera.videosummary.VideoSummaryActivity.wh(r3, r0)
            L25:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.camera.videosummary.VideoSummaryActivity.k.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    class l implements View.OnTouchListener {
        l() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class m implements VideoSummaryClipViewHolder.b {
        m() {
        }

        @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.cliplist.VideoSummaryClipViewHolder.b
        public void a(Activity activity) {
            Video video;
            VideoSummaryActivity.this.pi();
            VideoSummaryActivity videoSummaryActivity = VideoSummaryActivity.this;
            videoSummaryActivity.A = Long.valueOf(videoSummaryActivity.f13374o.getCurrentPositionOnTimeline());
            VideoSummaryActivity.this.f13374o.k2();
            SimpleEvent event = activity.getEvent();
            if ((event.getData() instanceof CameraEventData) && (video = ((CameraEventData) event.getData()).getVideo()) != null && Media.Status.ready == video.getStatus()) {
                zd0.a aVarS = zd0.a.s(VideoSummaryActivity.this.getApplicationContext());
                Video videoBuild = Video.builder().streamUrl(ActivityEventHelper.a(video.getStreamUrl(), aVarS.Y())).url(ActivityEventHelper.a(video.getUrl(), aVarS.Y())).build();
                DeviceContextImpl device = activity.getDevice();
                VideoSummaryActivity.this.ni(CameraMediaData.a().k(device.getDeviceAlias()).l(device.getDeviceId()).j(activity.getId()).m(activity.getEvent().getId()).q(videoBuild).p(ActivityEventHelper.c(activity)).i());
            }
        }
    }

    class n extends RecyclerView.OnScrollListener {
        n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            super.onScrollStateChanged(recyclerView, i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            super.onScrolled(recyclerView, i11, i12);
            if (VideoSummaryActivity.this.Q) {
                int iFindFirstVisibleItemPosition = VideoSummaryActivity.this.H.findFirstVisibleItemPosition();
                VideoSummaryActivity.this.qi(iFindFirstVisibleItemPosition);
                VideoSummaryActivity.this.ii(iFindFirstVisibleItemPosition);
            }
        }
    }

    static {
        String simpleName = VideoSummaryActivity.class.getSimpleName();
        f13364p2 = simpleName;
        f13366v2 = simpleName + " _EXTRA_KEY_DEVICE_ID";
        f13368x2 = simpleName + " EXTRA_KEY_CURRENT_SELECTED_DATE";
        f13369y2 = simpleName + "EXTRA_KEY_LAST_POSITION_ON_TIME_BAR";
        V2 = simpleName + "EXTRA_KEY_VIDEO_SUMMARY_MEDIA_URI";
        f13365p3 = simpleName + "EXTRA_KEY_VIDEO_SUMMARY_DOWNLOAD_URI";
        f13367v3 = simpleName + "EXTRA_KEY_VIDEO_SUMMARY_EVENT_ID";
        f13361m4 = simpleName + "EXTRA_KEY_VIEW_MODELS";
        f13362n4 = simpleName + "EXTRA_KEY_IS_CHANGING_CONFIGURATIONS";
        f13363o4 = simpleName + "TAG_PROGRESS_DIALOG";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0(boolean z11) {
        if (this.f10593e) {
            if (z11) {
                ln.b.b(this, f13363o4);
            } else {
                ln.b.g(this, f13363o4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sh() {
        Date date;
        DeviceContext deviceContext;
        if (TextUtils.isEmpty(this.Y) || (date = this.f13386y) == null || (deviceContext = this.f13373k) == null) {
            return;
        }
        if (com.tplink.hellotp.util.f.INSTANCE.a(this, this.Y, this.M.f(deviceContext, date, this.Y))) {
            return;
        }
        b(getString(p.clip_download_failed_error));
    }

    private void Th(boolean z11) {
        this.f13376p0 = z11;
        View view = this.X;
        if (view != null) {
            if (z11) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(0.2f);
            }
        }
    }

    private void Uh() {
        if (getIntent() != null) {
            x7.i iVarU = x7.i.u();
            String stringExtra = getIntent().getStringExtra(f13366v2);
            if (!TextUtils.isEmpty(stringExtra)) {
                this.f13373k = iVarU.c().z(stringExtra);
            }
            Long lValueOf = Long.valueOf(getIntent().getLongExtra(f13368x2, -1L));
            if (lValueOf.longValue() > 0) {
                this.f13386y = new Date(lValueOf.longValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Vh(long j11) {
        return this.M.b(j11, this.I);
    }

    @Nullable
    private Long Wh(int i11) {
        return this.M.e(i11, this.I);
    }

    private static StringFilter Xh(DeviceContext deviceContext) {
        StringFilter stringFilter = new StringFilter();
        stringFilter.setKey("device.deviceId");
        stringFilter.setEq(deviceContext.getDeviceId());
        return stringFilter;
    }

    private void Yh() {
        if (getResources().getConfiguration().orientation == 2) {
            a0.j(getWindow().getDecorView());
        } else {
            a0.m(getWindow().getDecorView());
        }
        supportPostponeEnterTransition();
    }

    private void Zh() {
        Uh();
        if (this.f13373k == null) {
            return;
        }
        jh.a aVar = (jh.a) this.f10589a.h().get(jh.a.class);
        this.f13370b1 = aVar;
        if (!aVar.c(EventConstants.Device.NAME_VIDEO_SUMMARY).booleanValue()) {
            AppFeatureTutorialActivity.Ih(this, this.f13373k, EventConstants.Device.NAME_VIDEO_SUMMARY, f13360i2);
        }
        ci();
        ei();
        bi();
        fi();
        di();
    }

    private void ai() {
        CreateSummaryComponentView createSummaryComponentView = this.f13384x;
        if (createSummaryComponentView == null) {
            return;
        }
        createSummaryComponentView.setDeviceContext(this.f13373k);
        this.f13384x.setCreateVideoSummaryListener(this.V1);
        this.f13384x.setCurrentSelectedDate(this.f13386y);
        this.f13384x.y();
        this.f13384x.setVisibility(0);
    }

    private void b(String str) {
        HlsPlayerView hlsPlayerView;
        if (!this.f10593e || (hlsPlayerView = this.f13374o) == null) {
            return;
        }
        Snackbar.make(hlsPlayerView, str, -1).show();
    }

    private void bi() {
        HorizontalDatePicker horizontalDatePicker = this.f13383w;
        if (horizontalDatePicker == null) {
            return;
        }
        horizontalDatePicker.setCurrentSelectDate(this.f13386y);
        this.f13383w.setDatePickerSelectListener(new i());
        if (this.f13386y != null) {
            this.f13380s.setText(jn.b.b(getResources(), this.f13386y));
        }
    }

    private void ci() {
        TextView textView = this.f13375p;
        if (textView != null) {
            textView.setText(this.f13373k.getDeviceAlias());
        }
    }

    private void di() {
        View view = this.X;
        if (view == null) {
            return;
        }
        view.setOnClickListener(new f());
    }

    private void ei() {
        TextView textView = this.f13380s;
        if (textView == null || this.f13379r == null) {
            return;
        }
        textView.setOnClickListener(new g());
        this.f13379r.o(new h());
    }

    private void fi() {
        if (this.f13378q == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.I = arrayList;
        VideoSummaryClipListAdapter videoSummaryClipListAdapter = new VideoSummaryClipListAdapter(arrayList);
        this.B = videoSummaryClipListAdapter;
        this.f13378q.setAdapter(videoSummaryClipListAdapter);
        this.B.r(this.f13382v1);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.H = linearLayoutManager;
        this.f13378q.setLayoutManager(linearLayoutManager);
        en.a.f(this.f13378q).g(this);
        this.f13378q.addOnScrollListener(this.f13385x1);
        this.L = new j(this);
        this.f13374o.n1(this.f13387y1);
    }

    private void gi(Intent intent) {
        if (MediaPlayerActivity.xh(intent)) {
            String stringExtra = intent.getStringExtra(MediaPlayerActivity.f12656w);
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            this.B.s(stringExtra);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hi(an.c cVar) {
        an.h.a(this, getResources().getString(p.alert_external_storage_allow_permission_title), getResources().getString(p.alert_external_storage_allow_permission_download_video_message), new e(cVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ii(int i11) {
        Long lWh = Wh(i11);
        if (lWh == null) {
            return;
        }
        this.f13374o.U1(lWh);
    }

    private boolean ji() {
        List<VideoSummaryClipModel> list = this.I;
        if (list != null && list.isEmpty()) {
            return true;
        }
        List<VideoSummaryClipModel> list2 = this.I;
        if (list2 != null) {
            return VideoSummaryClipModel.isViewModelListInEmptyState(list2);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ki(int i11) {
        VideoSummaryClipListAdapter videoSummaryClipListAdapter = this.B;
        return (videoSummaryClipListAdapter == null || videoSummaryClipListAdapter.m() == i11) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void li() {
        if (this.f10593e && this.f13376p0) {
            new com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c(this, this.f13371b2, false, true).f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mi(int i11, boolean z11) {
        try {
            LinearLayoutManager linearLayoutManager = this.H;
            if (linearLayoutManager == null) {
                return;
            }
            if (z11) {
                this.L.setTargetPosition(i11);
                this.H.startSmoothScroll(this.L);
            } else {
                linearLayoutManager.scrollToPositionWithOffset(i11, 0);
            }
        } catch (IllegalArgumentException e11) {
            r.b(f13364p2, e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ni(CameraMediaData cameraMediaData) {
        startActivityForResult(MediaPlayerActivity.Ch(this, cameraMediaData, Xh(this.f13373k)), MediaPlayerActivity.f12657x);
        this.W = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oi(int i11) {
        this.P.postDelayed(this.M1, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pi() {
        this.P.removeCallbacks(this.M1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qi(int i11) {
        VideoSummaryClipListAdapter videoSummaryClipListAdapter = this.B;
        if (videoSummaryClipListAdapter != null) {
            videoSummaryClipListAdapter.q(i11);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.b
    public void F() {
        M0(false);
        a0.o(this);
        b(getString(p.clip_share_failed_error));
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.b
    public void I7(List<Activity> list) {
        List<VideoSummaryClipModel> list2 = this.I;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        for (Activity activity : list) {
            for (VideoSummaryClipModel videoSummaryClipModel : this.I) {
                if (videoSummaryClipModel.getActivityEvent() == null && !TextUtils.isEmpty(videoSummaryClipModel.getEventId()) && activity.getEvent() != null && videoSummaryClipModel.getEventId().equals(activity.getEvent().getId())) {
                    videoSummaryClipModel.setActivityEvent(activity);
                }
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: Rh, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.camera.videosummary.a i1() {
        zd0.a aVarS = zd0.a.s(this);
        da.b bVarB = this.f10589a.j().b();
        this.M = new ic.c();
        return new com.tplink.hellotp.features.device.detail.camera.videosummary.c(aVarS, bVarB, this.M);
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        mi(i11, true);
        qi(i11);
        ii(i11);
        pi();
        oi(1000);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.b
    public void Yf() {
        HlsPlayerView hlsPlayerView = this.f13374o;
        if (hlsPlayerView != null) {
            hlsPlayerView.setVisibility(4);
        }
        CreateSummaryComponentView createSummaryComponentView = this.f13384x;
        if (createSummaryComponentView != null) {
            createSummaryComponentView.setVisibility(0);
            this.f13384x.E();
        }
        Th(false);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.b
    public void c7() {
        HlsPlayerView hlsPlayerView = this.f13374o;
        if (hlsPlayerView != null) {
            hlsPlayerView.setVisibility(4);
        }
        ai();
        Th(false);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.b
    public void id() {
        HlsPlayerView hlsPlayerView = this.f13374o;
        if (hlsPlayerView != null) {
            hlsPlayerView.setVisibility(8);
        }
        CreateSummaryComponentView createSummaryComponentView = this.f13384x;
        if (createSummaryComponentView != null) {
            createSummaryComponentView.setVisibility(0);
            this.f13384x.A();
        }
        Th(false);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.b
    public void oe(String str, String str2, String str3) {
        if (this.f13374o == null || TextUtils.isEmpty(str2)) {
            return;
        }
        CreateSummaryComponentView createSummaryComponentView = this.f13384x;
        if (createSummaryComponentView != null) {
            createSummaryComponentView.setVisibility(4);
        }
        this.f13374o.setVisibility(0);
        this.f13374o.i2(str2);
        this.f13388z = str2;
        this.Y = str3;
        this.Z = str;
        Th(true);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == f13360i2 && i12 == -1) {
            this.f13370b1.d(EventConstants.Device.NAME_VIDEO_SUMMARY);
        }
        if (i12 == -1 && i11 == MediaPlayerActivity.f12657x && intent != null) {
            gi(intent);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        r.a(f13364p2, "VideoSummary: Activity onCreate()");
        super.onCreate(bundle);
        setContentView(u7.j.activity_video_summary);
        this.P = new Handler();
        this.f13374o = (HlsPlayerView) findViewById(u7.i.hls_player_view);
        this.f13375p = (TextView) findViewById(u7.i.tv_device_alias);
        this.f13378q = (RecyclerView) findViewById(u7.i.list_summary_clip);
        this.f13379r = (SlidingUpPanelLayout) findViewById(u7.i.sliding_layout);
        this.f13380s = (TextView) findViewById(u7.i.date_picker_title_view);
        this.f13381v = (ImageView) findViewById(u7.i.control_handle);
        this.f13383w = (HorizontalDatePicker) findViewById(u7.i.view_video_summary_date_picker);
        this.f13384x = (CreateSummaryComponentView) findViewById(u7.i.create_summary_view);
        this.X = findViewById(u7.i.iv_more_options);
        this.f13386y = new Date();
        if (bundle != null) {
            this.f13386y = new Date(bundle.getLong(f13368x2));
        }
        Zh();
        Yh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        HlsPlayerView hlsPlayerView;
        String str = f13364p2;
        r.a(str, "VideoSummary: Activity onDestroy()");
        pi();
        if (!isChangingConfigurations() && (hlsPlayerView = this.f13374o) != null) {
            hlsPlayerView.k2();
            r.a(str, "VideoSummary: Activity onDestroy() terminate hls player.");
        }
        super.onDestroy();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        r.a(f13364p2, "VideoSummary: Activity onResume()");
        super.onResume();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String str = f13362n4;
            if (extras.containsKey(str)) {
                boolean z11 = extras.getBoolean(str);
                String str2 = V2;
                if (extras.containsKey(str2)) {
                    String str3 = f13369y2;
                    if (extras.containsKey(str3)) {
                        this.f13388z = extras.getString(str2);
                        this.Y = extras.getString(f13365p3);
                        this.Z = extras.getString(f13367v3);
                        this.A = Long.valueOf(extras.getLong(str3));
                        this.f13374o.i2(this.f13388z);
                        this.f13374o.U1(this.A);
                    }
                }
                if (z11) {
                    String str4 = f13361m4;
                    if (extras.containsKey(str4)) {
                        List<VideoSummaryClipModel> list = (List) extras.getSerializable(str4);
                        this.I = list;
                        zd(list);
                        Th(true);
                    }
                }
                int iVh = Vh(this.A.longValue());
                if (iVh >= 0) {
                    mi(iVh, false);
                    qi(iVh);
                }
            }
        }
        if (ji()) {
            getPresenter().B2(this.f13373k, this.f13386y);
        }
        oi(100);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putLong(f13368x2, this.f13386y.getTime());
        super.onSaveInstanceState(bundle);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        String str;
        r.a(f13364p2, "VideoSummary: Activity onStop()");
        super.onStop();
        pi();
        Bundle bundle = new Bundle();
        boolean zIsChangingConfigurations = isChangingConfigurations();
        if (zIsChangingConfigurations) {
            this.A = Long.valueOf(this.f13374o.getCurrentPositionOnTimeline());
        } else if (!this.W) {
            this.A = Long.valueOf(this.f13374o.getCurrentPositionOnTimeline());
            this.f13374o.S1();
        }
        this.W = false;
        if (this.f13374o != null && (str = this.f13388z) != null && this.A != null) {
            bundle.putString(V2, str);
            bundle.putString(f13365p3, this.Y);
            bundle.putString(f13367v3, this.Z);
            bundle.putLong(f13369y2, this.A.longValue());
        }
        bundle.putBoolean(f13362n4, zIsChangingConfigurations);
        bundle.putSerializable(f13361m4, (Serializable) this.I);
        getIntent().putExtras(bundle);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.b
    public void p6(List<VideoSummaryClipModel> list) {
        if (this.B == null) {
            return;
        }
        this.f13378q.setVisibility(0);
        this.I = list;
        this.B.p(list);
        this.f13378q.setOnTouchListener(this.f13377p1);
        pi();
        setRequestedOrientation(1);
        Th(false);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.b
    public void s(String str) {
        M0(false);
        a0.o(this);
        startActivity(Intent.createChooser(c0.c(str), getString(p.share_sheet_title)));
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.b
    public void yc() {
        HlsPlayerView hlsPlayerView = this.f13374o;
        if (hlsPlayerView != null) {
            hlsPlayerView.setVisibility(4);
        }
        CreateSummaryComponentView createSummaryComponentView = this.f13384x;
        if (createSummaryComponentView != null) {
            createSummaryComponentView.setVisibility(0);
            this.f13384x.B();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.b
    public void zd(List<VideoSummaryClipModel> list) {
        if (this.B == null) {
            return;
        }
        this.f13378q.setVisibility(0);
        this.I = list;
        this.B.p(list);
        this.f13378q.setOnTouchListener(this.f13372i1);
        oi(100);
        setRequestedOrientation(-1);
    }

    class i implements HorizontalDatePicker.c {
        i() {
        }

        @Override // com.tplink.hellotp.ui.datepicker.HorizontalDatePicker.c
        public void S1(Date date) {
            VideoSummaryActivity.this.f13379r.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
            VideoSummaryActivity.this.f13380s.setText(jn.b.b(VideoSummaryActivity.this.getResources(), date));
            VideoSummaryActivity.this.f13374o.U1(0L);
            VideoSummaryActivity.this.pi();
            VideoSummaryActivity.this.f13384x.G();
            VideoSummaryActivity.this.getPresenter().B2(VideoSummaryActivity.this.f13373k, date);
            VideoSummaryActivity.this.f13386y = date;
        }

        @Override // com.tplink.hellotp.ui.datepicker.HorizontalDatePicker.c
        public void W1(Date date) {
        }
    }

    class d implements c.a {

        class a extends an.c {
            a() {
            }

            @Override // an.c
            public void b(an.b bVar) {
                super.b(bVar);
                VideoSummaryActivity.this.Sh();
            }
        }

        d() {
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c.a
        public void b() {
            if (an.h.c(VideoSummaryActivity.this)) {
                VideoSummaryActivity.this.Sh();
            } else {
                VideoSummaryActivity.this.hi(new a());
            }
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c.a
        public void d() {
            if (TextUtils.isEmpty(VideoSummaryActivity.this.Z)) {
                return;
            }
            VideoSummaryActivity.this.M0(true);
            a0.l(VideoSummaryActivity.this);
            VideoSummaryActivity.this.getPresenter().Q6(VideoSummaryActivity.this.Z);
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c.a
        public void a() {
        }

        @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.c.a
        public void c() {
        }
    }

    class a implements x0.a {
        a() {
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void C(x0 x0Var, long j11) {
            VideoSummaryActivity.this.Q = false;
            VideoSummaryActivity.this.pi();
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void d(x0 x0Var, long j11, boolean z11) {
            int iVh = VideoSummaryActivity.this.Vh(j11);
            if (iVh >= 0) {
                VideoSummaryActivity.this.mi(iVh, true);
                VideoSummaryActivity.this.qi(iVh);
                VideoSummaryActivity.this.oi(100);
            }
        }

        @Override // com.google.android.exoplayer2.ui.x0.a
        public void B(x0 x0Var, long j11) {
        }
    }

    class h implements SlidingUpPanelLayout.d {
        h() {
        }

        @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.d
        public void a(View view, SlidingUpPanelLayout.PanelState panelState, SlidingUpPanelLayout.PanelState panelState2) {
            if (panelState2 == SlidingUpPanelLayout.PanelState.EXPANDED) {
                VideoSummaryActivity.this.f13381v.setImageResource(u7.h.ic_video_summary_date_picker_collapse);
            }
            if (panelState2 == SlidingUpPanelLayout.PanelState.COLLAPSED) {
                VideoSummaryActivity.this.f13381v.setImageResource(u7.h.ic_video_summary_date_picker_expand);
            }
            VideoSummaryActivity.this.f13379r.requestLayout();
        }

        @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.d
        public void onPanelSlide(View view, float f11) {
        }
    }
}
