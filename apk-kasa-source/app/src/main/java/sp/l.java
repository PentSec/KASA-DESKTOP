package sp;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.smart.common.SmartLog;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.view.smart.utils.d;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: SmartHistoryAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
public class l extends BaseExpandableListAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FragmentActivity f89386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SmartActionViewModel f89387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<b> f89388c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<List<SmartLog>> f89389d = new ArrayList();

    /* JADX INFO: compiled from: SmartHistoryAdapter.java */
    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RelativeLayout f89390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f89391b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f89392c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private TextView f89393d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private TextView f89394e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f89395f;

        a(View view) {
            this.f89395f = n00.a.d(l.this.f89386a);
            this.f89390a = (RelativeLayout) view.findViewById(R.id.rl_history_action_item);
            this.f89391b = (TextView) view.findViewById(R.id.tv_action_time);
            this.f89392c = (ImageView) view.findViewById(R.id.iv_action_warning);
            this.f89393d = (TextView) view.findViewById(R.id.tv_smart_log_name_text);
            this.f89394e = (TextView) view.findViewById(R.id.tv_smart_log_group_title);
            if (com.tplink.libbaseui.base.core.m.i()) {
                this.f89394e.setBackgroundColor(ContextCompat.getColor(this.f89394e.getContext(), R.color.kasa_common_background));
            }
        }

        public void b(b bVar) {
            boolean z11 = bVar.a() == 1;
            this.f89390a.setVisibility(z11 ? 0 : 8);
            this.f89394e.setVisibility(z11 ? 8 : 0);
            c(z11);
            if (!z11) {
                this.f89394e.setText(bVar.c());
                return;
            }
            SmartLog smartLogB = bVar.b();
            this.f89391b.setText(l.this.g(smartLogB));
            Drawable drawable = ContextCompat.getDrawable(l.this.f89386a, R.mipmap.arrow_down_gray);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            if (this.f89395f) {
                this.f89393d.setGravity(5);
                this.f89393d.setCompoundDrawables(drawable, null, null, null);
            }
            this.f89393d.setText(l.this.f89387b.k0(smartLogB.getSmartName(), smartLogB.getSmartId()));
            this.f89392c.setVisibility(bVar.d() ? 8 : 0);
        }

        void c(boolean z11) {
            this.f89393d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, z11 ? ContextCompat.getDrawable(l.this.f89386a, R.mipmap.arrow_down_gray) : null, (Drawable) null);
        }
    }

    /* JADX INFO: compiled from: SmartHistoryAdapter.java */
    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f89402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f89403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f89404c;

        c(View view) {
            this.f89404c = n00.a.d(l.this.f89386a);
            this.f89402a = (ImageView) view.findViewById(R.id.iv_action_warning);
            this.f89403b = (TextView) view.findViewById(R.id.tv_log_item_text);
        }

        private String b(@NonNull SmartThingAction smartThingAction) {
            return l.this.f89387b.q0(smartThingAction, new d.a().f(true).d(true));
        }

        public void a(SmartLog smartLog) {
            if (smartLog.getActionSetting() != null) {
                if (this.f89404c) {
                    this.f89403b.setGravity(5);
                }
                this.f89403b.setText(smartLog.getActionSetting().getThing() != null ? b(smartLog.getActionSetting().getThing()) : l.this.f89387b.e0(smartLog.getActionSetting().getSmart()));
            } else {
                this.f89403b.setText("");
            }
            this.f89402a.setVisibility(smartLog.getCode() == 0 ? 4 : 0);
        }
    }

    public l(FragmentActivity fragmentActivity) {
        this.f89386a = fragmentActivity;
        this.f89387b = (SmartActionViewModel) ViewModelProviders.of(fragmentActivity).get(SmartActionViewModel.class);
    }

    private String f(SmartLog smartLog) {
        return smartLog.getTriggerId() + smartLog.getSmartId() + smartLog.getTriggerCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String g(SmartLog smartLog) {
        return y.a(this.f89386a, y.o(Long.parseLong(smartLog.getTimestamp())));
    }

    private void h(int i11, int i12, boolean z11, View view) {
        int i13;
        int i14;
        if (i11 <= 0 || !this.f89388c.get(i11 - 1).e()) {
            if (i11 != this.f89388c.size() - 1 && ((i13 = i11 + 1) >= this.f89388c.size() || !this.f89388c.get(i13).e())) {
                com.tplink.libbaseui.base.utils.d.f(view);
                return;
            } else if (z11) {
                com.tplink.libbaseui.base.utils.d.c(view);
                return;
            } else {
                com.tplink.libbaseui.base.utils.d.f(view);
                return;
            }
        }
        if (i11 != this.f89388c.size() - 1 && ((i14 = i11 + 1) >= this.f89388c.size() || !this.f89388c.get(i14).e())) {
            com.tplink.libbaseui.base.utils.d.f(view);
        } else if (z11) {
            com.tplink.libbaseui.base.utils.d.c(view);
        } else {
            com.tplink.libbaseui.base.utils.d.f(view);
        }
    }

    private void j(int i11, boolean z11, @NonNull View view) {
        int i12;
        int i13;
        if (i11 <= 0 || !this.f89388c.get(i11 - 1).e()) {
            if (i11 != this.f89388c.size() - 1 && ((i12 = i11 + 1) >= this.f89388c.size() || !this.f89388c.get(i12).e())) {
                com.tplink.libbaseui.base.utils.d.f(view);
                return;
            } else if (z11) {
                com.tplink.libbaseui.base.utils.d.f(view);
                return;
            } else {
                com.tplink.libbaseui.base.utils.d.c(view);
                return;
            }
        }
        if (i11 != this.f89388c.size() - 1 && ((i13 = i11 + 1) >= this.f89388c.size() || !this.f89388c.get(i13).e())) {
            com.tplink.libbaseui.base.utils.d.j(view);
        } else if (z11) {
            com.tplink.libbaseui.base.utils.d.j(view);
        } else {
            com.tplink.libbaseui.base.utils.d.h(view);
        }
    }

    @Override // android.widget.ExpandableListAdapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public SmartLog getChild(int i11, int i12) {
        return this.f89389d.get(i11).get(i12);
    }

    @Override // android.widget.ExpandableListAdapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b getGroup(int i11) {
        return this.f89388c.get(i11);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i11, int i12) {
        return i12;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i11, int i12, boolean z11, View view, ViewGroup viewGroup) {
        c cVar;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_smart_action_history_sub, viewGroup, false);
            cVar = new c(view);
            view.setTag(cVar);
        } else {
            cVar = (c) view.getTag();
        }
        cVar.a(this.f89389d.get(i11).get(i12));
        h(i11, i12, z11, view);
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i11) {
        return this.f89389d.get(i11).size();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f89388c.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i11) {
        return i11;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i11, boolean z11, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_smart_action_history, viewGroup, false);
            aVar = new a(view);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        aVar.b(this.f89388c.get(i11));
        j(i11, z11, aVar.f89390a);
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return true;
    }

    public void i(List<SmartLog> list) {
        boolean z11;
        this.f89388c.clear();
        this.f89389d = new ArrayList();
        if (list == null) {
            notifyDataSetChanged();
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(16);
        for (SmartLog smartLog : list) {
            String strF = f(smartLog);
            if (linkedHashMap.get(strF) == null) {
                linkedHashMap.put(strF, new ArrayList());
            }
            List list2 = (List) linkedHashMap.get(strF);
            Objects.requireNonNull(list2);
            list2.add(smartLog);
        }
        Iterator it = linkedHashMap.keySet().iterator();
        String str = "";
        while (it.hasNext()) {
            List<SmartLog> list3 = (List) linkedHashMap.get((String) it.next());
            if (list3 != null && !list3.isEmpty()) {
                String strJ = y.j(Long.parseLong(list3.get(0).getTimestamp()));
                if (!str.equals(strJ)) {
                    this.f89388c.add(new b(strJ));
                    this.f89389d.add(new ArrayList());
                    str = strJ;
                }
                Iterator<SmartLog> it2 = list3.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (it2.next().getCode() != 0) {
                            z11 = false;
                            break;
                        }
                    } else {
                        z11 = true;
                        break;
                    }
                }
                this.f89388c.add(new b(list3.get(0), z11));
                this.f89389d.add(list3);
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i11, int i12) {
        return false;
    }

    /* JADX INFO: compiled from: SmartHistoryAdapter.java */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f89397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SmartLog f89398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f89399c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f89400d;

        b(String str) {
            this.f89397a = str;
        }

        int a() {
            return this.f89399c;
        }

        SmartLog b() {
            return this.f89398b;
        }

        String c() {
            return this.f89397a;
        }

        public boolean d() {
            return this.f89400d;
        }

        public boolean e() {
            return this.f89399c == 0;
        }

        b(SmartLog smartLog, boolean z11) {
            this.f89398b = smartLog;
            this.f89400d = z11;
        }
    }
}
