package com.tplink.hellotp.data.cvr;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;
import p000do.b;
import r8.SnapshotDownloadRequest;

/* JADX INFO: compiled from: CVRSnapshotRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/data/cvr/a;", "Lio/a;", "Lcom/tplinkra/iot/IOTRequest;", "Lr8/a;", StreamControlType.REQUEST, "Ldo/b;", "Lcom/tplinkra/iot/IOTResponse;", "Lr8/b;", "N", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends io.a {
    b<IOTResponse<r8.b>> N(IOTRequest<SnapshotDownloadRequest> request);
}
