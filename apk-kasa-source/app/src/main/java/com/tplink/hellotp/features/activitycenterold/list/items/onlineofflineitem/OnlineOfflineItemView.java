package com.tplink.hellotp.features.activitycenterold.list.items.onlineofflineitem;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.activitycenterold.list.ActivityNoMvpItemView;
import com.tplink.hellotp.features.activitycenterold.list.items.onlineofflineitem.OnlineOfflineEventViewModel;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import h9.b;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class OnlineOfflineItemView extends ActivityNoMvpItemView<OnlineOfflineEventViewModel> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f11952o;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11953a;

        static {
            int[] iArr = new int[OnlineOfflineEventViewModel.ReachabilityStatus.values().length];
            f11953a = iArr;
            try {
                iArr[OnlineOfflineEventViewModel.ReachabilityStatus.DEVICE_ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11953a[OnlineOfflineEventViewModel.ReachabilityStatus.DEVICE_OFFLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public OnlineOfflineItemView(Context context) {
        super(context);
    }

    private void w() {
        OnlineOfflineEventViewModel.ReachabilityStatus reachabilityStatusH = ((OnlineOfflineEventViewModel) this.f11847k).h();
        Resources resources = getResources();
        int i11 = a.f11953a[reachabilityStatusH.ordinal()];
        this.f11952o.setText(b.e(getResources().getAssets(), i11 != 1 ? i11 != 2 ? "" : resources.getString(p.event_device_offline, ((OnlineOfflineEventViewModel) this.f11847k).a().getDeviceAlias()) : resources.getString(p.event_device_online, ((OnlineOfflineEventViewModel) this.f11847k).a().getDeviceAlias()), ((OnlineOfflineEventViewModel) this.f11847k).a().getDeviceAlias()));
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f11952o = (TextView) findViewById(i.message_text);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, com.tplink.hellotp.features.activitycenterold.list.items.base.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void c(OnlineOfflineEventViewModel onlineOfflineEventViewModel) {
        super.c(onlineOfflineEventViewModel);
        w();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView
    protected void setupIcon(ImageView imageView) {
        DeviceContext deviceContextZ = x7.i.u().c().z(((OnlineOfflineEventViewModel) this.f11847k).a().getDeviceId());
        DeviceImageResolver deviceImageResolver = new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext());
        imageView.setActivated(true);
        if (deviceContextZ != null) {
            imageView.setImageDrawable(deviceImageResolver.a(deviceContextZ));
        } else {
            imageView.setImageDrawable(deviceImageResolver.a(((OnlineOfflineEventViewModel) this.f11847k).a()));
        }
    }

    public OnlineOfflineItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public OnlineOfflineItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
