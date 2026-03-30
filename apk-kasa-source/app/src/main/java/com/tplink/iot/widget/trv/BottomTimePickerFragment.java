package com.tplink.iot.widget.trv;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.databinding.FragmentBottomTimePickerBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: BottomTimePickerFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 C2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\bA\u0010BJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0002J$\u0010\u000f\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006H\u0002J\u0012\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u001b\u001a\u00020\u0006H\u0016J\b\u0010\u001c\u001a\u00020\u0002H\u0016R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001eR\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001eR\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001eR\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001eR\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00060\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00103R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u00103R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u00103R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00060\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u00103R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u00103¨\u0006D"}, d2 = {"Lcom/tplink/iot/widget/trv/BottomTimePickerFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lpf0/j;", "jd", "Landroid/content/Context;", "context", "", FirebaseAnalytics.Param.INDEX, "Wd", "min", "Sd", "Od", "", "value", "defaultIdx", "Dd", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "getTheme", "onDestroyView", "a", "I", "mFromOrTo", "b", "selectTabIndex", "", "c", "Ljava/lang/String;", "mType", "d", "mStartMin", "e", "mEndMin", "f", "mSunriseOffset", "g", "mSunsetOffset", "Lcom/tplink/iot/databinding/FragmentBottomTimePickerBinding;", "i", "Lcom/tplink/iot/databinding/FragmentBottomTimePickerBinding;", "mBinding", "sd", "()Ljava/util/List;", "mHourList", "td", "mMinList", "rd", "mAmPmList", "yd", "mSunriseList", "ud", "mSunriseBeforeAfterList", "Cd", "mSunsetList", "Ad", "mSunsetBeforeAfterList", "<init>", "()V", "o", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BottomTimePickerFragment extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mFromOrTo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int selectTabIndex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mStartMin;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mEndMin;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mSunriseOffset;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mSunsetOffset;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private FragmentBottomTimePickerBinding mBinding;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f63648k = new LinkedHashMap();

    private final List<Integer> Ad() {
        return CollectionsKt___CollectionsKt.o0(new eg0.d(0, 1));
    }

    private final List<Integer> Cd() {
        return CollectionsKt___CollectionsKt.o0(new eg0.d(0, 59));
    }

    private final int Dd(List<Integer> list, int i11, int i12) {
        Integer numValueOf = Integer.valueOf(list.indexOf(Integer.valueOf(i11)));
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i12;
    }

    static /* synthetic */ int Ed(BottomTimePickerFragment bottomTimePickerFragment, List list, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        return bottomTimePickerFragment.Dd(list, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(BottomTimePickerFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getClass();
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(BottomTimePickerFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getClass();
    }

    private final void Od() {
        Context ct2;
        if (this.mBinding == null || (ct2 = getContext()) == null) {
            return;
        }
        String str = this.mType;
        if (str == null) {
            kotlin.jvm.internal.j.y("mType");
            str = null;
        }
        if (kotlin.jvm.internal.j.c(str, "custom")) {
            kotlin.jvm.internal.j.g(ct2, "ct");
            Wd(ct2, 0);
        } else if (kotlin.jvm.internal.j.c(str, "sunrise_sunset")) {
            if (this.mFromOrTo == 0) {
                kotlin.jvm.internal.j.g(ct2, "ct");
                Wd(ct2, 2);
            } else {
                kotlin.jvm.internal.j.g(ct2, "ct");
                Wd(ct2, 1);
            }
        }
    }

    private final void Sd(int i11) {
        if (this.mFromOrTo == 0) {
            this.mStartMin = i11;
        } else {
            this.mEndMin = i11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0387  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void Wd(android.content.Context r19, int r20) {
        /*
            Method dump skipped, instruction units count: 961
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.widget.trv.BottomTimePickerFragment.Wd(android.content.Context, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(Ref$IntRef useWhatMin, BottomTimePickerFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(useWhatMin, "$useWhatMin");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int iIntValue = (this$0.sd().get(i12).intValue() * 60) + (useWhatMin.element % 60);
        useWhatMin.element = iIntValue;
        this$0.Sd(iIntValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(Ref$IntRef useWhatMin, BottomTimePickerFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(useWhatMin, "$useWhatMin");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int iIntValue = this$0.td().get(i12).intValue();
        int i13 = useWhatMin.element;
        int i14 = iIntValue + (i13 - (i13 % 60));
        useWhatMin.element = i14;
        this$0.Sd(i14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(Ref$IntRef useWhatMin, BottomTimePickerFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        int i13;
        kotlin.jvm.internal.j.h(useWhatMin, "$useWhatMin");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i12 == 1) {
            i13 = useWhatMin.element;
            if (i13 < 720) {
                i13 += 720;
            }
        } else {
            i13 = useWhatMin.element;
            if (i13 >= 720) {
                i13 -= 720;
            }
        }
        useWhatMin.element = i13;
        this$0.Sd(i13);
    }

    private final void jd() {
        final Context context;
        FragmentBottomTimePickerBinding fragmentBottomTimePickerBinding = this.mBinding;
        if (fragmentBottomTimePickerBinding == null || (context = getContext()) == null) {
            return;
        }
        fragmentBottomTimePickerBinding.f31497a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.trv.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomTimePickerFragment.kd(this.f63863a, context, view);
            }
        });
        fragmentBottomTimePickerBinding.f31499c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.trv.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomTimePickerFragment.pd(this.f63865a, context, view);
            }
        });
        fragmentBottomTimePickerBinding.f31501e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.trv.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomTimePickerFragment.qd(this.f63867a, context, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(BottomTimePickerFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mSunriseOffset = this$0.mSunriseOffset < 0 ? -this$0.yd().get(i12).intValue() : this$0.yd().get(i12).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(BottomTimePickerFragment this$0, Context ct2, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(ct2, "$ct");
        this$0.Wd(ct2, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(BottomTimePickerFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        int i13;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i12 != 0 ? (i13 = this$0.mSunriseOffset) < 0 : (i13 = this$0.mSunriseOffset) > 0) {
            i13 = -i13;
        }
        this$0.mSunriseOffset = i13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void me(BottomTimePickerFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mSunsetOffset = this$0.mSunsetOffset < 0 ? -this$0.Cd().get(i12).intValue() : this$0.Cd().get(i12).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ne(BottomTimePickerFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        int i13;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i12 != 0 ? (i13 = this$0.mSunsetOffset) < 0 : (i13 = this$0.mSunsetOffset) > 0) {
            i13 = -i13;
        }
        this$0.mSunsetOffset = i13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(BottomTimePickerFragment this$0, Context ct2, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(ct2, "$ct");
        this$0.Wd(ct2, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(BottomTimePickerFragment this$0, Context ct2, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(ct2, "$ct");
        this$0.Wd(ct2, 2);
    }

    private final List<Integer> rd() {
        return CollectionsKt___CollectionsKt.o0(new eg0.d(0, 1));
    }

    private final List<Integer> sd() {
        return CollectionsKt___CollectionsKt.o0(new eg0.d(0, 11));
    }

    private final List<Integer> td() {
        return CollectionsKt___CollectionsKt.o0(new eg0.d(0, 59));
    }

    private final List<Integer> ud() {
        return CollectionsKt___CollectionsKt.o0(new eg0.d(0, 1));
    }

    private final List<Integer> yd() {
        return CollectionsKt___CollectionsKt.o0(new eg0.d(0, 59));
    }

    public void _$_clearFindViewByIdCache() {
        this.f63648k.clear();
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
        String string = arguments2 != null ? arguments2.getString("InitType") : null;
        if (string == null) {
            string = "custom";
        }
        this.mType = string;
        Bundle arguments3 = getArguments();
        this.mStartMin = arguments3 != null ? arguments3.getInt("InitStartMin") : 0;
        Bundle arguments4 = getArguments();
        this.mEndMin = arguments4 != null ? arguments4.getInt("InitEndMin") : 0;
        Bundle arguments5 = getArguments();
        this.mSunriseOffset = arguments5 != null ? arguments5.getInt("InitSunriseOffset") : 0;
        Bundle arguments6 = getArguments();
        this.mSunsetOffset = arguments6 != null ? arguments6.getInt("InitSunsetOffset") : 0;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        FragmentBottomTimePickerBinding fragmentBottomTimePickerBinding = (FragmentBottomTimePickerBinding) DataBindingUtil.inflate(LayoutInflater.from(requireContext()), R.layout.fragment_bottom_time_picker, null, false);
        this.mBinding = fragmentBottomTimePickerBinding;
        if (fragmentBottomTimePickerBinding != null) {
            fragmentBottomTimePickerBinding.f31503g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.trv.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BottomTimePickerFragment.Gd(this.f63857a, view);
                }
            });
            fragmentBottomTimePickerBinding.f31504i.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.trv.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BottomTimePickerFragment.Ld(this.f63862a, view);
                }
            });
            jd();
            Od();
        }
        FragmentBottomTimePickerBinding fragmentBottomTimePickerBinding2 = this.mBinding;
        if (fragmentBottomTimePickerBinding2 != null) {
            return fragmentBottomTimePickerBinding2.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.mBinding = null;
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        setCancelable(false);
    }
}
