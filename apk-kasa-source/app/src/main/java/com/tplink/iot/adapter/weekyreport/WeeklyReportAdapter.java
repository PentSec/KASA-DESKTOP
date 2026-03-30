package com.tplink.iot.adapter.weekyreport;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.weeklyreport.view.WeeklyReportWebActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.y;
import java.util.List;
import w10.e;

/* JADX INFO: loaded from: classes4.dex */
public class WeeklyReportAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f24805c;

    public static class BoundaryViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f24806a;

        public BoundaryViewHolder(@NonNull View view) {
            super(view);
            this.f24806a = (TextView) view.findViewById(R.id.tv_boundary);
        }
    }

    public static class WeeklyReportViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f24807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f24808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TextView f24809c;

        public WeeklyReportViewHolder(@NonNull View view) {
            super(view);
            this.f24807a = (TextView) view.findViewById(R.id.weekly_report_start_date);
            this.f24808b = (TextView) view.findViewById(R.id.weekly_report_end_date);
            TextView textView = (TextView) view.findViewById(R.id.tv_new_weekly_report);
            this.f24809c = textView;
            textView.setVisibility(8);
        }
    }

    public WeeklyReportAdapter(Context context, String str, List<String> list) {
        this.f24803a = context;
        this.f24804b = str;
        list.add("head");
        this.f24805c = list;
    }

    private static String o(String str) {
        str.hashCode();
        switch (str) {
            case "01":
                return "Jan";
            case "02":
                return "Feb";
            case "03":
                return "Mar";
            case "04":
                return "Apr";
            case "05":
                return "May";
            case "06":
                return "Jun";
            case "07":
                return "Jul";
            case "08":
                return "Aug";
            case "09":
                return "Sep";
            case "10":
                return "Oct";
            case "11":
                return "Nov";
            default:
                return "Dec";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(int i11, WeeklyReportViewHolder weeklyReportViewHolder, View view) {
        WeeklyReportWebActivity.INSTANCE.a(this.f24803a, this.f24805c.get(i11));
        if (i11 == 1) {
            weeklyReportViewHolder.f24809c.setVisibility(8);
            e.p(this.f24804b, this.f24805c.get(i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24805c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        String str = this.f24805c.get(i11);
        str.hashCode();
        if (str.equals("head")) {
            return 0;
        }
        return !str.equals("tail") ? 2 : 1;
    }

    public void n(List<String> list, boolean z11) {
        this.f24805c.addAll(list);
        if (z11) {
            this.f24805c.add("tail");
        }
        notifyItemRangeInserted(this.f24805c.size(), list.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i11) {
        if (viewHolder instanceof WeeklyReportViewHolder) {
            final WeeklyReportViewHolder weeklyReportViewHolder = (WeeklyReportViewHolder) viewHolder;
            String str = this.f24805c.get(i11);
            String[] strArrSplit = y.k(str, -6).split("-");
            String[] strArrSplit2 = str.split("-");
            if (strArrSplit[0].equals(strArrSplit2[0])) {
                weeklyReportViewHolder.f24807a.setText(String.format("%s,%s", o(strArrSplit[1]), strArrSplit[2]));
                weeklyReportViewHolder.f24808b.setText(String.format("%s,%s", o(strArrSplit2[1]), strArrSplit2[2]));
            } else {
                weeklyReportViewHolder.f24807a.setText(String.format("%s,%s,%s", o(strArrSplit[1]), strArrSplit[2], strArrSplit[0]));
                weeklyReportViewHolder.f24808b.setText(String.format("%s,%s,%s", o(strArrSplit2[1]), strArrSplit2[2], strArrSplit2[0]));
            }
            if (i11 == 1 && y.x(this.f24805c.get(1)) && !e.c(this.f24804b, this.f24805c.get(1))) {
                weeklyReportViewHolder.f24809c.setVisibility(0);
            } else {
                weeklyReportViewHolder.f24809c.setVisibility(8);
            }
            weeklyReportViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: up.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f90950a.p(i11, weeklyReportViewHolder, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        if (i11 == 0) {
            BoundaryViewHolder boundaryViewHolder = new BoundaryViewHolder(LayoutInflater.from(this.f24803a).inflate(R.layout.item_weekly_report_boundary_view, viewGroup, false));
            boundaryViewHolder.f24806a.setText(R.string.weekly_report_update_time);
            return boundaryViewHolder;
        }
        if (i11 != 1) {
            return new WeeklyReportViewHolder(LayoutInflater.from(this.f24803a).inflate(R.layout.item_weekly_report_history, viewGroup, false));
        }
        BoundaryViewHolder boundaryViewHolder2 = new BoundaryViewHolder(LayoutInflater.from(this.f24803a).inflate(R.layout.item_weekly_report_boundary_view, viewGroup, false));
        boundaryViewHolder2.f24806a.setText(R.string.weekly_report_no_more_data);
        return boundaryViewHolder2;
    }

    public void q(List<String> list, boolean z11) {
        this.f24805c.clear();
        this.f24805c.add("head");
        this.f24805c.addAll(list);
        if (z11) {
            this.f24805c.add("tail");
        }
        notifyDataSetChanged();
    }
}
