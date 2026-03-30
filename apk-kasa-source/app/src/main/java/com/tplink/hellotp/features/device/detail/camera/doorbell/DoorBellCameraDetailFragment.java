package com.tplink.hellotp.features.device.detail.camera.doorbell;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment;
import com.tplink.hellotp.features.device.detail.camera.doorbell.DoorBellCameraDetailFragment;
import com.tplink.hellotp.features.device.quickresponse.QuickResponseBottomSheet;
import com.tplink.hellotp.features.device.quickresponse.QuickResponseMessageAdapter;
import com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.DoNotDisturbScheduleListActivity;
import com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.statusview.DoNotDisturbVisibilityHelper;
import com.tplink.hellotp.features.kasacare.d;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.DoNotDisturbSwitchState;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.QuickResponseFile;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.t;
import u7.h;
import u7.i;
import u7.p;
import zb.a;
import zb.e;

/* JADX INFO: compiled from: DoorBellCameraDetailFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 72\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u00018B\u0007¢\u0006\u0004\b5\u00106J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J \u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u001a\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\u001a\u0010\u001b\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u000bH\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u0006H\u0014J\b\u0010\u001e\u001a\u00020\u0006H\u0014J\b\u0010\u001f\u001a\u00020\u0006H\u0014J\u0012\u0010\"\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 H\u0016R\u0016\u0010%\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101¨\u00069"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/doorbell/DoorBellCameraDetailFragment;", "Lcom/tplink/hellotp/features/device/detail/camera/common/AbstractCameraDetailFragment;", "Lzb/b;", "Lzb/a;", "Landroid/view/View;", "view", "Lpf0/j;", "Wh", "Rh", "Xh", "Qh", "", "isUp", "isShowAfterAnim", "Yh", "Vh", "Ph", "", "Xf", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "X", "hd", "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "mediaData", "hasDecodingStarted", "Yb", "l6", "hh", "xh", "ih", "Lcom/tplinkra/camera/network/MediaStreamResponse;", StreamControlType.RESPONSE, "r1", "J4", "Z", "isSupportQuickResponse", "K4", "isQuickResponseShowing", "Lcom/tplink/hellotp/ui/CheckableImageView;", "L4", "Lcom/tplink/hellotp/ui/CheckableImageView;", "quickResponseView", "Landroidx/recyclerview/widget/RecyclerView;", "M4", "Landroidx/recyclerview/widget/RecyclerView;", "rvQuickResponseFullScreen", "N4", "Landroid/view/View;", "layoutCameraAction", "O4", "btnDoNotDisturb", "<init>", "()V", "Q4", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DoorBellCameraDetailFragment extends AbstractCameraDetailFragment<zb.b, a> implements zb.b {

    /* JADX INFO: renamed from: Q4, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String R4 = DoorBellCameraDetailFragment.class.getSimpleName();

    /* JADX INFO: renamed from: J4, reason: from kotlin metadata */
    private boolean isSupportQuickResponse;

    /* JADX INFO: renamed from: K4, reason: from kotlin metadata */
    private boolean isQuickResponseShowing;

    /* JADX INFO: renamed from: L4, reason: from kotlin metadata */
    private CheckableImageView quickResponseView;

    /* JADX INFO: renamed from: M4, reason: from kotlin metadata */
    private RecyclerView rvQuickResponseFullScreen;

    /* JADX INFO: renamed from: N4, reason: from kotlin metadata */
    private View layoutCameraAction;

    /* JADX INFO: renamed from: O4, reason: from kotlin metadata */
    private View btnDoNotDisturb;
    public Map<Integer, View> P4 = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.camera.doorbell.DoorBellCameraDetailFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DoorBellCameraDetailFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u001c\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/doorbell/DoorBellCameraDetailFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "isWatchLive", "Lcom/tplink/hellotp/features/device/detail/camera/doorbell/DoorBellCameraDetailFragment;", "a", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final DoorBellCameraDetailFragment a(DeviceContext deviceContext, boolean isWatchLive) {
            j.h(deviceContext, "deviceContext");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            bundle.putBoolean("EXTRA_IS_WATCH_LIVE", isWatchLive);
            DoorBellCameraDetailFragment doorBellCameraDetailFragment = new DoorBellCameraDetailFragment();
            doorBellCameraDetailFragment.setArguments(bundle);
            return doorBellCameraDetailFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DoorBellCameraDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/doorbell/DoorBellCameraDetailFragment$b", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "Lpf0/j;", "onAnimationStart", "onAnimationEnd", "onAnimationRepeat", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f13107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f13108b;

        b(View view, boolean z11) {
            this.f13107a = view;
            this.f13108b = z11;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j.h(animation, "animation");
            this.f13107a.setVisibility(this.f13108b ? 0 : 4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            j.h(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            j.h(animation, "animation");
        }
    }

    private final void Qh() {
        CheckableImageView checkableImageView = this.quickResponseView;
        RecyclerView recyclerView = null;
        if (checkableImageView == null) {
            j.y("quickResponseView");
            checkableImageView = null;
        }
        checkableImageView.setChecked(false);
        View view = this.layoutCameraAction;
        if (view == null) {
            j.y("layoutCameraAction");
            view = null;
        }
        Yh(view, true, true);
        RecyclerView recyclerView2 = this.rvQuickResponseFullScreen;
        if (recyclerView2 == null) {
            j.y("rvQuickResponseFullScreen");
        } else {
            recyclerView = recyclerView2;
        }
        Yh(recyclerView, false, false);
        this.isQuickResponseShowing = false;
        l6();
    }

    private final void Rh() {
        if (!zg() && this.isQuickResponseShowing) {
            Qh();
            return;
        }
        CheckableImageView checkableImageView = this.quickResponseView;
        if (checkableImageView == null) {
            j.y("quickResponseView");
            checkableImageView = null;
        }
        checkableImageView.setChecked(false);
        if (this.A.getQuickResponseFiles() != null) {
            j.g(this.A.getQuickResponseFiles(), "deviceContext.quickResponseFiles");
            if (!r0.isEmpty()) {
                hd();
                return;
            }
        }
        e(true);
        ((a) getPresenter()).s6(this.A);
    }

    public static final DoorBellCameraDetailFragment Sh(DeviceContext deviceContext, boolean z11) {
        return INSTANCE.a(deviceContext, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Th(DoorBellCameraDetailFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Rh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uh(DoorBellCameraDetailFragment this$0, View view) {
        j.h(this$0, "this$0");
        DoNotDisturbScheduleListActivity.Companion companion = DoNotDisturbScheduleListActivity.INSTANCE;
        FragmentActivity activity = this$0.getActivity();
        DeviceContext deviceContext = this$0.A;
        j.g(deviceContext, "deviceContext");
        DeviceState deviceState = this$0.A.getDeviceState();
        j.f(deviceState, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.CameraDeviceState");
        companion.a(activity, deviceContext, ((CameraDeviceState) deviceState).getDoNotDisturbSwitchState() == DoNotDisturbSwitchState.ON);
    }

    private final void Vh() {
        DeviceContext deviceContext = this.A;
        DeviceState deviceState = deviceContext != null ? deviceContext.getDeviceState() : null;
        CameraDeviceState cameraDeviceState = deviceState instanceof CameraDeviceState ? (CameraDeviceState) deviceState : null;
        if ((cameraDeviceState != null ? cameraDeviceState.getDoNotDisturbSwitchState() : null) == DoNotDisturbSwitchState.ON) {
            this.f12826r.y(getString(p.dnd_detail_info));
        } else {
            this.f12826r.y(getString(p.kc_detail_live));
        }
    }

    private final void Wh(View view) {
        if (!this.isSupportQuickResponse || zg()) {
            return;
        }
        View viewFindViewById = view.findViewById(i.rv_quick_response_message);
        j.g(viewFindViewById, "view.findViewById(R.id.rv_quick_response_message)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.rvQuickResponseFullScreen = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            j.y("rvQuickResponseFullScreen");
            recyclerView = null;
        }
        recyclerView.setVisibility(4);
        RecyclerView recyclerView3 = this.rvQuickResponseFullScreen;
        if (recyclerView3 == null) {
            j.y("rvQuickResponseFullScreen");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView4 = this.rvQuickResponseFullScreen;
        if (recyclerView4 == null) {
            j.y("rvQuickResponseFullScreen");
            recyclerView4 = null;
        }
        recyclerView4.addItemDecoration(new DividerItemDecoration(getContext(), 1, h.divider_transparent_16, false));
        RecyclerView recyclerView5 = this.rvQuickResponseFullScreen;
        if (recyclerView5 == null) {
            j.y("rvQuickResponseFullScreen");
        } else {
            recyclerView2 = recyclerView5;
        }
        Context context = getContext();
        DeviceContext deviceContext = this.A;
        j.g(deviceContext, "deviceContext");
        recyclerView2.setAdapter(new QuickResponseMessageAdapter(context, deviceContext, new ArrayList()));
    }

    private final void Xh() {
        RecyclerView recyclerView = this.rvQuickResponseFullScreen;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            j.y("rvQuickResponseFullScreen");
            recyclerView = null;
        }
        QuickResponseMessageAdapter quickResponseMessageAdapter = (QuickResponseMessageAdapter) recyclerView.getAdapter();
        if (quickResponseMessageAdapter != null && quickResponseMessageAdapter.getItemCount() == 0) {
            List<QuickResponseFile> quickResponseFiles = this.A.getQuickResponseFiles();
            j.g(quickResponseFiles, "deviceContext.quickResponseFiles");
            quickResponseMessageAdapter.t(quickResponseFiles);
        }
        this.isQuickResponseShowing = true;
        CheckableImageView checkableImageView = this.quickResponseView;
        if (checkableImageView == null) {
            j.y("quickResponseView");
            checkableImageView = null;
        }
        checkableImageView.setChecked(true);
        View view = this.layoutCameraAction;
        if (view == null) {
            j.y("layoutCameraAction");
            view = null;
        }
        Yh(view, false, false);
        RecyclerView recyclerView3 = this.rvQuickResponseFullScreen;
        if (recyclerView3 == null) {
            j.y("rvQuickResponseFullScreen");
        } else {
            recyclerView2 = recyclerView3;
        }
        Yh(recyclerView2, true, true);
    }

    private final void Yh(View view, boolean z11, boolean z12) {
        int height = view.getHeight() * 2;
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, !z11 ? 0.0f : height, z11 ? 0.0f : height);
        translateAnimation.setAnimationListener(new b(view, z12));
        translateAnimation.setDuration(300L);
        view.startAnimation(translateAnimation);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    /* JADX INFO: renamed from: Ph, reason: merged with bridge method [inline-methods] */
    public a i1() {
        AppManager appManagerC = this.f21517a.c();
        zd0.a aVarT = zd0.a.t(this.f21517a);
        d dVar = (d) this.f21517a.h().get(d.class);
        Object obj = this.f21517a.h().get(com.tplink.hellotp.data.cvr.cvrstatus.a.class);
        j.g(obj, "app.injector.get(CameraC…usRepository::class.java)");
        com.tplink.hellotp.data.cvr.cvrstatus.a aVar = (com.tplink.hellotp.data.cvr.cvrstatus.a) obj;
        com.tplink.hellotp.features.kasacare.featurechecker.a kasaCareFeatureChecker = this.W;
        j.g(kasaCareFeatureChecker, "kasaCareFeatureChecker");
        Object obj2 = this.f21517a.h().get(com.tplink.hellotp.domain.cameracloudservice.a.class);
        j.g(obj2, "app.injector.get(QueryCa…ceInteractor::class.java)");
        com.tplink.hellotp.domain.cameracloudservice.a aVar2 = (com.tplink.hellotp.domain.cameracloudservice.a) obj2;
        Object obj3 = this.f21517a.h().get(com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a.class);
        j.g(obj3, "app.injector.get(CheckAc…upInteractor::class.java)");
        com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a aVar3 = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a) obj3;
        Object obj4 = this.f21517a.h().get(com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f.class);
        j.g(obj4, "app.injector.get(Mandato…pPersistence::class.java)");
        com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f fVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f) obj4;
        Object obj5 = this.f21517a.h().get(com.tplink.hellotp.domain.device.authentication.a.class);
        j.g(obj5, "app.injector.get(SetDevi…rdInteractor::class.java)");
        com.tplink.hellotp.domain.device.authentication.a aVar4 = (com.tplink.hellotp.domain.device.authentication.a) obj5;
        Object obj6 = this.f21517a.h().get(p8.a.class);
        j.g(obj6, "app.injector.get(Credent…ckInteractor::class.java)");
        return new e(appManagerC, aVarT, dVar, aVar, kasaCareFeatureChecker, aVar2, aVar3, fVar, aVar4, (p8.a) obj6);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, on.b
    public void X() {
        super.X();
        CheckableImageView checkableImageView = this.quickResponseView;
        if (checkableImageView == null) {
            j.y("quickResponseView");
            checkableImageView = null;
        }
        checkableImageView.setEnabled(!lg());
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    public int Xf() {
        return u7.j.fragment_door_bell_camera_detail;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, ji.q
    public void Yb(MediaData mediaData, boolean z11) {
        super.Yb(mediaData, z11);
        Vh();
    }

    public void _$_clearFindViewByIdCache() {
        this.P4.clear();
    }

    @Override // zb.b
    public void hd() {
        FragmentManager supportFragmentManager;
        e(false);
        if (!zg()) {
            Xh();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        QuickResponseBottomSheet.Companion companion = QuickResponseBottomSheet.INSTANCE;
        String deviceId = this.A.getDeviceId();
        j.g(deviceId, "deviceContext.deviceId");
        companion.b(deviceId).show(supportFragmentManager, companion.a());
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    protected void hh() {
        super.hh();
        if (this.isQuickResponseShowing) {
            return;
        }
        CheckableImageView checkableImageView = this.quickResponseView;
        CheckableImageView checkableImageView2 = null;
        if (checkableImageView == null) {
            j.y("quickResponseView");
            checkableImageView = null;
        }
        if (checkableImageView.getVisibility() == 0) {
            CheckableImageView checkableImageView3 = this.quickResponseView;
            if (checkableImageView3 == null) {
                j.y("quickResponseView");
            } else {
                checkableImageView2 = checkableImageView3;
            }
            checkableImageView2.setVisibility(4);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    protected void ih() {
        super.ih();
        if (this.isQuickResponseShowing) {
            Qh();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.fragment.TPFragment, com.tplink.hellotp.activity.TPActivity.d
    public void l6() {
        if (zg() || this.isQuickResponseShowing) {
            return;
        }
        xh();
        Fh();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        this.isSupportQuickResponse = t.r(DeviceRegistry.IPCamera.KD110, this.A.getModel(), true);
        View viewFindViewById = view.findViewById(i.button_quick_response);
        j.g(viewFindViewById, "view.findViewById(R.id.button_quick_response)");
        CheckableImageView checkableImageView = (CheckableImageView) viewFindViewById;
        this.quickResponseView = checkableImageView;
        CheckableImageView checkableImageView2 = null;
        if (checkableImageView == null) {
            j.y("quickResponseView");
            checkableImageView = null;
        }
        checkableImageView.setVisibility(this.isSupportQuickResponse ? 0 : 8);
        CheckableImageView checkableImageView3 = this.quickResponseView;
        if (checkableImageView3 == null) {
            j.y("quickResponseView");
            checkableImageView3 = null;
        }
        checkableImageView3.setEnabled(false);
        CheckableImageView checkableImageView4 = this.quickResponseView;
        if (checkableImageView4 == null) {
            j.y("quickResponseView");
        } else {
            checkableImageView2 = checkableImageView4;
        }
        checkableImageView2.setOnClickListener(new View.OnClickListener() { // from class: zb.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DoorBellCameraDetailFragment.Th(this.f93754a, view2);
            }
        });
        Wh(view);
        View viewFindViewById2 = view.findViewById(i.camera_action_layout_id);
        j.g(viewFindViewById2, "view.findViewById(R.id.camera_action_layout_id)");
        this.layoutCameraAction = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(i.do_not_disturb);
        this.btnDoNotDisturb = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(DoNotDisturbVisibilityHelper.f17012a.c(this.A) ? 0 : 8);
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: zb.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DoorBellCameraDetailFragment.Uh(this.f93755a, view2);
                }
            });
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment, ji.q
    public void r1(MediaStreamResponse mediaStreamResponse) {
        super.r1(mediaStreamResponse);
        CheckableImageView checkableImageView = this.quickResponseView;
        if (checkableImageView == null) {
            j.y("quickResponseView");
            checkableImageView = null;
        }
        checkableImageView.setEnabled(!lg());
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.common.AbstractCameraDetailFragment
    protected void xh() {
        super.xh();
        if (this.isSupportQuickResponse) {
            CheckableImageView checkableImageView = this.quickResponseView;
            CheckableImageView checkableImageView2 = null;
            if (checkableImageView == null) {
                j.y("quickResponseView");
                checkableImageView = null;
            }
            if (checkableImageView.getVisibility() != 0) {
                CheckableImageView checkableImageView3 = this.quickResponseView;
                if (checkableImageView3 == null) {
                    j.y("quickResponseView");
                } else {
                    checkableImageView2 = checkableImageView3;
                }
                checkableImageView2.setVisibility(0);
            }
        }
    }
}
