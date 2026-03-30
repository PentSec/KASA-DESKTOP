package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
import com.tplinkra.iot.devices.common.DeviceState;
import en.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;
import x7.i;
import yn.c;

/* JADX INFO: compiled from: ActivityZoneOverviewComponentViewV2.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 E2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u0004:\u0002FGB\u0011\b\u0016\u0012\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?B\u001b\b\u0016\u0012\u0006\u0010=\u001a\u00020<\u0012\b\u0010A\u001a\u0004\u0018\u00010@¢\u0006\u0004\b>\u0010BB#\b\u0016\u0012\u0006\u0010=\u001a\u00020<\u0012\b\u0010A\u001a\u0004\u0018\u00010@\u0012\u0006\u0010C\u001a\u00020\f¢\u0006\u0004\b>\u0010DJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0014J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\tH\u0016J\u0016\u0010\u001c\u001a\u00020\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016J\u001f\u0010!\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\f¢\u0006\u0004\b!\u0010\"J\u0006\u0010#\u001a\u00020\fJ\b\u0010$\u001a\u00020\u0005H\u0016R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010-R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010 \u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006H"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewComponentViewV2;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFrameLayout;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/e;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/d;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/b;", "Lpf0/j;", "B", "M", "K", "", "isPatrolOn", "isTrackingOn", "", "presetIndex", "O", "onFinishInflate", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewComponentViewV2$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setActivityZoneOverviewListener", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "setFragmentManager", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "shouldLoad", "g", "", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/f;", "overviewViewModels", "Ub", "V0", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "detectionType", "G", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/Integer;)V", "getTotalNumberOfZones", "W8", "Landroidx/recyclerview/widget/RecyclerView;", "e", "Landroidx/recyclerview/widget/RecyclerView;", "overViewListView", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewListAdapterV2;", "f", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewListAdapterV2;", "overviewAdapter", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewComponentViewV2$a;", "overviewListener", "i", "Landroidx/fragment/app/FragmentManager;", "k", "Z", "isShowingStopPatrolDialog", "o", "Lcom/tplinkra/iot/devices/DeviceContext;", "p", "Ljava/lang/Integer;", "Len/a$d;", "q", "Len/a$d;", "itemClickSupportListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "s", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ActivityZoneOverviewComponentViewV2 extends AbstractMvpFrameLayout<com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e, com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.d> implements com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e, com.tplink.hellotp.features.device.detail.camera.pantilt.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private RecyclerView overViewListView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ActivityZoneOverviewListAdapterV2 overviewAdapter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a overviewListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private FragmentManager fragmentManager;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isShowingStopPatrolDialog;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Integer detectionType;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final a.d itemClickSupportListener;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f16071r;

    /* JADX INFO: compiled from: ActivityZoneOverviewComponentViewV2.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewComponentViewV2$a;", "", "", "presetIndex", "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "shouldLoad", "g", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void A(int i11);

        void g(boolean z11);
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewComponentViewV2.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewComponentViewV2$c", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements c.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f16073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f16074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f16075d;

        c(boolean z11, boolean z12, int i11) {
            this.f16073b = z11;
            this.f16074c = z12;
            this.f16075d = i11;
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            DeviceContext deviceContext = ActivityZoneOverviewComponentViewV2.this.deviceContext;
            if (deviceContext != null) {
                ActivityZoneOverviewComponentViewV2 activityZoneOverviewComponentViewV2 = ActivityZoneOverviewComponentViewV2.this;
                boolean z11 = this.f16073b;
                boolean z12 = this.f16074c;
                int i12 = this.f16075d;
                ((com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.d) ((AbstractMvpFrameLayout) activityZoneOverviewComponentViewV2).f22612a).V(deviceContext, z11, z12, i12);
                ((com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.d) ((AbstractMvpFrameLayout) activityZoneOverviewComponentViewV2).f22612a).h(deviceContext, i12 - 1);
            }
            snackbarDialogStyle.f();
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewComponentViewV2.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewComponentViewV2$d", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements c.b {
        d() {
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            snackbarDialogStyle.f();
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewComponentViewV2.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewComponentViewV2$e", "Lcom/google/android/material/snackbar/Snackbar$Callback;", "Lcom/google/android/material/snackbar/Snackbar;", "transientBottomBar", "", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "onDismissed", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e extends Snackbar.Callback {
        e() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.material.snackbar.Snackbar.Callback, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
        public void onDismissed(Snackbar snackbar, int i11) {
            super.onDismissed(snackbar, i11);
            ActivityZoneOverviewComponentViewV2.this.isShowingStopPatrolDialog = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityZoneOverviewComponentViewV2(Context context) {
        super(context);
        j.h(context, "context");
        this.f16071r = new LinkedHashMap();
        this.detectionType = 0;
        this.itemClickSupportListener = new a.d() { // from class: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.b
            @Override // en.a.d
            public final void W9(RecyclerView recyclerView, int i11, View view) {
                ActivityZoneOverviewComponentViewV2.E(this.f16125a, recyclerView, i11, view);
            }
        };
    }

    private final void B() {
        List<ActivityZoneOverviewItemViewModel> listA = ActivityZoneOverviewItemViewModel.INSTANCE.a();
        ActivityZoneOverviewListAdapterV2 activityZoneOverviewListAdapterV2 = new ActivityZoneOverviewListAdapterV2();
        this.overviewAdapter = activityZoneOverviewListAdapterV2;
        activityZoneOverviewListAdapterV2.p(listA);
        RecyclerView recyclerView = this.overViewListView;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.overviewAdapter);
        }
        RecyclerView recyclerView2 = this.overViewListView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new GridLayoutManager(getContext(), 2));
        }
        en.a.f(this.overViewListView).g(this.itemClickSupportListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(ActivityZoneOverviewComponentViewV2 this$0, RecyclerView recyclerView, int i11, View view) {
        List<ActivityZoneOverviewItemViewModel> listM;
        ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel;
        PresetAttribute presetAttribute;
        boolean zBooleanValue;
        pf0.j jVar;
        j.h(this$0, "this$0");
        ActivityZoneOverviewListAdapterV2 activityZoneOverviewListAdapterV2 = this$0.overviewAdapter;
        pf0.j jVar2 = null;
        if (activityZoneOverviewListAdapterV2 != null && (listM = activityZoneOverviewListAdapterV2.m()) != null && (activityZoneOverviewItemViewModel = listM.get(i11)) != null && (presetAttribute = activityZoneOverviewItemViewModel.getPresetAttribute()) != null) {
            DeviceContext deviceContext = this$0.deviceContext;
            DeviceState deviceState = deviceContext != null ? deviceContext.getDeviceState() : null;
            CameraDeviceState cameraDeviceState = deviceState instanceof CameraDeviceState ? (CameraDeviceState) deviceState : null;
            Boolean patrolModeOn = cameraDeviceState != null ? cameraDeviceState.getPatrolModeOn() : null;
            boolean zBooleanValue2 = false;
            if (patrolModeOn == null) {
                zBooleanValue = false;
            } else {
                j.g(patrolModeOn, "cameraDeviceState?.patrolModeOn?: false");
                zBooleanValue = patrolModeOn.booleanValue();
            }
            Boolean motionTrackingOn = cameraDeviceState != null ? cameraDeviceState.getMotionTrackingOn() : null;
            if (motionTrackingOn != null) {
                j.g(motionTrackingOn, "cameraDeviceState?.motionTrackingOn?: false");
                zBooleanValue2 = motionTrackingOn.booleanValue();
            }
            if (zBooleanValue || zBooleanValue2) {
                Integer index = presetAttribute.getIndex();
                j.g(index, "presetAttribute.index");
                this$0.O(zBooleanValue, zBooleanValue2, index.intValue());
                jVar = pf0.j.f86523a;
            } else {
                com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.d dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.d) this$0.f22612a;
                if (dVar != null) {
                    dVar.h(this$0.deviceContext, i11);
                }
                a aVar = this$0.overviewListener;
                if (aVar != null) {
                    Integer index2 = presetAttribute.getIndex();
                    j.g(index2, "presetAttribute.index");
                    aVar.A(index2.intValue());
                    jVar = pf0.j.f86523a;
                }
            }
            jVar2 = jVar;
        }
        if (jVar2 == null) {
            this$0.M();
        }
    }

    private final void K() {
        FragmentManager fragmentManager = this.fragmentManager;
        if (fragmentManager != null) {
            DeviceContext deviceContext = this.deviceContext;
            AddViewPortBottomSheetDialog addViewPortBottomSheetDialogRc = AddViewPortBottomSheetDialog.Rc(deviceContext != null ? deviceContext.getDeviceId() : null);
            addViewPortBottomSheetDialogRc.Tc(this);
            addViewPortBottomSheetDialogRc.show(fragmentManager, "AddViewPortBottomSheetDialog");
        }
    }

    private final void M() {
        new TPMaterialDialogV2.Builder(getContext()).i(p.add_viewport_first, u7.f.common_iot_dark_black).o(p.add_viewport, u7.f.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.c
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                ActivityZoneOverviewComponentViewV2.N(this.f16126a, view);
            }
        }).l(p.common_later, u7.f.common_iot_light_black, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(ActivityZoneOverviewComponentViewV2 this$0, View view) {
        j.h(this$0, "this$0");
        this$0.K();
    }

    private final void O(boolean z11, boolean z12, int i11) {
        String string;
        if (this.isShowingStopPatrolDialog) {
            return;
        }
        if (z11 && z12) {
            string = getResources().getString(p.kc_detail_stop_patrol_and_motion_tracking_message);
            j.g(string, "resources.getString(R.st…_motion_tracking_message)");
        } else if (z11) {
            string = getResources().getString(p.kc_detail_stop_patrol_message);
            j.g(string, "resources.getString(R.st…tail_stop_patrol_message)");
        } else {
            string = getResources().getString(p.kc_detail_stop_motion_tracking_message);
            j.g(string, "resources.getString(R.st…_motion_tracking_message)");
        }
        String string2 = getResources().getString(p.button_stop);
        j.g(string2, "resources.getString(R.string.button_stop)");
        new yn.c(string, string2, getResources().getString(p.button_cancel), u7.j.layout_snackbar_dialog_negative_style).i(new c(z11, z12, i11)).j(new d()).k(new e()).h(3).c(this).g();
        this.isShowingStopPatrolDialog = true;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.d i1() {
        com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor = (com.tplink.hellotp.domain.device.camera.preset.a) i.u().h().get(com.tplink.hellotp.domain.device.camera.preset.a.class);
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        j.g(getCameraPresetsInteractor, "getCameraPresetsInteractor");
        return new ActivityZoneOverviewPresenter(aVarS, getCameraPresetsInteractor);
    }

    public final void G(DeviceContext deviceContext, Integer detectionType) {
        j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
        this.detectionType = detectionType;
        com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.d dVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.d) this.f22612a;
        if (dVar != null) {
            dVar.D7(deviceContext, detectionType);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e
    public void Ub(List<ActivityZoneOverviewItemViewModel> overviewViewModels) {
        j.h(overviewViewModels, "overviewViewModels");
        ActivityZoneOverviewListAdapterV2 activityZoneOverviewListAdapterV2 = this.overviewAdapter;
        if (activityZoneOverviewListAdapterV2 != null) {
            activityZoneOverviewListAdapterV2.p(overviewViewModels);
        }
        ActivityZoneOverviewListAdapterV2 activityZoneOverviewListAdapterV22 = this.overviewAdapter;
        if (activityZoneOverviewListAdapterV22 != null) {
            activityZoneOverviewListAdapterV22.notifyDataSetChanged();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e
    public void V0(int i11) {
        a aVar = this.overviewListener;
        if (aVar != null) {
            aVar.A(i11);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.b
    public void W8() {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            g(true);
            G(deviceContext, this.detectionType);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.e
    public void g(boolean z11) {
        a aVar = this.overviewListener;
        if (aVar != null) {
            aVar.g(z11);
        }
    }

    public final int getTotalNumberOfZones() {
        ActivityZoneOverviewListAdapterV2 activityZoneOverviewListAdapterV2 = this.overviewAdapter;
        List<ActivityZoneOverviewItemViewModel> listM = activityZoneOverviewListAdapterV2 != null ? activityZoneOverviewListAdapterV2.m() : null;
        if (listM == null) {
            return 0;
        }
        Iterator<ActivityZoneOverviewItemViewModel> it = listM.iterator();
        int size = 0;
        while (it.hasNext()) {
            List<DetectArea> listA = it.next().a();
            size += listA != null ? listA.size() : 0;
        }
        return size;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.overViewListView = (RecyclerView) p(u7.i.list_overview);
        B();
        setPresenter(i1());
    }

    public View p(int i11) {
        Map<Integer, View> map = this.f16071r;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    public final void setActivityZoneOverviewListener(a listener) {
        j.h(listener, "listener");
        this.overviewListener = listener;
    }

    public final void setFragmentManager(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityZoneOverviewComponentViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f16071r = new LinkedHashMap();
        this.detectionType = 0;
        this.itemClickSupportListener = new a.d() { // from class: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.b
            @Override // en.a.d
            public final void W9(RecyclerView recyclerView, int i11, View view) {
                ActivityZoneOverviewComponentViewV2.E(this.f16125a, recyclerView, i11, view);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityZoneOverviewComponentViewV2(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f16071r = new LinkedHashMap();
        this.detectionType = 0;
        this.itemClickSupportListener = new a.d() { // from class: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.b
            @Override // en.a.d
            public final void W9(RecyclerView recyclerView, int i112, View view) {
                ActivityZoneOverviewComponentViewV2.E(this.f16125a, recyclerView, i112, view);
            }
        };
    }
}
