package defpackage;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q06 extends o87 {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q06(zp2 zp2Var, String str) {
        super(str, true);
        this.f = zp2Var;
    }

    @Override // defpackage.o87
    public final long a() {
        switch (this.e) {
            case 0:
                zp2 zp2Var = (zp2) this.f;
                long jNanoTime = System.nanoTime();
                long j = (jNanoTime - zp2Var.a) + 1;
                Iterator it = ((ConcurrentLinkedQueue) zp2Var.d).iterator();
                it.getClass();
                p06 p06Var = null;
                long j2 = Long.MAX_VALUE;
                int i = 0;
                p06 p06Var2 = null;
                p06 p06Var3 = null;
                int i2 = 0;
                while (it.hasNext()) {
                    p06 p06Var4 = (p06) it.next();
                    p06Var4.getClass();
                    synchronized (p06Var4) {
                        if (zp2Var.a(p06Var4, jNanoTime) > 0) {
                            i2++;
                        } else {
                            long j3 = p06Var4.q;
                            if (j3 < j) {
                                j = j3;
                                p06Var2 = p06Var4;
                            }
                            i++;
                            if (j3 < j2) {
                                j2 = j3;
                                p06Var3 = p06Var4;
                            }
                        }
                    }
                }
                if (p06Var2 != null) {
                    p06Var = p06Var2;
                } else if (i > 5) {
                    j = j2;
                    p06Var = p06Var3;
                } else {
                    j = -1;
                }
                if (p06Var == null) {
                    if (p06Var3 != null) {
                        return (j2 + zp2Var.a) - jNanoTime;
                    }
                    if (i2 > 0) {
                        return zp2Var.a;
                    }
                    return -1L;
                }
                synchronized (p06Var) {
                    if (p06Var.p.isEmpty() && p06Var.q == j) {
                        p06Var.j = true;
                        ((ConcurrentLinkedQueue) zp2Var.d).remove(p06Var);
                        n18.c(p06Var.e);
                        if (!((ConcurrentLinkedQueue) zp2Var.d).isEmpty()) {
                            return 0L;
                        }
                        ((s87) zp2Var.b).a();
                        return 0L;
                    }
                    return 0L;
                }
            default:
                ((x83) this.f).c();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q06(String str, boolean z, x83 x83Var) {
        super(str, z);
        this.f = x83Var;
    }
}
