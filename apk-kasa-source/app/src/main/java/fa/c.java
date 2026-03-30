package fa;

import com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel;
import java.util.Comparator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.j;
import pf0.h;

/* JADX INFO: compiled from: CameraClipChildActivityComparator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00072\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003:\u0001\u0007B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lfa/c;", "Ljava/util/Comparator;", "Lcom/tplink/hellotp/features/activityevent/list/items/CameraClipItemViewModel;", "Lkotlin/Comparator;", "first", "second", "", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c implements Comparator<CameraClipItemViewModel> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<CameraClipItemViewModel.TriggerType, Integer> f75919b = i0.i(h.a(CameraClipItemViewModel.TriggerType.RING, 2), h.a(CameraClipItemViewModel.TriggerType.PERSON, 3), h.a(CameraClipItemViewModel.TriggerType.BABY_CRY, 4), h.a(CameraClipItemViewModel.TriggerType.MOTION, 5), h.a(CameraClipItemViewModel.TriggerType.SOUND, 5));

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(CameraClipItemViewModel first, CameraClipItemViewModel second) {
        j.h(first, "first");
        j.h(second, "second");
        Map<CameraClipItemViewModel.TriggerType, Integer> map = f75919b;
        Integer num = map.get(first.o());
        Integer num2 = map.get(second.o());
        if (num == null || num2 == null) {
            return 0;
        }
        return j.j(num.intValue(), num2.intValue());
    }
}
