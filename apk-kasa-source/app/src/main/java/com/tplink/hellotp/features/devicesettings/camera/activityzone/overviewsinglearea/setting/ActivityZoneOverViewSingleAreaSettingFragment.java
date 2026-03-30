package com.tplink.hellotp.features.devicesettings.camera.activityzone.overviewsinglearea.setting;

import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.KCActivityZoneSettingActivityV2;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overviewsinglearea.setting.ActivityZoneOverViewSingleAreaSettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.blur.CameraSnapshotBlurImageView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import ff.a;
import ff.b;
import ff.e;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import li.c;
import x7.i;

/* JADX INFO: compiled from: ActivityZoneOverViewSingleAreaSettingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ;2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001<B\u0007¢\u0006\u0004\b9\u0010:J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\"\u0010\u000f\u001a\u00020\u00042\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J&\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\u001a\u0010\u001d\u001a\u00020\u00042\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nH\u0016J\u001a\u0010\u001e\u001a\u00020\u00042\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nH\u0016J\b\u0010\u001f\u001a\u00020\u0004H\u0016J\b\u0010 \u001a\u00020\u0004H\u0016J\u0010\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\rH\u0016J\u0010\u0010#\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\rH\u0016J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\rH\u0016R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00103\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010+R\u0016\u00104\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010+R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006="}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overviewsinglearea/setting/ActivityZoneOverViewSingleAreaSettingFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lff/b;", "Lff/a;", "Lpf0/j;", "Sd", "Od", "Gd", "Ed", "fe", "", "Lcom/tplinkra/iot/devices/camera/impl/DetectArea;", "detectAreaList", "", "isPerson", "je", "Wd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onResume", "Ld", "r", "f7", "e3", "Ga", "enableStatus", "N0", "z0", "show", "H0", "Lcom/tplinkra/iot/devices/DeviceContext;", "i", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "k", "Z", "hasRemoveAllViewPorts", "o", "Ljava/lang/Boolean;", "motionDetectEnableStatus", "p", "personDetectEnableStatus", "q", "motionDetectAreaLoadFinished", "personDetectAreaLoadFinished", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/viewport/ViewPortLayout;", "s", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/viewport/ViewPortLayout;", "viewPortLayout", "<init>", "()V", "w", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ActivityZoneOverViewSingleAreaSettingFragment extends AbstractMvpFragment<b, a> implements b {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean hasRemoveAllViewPorts;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private Boolean motionDetectEnableStatus;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Boolean personDetectEnableStatus;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean motionDetectAreaLoadFinished;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean personDetectAreaLoadFinished;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private ViewPortLayout viewPortLayout;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f16213v = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.overviewsinglearea.setting.ActivityZoneOverViewSingleAreaSettingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ActivityZoneOverViewSingleAreaSettingFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overviewsinglearea/setting/ActivityZoneOverViewSingleAreaSettingFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overviewsinglearea/setting/ActivityZoneOverViewSingleAreaSettingFragment;", "a", "", "EXTRA_KEY_DEVICE_ID", "Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final ActivityZoneOverViewSingleAreaSettingFragment a(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            ActivityZoneOverViewSingleAreaSettingFragment activityZoneOverViewSingleAreaSettingFragment = new ActivityZoneOverViewSingleAreaSettingFragment();
            Bundle bundle = new Bundle();
            bundle.putString("ActivityZoneOverViewSingleAreaSettingFragment.DEVICE_ID", deviceContext.getDeviceId());
            activityZoneOverViewSingleAreaSettingFragment.setArguments(bundle);
            return activityZoneOverViewSingleAreaSettingFragment;
        }

        private Companion() {
        }
    }

    private final void Ed() {
        if (this.motionDetectAreaLoadFinished && this.personDetectAreaLoadFinished) {
            H0(false);
        }
    }

    private final void Gd() {
        Boolean bool;
        Boolean bool2 = this.motionDetectEnableStatus;
        if (bool2 != null) {
            Boolean bool3 = Boolean.FALSE;
            if (j.c(bool2, bool3) && (bool = this.personDetectEnableStatus) != null && j.c(bool, bool3)) {
                H0(false);
            }
        }
    }

    private final void Od() {
        String string;
        AppManager appManagerC;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("ActivityZoneOverViewSingleAreaSettingFragment.DEVICE_ID")) == null || TextUtils.isEmpty(string)) {
            return;
        }
        i iVarU = i.u();
        this.deviceContext = (iVarU == null || (appManagerC = iVarU.c()) == null) ? null : appManagerC.z(string);
    }

    private final void Sd() {
        KCActivityZoneSettingActivityV2.Ph(getActivity(), this.deviceContext, 0, false, org.apache.commons.lang.b.d(this.motionDetectEnableStatus), org.apache.commons.lang.b.d(this.personDetectEnableStatus));
    }

    private final void Wd() {
        c cVarA = this.f21517a.p().a();
        DeviceContext deviceContext = this.deviceContext;
        li.a aVarJ = cVarA.j(deviceContext != null ? deviceContext.getDeviceId() : null);
        if (aVarJ == null || aVarJ.c() == null) {
            return;
        }
        com.bumptech.glide.c.u(requireContext()).v(aVarJ.c()).n0(new CameraSnapshotBlurImageView.a(aVarJ.c() + aVarJ.d())).I0((ImageView) _$_findCachedViewById(u7.i.iv_snapshot));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(ActivityZoneOverViewSingleAreaSettingFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Sd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(ActivityZoneOverViewSingleAreaSettingFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Sd();
    }

    private final void fe() {
        if (this.hasRemoveAllViewPorts) {
            return;
        }
        ViewPortLayout viewPortLayout = this.viewPortLayout;
        if (viewPortLayout != null) {
            viewPortLayout.Q();
        }
        this.hasRemoveAllViewPorts = true;
    }

    private final void je(List<? extends DetectArea> list, boolean z11) {
        ViewPortLayout viewPortLayout = this.viewPortLayout;
        if (viewPortLayout != null) {
            viewPortLayout.setVisibility(0);
        }
        ViewPortLayout viewPortLayout2 = this.viewPortLayout;
        if (viewPortLayout2 == null || list == null) {
            return;
        }
        RectF contentRect = viewPortLayout2.getContentRect();
        Iterator<? extends DetectArea> it = list.iterator();
        while (it.hasNext()) {
            List<hf.a> listB = xe.c.b(contentRect, it.next());
            j.g(listB, "convert(contentRect, area)");
            viewPortLayout2.c(listB, z11);
        }
        viewPortLayout2.V();
    }

    @Override // ff.b
    public void Ga() {
        this.personDetectAreaLoadFinished = true;
        Ed();
    }

    public void H0(boolean z11) {
        if (z11) {
            ln.b.d((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG", true);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG");
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public a i1() {
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        return new e(aVarS);
    }

    @Override // ff.b
    public void N0(boolean z11) {
        this.motionDetectEnableStatus = Boolean.valueOf(z11);
        if (!z11) {
            this.motionDetectAreaLoadFinished = true;
            Gd();
        } else {
            DeviceContext deviceContext = this.deviceContext;
            if (deviceContext != null) {
                ((a) this.f22611g).d(deviceContext, -1);
            }
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f16213v.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f16213v;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // ff.b
    public void e3() {
        this.motionDetectAreaLoadFinished = true;
        Ed();
    }

    @Override // ff.b
    public void f7(List<? extends DetectArea> list) {
        fe();
        ViewPortLayout viewPortLayout = this.viewPortLayout;
        if (viewPortLayout != null) {
            viewPortLayout.setFrameColorBlue();
        }
        je(list, true);
        ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(u7.i.person_color_des);
        if (constraintLayout == null) {
            return;
        }
        constraintLayout.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_activity_zone_overview_single_area_setting, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            H0(true);
            this.motionDetectEnableStatus = null;
            this.personDetectEnableStatus = null;
            this.motionDetectAreaLoadFinished = false;
            this.personDetectAreaLoadFinished = false;
            this.hasRemoveAllViewPorts = false;
            getPresenter().S(deviceContext);
            getPresenter().t(deviceContext);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        Od();
        ViewPortLayout viewPortLayout = (ViewPortLayout) view.findViewById(u7.i.layout_viewport);
        this.viewPortLayout = viewPortLayout;
        if (viewPortLayout != null) {
            viewPortLayout.setOnClickListener(new View.OnClickListener() { // from class: ff.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ActivityZoneOverViewSingleAreaSettingFragment.ce(this.f76007a, view2);
                }
            });
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(u7.i.iv_snapshot);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: ff.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ActivityZoneOverViewSingleAreaSettingFragment.de(this.f76008a, view2);
                }
            });
        }
        Wd();
    }

    @Override // ff.b
    public void r(List<? extends DetectArea> list) {
        fe();
        ViewPortLayout viewPortLayout = this.viewPortLayout;
        if (viewPortLayout != null) {
            viewPortLayout.setFrameColorGreen();
        }
        je(list, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(u7.i.motion_color_des);
        if (constraintLayout == null) {
            return;
        }
        constraintLayout.setVisibility(0);
    }

    @Override // ff.b
    public void z0(boolean z11) {
        this.personDetectEnableStatus = Boolean.valueOf(z11);
        if (!z11) {
            this.personDetectAreaLoadFinished = true;
            Gd();
        } else {
            DeviceContext deviceContext = this.deviceContext;
            if (deviceContext != null) {
                ((a) this.f22611g).O(deviceContext, -1);
            }
        }
    }
}
