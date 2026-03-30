package com.tplink.hellotp.features.onboarding.wss.accountlesscontrol;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlLinkingErrorFragment;
import com.tplink.hellotp.fragment.TPFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pn.d;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: AccountlessControlLinkingErrorFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0003 !\"B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J&\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006#"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lpn/d;", "Lpf0/j;", "yd", "Ad", "Landroid/content/Context;", "context", "onAttach", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "", "onBackPressed", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$a;", "f", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$a;", "accountLinkingErrorListener", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "g", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "<init>", "()V", "k", "a", "b", "c", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AccountlessControlLinkingErrorFragment extends TPFragment implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f20137o;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a accountLinkingErrorListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private AddDeviceViewType addDeviceViewType;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f20140i = new LinkedHashMap();

    /* JADX INFO: compiled from: AccountlessControlLinkingErrorFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$a;", "", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$b;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "onEvent", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void onEvent(b bVar);
    }

    /* JADX INFO: compiled from: AccountlessControlLinkingErrorFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$b;", "", "<init>", "()V", "a", "b", "c", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$b$a;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$b$b;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$b$c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static abstract class b {

        /* JADX INFO: compiled from: AccountlessControlLinkingErrorFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$b$a;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$b;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f20141a = new a();

            private a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlLinkingErrorFragment$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AccountlessControlLinkingErrorFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$b$b;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$b;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class C0333b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0333b f20142a = new C0333b();

            private C0333b() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AccountlessControlLinkingErrorFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$b$c;", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$b;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f20143a = new c();

            private c() {
                super(null);
            }
        }

        public /* synthetic */ b(f fVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.wss.accountlesscontrol.AccountlessControlLinkingErrorFragment$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AccountlessControlLinkingErrorFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment$c;", "", "", "addDeviceViewTypeString", "Lcom/tplink/hellotp/features/onboarding/wss/accountlesscontrol/AccountlessControlLinkingErrorFragment;", "b", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "ACCOUNT_LINKING_ERROR_BACKGROUND", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return AccountlessControlLinkingErrorFragment.f20137o;
        }

        public final AccountlessControlLinkingErrorFragment b(String addDeviceViewTypeString) {
            j.h(addDeviceViewTypeString, "addDeviceViewTypeString");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_ADD_DEVICE_VIEW_TYPE", addDeviceViewTypeString);
            AccountlessControlLinkingErrorFragment accountlessControlLinkingErrorFragment = new AccountlessControlLinkingErrorFragment();
            accountlessControlLinkingErrorFragment.setArguments(bundle);
            return accountlessControlLinkingErrorFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = AccountlessControlLinkingErrorFragment.class.getSimpleName();
        j.g(simpleName, "AccountlessControlLinkin…nt::class.java.simpleName");
        f20137o = simpleName;
    }

    private final void Ad() {
        a aVar = this.accountLinkingErrorListener;
        if (aVar != null) {
            aVar.onEvent(b.c.f20143a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(AccountlessControlLinkingErrorFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Ad();
    }

    private final void yd() {
        Bundle arguments = getArguments();
        this.addDeviceViewType = AddDeviceViewType.fromValue(arguments != null ? arguments.getString("EXTRA_KEY_ADD_DEVICE_VIEW_TYPE") : null);
    }

    public void _$_clearFindViewByIdCache() {
        this.f20140i.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        this.accountLinkingErrorListener = context instanceof a ? (a) context : null;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        a aVar = this.accountLinkingErrorListener;
        if (aVar == null) {
            return true;
        }
        aVar.onEvent(b.a.f20141a);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_common_page_with_svg_template, container, false);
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
        yd();
        aVar.d(new b.C0802b().f0(getString(p.kh300_setup_fail_title)).c0(getString(p.alexa_account_connect_failed_detail)).V(getString(p.button_ok_uppercase)).T(new View.OnClickListener() { // from class: ol.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AccountlessControlLinkingErrorFragment.Cd(this.f84235a, view2);
            }
        }).W("svg/onboarding/wss/linking_error.svg").E());
    }
}
