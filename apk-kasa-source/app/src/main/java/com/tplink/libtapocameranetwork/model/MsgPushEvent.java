package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J#\u0010\u000b\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R.\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MsgPushEvent;", "", "msgPushEventList", "Ljava/util/ArrayList;", "Lcom/tplink/libtapocameranetwork/model/PushEventItem;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "getMsgPushEventList", "()Ljava/util/ArrayList;", "setMsgPushEventList", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MsgPushEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c("msg_push_event")
    private ArrayList<PushEventItem> msgPushEventList;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MsgPushEvent$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/MsgPushEvent;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<MsgPushEvent> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ MsgPushEvent fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public MsgPushEvent fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            return (MsgPushEvent) Model.typeCast(response.getResult(), Module.MSG_PUSH, Section.MSG_PUSH_EVENT);
        }
    }

    public MsgPushEvent(ArrayList<PushEventItem> msgPushEventList) {
        j.h(msgPushEventList, "msgPushEventList");
        this.msgPushEventList = msgPushEventList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MsgPushEvent copy$default(MsgPushEvent msgPushEvent, ArrayList arrayList, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            arrayList = msgPushEvent.msgPushEventList;
        }
        return msgPushEvent.copy(arrayList);
    }

    public final ArrayList<PushEventItem> component1() {
        return this.msgPushEventList;
    }

    public final MsgPushEvent copy(ArrayList<PushEventItem> msgPushEventList) {
        j.h(msgPushEventList, "msgPushEventList");
        return new MsgPushEvent(msgPushEventList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MsgPushEvent) && j.c(this.msgPushEventList, ((MsgPushEvent) other).msgPushEventList);
    }

    public final ArrayList<PushEventItem> getMsgPushEventList() {
        return this.msgPushEventList;
    }

    public int hashCode() {
        return this.msgPushEventList.hashCode();
    }

    public final void setMsgPushEventList(ArrayList<PushEventItem> arrayList) {
        j.h(arrayList, "<set-?>");
        this.msgPushEventList = arrayList;
    }

    public String toString() {
        return "MsgPushEvent(msgPushEventList=" + this.msgPushEventList + ')';
    }
}
