package com.tplink.hellotp.features.clientlist.smartrouter;

import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.features.clientlist.smartrouter.itemview.SRClientItemView;
import com.tplink.hellotp.features.clientlist.smartrouter.itemview.SRClientItemViewModel;
import java.util.List;
import u7.i;

/* JADX INFO: compiled from: SRClientListAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ka.a<SRClientItemViewModel> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f12365c;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.clientlist.smartrouter.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SRClientListAdapter.java */
    class ViewOnClickListenerC0243a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f12366a;

        ViewOnClickListenerC0243a(int i11) {
            this.f12366a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a.this.f12365c != null) {
                a.this.f12365c.J5(this.f12366a);
            }
        }
    }

    /* JADX INFO: compiled from: SRClientListAdapter.java */
    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f12368a;

        b(int i11) {
            this.f12368a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a.this.f12365c != null) {
                a.this.f12365c.db(this.f12368a);
            }
        }
    }

    /* JADX INFO: compiled from: SRClientListAdapter.java */
    interface c {
        void J5(int i11);

        void db(int i11);
    }

    public a(int i11, List<SRClientItemViewModel> list, c cVar) {
        super(i11, list);
        this.f12365c = cVar;
    }

    @Override // ka.a, android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i11, view, viewGroup);
        if (view2 instanceof SRClientItemView) {
            ((SRClientItemView) view2).a((SRClientItemViewModel) this.f80710b.get(i11));
        }
        if (i11 == this.f80710b.size() - 1) {
            view2.findViewById(i.divider).setVisibility(8);
        }
        view2.findViewById(i.client_item_action_view).setOnClickListener(new ViewOnClickListenerC0243a(i11));
        view2.setOnClickListener(new b(i11));
        return view2;
    }
}
