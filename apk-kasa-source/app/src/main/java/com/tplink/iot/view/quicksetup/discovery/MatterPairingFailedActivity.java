package com.tplink.iot.view.quicksetup.discovery;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.iot.view.quicksetup.discovery.MatterPairingFailedActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplinkra.db.android.model.Device;
import ix.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: MatterPairingFailedActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 #2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0012\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\f\u001a\u00020\u0002H\u0016R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006$"}, d2 = {"Lcom/tplink/iot/view/quicksetup/discovery/MatterPairingFailedActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initData", "initView", "mh", "lh", "kh", "jh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onBackPressed", "", "a", "Ljava/lang/String;", "mDeviceModel", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "mDeviceLedImage", "Lcom/tplink/libbaseui/base/widget/PointTextView;", "c", "Lcom/tplink/libbaseui/base/widget/PointTextView;", "mTitle1", "d", "mTitle2", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "mErrorMessage1", "f", "mErrorMessage2", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MatterPairingFailedActivity extends BaseActivity {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ImageView mDeviceLedImage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private PointTextView mTitle1;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private PointTextView mTitle2;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TextView mErrorMessage1;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private TextView mErrorMessage2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f56364g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mDeviceModel = "";

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.discovery.MatterPairingFailedActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MatterPairingFailedActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/quicksetup/discovery/MatterPairingFailedActivity$a;", "", "Landroid/app/Activity;", "activity", "", Device.DEVICE_MODEL, "", "requestCode", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Activity activity, String str, int i11) {
            j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) MatterPairingFailedActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("device_model", str);
            intent.putExtras(bundle);
            activity.startActivityForResult(intent, i11);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gh(MatterPairingFailedActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.setResult(-1);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(MatterPairingFailedActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.jh();
    }

    public static final void ih(Activity activity, String str, int i11) {
        INSTANCE.a(activity, str, i11);
    }

    private final void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_model") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceModel = stringExtra;
    }

    private final void initView() {
        com.tplink.iot.view.quicksetup.base.j.n0(this, (TextView) findViewById(R.id.tv_contact_us), this.mDeviceModel);
        ((Button) findViewById(R.id.btn_bottom)).setOnClickListener(new View.OnClickListener() { // from class: mx.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MatterPairingFailedActivity.gh(this.f83020a, view);
            }
        });
        ((ImageView) findViewById(R.id.img_close)).setOnClickListener(new View.OnClickListener() { // from class: mx.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MatterPairingFailedActivity.hh(this.f83021a, view);
            }
        });
        this.mDeviceLedImage = (ImageView) findViewById(R.id.img_ble_state);
        this.mTitle1 = (PointTextView) findViewById(R.id.tv_reset_title1);
        this.mTitle2 = (PointTextView) findViewById(R.id.tv_reset_title2);
        this.mErrorMessage1 = (TextView) findViewById(R.id.failed_to_connect_one);
        this.mErrorMessage2 = (TextView) findViewById(R.id.failed_to_connect_two);
    }

    private final void jh() {
        ix.a.h(this, b.l(this.mDeviceModel).getDeviceType(), this.mDeviceModel, "PairingFailedPage");
    }

    private final void kh() {
        PointTextView pointTextView = this.mTitle1;
        if (pointTextView != null) {
            pointTextView.setContent(getString(R.string.quicksetup_solid_green));
        }
        PointTextView pointTextView2 = this.mTitle2;
        if (pointTextView2 != null) {
            pointTextView2.setContent(getString(R.string.quicksetup_not_solid_green));
        }
        TextView textView = this.mErrorMessage1;
        if (textView != null) {
            textView.setText(getString(R.string.matter_pair_failed_remind_msg_1));
        }
        TextView textView2 = this.mErrorMessage2;
        if (textView2 == null) {
            return;
        }
        textView2.setText(getString(R.string.matter_pair_failed_remind_msg_2));
    }

    private final void lh() {
        PointTextView pointTextView = this.mTitle1;
        if (pointTextView != null) {
            pointTextView.setContent(getString(R.string.led_solid_amber_or_red));
        }
        PointTextView pointTextView2 = this.mTitle2;
        if (pointTextView2 != null) {
            pointTextView2.setContent(getString(R.string.led_solid_not_amber_or_red));
        }
        TextView textView = this.mErrorMessage1;
        if (textView != null) {
            textView.setText(getString(R.string.matter_pair_failed_remind_msg_1));
        }
        TextView textView2 = this.mErrorMessage2;
        if (textView2 == null) {
            return;
        }
        textView2.setText(getString(R.string.matter_pair_failed_remind_msg_2));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void mh() {
        /*
            r2 = this;
            java.lang.String r0 = r2.mDeviceModel
            int r1 = r0.hashCode()
            switch(r1) {
                case 66157766: goto L63;
                case 69015751: goto L4c;
                case 69015813: goto L35;
                case 71786319: goto L2c;
                case 71786381: goto L23;
                case 71786438: goto Lb;
                default: goto L9;
            }
        L9:
            goto L79
        Lb:
            java.lang.String r1 = "KS240"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L15
            goto L79
        L15:
            android.widget.ImageView r0 = r2.mDeviceLedImage
            if (r0 == 0) goto L1f
            r1 = 2131233636(0x7f080b64, float:1.8083415E38)
            r0.setImageResource(r1)
        L1f:
            r2.lh()
            goto L79
        L23:
            java.lang.String r1 = "KS225"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3e
            goto L79
        L2c:
            java.lang.String r1 = "KS205"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L55
            goto L79
        L35:
            java.lang.String r1 = "HS220"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3e
            goto L79
        L3e:
            android.widget.ImageView r0 = r2.mDeviceLedImage
            if (r0 == 0) goto L48
            r1 = 2131233632(0x7f080b60, float:1.8083407E38)
            r0.setImageResource(r1)
        L48:
            r2.lh()
            goto L79
        L4c:
            java.lang.String r1 = "HS200"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L55
            goto L79
        L55:
            android.widget.ImageView r0 = r2.mDeviceLedImage
            if (r0 == 0) goto L5f
            r1 = 2131233627(0x7f080b5b, float:1.8083397E38)
            r0.setImageResource(r1)
        L5f:
            r2.lh()
            goto L79
        L63:
            java.lang.String r1 = "EP40M"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6c
            goto L79
        L6c:
            android.widget.ImageView r0 = r2.mDeviceLedImage
            if (r0 == 0) goto L76
            r1 = 2131233238(0x7f0809d6, float:1.8082608E38)
            r0.setImageResource(r1)
        L76:
            r2.kh()
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.quicksetup.discovery.MatterPairingFailedActivity.mh():void");
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        jh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_matter_pairing_failed);
        initData();
        initView();
        mh();
    }
}
