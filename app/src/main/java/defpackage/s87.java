package defpackage;

import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s87 {
    public final t87 a;
    public final String b;
    public boolean c;
    public o87 d;
    public final ArrayList e = new ArrayList();
    public boolean f;

    public s87(t87 t87Var, String str) {
        this.a = t87Var;
        this.b = str;
    }

    public static void c(s87 s87Var, String str, long j, x83 x83Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        boolean z = (i & 4) != 0;
        s87Var.getClass();
        str.getClass();
        x83Var.getClass();
        s87Var.d(new q06(str, z, x83Var), j);
    }

    public final void a() {
        t87 t87Var = this.a;
        TimeZone timeZone = n18.a;
        synchronized (t87Var) {
            if (b()) {
                this.a.c(this);
            }
        }
    }

    public final boolean b() {
        o87 o87Var = this.d;
        if (o87Var != null && o87Var.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((o87) arrayList.get(size)).b) {
                Logger logger = this.a.b;
                o87 o87Var2 = (o87) arrayList.get(size);
                if (logger.isLoggable(Level.FINE)) {
                    q8a.a(logger, o87Var2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void d(o87 o87Var, long j) {
        o87Var.getClass();
        synchronized (this.a) {
            if (!this.c) {
                if (e(o87Var, j, false)) {
                    this.a.c(this);
                }
                return;
            }
            boolean z = o87Var.b;
            Logger logger = this.a.b;
            if (z) {
                if (logger.isLoggable(Level.FINE)) {
                    q8a.a(logger, o87Var, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (logger.isLoggable(Level.FINE)) {
                    q8a.a(logger, o87Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075 A[LOOP:0: B:23:0x0063->B:27:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0079 A[EDGE_INSN: B:39:0x0079->B:29:0x0079 BREAK  A[LOOP:0: B:23:0x0063->B:27:0x0075], SYNTHETIC] */
    public final boolean e(o87 o87Var, long j, boolean z) {
        int size;
        int size2;
        int i;
        Object obj;
        String strConcat;
        Logger logger = this.a.b;
        o87Var.getClass();
        s87 s87Var = o87Var.c;
        if (s87Var != this) {
            if (s87Var != null) {
                ev2.r("task is in multiple queues");
                return false;
            }
            o87Var.c = this;
        }
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.e;
        int iIndexOf = arrayList.indexOf(o87Var);
        if (iIndexOf == -1) {
            o87Var.d = j2;
            if (logger.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(q8a.c(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(q8a.c(j2 - jNanoTime));
                }
                q8a.a(logger, o87Var, this, strConcat);
            }
            size = arrayList.size();
            size2 = 0;
            i = 0;
            while (true) {
                if (i < size) {
                    size2 = -1;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                if (((o87) obj).d - jNanoTime > j) {
                    break;
                }
                size2++;
            }
            if (size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(size2, o87Var);
            if (size2 == 0) {
                return true;
            }
        } else if (o87Var.d > j2) {
            arrayList.remove(iIndexOf);
            o87Var.d = j2;
            if (logger.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(q8a.c(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(q8a.c(j2 - jNanoTime));
                }
                q8a.a(logger, o87Var, this, strConcat);
            }
            size = arrayList.size();
            size2 = 0;
            i = 0;
            while (true) {
                if (i < size) {
                    size2 = -1;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                if (((o87) obj).d - jNanoTime > j) {
                    break;
                    break;
                }
                size2++;
            }
            if (size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(size2, o87Var);
            if (size2 == 0) {
                return true;
            }
        } else if (logger.isLoggable(Level.FINE)) {
            q8a.a(logger, o87Var, this, "already scheduled");
            return false;
        }
        return false;
    }

    public final void f() {
        t87 t87Var = this.a;
        TimeZone timeZone = n18.a;
        synchronized (t87Var) {
            this.c = true;
            if (b()) {
                this.a.c(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
