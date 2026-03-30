package com.tplink.iot.view.quicksetup.camera.installguide.pages;

import android.content.DialogInterface;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.databinding.FragmentCameraInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$BooleanRef;
import kx.CameraInstallGuideViewData;

/* JADX INFO: compiled from: CameraInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016R%\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n0\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/installguide/pages/CameraPreviewFragment;", "Lcom/tplink/iot/view/quicksetup/camera/installguide/pages/CameraInstallGuideCommonFragment;", "", HitTask.PushType.MESSAGE, "Lpf0/j;", "le", "initView", "jd", "sd", "Lio/reactivex/subjects/PublishSubject;", "", "kotlin.jvm.PlatformType", "q", "Lio/reactivex/subjects/PublishSubject;", "Od", "()Lio/reactivex/subjects/PublishSubject;", "relayEventSubject", "Lkx/a;", "td", "()Lkx/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPreviewFragment extends CameraInstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final PublishSubject<Integer> relayEventSubject;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f56139r = new LinkedHashMap();

    public CameraPreviewFragment() {
        PublishSubject<Integer> publishSubjectX1 = PublishSubject.x1();
        kotlin.jvm.internal.j.g(publishSubjectX1, "create<Int>()");
        this.relayEventSubject = publishSubjectX1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(final CameraPreviewFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        f0.y(this$0.requireActivity(), this$0.getString(R.string.common_waiting));
        io.reactivex.disposables.b bVarN0 = this$0.gd().X().N0(new df0.g() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.pages.i
            @Override // df0.g
            public final void accept(Object obj) {
                CameraPreviewFragment.Wd((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.pages.j
            @Override // df0.g
            public final void accept(Object obj) {
                CameraPreviewFragment.ce(this.f56151a, (Throwable) obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "mViewModel.reversePrevie…iled))\n                })");
        ku.a.a(bVarN0, this$0.gd().getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wd(Boolean bool) {
        f0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(CameraPreviewFragment this$0, Throwable th2) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        f0.C(this$0.requireActivity(), this$0.requireActivity().getString(R.string.common_operation_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(CameraPreviewFragment this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i11 == LiveMediaAPI.getMultiDeviceTimeoutSeconds()) {
            String string = this$0.getString(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getMultiDeviceTimeoutSeconds() / 60));
            kotlin.jvm.internal.j.g(string, "getString(\n             …                        )");
            this$0.le(string);
        } else if (i11 == LiveMediaAPI.getSingleDeviceTimeoutSeconds()) {
            String string2 = this$0.getString(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getSingleDeviceTimeoutSeconds() / 60));
            kotlin.jvm.internal.j.g(string2, "getString(\n             …                        )");
            this$0.le(string2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void fe(CameraPreviewFragment this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ((FragmentCameraInstallGuideCommonBinding) this$0.getMBinding()).L.setVideoResolution(str);
        ((FragmentCameraInstallGuideCommonBinding) this$0.getMBinding()).L.H0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void je(CameraPreviewFragment this$0, Throwable th2) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ((FragmentCameraInstallGuideCommonBinding) this$0.getMBinding()).L.setVideoResolution("");
        ((FragmentCameraInstallGuideCommonBinding) this$0.getMBinding()).L.H0();
    }

    private final void le(String str) {
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        if (ref$BooleanRef.element) {
            return;
        }
        ref$BooleanRef.element = true;
        RelayLimitDialogFragment relayLimitDialogFragment = new RelayLimitDialogFragment();
        relayLimitDialogFragment.Yc(new a());
        relayLimitDialogFragment.Wc(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.pages.h
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                CameraPreviewFragment.me(ref$BooleanRef, dialogInterface);
            }
        });
        relayLimitDialogFragment.Vc(str);
        FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "requireActivity().supportFragmentManager");
        relayLimitDialogFragment.show(supportFragmentManager, "main.RelayLimitDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void me(Ref$BooleanRef relayDialogShowing, DialogInterface dialogInterface) {
        kotlin.jvm.internal.j.h(relayDialogShowing, "$relayDialogShowing");
        relayDialogShowing.element = false;
    }

    public final PublishSubject<Integer> Od() {
        return this.relayEventSubject;
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56139r.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31728e.setVisibility(0);
        com.tplink.iot.Utils.iot.m.F(requireActivity(), ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31737s, gd().getMDeviceIdMD5());
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31731i.setVisibility(0);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31731i.getPaint().setFlags(8);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).A.getPaint().setFlags(8);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).A.setTextColor(ContextCompat.getColor(requireContext(), R.color.common_iot_purple));
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31731i.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.pages.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraPreviewFragment.Sd(this.f56146a, view);
            }
        });
        if (kotlin.jvm.internal.j.c(gd().getMDeviceIdMD5(), "")) {
            return;
        }
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).L.setDeviceIdMD5(gd().getMDeviceIdMD5());
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).L.setFullScreen(false);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).L.setIsHQ(true);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).L.setIsFocused(true);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).L.setFullScreen(false);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).L.setMultiScreen(false);
        io.reactivex.disposables.b bVarM0 = this.relayEventSubject.M0(new df0.g() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.pages.e
            @Override // df0.g
            public final void accept(Object obj) {
                CameraPreviewFragment.de(this.f56147a, ((Integer) obj).intValue());
            }
        });
        kotlin.jvm.internal.j.g(bVarM0, "relayEventSubject.subscr…         }\n            })");
        gd().getCompositeDisposable().c(bVarM0);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).L.setRelayEventSubject(this.relayEventSubject);
        io.reactivex.disposables.b bVarN0 = gd().V().N0(new df0.g() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.pages.f
            @Override // df0.g
            public final void accept(Object obj) {
                CameraPreviewFragment.fe(this.f56148a, (String) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.pages.g
            @Override // df0.g
            public final void accept(Object obj) {
                CameraPreviewFragment.je(this.f56149a, (Throwable) obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "mViewModel.getVideoResol…play()\n                })");
        ku.a.a(bVarN0, gd().getCompositeDisposable());
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment
    public void jd() {
        cd();
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment
    public void sd() {
        BasePageFragment.Vc(this, CameraHelpfulToolFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment
    /* JADX INFO: renamed from: td */
    protected CameraInstallGuideViewData getMViewData() {
        return new CameraInstallGuideViewData(R.string.camera_preview_title, Integer.valueOf(R.string.camera_install_preview_note), null, R.string.common_done, null, Integer.valueOf(R.string.common_help), 20, null);
    }

    /* JADX INFO: compiled from: CameraInstallGuideFragments.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/quicksetup/camera/installguide/pages/CameraPreviewFragment$a", "Lcom/tplink/iot/view/ipcamera/play/RelayLimitDialogFragment$a;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements RelayLimitDialogFragment.a {
        a() {
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void b() {
            CameraPreviewFragment.this.Od().onNext(-1);
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void a() {
        }
    }
}
