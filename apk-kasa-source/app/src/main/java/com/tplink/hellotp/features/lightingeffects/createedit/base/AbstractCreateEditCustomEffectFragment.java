package com.tplink.hellotp.features.lightingeffects.createedit.base;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.fragment.FragmentKt;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.lightingeffects.createedit.CreateEditSharedViewModel;
import com.tplink.hellotp.features.lightingeffects.createedit.base.a;
import com.tplink.hellotp.features.lightingeffects.createedit.base.b;
import com.tplink.hellotp.features.lightingeffects.createedit.base.c;
import com.tplink.hellotp.features.lightingeffects.createedit.base.d;
import com.tplink.hellotp.features.lightingeffects.createedit.base.e;
import com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectFragmentArgs;
import com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNameFragmentArgs;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.color.HSB;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m;
import lo.a;
import u7.i;

/* JADX INFO: compiled from: AbstractCreateEditCustomEffectFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0095\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\t*\u0001l\b&\u0018\u0000 r*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0003*\b\b\u0002\u0010\u0006*\u00020\u00052\u00020\u00072\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b2\u00020\u00052\b\u0012\u0004\u0012\u00020\n0\t:\u0001sB\u0007¢\u0006\u0004\bp\u0010qJ\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000f\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\rH\u0002J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\rH\u0002J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0004J\n\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0004J\n\u0010\u001c\u001a\u0004\u0018\u00010\nH\u0004J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0004J\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00028\u0002H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\"\u0010!J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00020#H\u0016J\u0010\u0010'\u001a\u00020\r2\u0006\u0010&\u001a\u00020%H\u0016J\u0012\u0010*\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016J&\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016J\u001a\u00102\u001a\u00020\r2\u0006\u00101\u001a\u00020/2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016J\b\u00103\u001a\u00020\rH\u0016J\b\u00104\u001a\u00020\rH\u0016J\b\u00105\u001a\u00020\rH\u0016J\u0017\u00106\u001a\u00028\u00002\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00028\u0001H\u0016¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0012\u0010<\u001a\u00020\r2\b\u0010;\u001a\u0004\u0018\u00010\nH\u0016R\"\u00101\u001a\u00028\u00008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010H\u001a\u00028\u00018\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u00109\"\u0004\bF\u0010GR\u001d\u0010N\u001a\u0004\u0018\u00010I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\"\u0010U\u001a\u00020\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010c\u001a\u0004\u0018\u00010\u001d8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010k\u001a\u00020d8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR&\u0010o\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010n¨\u0006t"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/AbstractCreateEditCustomEffectFragment;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/b;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/a;", "P", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/d;", "LISTENER", "Lcom/tplink/hellotp/fragment/TPFragment;", "", "Landroidx/lifecycle/Observer;", "", "Llo/b;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "ne", "yd", "le", "", "de", "()Ljava/lang/Integer;", "currentName", "rootNavGraphId", "me", "re", "Sd", "", "Ed", "Gd", "Ld", "Lcom/tplinkra/iot/devices/DeviceContext;", "Dd", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "ve", "(Lcom/tplink/hellotp/features/lightingeffects/createedit/base/d;)V", "Ke", "", "getListeners", "Landroid/content/Context;", "context", "onAttach", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onDestroyView", "onStart", "onStop", "Cd", "(Landroid/view/ViewGroup;)Lcom/tplink/hellotp/features/lightingeffects/createedit/base/b;", "Ad", "()Lcom/tplink/hellotp/features/lightingeffects/createedit/base/a;", "onEvent", "data", "pe", "f", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/b;", "fe", "()Lcom/tplink/hellotp/features/lightingeffects/createedit/base/b;", "De", "(Lcom/tplink/hellotp/features/lightingeffects/createedit/base/b;)V", "g", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/a;", "ce", "xe", "(Lcom/tplink/hellotp/features/lightingeffects/createedit/base/a;)V", "presenter", "Landroidx/navigation/NavController;", "i", "Lpf0/f;", "Wd", "()Landroidx/navigation/NavController;", "mainNavController", "k", "Z", "getHasInitializedRootView", "()Z", "setHasInitializedRootView", "(Z)V", "hasInitializedRootView", "o", "Landroid/view/View;", "rootView", "Llo/a;", "p", "Llo/a;", "observableDelegate", "q", "Lcom/tplinkra/iot/devices/DeviceContext;", "Od", "()Lcom/tplinkra/iot/devices/DeviceContext;", "setDeviceContext", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "deviceContext", "Lcom/tplink/hellotp/features/lightingeffects/createedit/CreateEditSharedViewModel;", "r", "Lcom/tplink/hellotp/features/lightingeffects/createedit/CreateEditSharedViewModel;", "je", "()Lcom/tplink/hellotp/features/lightingeffects/createedit/CreateEditSharedViewModel;", "Fe", "(Lcom/tplink/hellotp/features/lightingeffects/createedit/CreateEditSharedViewModel;)V", "viewModel", "com/tplink/hellotp/features/lightingeffects/createedit/base/AbstractCreateEditCustomEffectFragment$backPressedCallback$1", "s", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/AbstractCreateEditCustomEffectFragment$backPressedCallback$1;", "backPressedCallback", "<init>", "()V", "w", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractCreateEditCustomEffectFragment<V extends b, P extends a<V>, LISTENER extends d> extends TPFragment implements qn.a, lo.a, d, Observer<String> {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f17980x = AbstractCreateEditCustomEffectFragment.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public V view;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public P presenter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean hasInitializedRootView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private View rootView;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    protected CreateEditSharedViewModel viewModel;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f17990v = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mainNavController = kotlin.b.b(new yf0.a<NavController>(this) { // from class: com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment$mainNavController$2
        final /* synthetic */ AbstractCreateEditCustomEffectFragment<V, P, LISTENER> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final NavController invoke() {
            return FragmentKt.findNavController(this.this$0);
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final lo.a<LISTENER> observableDelegate = a.InterfaceC0601a.INSTANCE.a();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final AbstractCreateEditCustomEffectFragment$backPressedCallback$1 backPressedCallback = new OnBackPressedCallback(this) { // from class: com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment$backPressedCallback$1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractCreateEditCustomEffectFragment<V, P, LISTENER> f17991a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(true);
            this.f17991a = this;
        }

        @Override // androidx.view.OnBackPressedCallback
        public void handleOnBackPressed() {
            this.f17991a.ne(c.g.f18006a);
        }
    };

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AbstractCreateEditCustomEffectFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/AbstractCreateEditCustomEffectFragment$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return AbstractCreateEditCustomEffectFragment.f17980x;
        }

        private Companion() {
        }
    }

    private final NavController Wd() {
        return (NavController) this.mainNavController.getValue();
    }

    private final Integer de() {
        NavGraph graph;
        NavController navControllerWd = Wd();
        if (navControllerWd == null || (graph = navControllerWd.getGraph()) == null) {
            return null;
        }
        return Integer.valueOf(graph.getId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [fg0.j, yf0.a] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    private final void le() {
        Integer numDe = de();
        final CreateEditSharedViewModel createEditSharedViewModel = 0;
        createEditSharedViewModel = 0;
        if (numDe != null) {
            final int iIntValue = numDe.intValue();
            final pf0.f fVarB = kotlin.b.b(new yf0.a<NavBackStackEntry>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment$initializeViewModel$lambda$0$$inlined$navGraphViewModels$default$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // yf0.a
                public final NavBackStackEntry invoke() {
                    return FragmentKt.findNavController(this).getBackStackEntry(iIntValue);
                }
            });
            pf0.f fVarCreateViewModelLazy = FragmentViewModelLazyKt.createViewModelLazy(this, m.b(CreateEditSharedViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment$initializeViewModel$lambda$0$$inlined$navGraphViewModels$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // yf0.a
                public final ViewModelStore invoke() {
                    NavBackStackEntry backStackEntry = (NavBackStackEntry) fVarB.getValue();
                    j.d(backStackEntry, "backStackEntry");
                    ViewModelStore viewModelStore = backStackEntry.getViewModelStore();
                    j.d(viewModelStore, "backStackEntry.viewModelStore");
                    return viewModelStore;
                }
            }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment$initializeViewModel$lambda$0$$inlined$navGraphViewModels$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // yf0.a
                public final ViewModelProvider.Factory invoke() {
                    ViewModelProvider.Factory factory;
                    yf0.a aVar = createEditSharedViewModel;
                    if (aVar != null && (factory = (ViewModelProvider.Factory) aVar.invoke()) != null) {
                        return factory;
                    }
                    NavBackStackEntry backStackEntry = (NavBackStackEntry) fVarB.getValue();
                    j.d(backStackEntry, "backStackEntry");
                    ViewModelProvider.Factory defaultViewModelProviderFactory = backStackEntry.getDefaultViewModelProviderFactory();
                    j.d(defaultViewModelProviderFactory, "backStackEntry.defaultViewModelProviderFactory");
                    return defaultViewModelProviderFactory;
                }
            });
            if (fVarCreateViewModelLazy != null) {
                createEditSharedViewModel = (CreateEditSharedViewModel) fVarCreateViewModelLazy.getValue();
            }
        }
        if (createEditSharedViewModel != 0) {
            Fe(createEditSharedViewModel);
        }
    }

    private final void me(String str, int i11) {
        SetEffectNameFragmentArgs setEffectNameFragmentArgsA = new SetEffectNameFragmentArgs.b().c(Ed()).b(str).d(i11).a();
        j.g(setEffectNameFragmentArgsA, "Builder()\n              …\n                .build()");
        NavController navControllerWd = Wd();
        if (navControllerWd != null) {
            navControllerWd.navigate(i.action_create_edit_effect_to_set_name, setEffectNameFragmentArgsA.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ne(lo.b bVar) {
        Iterator it = fe().getListeners().iterator();
        while (it.hasNext()) {
            ((d) it.next()).onEvent(bVar);
        }
    }

    private final void re() {
        String strGd = Gd();
        boolean zEd = Ed();
        String strLd = Ld();
        if (strLd == null || TextUtils.isEmpty(strLd)) {
            DeviceContext deviceContext = this.deviceContext;
            CustomEffectViewModelData value = je().o().getValue();
            if (deviceContext == null || value == null) {
                return;
            }
            ce().S6(deviceContext, strGd, value, zEd);
            return;
        }
        List<DeviceContext> listD = ((lh.d) this.f21517a.h().get(lh.d.class)).d(strLd);
        if (listD == null || !(!listD.isEmpty())) {
            return;
        }
        for (DeviceContext deviceContext2 : listD) {
            CustomEffectViewModelData value2 = je().o().getValue();
            if (deviceContext2 != null && value2 != null) {
                Ad().S6(deviceContext2, strGd, value2, zEd);
            }
        }
    }

    private final void yd() {
        OnBackPressedDispatcher onBackPressedDispatcher;
        setEnabled(false);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.onBackPressed();
    }

    public P Ad() {
        com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository = (com.tplink.hellotp.data.lightingeffects.b) this.f21517a.h().get(com.tplink.hellotp.data.lightingeffects.b.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a lightingEffectUsageInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b syncDeviceEffectsInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b.class);
        zd0.a aVarT = zd0.a.t(this.f21517a);
        j.g(aVarT, "getAppConfig(app)");
        j.g(lightingEffectsRepository, "lightingEffectsRepository");
        j.g(lightingEffectUsageInteractor, "lightingEffectUsageInteractor");
        j.g(syncDeviceEffectsInteractor, "syncDeviceEffectsInteractor");
        return new CreateEditCustomEffectCommonPresenter(aVarT, lightingEffectsRepository, lightingEffectUsageInteractor, syncDeviceEffectsInteractor);
    }

    public V Cd(ViewGroup container) {
        j.h(container, "container");
        return new h(container, Ed());
    }

    protected final DeviceContext Dd() {
        Bundle arguments = getArguments();
        boolean z11 = false;
        if (arguments != null && arguments.containsKey("device_id")) {
            z11 = true;
        }
        if (!z11) {
            return null;
        }
        Bundle arguments2 = getArguments();
        return this.f21517a.c().z(arguments2 != null ? arguments2.getString("device_id") : null);
    }

    public void De(V v11) {
        j.h(v11, "<set-?>");
        this.view = v11;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final boolean Ed() {
        /*
            r4 = this;
            android.os.Bundle r0 = r4.getArguments()
            java.lang.String r1 = "edit_mode"
            r2 = 0
            if (r0 == 0) goto L11
            boolean r0 = r0.containsKey(r1)
            r3 = 1
            if (r0 != r3) goto L11
            goto L12
        L11:
            r3 = r2
        L12:
            if (r3 == 0) goto L1e
            android.os.Bundle r0 = r4.getArguments()
            if (r0 == 0) goto L1e
            boolean r2 = r0.getBoolean(r1, r2)
        L1e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.base.AbstractCreateEditCustomEffectFragment.Ed():boolean");
    }

    protected final void Fe(CreateEditSharedViewModel createEditSharedViewModel) {
        j.h(createEditSharedViewModel, "<set-?>");
        this.viewModel = createEditSharedViewModel;
    }

    protected final String Gd() {
        Bundle arguments;
        Bundle arguments2 = getArguments();
        boolean z11 = false;
        if (arguments2 != null && arguments2.containsKey("effect_id")) {
            z11 = true;
        }
        if (!z11 || (arguments = getArguments()) == null) {
            return null;
        }
        return arguments.getString("effect_id");
    }

    @Override // lo.a
    /* JADX INFO: renamed from: Ke, reason: merged with bridge method [inline-methods] */
    public void fc(LISTENER listener) {
        j.h(listener, "listener");
        this.observableDelegate.fc(listener);
    }

    protected final String Ld() {
        Bundle arguments;
        Bundle arguments2 = getArguments();
        boolean z11 = false;
        if (arguments2 != null && arguments2.containsKey(FirebaseAnalytics.Param.GROUP_ID)) {
            z11 = true;
        }
        if (!z11 || (arguments = getArguments()) == null) {
            return null;
        }
        return arguments.getString(FirebaseAnalytics.Param.GROUP_ID);
    }

    /* JADX INFO: renamed from: Od, reason: from getter */
    protected final DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    public int Sd() {
        return Ed() ? u7.j.fragment_custom_effect_edit : u7.j.fragment_custom_effect_create;
    }

    public void _$_clearFindViewByIdCache() {
        this.f17990v.clear();
    }

    public P ce() {
        P p11 = this.presenter;
        if (p11 != null) {
            return p11;
        }
        j.y("presenter");
        return null;
    }

    public V fe() {
        V v11 = this.view;
        if (v11 != null) {
            return v11;
        }
        j.y("view");
        return null;
    }

    @Override // lo.a
    public Set<LISTENER> getListeners() {
        return this.observableDelegate.getListeners();
    }

    protected final CreateEditSharedViewModel je() {
        CreateEditSharedViewModel createEditSharedViewModel = this.viewModel;
        if (createEditSharedViewModel != null) {
            return createEditSharedViewModel;
        }
        j.y("viewModel");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        requireActivity().getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        le();
        this.deviceContext = Dd();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        if (this.rootView == null) {
            View viewInflate = inflater.inflate(Sd(), container, false);
            this.rootView = viewInflate;
            j.f(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            De(Cd((ViewGroup) viewInflate));
        }
        return this.rootView;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ce().s4(false);
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.d, lo.d
    public void onEvent(lo.b event) {
        j.h(event, "event");
        if (event instanceof c.Loaded) {
            c.Loaded loaded = (c.Loaded) event;
            je().s(loaded.getViewModelData(), true);
            if (loaded.getPreviewEffect()) {
                re();
                return;
            }
            return;
        }
        if (event instanceof c.EffectNameRowSelected) {
            Integer numDe = de();
            if (numDe != null) {
                me(((c.EffectNameRowSelected) event).getCurrentName(), numDe.intValue());
                return;
            }
            return;
        }
        if (event instanceof c.ColorCursorValueChange) {
            c.ColorCursorValueChange colorCursorValueChange = (c.ColorCursorValueChange) event;
            if (colorCursorValueChange.getLastFromUser()) {
                int index = colorCursorValueChange.getColorCursor().getIndex();
                HSB hsb = com.tplink.hellotp.util.h.d(CollectionsKt___CollectionsKt.m0(colorCursorValueChange.b()));
                CreateEditSharedViewModel createEditSharedViewModelJe = je();
                j.g(hsb, "hsb");
                createEditSharedViewModelJe.q(index, hsb);
                re();
                return;
            }
            return;
        }
        if (event instanceof c.SpeedSeekbarOnFinalValue) {
            je().u(((c.SpeedSeekbarOnFinalValue) event).getSpeed());
            re();
            return;
        }
        if (event instanceof c.j) {
            String strGd = Gd();
            boolean zEd = Ed();
            CustomEffectViewModelData value = je().o().getValue();
            if (value != null) {
                ce().q0(strGd, value, zEd);
                return;
            }
            return;
        }
        if (event instanceof c.SaveSuccessful) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        if (event instanceof c.d) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                DeleteCustomizedEffectFragmentArgs deleteCustomizedEffectFragmentArgsFromBundle = DeleteCustomizedEffectFragmentArgs.fromBundle(arguments);
                j.g(deleteCustomizedEffectFragmentArgsFromBundle, "fromBundle(it)");
                NavController navControllerWd = Wd();
                if (navControllerWd != null) {
                    navControllerWd.navigate(i.action_create_edit_effect_to_delete_graph, deleteCustomizedEffectFragmentArgsFromBundle.b());
                    return;
                }
                return;
            }
            return;
        }
        if (event instanceof c.C0302c) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
                return;
            }
            return;
        }
        if (event instanceof c.b) {
            String strGd2 = Gd();
            DeviceContext deviceContext = this.deviceContext;
            if (strGd2 == null || deviceContext == null) {
                return;
            }
            ce().L0(deviceContext, strGd2);
            return;
        }
        if (event instanceof c.RandomColorClicked) {
            CustomEffectViewModelData value2 = je().o().getValue();
            if (value2 != null) {
                ce().P0(value2, ((c.RandomColorClicked) event).getNumColors());
                return;
            }
            return;
        }
        if (event instanceof c.g) {
            fe().X3(new e.ExitScreenState(false, 1, null));
        } else if (event instanceof c.ExitScreen) {
            if (((c.ExitScreen) event).getShouldConfirm()) {
                fe().X3(e.a.f18013a);
            } else {
                yd();
            }
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        fe().Va(this);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        fe().fc(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        je().p(this, this);
        if (this.hasInitializedRootView) {
            ce().D1(fe());
            return;
        }
        this.hasInitializedRootView = true;
        xe(Ad());
        ce().D1(fe());
        ce().a5(Gd(), Ed());
    }

    @Override // androidx.lifecycle.Observer
    /* JADX INFO: renamed from: pe, reason: merged with bridge method [inline-methods] */
    public void onChanged(String str) {
        r.a(f17980x, "onChanged: " + str);
        CustomEffectViewModelData value = je().o().getValue();
        if (value != null) {
            fe().X3(new e.DataState(value, false));
        }
    }

    @Override // lo.a
    /* JADX INFO: renamed from: ve, reason: merged with bridge method [inline-methods] */
    public void Va(LISTENER listener) {
        j.h(listener, "listener");
        this.observableDelegate.Va(listener);
    }

    public void xe(P p11) {
        j.h(p11, "<set-?>");
        this.presenter = p11;
    }
}
