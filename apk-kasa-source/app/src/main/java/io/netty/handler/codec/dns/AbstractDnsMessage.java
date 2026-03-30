package io.netty.handler.codec.dns;

import io.netty.util.AbstractReferenceCounted;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractDnsMessage extends AbstractReferenceCounted implements DnsMessage {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int SECTION_COUNT = 4;
    private Object additionals;
    private Object answers;
    private Object authorities;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private short f78734id;
    private final ResourceLeakTracker<DnsMessage> leak;
    private DnsOpCode opCode;
    private Object questions;
    private boolean recursionDesired;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private byte f78735z;
    private static final ResourceLeakDetector<DnsMessage> leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(DnsMessage.class);
    private static final int SECTION_QUESTION = DnsSection.QUESTION.ordinal();

    protected AbstractDnsMessage(int i11) {
        this(i11, DnsOpCode.QUERY);
    }

    private static <T extends DnsRecord> T castRecord(Object obj) {
        return (T) obj;
    }

    private static DnsRecord checkQuestion(int i11, DnsRecord dnsRecord) {
        if (i11 != SECTION_QUESTION || (ObjectUtil.checkNotNull(dnsRecord, "record") instanceof DnsQuestion)) {
            return dnsRecord;
        }
        throw new IllegalArgumentException("record: " + dnsRecord + " (expected: " + StringUtil.simpleClassName((Class<?>) DnsQuestion.class) + ')');
    }

    private static ArrayList<DnsRecord> newRecordList() {
        return new ArrayList<>(2);
    }

    private Object sectionAt(int i11) {
        if (i11 == 0) {
            return this.questions;
        }
        if (i11 == 1) {
            return this.answers;
        }
        if (i11 == 2) {
            return this.authorities;
        }
        if (i11 == 3) {
            return this.additionals;
        }
        throw new Error();
    }

    private static int sectionOrdinal(DnsSection dnsSection) {
        return ((DnsSection) ObjectUtil.checkNotNull(dnsSection, "section")).ordinal();
    }

    private void setSection(int i11, Object obj) {
        if (i11 == 0) {
            this.questions = obj;
            return;
        }
        if (i11 == 1) {
            this.answers = obj;
        } else if (i11 == 2) {
            this.authorities = obj;
        } else {
            if (i11 != 3) {
                throw new Error();
            }
            this.additionals = obj;
        }
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public DnsMessage addRecord(DnsSection dnsSection, DnsRecord dnsRecord) {
        addRecord(sectionOrdinal(dnsSection), dnsRecord);
        return this;
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public DnsMessage clear(DnsSection dnsSection) {
        clear(sectionOrdinal(dnsSection));
        return this;
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public int count(DnsSection dnsSection) {
        return count(sectionOrdinal(dnsSection));
    }

    @Override // io.netty.util.AbstractReferenceCounted
    protected void deallocate() {
        clear();
        ResourceLeakTracker<DnsMessage> resourceLeakTracker = this.leak;
        if (resourceLeakTracker != null) {
            resourceLeakTracker.close(this);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DnsMessage)) {
            return false;
        }
        DnsMessage dnsMessage = (DnsMessage) obj;
        if (id() != dnsMessage.id()) {
            return false;
        }
        if (this instanceof DnsQuery) {
            if (!(dnsMessage instanceof DnsQuery)) {
                return false;
            }
        } else if (dnsMessage instanceof DnsQuery) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (id() * 31) + (!(this instanceof DnsQuery) ? 1 : 0);
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public int id() {
        return this.f78734id & 65535;
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public boolean isRecursionDesired() {
        return this.recursionDesired;
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public DnsOpCode opCode() {
        return this.opCode;
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public <T extends DnsRecord> T recordAt(DnsSection dnsSection) {
        return (T) recordAt(sectionOrdinal(dnsSection));
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public <T extends DnsRecord> T removeRecord(DnsSection dnsSection, int i11) {
        return (T) removeRecord(sectionOrdinal(dnsSection), i11);
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public DnsMessage setId(int i11) {
        this.f78734id = (short) i11;
        return this;
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public DnsMessage setOpCode(DnsOpCode dnsOpCode) {
        this.opCode = (DnsOpCode) ObjectUtil.checkNotNull(dnsOpCode, "opCode");
        return this;
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public DnsMessage setRecord(DnsSection dnsSection, DnsRecord dnsRecord) {
        setRecord(sectionOrdinal(dnsSection), dnsRecord);
        return this;
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public DnsMessage setRecursionDesired(boolean z11) {
        this.recursionDesired = z11;
        return this;
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public DnsMessage setZ(int i11) {
        this.f78735z = (byte) (i11 & 7);
        return this;
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public int z() {
        return this.f78735z;
    }

    protected AbstractDnsMessage(int i11, DnsOpCode dnsOpCode) {
        this.leak = leakDetector.track(this);
        setId(i11);
        setOpCode(dnsOpCode);
    }

    private void addRecord(int i11, DnsRecord dnsRecord) {
        checkQuestion(i11, dnsRecord);
        Object objSectionAt = sectionAt(i11);
        if (objSectionAt == null) {
            setSection(i11, dnsRecord);
            return;
        }
        if (!(objSectionAt instanceof DnsRecord)) {
            ((List) objSectionAt).add(dnsRecord);
            return;
        }
        ArrayList<DnsRecord> arrayListNewRecordList = newRecordList();
        arrayListNewRecordList.add(castRecord(objSectionAt));
        arrayListNewRecordList.add(dnsRecord);
        setSection(i11, arrayListNewRecordList);
    }

    private int count(int i11) {
        Object objSectionAt = sectionAt(i11);
        if (objSectionAt == null) {
            return 0;
        }
        if (objSectionAt instanceof DnsRecord) {
            return 1;
        }
        return ((List) objSectionAt).size();
    }

    private <T extends DnsRecord> T recordAt(int i11) {
        Object objSectionAt = sectionAt(i11);
        if (objSectionAt == null) {
            return null;
        }
        if (objSectionAt instanceof DnsRecord) {
            return (T) castRecord(objSectionAt);
        }
        List list = (List) objSectionAt;
        if (list.isEmpty()) {
            return null;
        }
        return (T) castRecord(list.get(0));
    }

    private <T extends DnsRecord> T removeRecord(int i11, int i12) {
        Object objSectionAt = sectionAt(i11);
        if (objSectionAt == null) {
            throw new IndexOutOfBoundsException("index: " + i12 + " (expected: none)");
        }
        if (!(objSectionAt instanceof DnsRecord)) {
            return (T) castRecord(((List) objSectionAt).remove(i12));
        }
        if (i12 == 0) {
            T t11 = (T) castRecord(objSectionAt);
            setSection(i11, null);
            return t11;
        }
        throw new IndexOutOfBoundsException("index: " + i12 + " (expected: 0)");
    }

    private void setRecord(int i11, DnsRecord dnsRecord) {
        clear(i11);
        setSection(i11, checkQuestion(i11, dnsRecord));
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public DnsMessage clear() {
        for (int i11 = 0; i11 < 4; i11++) {
            clear(i11);
        }
        return this;
    }

    private void clear(int i11) {
        Object objSectionAt = sectionAt(i11);
        setSection(i11, null);
        if (objSectionAt instanceof ReferenceCounted) {
            ((ReferenceCounted) objSectionAt).release();
            return;
        }
        if (objSectionAt instanceof List) {
            List list = (List) objSectionAt;
            if (list.isEmpty()) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ReferenceCountUtil.release(it.next());
            }
        }
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted
    public DnsMessage retain() {
        return (DnsMessage) super.retain();
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted
    public DnsMessage touch() {
        return (DnsMessage) super.touch();
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted
    public DnsMessage retain(int i11) {
        return (DnsMessage) super.retain(i11);
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public <T extends DnsRecord> T setRecord(DnsSection dnsSection, int i11, DnsRecord dnsRecord) {
        return (T) setRecord(sectionOrdinal(dnsSection), i11, dnsRecord);
    }

    @Override // io.netty.util.ReferenceCounted
    public DnsMessage touch(Object obj) {
        ResourceLeakTracker<DnsMessage> resourceLeakTracker = this.leak;
        if (resourceLeakTracker != null) {
            resourceLeakTracker.record(obj);
        }
        return this;
    }

    private <T extends DnsRecord> T setRecord(int i11, int i12, DnsRecord dnsRecord) {
        checkQuestion(i11, dnsRecord);
        Object objSectionAt = sectionAt(i11);
        if (objSectionAt != null) {
            if (!(objSectionAt instanceof DnsRecord)) {
                return (T) castRecord(((List) objSectionAt).set(i12, dnsRecord));
            }
            if (i12 == 0) {
                setSection(i11, dnsRecord);
                return (T) castRecord(objSectionAt);
            }
            throw new IndexOutOfBoundsException("index: " + i12 + " (expected: 0)");
        }
        throw new IndexOutOfBoundsException("index: " + i12 + " (expected: none)");
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public int count() {
        int iCount = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            iCount += count(i11);
        }
        return iCount;
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public <T extends DnsRecord> T recordAt(DnsSection dnsSection, int i11) {
        return (T) recordAt(sectionOrdinal(dnsSection), i11);
    }

    private <T extends DnsRecord> T recordAt(int i11, int i12) {
        Object objSectionAt = sectionAt(i11);
        if (objSectionAt != null) {
            if (!(objSectionAt instanceof DnsRecord)) {
                return (T) castRecord(((List) objSectionAt).get(i12));
            }
            if (i12 == 0) {
                return (T) castRecord(objSectionAt);
            }
            throw new IndexOutOfBoundsException("index: " + i12 + "' (expected: 0)");
        }
        throw new IndexOutOfBoundsException("index: " + i12 + " (expected: none)");
    }

    @Override // io.netty.handler.codec.dns.DnsMessage
    public DnsMessage addRecord(DnsSection dnsSection, int i11, DnsRecord dnsRecord) {
        addRecord(sectionOrdinal(dnsSection), i11, dnsRecord);
        return this;
    }

    private void addRecord(int i11, int i12, DnsRecord dnsRecord) {
        ArrayList<DnsRecord> arrayListNewRecordList;
        checkQuestion(i11, dnsRecord);
        Object objSectionAt = sectionAt(i11);
        if (objSectionAt == null) {
            if (i12 == 0) {
                setSection(i11, dnsRecord);
                return;
            }
            throw new IndexOutOfBoundsException("index: " + i12 + " (expected: 0)");
        }
        if (objSectionAt instanceof DnsRecord) {
            if (i12 == 0) {
                arrayListNewRecordList = newRecordList();
                arrayListNewRecordList.add(dnsRecord);
                arrayListNewRecordList.add(castRecord(objSectionAt));
            } else if (i12 == 1) {
                arrayListNewRecordList = newRecordList();
                arrayListNewRecordList.add(castRecord(objSectionAt));
                arrayListNewRecordList.add(dnsRecord);
            } else {
                throw new IndexOutOfBoundsException("index: " + i12 + " (expected: 0 or 1)");
            }
            setSection(i11, arrayListNewRecordList);
            return;
        }
        ((List) objSectionAt).add(i12, dnsRecord);
    }
}
