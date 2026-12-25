package defpackage;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xh implements ThreadFactory {
    public final /* synthetic */ ThreadFactory a;
    public final /* synthetic */ String b;
    public final /* synthetic */ lu c;

    public /* synthetic */ xh(ThreadFactory threadFactory, String str, lu luVar) {
        this.a = threadFactory;
        this.b = str;
        this.c = luVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.a.newThread(runnable);
        threadNewThread.getClass();
        threadNewThread.setName(this.b + r27.M(String.valueOf(lu.b.incrementAndGet(this.c)), 2));
        return threadNewThread;
    }
}
