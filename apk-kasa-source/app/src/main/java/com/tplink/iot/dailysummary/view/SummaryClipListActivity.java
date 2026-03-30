package com.tplink.iot.dailysummary.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.r1;
import com.google.android.exoplayer2.x0;
import com.tplink.iot.Utils.ScreenOrientationListenHelper;
import com.tplink.iot.Utils.hls.extension.g;
import com.tplink.iot.dailysummary.network.bean.common.SummaryClip;
import com.tplink.iot.dailysummary.network.bean.common.SummaryClipVideo;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.iot.dailysummary.view.adapter.SummaryClipAdapter;
import com.tplink.iot.dailysummary.viewmodel.SummaryClipListViewModel;
import com.tplink.iot.databinding.ActivitySummaryClipListBinding;
import com.tplink.iot.widget.playerview.TPExoPlayerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.widget.CirclePercentBar;
import com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: SummaryClipListActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0085\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0086\u0001B\t¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001e\u001a\u00020\u0003H\u0014J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0002H\u0016J\b\u0010!\u001a\u00020\u0003H\u0016J\b\u0010\"\u001a\u00020\u0003H\u0016J\b\u0010#\u001a\u00020\u0003H\u0016J\b\u0010$\u001a\u00020\u0003H\u0016J\b\u0010%\u001a\u00020\u0003H\u0014J\b\u0010&\u001a\u00020\u0003H\u0014J\b\u0010'\u001a\u00020\u0003H\u0014J\b\u0010(\u001a\u00020\u0003H\u0014J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\fH\u0016J\u000e\u0010-\u001a\u00020\u00032\u0006\u0010,\u001a\u00020+R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0016\u0010K\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010FR\u0016\u0010M\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010FR\u0016\u0010O\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010?R\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010Y\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010VR\u0018\u0010[\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010VR\u0018\u0010]\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010VR\u0018\u0010_\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010VR\u0018\u0010a\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010VR\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010g\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010dR\u0018\u0010k\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010VR\u0018\u0010m\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010VR\u0016\u0010q\u001a\u00020n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010u\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010w\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010VR\u0018\u0010z\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010yR\u0016\u0010~\u001a\u00020{8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010}R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0087\u0001"}, d2 = {"Lcom/tplink/iot/dailysummary/view/SummaryClipListActivity;", "Lcom/tplink/iot/dailysummary/view/BaseSummaryActivity;", "Lcom/tplink/iot/dailysummary/viewmodel/SummaryClipListViewModel;", "Lpf0/j;", "pi", "oi", "", "initUuid", "ni", "", "full", "Ph", "Landroid/content/res/Configuration;", "config", "xi", "Oh", "Rh", "Sh", "Qh", "ei", "fi", "ui", "vi", "wi", "Lcom/google/android/exoplayer2/PlaybackException;", "error", "mi", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initData", "viewModel", "li", "initDataBinding", "initView", "hh", "ih", "onRestart", "onResume", "onStop", "onDestroy", "newConfig", "onConfigurationChanged", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryClipVideo;", "video", "qi", "Landroidx/recyclerview/widget/RecyclerView;", "e", "Landroidx/recyclerview/widget/RecyclerView;", "mRecycler", "Lcom/google/android/exoplayer2/r1;", "f", "Lcom/google/android/exoplayer2/r1;", "mPlayer", "Lio/reactivex/disposables/b;", "g", "Lio/reactivex/disposables/b;", "mSetVideoTask", "Ljava/lang/Thread;", "i", "Ljava/lang/Thread;", "mSetVideoThread", "k", "Z", "mFullScreen", "Lcom/tplink/iot/dailysummary/view/adapter/SummaryClipAdapter;", "o", "Lcom/tplink/iot/dailysummary/view/adapter/SummaryClipAdapter;", "mAdapter", "p", "Ljava/lang/String;", "mCurrentClipDurationStr", "q", "mSummaryDate", "r", "mSummaryUuid", "s", "mClipUuid", "v", "useSoftDecoder", "Lcom/tplink/iot/databinding/ActivitySummaryClipListBinding;", "w", "Lcom/tplink/iot/databinding/ActivitySummaryClipListBinding;", "mBinding", "Landroid/view/View;", "x", "Landroid/view/View;", "mBackBtn", "y", "mBackLandBtn", "z", "mCaptureBtn", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mCaptureLandBtn", "B", "mDownloadBtn", "H", "mDownloadLandBtn", "Landroid/widget/ImageView;", "I", "Landroid/widget/ImageView;", "mSoundBtn", "L", "mSoundLandBtn", "M", "mFullScreenBtn", "P", "mTopToolbarLandLayout", "Q", "mBottomToolbarLandLayout", "Lcom/tplink/iot/widget/playerview/TPExoPlayerView;", ExifInterface.LONGITUDE_WEST, "Lcom/tplink/iot/widget/playerview/TPExoPlayerView;", "mPlayerView", "Lcom/tplink/libbaseui/base/widget/CirclePercentBar;", "X", "Lcom/tplink/libbaseui/base/widget/CirclePercentBar;", "mPbProcessBar", "Y", "mDownloadDialogView", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV3;", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV3;", "mProcessDialog", "Landroid/widget/TextView;", "p0", "Landroid/widget/TextView;", "mDurationTv", "Lcom/tplink/iot/Utils/ScreenOrientationListenHelper;", "b1", "Lcom/tplink/iot/Utils/ScreenOrientationListenHelper;", "screenOrientationListenHelper", "<init>", "()V", "p1", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryClipListActivity extends BaseSummaryActivity<SummaryClipListViewModel> {

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private View mCaptureLandBtn;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private View mDownloadBtn;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private View mDownloadLandBtn;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private ImageView mSoundBtn;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private ImageView mSoundLandBtn;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private ImageView mFullScreenBtn;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private View mTopToolbarLandLayout;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private View mBottomToolbarLandLayout;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private TPExoPlayerView mPlayerView;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private CirclePercentBar mPbProcessBar;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private View mDownloadDialogView;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private TPMaterialDialogV3 mProcessDialog;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private ScreenOrientationListenHelper screenOrientationListenHelper;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private RecyclerView mRecycler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private com.google.android.exoplayer2.r1 mPlayer;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mSetVideoTask;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Thread mSetVideoThread;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Map<Integer, View> f24976i1 = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean mFullScreen;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private SummaryClipAdapter mAdapter;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String mCurrentClipDurationStr;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private TextView mDurationTv;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private String mSummaryDate;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private String mSummaryUuid;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private String mClipUuid;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean useSoftDecoder;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private ActivitySummaryClipListBinding mBinding;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private View mBackBtn;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private View mBackLandBtn;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private View mCaptureBtn;

    /* JADX INFO: renamed from: com.tplink.iot.dailysummary.view.SummaryClipListActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SummaryClipListActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006R\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/dailysummary/view/SummaryClipListActivity$a;", "", "Landroid/content/Context;", "context", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "alCameraDevice", "", "summaryDate", "summaryUuid", "clipUuid", "Lpf0/j;", "a", "INTENT_KEY_CLIP_UUID", "Ljava/lang/String;", "INTENT_KEY_SUMMARY_DATE", "INTENT_KEY_SUMMARY_UUID", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, ALCameraDevice alCameraDevice, String summaryDate, String summaryUuid, String clipUuid) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(alCameraDevice, "alCameraDevice");
            kotlin.jvm.internal.j.h(summaryDate, "summaryDate");
            kotlin.jvm.internal.j.h(summaryUuid, "summaryUuid");
            kotlin.jvm.internal.j.h(clipUuid, "clipUuid");
            Intent intent = new Intent(context, (Class<?>) SummaryClipListActivity.class);
            intent.putExtra("summary_date", summaryDate);
            intent.putExtra("summary_uuid", summaryUuid);
            intent.putExtra("clip_uuid", clipUuid);
            Intent intentPutExtra = intent.putExtra("cloud_video_device", alCameraDevice);
            kotlin.jvm.internal.j.g(intentPutExtra, "Intent(context, SummaryC…meraDevice)\n            }");
            context.startActivity(intentPutExtra);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SummaryClipListActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24989a;

        static {
            int[] iArr = new int[ScreenOrientationListenHelper.Orientation.values().length];
            try {
                iArr[ScreenOrientationListenHelper.Orientation.PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenOrientationListenHelper.Orientation.LANDSCAPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScreenOrientationListenHelper.Orientation.REVERSE_LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f24989a = iArr;
        }
    }

    /* JADX INFO: compiled from: SummaryClipListActivity.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¨\u0006\u000f"}, d2 = {"com/tplink/iot/dailysummary/view/SummaryClipListActivity$c", "Lcom/google/android/exoplayer2/i1$e;", "Lcom/google/android/exoplayer2/u1;", "timeline", "", "reason", "Lpf0/j;", "f", "", "playWhenReady", "playbackState", "g0", "Lcom/google/android/exoplayer2/PlaybackException;", "error", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements i1.e {
        c() {
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void f(com.google.android.exoplayer2.u1 timeline, int i11) {
            kotlin.jvm.internal.j.h(timeline, "timeline");
        }

        @Override // com.google.android.exoplayer2.i1.c
        public void g0(boolean z11, int i11) {
            if (i11 == 1) {
                SummaryClipListActivity.this.gh().x0(false);
                return;
            }
            if (i11 == 2) {
                SummaryClipListActivity.this.gh().u0(true);
                return;
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    return;
                }
                SummaryClipListActivity.this.gh().y0(6);
            } else {
                SummaryClipListActivity.this.gh().x0(true);
                SummaryClipListActivity.this.gh().u0(false);
                SummaryClipListActivity.this.gh().y0(z11 ? 5 : 6);
            }
        }

        @Override // com.google.android.exoplayer2.i1.e, com.google.android.exoplayer2.i1.c
        public void k(PlaybackException error) {
            kotlin.jvm.internal.j.h(error, "error");
            if (com.tplink.iot.Utils.t0.a() && !SummaryClipListActivity.this.useSoftDecoder && SummaryClipListActivity.this.mi(error)) {
                SummaryClipListActivity.this.wi();
            } else {
                SummaryClipListActivity.this.gh().v0(true);
            }
            qb0.a.e("onPlayerError: " + error.getMessage());
        }
    }

    public SummaryClipListActivity() {
        super(SummaryClipListViewModel.class);
        this.mCurrentClipDurationStr = "";
        this.mSummaryDate = "";
        this.mSummaryUuid = "";
        this.mClipUuid = "";
        com.tplink.iot.Utils.t0.a();
        this.useSoftDecoder = false;
    }

    private final void Oh() {
        Bitmap bitmap;
        if (kotlin.jvm.internal.j.c(gh().i0().getValue(), Boolean.TRUE)) {
            TPExoPlayerView tPExoPlayerView = this.mPlayerView;
            if (tPExoPlayerView == null) {
                kotlin.jvm.internal.j.y("mPlayerView");
                tPExoPlayerView = null;
            }
            View videoSurfaceView = tPExoPlayerView.getVideoSurfaceView();
            if (videoSurfaceView == null || (bitmap = ((TextureView) videoSurfaceView).getBitmap()) == null) {
                return;
            }
            SummaryClipListViewModel summaryClipListViewModelGh = gh();
            kotlin.jvm.internal.j.g(bitmap, "bitmap");
            summaryClipListViewModelGh.Y(bitmap);
        }
    }

    private final void Ph(boolean z11) {
        setRequestedOrientation(!z11 ? 1 : 0);
    }

    private final void Qh() {
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            if (r1Var.i1() == 0.0f) {
                r1Var.B1(1.0f);
                gh().a0(true);
                ImageView imageView = this.mSoundLandBtn;
                if (imageView != null) {
                    imageView.setImageDrawable(ContextCompat.getDrawable(this, 2131236012));
                    return;
                }
                return;
            }
            r1Var.B1(0.0f);
            gh().a0(false);
            ImageView imageView2 = this.mSoundLandBtn;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ContextCompat.getDrawable(this, 2131236014));
            }
        }
    }

    private final void Rh() {
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            r1Var.I(false);
        }
        Sh();
        gh().b0();
    }

    private final void Sh() {
        TPMaterialDialogV3 tPMaterialDialogV3 = this.mProcessDialog;
        if (tPMaterialDialogV3 != null && tPMaterialDialogV3.isShowing()) {
            tPMaterialDialogV3.dismiss();
        }
        View view = null;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.download_process, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_download_state);
        if (textView != null) {
            textView.setText(R.string.downloading);
        }
        kotlin.jvm.internal.j.g(viewInflate, "from(this)\n            .…ownloading)\n            }");
        this.mDownloadDialogView = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.pb_process);
        CirclePercentBar circlePercentBar = (CirclePercentBar) viewFindViewById;
        circlePercentBar.setListener(new CirclePercentBar.c() { // from class: com.tplink.iot.dailysummary.view.e0
            @Override // com.tplink.libbaseui.base.widget.CirclePercentBar.c
            public final void g7() {
                SummaryClipListActivity.Th(this.f25108a);
            }
        });
        kotlin.jvm.internal.j.g(viewFindViewById, "mDownloadDialogView.find… { download() }\n        }");
        this.mPbProcessBar = circlePercentBar;
        TPMaterialDialogV3.Builder builder = new TPMaterialDialogV3.Builder(this);
        View view2 = this.mDownloadDialogView;
        if (view2 == null) {
            kotlin.jvm.internal.j.y("mDownloadDialogView");
            view2 = null;
        }
        final TPMaterialDialogV3 tPMaterialDialogV3Create = builder.setView(view2).setCancelable(false).c(false).create();
        View view3 = this.mDownloadDialogView;
        if (view3 == null) {
            kotlin.jvm.internal.j.y("mDownloadDialogView");
        } else {
            view = view3;
        }
        ((Button) view.findViewById(R.id.btn_negative)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                SummaryClipListActivity.Uh(tPMaterialDialogV3Create, this, view4);
            }
        });
        if (!tPMaterialDialogV3Create.isShowing()) {
            tPMaterialDialogV3Create.show();
        }
        this.mProcessDialog = tPMaterialDialogV3Create;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Th(SummaryClipListActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Rh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uh(TPMaterialDialogV3 this_apply, SummaryClipListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_apply.dismiss();
        this$0.gh().X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vh(SummaryClipListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.oi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wh(SummaryClipListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xh(SummaryClipListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Oh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yh(SummaryClipListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Rh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zh(SummaryClipListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Rh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ai(SummaryClipListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Qh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bi(SummaryClipListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Qh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ci(SummaryClipListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ph(!this$0.mFullScreen);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void di(SummaryClipListActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ph(false);
    }

    private final void ei() {
        j00.d dVar = new j00.d(this, this.useSoftDecoder);
        dVar.i(2);
        com.google.android.exoplayer2.r1 r1VarZ = new r1.b(this, dVar).z();
        r1VarZ.V(new c());
        this.mPlayer = r1VarZ;
        TPExoPlayerView tPExoPlayerView = this.mPlayerView;
        if (tPExoPlayerView == null) {
            kotlin.jvm.internal.j.y("mPlayerView");
            tPExoPlayerView = null;
        }
        tPExoPlayerView.setPlayer(this.mPlayer);
    }

    private final void fi() {
        if (this.screenOrientationListenHelper != null) {
            return;
        }
        ScreenOrientationListenHelper screenOrientationListenHelper = new ScreenOrientationListenHelper(this);
        screenOrientationListenHelper.f(new ScreenOrientationListenHelper.b() { // from class: com.tplink.iot.dailysummary.view.m0
            @Override // com.tplink.iot.Utils.ScreenOrientationListenHelper.b
            public final void a(boolean z11, ScreenOrientationListenHelper.Orientation orientation) {
                SummaryClipListActivity.gi(this.f25144a, z11, orientation);
            }
        });
        this.screenOrientationListenHelper = screenOrientationListenHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gi(SummaryClipListActivity this$0, boolean z11, ScreenOrientationListenHelper.Orientation orientation) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z11 && ScreenOrientationListenHelper.e(this$0) && orientation != null) {
            int i11 = b.f24989a[orientation.ordinal()];
            int i12 = 1;
            if (i11 != 1) {
                if (i11 == 2) {
                    i12 = 0;
                } else {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i12 = 8;
                }
            }
            this$0.setRequestedOrientation(i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ii(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ji(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ki(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean mi(PlaybackException error) {
        int i11 = error.errorCode;
        return i11 == 4001 || i11 == 4002 || i11 == 4003 || i11 == 4004 || i11 == 4005;
    }

    private final void ni(String str) {
        SummaryClipVideo summaryClipVideo;
        SummaryClipAdapter summaryClipAdapter;
        List<SummaryClipVideo> video;
        List<SummaryClip> listD = SummaryManager.f24937a.d();
        if (listD != null) {
            int i11 = 0;
            if (!TextUtils.isEmpty(str)) {
                int size = listD.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        break;
                    }
                    if (str.equals(listD.get(i12).getUuid())) {
                        i11 = i12;
                        break;
                    }
                    i12++;
                }
            }
            if (listD.size() < i11 + 1) {
                return;
            }
            SummaryClip summaryClip = (SummaryClip) CollectionsKt___CollectionsKt.O(listD, i11);
            if (summaryClip == null || (video = summaryClip.getVideo()) == null) {
                summaryClipVideo = null;
            } else {
                kotlin.jvm.internal.j.g(video, "video");
                summaryClipVideo = (SummaryClipVideo) CollectionsKt___CollectionsKt.N(video);
            }
            if (summaryClipVideo != null && !TextUtils.isEmpty(summaryClipVideo.getUri()) && !TextUtils.isEmpty(summaryClipVideo.getM3u8())) {
                qi(summaryClipVideo);
            }
            gh().s0(str);
            RecyclerView recyclerView = this.mRecycler;
            if (recyclerView == null || (summaryClipAdapter = this.mAdapter) == null) {
                return;
            }
            recyclerView.scrollToPosition(summaryClipAdapter.getMCurrentChoosedIndex());
        }
    }

    private final void oi() {
        gh().n0();
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            r1Var.d0();
        }
    }

    private final void pi() {
        RecyclerView recyclerView;
        getWindow().getDecorView().setSystemUiVisibility(0);
        com.tplink.iot.view.quicksetup.base.j.l0(this, R.color.common_iot_dark_black);
        this.mBackLandBtn = findViewById(R.id.btn_toolbar_back_land);
        this.mTopToolbarLandLayout = findViewById(R.id.layout_summary_clip_player_top_toolbar_land);
        this.mBottomToolbarLandLayout = findViewById(R.id.layout_summary_clip_player_bottom_toolbar_land);
        this.mDownloadLandBtn = findViewById(R.id.iv_summary_clip_download_land);
        this.mSoundLandBtn = (ImageView) findViewById(R.id.iv_sound_land);
        this.mFullScreenBtn = (ImageView) findViewById(R.id.iv_full_screen);
        View viewFindViewById = findViewById(R.id.custom_duration);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.custom_duration)");
        this.mDurationTv = (TextView) viewFindViewById;
        SummaryClipAdapter summaryClipAdapter = this.mAdapter;
        if (summaryClipAdapter == null || (recyclerView = this.mRecycler) == null) {
            return;
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        gridLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter(summaryClipAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ri(SummaryClipListActivity this$0, SummaryClipVideo video, ze0.r it) throws Throwable {
        String strE;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(video, "$video");
        kotlin.jvm.internal.j.h(it, "it");
        Thread threadCurrentThread = Thread.currentThread();
        this$0.mSetVideoThread = threadCurrentThread;
        DecryptionInfo decryptionInfo = video.getDecryptionInfo();
        String key = decryptionInfo != null ? decryptionInfo.getKey() : null;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a80.d.k());
        String str = File.separator;
        sb2.append(str);
        sb2.append("cloudvideo");
        sb2.append(str);
        sb2.append("video_hls.key");
        String string = sb2.toString();
        if (key != null) {
            d00.a.h(string, ac0.a.b(key));
        }
        if (key != null) {
            strE = d00.a.f(ac0.a.a(video.getM3u8()), video.getUri(), "file://" + string);
        } else {
            strE = d00.a.e(ac0.a.a(video.getM3u8()), video.getUri());
        }
        String str2 = a80.d.k() + str + "cloudvideo" + str + "playing.m3u8";
        d00.a.i(str2, strE);
        Uri uri = Uri.parse("file://" + str2);
        if (kotlin.jvm.internal.j.c(threadCurrentThread, this$0.mSetVideoThread)) {
            com.google.android.exoplayer2.x0 x0VarA = new x0.c().m(uri).i("application/x-mpegURL").a();
            kotlin.jvm.internal.j.g(x0VarA, "Builder().setUri(uri)\n  …APPLICATION_M3U8).build()");
            g.b bVar = new g.b(new com.google.android.exoplayer2.upstream.d(this$0));
            bVar.c(new xo.a());
            bVar.d(new yo.a());
            it.onNext(bVar.a(x0VarA));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void si(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ti(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ui() {
        ScreenOrientationListenHelper screenOrientationListenHelper = this.screenOrientationListenHelper;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.g();
        }
    }

    private final void vi() {
        ScreenOrientationListenHelper screenOrientationListenHelper = this.screenOrientationListenHelper;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wi() {
        if (this.useSoftDecoder) {
            return;
        }
        this.useSoftDecoder = true;
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            r1Var.release();
        }
        ei();
        ni(this.mClipUuid);
    }

    private final void xi(Configuration configuration) {
        boolean z11 = configuration.orientation == 2;
        this.mFullScreen = z11;
        if (z11) {
            Window window = getWindow();
            window.getDecorView().setSystemUiVisibility(4102);
            window.setFlags(1024, 1024);
            getWindowManager().getDefaultDisplay().getRealMetrics(new DisplayMetrics());
            View view = this.mTopToolbarLandLayout;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.mDownloadLandBtn;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            ImageView imageView = this.mSoundLandBtn;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            View view3 = this.mCaptureLandBtn;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            ImageView imageView2 = this.mSoundLandBtn;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ContextCompat.getDrawable(this, kotlin.jvm.internal.j.c(gh().j0().getValue(), Boolean.TRUE) ? 2131236012 : 2131236014));
                return;
            }
            return;
        }
        Window window2 = getWindow();
        window2.getDecorView().setSystemUiVisibility(256);
        window2.getAttributes().flags &= -1025;
        window2.clearFlags(512);
        getWindowManager().getDefaultDisplay().getRealMetrics(new DisplayMetrics());
        View view4 = this.mTopToolbarLandLayout;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.mDownloadLandBtn;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        ImageView imageView3 = this.mSoundLandBtn;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        View view6 = this.mCaptureLandBtn;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        ImageView imageView4 = this.mSoundBtn;
        if (imageView4 != null) {
            imageView4.setImageDrawable(ContextCompat.getDrawable(this, kotlin.jvm.internal.j.c(gh().j0().getValue(), Boolean.TRUE) ? 2131235900 : 2131235896));
        }
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void hh() {
        View view = this.mBackBtn;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.n0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SummaryClipListActivity.Wh(this.f25148a, view2);
                }
            });
        }
        View view2 = this.mCaptureBtn;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.o0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    SummaryClipListActivity.Xh(this.f25153a, view3);
                }
            });
        }
        View view3 = this.mDownloadBtn;
        if (view3 != null) {
            view3.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    SummaryClipListActivity.Yh(this.f25197a, view4);
                }
            });
        }
        View view4 = this.mDownloadLandBtn;
        if (view4 != null) {
            view4.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    SummaryClipListActivity.Zh(this.f25201a, view5);
                }
            });
        }
        ImageView imageView = this.mSoundBtn;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    SummaryClipListActivity.ai(this.f25204a, view5);
                }
            });
        }
        ImageView imageView2 = this.mSoundLandBtn;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.a0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    SummaryClipListActivity.bi(this.f25041a, view5);
                }
            });
        }
        ImageView imageView3 = this.mFullScreenBtn;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.b0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    SummaryClipListActivity.ci(this.f25096a, view5);
                }
            });
        }
        View view5 = this.mBackLandBtn;
        if (view5 != null) {
            view5.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    SummaryClipListActivity.di(this.f25100a, view6);
                }
            });
        }
        ActivitySummaryClipListBinding activitySummaryClipListBinding = this.mBinding;
        if (activitySummaryClipListBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activitySummaryClipListBinding = null;
        }
        activitySummaryClipListBinding.f29894b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                SummaryClipListActivity.Vh(this.f25104a, view6);
            }
        });
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void ih() {
        final SummaryClipListViewModel summaryClipListViewModelGh = gh();
        MutableLiveData<List<SummaryClip>> mutableLiveDataL0 = summaryClipListViewModelGh.l0();
        final yf0.l<List<? extends SummaryClip>, pf0.j> lVar = new yf0.l<List<? extends SummaryClip>, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryClipListActivity$initSubscribe$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends SummaryClip> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends SummaryClip> it) {
                SummaryManager summaryManager = SummaryManager.f24937a;
                kotlin.jvm.internal.j.g(it, "it");
                summaryManager.n(it);
                SummaryClipAdapter summaryClipAdapter = this.this$0.mAdapter;
                if (summaryClipAdapter != null) {
                    summaryClipAdapter.p(summaryClipListViewModelGh.getMCurrentClipUuid());
                    summaryClipAdapter.notifyDataSetChanged();
                }
            }
        };
        mutableLiveDataL0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryClipListActivity.hi(lVar, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataC0 = summaryClipListViewModelGh.c0();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryClipListActivity$initSubscribe$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    SummaryClipListActivity summaryClipListActivity = this.this$0;
                    String string = summaryClipListActivity.getString(R.string.video_capture_saved);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.video_capture_saved)");
                    com.tplink.iot.dailysummary.util.a.d(summaryClipListActivity, string, false, 4, null);
                }
            }
        };
        mutableLiveDataC0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryClipListActivity.ii(lVar2, obj);
            }
        });
        MutableLiveData<Integer> mutableLiveDataE0 = summaryClipListViewModelGh.e0();
        final yf0.l<Integer, pf0.j> lVar3 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryClipListActivity$initSubscribe$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                CirclePercentBar circlePercentBar = this.this$0.mPbProcessBar;
                if (circlePercentBar == null) {
                    kotlin.jvm.internal.j.y("mPbProcessBar");
                    circlePercentBar = null;
                }
                kotlin.jvm.internal.j.g(it, "it");
                circlePercentBar.setPercentData(it.intValue());
            }
        };
        mutableLiveDataE0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryClipListActivity.ji(lVar3, obj);
            }
        });
        MutableLiveData<Integer> mutableLiveDataK0 = summaryClipListViewModelGh.k0();
        final yf0.l<Integer, pf0.j> lVar4 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryClipListActivity$initSubscribe$1$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                if (num != null && num.intValue() == 5) {
                    return;
                }
                if (num != null && num.intValue() == 6) {
                    return;
                }
                if (num != null && num.intValue() == 0) {
                    return;
                }
                View view = null;
                if (num != null && num.intValue() == 2) {
                    CirclePercentBar circlePercentBar = this.this$0.mPbProcessBar;
                    if (circlePercentBar == null) {
                        kotlin.jvm.internal.j.y("mPbProcessBar");
                        circlePercentBar = null;
                    }
                    circlePercentBar.setPercentData(100);
                    View view2 = this.this$0.mDownloadDialogView;
                    if (view2 == null) {
                        kotlin.jvm.internal.j.y("mDownloadDialogView");
                        view2 = null;
                    }
                    TextView textView = (TextView) view2.findViewById(R.id.tv_download_state);
                    if (textView != null) {
                        textView.setText(R.string.download_memory_success);
                    }
                    View view3 = this.this$0.mDownloadDialogView;
                    if (view3 == null) {
                        kotlin.jvm.internal.j.y("mDownloadDialogView");
                    } else {
                        view = view3;
                    }
                    Button button = (Button) view.findViewById(R.id.btn_negative);
                    if (button != null) {
                        button.setText(R.string.common_ok);
                        return;
                    }
                    return;
                }
                if (num != null && num.intValue() == 3) {
                    CirclePercentBar circlePercentBar2 = this.this$0.mPbProcessBar;
                    if (circlePercentBar2 == null) {
                        kotlin.jvm.internal.j.y("mPbProcessBar");
                        circlePercentBar2 = null;
                    }
                    circlePercentBar2.m();
                    View view4 = this.this$0.mDownloadDialogView;
                    if (view4 == null) {
                        kotlin.jvm.internal.j.y("mDownloadDialogView");
                    } else {
                        view = view4;
                    }
                    TextView textView2 = (TextView) view.findViewById(R.id.tv_download_state);
                    if (textView2 != null) {
                        textView2.setText(R.string.download_video_failed);
                        return;
                    }
                    return;
                }
                if (num != null && num.intValue() == 4) {
                    CirclePercentBar circlePercentBar3 = this.this$0.mPbProcessBar;
                    if (circlePercentBar3 == null) {
                        kotlin.jvm.internal.j.y("mPbProcessBar");
                        circlePercentBar3 = null;
                    }
                    circlePercentBar3.setFinishState();
                    View view5 = this.this$0.mDownloadDialogView;
                    if (view5 == null) {
                        kotlin.jvm.internal.j.y("mDownloadDialogView");
                        view5 = null;
                    }
                    TextView textView3 = (TextView) view5.findViewById(R.id.tv_download_state);
                    if (textView3 != null) {
                        textView3.setText(R.string.download_memory_success);
                    }
                    View view6 = this.this$0.mDownloadDialogView;
                    if (view6 == null) {
                        kotlin.jvm.internal.j.y("mDownloadDialogView");
                    } else {
                        view = view6;
                    }
                    Button button2 = (Button) view.findViewById(R.id.btn_negative);
                    if (button2 != null) {
                        button2.setText(R.string.common_ok);
                    }
                }
            }
        };
        mutableLiveDataK0.observe(this, new Observer() { // from class: com.tplink.iot.dailysummary.view.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryClipListActivity.ki(lVar4, obj);
            }
        });
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    protected void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("summary_date");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mSummaryDate = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("summary_uuid");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.mSummaryUuid = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("clip_uuid");
        this.mClipUuid = stringExtra3 != null ? stringExtra3 : "";
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void initDataBinding() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_summary_clip_list);
        ActivitySummaryClipListBinding activitySummaryClipListBinding = (ActivitySummaryClipListBinding) contentView;
        activitySummaryClipListBinding.setLifecycleOwner(this);
        activitySummaryClipListBinding.d(gh());
        this.mRecycler = activitySummaryClipListBinding.f29904q;
        this.mBackBtn = activitySummaryClipListBinding.f29895c;
        this.mCaptureBtn = activitySummaryClipListBinding.f29896d;
        this.mDownloadBtn = activitySummaryClipListBinding.f29898f;
        this.mSoundBtn = activitySummaryClipListBinding.f29897e;
        TPExoPlayerView playerViewSummaryClip = activitySummaryClipListBinding.f29903p;
        kotlin.jvm.internal.j.g(playerViewSummaryClip, "playerViewSummaryClip");
        this.mPlayerView = playerViewSummaryClip;
        kotlin.jvm.internal.j.g(contentView, "setContentView<ActivityS…ViewSummaryClip\n        }");
        this.mBinding = activitySummaryClipListBinding;
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    public void initView() {
        if (!TextUtils.isEmpty(this.mClipUuid)) {
            this.mAdapter = new SummaryClipAdapter(this, this.mClipUuid, gh());
        }
        ActivitySummaryClipListBinding activitySummaryClipListBinding = this.mBinding;
        if (activitySummaryClipListBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activitySummaryClipListBinding = null;
        }
        TextView textView = activitySummaryClipListBinding.f29905r;
        if (textView != null) {
            textView.setText(this.mSummaryDate);
        }
        pi();
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity
    /* JADX INFO: renamed from: li, reason: merged with bridge method [inline-methods] */
    public void jh(SummaryClipListViewModel viewModel) {
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
        gh().m0(this.mSummaryDate, this.mSummaryUuid);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.j.h(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        initDataBinding();
        pi();
        xi(newConfig);
        hh();
        TPExoPlayerView tPExoPlayerView = this.mPlayerView;
        TextView textView = null;
        if (tPExoPlayerView == null) {
            kotlin.jvm.internal.j.y("mPlayerView");
            tPExoPlayerView = null;
        }
        tPExoPlayerView.setPlayer(this.mPlayer);
        TextView textView2 = this.mDurationTv;
        if (textView2 == null) {
            kotlin.jvm.internal.j.y("mDurationTv");
        } else {
            textView = textView2;
        }
        textView.setText(this.mCurrentClipDurationStr);
    }

    @Override // com.tplink.iot.dailysummary.view.BaseSummaryActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ei();
        ni(this.mClipUuid);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        io.reactivex.disposables.b bVar = this.mSetVideoTask;
        if (bVar != null) {
            bVar.dispose();
        }
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            r1Var.release();
        }
        ScreenOrientationListenHelper screenOrientationListenHelper = this.screenOrientationListenHelper;
        if (screenOrientationListenHelper != null) {
            screenOrientationListenHelper.d();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var == null || r1Var.g0() == null) {
            return;
        }
        r1Var.I(gh().getPlayerPlayWhenReady());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        fi();
        ui();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
        if (r1Var != null) {
            gh().w0(r1Var.v());
            r1Var.I(false);
        }
        vi();
    }

    public final void qi(final SummaryClipVideo video) {
        kotlin.jvm.internal.j.h(video, "video");
        gh().t0(video);
        io.reactivex.disposables.b bVar = this.mSetVideoTask;
        if (bVar != null) {
            bVar.dispose();
        }
        ze0.q qVarO0 = ze0.q.o(new ze0.s() { // from class: com.tplink.iot.dailysummary.view.j0
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Throwable {
                SummaryClipListActivity.ri(this.f25129a, video, rVar);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<com.google.android.exoplayer2.source.k, pf0.j> lVar = new yf0.l<com.google.android.exoplayer2.source.k, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryClipListActivity$setVideo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(com.google.android.exoplayer2.source.k kVar) {
                invoke2(kVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(com.google.android.exoplayer2.source.k kVar) {
                Long duration = video.getDuration();
                if (duration != null) {
                    SummaryClipListActivity summaryClipListActivity = this;
                    summaryClipListActivity.mCurrentClipDurationStr = com.tplink.iot.dailysummary.util.d.f24948a.b((int) (duration.longValue() / ((long) 1000)));
                    TextView textView = summaryClipListActivity.mDurationTv;
                    if (textView == null) {
                        kotlin.jvm.internal.j.y("mDurationTv");
                        textView = null;
                    }
                    textView.setText(summaryClipListActivity.mCurrentClipDurationStr);
                }
                com.google.android.exoplayer2.r1 r1Var = this.mPlayer;
                if (r1Var != null) {
                    r1Var.k(kVar);
                    r1Var.prepare();
                    r1Var.Q(0, 0L);
                    r1Var.I(true);
                }
            }
        };
        df0.g gVar = new df0.g() { // from class: com.tplink.iot.dailysummary.view.k0
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryClipListActivity.si(lVar, obj);
            }
        };
        final SummaryClipListActivity$setVideo$3 summaryClipListActivity$setVideo$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.SummaryClipListActivity$setVideo$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.e("setVideo failed: " + th2.getMessage());
            }
        };
        this.mSetVideoTask = qVarO0.N0(gVar, new df0.g() { // from class: com.tplink.iot.dailysummary.view.l0
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryClipListActivity.ti(summaryClipListActivity$setVideo$3, obj);
            }
        });
    }
}
