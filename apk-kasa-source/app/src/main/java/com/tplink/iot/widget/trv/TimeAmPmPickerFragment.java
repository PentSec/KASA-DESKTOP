package com.tplink.iot.widget.trv;

import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.iot.databinding.FragmentTimeAmPmPickerBinding;
import com.tplink.iot.databinding.LayoutTrvTimeCombinePickBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: TimeAmPmPickerFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 :2\u00020\u0001:\u0002\u001e!B\u0007¢\u0006\u0004\b8\u00109J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J$\u0010\n\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0002J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J&\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\b\u0010\u0017\u001a\u00020\u0004H\u0016J\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018J\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0016\u0010'\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\"R\u0016\u0010*\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00100R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00100R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00100¨\u0006;"}, d2 = {"Lcom/tplink/iot/widget/trv/TimeAmPmPickerFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "is24Hour", "Lpf0/j;", "Vc", "", "", "value", "defaultIdx", "gd", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "getTheme", "onDestroyView", "Landroidx/fragment/app/FragmentManager;", "fm", "yd", "Lcom/tplink/iot/widget/trv/TimeAmPmPickerFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "ud", "a", "Lcom/tplink/iot/widget/trv/TimeAmPmPickerFragment$b;", "mListener", "b", "I", "mFromOrTo", "c", "mSelectMin", "d", "mAnotherSelectMin", "e", "Z", "mCurrentIsAm", "Lcom/tplink/iot/databinding/FragmentTimeAmPmPickerBinding;", "f", "Lcom/tplink/iot/databinding/FragmentTimeAmPmPickerBinding;", "mBinding", "Zc", "()Ljava/util/List;", "mHourList", "Wc", "m24HourList", "cd", "mMinList", "Yc", "mAmPmList", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TimeAmPmPickerFragment extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b mListener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mFromOrTo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mSelectMin;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private FragmentTimeAmPmPickerBinding mBinding;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f63834g = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mAnotherSelectMin = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mCurrentIsAm = true;

    /* JADX INFO: renamed from: com.tplink.iot.widget.trv.TimeAmPmPickerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TimeAmPmPickerFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/widget/trv/TimeAmPmPickerFragment$a;", "", "", "min", "fromOrTo", "anotherMin", "Lcom/tplink/iot/widget/trv/TimeAmPmPickerFragment;", "a", "", "ARG_INIT_ANOTHER_SELECT_MIN", "Ljava/lang/String;", "ARG_INIT_FROM_OR_TO", "ARG_INIT_SELECT_MIN", "FROM", "I", "TAG", "TO", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ TimeAmPmPickerFragment b(Companion companion, int i11, int i12, int i13, int i14, Object obj) {
            if ((i14 & 4) != 0) {
                i13 = -1;
            }
            return companion.a(i11, i12, i13);
        }

        public final TimeAmPmPickerFragment a(int min, int fromOrTo, int anotherMin) {
            Bundle bundle = new Bundle();
            bundle.putInt("InitFromOrTo", fromOrTo);
            bundle.putInt("InitSelectMin", min);
            bundle.putInt("InitAnotherSelectMin", anotherMin);
            TimeAmPmPickerFragment timeAmPmPickerFragment = new TimeAmPmPickerFragment();
            timeAmPmPickerFragment.setArguments(bundle);
            return timeAmPmPickerFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TimeAmPmPickerFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J!\u0010\u0007\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\tH&¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/widget/trv/TimeAmPmPickerFragment$b;", "", "Lpf0/j;", "onCancel", "", "chooseMin", "fromOrTo", "b", "(Ljava/lang/Integer;I)V", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        boolean a();

        void b(Integer chooseMin, int fromOrTo);

        void onCancel();
    }

    private final void Vc(boolean z11) {
        LayoutTrvTimeCombinePickBinding layoutTrvTimeCombinePickBinding;
        int i11 = this.mSelectMin;
        if (i11 == this.mAnotherSelectMin) {
            int i12 = i11 + 1;
            this.mSelectMin = i12;
            this.mCurrentIsAm = i12 < 720;
            FragmentTimeAmPmPickerBinding fragmentTimeAmPmPickerBinding = this.mBinding;
            if (fragmentTimeAmPmPickerBinding == null || (layoutTrvTimeCombinePickBinding = fragmentTimeAmPmPickerBinding.f35905a) == null) {
                return;
            }
            layoutTrvTimeCombinePickBinding.f38429b.a0(z11 ? jd(this, Wc(), this.mSelectMin / 60, 0, 2, null) : jd(this, Zc(), (this.mSelectMin / 60) % 12, 0, 2, null), false);
            layoutTrvTimeCombinePickBinding.f38430c.a0(jd(this, cd(), this.mSelectMin % 60, 0, 2, null), false);
            layoutTrvTimeCombinePickBinding.f38428a.a0(gd(Yc(), 1 ^ (this.mCurrentIsAm ? 1 : 0), 0), false);
        }
    }

    private final List<Integer> Wc() {
        return CollectionsKt___CollectionsKt.o0(new eg0.d(0, 23));
    }

    private final List<Integer> Yc() {
        return CollectionsKt___CollectionsKt.o0(new eg0.d(0, 1));
    }

    private final List<Integer> Zc() {
        return CollectionsKt___CollectionsKt.o0(new eg0.d(0, 11));
    }

    private final List<Integer> cd() {
        return CollectionsKt___CollectionsKt.o0(new eg0.d(0, 59));
    }

    private final int gd(List<Integer> list, int i11, int i12) {
        Integer numValueOf = Integer.valueOf(list.indexOf(Integer.valueOf(i11)));
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i12;
    }

    static /* synthetic */ int jd(TimeAmPmPickerFragment timeAmPmPickerFragment, List list, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        return timeAmPmPickerFragment.gd(list, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(TimeAmPmPickerFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        b bVar = this$0.mListener;
        if (bVar != null) {
            bVar.onCancel();
        }
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(TimeAmPmPickerFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        b bVar = this$0.mListener;
        if (bVar != null) {
            bVar.b(Integer.valueOf(this$0.mSelectMin), this$0.mFromOrTo);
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
    public static final void qd(TimeAmPmPickerFragment this$0, boolean z11, NumberPickerView numberPickerView, int i11, int i12) {
        int i13;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i12 == 1) {
            i13 = this$0.mSelectMin;
            if (i13 < 720) {
                i13 += 720;
            }
        } else {
            i13 = this$0.mSelectMin;
            if (i13 >= 720) {
                i13 -= 720;
            }
        }
        this$0.mSelectMin = i13;
        this$0.Vc(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(TimeAmPmPickerFragment this$0, boolean z11, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mSelectMin = (this$0.Wc().get(i12).intValue() * 60) + (this$0.mSelectMin % 60);
        this$0.Vc(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(TimeAmPmPickerFragment this$0, boolean z11, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mSelectMin = (this$0.Zc().get(i12).intValue() * 60) + (this$0.mCurrentIsAm ? 0 : 720) + (this$0.mSelectMin % 60);
        this$0.Vc(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(TimeAmPmPickerFragment this$0, boolean z11, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int iIntValue = this$0.cd().get(i12).intValue();
        int i13 = this$0.mSelectMin;
        this$0.mSelectMin = iIntValue + (i13 - (i13 % 60));
        this$0.Vc(z11);
    }

    public void _$_clearFindViewByIdCache() {
        this.f63834g.clear();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.CustomBottomSheetDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.mFromOrTo = arguments != null ? arguments.getInt("InitFromOrTo") : 0;
        Bundle arguments2 = getArguments();
        this.mSelectMin = arguments2 != null ? arguments2.getInt("InitSelectMin") : 0;
        Bundle arguments3 = getArguments();
        this.mAnotherSelectMin = arguments3 != null ? arguments3.getInt("InitAnotherSelectMin") : -1;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String strValueOf;
        kotlin.jvm.internal.j.h(inflater, "inflater");
        this.mBinding = (FragmentTimeAmPmPickerBinding) DataBindingUtil.inflate(LayoutInflater.from(requireContext()), R.layout.fragment_time_am_pm_picker, null, false);
        final boolean zIs24HourFormat = DateFormat.is24HourFormat(getContext());
        this.mCurrentIsAm = this.mSelectMin < 720;
        FragmentTimeAmPmPickerBinding fragmentTimeAmPmPickerBinding = this.mBinding;
        if (fragmentTimeAmPmPickerBinding != null) {
            fragmentTimeAmPmPickerBinding.f35906b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.trv.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TimeAmPmPickerFragment.kd(this.f63886a, view);
                }
            });
            fragmentTimeAmPmPickerBinding.f35907c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.trv.y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TimeAmPmPickerFragment.pd(this.f63887a, view);
                }
            });
            LayoutTrvTimeCombinePickBinding layoutTrvTimeCombinePickBinding = fragmentTimeAmPmPickerBinding.f35905a;
            NumberPickerView numberPickerView = layoutTrvTimeCombinePickBinding.f38429b;
            numberPickerView.setHintText("");
            numberPickerView.setWrapSelectorWheel(true);
            if (zIs24HourFormat) {
                List<Integer> listWc = Wc();
                ArrayList arrayList = new ArrayList(kotlin.collections.s.s(listWc, 10));
                Iterator<T> it = listWc.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((Number) it.next()).intValue()));
                }
                numberPickerView.S((String[]) arrayList.toArray(new String[0]));
                numberPickerView.setValue(jd(this, Wc(), this.mSelectMin / 60, 0, 2, null));
                numberPickerView.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.widget.trv.z
                    @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
                    public final void j7(NumberPickerView numberPickerView2, int i11, int i12) {
                        TimeAmPmPickerFragment.rd(this.f63888a, zIs24HourFormat, numberPickerView2, i11, i12);
                    }
                });
            } else {
                List<Integer> listZc = Zc();
                ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(listZc, 10));
                Iterator<T> it2 = listZc.iterator();
                while (it2.hasNext()) {
                    int iIntValue = ((Number) it2.next()).intValue();
                    arrayList2.add(iIntValue == 0 ? "12" : String.valueOf(iIntValue));
                }
                numberPickerView.S((String[]) arrayList2.toArray(new String[0]));
                numberPickerView.setValue(jd(this, Zc(), (this.mSelectMin / 60) % 12, 0, 2, null));
                numberPickerView.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.widget.trv.a0
                    @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
                    public final void j7(NumberPickerView numberPickerView2, int i11, int i12) {
                        TimeAmPmPickerFragment.sd(this.f63849a, zIs24HourFormat, numberPickerView2, i11, i12);
                    }
                });
            }
            NumberPickerView numberPickerView2 = layoutTrvTimeCombinePickBinding.f38430c;
            numberPickerView2.setHintText("");
            numberPickerView2.setWrapSelectorWheel(true);
            List<Integer> listCd = cd();
            ArrayList arrayList3 = new ArrayList(kotlin.collections.s.s(listCd, 10));
            Iterator<T> it3 = listCd.iterator();
            while (it3.hasNext()) {
                int iIntValue2 = ((Number) it3.next()).intValue();
                if (iIntValue2 < 10) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('0');
                    sb2.append(iIntValue2);
                    strValueOf = sb2.toString();
                } else {
                    strValueOf = String.valueOf(iIntValue2);
                }
                arrayList3.add(strValueOf);
            }
            numberPickerView2.S((String[]) arrayList3.toArray(new String[0]));
            numberPickerView2.setValue(jd(this, cd(), this.mSelectMin % 60, 0, 2, null));
            numberPickerView2.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.widget.trv.b0
                @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
                public final void j7(NumberPickerView numberPickerView3, int i11, int i12) {
                    TimeAmPmPickerFragment.td(this.f63852a, zIs24HourFormat, numberPickerView3, i11, i12);
                }
            });
            NumberPickerView numberPickerView3 = layoutTrvTimeCombinePickBinding.f38428a;
            numberPickerView3.setVisibility(zIs24HourFormat ? 8 : 0);
            List<Integer> listYc = Yc();
            ArrayList arrayList4 = new ArrayList(kotlin.collections.s.s(listYc, 10));
            Iterator<T> it4 = listYc.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((Number) it4.next()).intValue() == 0 ? getString(R.string.device_list_time_am) : getString(R.string.device_list_time_pm));
            }
            numberPickerView3.S((String[]) arrayList4.toArray(new String[0]));
            numberPickerView3.setHintText("");
            numberPickerView3.setWrapSelectorWheel(false);
            numberPickerView3.setValue(gd(Yc(), 1 ^ (this.mCurrentIsAm ? 1 : 0), 0));
            numberPickerView3.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.widget.trv.c0
                @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
                public final void j7(NumberPickerView numberPickerView4, int i11, int i12) {
                    TimeAmPmPickerFragment.qd(this.f63855a, zIs24HourFormat, numberPickerView4, i11, i12);
                }
            });
        }
        FragmentTimeAmPmPickerBinding fragmentTimeAmPmPickerBinding2 = this.mBinding;
        if (fragmentTimeAmPmPickerBinding2 != null) {
            return fragmentTimeAmPmPickerBinding2.getRoot();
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

    public final void ud(b listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mListener = listener;
    }

    public final void yd(FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        Fragment fragmentFindFragmentByTag = fm2.findFragmentByTag("TimeAmPmPickerFragment");
        if (fragmentFindFragmentByTag != null) {
            fm2.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        if (isVisible()) {
            return;
        }
        show(fm2, "TimeAmPmPickerFragment");
    }
}
