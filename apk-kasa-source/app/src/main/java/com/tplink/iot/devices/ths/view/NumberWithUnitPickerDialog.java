package com.tplink.iot.devices.ths.view;

import android.view.View;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.databinding.NumberWithUnitPickerBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: NumberWithUnitPickerDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0013B'\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b-\u0010.J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J&\u0010\r\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bJ\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0016\u0010\u001c\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/tplink/iot/devices/ths/view/NumberWithUnitPickerDialog;", "Lcom/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog;", "Lcom/tplink/iot/databinding/NumberWithUnitPickerBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "initView", "minValue", "maxValue", "value", "", "unit", "Rc", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "a", "I", "mMinValue", "b", "mMaxValue", "c", "mValue", "d", "Ljava/lang/String;", "mUnit", "Lcom/tplink/iot/devices/ths/view/NumberWithUnitPickerDialog$a;", "e", "Lcom/tplink/iot/devices/ths/view/NumberWithUnitPickerDialog$a;", "getSaveListener", "()Lcom/tplink/iot/devices/ths/view/NumberWithUnitPickerDialog$a;", "Pc", "(Lcom/tplink/iot/devices/ths/view/NumberWithUnitPickerDialog$a;)V", "saveListener", "", "f", "[Ljava/lang/String;", "Jc", "()[Ljava/lang/String;", "Lc", "([Ljava/lang/String;)V", "displayedValues", "<init>", "(IIILjava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NumberWithUnitPickerDialog extends BaseBottomSheetDialog<NumberWithUnitPickerBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mMinValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mMaxValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mUnit;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private a saveListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public String[] displayedValues;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f41284g;

    /* JADX INFO: compiled from: NumberWithUnitPickerDialog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/devices/ths/view/NumberWithUnitPickerDialog$a;", "", "", "number", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i11);
    }

    public NumberWithUnitPickerDialog(int i11, int i12, int i13, String unit) {
        kotlin.jvm.internal.j.h(unit, "unit");
        this.f41284g = new LinkedHashMap();
        this.mMinValue = i11;
        this.mMaxValue = i12;
        this.mValue = i13;
        this.mUnit = unit;
    }

    public final String[] Jc() {
        String[] strArr = this.displayedValues;
        if (strArr != null) {
            return strArr;
        }
        kotlin.jvm.internal.j.y("displayedValues");
        return null;
    }

    public final void Lc(String[] strArr) {
        kotlin.jvm.internal.j.h(strArr, "<set-?>");
        this.displayedValues = strArr;
    }

    public final void Pc(a aVar) {
        this.saveListener = aVar;
    }

    public final void Rc(int i11, int i12, int i13, String unit) {
        kotlin.jvm.internal.j.h(unit, "unit");
        this.mMinValue = i11;
        this.mMaxValue = i12;
        this.mValue = i13;
        this.mUnit = unit;
        int i14 = (i12 - i11) + 1;
        String[] strArr = new String[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            int i16 = this.mMinValue + i15;
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            strArr[i15] = str;
        }
        Lc(strArr);
        NumberWithUnitPickerBinding mBinding = getMBinding();
        mBinding.f38568a.S(Jc());
        NumberPickerView numberPickerView = mBinding.f38568a;
        String[] strArrJc = Jc();
        kotlin.jvm.internal.p pVar2 = kotlin.jvm.internal.p.f81172a;
        String str2 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(this.mValue)}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        numberPickerView.setValue(kotlin.collections.m.y(strArrJc, str2));
        mBinding.f38572e.setText(this.mUnit);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void _$_clearFindViewByIdCache() {
        this.f41284g.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f41284g;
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
        return R.layout.number_with_unit_picker;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(false).noDim(false).skipCollapsed(true).topRoundCorner(false).cancelable(false);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void initView() {
        Rc(this.mMinValue, this.mMaxValue, this.mValue, this.mUnit);
        NumberWithUnitPickerBinding mBinding = getMBinding();
        mBinding.f38570c.setOnClickListener(this);
        mBinding.f38571d.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_cancel) {
            dismiss();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_done) {
            a aVar = this.saveListener;
            if (aVar != null) {
                aVar.a(Integer.parseInt(Jc()[getMBinding().f38568a.getValue()]));
            }
            dismiss();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
