package com.tplink.iot.Utils;

import com.tplink.libcloud.bean.NotificationMsgAttachmentBean;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentBean;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.DetectEventState;
import com.tplink.libtapocameranetwork.model.Response;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: NotificationUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "component", "Lze0/t;", "", "kotlin.jvm.PlatformType", "invoke", "(Lcom/tplink/libtapocameranetwork/model/CameraComponent;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class NotificationUtils$handleCameraMotionDetection$2 extends Lambda implements yf0.l<CameraComponent, ze0.t<? extends Object>> {
    final /* synthetic */ NotificationMsgAttachmentBean $msgAttachment;
    final /* synthetic */ CameraSettingRepository $settingRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationUtils$handleCameraMotionDetection$2(CameraSettingRepository cameraSettingRepository, NotificationMsgAttachmentBean notificationMsgAttachmentBean) {
        super(1);
        this.$settingRepository = cameraSettingRepository;
        this.$msgAttachment = notificationMsgAttachmentBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetectEventState b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (DetectEventState) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final ze0.t<? extends Object> invoke(CameraComponent component) {
        kotlin.jvm.internal.j.h(component, "component");
        if (component.isSupportCheckDetectEventState()) {
            ze0.q<Response<DetectEventState>> qVarS0 = this.$settingRepository.s0(this.$msgAttachment.getTime());
            final AnonymousClass1 anonymousClass1 = new PropertyReference1Impl() { // from class: com.tplink.iot.Utils.NotificationUtils$handleCameraMotionDetection$2.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.jvm.internal.PropertyReference1
                public Object get(Object obj) {
                    return ((Response) obj).getResult();
                }
            };
            return qVarS0.i0(new df0.l() { // from class: com.tplink.iot.Utils.l0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return NotificationUtils$handleCameraMotionDetection$2.b(anonymousClass1, obj);
                }
            });
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ComponentBean> it = component.getComponentList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ComponentBean next = it.next();
            if (kotlin.jvm.internal.j.c(ComponentType.SD_CARD.getComponentName(), next.getName())) {
                arrayList.add(next);
                break;
            }
        }
        return this.$settingRepository.B0(new CameraComponent(arrayList));
    }
}
