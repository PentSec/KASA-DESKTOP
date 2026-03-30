package com.tplink.hellotp.ui.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.datepicker.common.AbstractDatePickerAdapter;
import java.util.List;
import org.joda.time.DateTime;
import u7.f;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DateIndexAdapter2 extends AbstractDatePickerAdapter<b, ViewHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DateIndexAdapterUIConfig f22426b;

    public static class ViewHolder extends RecyclerView.ViewHolder implements jn.a<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextViewPlus f22427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f22428b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f22429c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private DateIndexAdapterUIConfig f22430d;

        public ViewHolder(View view, DateIndexAdapterUIConfig dateIndexAdapterUIConfig) {
            super(view);
            this.f22427a = (TextViewPlus) view.findViewById(i.week_days_view);
            this.f22428b = (TextView) view.findViewById(i.date_view);
            this.f22429c = view.findViewById(i.select_indicator_line);
            this.f22430d = dateIndexAdapterUIConfig;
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
            if (bVar.c()) {
                this.f22429c.setVisibility(0);
            } else {
                this.f22429c.setVisibility(4);
            }
        }

        private void n(b bVar, DateTime dateTime) {
            if (bVar.c()) {
                int color = ContextCompat.getColor(this.itemView.getContext(), f.blue_robins_egg);
                this.f22427a.setTextColor(color);
                this.f22428b.setTextColor(color);
            } else {
                int color2 = ContextCompat.getColor(this.itemView.getContext(), f.grey_shady_lady);
                int color3 = ContextCompat.getColor(this.itemView.getContext(), f.charcoal_grey);
                this.f22427a.setTextColor(color2);
                this.f22428b.setTextColor(color3);
            }
        }

        private void o(b bVar, DateTime dateTime) {
            this.f22428b.setText(String.valueOf(dateTime.getDayOfMonth()));
            this.f22428b.setEnabled(bVar.b());
            m(bVar, dateTime);
            n(bVar, dateTime);
            this.f22428b.setSelected(bVar.c());
        }

        @Override // jn.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(b bVar) {
            DateTime dateTimeWithMillis = DateTime.now().withMillis(bVar.a().getTime());
            if (dateTimeWithMillis.getDayOfMonth() == 1) {
                String strC = jn.b.c(this.itemView.getResources(), bVar.a());
                TextViewPlus textViewPlus = this.f22427a;
                textViewPlus.c(textViewPlus.getContext(), "Roboto/Roboto-Bold.ttf");
                this.f22427a.setText(strC);
            } else {
                int iL = l(dateTimeWithMillis.getDayOfWeek());
                if (iL != -1) {
                    TextViewPlus textViewPlus2 = this.f22427a;
                    textViewPlus2.c(textViewPlus2.getContext(), "Roboto/Roboto-Regular.ttf");
                    this.f22427a.setText(iL);
                }
            }
            o(bVar, dateTimeWithMillis);
        }
    }

    public DateIndexAdapter2(List<b> list, DateIndexAdapterUIConfig dateIndexAdapterUIConfig) {
        this.f22468a = list;
        this.f22426b = dateIndexAdapterUIConfig;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(j.view_horizontal_date_picker_date_index2, viewGroup, false);
        viewInflate.setMinimumWidth((int) Math.ceil(((double) viewGroup.getWidth()) / 7.0d));
        return new ViewHolder(viewInflate, this.f22426b);
    }
}
