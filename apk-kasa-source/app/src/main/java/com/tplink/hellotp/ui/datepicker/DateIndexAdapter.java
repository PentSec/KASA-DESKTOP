package com.tplink.hellotp.ui.datepicker;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.datepicker.common.AbstractDatePickerAdapter;
import java.util.List;
import org.joda.time.DateTime;
import u7.f;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DateIndexAdapter extends AbstractDatePickerAdapter<b, ViewHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DateIndexAdapterUIConfig f22422b;

    public static class ViewHolder extends RecyclerView.ViewHolder implements jn.a<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f22423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f22424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private DateIndexAdapterUIConfig f22425c;

        public ViewHolder(View view, DateIndexAdapterUIConfig dateIndexAdapterUIConfig) {
            super(view);
            this.f22423a = (TextView) view.findViewById(i.week_days_view);
            this.f22424b = (TextView) view.findViewById(i.date_view);
            this.f22425c = dateIndexAdapterUIConfig;
        }

        private int l(int i11) {
            switch (i11) {
                case 1:
                    return p.video_summary_monday;
                case 2:
                    return p.video_summary_tuesday;
                case 3:
                    return p.video_summary_wednesday;
                case 4:
                    return p.video_summary_thursday;
                case 5:
                    return p.video_summary_friday;
                case 6:
                    return p.video_summary_saturday;
                case 7:
                    return p.video_summary_sunday;
                default:
                    return -1;
            }
        }

        private void m(b bVar, DateTime dateTime) {
            DateTime dateTimeNow = DateTime.now();
            if (bVar.c()) {
                if (jn.b.a(dateTime, dateTimeNow)) {
                    this.f22424b.setBackgroundResource(h.background_video_summary_date_picker_teal);
                    return;
                } else {
                    this.f22424b.setBackgroundResource(h.background_video_summary_date_picker_black);
                    return;
                }
            }
            if (this.f22425c == null || !jn.b.a(dateTime, dateTimeNow) || this.f22425c.getUnselectedTodayBackground() == null) {
                this.f22424b.setBackground(null);
            } else {
                this.f22424b.setBackground(this.f22425c.getUnselectedTodayBackground());
            }
        }

        private void n(b bVar, DateTime dateTime) {
            DateIndexAdapterUIConfig dateIndexAdapterUIConfig;
            Resources resources = this.itemView.getResources();
            DateTime dateTimeNow = DateTime.now();
            if (bVar.c()) {
                this.f22424b.setTextColor(resources.getColorStateList(f.video_summary_date_text_color));
                return;
            }
            if (!bVar.b()) {
                this.f22424b.setTextColor(resources.getColorStateList(f.video_summary_date_text_disabled));
                return;
            }
            if (jn.b.a(dateTime, dateTimeNow) && (dateIndexAdapterUIConfig = this.f22425c) != null) {
                this.f22424b.setTextColor(dateIndexAdapterUIConfig.getUnselectedTodayTextColor());
                return;
            }
            DateIndexAdapterUIConfig dateIndexAdapterUIConfig2 = this.f22425c;
            if (dateIndexAdapterUIConfig2 != null) {
                this.f22424b.setTextColor(dateIndexAdapterUIConfig2.getUnSelectedDateTextColor());
            }
        }

        private void o(b bVar, DateTime dateTime) {
            this.f22424b.setText(String.valueOf(dateTime.getDayOfMonth()));
            this.f22424b.setEnabled(bVar.b());
            m(bVar, dateTime);
            n(bVar, dateTime);
            this.f22424b.setSelected(bVar.c());
        }

        @Override // jn.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(b bVar) {
            DateTime dateTimeWithMillis = DateTime.now().withMillis(bVar.a().getTime());
            int iL = l(dateTimeWithMillis.getDayOfWeek());
            if (iL != -1) {
                this.f22423a.setText(iL);
            }
            o(bVar, dateTimeWithMillis);
        }
    }

    public DateIndexAdapter(List<b> list, DateIndexAdapterUIConfig dateIndexAdapterUIConfig) {
        this.f22468a = list;
        this.f22422b = dateIndexAdapterUIConfig;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(j.view_horizontal_date_picker_date_index, viewGroup, false);
        viewInflate.setMinimumWidth((int) Math.ceil(((double) viewGroup.getWidth()) / 7.0d));
        return new ViewHolder(viewInflate, this.f22422b);
    }
}
