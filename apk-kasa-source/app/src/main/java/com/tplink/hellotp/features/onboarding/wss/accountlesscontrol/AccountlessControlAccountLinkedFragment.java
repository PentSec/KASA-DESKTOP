package com.tplink.hellotp.features.onboarding.wss.accountlesscontrol;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlAccountLinkedFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.c;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.u;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.UnlinkRequest;
import com.tplinkra.iot.authentication.impl.UnlinkResponse;
import com.tplinkra.iotclient.ClientFactory;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.p;
import u7.q;
import xk.b;

/* JADX INFO: compiled from: AccountlessControlAccountLinkedFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0003/01B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J&\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u001c\u001a\u00020\fH\u0016R\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(¨\u00062"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lpn/d;", "Lpf0/j;", "Sd", "re", "me", "Od", "", "errorCode", "Wd", "je", "", "isShow", "fe", "Landroid/content/Context;", "context", "onAttach", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onBackPressed", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$a;", "f", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$a;", "accountLinkedListener", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "g", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "Ljava/util/ArrayList;", "", "i", "Ljava/util/ArrayList;", "integrationIds", "k", "unlinkedIntegrationIds", "<init>", "()V", "p", "a", "b", "c", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AccountlessControlAccountLinkedFragment extends TPFragment implements pn.d {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f20104q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f20105r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f20106s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f20107v;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a accountLinkedListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private AddDeviceViewType addDeviceViewType;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f20112o = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ArrayList<String> integrationIds = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ArrayList<String> unlinkedIntegrationIds = new ArrayList<>();

    /* JADX INFO: compiled from: AccountlessControlAccountLinkedFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$a;", "", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "onEvent", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void onEvent(b bVar);
    }

    /* JADX INFO: compiled from: AccountlessControlAccountLinkedFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b;", "", "<init>", "()V", "a", "b", "c", "d", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b$a;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b$b;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b$c;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b$d;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static abstract class b {

        /* JADX INFO: compiled from: AccountlessControlAccountLinkedFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b$a;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f20113a = new a();

            private a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlAccountLinkedFragment$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AccountlessControlAccountLinkedFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b$b;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class C0331b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0331b f20114a = new C0331b();

            private C0331b() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AccountlessControlAccountLinkedFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b$c;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f20115a = new c();

            private c() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AccountlessControlAccountLinkedFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b$d;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$b;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class d extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f20116a = new d();

            private d() {
                super(null);
            }
        }

        public /* synthetic */ b(f fVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlAccountLinkedFragment$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AccountlessControlAccountLinkedFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$c;", "", "", "addDeviceViewTypeString", "Ljava/util/ArrayList;", "integrationIds", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment;", "b", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "ACCOUNT_LINKED_BACKGROUND", "", "HAS_NO_PERMISSION_TO_UNLINK", "I", "UNLINK_SOURCE", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return AccountlessControlAccountLinkedFragment.f20104q;
        }

        public final AccountlessControlAccountLinkedFragment b(String addDeviceViewTypeString, ArrayList<String> integrationIds) {
            j.h(addDeviceViewTypeString, "addDeviceViewTypeString");
            j.h(integrationIds, "integrationIds");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_ADD_DEVICE_VIEW_TYPE", addDeviceViewTypeString);
            if (!integrationIds.isEmpty()) {
                bundle.putStringArrayList("EXTRA_KEY_INTEGRATION_ID_LIST", integrationIds);
            }
            AccountlessControlAccountLinkedFragment accountlessControlAccountLinkedFragment = new AccountlessControlAccountLinkedFragment();
            accountlessControlAccountLinkedFragment.setArguments(bundle);
            return accountlessControlAccountLinkedFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AccountlessControlAccountLinkedFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlAccountLinkedFragment$d", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "g", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AccountlessControlAccountLinkedFragment f20117d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(com.tplink.hellotp.util.b bVar, AccountlessControlAccountLinkedFragment accountlessControlAccountLinkedFragment) {
            super(bVar);
            this.f20117d = accountlessControlAccountLinkedFragment;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(AccountlessControlAccountLinkedFragment.INSTANCE.a(), "unlinkRequest: onComplete");
            if (td0.c.c(iotResponse, UnlinkResponse.class)) {
                this.f20117d.re();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            this.f20117d.Wd(Utils.J(iotResponse.getErrorCode(), 0));
            r.c(AccountlessControlAccountLinkedFragment.INSTANCE.a(), "unlinkRequest: onException", iotResponse.getException());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            this.f20117d.Wd(Utils.J(iotResponse.getErrorCode(), 0));
            r.b(AccountlessControlAccountLinkedFragment.INSTANCE.a(), "unlinkRequest: onFailed" + iotResponse.getMsg());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            this.f20117d.fe(false);
            super.h(iOTResponse);
        }
    }

    static {
        String simpleName = AccountlessControlAccountLinkedFragment.class.getSimpleName();
        j.g(simpleName, "AccountlessControlAccoun…nt::class.java.simpleName");
        f20104q = simpleName;
        f20105r = simpleName + "_TAG_CONFIRM_UNLINK_DIALOG";
        f20106s = simpleName + "_TAG_PROGRESS_DIALOG_FRAGMENT";
        f20107v = simpleName + "_TAG_GOTO_ALEXA_TO_UNLINK_DIALOG";
    }

    private final void Od() {
        this.unlinkedIntegrationIds.clear();
        fe(true);
        UnlinkRequest unlinkRequest = new UnlinkRequest();
        AddDeviceViewType addDeviceViewType = this.addDeviceViewType;
        unlinkRequest.setNetwork(addDeviceViewType != null ? nd.a.INSTANCE.i(addDeviceViewType) : null);
        unlinkRequest.setRequestSource("app");
        UserContext userContextO = td0.c.o(zd0.a.r());
        ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().request(unlinkRequest).userContext(userContextO).build(), new d(new b.C0358b().j(userContextO).f(), this));
    }

    private final void Sd() {
        ArrayList<String> stringArrayList;
        Bundle arguments = getArguments();
        this.addDeviceViewType = AddDeviceViewType.fromValue(arguments != null ? arguments.getString("EXTRA_KEY_ADD_DEVICE_VIEW_TYPE") : null);
        this.integrationIds.clear();
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (stringArrayList = arguments2.getStringArrayList("EXTRA_KEY_INTEGRATION_ID_LIST")) == null) {
            return;
        }
        this.integrationIds.addAll(stringArrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Wd(int i11) {
        if (i11 == -99149) {
            je();
        } else {
            Snackbar.make(this.f21518b, getString(p.msg_failed_auto), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(AccountlessControlAccountLinkedFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.me();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(AccountlessControlAccountLinkedFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fe(boolean z11) {
        if (!z11) {
            FragmentActivity activity = getActivity();
            u.a(activity != null ? activity.getSupportFragmentManager() : null, f20106s);
        } else {
            FragmentActivity activity2 = getActivity();
            FragmentActivity activity3 = getActivity();
            u.b(activity2, activity3 != null ? activity3.getSupportFragmentManager() : null, getString(p.toast_waiting), f20106s);
        }
    }

    private final void je() {
        Context context;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            String str = f20107v;
            if (supportFragmentManager.findFragmentByTag(str) != null || (context = getContext()) == null) {
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(context, q.AppDialogAlert);
            builder.setPositiveButton(p.button_got_it, new DialogInterface.OnClickListener() { // from class: ol.e
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    AccountlessControlAccountLinkedFragment.le(this.f84229a, dialogInterface, i11);
                }
            });
            String string = getString(p.goto_alexa_to_unlink_msg);
            j.g(string, "getString(R.string.goto_alexa_to_unlink_msg)");
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", string, builder);
            alertStyleDialogFragmentGd.setCancelable(false);
            if (!this.f21519c || alertStyleDialogFragmentGd.isVisible()) {
                return;
            }
            alertStyleDialogFragmentGd.sd(getActivity(), str);
            activity.getSupportFragmentManager().executePendingTransactions();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(AccountlessControlAccountLinkedFragment this$0, DialogInterface dialogInterface, int i11) {
        j.h(this$0, "this$0");
        dialogInterface.dismiss();
        this$0.re();
    }

    private final void me() {
        Context context;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            String str = f20105r;
            if (supportFragmentManager.findFragmentByTag(str) != null || (context = getContext()) == null) {
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(context, q.AppDialogAlert);
            builder.setPositiveButton(p.works_with_kasa_unlink, new DialogInterface.OnClickListener() { // from class: ol.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    AccountlessControlAccountLinkedFragment.ne(this.f84228a, dialogInterface, i11);
                }
            });
            builder.setNegativeButton(p.button_cancel, new DialogInterface.OnClickListener() { // from class: ol.d
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    AccountlessControlAccountLinkedFragment.pe(dialogInterface, i11);
                }
            });
            String string = getString(p.works_with_kasa_unlink_tips);
            j.g(string, "getString(R.string.works_with_kasa_unlink_tips)");
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", string, builder);
            alertStyleDialogFragmentGd.setCancelable(false);
            if (!this.f21519c || alertStyleDialogFragmentGd.isVisible()) {
                return;
            }
            alertStyleDialogFragmentGd.sd(getActivity(), str);
            activity.getSupportFragmentManager().executePendingTransactions();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ne(AccountlessControlAccountLinkedFragment this$0, DialogInterface dialogInterface, int i11) {
        j.h(this$0, "this$0");
        dialogInterface.dismiss();
        this$0.Od();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(DialogInterface dialogInterface, int i11) {
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void re() {
        a aVar = this.accountLinkedListener;
        if (aVar != null) {
            aVar.onEvent(b.c.f20115a);
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f20112o.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        this.accountLinkedListener = context instanceof a ? (a) context : null;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        a aVar = this.accountLinkedListener;
        if (aVar == null) {
            return true;
        }
        aVar.onEvent(b.a.f20113a);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(u7.j.fragment_common_page_with_svg_template, container, false);
        this.f21518b = viewInflate;
        return viewInflate;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        xk.a aVar = new xk.a(view);
        Sd();
        aVar.d(new b.C0802b().f0(getString(p.alexa_account_connected_title)).c0(getString(p.alexa_account_connected_detail)).V(getString(p.works_with_kasa_unlink)).U(u7.j.widget_style_floating_button_negative).T(new View.OnClickListener() { // from class: ol.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AccountlessControlAccountLinkedFragment.ce(this.f84226a, view2);
            }
        }).W("svg/onboarding/wss/linking_success.svg").R(new View.OnClickListener() { // from class: ol.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AccountlessControlAccountLinkedFragment.de(this.f84227a, view2);
            }
        }).E());
    }
}
