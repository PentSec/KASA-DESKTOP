package org.quartz;

/* JADX INFO: loaded from: classes8.dex */
public class ObjectAlreadyExistsException extends JobPersistenceException {
    private static final long serialVersionUID = -558301282071659896L;

    public ObjectAlreadyExistsException(String str) {
        super(str);
    }

    public ObjectAlreadyExistsException(JobDetail jobDetail) {
        super("Unable to store Job : '" + jobDetail.getKey() + "', because one already exists with this identification.");
    }

    public ObjectAlreadyExistsException(Trigger trigger) {
        super("Unable to store Trigger with name: '" + trigger.getKey().getName() + "' and group: '" + trigger.getKey().getGroup() + "', because one already exists with this identification.");
    }
}
