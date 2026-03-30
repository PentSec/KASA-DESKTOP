package com.tplink.iot.devices.lightstrip.widget;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.DialogIntRangePickerBinding;
import com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.d0;
import kotlin.collections.s;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: IntRangePickerDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001b\u001eB\u0007¢\u0006\u0004\b'\u0010(J\u0015\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\tH\u0002J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\tH\u0002J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002J\b\u0010\u0013\u001a\u00020\tH\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\u0012\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u000e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018R\u0016\u0010\u001d\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/IntRangePickerDialog;", "Lcom/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog;", "Lcom/tplink/iot/databinding/DialogIntRangePickerBinding;", "", "", "Wc", "()[Ljava/lang/String;", "Lpf0/j;", "Vc", "", "intVal", "sd", "cd", "qd", "Yc", "value", "Uc", "integer", "Tc", "getLayoutId", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Lcom/tplink/iot/devices/lightstrip/widget/IntRangePickerDialog$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "rd", "a", "I", "mMinInt", "b", "mMaxInt", "c", "Lcom/tplink/iot/devices/lightstrip/widget/IntRangePickerDialog$b;", "mListener", "Leg0/d;", "Zc", "()Leg0/d;", "mIntRange", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class IntRangePickerDialog extends BaseBottomSheetDialog<DialogIntRangePickerBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mMinInt;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private b mListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f40643d = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mMaxInt = 100;

    /* JADX INFO: renamed from: com.tplink.iot.devices.lightstrip.widget.IntRangePickerDialog$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IntRangePickerDialog.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J.\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/IntRangePickerDialog$a;", "", "", "minInt", "maxInt", "Lkotlin/Pair;", "initValues", "Lcom/tplink/iot/devices/lightstrip/widget/IntRangePickerDialog;", "a", "", "ARG_INT_END_INT", "Ljava/lang/String;", "ARG_INT_START_INT", "ARG_MAX_INT", "ARG_MIN_INT", "DEFAULT_MAX_INT", "I", "DEFAULT_MIN_INT", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final IntRangePickerDialog a(int minInt, int maxInt, Pair<Integer, Integer> initValues) {
            IntRangePickerDialog intRangePickerDialog = new IntRangePickerDialog();
            Bundle bundle = new Bundle();
            bundle.putInt("ArgMinInt", minInt);
            bundle.putInt("ArgMaxInt", maxInt);
            if (initValues != null) {
                bundle.putInt("ArgInitStartInt", initValues.getFirst().intValue());
                bundle.putInt("ArgInitEndInt", initValues.getSecond().intValue());
            }
            intRangePickerDialog.setArguments(bundle);
            return intRangePickerDialog;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: IntRangePickerDialog.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/IntRangePickerDialog$b;", "", "", "start", "end", "Lpf0/j;", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void b(int i11, int i12);
    }

    private final int Tc(int integer) {
        int iIndexOf = CollectionsKt___CollectionsKt.o0(Zc()).indexOf(Integer.valueOf(integer));
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        return 0;
    }

    private final int Uc(int value) {
        Integer num = (Integer) CollectionsKt___CollectionsKt.O(CollectionsKt___CollectionsKt.o0(Zc()), value);
        return num != null ? num.intValue() : this.mMinInt;
    }

    private final void Vc() {
        this.mMinInt = Math.max(0, this.mMinInt);
        int iMax = Math.max(0, this.mMaxInt);
        this.mMaxInt = iMax;
        if (this.mMinInt > iMax) {
            this.mMinInt = iMax;
        }
    }

    private final String[] Wc() {
        eg0.d dVarZc = Zc();
        ArrayList arrayList = new ArrayList(s.s(dVarZc, 10));
        Iterator<Integer> it = dVarZc.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((d0) it).nextInt()));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private final int Yc() {
        return Uc(getMBinding().f30860c.getValue());
    }

    private final eg0.d Zc() {
        Vc();
        return new eg0.d(this.mMinInt, this.mMaxInt);
    }

    private final int cd() {
        return Uc(getMBinding().f30861d.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(IntRangePickerDialog this$0, NumberPickerView numberPickerView, int i11, int i12) {
        j.h(this$0, "this$0");
        int iUc = this$0.Uc(i12);
        int iYc = this$0.Yc();
        if (iUc > iYc) {
            this$0.sd(iYc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(IntRangePickerDialog this$0, NumberPickerView numberPickerView, int i11, int i12) {
        j.h(this$0, "this$0");
        int iCd = this$0.cd();
        if (this$0.Uc(i12) < iCd) {
            this$0.qd(iCd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(IntRangePickerDialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(IntRangePickerDialog this$0, View view) {
        j.h(this$0, "this$0");
        int iYc = this$0.Yc();
        int iMin = Math.min(this$0.cd(), iYc);
        b bVar = this$0.mListener;
        if (bVar != null) {
            bVar.b(iMin, iYc);
        }
        this$0.dismissAllowingStateLoss();
    }

    private final void qd(int i11) {
        getMBinding().f30860c.setValue(Tc(i11));
    }

    private final void sd(int i11) {
        getMBinding().f30861d.setValue(Tc(i11));
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void _$_clearFindViewByIdCache() {
        this.f40643d.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f40643d;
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

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public int getLayoutId() {
        return R.layout.dialog_int_range_picker;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void initView() {
        getMBinding().f30861d.S(Wc());
        getMBinding().f30860c.S(Wc());
        getMBinding().f30861d.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.devices.lightstrip.widget.b
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView, int i11, int i12) {
                IntRangePickerDialog.gd(this.f40673a, numberPickerView, i11, i12);
            }
        });
        getMBinding().f30860c.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.devices.lightstrip.widget.c
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView, int i11, int i12) {
                IntRangePickerDialog.jd(this.f40674a, numberPickerView, i11, i12);
            }
        });
        getMBinding().f30858a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.widget.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntRangePickerDialog.kd(this.f40675a, view);
            }
        });
        getMBinding().f30859b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.widget.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntRangePickerDialog.pd(this.f40676a, view);
            }
        });
        Bundle arguments = getArguments();
        if (arguments != null) {
            sd(arguments.getInt("ArgInitStartInt", this.mMinInt));
            qd(arguments.getInt("ArgInitEndInt", this.mMaxInt));
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mMinInt = arguments.getInt("ArgMinInt", 0);
            this.mMaxInt = arguments.getInt("ArgMaxInt", 100);
        }
        Vc();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void rd(b listener) {
        j.h(listener, "listener");
        this.mListener = listener;
    }
}
