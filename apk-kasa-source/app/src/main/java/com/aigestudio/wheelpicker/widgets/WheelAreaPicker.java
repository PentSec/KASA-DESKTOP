package com.aigestudio.wheelpicker.widgets;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.aigestudio.wheelpicker.WheelPicker;
import com.aigestudio.wheelpicker.model.City;
import com.aigestudio.wheelpicker.model.Province;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class WheelAreaPicker extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Province> f2216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<City> f2217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f2218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f2219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AssetManager f2220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinearLayout.LayoutParams f2221g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WheelPicker f2222i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WheelPicker f2223k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private WheelPicker f2224o;

    class a implements WheelPicker.a {
        a() {
        }

        @Override // com.aigestudio.wheelpicker.WheelPicker.a
        public void a(WheelPicker wheelPicker, Object obj, int i11) {
            WheelAreaPicker wheelAreaPicker = WheelAreaPicker.this;
            wheelAreaPicker.f2217c = ((Province) wheelAreaPicker.f2216b.get(i11)).getCity();
            WheelAreaPicker.this.setCityAndAreaData(i11);
        }
    }

    class b implements WheelPicker.a {
        b() {
        }

        @Override // com.aigestudio.wheelpicker.WheelPicker.a
        public void a(WheelPicker wheelPicker, Object obj, int i11) {
            WheelAreaPicker.this.f2224o.setData(((City) WheelAreaPicker.this.f2217c.get(i11)).getArea());
        }
    }

    public WheelAreaPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        i();
        j(context);
        this.f2216b = h(this.f2220f);
        l();
        f();
    }

    private void f() {
        this.f2222i.setOnItemSelectedListener(new a());
        this.f2223k.setOnItemSelectedListener(new b());
    }

    private int g(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private List<Province> h(AssetManager assetManager) {
        Exception e11;
        List<Province> list;
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(assetManager.open("RegionJsonData.dat"));
            list = (List) objectInputStream.readObject();
            try {
                objectInputStream.close();
            } catch (Exception e12) {
                e11 = e12;
                e11.printStackTrace();
            }
        } catch (Exception e13) {
            e11 = e13;
            list = null;
        }
        return list;
    }

    private void i() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        this.f2221g = layoutParams;
        layoutParams.setMargins(5, 5, 5, 5);
        this.f2221g.width = 0;
    }

    private void j(Context context) {
        setOrientation(0);
        this.f2215a = context;
        this.f2220f = context.getAssets();
        this.f2218d = new ArrayList();
        this.f2219e = new ArrayList();
        this.f2222i = new WheelPicker(context);
        this.f2223k = new WheelPicker(context);
        this.f2224o = new WheelPicker(context);
        k(this.f2222i, 1.0f);
        k(this.f2223k, 1.5f);
        k(this.f2224o, 1.5f);
    }

    private void k(WheelPicker wheelPicker, float f11) {
        this.f2221g.weight = f11;
        wheelPicker.setItemTextSize(g(this.f2215a, 18.0f));
        wheelPicker.setSelectedItemTextColor(Color.parseColor("#353535"));
        wheelPicker.setCurved(true);
        wheelPicker.setLayoutParams(this.f2221g);
        addView(wheelPicker);
    }

    private void l() {
        Iterator<Province> it = this.f2216b.iterator();
        while (it.hasNext()) {
            this.f2218d.add(it.next().getName());
        }
        this.f2222i.setData(this.f2218d);
        setCityAndAreaData(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCityAndAreaData(int i11) {
        this.f2217c = this.f2216b.get(i11).getCity();
        this.f2219e.clear();
        Iterator<City> it = this.f2217c.iterator();
        while (it.hasNext()) {
            this.f2219e.add(it.next().getName());
        }
        this.f2223k.setData(this.f2219e);
        this.f2223k.setSelectedItemPosition(0);
        this.f2224o.setData(this.f2217c.get(0).getArea());
        this.f2224o.setSelectedItemPosition(0);
    }

    public String getArea() {
        return this.f2217c.get(this.f2223k.getCurrentItemPosition()).getArea().get(this.f2224o.getCurrentItemPosition());
    }

    public String getCity() {
        return this.f2217c.get(this.f2223k.getCurrentItemPosition()).getName();
    }

    public String getProvince() {
        return this.f2216b.get(this.f2222i.getCurrentItemPosition()).getName();
    }
}
