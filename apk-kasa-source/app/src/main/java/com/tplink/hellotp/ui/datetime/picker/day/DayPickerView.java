package com.tplink.hellotp.ui.datetime.picker.day;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.b;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.date.DayOfWeek;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class DayPickerView extends LinearLayout implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f22469c = "DayPickerView";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<Integer, DayOfWeek> f22470d = new LinkedHashMap<Integer, DayOfWeek>() { // from class: com.tplink.hellotp.ui.datetime.picker.day.DayPickerView.1
        {
            put(Integer.valueOf(u7.i.button_sunday), DayOfWeek.SUNDAY);
            put(Integer.valueOf(u7.i.button_monday), DayOfWeek.MONDAY);
            put(Integer.valueOf(u7.i.button_tuesday), DayOfWeek.TUESDAY);
            put(Integer.valueOf(u7.i.button_wednesday), DayOfWeek.WEDNESDAY);
            put(Integer.valueOf(u7.i.button_thursday), DayOfWeek.THURSDAY);
            put(Integer.valueOf(u7.i.button_friday), DayOfWeek.FRIDAY);
            put(Integer.valueOf(u7.i.button_saturday), DayOfWeek.SATURDAY);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<DayOfWeek, Integer> f22471e = new LinkedHashMap<DayOfWeek, Integer>() { // from class: com.tplink.hellotp.ui.datetime.picker.day.DayPickerView.2
        {
            put(DayOfWeek.SUNDAY, Integer.valueOf(u7.i.button_sunday));
            put(DayOfWeek.MONDAY, Integer.valueOf(u7.i.button_monday));
            put(DayOfWeek.TUESDAY, Integer.valueOf(u7.i.button_tuesday));
            put(DayOfWeek.WEDNESDAY, Integer.valueOf(u7.i.button_wednesday));
            put(DayOfWeek.THURSDAY, Integer.valueOf(u7.i.button_thursday));
            put(DayOfWeek.FRIDAY, Integer.valueOf(u7.i.button_friday));
            put(DayOfWeek.SATURDAY, Integer.valueOf(u7.i.button_saturday));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f22472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f22473b;

    public DayPickerView(Context context) {
        super(context);
    }

    @NonNull
    public List<DayOfWeek> getSelectedDays() {
        List<Integer> listD = this.f22473b.d();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < listD.size(); i11++) {
            DayOfWeek dayOfWeek = f22470d.get(Integer.valueOf(listD.get(i11).intValue()));
            if (dayOfWeek != null) {
                arrayList.add(dayOfWeek);
            }
        }
        return arrayList;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        b bVar = new b((ViewGroup) findViewById(u7.i.view_day_container));
        this.f22473b = bVar;
        bVar.e(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDaySelected(Checkable checkable, boolean z11, boolean z12) {
        this.f22473b.g((View) checkable, z11, z12);
    }

    public void setOnCheckedChangeListener(i iVar) {
        this.f22472a = iVar;
    }

    public void setSelectedDays(@Nullable List<DayOfWeek> list) {
        this.f22473b.b(true);
        if (list == null) {
            return;
        }
        Iterator<DayOfWeek> it = list.iterator();
        while (it.hasNext()) {
            Integer num = f22471e.get(it.next());
            if (num != null) {
                this.f22473b.f(this, num.intValue(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.i
    public void v9(Checkable checkable, boolean z11) {
        View view = (View) checkable;
        r.a(f22469c, "viewId = " + view.getId() + " checked = " + z11);
        DayOfWeek dayOfWeek = f22470d.get(Integer.valueOf(view.getId()));
        if (dayOfWeek != null) {
            view.setContentDescription(dayOfWeek.getDescription());
        }
        i iVar = this.f22472a;
        if (iVar != null) {
            iVar.v9(checkable, z11);
        }
    }

    public DayPickerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DayPickerView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
