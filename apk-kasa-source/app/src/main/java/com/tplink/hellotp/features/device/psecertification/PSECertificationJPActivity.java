package com.tplink.hellotp.features.device.psecertification;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.psecertification.c;
import com.tplink.hellotp.features.device.psecertification.d;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import u7.i;
import u7.j;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class PSECertificationJPActivity extends AbstractMvpActivity<com.tplink.hellotp.features.device.psecertification.b, com.tplink.hellotp.features.device.psecertification.a> implements com.tplink.hellotp.features.device.psecertification.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f15403p = pn.a.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f15404q = pn.a.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AddDeviceViewType f15405k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f15406o;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((com.tplink.hellotp.features.device.psecertification.a) ((AbstractMvpActivity) PSECertificationJPActivity.this).f22603g).n5(new c.AcceptSelected(PSECertificationJPActivity.this.f15406o));
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PSECertificationJPActivity.this.zh().show();
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            ((com.tplink.hellotp.features.device.psecertification.a) ((AbstractMvpActivity) PSECertificationJPActivity.this).f22603g).n5(new c.ConfirmRejectSelected(PSECertificationJPActivity.this.f15406o));
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f15412b;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f15412b = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_PLUG_MINI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15412b[AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15412b[AddDeviceViewType.DEVICE_SMART_BULB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[DeviceType.values().length];
            f15411a = iArr2;
            try {
                iArr2[DeviceType.SMART_PLUG_MINI.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15411a[DeviceType.SMART_BULB.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void Ah() {
        Intent intent = new Intent();
        intent.putExtra("EXTRA_ADD_DEVICE_VIEW_TYPE", this.f15405k);
        intent.putExtra("EXTRA_DEVICE_ID", this.f15406o);
        setResult(-1, intent);
        finish();
    }

    private void Bh() {
        Intent intent = new Intent();
        intent.putExtra("EXTRA_DEVICE_ID", this.f15406o);
        setResult(f15404q, intent);
        finish();
    }

    private void Ch(AddDeviceViewType addDeviceViewType) {
        ViewStub viewStub = (ViewStub) findViewById(i.view_stub);
        ViewStub viewStub2 = (ViewStub) findViewById(i.buttons_view_stub);
        int i11 = e.f15412b[addDeviceViewType.ordinal()];
        if (i11 == 1 || i11 == 2) {
            viewStub.setLayoutResource(j.smart_plug_mini_pse_jp);
            viewStub.inflate();
        } else if (i11 == 3) {
            viewStub.setLayoutResource(j.smart_bulb_pse_jp);
            viewStub.inflate();
        }
        viewStub2.setLayoutResource(j.view_pse_jp_buttons_2_0_style);
        viewStub2.inflate();
        Button button = (Button) findViewById(i.agree_button);
        TextView textView = (TextView) findViewById(i.disagree_text);
        button.setOnClickListener(new a());
        textView.setOnClickListener(new b());
    }

    public static Intent xh(Context context, AddDeviceViewType addDeviceViewType) {
        Intent intent = new Intent(context, (Class<?>) PSECertificationJPActivity.class);
        if (addDeviceViewType != null) {
            intent.putExtra("EXTRA_ADD_DEVICE_VIEW_TYPE", addDeviceViewType);
        }
        return intent;
    }

    public static Intent yh(Context context, DeviceContext deviceContext) {
        int i11 = e.f15411a[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
        Intent intentXh = xh(context, i11 != 1 ? i11 != 2 ? null : AddDeviceViewType.DEVICE_SMART_BULB : (deviceContext == null || !DeviceRegistry.SmartPlug.EP25.equals(deviceContext.getModel())) ? AddDeviceViewType.DEVICE_SMART_PLUG_MINI : AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125);
        intentXh.putExtra("EXTRA_DEVICE_ID", deviceContext.getDeviceId());
        return intentXh;
    }

    @Override // com.tplink.hellotp.features.device.psecertification.b
    public void af(com.tplink.hellotp.features.device.psecertification.d dVar) {
        if (dVar instanceof d.a) {
            Ah();
        } else if (dVar instanceof d.b) {
            Bh();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_pse_disclaimer_jp);
        if (getIntent().getExtras() != null) {
            AddDeviceViewType addDeviceViewType = (AddDeviceViewType) getIntent().getExtras().getSerializable("EXTRA_ADD_DEVICE_VIEW_TYPE");
            this.f15405k = addDeviceViewType;
            Ch(addDeviceViewType);
            this.f15406o = getIntent().getExtras().getString("EXTRA_DEVICE_ID");
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: wh, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.psecertification.a i1() {
        return new PSECertificationJPPresenter(this.f10589a.c(), (com.tplink.hellotp.domain.device.psecertification.a) this.f10589a.h().get(com.tplink.hellotp.domain.device.psecertification.a.class));
    }

    public Dialog zh() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, q.AppAlertDialog);
        builder.setTitle("注意");
        builder.setMessage("同意画面にて同意ボタンを押さないと、設定画面・運用画面には移行しない。");
        builder.setPositiveButton("いいよ", new c());
        builder.setNegativeButton("戻る", new d());
        return builder.create();
    }
}
