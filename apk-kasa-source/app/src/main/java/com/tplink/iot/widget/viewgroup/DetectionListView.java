package com.tplink.iot.widget.viewgroup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tplink.libiotcloud.bean.cloudvideo.EnumVideoEventType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: DetectionListView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0014\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/DetectionListView;", "Landroid/widget/LinearLayout;", "", "detection", "Landroid/widget/ImageView;", "a", "b", "eventType", "", "c", "", "detectionList", "Lpf0/j;", "setDetectionList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DetectionListView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<Integer, View> f63928a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DetectionListView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final ImageView a(String detection) {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(c(detection));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int iA = com.tplink.iot.Utils.j.a(getContext(), 2.0f);
        layoutParams.setMargins(iA, 0, iA, 0);
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    private final ImageView b() {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(2131233694);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int iA = com.tplink.iot.Utils.j.a(getContext(), 2.0f);
        layoutParams.setMargins(iA, 0, iA, 0);
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    private final int c(String eventType) {
        if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.BABY_CRY.getEventType())) {
            return 2131234132;
        }
        if (!kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.MOTION.getEventType())) {
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.PERSON.getEventType()) || kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.PERSON_ENHANCED.getEventType())) {
                return 2131234481;
            }
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.OCCLUSION.getEventType())) {
                return 2131234619;
            }
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.INTRUSION.getEventType())) {
                return 2131234127;
            }
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.LINE_CROSSING.getEventType())) {
                return 2131234412;
            }
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.VEHICLE.getEventType())) {
                return 2131234636;
            }
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.PET.getEventType())) {
                return 2131234483;
            }
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.PACKAGE_DELIVERY.getEventType())) {
                return 2131234463;
            }
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.PACKAGE_PICK_UP.getEventType())) {
                return 2131234464;
            }
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.MISSED_RING.getEventType())) {
                return 2131234430;
            }
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.ANSWERED_RING.getEventType())) {
                return 2131234122;
            }
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.ANTI_THEFT.getEventType())) {
                return 2131234123;
            }
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.GLASS_BREAKING.getEventType())) {
                return 2131234308;
            }
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.MEOW.getEventType())) {
                return 2131234425;
            }
            if (kotlin.jvm.internal.j.c(eventType, EnumVideoEventType.BARK.getEventType())) {
                return 2131234136;
            }
        }
        return 2131234431;
    }

    public final void setDetectionList(List<String> detectionList) {
        kotlin.jvm.internal.j.h(detectionList, "detectionList");
        removeAllViews();
        if (detectionList.contains(EnumVideoEventType.PERSON.getEventType())) {
            EnumVideoEventType enumVideoEventType = EnumVideoEventType.PERSON_ENHANCED;
            if (detectionList.contains(enumVideoEventType.getEventType())) {
                detectionList.remove(enumVideoEventType.getEventType());
            }
        }
        int size = detectionList.size() > 5 ? 3 : detectionList.size() - 1;
        if (size >= 0) {
            int i11 = 0;
            while (true) {
                addView(a(detectionList.get(i11)));
                if (i11 == size) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        if (detectionList.size() > 5) {
            addView(b());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DetectionListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectionListView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63928a = new LinkedHashMap();
    }

    public /* synthetic */ DetectionListView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
