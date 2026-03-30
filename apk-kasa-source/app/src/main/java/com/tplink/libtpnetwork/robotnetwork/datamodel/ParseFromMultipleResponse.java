package com.tplink.libtpnetwork.robotnetwork.datamodel;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import kotlin.Metadata;

/* JADX INFO: compiled from: DataParse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ParseFromMultipleResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/MultipleResponse;", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/MultipleResponse;)Ljava/lang/Object;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ParseFromMultipleResponse<T> {
    T fromMultipleResponse(MultipleResponse response);
}
