package defpackage;

import android.util.CloseGuard;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zp2 {
    public static final long[] e = new long[0];
    public long a;
    public final Object b;
    public final Object c;
    public final Serializable d;

    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Serializable, long[]] */
    public zp2(rl6 rl6Var, mn mnVar) {
        rl6Var.getClass();
        this.b = rl6Var;
        this.c = mnVar;
        int iD = rl6Var.d();
        if (iD <= 64) {
            this.a = iD != 64 ? (-1) << iD : 0L;
            this.d = e;
            return;
        }
        this.a = 0L;
        int i = (iD - 1) >>> 6;
        ?? r3 = new long[i];
        if ((iD & 63) != 0) {
            r3[i - 1] = (-1) << iD;
        }
        this.d = r3;
    }

    public int a(p06 p06Var, long j) {
        TimeZone timeZone = n18.a;
        ArrayList arrayList = p06Var.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                op3 op3Var = p06Var.c.a.h;
                kb kbVar = xl5.a;
                kb kbVar2 = xl5.a;
                Object obj = ((m06) reference).a;
                kbVar2.getClass();
                obj.getClass();
                ((CloseGuard) obj).warnIfOpen();
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    p06Var.q = j - this.a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    public zp2(t87 t87Var) {
        t87Var.getClass();
        TimeUnit.MINUTES.getClass();
        this.a = 300000000000L;
        this.b = t87Var.d();
        this.c = new q06(this, kq5.q(new StringBuilder(), n18.b, " ConnectionPool connection closer"));
        this.d = new ConcurrentLinkedQueue();
    }
}
