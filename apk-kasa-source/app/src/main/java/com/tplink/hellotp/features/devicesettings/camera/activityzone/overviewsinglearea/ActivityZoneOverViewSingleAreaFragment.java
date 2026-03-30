package com.tplink.hellotp.features.devicesettings.camera.activityzone.overviewsinglearea;

import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.KCActivityZoneSettingActivity;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overviewsinglearea.ActivityZoneOverViewSingleAreaFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.blur.CameraSnapshotBlurImageView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import ef.a;
import ef.b;
import ef.e;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import li.c;
import u7.p;
import x7.i;

/* JADX INFO: compiled from: ActivityZoneOverViewSingleAreaFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 (2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001)B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J&\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u001a\u0010\u0016\u001a\u00020\u00042\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013H\u0016J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0016R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006*"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overviewsinglearea/ActivityZoneOverViewSingleAreaFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lef/b;", "Lef/a;", "Lpf0/j;", "Ed", "Gd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onResume", "Dd", "", "Lcom/tplinkra/iot/devices/camera/impl/DetectArea;", "detectAreaList", "r", "", "show", "H0", "Lcom/tplinkra/iot/devices/DeviceContext;", "i", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/viewport/ViewPortLayout;", "k", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/viewport/ViewPortLayout;", "viewPortLayout", "", "o", "Ljava/lang/Integer;", "detectionType", "<init>", "()V", "q", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ActivityZoneOverViewSingleAreaFragment extends AbstractMvpFragment<b, a> implements b {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ViewPortLayout viewPortLayout;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private Integer detectionType;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f16199p = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.overviewsinglearea.ActivityZoneOverViewSingleAreaFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ActivityZoneOverViewSingleAreaFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overviewsinglearea/ActivityZoneOverViewSingleAreaFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "detectionType", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overviewsinglearea/ActivityZoneOverViewSingleAreaFragment;", "a", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/Integer;)Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overviewsinglearea/ActivityZoneOverViewSingleAreaFragment;", "", "EXTRA_DETECTION_TYPE", "Ljava/lang/String;", "EXTRA_KEY_DEVICE_ID", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final ActivityZoneOverViewSingleAreaFragment a(DeviceContext deviceContext, Integer detectionType) {
            j.h(deviceContext, "deviceContext");
            ActivityZoneOverViewSingleAreaFragment activityZoneOverViewSingleAreaFragment = new ActivityZoneOverViewSingleAreaFragment();
            Bundle bundle = new Bundle();
            bundle.putString("ActivityZoneOverViewSingleAreaFragment.DEVICE_ID", deviceContext.getDeviceId());
            if (detectionType != null) {
                bundle.putInt("EXTRA_DETECTION_TYPE", detectionType.intValue());
            }
            activityZoneOverViewSingleAreaFragment.setArguments(bundle);
            return activityZoneOverViewSingleAreaFragment;
        }

        private Companion() {
        }
    }

    private final void Ed() {
        String string;
        AppManager appManagerC;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("ActivityZoneOverViewSingleAreaFragment.DEVICE_ID")) != null && !TextUtils.isEmpty(string)) {
            i iVarU = i.u();
            this.deviceContext = (iVarU == null || (appManagerC = iVarU.c()) == null) ? null : appManagerC.z(string);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            this.detectionType = Integer.valueOf(arguments2.getInt("EXTRA_DETECTION_TYPE"));
        }
    }

    private final void Gd() {
        c cVarA = this.f21517a.p().a();
        DeviceContext deviceContext = this.deviceContext;
        li.a aVarJ = cVarA.j(deviceContext != null ? deviceContext.getDeviceId() : null);
        if (aVarJ == null || aVarJ.c() == null) {
            return;
        }
        com.bumptech.glide.c.u(requireContext()).v(aVarJ.c()).n0(new CameraSnapshotBlurImageView.a(aVarJ.c() + aVarJ.d())).I0((ImageView) _$_findCachedViewById(u7.i.iv_snapshot));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(ActivityZoneOverViewSingleAreaFragment this$0, View view) {
        j.h(this$0, "this$0");
        Integer num = this$0.detectionType;
        if (num != null) {
            KCActivityZoneSettingActivity.Hh(this$0.getActivity(), this$0.deviceContext, num.intValue());
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public a i1() {
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        return new e(aVarS);
    }

    @Override // ef.b
    public void H0(boolean z11) {
        if (z11) {
            ln.b.d((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG", true);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG");
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f16199p.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f16199p;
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_activity_zone_overview_single_area, container, false);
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
            Integer num = this.detectionType;
            if (num != null && num.intValue() == 0) {
                ((a) this.f22611g).d(deviceContext, -1);
            } else if (num != null && num.intValue() == 1) {
                ((a) this.f22611g).O(deviceContext, -1);
            } else {
                ((a) this.f22611g).d(deviceContext, -1);
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        Ed();
        this.viewPortLayout = (ViewPortLayout) view.findViewById(u7.i.layout_viewport);
        ((ConstraintLayout) _$_findCachedViewById(u7.i.view_port_container)).setOnClickListener(new View.OnClickListener() { // from class: ef.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ActivityZoneOverViewSingleAreaFragment.Ld(this.f75165a, view2);
            }
        });
        TextViewPlus textViewPlus = (TextViewPlus) view.findViewById(u7.i.activity_zones_note);
        if (textViewPlus != null) {
            if (td0.b.W(this.deviceContext)) {
                textViewPlus.setVisibility(8);
            } else {
                textViewPlus.setVisibility(0);
                Integer num = this.detectionType;
                if (num != null && num.intValue() == 1) {
                    textViewPlus.setText(getString(p.activity_zone_apply_to_person_detection_title_note));
                } else {
                    textViewPlus.setText(getString(p.activity_zone_apply_to_motion_detection_title_note));
                }
            }
        }
        Gd();
    }

    @Override // ef.b
    public void r(List<? extends DetectArea> list) {
        ViewPortLayout viewPortLayout = this.viewPortLayout;
        if (viewPortLayout != null) {
            viewPortLayout.setVisibility(0);
        }
        ViewPortLayout viewPortLayout2 = this.viewPortLayout;
        if (viewPortLayout2 == null || list == null) {
            return;
        }
        RectF contentRect = viewPortLayout2.getContentRect();
        viewPortLayout2.Q();
        Iterator<? extends DetectArea> it = list.iterator();
        while (it.hasNext()) {
            List<hf.a> listB = xe.c.b(contentRect, it.next());
            j.g(listB, "convert(contentRect, area)");
            viewPortLayout2.b(listB);
        }
        viewPortLayout2.V();
    }
}
