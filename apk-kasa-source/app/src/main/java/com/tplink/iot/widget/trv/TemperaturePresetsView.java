package com.tplink.iot.widget.trv;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: TemperaturePresetsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\rB\u001f\b\u0007\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u001e\u0010\u000b\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\u0004R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/widget/trv/TemperaturePresetsView;", "Landroid/widget/RadioGroup;", "Lcom/tplink/iot/widget/trv/TemperaturePresetsView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "setOnPresetItemCheckListener", "", "", "dataList", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "tempUnit", "setPresets", "c", "a", "Lcom/tplink/iot/widget/trv/TemperaturePresetsView$a;", "mOnPresetItemCheckListener", "", "Landroid/widget/RadioButton;", "b", "Ljava/util/List;", "mRadioButtonList", "I", "mCurrentCheckedId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TemperaturePresetsView extends RadioGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private a mOnPresetItemCheckListener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<RadioButton> mRadioButtonList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mCurrentCheckedId;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f63783d;

    /* JADX INFO: compiled from: TemperaturePresetsView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/widget/trv/TemperaturePresetsView$a;", "", "", EnumAutoLightControlType.TYPE_PRESET, "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i11);
    }

    public TemperaturePresetsView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TemperaturePresetsView this$0, RadioGroup radioGroup, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i11 == -1 || this$0.mCurrentCheckedId == -1) {
            if (this$0.mCurrentCheckedId == -1) {
                this$0.mCurrentCheckedId = 0;
                return;
            }
            return;
        }
        try {
            RadioButton radioButton = (RadioButton) this$0.findViewById(i11);
            if (radioButton == null || radioButton.getTag() == null) {
                return;
            }
            Object tag = radioButton.getTag();
            kotlin.jvm.internal.j.f(tag, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) tag).intValue();
            this$0.mCurrentCheckedId = i11;
            a aVar = this$0.mOnPresetItemCheckListener;
            if (aVar != null) {
                aVar.a(iIntValue);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public final void c() {
        if (this.mCurrentCheckedId == -1) {
            return;
        }
        this.mCurrentCheckedId = -1;
        check(-1);
    }

    public final void setOnPresetItemCheckListener(a aVar) {
        this.mOnPresetItemCheckListener = aVar;
    }

    public final void setPresets(List<Integer> list, EnumTemperatureUnit tempUnit) {
        kotlin.jvm.internal.j.h(tempUnit, "tempUnit");
        removeAllViews();
        this.mRadioButtonList.clear();
        List<Integer> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            setPadding(0, 0, 0, 0);
            return;
        }
        setPadding(0, com.tplink.libbaseui.base.utils.e.a(getContext(), 20.0f), 0, 0);
        Iterator it = CollectionsKt___CollectionsKt.g0(list).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.view_radio_brightness_preset_horizonal_item, (ViewGroup) null);
            kotlin.jvm.internal.j.f(viewInflate, "null cannot be cast to non-null type android.widget.RadioButton");
            RadioButton radioButton = (RadioButton) viewInflate;
            radioButton.setText(tr.a.d(iIntValue, tempUnit));
            radioButton.setTag(Integer.valueOf(iIntValue));
            addView(radioButton);
            ViewGroup.LayoutParams layoutParams = radioButton.getLayoutParams();
            kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type android.widget.RadioGroup.LayoutParams");
            RadioGroup.LayoutParams layoutParams2 = (RadioGroup.LayoutParams) layoutParams;
            layoutParams2.leftMargin = com.tplink.libbaseui.base.utils.e.a(getContext(), 12.0f);
            radioButton.setLayoutParams(layoutParams2);
            this.mRadioButtonList.add(radioButton);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemperaturePresetsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63783d = new LinkedHashMap();
        this.mRadioButtonList = new ArrayList();
        setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.tplink.iot.widget.trv.t
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                TemperaturePresetsView.b(this.f63881a, radioGroup, i11);
            }
        });
    }

    public /* synthetic */ TemperaturePresetsView(Context context, AttributeSet attributeSet, int i11, kotlin.jvm.internal.f fVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
