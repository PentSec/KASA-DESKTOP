package com.tplink.hellotp.features.devicesettings.common.thirdpartsetup;

import an.h;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.devicesettings.common.thirdpartsetup.KasaSetupInfoActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.p;
import com.tplink.libbaseui.tapoiot.provider.ITapoIoTUiProvider;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceContext;
import i10.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.t;
import u7.i;
import w10.c;

/* JADX INFO: compiled from: KasaSetupInfoActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 /2\u00020\u00012\u00020\u00022\u00020\u0003:\u00010B\u0007¢\u0006\u0004\b-\u0010.J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0014J\b\u0010\u000f\u001a\u00020\u0004H\u0016R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0016\u0010$\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010\u0019R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u00061"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/common/thirdpartsetup/KasaSetupInfoActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Landroid/view/View$OnClickListener;", "Landroid/content/ClipboardManager$OnPrimaryClipChangedListener;", "Lpf0/j;", "ph", "initView", "rh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "onDestroy", "onPrimaryClipChanged", "Lcom/tplinkra/iot/devices/DeviceContext;", "f", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "g", "Landroid/view/View;", "mQrcodeLayout", "Landroid/widget/ImageView;", "i", "Landroid/widget/ImageView;", "deviceIcon", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", Device.DEVICE_NAME, "o", "deviceLocation", "p", "deviceMac", "q", "qrCode", "Lcom/tplink/hellotp/features/device/DeviceImageResolver;", "r", "Lcom/tplink/hellotp/features/device/DeviceImageResolver;", "deviceImageResolver", "", "s", "Ljava/lang/String;", "strCode", "<init>", "()V", "w", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSetupInfoActivity extends TPActivity implements View.OnClickListener, ClipboardManager.OnPrimaryClipChangedListener {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private View mQrcodeLayout;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ImageView deviceIcon;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TextView deviceName;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private TextView deviceLocation;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private TextView deviceMac;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ImageView qrCode;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private DeviceImageResolver deviceImageResolver;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f16949v = new LinkedHashMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private String strCode = "";

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.common.thirdpartsetup.KasaSetupInfoActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaSetupInfoActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/common/thirdpartsetup/KasaSetupInfoActivity$a;", "", "Landroid/content/Context;", "context", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context context, DeviceContext deviceContext) {
            j.h(context, "context");
            j.h(deviceContext, "deviceContext");
            Intent intent = new Intent(context, (Class<?>) KasaSetupInfoActivity.class);
            intent.putExtra("KEY_SP_DEVICE_ID", deviceContext.getDeviceId());
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void initView() {
        View viewFindViewById = findViewById(i.view_code);
        j.g(viewFindViewById, "findViewById(R.id.view_code)");
        this.mQrcodeLayout = viewFindViewById;
        View viewFindViewById2 = findViewById(i.device_icon);
        j.g(viewFindViewById2, "findViewById(R.id.device_icon)");
        this.deviceIcon = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(i.device_name);
        j.g(viewFindViewById3, "findViewById(R.id.device_name)");
        this.deviceName = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(i.device_location);
        j.g(viewFindViewById4, "findViewById(R.id.device_location)");
        this.deviceLocation = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(i.device_mac);
        j.g(viewFindViewById5, "findViewById(R.id.device_mac)");
        this.deviceMac = (TextView) viewFindViewById5;
        DeviceContext deviceContext = this.deviceContext;
        ImageView imageView = null;
        if (deviceContext != null) {
            this.deviceImageResolver = new DeviceImageResolver(PortraitManager.D(this), getResources(), this);
            ImageView imageView2 = this.deviceIcon;
            if (imageView2 == null) {
                j.y("deviceIcon");
                imageView2 = null;
            }
            ITapoIoTUiProvider iTapoIoTUiProvider = b.f77678b;
            DeviceContext deviceContext2 = this.deviceContext;
            String deviceType = deviceContext2 != null ? deviceContext2.getDeviceType() : null;
            DeviceContext deviceContext3 = this.deviceContext;
            imageView2.setImageResource(iTapoIoTUiProvider.T(deviceType, deviceContext3 != null ? deviceContext3.getModel() : null));
            TextView textView = this.deviceName;
            if (textView == null) {
                j.y(Device.DEVICE_NAME);
                textView = null;
            }
            textView.setText("Kasa " + deviceContext.getDeviceModel());
            TextView textView2 = this.deviceLocation;
            if (textView2 == null) {
                j.y("deviceLocation");
                textView2 = null;
            }
            textView2.setText(deviceContext.getDeviceAlias());
            TextView textView3 = this.deviceMac;
            if (textView3 == null) {
                j.y("deviceMac");
                textView3 = null;
            }
            textView3.setText(p.c(deviceContext.getDeviceAddress()));
        }
        View viewFindViewById6 = findViewById(i.qr_code);
        j.g(viewFindViewById6, "findViewById(R.id.qr_code)");
        this.qrCode = (ImageView) viewFindViewById6;
        ((TextView) findViewById(i.tv_save)).setOnClickListener(this);
        ((TextView) findViewById(i.tv_copy)).setOnClickListener(this);
        DeviceContext deviceContext4 = this.deviceContext;
        String strV = c.v(deviceContext4 != null ? deviceContext4.getDeviceId() : null);
        j.g(strV, "getHomekitSetupCode(deviceContext?.deviceId)");
        String strY = t.y(strV, "-", "", false, 4, null);
        DeviceContext deviceContext5 = this.deviceContext;
        String strW = c.w(deviceContext5 != null ? deviceContext5.getDeviceId() : null);
        if (strY.length() >= 8) {
            this.strCode = strY;
            ((TextView) findViewById(i.tv_homekit_code_1)).setText(String.valueOf(strY.charAt(0)));
            ((TextView) findViewById(i.tv_homekit_code_2)).setText(String.valueOf(strY.charAt(1)));
            ((TextView) findViewById(i.tv_homekit_code_3)).setText(String.valueOf(strY.charAt(2)));
            ((TextView) findViewById(i.tv_homekit_code_4)).setText(String.valueOf(strY.charAt(3)));
            ((TextView) findViewById(i.tv_homekit_code_5)).setText(String.valueOf(strY.charAt(4)));
            ((TextView) findViewById(i.tv_homekit_code_6)).setText(String.valueOf(strY.charAt(5)));
            ((TextView) findViewById(i.tv_homekit_code_7)).setText(String.valueOf(strY.charAt(6)));
            ((TextView) findViewById(i.tv_homekit_code_8)).setText(String.valueOf(strY.charAt(7)));
        }
        ImageView imageView3 = this.qrCode;
        if (imageView3 == null) {
            j.y("qrCode");
        } else {
            imageView = imageView3;
        }
        imageView.setImageBitmap(p.a(strW, og0.b.a(this, 140.0d), og0.b.a(this, 140.0d)));
        Object systemService = getSystemService("clipboard");
        j.f(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).addPrimaryClipChangedListener(this);
    }

    private final void ph() {
        String stringExtra = getIntent().getStringExtra("KEY_SP_DEVICE_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceContext = x7.i.u().c().z(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(KasaSetupInfoActivity this$0) {
        j.h(this$0, "this$0");
        this$0.rh();
    }

    private final void rh() {
        View view = this.mQrcodeLayout;
        if (view == null) {
            j.y("mQrcodeLayout");
            view = null;
        }
        f0.w(this);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        j.g(bitmapCreateBitmap, "createBitmap(width, heig… Bitmap.Config.ARGB_8888)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        view.draw(canvas);
        vb.t tVar = vb.t.f91352a;
        Context context = view.getContext();
        j.g(context, "this.context");
        tVar.f(context, bitmapCreateBitmap);
        f0.P(this, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = i.tv_copy;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            Object systemService = getSystemService("clipboard");
            j.f(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, new Regex("-").replace(this.strCode, "")));
        } else {
            int i12 = i.tv_save;
            if (numValueOf != null && numValueOf.intValue() == i12) {
                h.a(this, null, getString(u7.p.screenshot_request_permission_message), new h.c() { // from class: jg.e
                    @Override // an.h.c
                    public final void we() {
                        KasaSetupInfoActivity.qh(this.f80005a);
                    }
                });
            }
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_iot_device_setup_code_kasa);
        ph();
        initView();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Object systemService = getSystemService("clipboard");
        j.f(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).removePrimaryClipChangedListener(this);
    }

    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    public void onPrimaryClipChanged() {
        TSnackbar.x(this, u7.p.code_copied, 0).O();
    }
}
