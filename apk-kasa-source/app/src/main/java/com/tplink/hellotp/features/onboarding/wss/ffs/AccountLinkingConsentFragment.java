package com.tplink.hellotp.features.onboarding.wss.ffs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.onboarding.wss.ffs.AccountLinkingConsentFragment;
import com.tplink.hellotp.fragment.TPFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pl.l;
import pl.m;
import u7.h;
import u7.p;
import xk.a;
import xk.b;

/* JADX INFO: compiled from: AccountLinkingConsentFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J&\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/ffs/AccountLinkingConsentFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lpl/m;", "Lpf0/j;", "Dd", "Od", "Cd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Lpl/l;", "ffsOnboardingInterface", "g1", "", "onBackPressed", "f", "Lpl/l;", "<init>", "()V", "i", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AccountLinkingConsentFragment extends TPFragment implements m {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f20145k;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private l ffsOnboardingInterface;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f20147g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.wss.ffs.AccountLinkingConsentFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AccountLinkingConsentFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/wss/ffs/AccountLinkingConsentFragment$a;", "", "Landroid/os/Bundle;", "args", "Lcom/tplink/hellotp/features/onboarding/wss/ffs/AccountLinkingConsentFragment;", "b", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return AccountLinkingConsentFragment.f20145k;
        }

        public final AccountLinkingConsentFragment b(Bundle args) {
            j.h(args, "args");
            AccountLinkingConsentFragment accountLinkingConsentFragment = new AccountLinkingConsentFragment();
            accountLinkingConsentFragment.setArguments(args);
            return accountLinkingConsentFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = AccountLinkingConsentFragment.class.getSimpleName();
        j.g(simpleName, "AccountLinkingConsentFra…nt::class.java.simpleName");
        f20145k = simpleName;
    }

    private final void Cd() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void Dd() {
        l lVar = this.ffsOnboardingInterface;
        if (lVar != null) {
            lVar.xe();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(AccountLinkingConsentFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Dd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(AccountLinkingConsentFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Od();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(AccountLinkingConsentFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Cd();
    }

    private final void Od() {
        l lVar = this.ffsOnboardingInterface;
        if (lVar != null) {
            lVar.J5();
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f20147g.clear();
    }

    @Override // pl.m
    public void g1(l ffsOnboardingInterface) {
        j.h(ffsOnboardingInterface, "ffsOnboardingInterface");
        this.ffsOnboardingInterface = ffsOnboardingInterface;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_common_page_with_background_image_template, container, false);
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
        new a(view).d(new b.C0802b().f0(getString(p.ffs_link_with_alexa_title)).c0(getString(p.ffs_link_with_alexa_description)).V(getString(p.button_link_now)).T(new View.OnClickListener() { // from class: pl.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AccountLinkingConsentFragment.Ed(this.f86680a, view2);
            }
        }).L(getString(p.button_skip_linking)).J(new View.OnClickListener() { // from class: pl.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AccountLinkingConsentFragment.Gd(this.f86681a, view2);
            }
        }).S(h.ic_arrow_back).R(new View.OnClickListener() { // from class: pl.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AccountLinkingConsentFragment.Ld(this.f86696a, view2);
            }
        }).G(h.ic_works_with_kasa_artwork_bg).E());
    }
}
