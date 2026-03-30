package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class BulbPresetsView2 extends RadioGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f64415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<RadioButton> f64416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64417c;

    class a implements RadioGroup.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i11) {
            if (BulbPresetsView2.this.f64415a == null || i11 == -1 || BulbPresetsView2.this.f64417c == -1) {
                if (BulbPresetsView2.this.f64417c == -1) {
                    BulbPresetsView2.this.f64417c = 0;
                    return;
                }
                return;
            }
            try {
                RadioButton radioButton = (RadioButton) BulbPresetsView2.this.findViewById(i11);
                if (radioButton == null || radioButton.getTag() == null) {
                    return;
                }
                int iIntValue = ((Integer) radioButton.getTag()).intValue();
                BulbPresetsView2.this.f64417c = i11;
                BulbPresetsView2.this.f64415a.a(iIntValue);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    class b implements Comparator<Integer> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Integer num, Integer num2) {
            return num2.intValue() - num.intValue();
        }
    }

    public interface c {
        void a(int i11);
    }

    public BulbPresetsView2(Context context) {
        this(context, null);
    }

    private List<Integer> e(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Collections.sort(arrayList);
        return arrayList;
    }

    private List<Integer> f(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Collections.sort(arrayList, new b());
        return arrayList;
    }

    public void d() {
        if (this.f64417c == -1) {
            return;
        }
        this.f64417c = -1;
        check(-1);
    }

    public void setDefaultPresets() {
        setPresets(Arrays.asList(1, 25, 50, 75, 100));
    }

    public void setOnPresetItemCheckListener(c cVar) {
        this.f64415a = cVar;
    }

    public void setPresets(List<Integer> list) {
        removeAllViews();
        this.f64416b.clear();
        if (list == null || list.isEmpty()) {
            setPadding(0, 0, 0, 0);
            return;
        }
        setPadding(0, com.tplink.libbaseui.base.utils.e.a(getContext(), 20.0f), 0, 0);
        if (getOrientation() == 1) {
            Iterator<Integer> it = f(list).iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                RadioButton radioButton = (RadioButton) LayoutInflater.from(getContext()).inflate(rz.g.view_radio_preset_item, (ViewGroup) null);
                radioButton.setText(String.format("%d%%", Integer.valueOf(iIntValue)));
                radioButton.setTag(Integer.valueOf(iIntValue));
                addView(radioButton);
                RadioGroup.LayoutParams layoutParams = (RadioGroup.LayoutParams) radioButton.getLayoutParams();
                layoutParams.bottomMargin = com.tplink.libbaseui.base.utils.e.a(getContext(), 12.0f);
                radioButton.setLayoutParams(layoutParams);
                this.f64416b.add(radioButton);
            }
            return;
        }
        List<Integer> listE = e(list);
        int iA = com.tplink.libbaseui.base.utils.e.a(getContext(), 6.0f);
        Iterator<Integer> it2 = listE.iterator();
        while (it2.hasNext()) {
            int iIntValue2 = it2.next().intValue();
            RadioButton radioButton2 = (RadioButton) LayoutInflater.from(getContext()).inflate(rz.g.view_radio_brightness_preset_horizonal_item_kasa_style, (ViewGroup) null);
            radioButton2.setText(String.format("%d%%", Integer.valueOf(iIntValue2)));
            radioButton2.setTag(Integer.valueOf(iIntValue2));
            addView(radioButton2);
            RadioGroup.LayoutParams layoutParams2 = (RadioGroup.LayoutParams) radioButton2.getLayoutParams();
            layoutParams2.leftMargin = iA;
            layoutParams2.rightMargin = iA;
            radioButton2.setLayoutParams(layoutParams2);
            this.f64416b.add(radioButton2);
        }
    }

    public BulbPresetsView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64416b = new ArrayList();
        this.f64417c = 0;
        setOnCheckedChangeListener(new a());
    }
}
