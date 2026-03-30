package com.tplink.iot.view.cloudvideo;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.tplink.iot.widget.calendar.TPCalendarView;
import com.tplink.iot.widget.playerview.TPExoPlayerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;

/* JADX INFO: loaded from: classes5.dex */
public class VideoPlayerFragment_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private VideoPlayerFragment f49649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f49650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f49651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f49652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f49653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f49654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f49655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f49656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f49657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f49658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f49659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f49660m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f49661n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f49662o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f49663p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f49664q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f49665r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f49666s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f49667t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f49668u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f49669v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f49670w;

    class a extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49671c;

        a(VideoPlayerFragment videoPlayerFragment) {
            this.f49671c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49671c.mute();
        }
    }

    class b extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49673c;

        b(VideoPlayerFragment videoPlayerFragment) {
            this.f49673c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49673c.capture();
        }
    }

    class c extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49675c;

        c(VideoPlayerFragment videoPlayerFragment) {
            this.f49675c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49675c.topFilter();
        }
    }

    class d extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49677c;

        d(VideoPlayerFragment videoPlayerFragment) {
            this.f49677c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49677c.fullFilter();
        }
    }

    class e extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49679c;

        e(VideoPlayerFragment videoPlayerFragment) {
            this.f49679c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49679c.hideVideoList();
        }
    }

    class f extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49681c;

        f(VideoPlayerFragment videoPlayerFragment) {
            this.f49681c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) throws Throwable {
            this.f49681c.reload();
        }
    }

    class g extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49683c;

        g(VideoPlayerFragment videoPlayerFragment) {
            this.f49683c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49683c.hideVideoList();
        }
    }

    class h extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49685c;

        h(VideoPlayerFragment videoPlayerFragment) {
            this.f49685c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49685c.hideVideoList();
        }
    }

    class i extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49687c;

        i(VideoPlayerFragment videoPlayerFragment) {
            this.f49687c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49687c.doBack();
        }
    }

    class j extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49689c;

        j(VideoPlayerFragment videoPlayerFragment) {
            this.f49689c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49689c.topBack();
        }
    }

    class k extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49691c;

        k(VideoPlayerFragment videoPlayerFragment) {
            this.f49691c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49691c.capture();
        }
    }

    class l extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49693c;

        l(VideoPlayerFragment videoPlayerFragment) {
            this.f49693c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49693c.topClose();
        }
    }

    class m extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49695c;

        m(VideoPlayerFragment videoPlayerFragment) {
            this.f49695c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49695c.topEdit();
        }
    }

    class n extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49697c;

        n(VideoPlayerFragment videoPlayerFragment) {
            this.f49697c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49697c.mute();
        }
    }

    class o extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49699c;

        o(VideoPlayerFragment videoPlayerFragment) {
            this.f49699c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49699c.download();
        }
    }

    class p extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49701c;

        p(VideoPlayerFragment videoPlayerFragment) {
            this.f49701c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49701c.showVideoList();
        }
    }

    class q extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49703c;

        q(VideoPlayerFragment videoPlayerFragment) {
            this.f49703c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49703c.download();
        }
    }

    class r extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49705c;

        r(VideoPlayerFragment videoPlayerFragment) {
            this.f49705c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49705c.shareCloudVideo();
        }
    }

    class s extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49707c;

        s(VideoPlayerFragment videoPlayerFragment) {
            this.f49707c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49707c.shareCloudVideo();
        }
    }

    class t extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49709c;

        t(VideoPlayerFragment videoPlayerFragment) {
            this.f49709c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49709c.deleteCloudVideo();
        }
    }

    class u extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ VideoPlayerFragment f49711c;

        u(VideoPlayerFragment videoPlayerFragment) {
            this.f49711c = videoPlayerFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f49711c.deleteCloudVideo();
        }
    }

    @UiThread
    public VideoPlayerFragment_ViewBinding(VideoPlayerFragment videoPlayerFragment, View view) {
        this.f49649b = videoPlayerFragment;
        videoPlayerFragment.mPlayerView = (TPExoPlayerView) b.c.d(view, R.id.cloud_video_view, "field 'mPlayerView'", TPExoPlayerView.class);
        View viewC = b.c.c(view, R.id.iv_capture, "field 'mCaptureIv' and method 'capture'");
        videoPlayerFragment.mCaptureIv = (ImageView) b.c.b(viewC, R.id.iv_capture, "field 'mCaptureIv'", ImageView.class);
        this.f49650c = viewC;
        viewC.setOnClickListener(new k(videoPlayerFragment));
        View viewC2 = b.c.c(view, R.id.iv_mute, "field 'mMuteIv' and method 'mute'");
        videoPlayerFragment.mMuteIv = (ImageView) b.c.b(viewC2, R.id.iv_mute, "field 'mMuteIv'", ImageView.class);
        this.f49651d = viewC2;
        viewC2.setOnClickListener(new n(videoPlayerFragment));
        View viewC3 = b.c.c(view, R.id.iv_download, "field 'mDownloadIv' and method 'download'");
        videoPlayerFragment.mDownloadIv = (ImageView) b.c.b(viewC3, R.id.iv_download, "field 'mDownloadIv'", ImageView.class);
        this.f49652e = viewC3;
        viewC3.setOnClickListener(new o(videoPlayerFragment));
        videoPlayerFragment.mBottomToolButtonsView = (LinearLayout) b.c.d(view, R.id.ll_bottom_tool_buttons, "field 'mBottomToolButtonsView'", LinearLayout.class);
        videoPlayerFragment.mPlayTitleView = (RelativeLayout) b.c.d(view, R.id.playTitleLayout, "field 'mPlayTitleView'", RelativeLayout.class);
        videoPlayerFragment.mRootView = (LinearLayout) b.c.d(view, R.id.root_view, "field 'mRootView'", LinearLayout.class);
        videoPlayerFragment.mVideoPlayLayout = (FrameLayout) b.c.d(view, R.id.video_play_layout, "field 'mVideoPlayLayout'", FrameLayout.class);
        View viewC4 = b.c.c(view, R.id.iv_full_screen_or_select_video, "field 'mFullScreenOrSelectVideoIv' and method 'showVideoList'");
        videoPlayerFragment.mFullScreenOrSelectVideoIv = (ImageView) b.c.b(viewC4, R.id.iv_full_screen_or_select_video, "field 'mFullScreenOrSelectVideoIv'", ImageView.class);
        this.f49653f = viewC4;
        viewC4.setOnClickListener(new p(videoPlayerFragment));
        View viewC5 = b.c.c(view, R.id.iv_download_land, "field 'mDownloadLandIv' and method 'download'");
        videoPlayerFragment.mDownloadLandIv = (ImageView) b.c.b(viewC5, R.id.iv_download_land, "field 'mDownloadLandIv'", ImageView.class);
        this.f49654g = viewC5;
        viewC5.setOnClickListener(new q(videoPlayerFragment));
        View viewC6 = b.c.c(view, R.id.iv_share_land, "field 'mShareLandIv' and method 'shareCloudVideo'");
        videoPlayerFragment.mShareLandIv = (ImageView) b.c.b(viewC6, R.id.iv_share_land, "field 'mShareLandIv'", ImageView.class);
        this.f49655h = viewC6;
        viewC6.setOnClickListener(new r(videoPlayerFragment));
        View viewC7 = b.c.c(view, R.id.iv_share, "field 'mShareIv' and method 'shareCloudVideo'");
        videoPlayerFragment.mShareIv = (ImageView) b.c.b(viewC7, R.id.iv_share, "field 'mShareIv'", ImageView.class);
        this.f49656i = viewC7;
        viewC7.setOnClickListener(new s(videoPlayerFragment));
        View viewC8 = b.c.c(view, R.id.iv_delete, "field 'mDeleteIv' and method 'deleteCloudVideo'");
        videoPlayerFragment.mDeleteIv = (ImageView) b.c.b(viewC8, R.id.iv_delete, "field 'mDeleteIv'", ImageView.class);
        this.f49657j = viewC8;
        viewC8.setOnClickListener(new t(videoPlayerFragment));
        View viewC9 = b.c.c(view, R.id.iv_delete_land, "field 'mDeleteLandIv' and method 'deleteCloudVideo'");
        videoPlayerFragment.mDeleteLandIv = (ImageView) b.c.b(viewC9, R.id.iv_delete_land, "field 'mDeleteLandIv'", ImageView.class);
        this.f49658k = viewC9;
        viewC9.setOnClickListener(new u(videoPlayerFragment));
        View viewC10 = b.c.c(view, R.id.iv_mute_land, "field 'mMuteLandIv' and method 'mute'");
        videoPlayerFragment.mMuteLandIv = (ImageView) b.c.b(viewC10, R.id.iv_mute_land, "field 'mMuteLandIv'", ImageView.class);
        this.f49659l = viewC10;
        viewC10.setOnClickListener(new a(videoPlayerFragment));
        View viewC11 = b.c.c(view, R.id.ll_capture_land, "field 'mCaptureLandView' and method 'capture'");
        videoPlayerFragment.mCaptureLandView = (RelativeLayout) b.c.b(viewC11, R.id.ll_capture_land, "field 'mCaptureLandView'", RelativeLayout.class);
        this.f49660m = viewC11;
        viewC11.setOnClickListener(new b(videoPlayerFragment));
        videoPlayerFragment.mCaptureLandIv = (ImageView) b.c.d(view, R.id.iv_capture_land, "field 'mCaptureLandIv'", ImageView.class);
        View viewC12 = b.c.c(view, R.id.iv_filter, "field 'mFilterIv' and method 'topFilter'");
        videoPlayerFragment.mFilterIv = (ImageView) b.c.b(viewC12, R.id.iv_filter, "field 'mFilterIv'", ImageView.class);
        this.f49661n = viewC12;
        viewC12.setOnClickListener(new c(videoPlayerFragment));
        View viewC13 = b.c.c(view, R.id.iv_filter_full_screen, "field 'mFilterLandIv' and method 'fullFilter'");
        videoPlayerFragment.mFilterLandIv = (ImageView) b.c.b(viewC13, R.id.iv_filter_full_screen, "field 'mFilterLandIv'", ImageView.class);
        this.f49662o = viewC13;
        viewC13.setOnClickListener(new d(videoPlayerFragment));
        videoPlayerFragment.mSelectCloudVideoView = (LinearLayout) b.c.d(view, R.id.ll_select_cloud_video, "field 'mSelectCloudVideoView'", LinearLayout.class);
        View viewC14 = b.c.c(view, R.id.view_empty_play_view, "field 'mEmptyPlayView' and method 'hideVideoList'");
        videoPlayerFragment.mEmptyPlayView = viewC14;
        this.f49663p = viewC14;
        viewC14.setOnClickListener(new e(videoPlayerFragment));
        videoPlayerFragment.mCloudVideoRv = (RecyclerView) b.c.d(view, R.id.recycle_cloud_video_list_land, "field 'mCloudVideoRv'", RecyclerView.class);
        videoPlayerFragment.mTopControlView = (RelativeLayout) b.c.d(view, R.id.rl_video_play_top_control, "field 'mTopControlView'", RelativeLayout.class);
        videoPlayerFragment.mLoadingAnimationView = (LottieAnimationView) b.c.d(view, R.id.cloud_video_lottie_animation_view, "field 'mLoadingAnimationView'", LottieAnimationView.class);
        View viewC15 = b.c.c(view, R.id.ll_cloud_video_tap_refresh, "field 'mTapRefreshView' and method 'reload'");
        videoPlayerFragment.mTapRefreshView = (LinearLayout) b.c.b(viewC15, R.id.ll_cloud_video_tap_refresh, "field 'mTapRefreshView'", LinearLayout.class);
        this.f49664q = viewC15;
        viewC15.setOnClickListener(new f(videoPlayerFragment));
        videoPlayerFragment.refreshLayout = (TPSmartRefreshLayout) b.c.d(view, R.id.cloud_video_refresh_container_land, "field 'refreshLayout'", TPSmartRefreshLayout.class);
        videoPlayerFragment.mPlayIv = (ImageView) b.c.d(view, R.id.exo_play, "field 'mPlayIv'", ImageView.class);
        videoPlayerFragment.mPauseIv = (ImageView) b.c.d(view, R.id.exo_pause, "field 'mPauseIv'", ImageView.class);
        videoPlayerFragment.mPositionTv = (TextView) b.c.d(view, R.id.exo_position, "field 'mPositionTv'", TextView.class);
        videoPlayerFragment.mDurationTv = (TextView) b.c.d(view, R.id.custom_duration, "field 'mDurationTv'", TextView.class);
        videoPlayerFragment.mTimeBar = (DefaultTimeBar) b.c.d(view, R.id.exo_progress, "field 'mTimeBar'", DefaultTimeBar.class);
        videoPlayerFragment.mTPCalendar = (TPCalendarView) b.c.d(view, R.id.calendar, "field 'mTPCalendar'", TPCalendarView.class);
        View viewC16 = b.c.c(view, R.id.iv_close_select_cloud_video, "method 'hideVideoList'");
        this.f49665r = viewC16;
        viewC16.setOnClickListener(new g(videoPlayerFragment));
        View viewC17 = b.c.c(view, R.id.view_close, "method 'hideVideoList'");
        this.f49666s = viewC17;
        viewC17.setOnClickListener(new h(videoPlayerFragment));
        View viewC18 = b.c.c(view, R.id.back, "method 'doBack'");
        this.f49667t = viewC18;
        viewC18.setOnClickListener(new i(videoPlayerFragment));
        View viewC19 = b.c.c(view, R.id.iv_top_back, "method 'topBack'");
        this.f49668u = viewC19;
        viewC19.setOnClickListener(new j(videoPlayerFragment));
        View viewC20 = b.c.c(view, R.id.iv_top_close, "method 'topClose'");
        this.f49669v = viewC20;
        viewC20.setOnClickListener(new l(videoPlayerFragment));
        View viewC21 = b.c.c(view, R.id.iv_edit, "method 'topEdit'");
        this.f49670w = viewC21;
        viewC21.setOnClickListener(new m(videoPlayerFragment));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        VideoPlayerFragment videoPlayerFragment = this.f49649b;
        if (videoPlayerFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f49649b = null;
        videoPlayerFragment.mPlayerView = null;
        videoPlayerFragment.mCaptureIv = null;
        videoPlayerFragment.mMuteIv = null;
        videoPlayerFragment.mDownloadIv = null;
        videoPlayerFragment.mBottomToolButtonsView = null;
        videoPlayerFragment.mPlayTitleView = null;
        videoPlayerFragment.mRootView = null;
        videoPlayerFragment.mVideoPlayLayout = null;
        videoPlayerFragment.mFullScreenOrSelectVideoIv = null;
        videoPlayerFragment.mDownloadLandIv = null;
        videoPlayerFragment.mShareLandIv = null;
        videoPlayerFragment.mShareIv = null;
        videoPlayerFragment.mDeleteIv = null;
        videoPlayerFragment.mDeleteLandIv = null;
        videoPlayerFragment.mMuteLandIv = null;
        videoPlayerFragment.mCaptureLandView = null;
        videoPlayerFragment.mCaptureLandIv = null;
        videoPlayerFragment.mFilterIv = null;
        videoPlayerFragment.mFilterLandIv = null;
        videoPlayerFragment.mSelectCloudVideoView = null;
        videoPlayerFragment.mEmptyPlayView = null;
        videoPlayerFragment.mCloudVideoRv = null;
        videoPlayerFragment.mTopControlView = null;
        videoPlayerFragment.mLoadingAnimationView = null;
        videoPlayerFragment.mTapRefreshView = null;
        videoPlayerFragment.refreshLayout = null;
        videoPlayerFragment.mPlayIv = null;
        videoPlayerFragment.mPauseIv = null;
        videoPlayerFragment.mPositionTv = null;
        videoPlayerFragment.mDurationTv = null;
        videoPlayerFragment.mTimeBar = null;
        videoPlayerFragment.mTPCalendar = null;
        this.f49650c.setOnClickListener(null);
        this.f49650c = null;
        this.f49651d.setOnClickListener(null);
        this.f49651d = null;
        this.f49652e.setOnClickListener(null);
        this.f49652e = null;
        this.f49653f.setOnClickListener(null);
        this.f49653f = null;
        this.f49654g.setOnClickListener(null);
        this.f49654g = null;
        this.f49655h.setOnClickListener(null);
        this.f49655h = null;
        this.f49656i.setOnClickListener(null);
        this.f49656i = null;
        this.f49657j.setOnClickListener(null);
        this.f49657j = null;
        this.f49658k.setOnClickListener(null);
        this.f49658k = null;
        this.f49659l.setOnClickListener(null);
        this.f49659l = null;
        this.f49660m.setOnClickListener(null);
        this.f49660m = null;
        this.f49661n.setOnClickListener(null);
        this.f49661n = null;
        this.f49662o.setOnClickListener(null);
        this.f49662o = null;
        this.f49663p.setOnClickListener(null);
        this.f49663p = null;
        this.f49664q.setOnClickListener(null);
        this.f49664q = null;
        this.f49665r.setOnClickListener(null);
        this.f49665r = null;
        this.f49666s.setOnClickListener(null);
        this.f49666s = null;
        this.f49667t.setOnClickListener(null);
        this.f49667t = null;
        this.f49668u.setOnClickListener(null);
        this.f49668u = null;
        this.f49669v.setOnClickListener(null);
        this.f49669v = null;
        this.f49670w.setOnClickListener(null);
        this.f49670w = null;
    }
}
