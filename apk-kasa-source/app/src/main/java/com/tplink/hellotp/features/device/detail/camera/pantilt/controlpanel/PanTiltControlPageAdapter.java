package com.tplink.hellotp.features.device.detail.camera.pantilt.controlpanel;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.tplink.hellotp.features.device.detail.camera.activitylist.CameraActivityListView;
import com.tplink.hellotp.features.device.detail.camera.pantilt.joystickcontrol.PanTiltControlComponentView;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;
import ub.b;

/* JADX INFO: compiled from: PanTiltControlPageAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b*\u0010+J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R(\u0010)\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0012\u0010(¨\u0006,"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/controlpanel/PanTiltControlPageAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "Landroid/view/ViewGroup;", "container", "", "position", "Landroid/view/View;", "b", "", "instantiateItem", "view", "object", "", "isViewFromObject", "getCount", "", "getPageTitle", "Landroid/content/res/Resources;", "a", "Landroid/content/res/Resources;", "resources", "Lcom/tplinkra/iot/devices/DeviceContext;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lub/b;", "c", "Lub/b;", "activityEventContainerDelegate", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView$b;", "d", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView$b;", "moveListener", "Lcom/tplink/hellotp/features/device/detail/camera/activitylist/CameraActivityListView;", "e", "Lcom/tplink/hellotp/features/device/detail/camera/activitylist/CameraActivityListView;", "horizontalActivityView", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView;", "<set-?>", "f", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView;", "()Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView;", "panTiltControlComponentView", "<init>", "(Landroid/content/res/Resources;Lcom/tplinkra/iot/devices/DeviceContext;Lub/b;Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView$b;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PanTiltControlPageAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Resources resources;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final b activityEventContainerDelegate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final PanTiltControlComponentView.b moveListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private CameraActivityListView horizontalActivityView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private PanTiltControlComponentView panTiltControlComponentView;

    public PanTiltControlPageAdapter(Resources resources, DeviceContext deviceContext, b activityEventContainerDelegate, PanTiltControlComponentView.b moveListener) {
        j.h(resources, "resources");
        j.h(deviceContext, "deviceContext");
        j.h(activityEventContainerDelegate, "activityEventContainerDelegate");
        j.h(moveListener, "moveListener");
        this.resources = resources;
        this.deviceContext = deviceContext;
        this.activityEventContainerDelegate = activityEventContainerDelegate;
        this.moveListener = moveListener;
    }

    private final View b(ViewGroup container, int position) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(container.getContext());
        if (position == 0) {
            if (this.panTiltControlComponentView == null) {
                View viewInflate = layoutInflaterFrom.inflate(u7.j.view_pan_tilt_control_page, container, false);
                if (viewInflate instanceof PanTiltControlComponentView) {
                    PanTiltControlComponentView panTiltControlComponentView = (PanTiltControlComponentView) viewInflate;
                    this.panTiltControlComponentView = panTiltControlComponentView;
                    if (panTiltControlComponentView != null) {
                        panTiltControlComponentView.G(this.deviceContext, this.moveListener);
                    }
                }
            }
            return this.panTiltControlComponentView;
        }
        if (this.horizontalActivityView == null) {
            View viewFindViewById = layoutInflaterFrom.inflate(u7.j.view_activity_control_page, container, false).findViewById(i.camera_activity_list);
            if (viewFindViewById instanceof CameraActivityListView) {
                CameraActivityListView cameraActivityListView = (CameraActivityListView) viewFindViewById;
                this.horizontalActivityView = cameraActivityListView;
                if (cameraActivityListView != null) {
                    cameraActivityListView.B(this.activityEventContainerDelegate);
                    cameraActivityListView.G(this.deviceContext);
                }
            }
        }
        return this.horizontalActivityView;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PanTiltControlComponentView getPanTiltControlComponentView() {
        return this.panTiltControlComponentView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return 2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int position) {
        return position == 0 ? this.resources.getString(p.pan_tilt_camera_action_tab_pan_tilt) : this.resources.getString(p.pan_tilt_camera_action_tab_activity);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        j.h(container, "container");
        View viewB = b(container, position);
        if (viewB != null) {
            container.addView(viewB);
        }
        j.f(viewB, "null cannot be cast to non-null type kotlin.Any");
        return viewB;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object object) {
        j.h(view, "view");
        j.h(object, "object");
        return view == object;
    }
}
