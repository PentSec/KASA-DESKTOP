package zs;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.iot.adapter.home.HomeFamilySelectBean;
import com.tplink.iot.kasahome.adapter.KasaHomeFamilySelectMenuAdapter;
import com.tplink.kasa_android.R;
import java.util.List;

/* JADX INFO: compiled from: KasaHomePopupMenu.java */
/* JADX INFO: loaded from: classes4.dex */
public class e extends PopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f93998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f93999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f94000c;

    /* JADX INFO: compiled from: KasaHomePopupMenu.java */
    class a implements KasaHomeFamilySelectMenuAdapter.b {
        a() {
        }

        @Override // com.tplink.iot.kasahome.adapter.KasaHomeFamilySelectMenuAdapter.b
        public void c(View view, int i11) {
            e.this.dismiss();
            if (e.this.f94000c != null) {
                e.this.f94000c.a(view, i11);
            }
            e.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: KasaHomePopupMenu.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (e.this.f94000c != null) {
                e.this.f94000c.b(view);
            }
            e.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: KasaHomePopupMenu.java */
    public interface c {
        void a(View view, int i11);

        void b(View view);
    }

    public e(Activity activity, List<HomeFamilySelectBean> list) {
        super(activity);
        this.f93998a = activity;
        d(activity, list);
    }

    private int[] b(View view, View view2) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int height = view.getHeight();
        int i11 = this.f93998a.getResources().getDisplayMetrics().heightPixels;
        int i12 = this.f93998a.getResources().getDisplayMetrics().widthPixels;
        view2.measure(0, 0);
        int measuredHeight = view2.getMeasuredHeight();
        int measuredWidth = view2.getMeasuredWidth();
        int height2 = (i11 - iArr2[1]) - view.getHeight();
        boolean z11 = (i11 - iArr2[1]) - height < measuredHeight;
        int width = (i12 - iArr2[0]) - view.getWidth();
        int i13 = iArr2[0];
        if (width <= i13) {
            iArr[0] = (i12 - measuredWidth) - ((i12 - i13) - view.getWidth());
        } else {
            iArr[0] = i13;
        }
        if (z11) {
            iArr[1] = (iArr2[1] - measuredHeight) - height2;
        } else {
            iArr[1] = iArr2[1] + height;
        }
        return iArr;
    }

    private void d(Activity activity, List<HomeFamilySelectBean> list) {
        LayoutInflater layoutInflater = (LayoutInflater) activity.getSystemService("layout_inflater");
        if (layoutInflater == null) {
            return;
        }
        View viewInflate = layoutInflater.inflate(R.layout.kasa_home_pop_view_layout, (ViewGroup) null);
        this.f93999b = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.layout_home_setting);
        RecyclerView recyclerView = (RecyclerView) this.f93999b.findViewById(R.id.recycle_view);
        KasaHomeFamilySelectMenuAdapter kasaHomeFamilySelectMenuAdapter = new KasaHomeFamilySelectMenuAdapter(activity, list);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));
        recyclerView.setAdapter(kasaHomeFamilySelectMenuAdapter);
        setContentView(this.f93999b);
        setWidth(e(activity, list));
        if (list.size() >= 4.0f) {
            setHeight(c(activity, 225.0f));
        } else {
            setHeight(-2);
        }
        setFocusable(true);
        setTouchable(true);
        setOutsideTouchable(true);
        activity.getResources().getDrawable(R.drawable.popup_menu_normal_bg);
        setBackgroundDrawable(new ColorDrawable(0));
        setElevation(c(activity, 3.0f));
        setAnimationStyle(R.style.popupAnim);
        kasaHomeFamilySelectMenuAdapter.p(new a());
        viewFindViewById.setOnClickListener(new b());
    }

    private int e(Context context, List<HomeFamilySelectBean> list) {
        int measuredWidth;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.home_pop_menu_item_layout, (ViewGroup) null);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_family_name);
        if (textView != null) {
            measuredWidth = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                textView.setText(list.get(i11).getFamilyName());
                viewInflate.measure(0, 0);
                if (measuredWidth < viewInflate.getMeasuredWidth()) {
                    measuredWidth = viewInflate.getMeasuredWidth();
                }
            }
        } else {
            measuredWidth = 0;
        }
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.home_pop_menu_item_setting_layout, (ViewGroup) null);
        viewInflate2.measure(0, 0);
        return measuredWidth < viewInflate2.getMeasuredWidth() ? viewInflate2.getMeasuredWidth() : measuredWidth;
    }

    public int c(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void f(c cVar) {
        this.f94000c = cVar;
    }

    public void g(View view) {
        View view2;
        if (this.f93998a == null || view == null || (view2 = this.f93999b) == null) {
            return;
        }
        int[] iArrB = b(view, view2);
        showAtLocation(view, BadgeDrawable.TOP_START, iArrB[0], iArrB[1]);
    }
}
