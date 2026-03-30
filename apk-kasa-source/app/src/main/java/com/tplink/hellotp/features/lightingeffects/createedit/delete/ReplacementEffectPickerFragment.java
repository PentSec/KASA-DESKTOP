package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.NavArgsLazy;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.fragment.FragmentKt;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import com.tplink.hellotp.features.lightingeffects.overview.colorpainting.ColorPaintingEffectsSectionComponent;
import com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionComponent;
import com.tplink.hellotp.features.lightingeffects.overview.customized.b;
import com.tplink.hellotp.features.lightingeffects.overview.customized.c;
import com.tplink.hellotp.features.lightingeffects.overview.customized.d;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.PredefinedEffectsSectionComponent;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.b;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.c;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.d;
import com.tplink.hellotp.fragment.TPFragment;
import fg0.j;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.m;
import pf0.f;
import u7.i;

/* JADX INFO: compiled from: ReplacementEffectPickerFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0007*\u00018\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b<\u0010=J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J&\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001bH\u0016R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/ReplacementEffectPickerFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/b$a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b$a;", "Lpf0/j;", "Dd", "ud", "Cd", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onStart", "onStop", "v", "onClick", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/c;", NotificationCompat.CATEGORY_EVENT, "onEvent", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/c;", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/PredefinedEffectsSectionComponent;", "f", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/PredefinedEffectsSectionComponent;", "predefinedEffectsComponent", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/CustomizedEffectsSectionComponent;", "g", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/CustomizedEffectsSectionComponent;", "customizedEffectsComponent", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpainting/ColorPaintingEffectsSectionComponent;", "i", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpainting/ColorPaintingEffectsSectionComponent;", "colorPaintingEffectsComponent", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/ReplacementEffectPickerFragmentArgs;", "k", "Landroidx/navigation/NavArgsLazy;", "yd", "()Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/ReplacementEffectPickerFragmentArgs;", "args", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/DeleteEffectSharedViewModel;", "o", "Lpf0/f;", "Ad", "()Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/DeleteEffectSharedViewModel;", "viewModel", "", "p", "Ljava/lang/String;", "replacementEffectId", "com/tplink/hellotp/features/lightingeffects/createedit/delete/ReplacementEffectPickerFragment$backPressedCallback$1", "q", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/ReplacementEffectPickerFragment$backPressedCallback$1;", "backPressedCallback", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ReplacementEffectPickerFragment extends TPFragment implements View.OnClickListener, b.a, b.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private PredefinedEffectsSectionComponent predefinedEffectsComponent;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private CustomizedEffectsSectionComponent customizedEffectsComponent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ColorPaintingEffectsSectionComponent colorPaintingEffectsComponent;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final f viewModel;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String replacementEffectId;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final ReplacementEffectPickerFragment$backPressedCallback$1 backPressedCallback;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f18122r = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final NavArgsLazy args = new NavArgsLazy(m.b(ReplacementEffectPickerFragmentArgs.class), new yf0.a<Bundle>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.delete.ReplacementEffectPickerFragment$special$$inlined$navArgs$1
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

    /* JADX WARN: Type inference failed for: r0v5, types: [com.tplink.hellotp.features.lightingeffects.createedit.delete.ReplacementEffectPickerFragment$backPressedCallback$1] */
    public ReplacementEffectPickerFragment() {
        final int i11 = i.nav_graph_delete_custom_effect;
        final f fVarB = kotlin.b.b(new yf0.a<NavBackStackEntry>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.delete.ReplacementEffectPickerFragment$special$$inlined$navGraphViewModels$default$1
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
        final j jVar = null;
        yf0.a<ViewModelStore> aVar = new yf0.a<ViewModelStore>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.delete.ReplacementEffectPickerFragment$special$$inlined$navGraphViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                NavBackStackEntry backStackEntry = (NavBackStackEntry) fVarB.getValue();
                kotlin.jvm.internal.j.d(backStackEntry, "backStackEntry");
                ViewModelStore viewModelStore = backStackEntry.getViewModelStore();
                kotlin.jvm.internal.j.d(viewModelStore, "backStackEntry.viewModelStore");
                return viewModelStore;
            }
        };
        fg0.c cVarB = m.b(DeleteEffectSharedViewModel.class);
        final byte b11 = 0 == true ? 1 : 0;
        final byte b12 = 0 == true ? 1 : 0;
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, cVarB, aVar, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.delete.ReplacementEffectPickerFragment$special$$inlined$navGraphViewModels$default$3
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
                kotlin.jvm.internal.j.d(backStackEntry, "backStackEntry");
                ViewModelProvider.Factory defaultViewModelProviderFactory = backStackEntry.getDefaultViewModelProviderFactory();
                kotlin.jvm.internal.j.d(defaultViewModelProviderFactory, "backStackEntry.defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.backPressedCallback = new OnBackPressedCallback() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.delete.ReplacementEffectPickerFragment$backPressedCallback$1
            {
                super(true);
            }

            @Override // androidx.view.OnBackPressedCallback
            public void handleOnBackPressed() {
                this.f18123a.Dd();
            }
        };
    }

    private final DeleteEffectSharedViewModel Ad() {
        return (DeleteEffectSharedViewModel) this.viewModel.getValue();
    }

    private final void Cd() {
        String str = this.replacementEffectId;
        if (str != null) {
            DeleteEffectSharedViewModel.s(Ad(), str, false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dd() {
        Cd();
        ud();
    }

    private final void ud() {
        OnBackPressedDispatcher onBackPressedDispatcher;
        setEnabled(false);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ReplacementEffectPickerFragmentArgs yd() {
        return (ReplacementEffectPickerFragmentArgs) this.args.getValue();
    }

    public void _$_clearFindViewByIdCache() {
        this.f18122r.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f18122r;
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
    public void onClick(View v11) {
        kotlin.jvm.internal.j.h(v11, "v");
        if (v11.getId() == i.image_nav_icon) {
            Dd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        super.onCreate(bundle);
        this.replacementEffectId = yd().c();
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.addCallback(this, this.backPressedCallback);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_lighting_effects_all_picker, container, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.predefined.b.a
    public void onEvent(com.tplink.hellotp.features.lightingeffects.overview.predefined.c event) {
        kotlin.jvm.internal.j.h(event, "event");
        if (event instanceof c.EffectSelected) {
            this.replacementEffectId = ((c.EffectSelected) event).getViewModel().id;
            CustomizedEffectsSectionComponent customizedEffectsSectionComponent = this.customizedEffectsComponent;
            if (customizedEffectsSectionComponent == null) {
                kotlin.jvm.internal.j.y("customizedEffectsComponent");
                customizedEffectsSectionComponent = null;
            }
            customizedEffectsSectionComponent.getView().rf(d.a.f18253a);
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent = this.predefinedEffectsComponent;
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent2 = null;
        if (predefinedEffectsSectionComponent == null) {
            kotlin.jvm.internal.j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent = null;
        }
        predefinedEffectsSectionComponent.Va(this);
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent == null) {
            kotlin.jvm.internal.j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent = null;
        }
        customizedEffectsSectionComponent.Va(this);
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent2 = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent2 == null) {
            kotlin.jvm.internal.j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent2 = null;
        }
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent3 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent3 == null) {
            kotlin.jvm.internal.j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent3 = null;
        }
        customizedEffectsSectionComponent2.Va(predefinedEffectsSectionComponent3);
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent = this.colorPaintingEffectsComponent;
        if (colorPaintingEffectsSectionComponent == null) {
            kotlin.jvm.internal.j.y("colorPaintingEffectsComponent");
            colorPaintingEffectsSectionComponent = null;
        }
        colorPaintingEffectsSectionComponent.Va(this);
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent2 = this.colorPaintingEffectsComponent;
        if (colorPaintingEffectsSectionComponent2 == null) {
            kotlin.jvm.internal.j.y("colorPaintingEffectsComponent");
            colorPaintingEffectsSectionComponent2 = null;
        }
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent4 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent4 == null) {
            kotlin.jvm.internal.j.y("predefinedEffectsComponent");
        } else {
            predefinedEffectsSectionComponent2 = predefinedEffectsSectionComponent4;
        }
        colorPaintingEffectsSectionComponent2.Va(predefinedEffectsSectionComponent2);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent = this.predefinedEffectsComponent;
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent2 = null;
        if (predefinedEffectsSectionComponent == null) {
            kotlin.jvm.internal.j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent = null;
        }
        predefinedEffectsSectionComponent.fc(this);
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent == null) {
            kotlin.jvm.internal.j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent = null;
        }
        customizedEffectsSectionComponent.fc(this);
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent2 = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent2 == null) {
            kotlin.jvm.internal.j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent2 = null;
        }
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent3 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent3 == null) {
            kotlin.jvm.internal.j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent3 = null;
        }
        customizedEffectsSectionComponent2.fc(predefinedEffectsSectionComponent3);
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent = this.colorPaintingEffectsComponent;
        if (colorPaintingEffectsSectionComponent == null) {
            kotlin.jvm.internal.j.y("colorPaintingEffectsComponent");
            colorPaintingEffectsSectionComponent = null;
        }
        colorPaintingEffectsSectionComponent.fc(this);
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent2 = this.colorPaintingEffectsComponent;
        if (colorPaintingEffectsSectionComponent2 == null) {
            kotlin.jvm.internal.j.y("colorPaintingEffectsComponent");
            colorPaintingEffectsSectionComponent2 = null;
        }
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent4 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent4 == null) {
            kotlin.jvm.internal.j.y("predefinedEffectsComponent");
        } else {
            predefinedEffectsSectionComponent2 = predefinedEffectsSectionComponent4;
        }
        colorPaintingEffectsSectionComponent2.fc(predefinedEffectsSectionComponent2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        List listI;
        LinearLayout linearLayout;
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        ImageView imageView = (ImageView) _$_findCachedViewById(i.image_nav_icon);
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        List listD = q.d(yd().a());
        String str = this.replacementEffectId;
        if (str == null || (listI = q.d(str)) == null) {
            listI = r.i();
        }
        w8.d dVar = new w8.d(listD, listI);
        LinearLayout component_view_predefined_effects = (LinearLayout) _$_findCachedViewById(i.component_view_predefined_effects);
        kotlin.jvm.internal.j.g(component_view_predefined_effects, "component_view_predefined_effects");
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent = null;
        this.predefinedEffectsComponent = new PredefinedEffectsSectionComponent(component_view_predefined_effects, null, true, dVar);
        Lifecycle lifecycle = getLifecycle();
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent == null) {
            kotlin.jvm.internal.j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent = null;
        }
        lifecycle.addObserver(predefinedEffectsSectionComponent);
        w8.c cVar = new w8.c(listD, listI);
        LinearLayout component_view_customized_effects = (LinearLayout) _$_findCachedViewById(i.component_view_customized_effects);
        kotlin.jvm.internal.j.g(component_view_customized_effects, "component_view_customized_effects");
        this.customizedEffectsComponent = new CustomizedEffectsSectionComponent(component_view_customized_effects, null, true, cVar, null, 16, null);
        Lifecycle lifecycle2 = getLifecycle();
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent == null) {
            kotlin.jvm.internal.j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent = null;
        }
        lifecycle2.addObserver(customizedEffectsSectionComponent);
        w8.b bVar = new w8.b(listD, listI);
        int i11 = i.component_view_color_painting_effects;
        LinearLayout component_view_color_painting_effects = (LinearLayout) _$_findCachedViewById(i11);
        kotlin.jvm.internal.j.g(component_view_color_painting_effects, "component_view_color_painting_effects");
        this.colorPaintingEffectsComponent = new ColorPaintingEffectsSectionComponent(component_view_color_painting_effects, null, true, bVar);
        Lifecycle lifecycle3 = getLifecycle();
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent2 = this.colorPaintingEffectsComponent;
        if (colorPaintingEffectsSectionComponent2 == null) {
            kotlin.jvm.internal.j.y("colorPaintingEffectsComponent");
        } else {
            colorPaintingEffectsSectionComponent = colorPaintingEffectsSectionComponent2;
        }
        lifecycle3.addObserver(colorPaintingEffectsSectionComponent);
        if (!yd().b() || (linearLayout = (LinearLayout) _$_findCachedViewById(i11)) == null) {
            return;
        }
        linearLayout.setVisibility(8);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.customized.b.a
    public void onEvent(com.tplink.hellotp.features.lightingeffects.overview.customized.c event) {
        kotlin.jvm.internal.j.h(event, "event");
        if (event instanceof c.EffectSelected) {
            c.EffectSelected effectSelected = (c.EffectSelected) event;
            this.replacementEffectId = effectSelected.getViewModel().id;
            PredefinedEffectsSectionComponent predefinedEffectsSectionComponent = null;
            if (com.tplink.hellotp.domain.lightingeffects.c.j(effectSelected.getViewModel().getLightingEffect())) {
                CustomizedEffectsSectionComponent customizedEffectsSectionComponent = this.customizedEffectsComponent;
                if (customizedEffectsSectionComponent == null) {
                    kotlin.jvm.internal.j.y("customizedEffectsComponent");
                    customizedEffectsSectionComponent = null;
                }
                customizedEffectsSectionComponent.getView().rf(d.a.f18253a);
            } else {
                ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent = this.colorPaintingEffectsComponent;
                if (colorPaintingEffectsSectionComponent == null) {
                    kotlin.jvm.internal.j.y("colorPaintingEffectsComponent");
                    colorPaintingEffectsSectionComponent = null;
                }
                colorPaintingEffectsSectionComponent.getView().rf(d.a.f18253a);
            }
            PredefinedEffectsSectionComponent predefinedEffectsSectionComponent2 = this.predefinedEffectsComponent;
            if (predefinedEffectsSectionComponent2 == null) {
                kotlin.jvm.internal.j.y("predefinedEffectsComponent");
            } else {
                predefinedEffectsSectionComponent = predefinedEffectsSectionComponent2;
            }
            predefinedEffectsSectionComponent.getView().eb(d.a.f18295a);
        }
    }
}
