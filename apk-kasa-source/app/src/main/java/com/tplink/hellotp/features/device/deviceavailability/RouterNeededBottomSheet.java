package com.tplink.hellotp.features.device.deviceavailability;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.web.WebViewerActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: RouterNeededBottomSheet.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00122\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/RouterNeededBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "Uc", "Landroid/app/Dialog;", "dialog", "", "style", "Lpf0/j;", "setupDialog", "Landroid/view/View$OnClickListener;", "a", "Landroid/view/View$OnClickListener;", "learnMoreClickListener", "b", "cancelClickListener", "<init>", "()V", "d", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RouterNeededBottomSheet extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f14715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f14716f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f14719c = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener learnMoreClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.deviceavailability.d
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RouterNeededBottomSheet.Vc(this.f14751a, view);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener cancelClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.deviceavailability.e
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RouterNeededBottomSheet.Tc(this.f14764a, view);
        }
    };

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.RouterNeededBottomSheet$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RouterNeededBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001f\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/RouterNeededBottomSheet$a;", "", "Landroid/os/Bundle;", "args", "Lcom/tplink/hellotp/features/device/deviceavailability/RouterNeededBottomSheet;", "c", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "EXTRA_KEY_DEVICE_TYPE", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return RouterNeededBottomSheet.f14716f;
        }

        public final String b() {
            return RouterNeededBottomSheet.f14715e;
        }

        public final RouterNeededBottomSheet c(Bundle args) {
            j.h(args, "args");
            RouterNeededBottomSheet routerNeededBottomSheet = new RouterNeededBottomSheet();
            routerNeededBottomSheet.setArguments(args);
            return routerNeededBottomSheet;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RouterNeededBottomSheet.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14720a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            try {
                iArr[DeviceType.DOOR_LOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceType.MOTION_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceType.CONTACT_SENSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeviceType.IOT_ROUTER_SMART_BULB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14720a = iArr;
        }
    }

    static {
        String simpleName = RouterNeededBottomSheet.class.getSimpleName();
        f14715e = simpleName;
        f14716f = simpleName + ".EXTRA_KEY_DEVICE_TYPE";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Tc(RouterNeededBottomSheet this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
    }

    private final String Uc() {
        String string;
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.containsKey(f14716f);
            }
            Bundle arguments2 = getArguments();
            string = arguments2 != null ? arguments2.getString(f14716f) : null;
        } else {
            string = "";
        }
        DeviceType deviceTypeFromValue = DeviceType.fromValue(string);
        j.g(deviceTypeFromValue, "fromValue(deviceTypeString)");
        int i11 = b.f14720a[deviceTypeFromValue.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? getString(p.iot_setup_sr_required_detail, getString(p.smart_sensor)) : getString(p.iot_setup_sr_required_detail, getString(p.smart_bulb)) : getString(p.iot_setup_sr_required_detail, getString(p.iot_setup_sr_required_door_window_sensor)) : getString(p.iot_setup_sr_required_detail, getString(p.iot_setup_sr_required_motion_sensor)) : getString(p.iot_setup_sr_required_detail, getString(p.iot_setup_sr_required_doorlock));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vc(RouterNeededBottomSheet this$0, View view) {
        j.h(this$0, "this$0");
        WebViewerActivity.qh(this$0.getActivity(), "https://www.tp-link.com/us/products/details/SR20.html");
        this$0.dismiss();
    }

    public void _$_clearFindViewByIdCache() {
        this.f14719c.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @SuppressLint({"RestrictedApi"})
    public void setupDialog(Dialog dialog, int i11) {
        j.h(dialog, "dialog");
        super.setupDialog(dialog, i11);
        View viewInflate = View.inflate(getContext(), u7.j.bottom_sheet_router_needed, null);
        TextViewPlus textViewPlus = (TextViewPlus) viewInflate.findViewById(i.text_subtitle);
        String strUc = Uc();
        if (strUc == null) {
            strUc = "";
        }
        textViewPlus.setText(strUc);
        ((TextViewPlus) viewInflate.findViewById(i.button_secondary)).setOnClickListener(this.learnMoreClickListener);
        ((TextViewPlus) viewInflate.findViewById(i.button_link_text)).setOnClickListener(this.cancelClickListener);
        dialog.setContentView(viewInflate);
    }
}
