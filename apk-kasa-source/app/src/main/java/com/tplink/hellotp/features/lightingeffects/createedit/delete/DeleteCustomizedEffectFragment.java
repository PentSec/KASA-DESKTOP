package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.NavArgsLazy;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.fragment.FragmentKt;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectFragmentDirections;
import com.tplink.hellotp.features.lightingeffects.createedit.delete.a;
import com.tplink.hellotp.features.lightingeffects.createedit.delete.c;
import com.tplink.hellotp.features.lightingeffects.overview.common.LightingEffectSectionViewHolder;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m;
import ln.ContentLoadingProgressDialogBundleBuilder;
import pf0.f;
import u7.h;
import u7.i;
import u7.p;
import u7.q;
import xk.b;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: DeleteCustomizedEffectFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 _2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u00042\b\u0012\u0004\u0012\u00020\u00060\u0005:\u0001`B\u0007¢\u0006\u0004\b]\u0010^J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0012\u0010\u0019\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u001a\u001a\u00020\tH\u0002J\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002J\u0010\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020 H\u0002J\b\u0010#\u001a\u00020\tH\u0002J\u0010\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u001bH\u0002J\u0010\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020&H\u0002J\u0012\u0010*\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010+\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010,\u001a\u00020\t2\u0006\u0010'\u001a\u00020&H\u0002J\u0014\u00100\u001a\u00020\t2\n\u0010/\u001a\u00060-j\u0002`.H\u0002R\u0016\u00103\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001d\u0010<\u001a\u0004\u0018\u0001078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010CR\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010IR\u0016\u0010N\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010IR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u001b\u0010X\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001b\u0010'\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u00109\u001a\u0004\b[\u0010\\¨\u0006a"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/DeleteCustomizedEffectFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/a;", "Landroid/view/View$OnClickListener;", "Landroidx/lifecycle/Observer;", "", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onClick", "Cd", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/c;", "viewState", "O8", "replacementEffectId", "Sd", "Ld", "", "isUsedByBulb", "Od", "show", "L6", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/d;", "deletedEffect", "ce", "Dd", "loading", "fe", "Lyh/a;", "viewModel", "je", AppMeasurementSdk.ConditionalUserProperty.NAME, "me", "Wd", "le", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "de", "i", "Z", "hasInitializedRootView", "k", "Landroid/view/View;", "rootView", "Landroidx/navigation/NavController;", "o", "Lpf0/f;", "getNavController", "()Landroidx/navigation/NavController;", "navController", "Lxk/a;", "p", "Lxk/a;", "viewDelegate", "Lcom/tplink/hellotp/features/lightingeffects/overview/common/LightingEffectSectionViewHolder;", "q", "Lcom/tplink/hellotp/features/lightingeffects/overview/common/LightingEffectSectionViewHolder;", "originalEffectViewHolder", "r", "replacementEffectViewHolder", "Landroid/widget/TextView;", "s", "Landroid/widget/TextView;", "titleTextView", "v", "subTextView", "w", "subTextView2", "Lcom/tplink/hellotp/features/onboarding/template/ButtonWithProgress;", "x", "Lcom/tplink/hellotp/features/onboarding/template/ButtonWithProgress;", "primaryButtonView", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/DeleteCustomizedEffectFragmentArgs;", "y", "Landroidx/navigation/NavArgsLazy;", "Ed", "()Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/DeleteCustomizedEffectFragmentArgs;", "args", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/DeleteEffectSharedViewModel;", "z", "Gd", "()Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/DeleteEffectSharedViewModel;", "<init>", "()V", "B", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeleteCustomizedEffectFragment extends AbstractMvpFragment<b, a> implements b, View.OnClickListener, Observer<String> {
    private static final String H;
    private static final String I;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean hasInitializedRootView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private View rootView;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private xk.a viewDelegate;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private LightingEffectSectionViewHolder originalEffectViewHolder;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private LightingEffectSectionViewHolder replacementEffectViewHolder;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private TextView titleTextView;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private TextView subTextView;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private TextView subTextView2;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private ButtonWithProgress primaryButtonView;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final f viewModel;
    public Map<Integer, View> A = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final f navController = kotlin.b.b(new yf0.a<NavController>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectFragment$navController$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final NavController invoke() {
            return FragmentKt.findNavController(this.this$0);
        }
    });

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final NavArgsLazy args = new NavArgsLazy(m.b(DeleteCustomizedEffectFragmentArgs.class), new yf0.a<Bundle>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectFragment$special$$inlined$navArgs$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Bundle invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    static {
        String simpleName = DeleteCustomizedEffectFragment.class.getSimpleName();
        j.g(simpleName, "DeleteCustomizedEffectFr…nt::class.java.simpleName");
        H = simpleName;
        I = simpleName + "TAG_LOADING_DIALOG";
    }

    public DeleteCustomizedEffectFragment() {
        final int i11 = i.nav_graph_delete_custom_effect;
        final f fVarB = kotlin.b.b(new yf0.a<NavBackStackEntry>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectFragment$special$$inlined$navGraphViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final NavBackStackEntry invoke() {
                return FragmentKt.findNavController(this).getBackStackEntry(i11);
            }
        });
        final fg0.j jVar = null;
        yf0.a<ViewModelStore> aVar = new yf0.a<ViewModelStore>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectFragment$special$$inlined$navGraphViewModels$default$2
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
        };
        fg0.c cVarB = m.b(DeleteEffectSharedViewModel.class);
        final byte b11 = 0 == true ? 1 : 0;
        final byte b12 = 0 == true ? 1 : 0;
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, cVarB, aVar, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteCustomizedEffectFragment$special$$inlined$navGraphViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory factory;
                yf0.a aVar2 = b11;
                if (aVar2 != null && (factory = (ViewModelProvider.Factory) aVar2.invoke()) != null) {
                    return factory;
                }
                NavBackStackEntry backStackEntry = (NavBackStackEntry) fVarB.getValue();
                j.d(backStackEntry, "backStackEntry");
                ViewModelProvider.Factory defaultViewModelProviderFactory = backStackEntry.getDefaultViewModelProviderFactory();
                j.d(defaultViewModelProviderFactory, "backStackEntry.defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    private final void Dd() {
        FragmentKt.findNavController(this).popBackStack(FragmentKt.findNavController(this).getGraph().getStartDestination(), true);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final DeleteCustomizedEffectFragmentArgs Ed() {
        return (DeleteCustomizedEffectFragmentArgs) this.args.getValue();
    }

    private final DeleteEffectSharedViewModel Gd() {
        return (DeleteEffectSharedViewModel) this.viewModel.getValue();
    }

    private final void L6(boolean z11) {
        if (z11) {
            ln.b.d((AppCompatActivity) getActivity(), I, true);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), I);
        }
    }

    private final void Ld() {
        String value = Gd().o().getValue();
        if (value != null) {
            a aVar = (a) this.f22611g;
            String strA = Ed().a();
            j.g(strA, "args.effectId");
            aVar.c0(strA, value);
        }
    }

    private final void Od(boolean z11) {
        DeleteCustomizedEffectFragmentDirections.ActionDeleteCustomEffectToReplaceEffect actionDeleteCustomEffectToReplaceEffectA = DeleteCustomizedEffectFragmentDirections.a(Ed().a());
        j.g(actionDeleteCustomEffectToReplaceEffectA, "actionDeleteCustomEffect…laceEffect(args.effectId)");
        actionDeleteCustomEffectToReplaceEffectA.d(z11);
        LightingEffectSectionViewHolder lightingEffectSectionViewHolder = this.replacementEffectViewHolder;
        if (lightingEffectSectionViewHolder == null) {
            j.y("replacementEffectViewHolder");
            lightingEffectSectionViewHolder = null;
        }
        LightingEffectItemViewModel viewModel = lightingEffectSectionViewHolder.getViewModel();
        actionDeleteCustomEffectToReplaceEffectA.e(viewModel != null ? viewModel.id : null);
        NavController navController = getNavController();
        if (navController != null) {
            navController.navigate(actionDeleteCustomEffectToReplaceEffectA);
        }
    }

    private final void Wd(String str) {
        TextView textView = this.subTextView;
        TextView textView2 = null;
        if (textView == null) {
            j.y("subTextView");
            textView = null;
        }
        textView.setText(getString(p.customized_effects_remove_effect_text, str));
        TextView textView3 = this.subTextView2;
        if (textView3 == null) {
            j.y("subTextView2");
        } else {
            textView2 = textView3;
        }
        textView2.setText(getString(p.customized_effects_remove_effect_text2, str));
    }

    private final void ce(DeleteEffectResult deleteEffectResult) {
        if (deleteEffectResult.c().isEmpty()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setResult(0);
            }
        } else {
            Intent intentC = com.tplink.hellotp.features.lightingeffects.createedit.a.INSTANCE.c(deleteEffectResult);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.setResult(-1, intentC);
            }
        }
        Dd();
    }

    private final void de(Exception exc) {
        View view = this.rootView;
        if (view != null) {
            Snackbar.make(view, p.text_something_went_wrong, -1).show();
        }
    }

    private final void fe(boolean z11) {
        ButtonWithProgress buttonWithProgress = this.primaryButtonView;
        if (buttonWithProgress == null) {
            j.y("primaryButtonView");
            buttonWithProgress = null;
        }
        buttonWithProgress.c(z11);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (z11) {
                ln.b.c((AppCompatActivity) activity, ln.b.f82009a, new ContentLoadingProgressDialogBundleBuilder(null, Integer.valueOf(q.AppTheme2), Boolean.TRUE, 1, null).a());
            } else {
                ln.b.g((AppCompatActivity) activity, ln.b.f82009a);
            }
        }
    }

    private final NavController getNavController() {
        return (NavController) this.navController.getValue();
    }

    private final void je(LightingEffectItemViewModel lightingEffectItemViewModel) {
        LightingEffectSectionViewHolder lightingEffectSectionViewHolder = this.originalEffectViewHolder;
        if (lightingEffectSectionViewHolder == null) {
            j.y("originalEffectViewHolder");
            lightingEffectSectionViewHolder = null;
        }
        lightingEffectSectionViewHolder.g(lightingEffectItemViewModel);
        ImageView imageView = (ImageView) _$_findCachedViewById(i.image_icon);
        if (imageView == null) {
            return;
        }
        imageView.setAlpha(0.5f);
    }

    private final void le(LightingEffectItemViewModel lightingEffectItemViewModel) {
        Gd().r(lightingEffectItemViewModel.id, true);
        LightingEffectSectionViewHolder lightingEffectSectionViewHolder = this.replacementEffectViewHolder;
        LightingEffectSectionViewHolder lightingEffectSectionViewHolder2 = null;
        if (lightingEffectSectionViewHolder == null) {
            j.y("replacementEffectViewHolder");
            lightingEffectSectionViewHolder = null;
        }
        lightingEffectSectionViewHolder.g(lightingEffectItemViewModel);
        LightingEffectSectionViewHolder lightingEffectSectionViewHolder3 = this.replacementEffectViewHolder;
        if (lightingEffectSectionViewHolder3 == null) {
            j.y("replacementEffectViewHolder");
        } else {
            lightingEffectSectionViewHolder2 = lightingEffectSectionViewHolder3;
        }
        lightingEffectSectionViewHolder2.itemView.setActivated(true);
    }

    private final void me(String str) {
        TextView textView = this.titleTextView;
        if (textView == null) {
            j.y("titleTextView");
            textView = null;
        }
        textView.setText(getString(p.customized_effects_remove_effect_title, str));
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public a i1() {
        com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository = (com.tplink.hellotp.data.lightingeffects.b) this.f21517a.h().get(com.tplink.hellotp.data.lightingeffects.b.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b syncDeviceEffectsInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a lightingEffectUsageInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a.class);
        zd0.a aVarT = zd0.a.t(this.f21517a);
        j.g(aVarT, "getAppConfig(app)");
        j.g(lightingEffectsRepository, "lightingEffectsRepository");
        j.g(syncDeviceEffectsInteractor, "syncDeviceEffectsInteractor");
        j.g(lightingEffectUsageInteractor, "lightingEffectUsageInteractor");
        return new DeleteCustomizedEffectPresenter(aVarT, lightingEffectsRepository, syncDeviceEffectsInteractor, lightingEffectUsageInteractor);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.delete.b
    public void O8(c viewState) {
        j.h(viewState, "viewState");
        if (viewState instanceof c.DataState) {
            c.DataState dataState = (c.DataState) viewState;
            je(dataState.getOriginalViewModel());
            me(dataState.getOriginalViewModel().name);
            Wd(dataState.getOriginalViewModel().name);
            le(dataState.getReplacementViewModel());
            return;
        }
        if (viewState instanceof c.LoadingState) {
            fe(((c.LoadingState) viewState).getLoading());
            return;
        }
        if (viewState instanceof c.ErrorState) {
            de(((c.ErrorState) viewState).getException());
            return;
        }
        if (viewState instanceof c.DeleteSuccessful) {
            ce(((c.DeleteSuccessful) viewState).getDeleteEffectResult());
        } else if (viewState instanceof c.FindIfEffectUsedByNoColorPaintingDeviceResult) {
            Od(((c.FindIfEffectUsedByNoColorPaintingDeviceResult) viewState).getIsUsed());
        } else if (viewState instanceof c.ShowProgressState) {
            L6(((c.ShowProgressState) viewState).getProgressing());
        }
    }

    @Override // androidx.lifecycle.Observer
    /* JADX INFO: renamed from: Sd, reason: merged with bridge method [inline-methods] */
    public void onChanged(String str) {
        String strA = Ed().a();
        j.g(strA, "args.effectId");
        ((a) this.f22611g).e3(strA, str);
    }

    public void _$_clearFindViewByIdCache() {
        this.A.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.A;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        j.h(view, "view");
        int id2 = view.getId();
        if (id2 == i.button_primary) {
            Ld();
            return;
        }
        if (id2 == i.image_nav_back) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        if (id2 == i.view_replacement_effect) {
            a aVar = (a) this.f22611g;
            String strA = Ed().a();
            j.g(strA, "args.effectId");
            aVar.R0(strA);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        DeleteEffectSharedViewModel deleteEffectSharedViewModelGd = Gd();
        String strA = Ed().a();
        j.g(strA, "args.effectId");
        deleteEffectSharedViewModelGd.q(strA);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        if (this.rootView == null) {
            this.rootView = inflater.inflate(u7.j.fragment_custom_effect_delete, container, false);
        }
        return this.rootView;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        Gd().p(this, this);
        if (this.hasInitializedRootView) {
            return;
        }
        this.hasInitializedRootView = true;
        this.viewDelegate = new xk.a(view);
        xk.b bVarE = new b.C0802b().f0(getString(p.customized_effects_remove_effect_title, "")).c0(getString(p.customized_effects_remove_effect_text, "")).V(getString(p.customized_effects_remove_effect)).T(this).S(h.ic_close_cross).R(this).E();
        xk.a aVar = this.viewDelegate;
        if (aVar == null) {
            j.y("viewDelegate");
            aVar = null;
        }
        aVar.d(bVarE);
        ButtonWithProgress container_button_primary = (ButtonWithProgress) _$_findCachedViewById(i.container_button_primary);
        j.g(container_button_primary, "container_button_primary");
        this.primaryButtonView = container_button_primary;
        TextViewPlus text_title = (TextViewPlus) _$_findCachedViewById(i.text_title);
        j.g(text_title, "text_title");
        this.titleTextView = text_title;
        TextViewPlus text_subtitle = (TextViewPlus) _$_findCachedViewById(i.text_subtitle);
        j.g(text_subtitle, "text_subtitle");
        this.subTextView = text_subtitle;
        TextViewPlus text_subtitle_2 = (TextViewPlus) _$_findCachedViewById(i.text_subtitle_2);
        j.g(text_subtitle_2, "text_subtitle_2");
        this.subTextView2 = text_subtitle_2;
        LightingEffectSectionViewHolder lightingEffectSectionViewHolder = new LightingEffectSectionViewHolder(_$_findCachedViewById(i.view_original_effect), new wn.c());
        this.originalEffectViewHolder = lightingEffectSectionViewHolder;
        lightingEffectSectionViewHolder.itemView.setEnabled(false);
        LightingEffectSectionViewHolder lightingEffectSectionViewHolder2 = new LightingEffectSectionViewHolder(view.findViewById(i.view_replacement_effect), new wn.c());
        this.replacementEffectViewHolder = lightingEffectSectionViewHolder2;
        lightingEffectSectionViewHolder2.itemView.setOnClickListener(this);
        String strA = Ed().a();
        j.g(strA, "args.effectId");
        P presenter = this.f22611g;
        j.g(presenter, "presenter");
        a.C0305a.a((a) presenter, strA, null, 2, null);
    }
}
