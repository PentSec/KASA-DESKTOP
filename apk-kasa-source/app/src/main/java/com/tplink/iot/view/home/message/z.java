package com.tplink.iot.view.home.message;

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
import com.tplink.iot.adapter.home.NotificationDeviceFamilySelectMenuAdapter;
import com.tplink.kasa_android.R;
import java.util.List;

/* JADX INFO: compiled from: NotificationDeviceFamilyPopupMenu.java */
/* JADX INFO: loaded from: classes5.dex */
public class z extends PopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f50934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f50935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f50936c;

    /* JADX INFO: compiled from: NotificationDeviceFamilyPopupMenu.java */
    public interface a {
        void a(View view, int i11);
    }

    public z(Activity activity, List<HomeFamilySelectBean> list) {
        super(activity);
        this.f50934a = activity;
        d(activity, list);
    }

    private int[] b(View view, View view2) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int height = view.getHeight();
        int i11 = this.f50934a.getResources().getDisplayMetrics().heightPixels;
        int i12 = this.f50934a.getResources().getDisplayMetrics().widthPixels;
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
        View viewInflate = layoutInflater.inflate(R.layout.notification_device_family_pop_view_layout, (ViewGroup) null);
        this.f50935b = viewInflate;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.recycle_view);
        NotificationDeviceFamilySelectMenuAdapter notificationDeviceFamilySelectMenuAdapter = new NotificationDeviceFamilySelectMenuAdapter(activity, list);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));
        recyclerView.setAdapter(notificationDeviceFamilySelectMenuAdapter);
        int i11 = 0;
        while (true) {
            if (i11 >= list.size()) {
                i11 = -1;
                break;
            } else if (list.get(i11).isSelected()) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 != -1) {
            recyclerView.scrollToPosition(i11);
        }
        setContentView(this.f50935b);
        setWidth(f(activity, list));
        if (list.size() >= 4.0f) {
            setHeight(c(activity, 184.0f));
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
        notificationDeviceFamilySelectMenuAdapter.o(new NotificationDeviceFamilySelectMenuAdapter.b() { // from class: com.tplink.iot.view.home.message.y
            @Override // com.tplink.iot.adapter.home.NotificationDeviceFamilySelectMenuAdapter.b
            public final void c(View view, int i12) {
                this.f50933a.e(view, i12);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view, int i11) {
        dismiss();
        a aVar = this.f50936c;
        if (aVar != null) {
            aVar.a(view, i11);
        }
        dismiss();
    }

    private int f(Context context, List<HomeFamilySelectBean> list) {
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

    public void g(a aVar) {
        this.f50936c = aVar;
    }

    public void h(View view) {
        View view2;
        if (this.f50934a == null || view == null || (view2 = this.f50935b) == null) {
            return;
        }
        int[] iArrB = b(view, view2);
        showAtLocation(view, BadgeDrawable.TOP_START, iArrB[0], iArrB[1]);
    }
}
