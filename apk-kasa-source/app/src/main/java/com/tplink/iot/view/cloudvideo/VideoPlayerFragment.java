package com.tplink.iot.view.cloudvideo;

import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.r1;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.google.android.exoplayer2.x0;
import com.tplink.iot.Utils.ScreenOrientationListenHelper;
import com.tplink.iot.Utils.hls.extension.g;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.Utils.t0;
import com.tplink.iot.adapter.cloudvideo.CloudVideoListAdapter;
import com.tplink.iot.adapter.home.HomeMainSpaceItemDecoration;
import com.tplink.iot.cloud.bean.cloudvideo.params.CloudVideoEvent;
import com.tplink.iot.cloud.bean.cloudvideo.params.CloudVideoShareParam;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.cloudvideo.VideoPlayerViewModel;
import com.tplink.iot.widget.calendar.TPCalendarView;
import com.tplink.iot.widget.playerview.TPExoPlayerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.model.cloudvideo.CloudVideoItem;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.CirclePercentBar;
import com.tplink.libbaseui.base.widget.SmartRefreshFooter;
import com.tplink.libbaseui.base.widget.refreshlayout.SmartRefreshHeader;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoV2;
import com.tplink.libiotcloud.bean.cloudvideo.PartCloudVideoSecure;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Formatter;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import uo.z;
import z70.o;

/* JADX INFO: loaded from: classes5.dex */
public class VideoPlayerFragment extends BaseFragment implements CloudVideoListAdapter.d, CirclePercentBar.c, hz.a {
    private static String M;
    private String A;
    private ALCameraDevice B;
    private a00.a H;
    private ScreenOrientationListenHelper I;
    private boolean L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CirclePercentBar f49624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f49625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPMaterialDialogV3 f49626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CloudVideoItem f49627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private r1 f49628g;

    @BindView
    LinearLayout mBottomToolButtonsView;

    @BindView
    ImageView mCaptureIv;

    @BindView
    ImageView mCaptureLandIv;

    @BindView
    RelativeLayout mCaptureLandView;

    @BindView
    RecyclerView mCloudVideoRv;

    @BindView
    ImageView mDeleteIv;

    @BindView
    ImageView mDeleteLandIv;

    @BindView
    ImageView mDownloadIv;

    @BindView
    ImageView mDownloadLandIv;

    @BindView
    TextView mDurationTv;

    @BindView
    View mEmptyPlayView;

    @BindView
    ImageView mFilterIv;

    @BindView
    ImageView mFilterLandIv;

    @BindView
    ImageView mFullScreenOrSelectVideoIv;

    @BindView
    LottieAnimationView mLoadingAnimationView;

    @BindView
    ImageView mMuteIv;

    @BindView
    ImageView mMuteLandIv;

    @BindView
    ImageView mPauseIv;

    @BindView
    ImageView mPlayIv;

    @BindView
    RelativeLayout mPlayTitleView;

    @BindView
    TPExoPlayerView mPlayerView;

    @BindView
    TextView mPositionTv;

    @BindView
    LinearLayout mRootView;

    @BindView
    LinearLayout mSelectCloudVideoView;

    @BindView
    ImageView mShareIv;

    @BindView
    ImageView mShareLandIv;

    @BindView
    TPCalendarView mTPCalendar;

    @BindView
    LinearLayout mTapRefreshView;

    @BindView
    DefaultTimeBar mTimeBar;

    @BindView
    RelativeLayout mTopControlView;

    @BindView
    FrameLayout mVideoPlayLayout;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f49631o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f49634r;

    @BindView
    TPSmartRefreshLayout refreshLayout;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CloudVideoListAdapter f49635s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<CloudVideoItem> f49636v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private VideoPlayerViewModel f49637w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CloudVideoViewModel f49638x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private i f49639y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CloudVideoItem f49640z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f49629i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f49630k = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f49632p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f49633q = false;

    class a implements c00.b {
        a() {
        }

        @Override // c00.b
        public void a(long j11, long j12, int i11) {
            if (VideoPlayerFragment.this.f49624c == null || VideoPlayerFragment.this.f49626e == null || !VideoPlayerFragment.this.f49626e.isShowing() || VideoPlayerFragment.this.H == null || !VideoPlayerFragment.this.H.H()) {
                return;
            }
            int i12 = (int) ((j12 * 100) / j11);
            if (i12 > 90) {
                i12 = 90;
            }
            VideoPlayerFragment.this.f49624c.setPercentData(i12);
        }

        @Override // c00.b
        public void c(String str, int i11) {
            VideoPlayerFragment.this.f49637w.v(str, i11);
        }

