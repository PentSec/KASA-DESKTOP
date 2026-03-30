package com.tplink.hellotp.features.lightingeffects.createedit.setname;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.NavArgsLazy;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.fragment.FragmentKt;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.lightingeffects.createedit.CreateEditSharedViewModel;
import com.tplink.hellotp.features.lightingeffects.createedit.setname.a;
import com.tplink.hellotp.features.lightingeffects.createedit.setname.d;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.nameedittext.SetNameEditTextPlus;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.r;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m;
import ln.ContentLoadingProgressDialogBundleBuilder;
import u7.i;
import u7.p;
import u7.q;

/* JADX INFO: compiled from: SetEffectNameFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000µ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\b*\u0001S\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0002:\u0001YB\u0007¢\u0006\u0004\bW\u0010XJ\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J&\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J(\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017H\u0016J(\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0017H\u0016J\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u001eH\u0016J$\u0010&\u001a\u00020%2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010#H\u0016J\u0010\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0016J\b\u0010*\u001a\u00020\tH\u0002J\u0010\u0010-\u001a\u00020\t2\u0006\u0010,\u001a\u00020+H\u0002J\b\u0010.\u001a\u00020\tH\u0002J\u0010\u0010/\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0010H\u0002J\b\u00100\u001a\u00020\tH\u0002J\b\u00101\u001a\u00020\tH\u0002J\u0010\u00104\u001a\u00020\t2\u0006\u00103\u001a\u000202H\u0002J\u0012\u00107\u001a\u00020\t2\b\u00106\u001a\u0004\u0018\u000105H\u0002J\u0010\u00109\u001a\u00020\t2\u0006\u00108\u001a\u00020%H\u0002J\u0010\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u00020+H\u0002J\b\u0010<\u001a\u00020\tH\u0002R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u001b\u0010N\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006Z"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/setname/SetEffectNameFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/setname/c;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/setname/b;", "Landroid/view/View$OnClickListener;", "Landroid/text/TextWatcher;", "Landroid/widget/TextView$OnEditorActionListener;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Ld", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onClick", "", "s", "", "start", "before", "count", "onTextChanged", "after", "beforeTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Landroid/widget/TextView;", "v", "actionId", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "", "onEditorAction", "Lcom/tplink/hellotp/features/lightingeffects/createedit/setname/d;", "viewState", "Xc", "Gd", "", "desiredName", "ve", "ne", "re", "ce", "me", "Lcom/tplink/hellotp/features/lightingeffects/createedit/setname/a;", "error", "je", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "viewModelData", "le", "show", "fe", AppMeasurementSdk.ConditionalUserProperty.NAME, "de", "Od", "Landroid/widget/ImageView;", "i", "Landroid/widget/ImageView;", "navBackButton", "Lcom/google/android/material/textfield/TextInputLayout;", "k", "Lcom/google/android/material/textfield/TextInputLayout;", "nameTextInputLayoutView", "Landroid/widget/EditText;", "o", "Landroid/widget/EditText;", "nameEditTextView", "Lcom/tplink/hellotp/features/lightingeffects/createedit/setname/SetEffectNameFragmentArgs;", "p", "Landroidx/navigation/NavArgsLazy;", "Wd", "()Lcom/tplink/hellotp/features/lightingeffects/createedit/setname/SetEffectNameFragmentArgs;", "args", "Lcom/tplink/hellotp/features/lightingeffects/createedit/CreateEditSharedViewModel;", "q", "Lcom/tplink/hellotp/features/lightingeffects/createedit/CreateEditSharedViewModel;", "viewModel", "com/tplink/hellotp/features/lightingeffects/createedit/setname/SetEffectNameFragment$backPressedCallback$1", "r", "Lcom/tplink/hellotp/features/lightingeffects/createedit/setname/SetEffectNameFragment$backPressedCallback$1;", "backPressedCallback", "<init>", "()V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SetEffectNameFragment extends AbstractMvpFragment<c, b> implements View.OnClickListener, TextWatcher, TextView.OnEditorActionListener, c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f18137w;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ImageView navBackButton;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TextInputLayout nameTextInputLayoutView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private EditText nameEditTextView;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private CreateEditSharedViewModel viewModel;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f18144s = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final NavArgsLazy args = new NavArgsLazy(m.b(SetEffectNameFragmentArgs.class), new yf0.a<Bundle>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNameFragment$special$$inlined$navArgs$1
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

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final SetEffectNameFragment$backPressedCallback$1 backPressedCallback = new OnBackPressedCallback() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNameFragment$backPressedCallback$1
        {
            super(true);
        }

        @Override // androidx.view.OnBackPressedCallback
        public void handleOnBackPressed() {
            this.f18145a.ce();
        }
    };

    static {
        String simpleName = SetEffectNameFragment.class.getSimpleName();
        j.g(simpleName, "SetEffectNameFragment::class.java.simpleName");
        f18137w = simpleName;
    }

    private final void Gd() {
        OnBackPressedDispatcher onBackPressedDispatcher;
        setEnabled(false);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.onBackPressed();
    }

    private final void Od() {
        EditText editText = this.nameEditTextView;
        if (editText == null) {
            j.y("nameEditTextView");
            editText = null;
        }
        a0.i(editText);
        View view = getView();
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.setname.f
                @Override // java.lang.Runnable
                public final void run() {
                    SetEffectNameFragment.Sd(this.f18160a);
                }
            }, 300L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(SetEffectNameFragment this$0) {
        j.h(this$0, "this$0");
        this$0.Gd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final SetEffectNameFragmentArgs Wd() {
        return (SetEffectNameFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ce() {
        r.a(f18137w, "onBackPressed");
        me();
    }

    private final void de(String str) {
        CreateEditSharedViewModel createEditSharedViewModel = this.viewModel;
        if (createEditSharedViewModel == null) {
            j.y("viewModel");
            createEditSharedViewModel = null;
        }
        createEditSharedViewModel.t(str);
        Od();
    }

    private final void fe(boolean z11) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (z11) {
                ln.b.c((AppCompatActivity) activity, ln.b.f82009a, new ContentLoadingProgressDialogBundleBuilder(null, Integer.valueOf(q.AppTheme2), Boolean.TRUE, 1, null).a());
            } else {
                ln.b.g((AppCompatActivity) activity, ln.b.f82009a);
            }
        }
    }

    private final void je(a aVar) {
        TextInputLayout textInputLayout = null;
        if (j.c(aVar, a.b.f18154a)) {
            TextInputLayout textInputLayout2 = this.nameTextInputLayoutView;
            if (textInputLayout2 == null) {
                j.y("nameTextInputLayoutView");
                textInputLayout2 = null;
            }
            textInputLayout2.setError(getString(p.lighting_effects_name_empty_error_message));
        } else if (j.c(aVar, a.C0307a.f18153a)) {
            TextInputLayout textInputLayout3 = this.nameTextInputLayoutView;
            if (textInputLayout3 == null) {
                j.y("nameTextInputLayoutView");
                textInputLayout3 = null;
            }
            textInputLayout3.setError(getString(p.lighting_effects_error_name_already_exists));
        } else {
            TextInputLayout textInputLayout4 = this.nameTextInputLayoutView;
            if (textInputLayout4 == null) {
                j.y("nameTextInputLayoutView");
                textInputLayout4 = null;
            }
            textInputLayout4.setErrorEnabled(false);
        }
        TextInputLayout textInputLayout5 = this.nameTextInputLayoutView;
        if (textInputLayout5 == null) {
            j.y("nameTextInputLayoutView");
            textInputLayout5 = null;
        }
        TextInputLayout textInputLayout6 = this.nameTextInputLayoutView;
        if (textInputLayout6 == null) {
            j.y("nameTextInputLayoutView");
        } else {
            textInputLayout = textInputLayout6;
        }
        textInputLayout5.setHintTextAppearance(textInputLayout.isErrorEnabled() ? q.TextInputLayout_ErrorAppearance : q.TextInputLayout_HintAppearance);
    }

    private final void le(CustomEffectViewModelData customEffectViewModelData) {
        if (customEffectViewModelData != null) {
            EditText editText = this.nameEditTextView;
            if (editText == null) {
                j.y("nameEditTextView");
                editText = null;
            }
            editText.setText(customEffectViewModelData.getName());
        }
    }

    private final void me() {
        b bVar;
        TextInputLayout textInputLayout = this.nameTextInputLayoutView;
        pf0.j jVar = null;
        if (textInputLayout == null) {
            j.y("nameTextInputLayoutView");
            textInputLayout = null;
        }
        if (textInputLayout.isErrorEnabled()) {
            return;
        }
        String strA = Wd().a();
        boolean zB = Wd().b();
        EditText editText = this.nameEditTextView;
        if (editText == null) {
            j.y("nameEditTextView");
            editText = null;
        }
        String string = editText.getText().toString();
        CreateEditSharedViewModel createEditSharedViewModel = this.viewModel;
        if (createEditSharedViewModel == null) {
            j.y("viewModel");
            createEditSharedViewModel = null;
        }
        CustomEffectViewModelData value = createEditSharedViewModel.o().getValue();
        CustomEffectViewModelData customEffectViewModelDataF = value != null ? com.tplink.hellotp.domain.lightingeffects.createedit.b.f(value, string) : null;
        if (strA != null && customEffectViewModelDataF != null && (bVar = (b) this.f22611g) != null) {
            bVar.M5(strA, customEffectViewModelDataF, zB);
            jVar = pf0.j.f86523a;
        }
        if (jVar == null) {
            Od();
        }
    }

    private final void ne() {
        EditText editText = this.nameEditTextView;
        if (editText == null) {
            j.y("nameEditTextView");
            editText = null;
        }
        editText.postDelayed(new Runnable() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.setname.e
            @Override // java.lang.Runnable
            public final void run() {
                SetEffectNameFragment.pe(this.f18159a);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(SetEffectNameFragment this$0) {
        j.h(this$0, "this$0");
        EditText editText = this$0.nameEditTextView;
        if (editText == null) {
            j.y("nameEditTextView");
            editText = null;
        }
        this$0.re(editText);
    }

    private final void re(View view) {
        if (view.requestFocus()) {
            Context context = getContext();
            Object systemService = context != null ? context.getSystemService("input_method") : null;
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(view, 1);
            }
        }
    }

    private final void ve(String str) {
        CreateEditSharedViewModel createEditSharedViewModel = this.viewModel;
        if (createEditSharedViewModel == null) {
            j.y("viewModel");
            createEditSharedViewModel = null;
        }
        CustomEffectViewModelData value = createEditSharedViewModel.o().getValue();
        ((b) this.f22611g).E5(value != null ? value.getName() : null, str);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public b i1() {
        com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository = (com.tplink.hellotp.data.lightingeffects.b) this.f21517a.h().get(com.tplink.hellotp.data.lightingeffects.b.class);
        com.tplink.hellotp.domain.lightingeffects.createedit.c sanitizeEffectNameInteractor = (com.tplink.hellotp.domain.lightingeffects.createedit.c) this.f21517a.h().get(com.tplink.hellotp.domain.lightingeffects.createedit.c.class);
        j.g(lightingEffectsRepository, "lightingEffectsRepository");
        j.g(sanitizeEffectNameInteractor, "sanitizeEffectNameInteractor");
        return new SetEffectNamePresenter(lightingEffectsRepository, sanitizeEffectNameInteractor);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.setname.c
    public void Xc(d viewState) {
        j.h(viewState, "viewState");
        if (viewState instanceof d.LoadingState) {
            fe(((d.LoadingState) viewState).getLoading());
        } else if (viewState instanceof d.ChangeNameSuccessful) {
            de(((d.ChangeNameSuccessful) viewState).getName());
        } else if (viewState instanceof d.NameErrorState) {
            je(((d.NameErrorState) viewState).getError());
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f18144s.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f18144s;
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

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        j.h(s11, "s");
        ve(s11.toString());
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int i11, int i12, int i13) {
        j.h(s11, "s");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FragmentActivity activity;
        j.h(view, "view");
        if (view.getId() != i.image_nav_back || (activity = getActivity()) == null) {
            return;
        }
        activity.onBackPressed();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        super.onCreate(bundle);
        final int iC = Wd().c();
        final pf0.f fVarB = kotlin.b.b(new yf0.a<NavBackStackEntry>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNameFragment$onCreate$$inlined$navGraphViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final NavBackStackEntry invoke() {
                return FragmentKt.findNavController(this).getBackStackEntry(iC);
            }
        });
        final fg0.j jVar = null;
        yf0.a<ViewModelStore> aVar = new yf0.a<ViewModelStore>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNameFragment$onCreate$$inlined$navGraphViewModels$default$2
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
        fg0.c cVarB = m.b(CreateEditSharedViewModel.class);
        final byte b11 = 0 == true ? 1 : 0;
        final byte b12 = 0 == true ? 1 : 0;
        this.viewModel = (CreateEditSharedViewModel) FragmentViewModelLazyKt.createViewModelLazy(this, cVarB, aVar, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.setname.SetEffectNameFragment$onCreate$$inlined$navGraphViewModels$default$3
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
        }).getValue();
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.addCallback(this, this.backPressedCallback);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_set_effect_name, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId != 6) {
            return false;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return true;
        }
        activity.onBackPressed();
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int i11, int i12, int i13) {
        j.h(s11, "s");
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        ImageView image_nav_back = (ImageView) _$_findCachedViewById(i.image_nav_back);
        j.g(image_nav_back, "image_nav_back");
        this.navBackButton = image_nav_back;
        CreateEditSharedViewModel createEditSharedViewModel = null;
        if (image_nav_back == null) {
            j.y("navBackButton");
            image_nav_back = null;
        }
        image_nav_back.setOnClickListener(this);
        SetNameEditTextPlus text_device_name = (SetNameEditTextPlus) _$_findCachedViewById(i.text_device_name);
        j.g(text_device_name, "text_device_name");
        this.nameEditTextView = text_device_name;
        if (text_device_name == null) {
            j.y("nameEditTextView");
            text_device_name = null;
        }
        text_device_name.addTextChangedListener(this);
        EditText editText = this.nameEditTextView;
        if (editText == null) {
            j.y("nameEditTextView");
            editText = null;
        }
        editText.setOnEditorActionListener(this);
        TextInputLayout text_input_layout_name = (TextInputLayout) _$_findCachedViewById(i.text_input_layout_name);
        j.g(text_input_layout_name, "text_input_layout_name");
        this.nameTextInputLayoutView = text_input_layout_name;
        ne();
        CreateEditSharedViewModel createEditSharedViewModel2 = this.viewModel;
        if (createEditSharedViewModel2 == null) {
            j.y("viewModel");
        } else {
            createEditSharedViewModel = createEditSharedViewModel2;
        }
        le(createEditSharedViewModel.o().getValue());
    }
}
