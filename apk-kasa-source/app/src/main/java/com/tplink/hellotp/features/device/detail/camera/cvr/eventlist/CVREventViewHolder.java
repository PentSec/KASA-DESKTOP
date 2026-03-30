package com.tplink.hellotp.features.device.detail.camera.cvr.eventlist;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Location;
import com.tplinkra.iot.devices.camera.impl.EventTriggerType;
import java.text.DateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import u7.l;

/* JADX INFO: compiled from: CVREventViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u001a\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0018\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0016R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010%\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R$\u0010)\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001e\"\u0004\b(\u0010 R$\u00101\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00109\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010=\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010,\u001a\u0004\b;\u0010.\"\u0004\b<\u00100¨\u0006B"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/i;", "Lcom/tplinkra/iot/devices/camera/impl/EventTriggerType;", "triggerType", "Lpf0/j;", "q", "", "l", "", "timeStampInMs", "Ljava/util/TimeZone;", Location.TIMEZONE, "", "o", "clipDuration", "m", "(Ljava/lang/Long;)Ljava/lang/String;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/a;", "viewModel", "n", "utcOffset", "k", "Lr8/b;", "downloadResponse", "T0", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "getDurationView", "()Landroid/widget/TextView;", "setDurationView", "(Landroid/widget/TextView;)V", "durationView", "b", "getEventNameView", "setEventNameView", "eventNameView", "c", "getTimestampView", "setTimestampView", "timestampView", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "getSnapshotView", "()Landroid/widget/ImageView;", "setSnapshotView", "(Landroid/widget/ImageView;)V", "snapshotView", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/h;", "e", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/h;", "getSnapshotDownloadImageDelegate", "()Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/h;", "p", "(Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/h;)V", "snapshotDownloadImageDelegate", "f", "getEventTriggerIndicatorView", "setEventTriggerIndicatorView", "eventTriggerIndicatorView", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CVREventViewHolder extends RecyclerView.ViewHolder implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TextView durationView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TextView eventNameView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TextView timestampView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ImageView snapshotView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private h snapshotDownloadImageDelegate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ImageView eventTriggerIndicatorView;

    /* JADX INFO: compiled from: CVREventViewHolder.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12995a;

        static {
            int[] iArr = new int[EventTriggerType.values().length];
            try {
                iArr[EventTriggerType.SOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EventTriggerType.MOTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EventTriggerType.PERSON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EventTriggerType.BABY_CRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EventTriggerType.RING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f12995a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CVREventViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
        this.durationView = (TextView) itemView.findViewById(u7.i.tv_clip_duration);
        this.timestampView = (TextView) itemView.findViewById(u7.i.tv_time_stamp);
        this.eventNameView = (TextView) itemView.findViewById(u7.i.tv_event_type);
        this.snapshotView = (ImageView) itemView.findViewById(u7.i.iv_snapshot);
        this.eventTriggerIndicatorView = (ImageView) itemView.findViewById(u7.i.event_trigger_view);
    }

    private final int l(EventTriggerType triggerType) {
        int i11 = a.f12995a[triggerType.ordinal()];
        return (i11 == 1 || i11 == 2) ? ContextCompat.getColor(this.itemView.getContext(), u7.f.cvr_sound_motion_detected_color) : i11 != 3 ? i11 != 4 ? i11 != 5 ? ContextCompat.getColor(this.itemView.getContext(), u7.f.cvr_sound_motion_detected_color) : ContextCompat.getColor(this.itemView.getContext(), u7.f.cvr_ring_press_detected_color) : ContextCompat.getColor(this.itemView.getContext(), u7.f.cvr_baby_cry_detected_color) : ContextCompat.getColor(this.itemView.getContext(), u7.f.cvr_person_detected_color);
    }

    private final String m(Long clipDuration) {
        long jL = Utils.L(clipDuration, 0L);
        long j11 = 60;
        p pVar = p.f81172a;
        String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf((int) (jL / j11)), Integer.valueOf((int) (jL % j11))}, 2));
        j.g(str, "format(format, *args)");
        return str;
    }

    private final String n(CVREventItemViewModel viewModel) {
        int i11 = a.f12995a[viewModel.getTriggerType().ordinal()];
        if (i11 == 1) {
            String string = this.itemView.getResources().getString(u7.p.summary_sound_detected_text);
            j.g(string, "itemView.resources.getSt…mary_sound_detected_text)");
            return string;
        }
        if (i11 == 2) {
            String string2 = this.itemView.getResources().getString(u7.p.summary_motion_detected_text);
            j.g(string2, "itemView.resources.getSt…ary_motion_detected_text)");
            return string2;
        }
        if (i11 == 3) {
            String string3 = this.itemView.getResources().getString(u7.p.summary_person_detected_text);
            j.g(string3, "itemView.resources.getSt…ary_person_detected_text)");
            return string3;
        }
        if (i11 == 4) {
            String string4 = this.itemView.getResources().getString(u7.p.app_wide_notification_setting_baby_cry_detected);
            j.g(string4, "itemView.resources.getSt…etting_baby_cry_detected)");
            return string4;
        }
        if (i11 != 5) {
            String string5 = this.itemView.getResources().getString(u7.p.summary_motion_detected_text);
            j.g(string5, "itemView.resources.getSt…ary_motion_detected_text)");
            return string5;
        }
        String string6 = this.itemView.getResources().getString(u7.p.app_wide_notification_setting_doorbell_press_detected);
        j.g(string6, "itemView.resources.getSt…_doorbell_press_detected)");
        return string6;
    }

    private final String o(long timeStampInMs, TimeZone timezone) {
        Date date = new Date(timeStampInMs);
        DateFormat timeFormat = android.text.format.DateFormat.getTimeFormat(this.itemView.getContext());
        if (timezone != null) {
            timeFormat.setTimeZone(timezone);
        }
        String str = timeFormat.format(date);
        j.g(str, "dateFormat.format(date)");
        return str;
    }

    private final void q(EventTriggerType eventTriggerType) {
        ImageView imageView = this.eventTriggerIndicatorView;
        if (imageView != null) {
            Drawable drawableWrap = DrawableCompat.wrap(imageView.getDrawable());
            j.g(drawableWrap, "wrap(it.drawable)");
            DrawableCompat.setTint(drawableWrap, l(eventTriggerType));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.i
    public void T0(r8.b downloadResponse) {
        byte[] bArr;
        Bitmap bitmapDecodeByteArray;
        ImageView imageView;
        j.h(downloadResponse, "downloadResponse");
        Object tag = this.itemView.getTag();
        if (!j.c(tag instanceof Long ? (Long) tag : null, downloadResponse.getTimestamp()) || (bArr = downloadResponse.getCom.tplink.libtpcommonstream.stream.control.common.ClientType.IMAGE java.lang.String()) == null || (bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length)) == null || (imageView = this.snapshotView) == null) {
            return;
        }
        com.bumptech.glide.request.g gVarG0 = new com.bumptech.glide.request.g().g0(l.cloud_video_thumbnail_backgroud);
        j.g(gVarG0, "RequestOptions()\n       …ideo_thumbnail_backgroud)");
        com.bumptech.glide.c.v(imageView).q(bitmapDecodeByteArray).d(gVarG0).u0(new com.bumptech.glide.load.resource.bitmap.j(), new g00.b(5)).I0(imageView);
    }

    public final void k(CVREventItemViewModel viewModel, TimeZone timeZone) {
        j.h(viewModel, "viewModel");
        TextView textView = this.timestampView;
        if (textView != null) {
            textView.setText(o(viewModel.getStartTime(), timeZone));
        }
        long endTime = (viewModel.getEndTime() - viewModel.getStartTime()) / ((long) 1000);
        TextView textView2 = this.durationView;
        if (textView2 != null) {
            textView2.setText(m(Long.valueOf(endTime)));
        }
        TextView textView3 = this.eventNameView;
        if (textView3 != null) {
            textView3.setText(n(viewModel));
        }
        ImageView imageView = this.snapshotView;
        if (imageView != null) {
            imageView.setImageResource(u7.h.ic_overview_place_holder);
        }
        this.itemView.setTag(Long.valueOf(viewModel.getStartTime()));
        h hVar = this.snapshotDownloadImageDelegate;
        if (hVar != null) {
            hVar.k(viewModel.getStartTime(), this);
        }
        q(viewModel.getTriggerType());
        this.itemView.setSelected(viewModel.getIsSelected());
    }

    public final void p(h hVar) {
        this.snapshotDownloadImageDelegate = hVar;
    }
}