        @Override // c00.b
        public void d(int i11, int i12) {
            if (VideoPlayerFragment.this.f49624c == null || VideoPlayerFragment.this.f49625d == null) {
                return;
            }
            ((TextView) VideoPlayerFragment.this.f49625d.findViewById(R.id.tv_download_state)).setText(R.string.download_memory_success);
            ((Button) VideoPlayerFragment.this.f49625d.findViewById(R.id.btn_negative)).setText(R.string.common_ok);
            if (i11 == 201) {
                VideoPlayerFragment.this.f49624c.setFinishState();
                return;
            }
            VideoPlayerFragment.this.f49624c.setPercentData(100);
            if (VideoPlayerFragment.this.f49637w == null || VideoPlayerFragment.this.H == null) {
                return;
            }
            VideoPlayerFragment.this.f49637w.v(VideoPlayerFragment.this.H.D(), i12);
        }

        @Override // c00.a
        public void onError(Throwable th2) {
            if (VideoPlayerFragment.this.f49624c == null || VideoPlayerFragment.this.f49625d == null) {
                return;
            }
            VideoPlayerFragment.this.f49624c.m();
            ((TextView) VideoPlayerFragment.this.f49625d.findViewById(R.id.tv_download_state)).setText(R.string.download_video_failed);
        }

        @Override // c00.a
        public void onStart() {
            VideoPlayerFragment.this.pe();
            if (VideoPlayerFragment.this.f49624c == null || VideoPlayerFragment.this.f49625d == null) {
                return;
            }
            ((TextView) VideoPlayerFragment.this.f49625d.findViewById(R.id.tv_download_state)).setText(R.string.downloading);
            VideoPlayerFragment.this.f49624c.k();
        }
    }

