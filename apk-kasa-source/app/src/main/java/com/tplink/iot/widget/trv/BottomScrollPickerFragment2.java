package com.tplink.iot.widget.trv;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.iot.databinding.FragmentBottomScrollPicker2Binding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BottomScrollPickerFragment2.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 .2\u00020\u0001:\u0003\u0019\u001c B\u0007¢\u0006\u0004\b,\u0010-J$\u0010\u0006\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016J\u000e\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006/"}, d2 = {"Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "", "value", "defaultIdx", "Wc", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "getTheme", "onDestroyView", "Landroidx/fragment/app/FragmentManager;", "fm", "jd", "Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2$c;", "a", "Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2$c;", "mAdapter", "b", "Ljava/lang/Integer;", "mInitValue", "Lcom/tplink/iot/databinding/FragmentBottomScrollPicker2Binding;", "c", "Lcom/tplink/iot/databinding/FragmentBottomScrollPicker2Binding;", "_binding", "Vc", "()Ljava/util/List;", "mValueList", "Uc", "()I", "mDefaultValueIdx", "Tc", "()Lcom/tplink/iot/databinding/FragmentBottomScrollPicker2Binding;", "mBinding", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BottomScrollPickerFragment2 extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private c mAdapter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Integer mInitValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FragmentBottomScrollPicker2Binding _binding;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f63637d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.widget.trv.BottomScrollPickerFragment2$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BottomScrollPickerFragment2.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2$a;", "", "Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2$c;", "adapter", "", "initValue", "Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2;", "a", "(Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2$c;Ljava/lang/Integer;)Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2;", "", "ARG_INIT_VALUE", "Ljava/lang/String;", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final BottomScrollPickerFragment2 a(c adapter, Integer initValue) {
            Bundle bundle;
            kotlin.jvm.internal.j.h(adapter, "adapter");
            if (initValue != null) {
                int iIntValue = initValue.intValue();
                bundle = new Bundle();
                bundle.putInt("InitValueArg", iIntValue);
            } else {
                bundle = null;
            }
            BottomScrollPickerFragment2 bottomScrollPickerFragment2 = new BottomScrollPickerFragment2();
            bottomScrollPickerFragment2.mAdapter = adapter;
            bottomScrollPickerFragment2.setArguments(bundle);
            return bottomScrollPickerFragment2;
        }

        private Companion() {
        }
    }

    private final FragmentBottomScrollPicker2Binding Tc() {
        FragmentBottomScrollPicker2Binding fragmentBottomScrollPicker2Binding = this._binding;
        kotlin.jvm.internal.j.e(fragmentBottomScrollPicker2Binding);
        return fragmentBottomScrollPicker2Binding;
    }

    private final int Uc() {
        List<Integer> listVc = Vc();
        c cVar = this.mAdapter;
        if (cVar == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar = null;
        }
        return Yc(this, listVc, cVar.e(), 0, 2, null);
    }

    private final List<Integer> Vc() {
        c cVar = this.mAdapter;
        if (cVar == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar = null;
        }
        return cVar.f();
    }

    private final int Wc(List<Integer> list, int i11, int i12) {
        Integer numValueOf = Integer.valueOf(list.indexOf(Integer.valueOf(i11)));
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i12;
    }

    static /* synthetic */ int Yc(BottomScrollPickerFragment2 bottomScrollPickerFragment2, List list, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        return bottomScrollPickerFragment2.Wc(list, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zc(BottomScrollPickerFragment2 this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        c cVar = this$0.mAdapter;
        if (cVar == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar = null;
        }
        cVar.onCancel();
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cd(BottomScrollPickerFragment2 this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        c cVar = this$0.mAdapter;
        c cVar2 = null;
        if (cVar == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar = null;
        }
        cVar.g(this$0.Vc().get(this$0.Tc().f31483a.getValue()).intValue());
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
    public static final void gd(BottomScrollPickerFragment2 this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        c cVar = this$0.mAdapter;
        if (cVar == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar = null;
        }
        cVar.b(this$0.Vc().get(i12).intValue());
    }

    public void _$_clearFindViewByIdCache() {
        this.f63637d.clear();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.CustomBottomSheetDialog_RoundCorner;
    }

    public final void jd(FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        Fragment fragmentFindFragmentByTag = fm2.findFragmentByTag("BottomScrollPickerFragment2");
        if (fragmentFindFragmentByTag != null) {
            fm2.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        if (isVisible()) {
            return;
        }
        show(fm2, "BottomScrollPickerFragment2");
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
        this._binding = (FragmentBottomScrollPicker2Binding) DataBindingUtil.inflate(LayoutInflater.from(requireContext()), R.layout.fragment_bottom_scroll_picker2, null, false);
        FragmentBottomScrollPicker2Binding fragmentBottomScrollPicker2BindingTc = Tc();
        TextView textView = fragmentBottomScrollPicker2BindingTc.f31484b;
        c cVar2 = this.mAdapter;
        if (cVar2 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar2 = null;
        }
        textView.setTextColor(cVar2.i());
        fragmentBottomScrollPicker2BindingTc.f31484b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.trv.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomScrollPickerFragment2.Zc(this.f63848a, view);
            }
        });
        TextView textView2 = fragmentBottomScrollPicker2BindingTc.f31485c;
        c cVar3 = this.mAdapter;
        if (cVar3 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar3 = null;
        }
        textView2.setTextColor(cVar3.j());
        TextView textView3 = fragmentBottomScrollPicker2BindingTc.f31485c;
        c cVar4 = this.mAdapter;
        if (cVar4 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar4 = null;
        }
        String strK = cVar4.k();
        if (strK == null) {
            strK = getString(R.string.common_done);
        }
        textView3.setText(strK);
        fragmentBottomScrollPicker2BindingTc.f31485c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.trv.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomScrollPickerFragment2.cd(this.f63851a, view);
            }
        });
        NumberPickerView numberPickerView = fragmentBottomScrollPicker2BindingTc.f31483a;
        List<Integer> listVc = Vc();
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(listVc, 10));
        Iterator<T> it = listVc.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            c cVar5 = this.mAdapter;
            if (cVar5 == null) {
                kotlin.jvm.internal.j.y("mAdapter");
                cVar5 = null;
            }
            arrayList.add(cVar5.h(iIntValue));
        }
        numberPickerView.S((String[]) arrayList.toArray(new String[0]));
        c cVar6 = this.mAdapter;
        if (cVar6 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            cVar6 = null;
        }
        String strD = cVar6.d();
        if (strD == null) {
            strD = "";
        }
        numberPickerView.setHintText(strD);
        c cVar7 = this.mAdapter;
        if (cVar7 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
        } else {
            cVar = cVar7;
        }
        numberPickerView.setWrapSelectorWheel(cVar.c());
        Integer num = this.mInitValue;
        numberPickerView.setValue(num == null ? Uc() : Wc(Vc(), num.intValue(), Uc()));
        numberPickerView.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.widget.trv.c
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView2, int i11, int i12) {
                BottomScrollPickerFragment2.gd(this.f63854a, numberPickerView2, i11, i12);
            }
        });
        View root = Tc().getRoot();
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
        setCancelable(false);
    }

    /* JADX INFO: compiled from: BottomScrollPickerFragment2.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u001c\u0010\u000e\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2$b;", "Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2$c;", "Lpf0/j;", "onCancel", "", "k", "", "i", "j", "", "a", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "Landroid/content/res/Resources;", "mResources", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static abstract class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Resources mResources = AppContext.f64084c.getResources();

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public boolean a() {
            return true;
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public void b(int i11) {
            c.a.b(this, i11);
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public boolean c() {
            return c.a.a(this);
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public String h(int i11) {
            return c.a.c(this, i11);
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public int i() {
            return this.mResources.getColor(R.color.common_iot_main_blue);
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public int j() {
            return this.mResources.getColor(R.color.common_iot_main_blue);
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public String k() {
            return this.mResources.getString(R.string.common_done);
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public void onCancel() {
        }
    }

    /* JADX INFO: compiled from: BottomScrollPickerFragment2.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\n\u001a\u00020\u0004H&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH&J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0004H'J\b\u0010\u0013\u001a\u00020\u0004H'J\b\u0010\u0014\u001a\u00020\u0010H&¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2$c;", "", "Lpf0/j;", "onCancel", "", "value", "g", "", "k", "d", "e", "", "f", "h", "newVal", "b", "", "c", "i", "j", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface c {
        boolean a();

        void b(int i11);

        boolean c();

        String d();

        int e();

        List<Integer> f();

        void g(int i11);

        String h(int value);

        @ColorInt
        int i();

        @ColorInt
        int j();

        String k();

        void onCancel();

        /* JADX INFO: compiled from: BottomScrollPickerFragment2.kt */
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
