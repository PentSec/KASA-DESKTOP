package com.tplink.iot.view.quicksetup.sub.camerainstallguide;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.databinding.FragmentSubCameraInstallPreviewBinding;
import com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubCameraInstallPreviewFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallPreviewFragment;", "Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraInstallPreviewBinding;", "Lpf0/j;", "rd", "", HitTask.PushType.MESSAGE, "Dd", "yd", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onDestroy", "Lio/reactivex/subjects/PublishSubject;", "k", "Lio/reactivex/subjects/PublishSubject;", "mRelayEventSubject", "Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment;", "o", "Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment;", "mRelayLimitDialogFragment", "", "p", "Z", "mRelayDialogShowing", "Lio/reactivex/disposables/a;", "q", "Lio/reactivex/disposables/a;", "mCompositeDisposable", "<init>", "()V", "s", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraInstallPreviewFragment extends SubCameraInstallBaseFragment<FragmentSubCameraInstallPreviewBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final PublishSubject<Integer> mRelayEventSubject;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private RelayLimitDialogFragment mRelayLimitDialogFragment;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean mRelayDialogShowing;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a mCompositeDisposable;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f56686r = new LinkedHashMap();

    public SubCameraInstallPreviewFragment() {
        PublishSubject<Integer> publishSubjectX1 = PublishSubject.x1();
        kotlin.jvm.internal.j.g(publishSubjectX1, "create()");
        this.mRelayEventSubject = publishSubjectX1;
        this.mCompositeDisposable = new io.reactivex.disposables.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dd(String str) {
        if (this.mRelayDialogShowing) {
            return;
        }
        this.mRelayDialogShowing = true;
        RelayLimitDialogFragment relayLimitDialogFragment = new RelayLimitDialogFragment();
        relayLimitDialogFragment.Yc(new b());
        relayLimitDialogFragment.Wc(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.p
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SubCameraInstallPreviewFragment.Ed(this.f56705a, dialogInterface);
            }
        });
        relayLimitDialogFragment.Vc(str);
        relayLimitDialogFragment.show(relayLimitDialogFragment.getChildFragmentManager(), "main.RelayLimitDialogFragment");
        this.mRelayLimitDialogFragment = relayLimitDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(SubCameraInstallPreviewFragment this$0, DialogInterface dialogInterface) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mRelayDialogShowing = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentSubCameraInstallPreviewBinding kd(SubCameraInstallPreviewFragment subCameraInstallPreviewFragment) {
        return (FragmentSubCameraInstallPreviewBinding) subCameraInstallPreviewFragment.getMBinding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void rd() {
        com.tplink.iot.Utils.iot.m.H(requireActivity(), ((FragmentSubCameraInstallPreviewBinding) getMBinding()).f35046f.getLayoutParams(), Vc().getMDeviceIdMD5());
        com.tplink.iot.Utils.iot.m.F(requireActivity(), ((FragmentSubCameraInstallPreviewBinding) getMBinding()).f35045e, Vc().getMDeviceIdMD5());
        ((FragmentSubCameraInstallPreviewBinding) getMBinding()).f35044d.getPaint().setFlags(8);
        VideoSurfaceViewLayout videoSurfaceViewLayout = ((FragmentSubCameraInstallPreviewBinding) getMBinding()).f35046f;
        videoSurfaceViewLayout.setDeviceIdMD5(Vc().getMDeviceIdMD5());
        videoSurfaceViewLayout.setFullScreen(false);
        videoSurfaceViewLayout.setIsHQ(true);
        videoSurfaceViewLayout.setIsFocused(true);
        videoSurfaceViewLayout.setMultiScreen(false);
        PublishSubject<Integer> publishSubject = this.mRelayEventSubject;
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallPreviewFragment$initCameraLiveView$disposable$1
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
                    SubCameraInstallPreviewFragment subCameraInstallPreviewFragment = this.this$0;
                    String string = subCameraInstallPreviewFragment.getString(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getMultiDeviceTimeoutSeconds() / 60));
                    kotlin.jvm.internal.j.g(string, "getString(R.string.live_…iceTimeoutSeconds() / 60)");
                    subCameraInstallPreviewFragment.Dd(string);
                    return;
                }
                int singleDeviceTimeoutSeconds = LiveMediaAPI.getSingleDeviceTimeoutSeconds();
                if (num != null && num.intValue() == singleDeviceTimeoutSeconds) {
                    SubCameraInstallPreviewFragment subCameraInstallPreviewFragment2 = this.this$0;
                    String string2 = subCameraInstallPreviewFragment2.getString(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getSingleDeviceTimeoutSeconds() / 60));
                    kotlin.jvm.internal.j.g(string2, "getString(R.string.live_…iceTimeoutSeconds() / 60)");
                    subCameraInstallPreviewFragment2.Dd(string2);
                }
            }
        };
        this.mCompositeDisposable.c(publishSubject.M0(new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.k
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraInstallPreviewFragment.sd(lVar, obj);
            }
        }));
        ((FragmentSubCameraInstallPreviewBinding) getMBinding()).d(this.mRelayEventSubject);
        ze0.q<String> qVarV = Vc().V();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallPreviewFragment$initCameraLiveView$playDisposable$1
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
                SubCameraInstallPreviewFragment.kd(this.this$0).e(str);
                SubCameraInstallPreviewFragment.kd(this.this$0).f35046f.H0();
            }
        };
        df0.g<? super String> gVar = new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.l
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraInstallPreviewFragment.td(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallPreviewFragment$initCameraLiveView$playDisposable$2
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
                SubCameraInstallPreviewFragment.kd(this.this$0).e("");
                SubCameraInstallPreviewFragment.kd(this.this$0).f35046f.H0();
            }
        };
        this.mCompositeDisposable.d(qVarV.N0(gVar, new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.m
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraInstallPreviewFragment.ud(lVar3, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void yd() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.tplink.iot.Utils.extension.l.w(activity, getString(R.string.common_waiting));
        }
        ze0.q<Boolean> qVarY = Vc().Y();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallPreviewFragment$reversePreview$reversePreviewDisposable$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                com.tplink.iot.Utils.extension.l.j();
                VideoSurfaceViewLayout videoSurfaceViewLayout = SubCameraInstallPreviewFragment.kd(this.this$0).f35046f;
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.n
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraInstallPreviewFragment.Ad(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallPreviewFragment$reversePreview$reversePreviewDisposable$2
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
                FragmentActivity activity2 = this.this$0.getActivity();
                if (activity2 != null) {
                    com.tplink.iot.Utils.extension.l.l(activity2, null, 1, null);
                }
            }
        };
        this.mCompositeDisposable.c(qVarY.N0(gVar, new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.o
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraInstallPreviewFragment.Cd(lVar2, obj);
            }
        }));
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56686r.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_install_preview;
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.install_guide_reverse_preview) {
            yd();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            getMStepShowCallback().Od("SubCameraFinalCompleteFragment.TAG", null);
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mCompositeDisposable.e();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        rd();
    }

    /* JADX INFO: compiled from: SubCameraInstallPreviewFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallPreviewFragment$b", "Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment$a;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements RelayLimitDialogFragment.a {
        b() {
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void b() {
            SubCameraInstallPreviewFragment.this.mRelayEventSubject.onNext(-1);
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void a() {
        }
    }
}
