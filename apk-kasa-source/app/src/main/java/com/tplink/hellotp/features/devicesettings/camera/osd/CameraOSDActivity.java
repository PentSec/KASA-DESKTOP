package com.tplink.hellotp.features.devicesettings.camera.osd;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import com.tplink.hellotp.features.devicesettings.camera.osd.CameraOSDActivity;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import gh.a;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import qf.c;
import qf.d;
import qf.e;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: CameraOSDActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001\"B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\f\u001a\u00020\u0004H\u0014J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/osd/CameraOSDActivity;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpActivity;", "Lqf/d;", "Lqf/c;", "Lpf0/j;", "wh", "xh", "Ah", "i", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "vh", "", "isTime", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Gc", "S8", "k5", "Te", "Lgh/a;", "k", "Lgh/a;", "displayTimeStampDelegate", "o", "displayLogoDelegate", "Lcom/tplinkra/iot/devices/DeviceContext;", "p", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "()V", "r", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraOSDActivity extends AbstractMvpActivity<d, c> implements d {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private a displayTimeStampDelegate;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private a displayLogoDelegate;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f16470q = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.osd.CameraOSDActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraOSDActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/osd/CameraOSDActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "a", "", "EXTRA_DEVICE_CONTEXT", "Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Activity activity, DeviceContext deviceContext) {
            j.h(activity, "activity");
            j.h(deviceContext, "deviceContext");
            Intent intent = new Intent(activity, (Class<?>) CameraOSDActivity.class);
            intent.putExtra("EXTRA_DEVICE_CONTEXT", Utils.A0(deviceContext));
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void Ah() {
        ((c) this.f22603g).Z2();
        ((c) this.f22603g).O1();
    }

    private final void i() {
        new n1.a(this, getString(p.text_something_went_wrong)).show();
    }

    private final void wh() {
        this.deviceContext = (DeviceContext) Utils.C(getIntent().getStringExtra("EXTRA_DEVICE_CONTEXT"), DeviceContextImpl.class);
    }

    private final void xh() {
        View viewFindViewById = findViewById(i.view_display_time_stamp);
        if (viewFindViewById != null) {
            a aVar = new a(viewFindViewById);
            this.displayTimeStampDelegate = aVar;
            aVar.a(new b.C0502b().o(getString(p.time_stamp_row_text)).t("yyyy-MM-dd HH:mm:ss").u(new CompoundButton.OnCheckedChangeListener() { // from class: qf.a
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    CameraOSDActivity.yh(this.f87122a, compoundButton, z11);
                }
            }).n());
        }
        View viewFindViewById2 = findViewById(i.view_display_logo);
        if (viewFindViewById2 != null) {
            a aVar2 = new a(viewFindViewById2);
            this.displayLogoDelegate = aVar2;
            aVar2.a(new b.C0502b().o(getString(p.logo_row_text)).u(new CompoundButton.OnCheckedChangeListener() { // from class: qf.b
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    CameraOSDActivity.zh(this.f87123a, compoundButton, z11);
                }
            }).n());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(CameraOSDActivity this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        a aVar = this$0.displayTimeStampDelegate;
        if (aVar != null) {
            aVar.A(true);
        }
        ((c) this$0.f22603g).g4(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(CameraOSDActivity this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        a aVar = this$0.displayLogoDelegate;
        if (aVar != null) {
            aVar.A(true);
        }
        ((c) this$0.f22603g).a6(z11);
    }

    @Override // qf.d
    public void Gc(boolean z11, boolean z12) {
        if (z11) {
            a aVar = this.displayTimeStampDelegate;
            if (aVar != null) {
                aVar.A(false);
            }
            a aVar2 = this.displayTimeStampDelegate;
            if (aVar2 != null) {
                aVar2.t(z12, true);
                return;
            }
            return;
        }
        a aVar3 = this.displayLogoDelegate;
        if (aVar3 != null) {
            aVar3.A(false);
        }
        a aVar4 = this.displayLogoDelegate;
        if (aVar4 != null) {
            aVar4.t(z12, true);
        }
    }

    @Override // qf.d
    public void S8(boolean z11) {
        if (z11) {
            a aVar = this.displayTimeStampDelegate;
            if (aVar != null) {
                aVar.A(false);
            }
        } else {
            a aVar2 = this.displayLogoDelegate;
            if (aVar2 != null) {
                aVar2.A(false);
            }
        }
        i();
    }

    @Override // qf.d
    public void Te(boolean z11) {
        if (z11) {
            a aVar = this.displayTimeStampDelegate;
            if (aVar != null) {
                aVar.A(false);
                return;
            }
            return;
        }
        a aVar2 = this.displayLogoDelegate;
        if (aVar2 != null) {
            aVar2.A(false);
        }
    }

    @Override // qf.d
    public void k5(boolean z11) {
        if (z11) {
            a aVar = this.displayTimeStampDelegate;
            if (aVar != null) {
                aVar.A(false);
            }
            a aVar2 = this.displayTimeStampDelegate;
            if (aVar2 != null) {
                aVar2.t(!aVar2.f(), true);
            }
        } else {
            a aVar3 = this.displayLogoDelegate;
            if (aVar3 != null) {
                aVar3.A(false);
            }
            a aVar4 = this.displayLogoDelegate;
            if (aVar4 != null) {
                aVar4.t(!aVar4.f(), true);
            }
        }
        i();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.layout_on_screen_display);
        xh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        a aVar = this.displayTimeStampDelegate;
        if (aVar != null) {
            aVar.A(true);
        }
        a aVar2 = this.displayLogoDelegate;
        if (aVar2 != null) {
            aVar2.A(true);
        }
        Ah();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    /* JADX INFO: renamed from: vh, reason: merged with bridge method [inline-methods] */
    public c i1() {
        wh();
        return new e(this.deviceContext);
    }
}
