package bi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.hellotp.model.WanConnectionType;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;
import xn.b;

/* JADX INFO: compiled from: ManualSetupSingleChoiceListAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a<V extends xn.b> extends um.c<V> {
    public a(List<V> list) {
        super(list);
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = ((LayoutInflater) viewGroup.getContext().getSystemService("layout_inflater")).inflate(j.single_choice_checkbox_item_view, viewGroup, false);
        }
        TextView textView = (TextView) view.findViewById(i.item_title);
        TextView textView2 = (TextView) view.findViewById(i.item_subtext);
        V item = getItem(i11);
        textView.setText(item.getTitle());
        if ((item instanceof d) && ((d) item).b() == WanConnectionType.DHCP) {
            textView2.setVisibility(0);
            textView2.setText(p.text_recommended);
        } else {
            textView2.setVisibility(8);
        }
        if (i11 == getCount()) {
            view.findViewById(i.divider).setVisibility(8);
        }
        return view;
    }
}
