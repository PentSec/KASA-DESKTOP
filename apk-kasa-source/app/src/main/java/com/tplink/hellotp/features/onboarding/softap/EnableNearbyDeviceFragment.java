package com.tplink.hellotp.features.onboarding.softap;

import an.h;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import sk.k;
import sk.l;
import u7.i;

/* JADX INFO: compiled from: EnableNearbyDeviceFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 *2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001+B\u0007¢\u0006\u0004\b(\u0010)J\b\u0010\u0005\u001a\u00020\u0004H\u0002J&\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0012\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\u0012\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0016J/\u0010 \u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0006\u0010\"\u001a\u00020\u0004R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006,"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/softap/EnableNearbyDeviceFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Landroid/view/View$OnClickListener;", "Lsk/l;", "Lpf0/j;", "yd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onStart", "", "onBackPressed", "Lsk/k;", "softAPSetupInterface", "ma", "", "f", "v", "onClick", "", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Ad", "Lsk/k;", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV2;", "g", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV2;", "nearByDevicePermissionDialog", "<init>", "()V", "k", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnableNearbyDeviceFragment extends TPFragment implements View.OnClickListener, l {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private k softAPSetupInterface;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private TPMaterialDialogV2 nearByDevicePermissionDialog;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f19559i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.softap.EnableNearbyDeviceFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnableNearbyDeviceFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/softap/EnableNearbyDeviceFragment$a;", "", "Lcom/tplink/hellotp/features/onboarding/softap/EnableNearbyDeviceFragment;", "a", "", "REQUEST_CODE_NEARBY_DEVICES_PERMISSION", "I", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final EnableNearbyDeviceFragment a() {
            return new EnableNearbyDeviceFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(EnableNearbyDeviceFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.yd();
    }

    private final void yd() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("package:");
        FragmentActivity activity = getActivity();
        sb2.append(activity != null ? activity.getPackageName() : null);
        startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(sb2.toString())));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Ad() {
        /*
            r3 = this;
            com.tplink.libbaseui.base.utils.TPMaterialDialogV2 r0 = r3.nearByDevicePermissionDialog
            r1 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r0.isShowing()
            r2 = 1
            if (r0 != r2) goto Ld
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r2 == 0) goto L11
            return
        L11:
            com.tplink.libbaseui.base.utils.TPMaterialDialogV2$Builder r0 = new com.tplink.libbaseui.base.utils.TPMaterialDialogV2$Builder
            android.content.Context r2 = r3.getContext()
            r0.<init>(r2)
            int r2 = u7.p.near_by_devices_needed_for_setup
            com.tplink.libbaseui.base.utils.TPMaterialDialogV2$Builder r0 = r0.setMessage(r2)
            com.tplink.libbaseui.base.utils.TPMaterialDialogV2$Builder r0 = r0.c(r1)
            com.tplink.libbaseui.base.utils.TPMaterialDialogV2$Builder r0 = r0.setCancelable(r1)
            r1 = 8
            com.tplink.libbaseui.base.utils.TPMaterialDialogV2$Builder r0 = r0.g(r1, r1)
            int r1 = u7.p.quicksetup_grant_permission_location_settings
            sk.f r2 = new sk.f
            r2.<init>()
            com.tplink.libbaseui.base.utils.TPMaterialDialogV2$Builder r0 = r0.p(r1, r2)
            int r1 = u7.p.common_cancel
            sk.g r2 = new sk.g
            r2.<init>()
            com.tplink.libbaseui.base.utils.TPMaterialDialogV2$Builder r0 = r0.m(r1, r2)
            java.lang.String r1 = "Builder(context)\n       … {_ ->\n\n                }"
            kotlin.jvm.internal.j.g(r0, r1)
            com.tplink.libbaseui.base.utils.TPMaterialDialogV2 r0 = r0.create()
            r3.nearByDevicePermissionDialog = r0
            if (r0 == 0) goto L54
            r0.show()
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.onboarding.softap.EnableNearbyDeviceFragment.Ad():void");
    }

    public void _$_clearFindViewByIdCache() {
        this.f19559i.clear();
    }

    @Override // sk.l
    /* JADX INFO: renamed from: f */
    public String getTAG() {
        return "EnableNearbyDeviceFragment";
    }

    @Override // sk.l
    public void ma(k kVar) {
        this.softAPSetupInterface = kVar;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        k kVar = this.softAPSetupInterface;
        if (kVar != null) {
            kVar.c0();
        }
        return this.softAPSetupInterface != null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = i.img_back;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            k kVar = this.softAPSetupInterface;
            if (kVar != null) {
                kVar.c0();
                return;
            }
            return;
        }
        int i12 = i.btn_bottom;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            if (!h.b(getContext())) {
                ActivityCompat.requestPermissions(requireActivity(), new String[]{"android.permission.NEARBY_WIFI_DEVICES"}, 32);
                return;
            }
            k kVar2 = this.softAPSetupInterface;
            if (kVar2 != null) {
                kVar2.e();
                return;
            }
            return;
        }
        int i13 = i.tv_skip;
        if (numValueOf != null && numValueOf.intValue() == i13) {
            zd0.a.r().K0(true);
            k kVar3 = this.softAPSetupInterface;
            if (kVar3 != null) {
                kVar3.g();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.kasa_near_by_devices_allow_activity, container, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        j.h(permissions, "permissions");
        j.h(grantResults, "grantResults");
        if (requestCode == 32) {
            if (!h.d(grantResults, new String[]{"android.permission.NEARBY_WIFI_DEVICES"})) {
                if (ActivityCompat.shouldShowRequestPermissionRationale(requireActivity(), "android.permission.NEARBY_WIFI_DEVICES")) {
                    return;
                }
                Ad();
            } else {
                k kVar = this.softAPSetupInterface;
                if (kVar != null) {
                    kVar.e();
                }
            }
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        k kVar;
        super.onStart();
        if (!h.b(getContext()) || (kVar = this.softAPSetupInterface) == null) {
            return;
        }
        kVar.e();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        ImageView imageView = (ImageView) view.findViewById(i.img_back);
        TextView textView = (TextView) view.findViewById(i.btn_bottom);
        TextView textView2 = (TextView) view.findViewById(i.tv_skip);
        imageView.setOnClickListener(this);
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(View view) {
    }
}
