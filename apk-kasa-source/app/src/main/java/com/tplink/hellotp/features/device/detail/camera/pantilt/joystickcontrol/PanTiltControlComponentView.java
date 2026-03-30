package com.tplink.hellotp.features.device.detail.camera.pantilt.joystickcontrol;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.device.detail.camera.pantilt.joystickcontrol.PanTiltControlComponentView;
import com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.widget.JoystickView;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import ec.c;
import ec.d;
import ec.f;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;
import zd0.a;

/* JADX INFO: compiled from: PanTiltControlComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 72\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u000289B\u0013\b\u0016\u0012\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101B\u001d\b\u0016\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u0012\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b0\u00104B%\b\u0016\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u0012\b\u00103\u001a\u0004\u0018\u000102\u0012\u0006\u00105\u001a\u00020\b¢\u0006\u0004\b0\u00106J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0014J\u0016\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\u0014\u0010\u0019\u001a\u00020\u00062\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\u0006\u0010\u001b\u001a\u00020\u0004J\u001e\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010-\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006:"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpConstraintLayout;", "Lec/d;", "Lec/c;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lpf0/j;", ExifInterface.LONGITUDE_EAST, "", "angle", "strength", ExifInterface.LATITUDE_SOUTH, "N", "M", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "onFinishInflate", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView$b;", "moveListener", "G", "setControlEnabled", "B", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "n", "x6", "K", "O", "Lcom/tplink/widget/JoystickView;", "d", "Lcom/tplink/widget/JoystickView;", "joystickView", "e", "Lcom/tplinkra/iot/devices/DeviceContext;", "f", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView$b;", "", "g", "J", "lastReachEndTimeStamp", "i", "startMovingTime", "k", "Z", "isMovingJoystick", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PanTiltControlComponentView extends AbstractMvpConstraintLayout<d, c> implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private JoystickView joystickView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b moveListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private long lastReachEndTimeStamp;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long startMovingTime;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isMovingJoystick;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f13251o = new LinkedHashMap();

    /* JADX INFO: compiled from: PanTiltControlComponentView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/joystickcontrol/PanTiltControlComponentView$b;", "", "", "angle", "strength", "Lpf0/j;", "onMove", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void onMove(int i11, int i12);
    }

    public PanTiltControlComponentView(Context context) {
        super(context);
    }

    private final void E(boolean z11) {
        ImageView imageView = (ImageView) A(i.up_arrow);
        if (imageView != null) {
            imageView.setEnabled(z11);
        }
        ImageView imageView2 = (ImageView) A(i.down_arrow);
        if (imageView2 != null) {
            imageView2.setEnabled(z11);
        }
        ImageView imageView3 = (ImageView) A(i.left_arrow);
        if (imageView3 != null) {
            imageView3.setEnabled(z11);
        }
        ImageView imageView4 = (ImageView) A(i.right_arrow);
        if (imageView4 == null) {
            return;
        }
        imageView4.setEnabled(z11);
    }

    private final boolean M(int angle, int strength) {
        return angle < 1 && strength < 1;
    }

    private final boolean N(int angle, int strength) {
        return !getIsMovingJoystick() && angle > 0 && strength > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(PanTiltControlComponentView this$0, int i11, int i12) {
        j.h(this$0, "this$0");
        this$0.S(i11, i12);
    }

    private final void S(int i11, int i12) {
        if (N(i11, i12)) {
            this.isMovingJoystick = true;
            this.startMovingTime = System.currentTimeMillis();
        }
        if (M(i11, i12)) {
            this.isMovingJoystick = false;
            if (V()) {
                return;
            }
        }
        b bVar = this.moveListener;
        if (bVar != null) {
            bVar.onMove(i11, i12);
        }
    }

    private final boolean V() {
        return System.currentTimeMillis() - this.startMovingTime < 300;
    }

    public View A(int i11) {
        Map<Integer, View> map = this.f13251o;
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

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public c i1() {
        a aVarS = a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        return new f(aVarS);
    }

    public final void G(DeviceContext deviceContext, b moveListener) {
        j.h(deviceContext, "deviceContext");
        j.h(moveListener, "moveListener");
        this.deviceContext = deviceContext;
        this.moveListener = moveListener;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final boolean getIsMovingJoystick() {
        return this.isMovingJoystick;
    }

    public final void O(DeviceContext deviceContext, int i11, int i12) {
        j.h(deviceContext, "deviceContext");
        c cVar = (c) this.f22605a;
        if (cVar != null) {
            cVar.W5(deviceContext, i11, i12);
        }
    }

    @Override // ec.d
    public void n(IOTResponse<?> iotResponse) {
        j.h(iotResponse, "iotResponse");
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        JoystickView joystickView = (JoystickView) A(i.joystick);
        this.joystickView = joystickView;
        if (joystickView != null) {
            joystickView.setOnMoveListener(new JoystickView.c() { // from class: ec.b
                @Override // com.tplink.widget.JoystickView.c
                public final void onMove(int i11, int i12) {
                    PanTiltControlComponentView.P(this.f75085a, i11, i12);
                }
            }, 50);
        }
    }

    public final void setControlEnabled(boolean z11) {
        JoystickView joystickView = this.joystickView;
        if (joystickView != null) {
            joystickView.setAlpha(z11 ? 1.0f : 0.4f);
        }
        JoystickView joystickView2 = this.joystickView;
        if (joystickView2 != null) {
            joystickView2.setEnabled(z11);
        }
        E(z11);
    }

    @Override // ec.d
    public void x6() {
        if (System.currentTimeMillis() - this.lastReachEndTimeStamp > 5000) {
            String string = getResources().getString(p.video_live_ptz_ready_boundary);
            j.g(string, "this.resources.getString…_live_ptz_ready_boundary)");
            TSnackbar.A(this, string, -1).O();
            this.lastReachEndTimeStamp = System.currentTimeMillis();
        }
    }

    public PanTiltControlComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PanTiltControlComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
