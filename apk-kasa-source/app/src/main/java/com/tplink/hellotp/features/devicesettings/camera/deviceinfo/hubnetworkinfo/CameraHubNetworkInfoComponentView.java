package com.tplink.hellotp.features.devicesettings.camera.deviceinfo.hubnetworkinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.devicesettings.camera.deviceinfo.hubnetworkinfo.CameraHubNetworkInfoComponentView;
import com.tplink.hellotp.network.SignalStrength;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import gh.a;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import jf.b;
import jf.c;
import jf.d;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: CameraHubNetworkInfoComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002B\u0013\b\u0016\u0012\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*B\u001d\b\u0016\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b)\u0010-B%\b\u0016\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u0012\u0006\u0010.\u001a\u00020\u000f¢\u0006\u0004\b)\u0010/J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0014J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bJ\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u00060"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/deviceinfo/hubnetworkinfo/CameraHubNetworkInfoComponentView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpLinearLayout;", "Ljf/c;", "Ljf/b;", "Lpf0/j;", "B", "", "show", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "y", "onFinishInflate", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "w", "p", "", "rssiValue", "F6", "", "error", "a", "Lgh/a;", "e", "Lgh/a;", "getNetworkInfoDelegate", "()Lgh/a;", "setNetworkInfoDelegate", "(Lgh/a;)V", "networkInfoDelegate", "f", "Z", "showingRssiText", "g", "Ljava/lang/Integer;", "rssi", "Landroid/view/View$OnClickListener;", "i", "Landroid/view/View$OnClickListener;", "rowClickListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubNetworkInfoComponentView extends AbstractMvpLinearLayout<c, b> implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private a networkInfoDelegate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean showingRssiText;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Integer rssi;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener rowClickListener;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f16341k = new LinkedHashMap();

    public CameraHubNetworkInfoComponentView(Context context) {
        super(context);
        this.rowClickListener = new View.OnClickListener() { // from class: jf.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraHubNetworkInfoComponentView.x(this.f79991a, view);
            }
        };
    }

    private final void A(boolean z11) {
        Integer num = this.rssi;
        if (num != null) {
            int iIntValue = num.intValue();
            if (!z11) {
                a aVar = this.networkInfoDelegate;
                if (aVar != null) {
                    aVar.x("");
                    return;
                }
                return;
            }
            String str = iIntValue + " dBm";
            a aVar2 = this.networkInfoDelegate;
            if (aVar2 != null) {
                aVar2.x(str);
            }
        }
    }

    private final void B() {
        boolean z11 = !this.showingRssiText;
        this.showingRssiText = z11;
        A(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(CameraHubNetworkInfoComponentView this$0, View view) {
        j.h(this$0, "this$0");
        this$0.B();
    }

    private final void y() {
        int iC;
        Integer num = this.rssi;
        if (num == null || (iC = SignalStrength.c(num.intValue())) == 0) {
            return;
        }
        a aVar = this.networkInfoDelegate;
        if (aVar != null) {
            aVar.k(iC);
        }
        a aVar2 = this.networkInfoDelegate;
        if (aVar2 != null) {
            aVar2.B(true);
        }
    }

    @Override // jf.c
    public void F6(int i11) {
        this.rssi = Integer.valueOf(i11);
        y();
        A(this.showingRssiText);
    }

    @Override // jf.c
    public void a(String error) {
        j.h(error, "error");
        Snackbar.make(this, error, -1).show();
    }

    public final a getNetworkInfoDelegate() {
        return this.networkInfoDelegate;
    }

    public View k(int i11) {
        Map<Integer, View> map = this.f16341k;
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

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.networkInfoDelegate = new a((CameraHubNetworkInfoComponentView) k(i.component_hub_network_info));
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public b td() {
        zd0.a appConfig = zd0.a.s(getContext());
        j.g(appConfig, "appConfig");
        return new d(appConfig);
    }

    public final void setNetworkInfoDelegate(a aVar) {
        this.networkInfoDelegate = aVar;
    }

    public final void w(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        gh.b bVarN = new b.C0502b().o(deviceContext.getParentDeviceContext().getDeviceAlias()).p(this.rowClickListener).n();
        a aVar = this.networkInfoDelegate;
        if (aVar != null) {
            aVar.a(bVarN);
        }
        jf.b presenter = getPresenter();
        if (presenter != null) {
            presenter.f1(deviceContext);
        }
    }

    public CameraHubNetworkInfoComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.rowClickListener = new View.OnClickListener() { // from class: jf.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraHubNetworkInfoComponentView.x(this.f79991a, view);
            }
        };
    }

    public CameraHubNetworkInfoComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.rowClickListener = new View.OnClickListener() { // from class: jf.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraHubNetworkInfoComponentView.x(this.f79991a, view);
            }
        };
    }
}
