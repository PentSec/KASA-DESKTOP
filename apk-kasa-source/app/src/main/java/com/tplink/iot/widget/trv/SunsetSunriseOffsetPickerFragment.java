package com.tplink.iot.widget.trv;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.iot.databinding.FragmentSunsetSunriseOffsetPickerBinding;
import com.tplink.iot.databinding.LayoutTrvSunriseOffsetPickBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: SunsetSunriseOffsetPickerFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 22\u00020\u0001:\u0002\u001b\u001eB\u0007¢\u0006\u0004\b0\u00101J$\u0010\u0006\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016J\u000e\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010,¨\u00063"}, d2 = {"Lcom/tplink/iot/widget/trv/SunsetSunriseOffsetPickerFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "", "value", "defaultIdx", "Vc", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "getTheme", "onDestroyView", "Landroidx/fragment/app/FragmentManager;", "fm", "kd", "Lcom/tplink/iot/widget/trv/SunsetSunriseOffsetPickerFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "jd", "a", "Lcom/tplink/iot/widget/trv/SunsetSunriseOffsetPickerFragment$b;", "mListener", "b", "I", "mType", "c", "mOffset", "", "d", "Z", "mIsChooseBefore", "Lcom/tplink/iot/databinding/FragmentSunsetSunriseOffsetPickerBinding;", "e", "Lcom/tplink/iot/databinding/FragmentSunsetSunriseOffsetPickerBinding;", "mBinding", "Uc", "()Ljava/util/List;", "mOffsetList", "Tc", "mBeforeAfterList", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SunsetSunriseOffsetPickerFragment extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b mListener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mOffset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private FragmentSunsetSunriseOffsetPickerBinding mBinding;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f63731f = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mIsChooseBefore = true;

    /* JADX INFO: renamed from: com.tplink.iot.widget.trv.SunsetSunriseOffsetPickerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SunsetSunriseOffsetPickerFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/widget/trv/SunsetSunriseOffsetPickerFragment$a;", "", "", "offset", "type", "Lcom/tplink/iot/widget/trv/SunsetSunriseOffsetPickerFragment;", "a", "", "ARG_INIT_OFFSET", "Ljava/lang/String;", "ARG_INIT_TYPE", "SUNRISE", "I", "SUNSET", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SunsetSunriseOffsetPickerFragment a(int offset, int type) {
            Bundle bundle = new Bundle();
            bundle.putInt("InitType", type);
            bundle.putInt("InitOffset", offset);
            SunsetSunriseOffsetPickerFragment sunsetSunriseOffsetPickerFragment = new SunsetSunriseOffsetPickerFragment();
            sunsetSunriseOffsetPickerFragment.setArguments(bundle);
            return sunsetSunriseOffsetPickerFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SunsetSunriseOffsetPickerFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J!\u0010\u0007\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\tH&¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/widget/trv/SunsetSunriseOffsetPickerFragment$b;", "", "Lpf0/j;", "onCancel", "", "offset", "type", "b", "(Ljava/lang/Integer;I)V", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        boolean a();

        void b(Integer offset, int type);

        void onCancel();
    }

    private final List<Integer> Tc() {
        return CollectionsKt___CollectionsKt.o0(new eg0.d(0, 1));
    }

    private final List<Integer> Uc() {
        return CollectionsKt___CollectionsKt.o0(new eg0.d(0, 59));
    }

    private final int Vc(List<Integer> list, int i11, int i12) {
        Integer numValueOf = Integer.valueOf(list.indexOf(Integer.valueOf(i11)));
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i12;
    }

    static /* synthetic */ int Wc(SunsetSunriseOffsetPickerFragment sunsetSunriseOffsetPickerFragment, List list, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        return sunsetSunriseOffsetPickerFragment.Vc(list, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yc(SunsetSunriseOffsetPickerFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        b bVar = this$0.mListener;
        if (bVar != null) {
            bVar.onCancel();
        }
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zc(SunsetSunriseOffsetPickerFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        b bVar = this$0.mListener;
        if (bVar != null) {
            bVar.b(Integer.valueOf(this$0.mOffset), this$0.mType);
        }
        b bVar2 = this$0.mListener;
        boolean z11 = false;
        if (bVar2 != null && bVar2.a()) {
            z11 = true;
        }
        if (z11) {
            this$0.dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cd(SunsetSunriseOffsetPickerFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mOffset = (this$0.mOffset < 0 || this$0.mIsChooseBefore) ? -this$0.Uc().get(i12).intValue() : this$0.Uc().get(i12).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(SunsetSunriseOffsetPickerFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        int iAbs;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i12 == 0) {
            this$0.mIsChooseBefore = true;
            iAbs = -Math.abs(this$0.mOffset);
        } else {
            this$0.mIsChooseBefore = false;
            iAbs = Math.abs(this$0.mOffset);
        }
        this$0.mOffset = iAbs;
    }

    public void _$_clearFindViewByIdCache() {
        this.f63731f.clear();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.CustomBottomSheetDialog;
    }

    public final void jd(b listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mListener = listener;
    }

    public final void kd(FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        Fragment fragmentFindFragmentByTag = fm2.findFragmentByTag("SunsetSunriseOffsetPickerFragment");
        if (fragmentFindFragmentByTag != null) {
            fm2.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        if (isVisible()) {
            return;
        }
        show(fm2, "SunsetSunriseOffsetPickerFragment");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.mType = arguments != null ? arguments.getInt("InitType") : 0;
        Bundle arguments2 = getArguments();
        this.mOffset = arguments2 != null ? arguments2.getInt("InitOffset") : 0;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int i11;
        kotlin.jvm.internal.j.h(inflater, "inflater");
        FragmentSunsetSunriseOffsetPickerBinding fragmentSunsetSunriseOffsetPickerBinding = (FragmentSunsetSunriseOffsetPickerBinding) DataBindingUtil.inflate(LayoutInflater.from(requireContext()), R.layout.fragment_sunset_sunrise_offset_picker, null, false);
        this.mBinding = fragmentSunsetSunriseOffsetPickerBinding;
        if (fragmentSunsetSunriseOffsetPickerBinding != null) {
            fragmentSunsetSunriseOffsetPickerBinding.f35597b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.trv.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SunsetSunriseOffsetPickerFragment.Yc(this.f63877a, view);
                }
            });
            fragmentSunsetSunriseOffsetPickerBinding.f35598c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.trv.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SunsetSunriseOffsetPickerFragment.Zc(this.f63878a, view);
                }
            });
            LayoutTrvSunriseOffsetPickBinding layoutTrvSunriseOffsetPickBinding = fragmentSunsetSunriseOffsetPickerBinding.f35596a;
            NumberPickerView numberPickerView = layoutTrvSunriseOffsetPickBinding.f38417b;
            List<Integer> listUc = Uc();
            ArrayList arrayList = new ArrayList(kotlin.collections.s.s(listUc, 10));
            Iterator<T> it = listUc.iterator();
            while (true) {
                i11 = 1;
                if (!it.hasNext()) {
                    break;
                }
                int iIntValue = ((Number) it.next()).intValue();
                arrayList.add(iIntValue == 0 ? this.mType == 0 ? getString(R.string.schedule_at_sunset) : getString(R.string.schedule_at_sunrise) : getString(R.string.time_minute_abbr, Integer.valueOf(iIntValue)));
            }
            numberPickerView.S((String[]) arrayList.toArray(new String[0]));
            numberPickerView.setHintText("");
            numberPickerView.setWrapSelectorWheel(true);
            numberPickerView.setValue(Wc(this, Uc(), Math.abs(this.mOffset), 0, 2, null));
            numberPickerView.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.widget.trv.r
                @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
                public final void j7(NumberPickerView numberPickerView2, int i12, int i13) {
                    SunsetSunriseOffsetPickerFragment.cd(this.f63879a, numberPickerView2, i12, i13);
                }
            });
            NumberPickerView numberPickerView2 = layoutTrvSunriseOffsetPickBinding.f38416a;
            List<Integer> listTc = Tc();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(listTc, 10));
            Iterator<T> it2 = listTc.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Number) it2.next()).intValue() == 0 ? getString(R.string.text_before) : getString(R.string.text_after));
            }
            numberPickerView2.S((String[]) arrayList2.toArray(new String[0]));
            numberPickerView2.setHintText("");
            numberPickerView2.setWrapSelectorWheel(false);
            List<Integer> listTc2 = Tc();
            if (this.mOffset > 0) {
                this.mIsChooseBefore = false;
            } else {
                this.mIsChooseBefore = true;
                i11 = 0;
            }
            numberPickerView2.setValue(Vc(listTc2, i11, 0));
            numberPickerView2.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.widget.trv.s
                @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
                public final void j7(NumberPickerView numberPickerView3, int i12, int i13) {
                    SunsetSunriseOffsetPickerFragment.gd(this.f63880a, numberPickerView3, i12, i13);
                }
            });
        }
        FragmentSunsetSunriseOffsetPickerBinding fragmentSunsetSunriseOffsetPickerBinding2 = this.mBinding;
        if (fragmentSunsetSunriseOffsetPickerBinding2 != null) {
            return fragmentSunsetSunriseOffsetPickerBinding2.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mBinding = null;
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        setCancelable(false);
    }
}
