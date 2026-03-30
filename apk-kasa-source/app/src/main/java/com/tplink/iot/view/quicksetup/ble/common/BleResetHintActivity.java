package com.tplink.iot.view.quicksetup.ble.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.iot.databinding.ActivityBleResetHintBinding;
import com.tplink.iot.view.quicksetup.base.l;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yc0.c;

/* JADX INFO: compiled from: BleResetHintActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u0011B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\b\u0010\u000b\u001a\u00020\u0003H\u0014J\b\u0010\f\u001a\u00020\u0003H\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/view/quicksetup/ble/common/BleResetHintActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "gh", "eh", "fh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "onStop", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/databinding/ActivityBleResetHintBinding;", "a", "Lcom/tplink/iot/databinding/ActivityBleResetHintBinding;", "binding", "b", "Landroid/view/View;", "mResetContentView", "", "c", "Ljava/lang/String;", Device.DEVICE_MODEL, "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BleResetHintActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityBleResetHintBinding binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private View mResetContentView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String deviceModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f55775d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.ble.common.BleResetHintActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BleResetHintActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/quicksetup/ble/common/BleResetHintActivity$a;", "", "Landroid/content/Context;", "context", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context context, String str) {
            j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) BleResetHintActivity.class);
            intent.putExtra("device_model", str);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: BleResetHintActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55776a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            try {
                iArr[EnumDeviceType.TAPO_SWITCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f55776a = iArr;
        }
    }

    private final void eh() {
        EnumDeviceType enumDeviceTypeL = ix.b.l(this.deviceModel);
        int i11 = enumDeviceTypeL == null ? -1 : b.f55776a[enumDeviceTypeL.ordinal()];
        if (i11 == 1 || i11 == 2) {
            fh();
        }
    }

    private final void fh() {
        View view = this.mResetContentView;
        if (view == null) {
            return;
        }
        if (c.z(this.deviceModel)) {
            TextView textView = (TextView) view.findViewById(R.id.tv_reset_hint);
            if (textView != null) {
                textView.setText(getString(R.string.ks240_offline_troubleshooting_press_and_hold_reset_button_to_reset_hint, 5));
            }
        } else {
            l.q(this, view.findViewById(R.id.tv_reset_hint));
        }
        if (m.i()) {
            ImageView imageView = (ImageView) view.findViewById(R.id.image_reset);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ((KasaLottieAnimationView) view.findViewById(R.id.view_animation)).setVisibility(0);
            ((KasaLottieAnimationView) view.findViewById(R.id.view_animation)).setAnimation(l.h(this.deviceModel));
            return;
        }
        ImageView imageView2 = (ImageView) view.findViewById(R.id.image_reset);
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        ((KasaLottieAnimationView) view.findViewById(R.id.view_animation)).setVisibility(8);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.image_reset);
        if (imageView3 != null) {
            imageView3.setImageResource(l.i(this.deviceModel));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void gh() {
        /*
            r3 = this;
            com.tplink.iot.databinding.ActivityBleResetHintBinding r0 = r3.binding
            if (r0 != 0) goto La
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.j.y(r0)
            r0 = 0
        La:
            androidx.databinding.ViewStubProxy r0 = r0.f25986b
            java.lang.String r1 = "binding.viewStubResetHint"
            kotlin.jvm.internal.j.g(r0, r1)
            android.view.ViewStub r1 = r0.getViewStub()
            if (r1 == 0) goto L26
            java.lang.String r2 = r3.deviceModel
            int r2 = gx.a.e(r2)
            r1.setLayoutResource(r2)
            android.view.View r1 = r1.inflate()
            if (r1 != 0) goto L2a
        L26:
            android.view.View r1 = r0.getRoot()
        L2a:
            r3.mResetContentView = r1
            r3.eh()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.quicksetup.ble.common.BleResetHintActivity.gh():void");
    }

    private final void initData() {
        Intent intent = getIntent();
        ActivityBleResetHintBinding activityBleResetHintBinding = null;
        this.deviceModel = intent != null ? intent.getStringExtra("device_model") : null;
        ActivityBleResetHintBinding activityBleResetHintBinding2 = this.binding;
        if (activityBleResetHintBinding2 == null) {
            j.y("binding");
        } else {
            activityBleResetHintBinding = activityBleResetHintBinding2;
        }
        activityBleResetHintBinding.d(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            onBackPressed();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_ble_reset_hint);
        j.g(contentView, "setContentView(this, R.l….activity_ble_reset_hint)");
        this.binding = (ActivityBleResetHintBinding) contentView;
        initData();
        gh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }
}
