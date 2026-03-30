package com.tplink.iot.view.quicksetup.sub.camerainstallguide;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.databinding.FragmentSubCameraInstallPreviewAndTestSignalBinding;
import com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment;
import com.tplink.iot.view.quicksetup.sub.camerainstallguide.model.SignalStrengthLevel;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.common.apicallback.SimpleStreamDisplayCallback;
import com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplinkra.devicecapability.actions.request.ActionRequest;
import io.reactivex.subjects.PublishSubject;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGFile;
import org.libpag.PAGView;

/* JADX INFO: compiled from: SubCameraInstallPreviewAndTestSignalFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ^2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001_B\u0007¢\u0006\u0004\b\\\u0010]J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0003J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J9\u0010\u001b\u001a\u00020\u00042\u000e\u0010\u0015\u001a\n \u0014*\u0004\u0018\u00010\u00110\u00112\u000e\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00160\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0006H\u0096\u0001J\t\u0010\u001c\u001a\u00020\u0004H\u0096\u0001J!\u0010\u001e\u001a\u00020\u00042\u000e\u0010\u0015\u001a\n \u0014*\u0004\u0018\u00010\u00110\u00112\u0006\u0010\u001d\u001a\u00020\u0006H\u0096\u0001J\t\u0010\u001f\u001a\u00020\u0004H\u0096\u0001J\u0019\u0010!\u001a\u00020\u00042\u000e\u0010 \u001a\n \u0014*\u0004\u0018\u00010\u00110\u0011H\u0096\u0001J\t\u0010\"\u001a\u00020\u0004H\u0096\u0001J\u0011\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0096\u0001J\u0019\u0010(\u001a\u00020\u00042\u000e\u0010'\u001a\n \u0014*\u0004\u0018\u00010&0&H\u0096\u0001J\u0011\u0010)\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0006H\u0096\u0001J\u0011\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*H\u0096\u0001J\t\u0010-\u001a\u00020\u0004H\u0096\u0001J\t\u0010.\u001a\u00020\u0004H\u0096\u0001J!\u00101\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00062\u000e\u00100\u001a\n \u0014*\u0004\u0018\u00010\u00110\u0011H\u0096\u0001J\u0011\u00103\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0006H\u0096\u0001J\u0019\u00104\u001a\u00020\u00042\u000e\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00160\u0016H\u0096\u0001J\t\u00105\u001a\u00020\u0004H\u0096\u0001J\t\u00106\u001a\u00020\u0004H\u0096\u0001J\t\u00107\u001a\u00020\u0004H\u0096\u0001J\u0012\u0010:\u001a\u00020\u00042\b\u00109\u001a\u0004\u0018\u000108H\u0016J\b\u0010;\u001a\u00020\u0006H\u0016J\u001a\u0010?\u001a\u00020\u00042\u0006\u0010<\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u00010=H\u0016J\b\u0010@\u001a\u00020\u0004H\u0016J\b\u0010A\u001a\u00020\u0004H\u0016J\u0010\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020#H\u0016R\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00060D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010MR\u001c\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00040X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006`"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallPreviewAndTestSignalFragment;", "Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraInstallPreviewAndTestSignalBinding;", "Lcom/tplink/libmediaapi/common/apicallback/StreamDisplayCommonCallback;", "Lpf0/j;", "Ed", "", "Dd", "Ld", "fe", "le", "rssi", "Gd", "(Ljava/lang/Integer;)V", "td", "Ad", "Cd", "", HitTask.PushType.MESSAGE, "ce", "kotlin.jvm.PlatformType", "deviceIDMD5", "Lcom/tplink/libtpappcommonmedia/bean/stream/BitStreamType;", "bitStreamType", "", FirebaseAnalytics.Param.SUCCESS, "errorCode", "changeVideoBitStreamType", "displayDestroy", "fps", "framePerSecond", "hideLoadingView", ActionRequest.TYPE_URI, "onSnapshotComplete", "onStreamFinish", "", "scaleRadio", "onVisionScaleChanged", "Ljava/lang/Exception;", "e", "playFatalException", "recordFailed", "", "recordTime", "recordProgress", "recordStart", "recordStop", "recordDuration", "filePath", "recordSuccess", "timeoutSeconds", "relayPreviewTimeLimit", "retryResolutions", "showLoadingView", "startHoldToTalk", "stopHoldToTalk", "Landroid/view/View;", "v", "onClick", "getLayoutId", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onDestroyView", "onDestroy", "kBs", "displayNetworkSpeed", "Lio/reactivex/subjects/PublishSubject;", "o", "Lio/reactivex/subjects/PublishSubject;", "mRelayEventSubject", "Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment;", "p", "Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment;", "mRelayLimitDialogFragment", "q", "Z", "mRelayDialogShowing", "Lio/reactivex/disposables/a;", "r", "Lio/reactivex/disposables/a;", "mCompositeDisposable", "Landroid/os/Handler;", "s", "Landroid/os/Handler;", "mMainHandler", "mIsFirstTestSignal", "Lkotlin/Function0;", "w", "Lyf0/a;", "mDismissSignalViewRunnable", "<init>", "()V", "y", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraInstallPreviewAndTestSignalFragment extends SubCameraInstallBaseFragment<FragmentSubCameraInstallPreviewAndTestSignalBinding> implements StreamDisplayCommonCallback {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final PublishSubject<Integer> mRelayEventSubject;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private RelayLimitDialogFragment mRelayLimitDialogFragment;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean mRelayDialogShowing;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a mCompositeDisposable;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final Handler mMainHandler;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFirstTestSignal;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private yf0.a<pf0.j> mDismissSignalViewRunnable;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f56678x = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final /* synthetic */ SimpleStreamDisplayCallback f56670k = new SimpleStreamDisplayCallback();

    /* JADX INFO: compiled from: SubCameraInstallPreviewAndTestSignalFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56679a;

        static {
            int[] iArr = new int[SignalStrengthLevel.values().length];
            try {
                iArr[SignalStrengthLevel.GREAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SignalStrengthLevel.GOOD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SignalStrengthLevel.BAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f56679a = iArr;
        }
    }

    public SubCameraInstallPreviewAndTestSignalFragment() {
        PublishSubject<Integer> publishSubjectX1 = PublishSubject.x1();
        kotlin.jvm.internal.j.g(publishSubjectX1, "create()");
        this.mRelayEventSubject = publishSubjectX1;
        this.mCompositeDisposable = new io.reactivex.disposables.a();
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mIsFirstTestSignal = true;
        this.mDismissSignalViewRunnable = new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallPreviewAndTestSignalFragment$mDismissSignalViewRunnable$1
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (this.this$0.isVisible()) {
                    LinearLayout linearLayout = SubCameraInstallPreviewAndTestSignalFragment.pd(this.this$0).f35027i;
                    kotlin.jvm.internal.j.g(linearLayout, "mBinding.llTestSignal");
                    linearLayout.setVisibility(8);
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ad() {
        this.mMainHandler.removeCallbacksAndMessages(null);
        FragmentSubCameraInstallPreviewAndTestSignalBinding fragmentSubCameraInstallPreviewAndTestSignalBinding = (FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding();
        LinearLayout llTestSignal = fragmentSubCameraInstallPreviewAndTestSignalBinding.f35027i;
        kotlin.jvm.internal.j.g(llTestSignal, "llTestSignal");
        llTestSignal.setVisibility(0);
        ImageView ivSignalStrength = fragmentSubCameraInstallPreviewAndTestSignalBinding.f35025f;
        kotlin.jvm.internal.j.g(ivSignalStrength, "ivSignalStrength");
        ivSignalStrength.setVisibility(8);
        fragmentSubCameraInstallPreviewAndTestSignalBinding.f35022c.setEnabled(false);
        fragmentSubCameraInstallPreviewAndTestSignalBinding.f35032r.setText(R.string.action_testing);
        PAGView displaySearchingSignalView$lambda$10 = ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35029o;
        kotlin.jvm.internal.j.g(displaySearchingSignalView$lambda$10, "displaySearchingSignalView$lambda$10");
        displaySearchingSignalView$lambda$10.setVisibility(0);
        displaySearchingSignalView$lambda$10.setRepeatCount(0);
        displaySearchingSignalView$lambda$10.play();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Cd() {
        FragmentSubCameraInstallPreviewAndTestSignalBinding fragmentSubCameraInstallPreviewAndTestSignalBinding = (FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding();
        ImageView ivSignalStrength = fragmentSubCameraInstallPreviewAndTestSignalBinding.f35025f;
        kotlin.jvm.internal.j.g(ivSignalStrength, "ivSignalStrength");
        ivSignalStrength.setVisibility(0);
        fragmentSubCameraInstallPreviewAndTestSignalBinding.f35022c.setEnabled(true);
        PAGView exitSearchingSignalView$lambda$12 = ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35029o;
        kotlin.jvm.internal.j.g(exitSearchingSignalView$lambda$12, "exitSearchingSignalView$lambda$12");
        exitSearchingSignalView$lambda$12.setVisibility(8);
        exitSearchingSignalView$lambda$12.stop();
    }

    @StringRes
    private final int Dd() {
        return sx.e.a(Vc().getSubDeviceModel()) ? R.string.onboarding_sub_camera_doorbell_install_test_wifi_signal_hint : R.string.onboarding_sub_camera_install_test_wifi_signal_hint_v2;
    }

    private final void Ed() {
        if (sx.e.a(Vc().getSubDeviceModel())) {
            getMStepShowCallback().Od("SubCameraInstallDoorbellInstallationOptionFragment.TAG", null);
        } else {
            getMStepShowCallback().Od("SubCameraInstallInstallationOptionFragment.TAG", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Gd(Integer rssi) {
        Cd();
        if (rssi == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                com.tplink.iot.Utils.extension.l.l(activity, null, 1, null);
            }
            LinearLayout linearLayout = ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35027i;
            kotlin.jvm.internal.j.g(linearLayout, "mBinding.llTestSignal");
            linearLayout.setVisibility(8);
            return;
        }
        uo.g.V(Vc().getMDeviceIdMD5(), rssi.intValue());
        if (this.mIsFirstTestSignal) {
            this.mIsFirstTestSignal = false;
            ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35022c.setText(R.string.action_test_again);
        }
        int i11 = b.f56679a[rx.a.a(rssi.intValue()).ordinal()];
        if (i11 == 1) {
            ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35025f.setImageResource(2131235980);
            ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35032r.setText(R.string.common_great);
        } else if (i11 == 2) {
            ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35025f.setImageResource(2131235978);
            ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35032r.setText(R.string.device_setting_good);
        } else if (i11 == 3) {
            ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35025f.setImageResource(2131235975);
            ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35032r.setText(R.string.common_bad);
        }
        LinearLayout linearLayout2 = ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35027i;
        kotlin.jvm.internal.j.g(linearLayout2, "mBinding.llTestSignal");
        linearLayout2.setVisibility(0);
        td();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ld() {
        com.tplink.iot.Utils.iot.m.H(requireActivity(), ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35034v.getLayoutParams(), Vc().getMDeviceIdMD5());
        com.tplink.iot.Utils.iot.m.F(requireActivity(), ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35028k, Vc().getMDeviceIdMD5());
        VideoSurfaceViewLayout videoSurfaceViewLayout = ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35034v;
        videoSurfaceViewLayout.setDeviceIdMD5(Vc().getMDeviceIdMD5());
        videoSurfaceViewLayout.setFullScreen(false);
        videoSurfaceViewLayout.setIsHQ(true);
        videoSurfaceViewLayout.setIsFocused(true);
        videoSurfaceViewLayout.setMultiScreen(false);
        videoSurfaceViewLayout.setSpeedTagVisible(false);
        PublishSubject<Integer> publishSubject = this.mRelayEventSubject;
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallPreviewAndTestSignalFragment$initCameraLiveView$disposable$1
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
                int multiDeviceTimeoutSeconds = LiveMediaAPI.getMultiDeviceTimeoutSeconds();
                if (num != null && num.intValue() == multiDeviceTimeoutSeconds) {
                    SubCameraInstallPreviewAndTestSignalFragment subCameraInstallPreviewAndTestSignalFragment = this.this$0;
                    String string = subCameraInstallPreviewAndTestSignalFragment.getString(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getMultiDeviceTimeoutSeconds() / 60));
                    kotlin.jvm.internal.j.g(string, "getString(R.string.live_…iceTimeoutSeconds() / 60)");
                    subCameraInstallPreviewAndTestSignalFragment.ce(string);
                    return;
                }
                int singleDeviceTimeoutSeconds = LiveMediaAPI.getSingleDeviceTimeoutSeconds();
                if (num != null && num.intValue() == singleDeviceTimeoutSeconds) {
                    SubCameraInstallPreviewAndTestSignalFragment subCameraInstallPreviewAndTestSignalFragment2 = this.this$0;
                    String string2 = subCameraInstallPreviewAndTestSignalFragment2.getString(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getSingleDeviceTimeoutSeconds() / 60));
                    kotlin.jvm.internal.j.g(string2, "getString(R.string.live_…iceTimeoutSeconds() / 60)");
                    subCameraInstallPreviewAndTestSignalFragment2.ce(string2);
                }
            }
        };
        this.mCompositeDisposable.c(publishSubject.M0(new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.e
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraInstallPreviewAndTestSignalFragment.Od(lVar, obj);
            }
        }));
        ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).j(this.mRelayEventSubject);
        ze0.q<String> qVarV = Vc().V();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallPreviewAndTestSignalFragment$initCameraLiveView$playDisposable$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                SubCameraInstallPreviewAndTestSignalFragment.pd(this.this$0).m(str);
                SubCameraInstallPreviewAndTestSignalFragment.pd(this.this$0).f35034v.H0();
            }
        };
        df0.g<? super String> gVar = new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.f
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraInstallPreviewAndTestSignalFragment.Sd(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallPreviewAndTestSignalFragment$initCameraLiveView$playDisposable$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                SubCameraInstallPreviewAndTestSignalFragment.pd(this.this$0).m("");
                SubCameraInstallPreviewAndTestSignalFragment.pd(this.this$0).f35034v.H0();
            }
        };
        this.mCompositeDisposable.d(qVarV.N0(gVar, new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.g
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraInstallPreviewAndTestSignalFragment.Wd(lVar3, obj);
            }
        }));
        LiveMediaAPI.addSteamDisplayCommonCallback(Vc().getMDeviceIdMD5(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ce(String str) {
        if (this.mRelayDialogShowing) {
            return;
        }
        this.mRelayDialogShowing = true;
        RelayLimitDialogFragment relayLimitDialogFragment = new RelayLimitDialogFragment();
        relayLimitDialogFragment.Yc(new c());
        relayLimitDialogFragment.Wc(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.h
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SubCameraInstallPreviewAndTestSignalFragment.de(this.f56697a, dialogInterface);
            }
        });
        relayLimitDialogFragment.Vc(str);
        relayLimitDialogFragment.show(relayLimitDialogFragment.getChildFragmentManager(), "main.RelayLimitDialogFragment");
        this.mRelayLimitDialogFragment = relayLimitDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(SubCameraInstallPreviewAndTestSignalFragment this$0, DialogInterface dialogInterface) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mRelayDialogShowing = false;
    }

    private final void fe() {
        LiveData<Integer> liveDataR = Vc().R();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final SubCameraInstallPreviewAndTestSignalFragment$subscribeToViewModel$1 subCameraInstallPreviewAndTestSignalFragment$subscribeToViewModel$1 = new SubCameraInstallPreviewAndTestSignalFragment$subscribeToViewModel$1(this);
        liveDataR.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SubCameraInstallPreviewAndTestSignalFragment.je(subCameraInstallPreviewAndTestSignalFragment$subscribeToViewModel$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void le() {
        Ad();
        Vc().e0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentSubCameraInstallPreviewAndTestSignalBinding pd(SubCameraInstallPreviewAndTestSignalFragment subCameraInstallPreviewAndTestSignalFragment) {
        return (FragmentSubCameraInstallPreviewAndTestSignalBinding) subCameraInstallPreviewAndTestSignalFragment.getMBinding();
    }

    private final void td() {
        Handler handler = this.mMainHandler;
        final yf0.a<pf0.j> aVar = this.mDismissSignalViewRunnable;
        handler.removeCallbacks(new Runnable() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.i
            @Override // java.lang.Runnable
            public final void run() {
                SubCameraInstallPreviewAndTestSignalFragment.ud(aVar);
            }
        });
        Handler handler2 = this.mMainHandler;
        final yf0.a<pf0.j> aVar2 = this.mDismissSignalViewRunnable;
        handler2.postDelayed(new Runnable() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.j
            @Override // java.lang.Runnable
            public final void run() {
                SubCameraInstallPreviewAndTestSignalFragment.yd(aVar2);
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(yf0.a tmp0) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(yf0.a tmp0) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56678x.clear();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void changeVideoBitStreamType(String str, BitStreamType bitStreamType, boolean z11, int i11) {
        this.f56670k.changeVideoBitStreamType(str, bitStreamType, z11, i11);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void displayDestroy() {
        this.f56670k.displayDestroy();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void displayNetworkSpeed(float f11) {
        String str;
        if (f11 <= 999.9f) {
            str = f11 + " KB/s";
        } else {
            str = new BigDecimal(f11 / 1000.0f).setScale(1, 4).toString() + " MB/s";
        }
        Vc().S().set(str);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void framePerSecond(String str, int i11) {
        this.f56670k.framePerSecond(str, i11);
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_install_preview_and_test_signal;
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void hideLoadingView() {
        this.f56670k.hideLoadingView();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            Ed();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_test) {
            le();
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Vc().B();
        this.mCompositeDisposable.e();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.mMainHandler.removeCallbacksAndMessages(null);
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void onSnapshotComplete(String str) {
        this.f56670k.onSnapshotComplete(str);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void onStreamFinish() {
        this.f56670k.onStreamFinish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        PAGView pAGView = ((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35029o;
        Context context = pAGView.getContext();
        pAGView.setComposition(PAGFile.Load(context != null ? context.getAssets() : null, "camera/searching_signal_white.pag"));
        FragmentSubCameraInstallPreviewAndTestSignalBinding fragmentSubCameraInstallPreviewAndTestSignalBinding = (FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding();
        fragmentSubCameraInstallPreviewAndTestSignalBinding.f35031q.setText(Dd());
        LinearLayout llTestSignal = fragmentSubCameraInstallPreviewAndTestSignalBinding.f35027i;
        kotlin.jvm.internal.j.g(llTestSignal, "llTestSignal");
        llTestSignal.setVisibility(8);
        fragmentSubCameraInstallPreviewAndTestSignalBinding.f35022c.setText(R.string.onboarding_sub_camera_install_test_wifi_signal);
        fragmentSubCameraInstallPreviewAndTestSignalBinding.e(Vc().getBatteryStatus());
        fragmentSubCameraInstallPreviewAndTestSignalBinding.d(Vc().getBatteryLevel());
        fragmentSubCameraInstallPreviewAndTestSignalBinding.f(Vc().J());
        fragmentSubCameraInstallPreviewAndTestSignalBinding.h(Vc().getIsBatteryViewVisible());
        fragmentSubCameraInstallPreviewAndTestSignalBinding.l(Vc().S());
        fragmentSubCameraInstallPreviewAndTestSignalBinding.i(((FragmentSubCameraInstallPreviewAndTestSignalBinding) getMBinding()).f35034v.f63143w);
        Ld();
        fe();
        Vc().E();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void onVisionScaleChanged(float f11) {
        this.f56670k.onVisionScaleChanged(f11);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void playFatalException(Exception exc) {
        this.f56670k.playFatalException(exc);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordFailed(int i11) {
        this.f56670k.recordFailed(i11);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordProgress(long j11) {
        this.f56670k.recordProgress(j11);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordStart() {
        this.f56670k.recordStart();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordStop() {
        this.f56670k.recordStop();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void recordSuccess(int i11, String str) {
        this.f56670k.recordSuccess(i11, str);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void relayPreviewTimeLimit(int i11) {
        this.f56670k.relayPreviewTimeLimit(i11);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void retryResolutions(BitStreamType bitStreamType) {
        this.f56670k.retryResolutions(bitStreamType);
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void showLoadingView() {
        this.f56670k.showLoadingView();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void startHoldToTalk() {
        this.f56670k.startHoldToTalk();
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamDisplayCommonCallback
    public void stopHoldToTalk() {
        this.f56670k.stopHoldToTalk();
    }

    /* JADX INFO: compiled from: SubCameraInstallPreviewAndTestSignalFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallPreviewAndTestSignalFragment$c", "Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment$a;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements RelayLimitDialogFragment.a {
        c() {
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void b() {
            SubCameraInstallPreviewAndTestSignalFragment.this.mRelayEventSubject.onNext(-1);
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void a() {
        }
    }
}