    class b implements TPMaterialDialogV2.d {
        b() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            f0.w(VideoPlayerFragment.this.getActivity());
            ArrayList arrayList = new ArrayList();
            arrayList.add(VideoPlayerFragment.this.f49627f);
            VideoPlayerFragment.this.f49638x.C0(VideoPlayerFragment.this.A, arrayList);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoPlayerFragment.this.f49626e.dismiss();
            if (VideoPlayerFragment.this.H != null) {
                VideoPlayerFragment.this.H.z();
            }
        }
    }

    class d implements Observer<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            TSnackbar.y(VideoPlayerFragment.this.getActivity(), VideoPlayerFragment.this.getString(R.string.video_capture_saved), -1).O();
        }
    }

    class e implements a7.g {
        e() {
        }

        @Override // a7.g
        public void c(@NonNull x6.f fVar) {
            VideoPlayerFragment.this.De(false);
        }
    }

    class f implements a7.e {
        f() {
        }

        @Override // a7.e
        public void n(@NonNull x6.f fVar) {
            VideoPlayerFragment.this.De(true);
        }
    }

    class g implements i1.e {
        g() {
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void k(@NonNull PlaybackException playbackException) throws Throwable {
            CloudVideoListFragment cloudVideoListFragment;
            qb0.a.f("VideoPlayerFragment", "" + PlaybackException.getErrorCodeName(playbackException.errorCode));
            if (t0.a() && !VideoPlayerFragment.this.f49634r && VideoPlayerFragment.this.de(playbackException)) {
                VideoPlayerFragment.this.tf();
                return;
            }
            VideoPlayerFragment.this.Lf(false, true, true);
            if (!VideoPlayerFragment.this.f49637w.u(VideoPlayerFragment.this.f49627f.getCloudVideo().getPartCloudVideos().get(0).getUriExpiresAt()) || (cloudVideoListFragment = (CloudVideoListFragment) VideoPlayerFragment.this.getFragmentManager().findFragmentById(R.id.cloud_video_container)) == null) {
                return;
            }
            cloudVideoListFragment.Ff();
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void q(int i11) {
            if (i11 == 3) {
                VideoPlayerFragment.this.Lf(false, false, true);
            } else if (i11 == 2) {
                VideoPlayerFragment.this.Lf(true, false, true);
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void v(boolean z11) {
            VideoPlayerFragment.this.Lf(z11, false, false);
        }
    }

    static /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f49648a;

        static {
            int[] iArr = new int[ScreenOrientationListenHelper.Orientation.values().length];
            f49648a = iArr;
            try {
                iArr[ScreenOrientationListenHelper.Orientation.PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49648a[ScreenOrientationListenHelper.Orientation.LANDSCAPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f49648a[ScreenOrientationListenHelper.Orientation.REVERSE_LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface i {
        void B9();

        void I0();
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a80.d.k());
        String str = File.separator;
        sb2.append(str);
        sb2.append("cloudvideo");
        sb2.append(str);
        sb2.append(UriStreamType.SD_DOWNLOAD);
        sb2.append(str);
        M = sb2.toString();
    }

    public VideoPlayerFragment() {
        t0.a();
        this.f49634r = false;
        this.f49636v = new ArrayList();
        this.A = "";
        this.L = false;
    }

    private void Bf() {
        r1 r1Var = this.f49628g;
        if (r1Var != null) {
            if (this.f49632p) {
                r1Var.B1(this.f49631o);
                this.mMuteIv.setImageDrawable(getResources().getDrawable(2131236012));
                this.mMuteLandIv.setImageDrawable(getResources().getDrawable(2131236012));
            } else {
                this.f49631o = r1Var.i1();
                this.f49628g.B1(0.0f);
                this.mMuteIv.setImageDrawable(getResources().getDrawable(2131236014));
                this.mMuteLandIv.setImageDrawable(getResources().getDrawable(2131236014));
            }
            this.f49632p = !this.f49632p;
        }
    }

    private k Cd(@NonNull CloudVideoV2 cloudVideoV2) throws Throwable {
        String strE;
        String str = M + (cloudVideoV2.getEventLocalTime() + ".mp4");
        File file = new File(str);
        if (cloudVideoV2.getEventLocalTime() != null && file.exists() && o.k(str)) {
            x0 x0VarA = new x0.c().m(Uri.parse("file://" + str)).i("video/mp4").a();
            qb0.a.d("VideoPlayerFragment", "play memory file " + str);
            return new com.google.android.exoplayer2.source.e(getContext()).a(x0VarA);
        }
        PartCloudVideoSecure partCloudVideoSecure = cloudVideoV2.getPartCloudVideos().get(0);
        String m3u8 = partCloudVideoSecure.getM3u8();
        String uri = partCloudVideoSecure.getUri();
        String key = partCloudVideoSecure.getDecryptionInfo() != null ? partCloudVideoSecure.getDecryptionInfo().getKey() : null;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a80.d.k());
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("cloudvideo");
        sb2.append(str2);
        sb2.append("video_hls.key");
        String string = sb2.toString();
        if (key != null) {
            d00.a.h(string, ac0.a.b(key));
        }
        if (key != null) {
            strE = d00.a.f(ac0.a.a(m3u8), uri, "file://" + string);
        } else {
            strE = d00.a.e(ac0.a.a(m3u8), uri);
        }
        qb0.a.d("VideoPlayerFragment", "m3u8Str:" + m3u8 + "|url:" + uri + "|parsedStr:" + strE);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(a80.d.k());
        sb3.append(str2);
        sb3.append("cloudvideo");
        sb3.append(str2);
        sb3.append("playing.m3u8");
        String string2 = sb3.toString();
        d00.a.i(string2, strE);
        x0 x0VarA2 = new x0.c().m(Uri.parse("file://" + string2)).i("application/x-mpegURL").a();
        g.b bVar = new g.b(new com.google.android.exoplayer2.upstream.d(getContext()));
        bVar.c(new xo.a());
        bVar.d(new yo.a());
        return bVar.a(x0VarA2);
    }

    private void Dd() {
        TextureView textureView = (TextureView) this.mPlayerView.getVideoSurfaceView();
        if (textureView != null) {
            this.f49637w.q(textureView.getBitmap());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void De(boolean z11) {
        CloudVideoListFragment cloudVideoListFragment = (CloudVideoListFragment) getFragmentManager().findFragmentById(R.id.cloud_video_container);
        if (cloudVideoListFragment != null) {
            cloudVideoListFragment.If(z11);
        }
    }

    private void Fe() {
        r1 r1Var = this.f49628g;
        if (r1Var != null) {
            this.f49630k = r1Var.getCurrentPosition();
            this.f49629i = this.f49628g.G();
            this.f49628g.release();
            this.f49628g = null;
        }
    }

    private void If(boolean z11) {
        if (z11) {
            this.mTopControlView.setVisibility(8);
            this.mBottomToolButtonsView.setVisibility(8);
            this.mPlayTitleView.setVisibility(0);
            this.mFullScreenOrSelectVideoIv.setImageDrawable(getResources().getDrawable(2131236001));
            this.mDownloadLandIv.setVisibility(0);
            this.mMuteLandIv.setVisibility(0);
            this.mCaptureLandView.setVisibility(0);
            return;
        }
        this.mTopControlView.setVisibility(0);
        this.mBottomToolButtonsView.setVisibility(0);
        this.mPlayTitleView.setVisibility(8);
        this.mFullScreenOrSelectVideoIv.setImageDrawable(getResources().getDrawable(2131235998));
        this.mDownloadLandIv.setVisibility(8);
        this.mMuteLandIv.setVisibility(8);
        this.mCaptureLandView.setVisibility(8);
        this.mShareLandIv.setVisibility(8);
        this.mDeleteLandIv.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lf(boolean z11, boolean z12, boolean z13) {
        r1 r1Var = this.f49628g;
        boolean zEquals = (r1Var == null || r1Var.g0() == null || this.f49628g.g0().f6853b == null) ? false : "video/mp4".equals(this.f49628g.g0().f6853b.f6907b);
        int i11 = 8;
        if (zEquals || !z11) {
            this.mLoadingAnimationView.h();
            this.mLoadingAnimationView.setVisibility(8);
        } else {
            this.mLoadingAnimationView.q();
            this.mLoadingAnimationView.setVisibility(0);
        }
        if (z13) {
            LinearLayout linearLayout = this.mTapRefreshView;
            if (!z11 && z12) {
                i11 = 0;
            }
            linearLayout.setVisibility(i11);
            if ((zEquals || !z11) && !z12) {
                this.mPlayIv.setAlpha(1.0f);
                this.mPauseIv.setAlpha(1.0f);
                this.mPositionTv.setAlpha(1.0f);
                this.mDurationTv.setAlpha(1.0f);
                this.mCaptureIv.setAlpha(1.0f);
                this.mCaptureIv.setClickable(true);
                this.mCaptureLandIv.setAlpha(1.0f);
                this.mCaptureLandView.setClickable(true);
                this.mTimeBar.setPlayedColor(getResources().getColor(R.color.common_iot_main_blue));
                this.mTimeBar.setScrubberColor(getResources().getColor(R.color.common_iot_main_blue));
                this.mTimeBar.setClickable(true);
                return;
            }
            this.mPlayIv.setAlpha(0.4f);
            this.mPauseIv.setAlpha(0.4f);
            this.mPositionTv.setAlpha(0.4f);
            this.mDurationTv.setAlpha(0.4f);
            this.mCaptureIv.setAlpha(0.4f);
            this.mCaptureIv.setClickable(false);
            this.mCaptureLandIv.setAlpha(0.4f);
            this.mCaptureLandView.setClickable(false);
            this.mTimeBar.setPlayedColor(getResources().getColor(R.color.common_iot_light_black));
            this.mTimeBar.setScrubberColor(getResources().getColor(R.color.common_iot_light_black));
            this.mTimeBar.setClickable(false);
        }
    }

    private Calendar Od() {
        CloudVideoListFragment cloudVideoListFragment = (CloudVideoListFragment) getFragmentManager().findFragmentById(R.id.cloud_video_container);
        if (cloudVideoListFragment != null) {
            return cloudVideoListFragment.je();
        }
        return null;
    }

    private String Sd(long j11) {
        StringBuilder sb2 = new StringBuilder();
        Formatter formatter = new Formatter(sb2, Locale.getDefault());
        if (j11 == -9223372036854775807L) {
            j11 = 0;
        }
        long j12 = (j11 + 500) / 1000;
        long j13 = j12 % 60;
        long j14 = (j12 / 60) % 60;
        long j15 = j12 / 3600;
        sb2.setLength(0);
        return j15 > 0 ? formatter.format("%d:%02d:%02d", Long.valueOf(j15), Long.valueOf(j14), Long.valueOf(j13)).toString() : formatter.format("%02d:%02d", Long.valueOf(j14), Long.valueOf(j13)).toString();
    }

    private void Wd() {
        if (this.I != null) {
            return;
        }
        ScreenOrientationListenHelper screenOrientationListenHelper = new ScreenOrientationListenHelper(requireContext());
        this.I = screenOrientationListenHelper;
        screenOrientationListenHelper.f(new ScreenOrientationListenHelper.b() { // from class: yu.z
            @Override // com.tplink.iot.Utils.ScreenOrientationListenHelper.b
            public final void a(boolean z11, ScreenOrientationListenHelper.Orientation orientation) {
                this.f93482a.je(z11, orientation);
            }
        });
    }

    private void Xd(int i11, int i12, int i13) {
        CloudVideoListFragment cloudVideoListFragment = (CloudVideoListFragment) getFragmentManager().findFragmentById(R.id.cloud_video_container);
        if (cloudVideoListFragment != null) {
            cloudVideoListFragment.Ee(i11, i12, i13);
        }
    }

    private void Ze() {
        new TPMaterialDialogV2.Builder(getContext()).j(getString(R.string.delete_this_cloud_video)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_delete, R.color.common_iot_red, new b()).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void ce(CloudVideoItem cloudVideoItem) throws Throwable {
        if (cloudVideoItem == null || cloudVideoItem.getCloudVideo() == null) {
            return;
        }
        if (this.f49628g == null) {
            j00.d dVar = new j00.d(getActivity(), this.f49634r);
            dVar.i(2);
            r1 r1VarZ = new r1.b(getActivity(), dVar).z();
            this.f49628g = r1VarZ;
            r1VarZ.V(new g());
            this.f49628g.Q(this.f49629i, this.f49630k);
            this.mPlayerView.setPlayer(this.f49628g);
        }
        xe(cloudVideoItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean de(@NonNull PlaybackException playbackException) {
        int i11 = playbackException.errorCode;
        return i11 == 4001 || i11 == 4002 || i11 == 4003 || i11 == 4004 || i11 == 4005;
    }

    private boolean fe(CloudVideoV2 cloudVideoV2) {
        return (cloudVideoV2 == null || cloudVideoV2.getPartCloudVideos() == null || cloudVideoV2.getPartCloudVideos().isEmpty() || cloudVideoV2.getPartCloudVideos().get(0) == null) ? false : true;
    }

    private void ff() {
        TPMaterialDialogV3 tPMaterialDialogV3 = this.f49626e;
        if (tPMaterialDialogV3 == null || !tPMaterialDialogV3.isShowing()) {
            View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.download_process, (ViewGroup) null);
            this.f49625d = viewInflate;
            CirclePercentBar circlePercentBar = (CirclePercentBar) viewInflate.findViewById(R.id.pb_process);
            this.f49624c = circlePercentBar;
            circlePercentBar.setListener(this);
            this.f49626e = new TPMaterialDialogV3.Builder(getActivity()).setView(this.f49625d).setCancelable(false).c(false).create();
            ((Button) this.f49625d.findViewById(R.id.btn_negative)).setOnClickListener(new c());
            if (this.f49626e.isShowing()) {
                return;
            }
            this.f49626e.show();
        }
    }

    private void initView() {
        j.l0(getActivity(), R.color.common_iot_dark_black);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 2);
        gridLayoutManager.setOrientation(1);
        this.mCloudVideoRv.setLayoutManager(gridLayoutManager);
        this.mCloudVideoRv.addItemDecoration(new HomeMainSpaceItemDecoration(getActivity(), 4));
        if (n00.a.d(getContext())) {
            this.mTimeBar.setRotation(180.0f);
        }
        CloudVideoListAdapter cloudVideoListAdapter = new CloudVideoListAdapter(getActivity(), true);
        this.f49635s = cloudVideoListAdapter;
        this.mCloudVideoRv.setAdapter(cloudVideoListAdapter);
        this.f49635s.M(this.f49636v);
        this.f49635s.P(this);
        this.refreshLayout.R(new SmartRefreshHeader(getContext()));
        this.refreshLayout.P(new SmartRefreshFooter(getContext()));
        this.refreshLayout.H(true);
        this.refreshLayout.F(true);
        this.refreshLayout.G(false);
        this.refreshLayout.O(new e());
        this.refreshLayout.M(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void je(boolean z11, ScreenOrientationListenHelper.Orientation orientation) {
        if (z11 && ScreenOrientationListenHelper.e(requireContext()) && orientation != null) {
            int i11 = h.f49648a[orientation.ordinal()];
            if (i11 == 1) {
                requireActivity().setRequestedOrientation(1);
            } else if (i11 == 2) {
                requireActivity().setRequestedOrientation(0);
            } else {
                if (i11 != 3) {
                    return;
                }
                requireActivity().setRequestedOrientation(8);
            }
        }
    }

    private void jf() {
        ScreenOrientationListenHelper screenOrientationListenHelper = this.I;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void le(List list) {
        String strM1 = this.f49638x.m1();
        if (TextUtils.isEmpty(strM1)) {
            strM1 = TimeZone.getDefault().getID();
        }
        this.mTPCalendar.setTimeZone(strM1);
        this.mTPCalendar.setDayNormalTextColor(R.color.white);
        this.mTPCalendar.setDayOfWeekTextColor(R.color.share_background_float);
        this.mTPCalendar.setMonthOfYearTextColor(R.color.share_background_float);
        this.mTPCalendar.setOnDateSelectListener(this);
        List<com.tplink.libbaseui.base.widget.calendar.a> listV2 = this.f49638x.v2(list, strM1);
        if (listV2 != null && !listV2.isEmpty()) {
            this.mTPCalendar.setMarkedDate(listV2);
        }
        Calendar calendarOd = Od();
        if (calendarOd != null) {
            this.mTPCalendar.k(calendarOd.get(1), calendarOd.get(2), calendarOd.get(5), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void me(HashSet hashSet) {
        int i11 = (hashSet == null || hashSet.isEmpty()) ? 2131233256 : R.mipmap.nav_blue_filter;
        ImageView imageView = this.mFilterIv;
        if (imageView != null) {
            imageView.setImageResource(i11);
        }
        ImageView imageView2 = this.mFilterLandIv;
        if (imageView2 != null) {
            imageView2.setImageResource(i11);
        }
    }

    private void ne(CloudVideoV2 cloudVideoV2) {
        PartCloudVideoSecure partCloudVideoSecure;
        if (cloudVideoV2 == null || cloudVideoV2.getPartCloudVideos() == null || cloudVideoV2.getPartCloudVideos().isEmpty() || (partCloudVideoSecure = cloudVideoV2.getPartCloudVideos().get(0)) == null) {
            return;
        }
        long duration = partCloudVideoSecure.getDuration();
        qb0.a.e("videoDuration=" + duration);
        if (TextUtils.isEmpty(this.A)) {
            return;
        }
        if (this.L) {
            z.R(ac0.a.h(this.A), duration);
        } else {
            z.Q(ac0.a.h(this.A), duration, !TextUtils.isEmpty(cloudVideoV2.getUuid()) ? cloudVideoV2.getUuid() : "");
        }
    }

    private void nf() {
        ScreenOrientationListenHelper screenOrientationListenHelper = this.I;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pe() {
        r1 r1Var = this.f49628g;
        if (r1Var != null) {
            r1Var.I(false);
        }
    }

    private void qf() {
        this.f49637w.s().observe(getViewLifecycleOwner(), new d());
        this.f49638x.Z0().observe(getViewLifecycleOwner(), new Observer() { // from class: yu.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f93457a.le((List) obj);
            }
        });
        this.f49638x.W0().observe(getViewLifecycleOwner(), new Observer() { // from class: yu.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f93459a.me((HashSet) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tf() throws Throwable {
        if (this.f49634r) {
            return;
        }
        this.f49634r = true;
        Fe();
        ce(this.f49627f);
        r1 r1Var = this.f49628g;
        if (r1Var != null) {
            r1Var.Q(this.f49629i, this.f49630k);
        }
    }

    private void wf(Configuration configuration) {
        boolean z11 = configuration.orientation == 2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mVideoPlayLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mSelectCloudVideoView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.mEmptyPlayView.getLayoutParams();
        if (z11) {
            this.mRootView.setBackgroundColor(ContextCompat.getColor(getActivity(), R.color.pure_black));
            getActivity().getWindow().getDecorView().setSystemUiVisibility(4102);
            getActivity().getWindow().setFlags(1024, 1024);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getActivity().getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            int i11 = displayMetrics.widthPixels;
            marginLayoutParams.width = i11;
            int i12 = displayMetrics.heightPixels;
            marginLayoutParams.height = i12;
            int i13 = (int) (i11 * 0.5f);
            marginLayoutParams2.width = i13;
            marginLayoutParams2.height = i12;
            marginLayoutParams3.width = i11 - i13;
            marginLayoutParams3.height = i12;
        } else {
            this.mRootView.setBackgroundColor(ContextCompat.getColor(getActivity(), R.color.pure_black));
            m.H(requireActivity(), this.mVideoPlayLayout.getLayoutParams(), ac0.a.h(this.A));
            marginLayoutParams2.width = 0;
            marginLayoutParams2.height = 0;
            marginLayoutParams3.width = 0;
            marginLayoutParams3.height = 0;
        }
        If(z11);
    }

    private void xe(CloudVideoItem cloudVideoItem) throws Throwable {
        CloudVideoV2 cloudVideo = cloudVideoItem.getCloudVideo();
        if (fe(cloudVideo)) {
            ne(cloudVideo);
            this.mDurationTv.setText(Sd(cloudVideo.getPartCloudVideos().get(0).getDuration()));
            this.f49628g.k(Cd(cloudVideo));
            this.f49628g.I(true);
            this.f49628g.prepare();
            CloudVideoListAdapter cloudVideoListAdapter = this.f49635s;
            if (cloudVideoListAdapter != null) {
                cloudVideoListAdapter.U(cloudVideoItem.getCloudVideo().getUuid());
            }
        }
    }

    public void Ed() {
        TPSmartRefreshLayout tPSmartRefreshLayout = this.refreshLayout;
        if (tPSmartRefreshLayout != null) {
            tPSmartRefreshLayout.m();
        }
    }

    @Override // hz.a
    public void Ee(int i11, int i12, int i13) {
        Xd(i11, i12, i13);
    }

    public void Ff(int i11, int i12, int i13) {
        TPCalendarView tPCalendarView = this.mTPCalendar;
        if (tPCalendarView != null) {
            tPCalendarView.k(i11, i12, i13, false);
        }
    }

    public void Gd() {
        TPSmartRefreshLayout tPSmartRefreshLayout = this.refreshLayout;
        if (tPSmartRefreshLayout != null) {
            tPSmartRefreshLayout.r();
        }
    }

    public void Ke(List<CloudVideoItem> list) {
        if (list == null) {
            return;
        }
        this.f49636v.clear();
        this.f49636v.addAll(list);
        if (list.isEmpty()) {
            TPSmartRefreshLayout tPSmartRefreshLayout = this.refreshLayout;
            if (tPSmartRefreshLayout != null) {
                tPSmartRefreshLayout.H(false);
            }
            RecyclerView recyclerView = this.mCloudVideoRv;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
        } else {
            TPSmartRefreshLayout tPSmartRefreshLayout2 = this.refreshLayout;
            if (tPSmartRefreshLayout2 != null) {
                tPSmartRefreshLayout2.H(true);
            }
            RecyclerView recyclerView2 = this.mCloudVideoRv;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
        }
        CloudVideoListAdapter cloudVideoListAdapter = this.f49635s;
        if (cloudVideoListAdapter != null) {
            cloudVideoListAdapter.M(this.f49636v);
        }
    }

    public void Ld() {
        TPSmartRefreshLayout tPSmartRefreshLayout = this.refreshLayout;
        if (tPSmartRefreshLayout != null) {
            tPSmartRefreshLayout.r();
            this.refreshLayout.m();
        }
    }

    public void Le(i iVar) {
        this.f49639y = iVar;
    }

    public void Ve(CloudVideoItem cloudVideoItem) {
        this.f49627f = cloudVideoItem;
        ne(cloudVideoItem.getCloudVideo());
    }

    public void Ye(String str) {
        CloudVideoListAdapter cloudVideoListAdapter = this.f49635s;
        if (cloudVideoListAdapter != null) {
            cloudVideoListAdapter.U(str);
        }
    }

    @OnClick
    void capture() {
        Dd();
    }

    @OnClick
    void deleteCloudVideo() {
        if (this.f49627f == null) {
            return;
        }
        this.f49640z = this.f49635s.A();
        Ze();
    }

    @OnClick
    @SuppressLint({"SourceLockedOrientationActivity"})
    void doBack() {
        onBackPressed();
    }

    @OnClick
    void download() {
        PartCloudVideoSecure partCloudVideoSecure = this.f49627f.getCloudVideo().getPartCloudVideos().get(0);
        long duration = partCloudVideoSecure.getDuration();
        if (!TextUtils.isEmpty(this.A)) {
            z.K(ac0.a.h(this.A), duration, (this.f49627f.getCloudVideo() == null || this.f49627f.getCloudVideo().getUuid() == null) ? "" : this.f49627f.getCloudVideo().getUuid());
        }
        ff();
        String strA = ac0.a.a(partCloudVideoSecure.getM3u8());
        String uri = partCloudVideoSecure.getUri();
        String key = partCloudVideoSecure.getDecryptionInfo() != null ? partCloudVideoSecure.getDecryptionInfo().getKey() : null;
        String str = this.f49627f.getCloudVideo().getEventLocalTime() + ".mp4";
        a00.a aVar = new a00.a("1000");
        this.H = aVar;
        aVar.A(str, strA, uri, key, new a());
    }

    @OnClick
    void fullFilter() {
        i iVar = this.f49639y;
        if (iVar != null) {
            iVar.B9();
        }
    }

    @Override // com.tplink.libbaseui.base.widget.CirclePercentBar.c
    public void g7() {
        download();
    }

    @Override // com.tplink.iot.adapter.cloudvideo.CloudVideoListAdapter.d
    public void g8(CloudVideoItem cloudVideoItem) {
        if (cloudVideoItem.isHasVideo()) {
            ve(cloudVideoItem);
        } else {
            f0.C(getActivity(), getString(R.string.video_can_not_play_remind));
        }
    }

    @OnClick
    void hideVideoList() {
        this.mSelectCloudVideoView.setVisibility(8);
        this.mEmptyPlayView.setVisibility(8);
    }

    @OnClick
    void mute() {
        Bf();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getArguments() != null) {
            this.A = getArguments().getString("cloud_video_device_id");
            this.B = (ALCameraDevice) getArguments().getSerializable("cloud_video_device");
            this.L = getArguments().getBoolean("cloud_video_open_from_me");
        }
        this.f49637w = (VideoPlayerViewModel) ViewModelProviders.of(this).get(VideoPlayerViewModel.class);
        this.f49638x = (CloudVideoViewModel) ViewModelProviders.of(getActivity()).get(CloudVideoViewModel.class);
        String strH = ac0.a.h(this.A);
        ALCameraDevice aLCameraDevice = this.B;
        if (aLCameraDevice == null) {
            this.f49637w.w(strH);
        } else {
            this.f49637w.y(strH, aLCameraDevice);
        }
        qf();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    @SuppressLint({"SourceLockedOrientationActivity"})
    public boolean onBackPressed() {
        if (getResources().getConfiguration().orientation != 2) {
            return super.onBackPressed();
        }
        getActivity().setRequestedOrientation(1);
        this.mSelectCloudVideoView.setVisibility(8);
        this.mEmptyPlayView.setVisibility(8);
        return true;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        wf(configuration);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.cloud_video_player, viewGroup, false);
        ButterKnife.b(this, viewInflate);
        initView();
        return viewInflate;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Fe();
        j.l0(getActivity(), R.color.pure_white);
        getActivity().getWindow().getDecorView().setSystemUiVisibility(8192);
        ScreenOrientationListenHelper screenOrientationListenHelper = this.I;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.d();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        pe();
        nf();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        wf(getResources().getConfiguration());
        Wd();
        jf();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) throws Throwable {
        super.onViewCreated(view, bundle);
        ce(this.f49627f);
    }

    public void re() {
        if (this.f49640z == null) {
            topClose();
        }
        ve(this.f49640z);
    }

    @OnClick
    void reload() throws Throwable {
        CloudVideoItem cloudVideoItemT;
        Lf(false, false, true);
        if (this.f49637w.u(this.f49627f.getCloudVideo().getPartCloudVideos().get(0).getUriExpiresAt()) && (cloudVideoItemT = this.f49637w.t(this.f49627f.getCloudVideo().getUuid(), this.f49636v)) != null) {
            this.f49627f = cloudVideoItemT;
        }
        xe(this.f49627f);
    }

    @OnClick
    void shareCloudVideo() {
        CloudVideoItem cloudVideoItem = this.f49627f;
        if (cloudVideoItem == null || this.A == null) {
            return;
        }
        CloudVideoEvent cloudVideoEvent = new CloudVideoEvent(cloudVideoItem.getCloudVideo().getUuid(), this.A, 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(cloudVideoEvent);
        CloudVideoShareParam cloudVideoShareParam = new CloudVideoShareParam();
        cloudVideoShareParam.setEvents(arrayList);
        cloudVideoShareParam.setPassword("");
        this.f49638x.q2(cloudVideoShareParam);
    }

    @OnClick
    @SuppressLint({"SourceLockedOrientationActivity"})
    void showVideoList() {
        if (getResources().getConfiguration().orientation != 2) {
            getActivity().setRequestedOrientation(6);
        } else if (this.mSelectCloudVideoView.getVisibility() == 8) {
            this.mSelectCloudVideoView.setVisibility(0);
            this.mEmptyPlayView.setVisibility(0);
        }
    }

    @OnClick
    void topBack() {
        getActivity().finish();
    }

    @OnClick
    void topClose() {
        CloudVideoListFragment cloudVideoListFragment = (CloudVideoListFragment) getFragmentManager().findFragmentById(R.id.cloud_video_container);
        if (cloudVideoListFragment != null) {
            cloudVideoListFragment.Pf();
        }
        a00.a aVar = this.H;
        if (aVar != null) {
            aVar.z();
            this.H = null;
        }
    }

    @OnClick
    void topEdit() {
        topClose();
        i iVar = this.f49639y;
        if (iVar != null) {
            iVar.I0();
        }
    }

    @OnClick
    void topFilter() {
        i iVar = this.f49639y;
        if (iVar != null) {
            iVar.B9();
        }
    }

    public void ve(CloudVideoItem cloudVideoItem) {
        if (cloudVideoItem == null) {
            topClose();
            return;
        }
        Lf(false, false, true);
        this.f49627f = cloudVideoItem;
        this.f49630k = 0L;
        this.f49629i = 0;
        this.f49628g.Q(0, 0L);
        xe(this.f49627f);
        CloudVideoListFragment cloudVideoListFragment = (CloudVideoListFragment) getFragmentManager().findFragmentById(R.id.cloud_video_container);
        if (cloudVideoListFragment != null) {
            cloudVideoListFragment.tg(cloudVideoItem.getCloudVideo().getUuid());
        }
    }

    @Override // com.tplink.iot.adapter.cloudvideo.CloudVideoListAdapter.d
    public void V5() {
    }
}
