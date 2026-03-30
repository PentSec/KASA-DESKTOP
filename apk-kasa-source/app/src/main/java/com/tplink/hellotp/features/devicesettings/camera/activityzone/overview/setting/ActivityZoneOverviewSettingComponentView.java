package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting;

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
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewItemViewModel;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.AddViewPortBottomSheetDialog;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
import com.tplinkra.iot.devices.common.DeviceState;
import en.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.f;
import u7.p;
import x7.i;
import yn.c;

/* JADX INFO: compiled from: ActivityZoneOverviewSettingComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 X2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u0004:\u0002YZB\u0011\b\u0016\u0012\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RB\u001b\b\u0016\u0012\u0006\u0010P\u001a\u00020O\u0012\b\u0010T\u001a\u0004\u0018\u00010S¢\u0006\u0004\bQ\u0010UB#\b\u0016\u0012\u0006\u0010P\u001a\u00020O\u0012\b\u0010T\u001a\u0004\u0018\u00010S\u0012\u0006\u0010V\u001a\u00020\u0011¢\u0006\u0004\bQ\u0010WJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J \u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0005H\u0014J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015J\u0010\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u000eH\u0016J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u000eH\u0016J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u000eH\u0016J\u0016\u0010#\u001a\u00020\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0!H\u0016J\u0016\u0010$\u001a\u00020\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0!H\u0016J\u0016\u0010%\u001a\u00020\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0!H\u0016J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u000e\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020'J\u0006\u0010*\u001a\u00020\u0011J\b\u0010+\u001a\u00020\u0005H\u0016R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00104R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00109R\u0016\u0010@\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00109R\u0018\u0010C\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010BR\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010J\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010GR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006["}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingComponentView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFrameLayout;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/d;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/c;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/b;", "Lpf0/j;", ExifInterface.LONGITUDE_EAST, "O", "N", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/f;", "B", "", "isPatrolOn", "isTrackingOn", "", "presetIndex", ExifInterface.LATITUDE_SOUTH, "onFinishInflate", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingComponentView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setActivityZoneOverviewListener", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "setFragmentManager", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, PreviewAudio.AUDIO_ENABLE, "N0", "z0", "shouldLoad", "g", "", "overviewViewModels", "g4", "ye", "rg", "V0", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "M", "getTotalNumberOfZones", "W8", "Landroidx/recyclerview/widget/RecyclerView;", "e", "Landroidx/recyclerview/widget/RecyclerView;", "overViewListView", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingListAdapter;", "f", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingListAdapter;", "overviewAdapter", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingComponentView$a;", "overviewListener", "i", "Landroidx/fragment/app/FragmentManager;", "k", "Z", "isShowingStopPatrolDialog", "o", "Lcom/tplinkra/iot/devices/DeviceContext;", "p", "motionHasUpdated", "q", "personHasUpdated", "r", "Ljava/lang/Boolean;", "motionDetectEnableStatus", "s", "personDetectEnableStatus", "v", "Ljava/util/List;", "motionViewModels", "w", "personViewModels", "Len/a$d;", "x", "Len/a$d;", "itemClickSupportListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "z", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ActivityZoneOverviewSettingComponentView extends AbstractMvpFrameLayout<com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d, com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c> implements com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d, com.tplink.hellotp.features.device.detail.camera.pantilt.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private RecyclerView overViewListView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ActivityZoneOverviewSettingListAdapter overviewAdapter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a overviewListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private FragmentManager fragmentManager;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isShowingStopPatrolDialog;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean motionHasUpdated;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean personHasUpdated;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Boolean motionDetectEnableStatus;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private Boolean personDetectEnableStatus;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private List<ActivityZoneOverviewItemViewModel> motionViewModels;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private List<ActivityZoneOverviewItemViewModel> personViewModels;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final a.d itemClickSupportListener;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f16149y;

    /* JADX INFO: compiled from: ActivityZoneOverviewSettingComponentView.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\t\u001a\u00020\u0004H&J\b\u0010\n\u001a\u00020\u0004H&¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingComponentView$a;", "", "", "presetIndex", "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "shouldLoad", "g", "g2", "l5", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void A(int i11);

        void g(boolean z11);

        void g2();

        void l5();
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewSettingComponentView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingComponentView$c", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements c.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f16151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f16152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f16153d;

        c(boolean z11, boolean z12, int i11) {
            this.f16151b = z11;
            this.f16152c = z12;
            this.f16153d = i11;
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            DeviceContext deviceContext = ActivityZoneOverviewSettingComponentView.this.deviceContext;
            if (deviceContext != null) {
                ActivityZoneOverviewSettingComponentView activityZoneOverviewSettingComponentView = ActivityZoneOverviewSettingComponentView.this;
                boolean z11 = this.f16151b;
                boolean z12 = this.f16152c;
                int i12 = this.f16153d;
                ((com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c) ((AbstractMvpFrameLayout) activityZoneOverviewSettingComponentView).f22612a).V(deviceContext, z11, z12, i12);
                ((com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c) ((AbstractMvpFrameLayout) activityZoneOverviewSettingComponentView).f22612a).h(deviceContext, i12 - 1);
            }
            snackbarDialogStyle.f();
        }
    }

    /* JADX INFO: compiled from: ActivityZoneOverviewSettingComponentView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingComponentView$d", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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

    /* JADX INFO: compiled from: ActivityZoneOverviewSettingComponentView.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingComponentView$e", "Lcom/google/android/material/snackbar/Snackbar$Callback;", "Lcom/google/android/material/snackbar/Snackbar;", "transientBottomBar", "", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "onDismissed", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e extends Snackbar.Callback {
        e() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.material.snackbar.Snackbar.Callback, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
        public void onDismissed(Snackbar snackbar, int i11) {
            super.onDismissed(snackbar, i11);
            ActivityZoneOverviewSettingComponentView.this.isShowingStopPatrolDialog = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityZoneOverviewSettingComponentView(Context context) {
        super(context);
        j.h(context, "context");
        this.f16149y = new LinkedHashMap();
        this.motionViewModels = new ArrayList();
        this.personViewModels = new ArrayList();
        this.itemClickSupportListener = new a.d() { // from class: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.a
            @Override // en.a.d
            public final void W9(RecyclerView recyclerView, int i11, View view) {
                ActivityZoneOverviewSettingComponentView.G(this.f16193a, recyclerView, i11, view);
            }
        };
    }

    private final List<ActivityZoneOverviewItemViewModel> B() {
        Boolean bool = this.motionDetectEnableStatus;
        Boolean bool2 = Boolean.TRUE;
        if (!j.c(bool, bool2) || !j.c(this.personDetectEnableStatus, bool2)) {
            return j.c(this.personDetectEnableStatus, bool2) ? this.personViewModels : this.motionViewModels;
        }
        if ((!this.motionViewModels.isEmpty()) && (!this.personViewModels.isEmpty()) && this.motionViewModels.size() == this.personViewModels.size()) {
            int size = this.motionViewModels.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.motionViewModels.get(i11).i(this.personViewModels.get(i11).c());
            }
        }
        return this.motionViewModels;
    }

    private final void E() {
        List<ActivityZoneOverviewItemViewModel> listA = ActivityZoneOverviewItemViewModel.INSTANCE.a();
        ActivityZoneOverviewSettingListAdapter activityZoneOverviewSettingListAdapter = new ActivityZoneOverviewSettingListAdapter();
        this.overviewAdapter = activityZoneOverviewSettingListAdapter;
        activityZoneOverviewSettingListAdapter.p(listA);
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
    public static final void G(ActivityZoneOverviewSettingComponentView this$0, RecyclerView recyclerView, int i11, View view) {
        List<ActivityZoneOverviewItemViewModel> listM;
        ActivityZoneOverviewItemViewModel activityZoneOverviewItemViewModel;
        PresetAttribute presetAttribute;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        pf0.j jVar;
        j.h(this$0, "this$0");
        try {
            ActivityZoneOverviewSettingListAdapter activityZoneOverviewSettingListAdapter = this$0.overviewAdapter;
            pf0.j jVar2 = null;
            if (activityZoneOverviewSettingListAdapter != null && (listM = activityZoneOverviewSettingListAdapter.m()) != null && (activityZoneOverviewItemViewModel = listM.get(i11)) != null && (presetAttribute = activityZoneOverviewItemViewModel.getPresetAttribute()) != null) {
                DeviceContext deviceContext = this$0.deviceContext;
                DeviceState deviceState = deviceContext != null ? deviceContext.getDeviceState() : null;
                CameraDeviceState cameraDeviceState = deviceState instanceof CameraDeviceState ? (CameraDeviceState) deviceState : null;
                Boolean patrolModeOn = cameraDeviceState != null ? cameraDeviceState.getPatrolModeOn() : null;
                if (patrolModeOn == null) {
                    zBooleanValue = false;
                } else {
                    j.g(patrolModeOn, "cameraDeviceState?.patrolModeOn?: false");
                    zBooleanValue = patrolModeOn.booleanValue();
                }
                Boolean motionTrackingOn = cameraDeviceState != null ? cameraDeviceState.getMotionTrackingOn() : null;
                if (motionTrackingOn == null) {
                    zBooleanValue2 = false;
                } else {
                    j.g(motionTrackingOn, "cameraDeviceState?.motionTrackingOn?: false");
                    zBooleanValue2 = motionTrackingOn.booleanValue();
                }
                if (zBooleanValue || zBooleanValue2) {
                    Integer index = presetAttribute.getIndex();
                    j.g(index, "presetAttribute.index");
                    this$0.S(zBooleanValue, zBooleanValue2, index.intValue());
                    jVar = pf0.j.f86523a;
                } else {
                    com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c cVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c) this$0.f22612a;
                    if (cVar != null) {
                        cVar.h(this$0.deviceContext, i11);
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
                this$0.O();
            }
        } catch (Exception e11) {
            qb0.a.g("ActivityZoneOverviewSettingComponentView", e11, "error overview item clicked", new Object[0]);
        }
    }

    private final void K() {
        DeviceContext deviceContext = this.deviceContext;
        Boolean bool = this.motionDetectEnableStatus;
        Boolean bool2 = this.personDetectEnableStatus;
        if (deviceContext == null || bool == null || bool2 == null) {
            return;
        }
        boolean zBooleanValue = bool2.booleanValue();
        boolean zBooleanValue2 = bool.booleanValue();
        com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c cVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c) this.f22612a;
        if (cVar != null) {
            cVar.X1(deviceContext, zBooleanValue2, zBooleanValue);
        }
    }

    private final void N() {
        FragmentManager fragmentManager = this.fragmentManager;
        if (fragmentManager != null) {
            DeviceContext deviceContext = this.deviceContext;
            AddViewPortBottomSheetDialog addViewPortBottomSheetDialogRc = AddViewPortBottomSheetDialog.Rc(deviceContext != null ? deviceContext.getDeviceId() : null);
            addViewPortBottomSheetDialogRc.Tc(this);
            addViewPortBottomSheetDialogRc.show(fragmentManager, "AddViewPortBottomSheetDialog");
        }
    }

    private final void O() {
        new TPMaterialDialogV2.Builder(getContext()).i(p.add_viewport_first, f.common_iot_dark_black).o(p.add_viewport, f.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.b
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                ActivityZoneOverviewSettingComponentView.P(this.f16194a, view);
            }
        }).l(p.common_later, f.common_iot_light_black, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(ActivityZoneOverviewSettingComponentView this$0, View view) {
        j.h(this$0, "this$0");
        this$0.N();
    }

    private final void S(boolean z11, boolean z12, int i11) {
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

    private final void V() {
        if (this.motionHasUpdated || j.c(this.motionDetectEnableStatus, Boolean.FALSE)) {
            if (this.personHasUpdated || j.c(this.personDetectEnableStatus, Boolean.FALSE)) {
                ActivityZoneOverviewSettingListAdapter activityZoneOverviewSettingListAdapter = this.overviewAdapter;
                if (activityZoneOverviewSettingListAdapter != null) {
                    activityZoneOverviewSettingListAdapter.p(B());
                }
                ActivityZoneOverviewSettingListAdapter activityZoneOverviewSettingListAdapter2 = this.overviewAdapter;
                if (activityZoneOverviewSettingListAdapter2 != null) {
                    activityZoneOverviewSettingListAdapter2.notifyDataSetChanged();
                }
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.c i1() {
        com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor = (com.tplink.hellotp.domain.device.camera.preset.a) i.u().h().get(com.tplink.hellotp.domain.device.camera.preset.a.class);
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        j.g(getCameraPresetsInteractor, "getCameraPresetsInteractor");
        return new ActivityZoneOverviewSettingPresenter(aVarS, getCameraPresetsInteractor);
    }

    public final void M(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        this.deviceContext = deviceContext;
        this.motionHasUpdated = false;
        this.personHasUpdated = false;
        this.motionDetectEnableStatus = null;
        this.personDetectEnableStatus = null;
        getPresenter().S(deviceContext);
        getPresenter().t(deviceContext);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d
    public void N0(boolean z11) {
        this.motionDetectEnableStatus = Boolean.valueOf(z11);
        K();
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d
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
            M(deviceContext);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d
    public void g(boolean z11) {
        a aVar = this.overviewListener;
        if (aVar != null) {
            aVar.g(z11);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d
    public void g4(List<ActivityZoneOverviewItemViewModel> overviewViewModels) {
        j.h(overviewViewModels, "overviewViewModels");
        this.motionHasUpdated = true;
        a aVar = this.overviewListener;
        if (aVar != null) {
            aVar.g2();
        }
        this.motionViewModels.clear();
        this.motionViewModels.addAll(overviewViewModels);
        V();
    }

    public final int getTotalNumberOfZones() {
        ActivityZoneOverviewSettingListAdapter activityZoneOverviewSettingListAdapter = this.overviewAdapter;
        List<ActivityZoneOverviewItemViewModel> listM = activityZoneOverviewSettingListAdapter != null ? activityZoneOverviewSettingListAdapter.m() : null;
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
        E();
        setPresenter(i1());
    }

    public View p(int i11) {
        Map<Integer, View> map = this.f16149y;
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

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d
    public void rg(List<ActivityZoneOverviewItemViewModel> overviewViewModels) {
        j.h(overviewViewModels, "overviewViewModels");
        ActivityZoneOverviewSettingListAdapter activityZoneOverviewSettingListAdapter = this.overviewAdapter;
        if (activityZoneOverviewSettingListAdapter != null) {
            activityZoneOverviewSettingListAdapter.p(overviewViewModels);
        }
        ActivityZoneOverviewSettingListAdapter activityZoneOverviewSettingListAdapter2 = this.overviewAdapter;
        if (activityZoneOverviewSettingListAdapter2 != null) {
            activityZoneOverviewSettingListAdapter2.notifyDataSetChanged();
        }
    }

    public final void setActivityZoneOverviewListener(a listener) {
        j.h(listener, "listener");
        this.overviewListener = listener;
    }

    public final void setFragmentManager(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d
    public void ye(List<ActivityZoneOverviewItemViewModel> overviewViewModels) {
        j.h(overviewViewModels, "overviewViewModels");
        this.personHasUpdated = true;
        a aVar = this.overviewListener;
        if (aVar != null) {
            aVar.l5();
        }
        this.personViewModels.clear();
        this.personViewModels.addAll(overviewViewModels);
        V();
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.d
    public void z0(boolean z11) {
        this.personDetectEnableStatus = Boolean.valueOf(z11);
        K();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityZoneOverviewSettingComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f16149y = new LinkedHashMap();
        this.motionViewModels = new ArrayList();
        this.personViewModels = new ArrayList();
        this.itemClickSupportListener = new a.d() { // from class: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.a
            @Override // en.a.d
            public final void W9(RecyclerView recyclerView, int i11, View view) {
                ActivityZoneOverviewSettingComponentView.G(this.f16193a, recyclerView, i11, view);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityZoneOverviewSettingComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f16149y = new LinkedHashMap();
        this.motionViewModels = new ArrayList();
        this.personViewModels = new ArrayList();
        this.itemClickSupportListener = new a.d() { // from class: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.a
            @Override // en.a.d
            public final void W9(RecyclerView recyclerView, int i112, View view) {
                ActivityZoneOverviewSettingComponentView.G(this.f16193a, recyclerView, i112, view);
            }
        };
    }
}
