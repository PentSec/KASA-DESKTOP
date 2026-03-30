package com.tplinkra.lightingeffects.comparators;

import com.tplinkra.lightingeffects.model.Segment;
import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public class SegmentComparator implements Comparator<Segment> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SegmentComparator f73284a = new SegmentComparator();

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Segment segment, Segment segment2) {
        if (segment == null) {
            return -1;
        }
        if (segment2 == null) {
            return 1;
        }
        return segment.getEnd().intValue() - segment2.getEnd().intValue();
    }
}
