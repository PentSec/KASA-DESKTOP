package com.tplink.hellotp.features.device.detail.camera.pantilt.controlpanel;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.device.camera.twowaytalk.TwoWayTalkComponentView;
import com.tplink.hellotp.features.device.detail.camera.pantilt.joystickcontrol.PanTiltControlComponentView;
import com.tplink.hellotp.ui.NonSwipeableViewPager;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import ec.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import ub.b;

/* JADX INFO: compiled from: PanTiltCameraControlPanel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100B\u001b\b\u0016\u0012\u0006\u0010.\u001a\u00020-\u0012\b\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b/\u00103B#\b\u0016\u0012\u0006\u0010.\u001a\u00020-\u0012\b\u00102\u001a\u0004\u0018\u000101\u0012\u0006\u00104\u001a\u00020\u0015¢\u0006\u0004\b/\u00105J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J \u0010\r\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0014J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0006\u0010\u0014\u001a\u00020\u0003J\u001e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u00066"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/controlpanel/PanTiltCameraControlPanel;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lec/a;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lpf0/j;", "setPanTiltControlEnabled", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lub/b;", "activityEventContainerDelegate", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView$b;", "moveListener", ExifInterface.LONGITUDE_EAST, "onFinishInflate", "Ldc/a;", "panelDependency", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "powerOn", "p", "y", "", "angle", "strength", "B", "Lcom/tplink/hellotp/ui/tab/SlidingSelectorTabLayout;", "a", "Lcom/tplink/hellotp/ui/tab/SlidingSelectorTabLayout;", "tabLayout", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/controlpanel/PanTiltControlPageAdapter;", "b", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/controlpanel/PanTiltControlPageAdapter;", "panTiltControlPageAdapter", "Lcom/tplink/hellotp/ui/NonSwipeableViewPager;", "c", "Lcom/tplink/hellotp/ui/NonSwipeableViewPager;", "viewPager", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView;", "d", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView;", "panTiltControlComponentView", "Lcom/tplink/hellotp/features/device/camera/twowaytalk/TwoWayTalkComponentView;", "e", "Lcom/tplink/hellotp/features/device/camera/twowaytalk/TwoWayTalkComponentView;", "twoWayTalkComponentView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PanTiltCameraControlPanel extends ConstraintLayout implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private SlidingSelectorTabLayout tabLayout;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private PanTiltControlPageAdapter panTiltControlPageAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private NonSwipeableViewPager viewPager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private PanTiltControlComponentView panTiltControlComponentView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TwoWayTalkComponentView twoWayTalkComponentView;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f13224f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanTiltCameraControlPanel(Context context) {
        super(context);
        j.h(context, "context");
        this.f13224f = new LinkedHashMap();
    }

    private final void E(DeviceContext deviceContext, b bVar, PanTiltControlComponentView.b bVar2) {
        SlidingSelectorTabLayout slidingSelectorTabLayout = this.tabLayout;
        if (slidingSelectorTabLayout != null) {
            Resources resources = getResources();
            j.g(resources, "resources");
            PanTiltControlPageAdapter panTiltControlPageAdapter = new PanTiltControlPageAdapter(resources, deviceContext, bVar, bVar2);
            this.panTiltControlPageAdapter = panTiltControlPageAdapter;
            NonSwipeableViewPager nonSwipeableViewPager = this.viewPager;
            if (nonSwipeableViewPager != null) {
                nonSwipeableViewPager.setAdapter(panTiltControlPageAdapter);
                slidingSelectorTabLayout.setupWithViewPager(nonSwipeableViewPager);
            }
        }
    }

    private final void setPanTiltControlEnabled(boolean z11) {
        PanTiltControlComponentView panTiltControlComponentView;
        PanTiltControlComponentView panTiltControlComponentView2 = this.panTiltControlComponentView;
        if (panTiltControlComponentView2 != null) {
            if (panTiltControlComponentView2 != null) {
                panTiltControlComponentView2.setControlEnabled(z11);
            }
        } else {
            PanTiltControlPageAdapter panTiltControlPageAdapter = this.panTiltControlPageAdapter;
            if (panTiltControlPageAdapter == null || (panTiltControlComponentView = panTiltControlPageAdapter.getPanTiltControlComponentView()) == null) {
                return;
            }
            panTiltControlComponentView.setControlEnabled(z11);
        }
    }

    public final void A(dc.a panelDependency) {
        j.h(panelDependency, "panelDependency");
        PanTiltControlComponentView panTiltControlComponentView = this.panTiltControlComponentView;
        if (panTiltControlComponentView == null) {
            E(panelDependency.getDeviceContext(), panelDependency.getActivityEventContainerDelegate(), panelDependency.getMoveListener());
        } else if (panTiltControlComponentView != null) {
            panTiltControlComponentView.G(panelDependency.getDeviceContext(), panelDependency.getMoveListener());
        }
    }

    public final void B(DeviceContext deviceContext, int i11, int i12) {
        PanTiltControlComponentView panTiltControlComponentView;
        j.h(deviceContext, "deviceContext");
        PanTiltControlComponentView panTiltControlComponentView2 = this.panTiltControlComponentView;
        if (panTiltControlComponentView2 != null) {
            if (panTiltControlComponentView2 != null) {
                panTiltControlComponentView2.O(deviceContext, i11, i12);
            }
        } else {
            PanTiltControlPageAdapter panTiltControlPageAdapter = this.panTiltControlPageAdapter;
            if (panTiltControlPageAdapter == null || (panTiltControlComponentView = panTiltControlPageAdapter.getPanTiltControlComponentView()) == null) {
                return;
            }
            panTiltControlComponentView.O(deviceContext, i11, i12);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.tabLayout = (SlidingSelectorTabLayout) w(i.layout_sliding_selector_tab);
        this.viewPager = (NonSwipeableViewPager) w(i.view_pager);
        this.panTiltControlComponentView = (PanTiltControlComponentView) findViewById(i.control_joystick);
        this.twoWayTalkComponentView = (TwoWayTalkComponentView) findViewById(i.hold_to_talk_view);
    }

    @Override // ec.a
    public void p(boolean z11) {
        setPanTiltControlEnabled(z11);
    }

    public View w(int i11) {
        Map<Integer, View> map = this.f13224f;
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

    public final boolean y() {
        PanTiltControlComponentView panTiltControlComponentView;
        PanTiltControlComponentView panTiltControlComponentView2 = this.panTiltControlComponentView;
        if (panTiltControlComponentView2 != null) {
            if ((panTiltControlComponentView2 == null || panTiltControlComponentView2.getIsMovingJoystick()) ? false : true) {
                TwoWayTalkComponentView twoWayTalkComponentView = this.twoWayTalkComponentView;
                if (twoWayTalkComponentView != null ? twoWayTalkComponentView.y() : true) {
                    return true;
                }
            }
        } else {
            PanTiltControlPageAdapter panTiltControlPageAdapter = this.panTiltControlPageAdapter;
            if (panTiltControlPageAdapter != null && (panTiltControlComponentView = panTiltControlPageAdapter.getPanTiltControlComponentView()) != null && !panTiltControlComponentView.getIsMovingJoystick()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanTiltCameraControlPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f13224f = new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PanTiltCameraControlPanel(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f13224f = new LinkedHashMap();
    }
}
