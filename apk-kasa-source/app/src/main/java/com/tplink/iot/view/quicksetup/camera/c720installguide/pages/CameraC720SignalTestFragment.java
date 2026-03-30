package com.tplink.iot.view.quicksetup.camera.c720installguide.pages;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.tplink.iot.databinding.FragmentCameraInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import g80.y;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import jx.CameraC720InstallGuideViewData;
import kotlin.Metadata;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import yf0.l;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: CameraC720InstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u0014\u0010\n\u001a\u00020\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720SignalTestFragment;", "Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720InstallGuideCommonFragment;", "Lpf0/j;", "initView", "pd", "qd", "sd", "Ljx/a;", "yd", "()Ljx/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraC720SignalTestFragment extends CameraC720InstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56104q = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentCameraInstallGuideCommonBinding Od(CameraC720SignalTestFragment cameraC720SignalTestFragment) {
        return (FragmentCameraInstallGuideCommonBinding) cameraC720SignalTestFragment.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t Sd(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void Wd(CameraC720SignalTestFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TPRefreshableButton2 tPRefreshableButton2 = ((FragmentCameraInstallGuideCommonBinding) this$0.getMBinding()).f31725b;
        tPRefreshableButton2.h();
        tPRefreshableButton2.setEnabled(true);
        tPRefreshableButton2.setText(this$0.requireActivity().getText(R.string.action_test_again));
        ((FragmentCameraInstallGuideCommonBinding) this$0.getMBinding()).f31727d.setEnabled(true);
        PAGView doOnPrimaryButtonRefreshClick$lambda$6$lambda$5 = ((FragmentCameraInstallGuideCommonBinding) this$0.getMBinding()).f31738v;
        kotlin.jvm.internal.j.g(doOnPrimaryButtonRefreshClick$lambda$6$lambda$5, "doOnPrimaryButtonRefreshClick$lambda$6$lambda$5");
        doOnPrimaryButtonRefreshClick$lambda$6$lambda$5.setVisibility(8);
        doOnPrimaryButtonRefreshClick$lambda$6$lambda$5.stop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t ce(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56104q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31724a.setVisibility(8);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31725b.setVisibility(0);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31725b.setText(getText(R.string.onboarding_sub_camera_install_test_wifi_signal));
        PAGView pAGView = ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31738v;
        Context context = pAGView.getContext();
        pAGView.setComposition(PAGFile.Load(context != null ? context.getAssets() : null, "camera/searching_signal.pag"));
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    public void qd() {
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31727d.setEnabled(false);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31725b.g();
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31725b.setEnabled(false);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).H.setVisibility(8);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).I.setVisibility(8);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31732k.setVisibility(8);
        ImageView ivSignalStrength = ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31734p;
        kotlin.jvm.internal.j.g(ivSignalStrength, "ivSignalStrength");
        ivSignalStrength.setVisibility(8);
        PAGView doOnPrimaryButtonRefreshClick$lambda$2 = ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31738v;
        kotlin.jvm.internal.j.g(doOnPrimaryButtonRefreshClick$lambda$2, "doOnPrimaryButtonRefreshClick$lambda$2");
        doOnPrimaryButtonRefreshClick$lambda$2.setVisibility(0);
        doOnPrimaryButtonRefreshClick$lambda$2.setRepeatCount(0);
        doOnPrimaryButtonRefreshClick$lambda$2.play();
        q<Long> qVarF1 = q.f1(2L, TimeUnit.SECONDS);
        final l<Long, t<? extends Boolean>> lVar = new l<Long, t<? extends Boolean>>() { // from class: com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720SignalTestFragment$doOnPrimaryButtonRefreshClick$3
            {
                super(1);
            }

            @Override // yf0.l
            public final t<? extends Boolean> invoke(Long l11) {
                kotlin.jvm.internal.j.h(l11, "long");
                return q.h0(Boolean.valueOf(y.d(this.this$0.requireActivity())));
            }
        };
        q qVarA = qVarF1.P(new df0.l() { // from class: com.tplink.iot.view.quicksetup.camera.c720installguide.pages.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraC720SignalTestFragment.Sd(lVar, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).A(new df0.a() { // from class: com.tplink.iot.view.quicksetup.camera.c720installguide.pages.e
            @Override // df0.a
            public final void run() {
                CameraC720SignalTestFragment.Wd(this.f56111a);
            }
        });
        final l<Boolean, t<? extends Integer>> lVar2 = new l<Boolean, t<? extends Integer>>() { // from class: com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720SignalTestFragment$doOnPrimaryButtonRefreshClick$5
            {
                super(1);
            }

            @Override // yf0.l
            public final t<? extends Integer> invoke(Boolean isWifiConnected) {
                kotlin.jvm.internal.j.h(isWifiConnected, "isWifiConnected");
                return !isWifiConnected.booleanValue() ? q.h0(Integer.valueOf(y.f76483a)) : q.h0(Integer.valueOf(y.c(this.this$0.requireActivity())));
            }
        };
        q qVarP = qVarA.P(new df0.l() { // from class: com.tplink.iot.view.quicksetup.camera.c720installguide.pages.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraC720SignalTestFragment.ce(lVar2, obj);
            }
        });
        final l<Integer, pf0.j> lVar3 = new l<Integer, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720SignalTestFragment$doOnPrimaryButtonRefreshClick$6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer invoke) {
                kotlin.jvm.internal.j.g(invoke, "invoke");
                int iIntValue = invoke.intValue();
                if (-50 <= iIntValue && iIntValue < 0) {
                    CameraC720SignalTestFragment.Od(this.this$0).I.setVisibility(8);
                    CameraC720SignalTestFragment.Od(this.this$0).f31734p.setImageResource(2131235979);
                    CameraC720SignalTestFragment.Od(this.this$0).f31734p.setVisibility(0);
                    CameraC720SignalTestFragment.Od(this.this$0).H.setText(R.string.common_great);
                    CameraC720SignalTestFragment.Od(this.this$0).H.setVisibility(0);
                    return;
                }
                int iIntValue2 = invoke.intValue();
                if (-70 <= iIntValue2 && iIntValue2 < -50) {
                    CameraC720SignalTestFragment.Od(this.this$0).I.setVisibility(8);
                    CameraC720SignalTestFragment.Od(this.this$0).f31734p.setImageResource(2131235977);
                    CameraC720SignalTestFragment.Od(this.this$0).f31734p.setVisibility(0);
                    CameraC720SignalTestFragment.Od(this.this$0).H.setText(R.string.device_setting_good);
                    CameraC720SignalTestFragment.Od(this.this$0).H.setVisibility(0);
                    return;
                }
                int iIntValue3 = invoke.intValue();
                if (-100 <= iIntValue3 && iIntValue3 < -70) {
                    CameraC720SignalTestFragment.Od(this.this$0).I.setText(R.string.camera_before_install_wifi_bad);
                    CameraC720SignalTestFragment.Od(this.this$0).f31734p.setImageResource(2131235974);
                    CameraC720SignalTestFragment.Od(this.this$0).f31734p.setVisibility(0);
                    CameraC720SignalTestFragment.Od(this.this$0).H.setText(R.string.common_bad);
                    CameraC720SignalTestFragment.Od(this.this$0).H.setVisibility(0);
                    CameraC720SignalTestFragment.Od(this.this$0).I.setVisibility(0);
                    return;
                }
                if (invoke.intValue() == y.f76483a) {
                    CameraC720SignalTestFragment.Od(this.this$0).H.setVisibility(8);
                    CameraC720SignalTestFragment.Od(this.this$0).I.setVisibility(8);
                    CameraC720SignalTestFragment.Od(this.this$0).f31734p.setVisibility(8);
                    CameraC720SignalTestFragment.Od(this.this$0).I.setText(R.string.camera_before_install_wifi_not_open);
                    CameraC720SignalTestFragment.Od(this.this$0).I.setVisibility(0);
                    CameraC720SignalTestFragment.Od(this.this$0).f31732k.setVisibility(0);
                    CameraC720SignalTestFragment.Od(this.this$0).f31732k.setImageResource(R.drawable.no_wifi_connect);
                }
            }
        };
        q qVarG = qVarP.G(new df0.g() { // from class: com.tplink.iot.view.quicksetup.camera.c720installguide.pages.g
            @Override // df0.g
            public final void accept(Object obj) {
                CameraC720SignalTestFragment.de(lVar3, obj);
            }
        });
        final l<Throwable, pf0.j> lVar4 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720SignalTestFragment$doOnPrimaryButtonRefreshClick$7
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
                CameraC720SignalTestFragment.Od(this.this$0).H.setVisibility(8);
                CameraC720SignalTestFragment.Od(this.this$0).I.setVisibility(8);
                CameraC720SignalTestFragment.Od(this.this$0).f31734p.setVisibility(8);
                CameraC720SignalTestFragment.Od(this.this$0).I.setText(R.string.camera_before_install_wifi_not_open);
                CameraC720SignalTestFragment.Od(this.this$0).I.setVisibility(0);
                CameraC720SignalTestFragment.Od(this.this$0).f31732k.setVisibility(0);
                CameraC720SignalTestFragment.Od(this.this$0).f31732k.setImageResource(R.drawable.no_wifi_connect);
            }
        };
        io.reactivex.disposables.b bVarL0 = qVarG.E(new df0.g() { // from class: com.tplink.iot.view.quicksetup.camera.c720installguide.pages.h
            @Override // df0.g
            public final void accept(Object obj) {
                CameraC720SignalTestFragment.fe(lVar4, obj);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "override fun doOnPrimary…mpositeDisposable)\n\n    }");
        ku.a.a(bVarL0, gd().getCompositeDisposable());
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    public void sd() {
        BasePageFragment.Vc(this, CameraC720CheckLineBoxFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    /* JADX INFO: renamed from: yd */
    protected CameraC720InstallGuideViewData getMViewData() {
        return new CameraC720InstallGuideViewData(R.string.onboarding_sub_camera_install_test_wifi_signal, Integer.valueOf(R.string.camera_before_install_signal_content), Integer.valueOf(R.mipmap.c720_test_signal), 0, Integer.valueOf(R.string.common_next), null, 40, null);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    public void pd() {
    }
}
