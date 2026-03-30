package com.tplink.hellotp.features.rules.rulelist.ruletype;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import com.tplink.hellotp.features.rules.RouterRuleType;
import java.util.ArrayList;
import java.util.List;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class RuleTypeListView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ListView f20503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.tplink.hellotp.features.rules.rulelist.ruletype.a f20504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<RuleTypeItemViewModel> f20505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f20506d;

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            if (RuleTypeListView.this.f20506d != null) {
                RuleTypeListView.this.f20506d.a(((RuleTypeItemViewModel) RuleTypeListView.this.f20505c.get(i11)).b());
            }
        }
    }

    public interface b {
        void a(RouterRuleType routerRuleType);
    }

    public RuleTypeListView(Context context) {
        super(context);
    }

    protected List<RuleTypeItemViewModel> c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(RuleTypeItemViewModel.a(RouterRuleType.SCENE_RULE));
        arrayList.add(RuleTypeItemViewModel.a(RouterRuleType.CONTROL_LIGHTING_RULE));
        arrayList.add(RuleTypeItemViewModel.a(RouterRuleType.TIMER_RULE));
        return arrayList;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20503a = (ListView) findViewById(i.smart_action_list);
        this.f20505c = c();
        com.tplink.hellotp.features.rules.rulelist.ruletype.a aVar = new com.tplink.hellotp.features.rules.rulelist.ruletype.a(this.f20505c, getContext());
        this.f20504b = aVar;
        this.f20503a.setAdapter((ListAdapter) aVar);
        this.f20503a.setOnItemClickListener(new a());
    }

    public void setIRuleTypeList(b bVar) {
        this.f20506d = bVar;
    }

    public RuleTypeListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RuleTypeListView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
