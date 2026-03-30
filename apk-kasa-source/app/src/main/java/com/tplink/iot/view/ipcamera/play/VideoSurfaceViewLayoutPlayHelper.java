package com.tplink.iot.view.ipcamera.play;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;

/* JADX INFO: compiled from: VideoSurfaceViewLayoutPlayHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/view/ipcamera/play/VideoSurfaceViewLayoutPlayHelper;", "", "", HitTask.PushType.MESSAGE, "Lpf0/j;", "e", "Lio/reactivex/disposables/b;", "g", "Landroidx/fragment/app/FragmentManager;", "a", "Landroidx/fragment/app/FragmentManager;", "mFragmentManager", "Lio/reactivex/subjects/PublishSubject;", "", "b", "Lio/reactivex/subjects/PublishSubject;", "d", "()Lio/reactivex/subjects/PublishSubject;", "relayEventSubject", "Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment;", "c", "Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment;", "mRelayLimitDialogFragment", "", "Z", "mRelayDialogShowing", "<init>", "(Landroidx/fragment/app/FragmentManager;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VideoSurfaceViewLayoutPlayHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FragmentManager mFragmentManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PublishSubject<Integer> relayEventSubject;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private RelayLimitDialogFragment mRelayLimitDialogFragment;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mRelayDialogShowing;

    public VideoSurfaceViewLayoutPlayHelper(FragmentManager mFragmentManager) {
        kotlin.jvm.internal.j.h(mFragmentManager, "mFragmentManager");
        this.mFragmentManager = mFragmentManager;
        PublishSubject<Integer> publishSubjectX1 = PublishSubject.x1();
        kotlin.jvm.internal.j.g(publishSubjectX1, "create()");
        this.relayEventSubject = publishSubjectX1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(String str) {
        if (this.mRelayDialogShowing) {
            return;
        }
        this.mRelayDialogShowing = true;
        RelayLimitDialogFragment relayLimitDialogFragment = new RelayLimitDialogFragment();
        relayLimitDialogFragment.Yc(new a());
        relayLimitDialogFragment.Wc(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.play.i7
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                VideoSurfaceViewLayoutPlayHelper.f(this.f52654a, dialogInterface);
            }
        });
        relayLimitDialogFragment.Vc(str);
        relayLimitDialogFragment.show(this.mFragmentManager, "main.RelayLimitDialogFragment");
        this.mRelayLimitDialogFragment = relayLimitDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(VideoSurfaceViewLayoutPlayHelper this$0, DialogInterface dialogInterface) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mRelayDialogShowing = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final PublishSubject<Integer> d() {
        return this.relayEventSubject;
    }

    public final io.reactivex.disposables.b g() {
        PublishSubject<Integer> publishSubject = this.relayEventSubject;
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.play.VideoSurfaceViewLayoutPlayHelper$subscribeRelayEventSubject$1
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
                    VideoSurfaceViewLayoutPlayHelper videoSurfaceViewLayoutPlayHelper = this.this$0;
                    String strC = com.tplink.libbaseui.base.utils.q.c(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getMultiDeviceTimeoutSeconds() / 60));
                    kotlin.jvm.internal.j.g(strC, "getString(R.string.live_…iceTimeoutSeconds() / 60)");
                    videoSurfaceViewLayoutPlayHelper.e(strC);
                    return;
                }
                int singleDeviceTimeoutSeconds = LiveMediaAPI.getSingleDeviceTimeoutSeconds();
                if (num != null && num.intValue() == singleDeviceTimeoutSeconds) {
                    VideoSurfaceViewLayoutPlayHelper videoSurfaceViewLayoutPlayHelper2 = this.this$0;
                    String strC2 = com.tplink.libbaseui.base.utils.q.c(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getSingleDeviceTimeoutSeconds() / 60));
                    kotlin.jvm.internal.j.g(strC2, "getString(R.string.live_…iceTimeoutSeconds() / 60)");
                    videoSurfaceViewLayoutPlayHelper2.e(strC2);
                }
            }
        };
        io.reactivex.disposables.b bVarM0 = publishSubject.M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.play.h7
            @Override // df0.g
            public final void accept(Object obj) {
                VideoSurfaceViewLayoutPlayHelper.h(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarM0, "fun subscribeRelayEventS…        }\n        }\n    }");
        return bVarM0;
    }

    /* JADX INFO: compiled from: VideoSurfaceViewLayoutPlayHelper.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/ipcamera/play/VideoSurfaceViewLayoutPlayHelper$a", "Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment$a;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements RelayLimitDialogFragment.a {
        a() {
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void b() {
            VideoSurfaceViewLayoutPlayHelper.this.d().onNext(-1);
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void a() {
        }
    }
}
