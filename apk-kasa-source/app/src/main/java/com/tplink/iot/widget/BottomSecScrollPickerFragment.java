package com.tplink.iot.widget;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.iot.databinding.FragmentSecBottomScrollPickerBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;

/* JADX INFO: compiled from: BottomSecScrollPickerFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 -2\u00020\u0001:\u0003\u0018\u001b\u001fB\u0007¢\u0006\u0004\b+\u0010,J$\u0010\u0006\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0013\u001a\u00020\tH\u0016J\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006."}, d2 = {"Lcom/tplink/iot/widget/BottomSecScrollPickerFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "", "value", "defaultIdx", "Vc", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onDestroyView", "Landroidx/fragment/app/FragmentManager;", "fm", "cd", "Lcom/tplink/iot/widget/BottomSecScrollPickerFragment$c;", "a", "Lcom/tplink/iot/widget/BottomSecScrollPickerFragment$c;", "mAdapter", "b", "Ljava/lang/Integer;", "mInitValue", "Lcom/tplink/iot/databinding/FragmentSecBottomScrollPickerBinding;", "c", "Lcom/tplink/iot/databinding/FragmentSecBottomScrollPickerBinding;", "_binding", "Uc", "()Ljava/util/List;", "mValueList", "Tc", "()I", "mDefaultValueIdx", "Rc", "()Lcom/tplink/iot/databinding/FragmentSecBottomScrollPickerBinding;", "mBinding", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BottomSecScrollPickerFragment extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private c mAdapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Integer mInitValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FragmentSecBottomScrollPickerBinding _binding;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f62454d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.widget.BottomSecScrollPickerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BottomSecScrollPickerFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/widget/BottomSecScrollPickerFragment$a;", "", "Lcom/tplink/iot/widget/BottomSecScrollPickerFragment$c;", "adapter", "", "initValue", "Lcom/tplink/iot/widget/BottomSecScrollPickerFragment;", "a", "(Lcom/tplink/iot/widget/BottomSecScrollPickerFragment$c;Ljava/lang/Integer;)Lcom/tplink/iot/widget/BottomSecScrollPickerFragment;", "", "ARG_INIT_VALUE", "Ljava/lang/String;", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final BottomSecScrollPickerFragment a(c adapter, Integer initValue) {
            Bundle bundle;
            kotlin.jvm.internal.j.h(adapter, "adapter");
            if (initValue != null) {
                int iIntValue = initValue.intValue();
                bundle = new Bundle();
                bundle.putInt("InitValueArg", iIntValue);
            } else {
                bundle = null;
            }
            BottomSecScrollPickerFragment bottomSecScrollPickerFragment = new BottomSecScrollPickerFragment();
            bottomSecScrollPickerFragment.mAdapter = adapter;
            bottomSecScrollPickerFragment.setArguments(bundle);
            return bottomSecScrollPickerFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: BottomSecScrollPickerFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/tplink/iot/widget/BottomSecScrollPickerFragment$b;", "Lcom/tplink/iot/widget/BottomSecScrollPickerFragment$c;", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "a", "Landroid/content/res/Resources;", "mResources", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static abstract class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Resources mResources = AppContext.f64084c.getResources();

        @Override // com.tplink.iot.widget.BottomSecScrollPickerFragment.c
        public void b(int i11) {
            c.a.b(this, i11);
        }

        @Override // com.tplink.iot.widget.BottomSecScrollPickerFragment.c
        public boolean c() {
            return c.a.a(this);
        }

        @Override // com.tplink.iot.widget.BottomSecScrollPickerFragment.c
        public String h(int i11) {
            return c.a.c(this, i11);
        }
    }

    private final FragmentSecBottomScrollPickerBinding Rc() {
        FragmentSecBottomScrollPickerBinding fragmentSecBottomScrollPickerBinding = this._binding;
        kotlin.jvm.internal.j.e(fragmentSecBottomScrollPickerBinding);
        return fragmentSecBottomScrollPickerBinding;
    }

    private final int Tc() {
        List<Integer> listUc = Uc();
        c cVar = this.mAdapter;
        if (cVar == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar = null;
        }
        return Wc(this, listUc, cVar.e(), 0, 2, null);
    }

    private final List<Integer> Uc() {
        c cVar = this.mAdapter;
        if (cVar == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar = null;
        }
        return cVar.f();
    }

    private final int Vc(List<Integer> list, int i11, int i12) {
        Integer numValueOf = Integer.valueOf(list.indexOf(Integer.valueOf(i11)));
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i12;
    }

    static /* synthetic */ int Wc(BottomSecScrollPickerFragment bottomSecScrollPickerFragment, List list, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        return bottomSecScrollPickerFragment.Vc(list, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yc(BottomSecScrollPickerFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        c cVar = this$0.mAdapter;
        c cVar2 = null;
        if (cVar == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar = null;
        }
        cVar.g(this$0.Uc().get(this$0.Rc().f34670a.getValue()).intValue());
        c cVar3 = this$0.mAdapter;
        if (cVar3 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
        } else {
            cVar2 = cVar3;
        }
        if (cVar2.a()) {
            this$0.dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zc(BottomSecScrollPickerFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        c cVar = this$0.mAdapter;
        if (cVar == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar = null;
        }
        cVar.b(this$0.Uc().get(i12).intValue());
    }

    public void _$_clearFindViewByIdCache() {
        this.f62454d.clear();
    }

    public final void cd(FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        Fragment fragmentFindFragmentByTag = fm2.findFragmentByTag("BottomSecScrollPickerFragment");
        if (fragmentFindFragmentByTag != null) {
            fm2.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        if (isVisible()) {
            return;
        }
        show(fm2, "BottomSecScrollPickerFragment");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.mInitValue = arguments != null ? Integer.valueOf(arguments.getInt("InitValueArg")) : null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        c cVar = null;
        this._binding = (FragmentSecBottomScrollPickerBinding) DataBindingUtil.inflate(LayoutInflater.from(requireContext()), R.layout.fragment_sec_bottom_scroll_picker, null, false);
        FragmentSecBottomScrollPickerBinding fragmentSecBottomScrollPickerBindingRc = Rc();
        fragmentSecBottomScrollPickerBindingRc.f34671b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSecScrollPickerFragment.Yc(this.f62814a, view);
            }
        });
        NumberPickerView numberPickerView = fragmentSecBottomScrollPickerBindingRc.f34670a;
        List<Integer> listUc = Uc();
        ArrayList arrayList = new ArrayList(s.s(listUc, 10));
        Iterator<T> it = listUc.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            c cVar2 = this.mAdapter;
            if (cVar2 == null) {
                kotlin.jvm.internal.j.y("mAdapter");
                cVar2 = null;
            }
            arrayList.add(cVar2.h(iIntValue));
        }
        numberPickerView.S((String[]) arrayList.toArray(new String[0]));
        c cVar3 = this.mAdapter;
        if (cVar3 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar3 = null;
        }
        String strD = cVar3.d();
        if (strD == null) {
            strD = "";
        }
        numberPickerView.setHintText(strD);
        c cVar4 = this.mAdapter;
        if (cVar4 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
        } else {
            cVar = cVar4;
        }
        numberPickerView.setWrapSelectorWheel(cVar.c());
        Integer num = this.mInitValue;
        numberPickerView.setValue(num == null ? Tc() : Vc(Uc(), num.intValue(), Tc()));
        numberPickerView.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.widget.b
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView2, int i11, int i12) {
                BottomSecScrollPickerFragment.Zc(this.f62850a, numberPickerView2, i11, i12);
            }
        });
        View root = Rc().getRoot();
        kotlin.jvm.internal.j.g(root, "mBinding.root");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this._binding = null;
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        setCancelable(true);
    }

    /* JADX INFO: compiled from: BottomSecScrollPickerFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\b\u001a\u00020\u0002H&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH&¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/widget/BottomSecScrollPickerFragment$c;", "", "", "value", "Lpf0/j;", "g", "", "d", "e", "", "f", "h", "newVal", "b", "", "c", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface c {
        boolean a();

        void b(int i11);

        boolean c();

        String d();

        int e();

        List<Integer> f();

        void g(int i11);

        String h(int value);

        /* JADX INFO: compiled from: BottomSecScrollPickerFragment.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a {
            public static boolean a(c cVar) {
                return false;
            }

            public static String c(c cVar, int i11) {
                return String.valueOf(i11);
            }

            public static void b(c cVar, int i11) {
            }
        }
    }
}
