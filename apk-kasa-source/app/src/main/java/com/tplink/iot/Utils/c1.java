package com.tplink.iot.Utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.kasa_android.R;
import java.util.List;

/* JADX INFO: compiled from: TPPopupMenu.java */
/* JADX INFO: loaded from: classes3.dex */
public class c1 extends PopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f23152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f23153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ListView f23154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f23155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f23157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f23158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f23159h;

    /* JADX INFO: compiled from: TPPopupMenu.java */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (c1.this.f23157f != null) {
                c1.this.f23157f.a(view, 0);
            }
            c1.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: TPPopupMenu.java */
    class b implements AdapterView.OnItemClickListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            c1.this.dismiss();
            if (c1.this.f23157f != null) {
                c1.this.f23157f.a(view, (int) j11);
            }
            c1.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: TPPopupMenu.java */
    private class c extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<String> f23162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f23163b;

        /* JADX INFO: compiled from: TPPopupMenu.java */
        protected class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            TextView f23165a;

            protected a() {
            }
        }

        public c(List<String> list, Context context) {
            this.f23162a = list;
            this.f23163b = context;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String getItem(int i11) {
            return this.f23162a.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<String> list = this.f23162a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            a aVar;
            if (view == null) {
                view = c1.this.f23159h == 1 ? LayoutInflater.from(this.f23163b).inflate(R.layout.pop_menu_item_kasa_trv_layout, (ViewGroup) null) : LayoutInflater.from(this.f23163b).inflate(R.layout.pop_menu_item_layout, (ViewGroup) null);
                aVar = new a();
                aVar.f23165a = (TextView) view.findViewById(R.id.title);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            String str = this.f23162a.get(i11);
            if (!TextUtils.isEmpty(str)) {
                aVar.f23165a.setText(str);
            }
            return view;
        }
    }

    /* JADX INFO: compiled from: TPPopupMenu.java */
    public interface d {
        void a(View view, int i11);
    }

    public c1(Activity activity, List<String> list) {
        super(activity);
        this.f23158g = 0;
        this.f23159h = 0;
        this.f23152a = activity;
        e(activity, list);
        i(activity);
    }

    private int[] c(View view, View view2) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int height = view.getHeight();
        int i11 = this.f23152a.getResources().getDisplayMetrics().heightPixels;
        int i12 = this.f23152a.getResources().getDisplayMetrics().widthPixels;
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

    private void e(Activity activity, List<String> list) {
        LayoutInflater layoutInflater = (LayoutInflater) activity.getSystemService("layout_inflater");
        if (list != null && list.size() == 1) {
            if (this.f23159h == 1) {
                this.f23153b = layoutInflater.inflate(R.layout.pop_menu_item_kasa_trv_layout, (ViewGroup) null);
            } else {
                this.f23153b = layoutInflater.inflate(R.layout.pop_menu_item_layout, (ViewGroup) null);
            }
            TextView textView = (TextView) this.f23153b.findViewById(R.id.title);
            this.f23155d = textView;
            textView.setText(list.get(0));
            this.f23158g = 1;
            this.f23155d.measure(0, 0);
            this.f23156e = this.f23155d.getMeasuredWidth();
            return;
        }
        if (list == null || list.size() <= 1) {
            return;
        }
        if (this.f23159h == 1) {
            this.f23153b = layoutInflater.inflate(R.layout.pop_view_kasa_trv_layout, (ViewGroup) null);
        } else {
            this.f23153b = layoutInflater.inflate(R.layout.pop_view_layout, (ViewGroup) null);
        }
        ListView listView = (ListView) this.f23153b.findViewById(R.id.popview_list);
        this.f23154c = listView;
        listView.setAdapter((ListAdapter) new c(list, activity));
        this.f23158g = 2;
        this.f23156e = f(activity, list);
    }

    private int f(Context context, List<String> list) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_menu_item, (ViewGroup) null);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        TextView textView = (TextView) viewInflate.findViewById(R.id.title);
        int i11 = 0;
        if (textView != null) {
            int measuredWidth = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                textView.setText(list.get(i12));
                viewInflate.measure(0, 0);
                if (measuredWidth < viewInflate.getMeasuredWidth()) {
                    measuredWidth = viewInflate.getMeasuredWidth();
                }
            }
            i11 = measuredWidth;
        }
        return i11 < d(context, 176.0f) ? d(context, 176.0f) : i11;
    }

    private void i(Activity activity) {
        if (this.f23158g != 0) {
            setContentView(this.f23153b);
            setWidth(this.f23156e);
            setHeight(-2);
            setFocusable(true);
            setTouchable(true);
            setOutsideTouchable(true);
            Drawable drawable = activity.getResources().getDrawable(R.drawable.popup_menu_normal_bg);
            if (this.f23159h == 1) {
                drawable = activity.getResources().getDrawable(R.drawable.popup_menu_kasa_trv_bg);
            }
            if (this.f23159h == 1) {
                setBackgroundDrawable(drawable);
            } else {
                setBackgroundDrawable(new ColorDrawable(-1));
            }
            setElevation(d(activity, 3.0f));
            setAnimationStyle(R.style.popupAnim);
            int i11 = this.f23158g;
            if (i11 == 1) {
                this.f23155d.setOnClickListener(new a());
            } else if (i11 == 2) {
                this.f23154c.setOnItemClickListener(new b());
            }
        }
    }

    public int d(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void g(d dVar) {
        this.f23157f = dVar;
    }

    public void h(int i11) {
        TextView textView = this.f23155d;
        if (textView != null) {
            textView.setTextColor(i11);
        }
    }

    public void j(View view) {
        if (this.f23152a == null || view == null || this.f23153b == null) {
            return;
        }
        view.getLocationInWindow(new int[]{0, 0});
        wb0.a.a(this.f23152a, 176.0f);
        view.getWidth();
        int[] iArrC = c(view, this.f23153b);
        if (n00.a.d(getContentView().getContext())) {
            showAtLocation(view, BadgeDrawable.TOP_START, -iArrC[0], iArrC[1]);
        } else {
            showAtLocation(view, BadgeDrawable.TOP_START, iArrC[0], iArrC[1]);
        }
    }

    public c1(Activity activity, int i11, List<String> list) {
        super(activity);
        this.f23158g = 0;
        this.f23152a = activity;
        this.f23159h = i11;
        e(activity, list);
        i(activity);
    }
}
