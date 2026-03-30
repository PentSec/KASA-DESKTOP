package la;

import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.features.clientlist.smartrouter.itemview.SRBlockedClientItemView;
import java.util.List;
import u7.i;

/* JADX INFO: compiled from: SRBlockedClientListAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ka.a<ma.a> {
    public a(int i11, List<ma.a> list) {
        super(i11, list);
    }

    @Override // ka.a, android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i11, view, viewGroup);
        if (view2 instanceof SRBlockedClientItemView) {
            ((SRBlockedClientItemView) view2).a((ma.a) this.f80710b.get(i11));
        }
        if (i11 == this.f80710b.size() - 1) {
            view2.findViewById(i.divider).setVisibility(8);
        }
        return view2;
    }
}
