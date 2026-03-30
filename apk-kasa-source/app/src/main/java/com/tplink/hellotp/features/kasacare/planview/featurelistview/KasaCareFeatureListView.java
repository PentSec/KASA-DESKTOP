package com.tplink.hellotp.features.kasacare.planview.featurelistview;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import com.tplink.hellotp.features.kasacare.KasaCareFeatureComparator;
import com.tplink.hellotp.features.kasacare.h;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.hellotp.util.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import oh.a;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class KasaCareFeatureListView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    RecyclerView f17911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<KasaCareFeature> f17912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f17913c;

    public KasaCareFeatureListView(Context context) {
        super(context);
    }

    private String A(KasaCareFeature kasaCareFeature) {
        int iB = B(kasaCareFeature.getLocKey());
        return iB != 0 ? getResources().getString(iB) : kasaCareFeature.getTitle();
    }

    private int B(String str) {
        return w.a(getContext(), str);
    }

    private a E(KasaCareFeature kasaCareFeature) {
        return new a(A(kasaCareFeature), y(kasaCareFeature.getKey()), w(kasaCareFeature));
    }

    private List<a> getViewModes() {
        ArrayList arrayList = new ArrayList();
        List<KasaCareFeature> list = this.f17912b;
        if (list == null) {
            return arrayList;
        }
        Iterator<KasaCareFeature> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(E(it.next()));
        }
        return arrayList;
    }

    @Nullable
    private String w(KasaCareFeature kasaCareFeature) {
        int iB = B(kasaCareFeature.getDescLocKey());
        return iB != 0 ? getResources().getString(iB) : kasaCareFeature.getDesc();
    }

    private String y(String str) {
        return this.f17913c.e() + MqttTopic.TOPIC_LEVEL_SEPARATOR + str + ".png";
    }

    public void G(List<KasaCareFeature> list, Boolean bool) {
        this.f17912b = list;
        Collections.sort(list, new KasaCareFeatureComparator());
        KasaCareFeatureListAdapter kasaCareFeatureListAdapter = new KasaCareFeatureListAdapter(getViewModes(), bool.booleanValue());
        this.f17911a.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f17911a.setAdapter(kasaCareFeatureListAdapter);
        if (bool.booleanValue()) {
            return;
        }
        this.f17911a.addItemDecoration(new DividerItemDecoration(getContext(), 1, u7.h.list_divider_with_margin_20));
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f17913c = (h) i.u().h().get(h.class);
        this.f17911a = (RecyclerView) findViewById(u7.i.feature_list);
    }

    public KasaCareFeatureListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KasaCareFeatureListView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
