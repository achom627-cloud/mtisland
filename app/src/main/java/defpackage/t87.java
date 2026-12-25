package defpackage;

import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t87 {
    public static final Logger k;
    public static final t87 l;
    public final zm4 a;
    public final Logger b;
    public int c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public final ArrayList h;
    public final ArrayList i;
    public final rc j;

    static {
        Logger logger = Logger.getLogger(t87.class.getName());
        logger.getClass();
        k = logger;
        m18 m18Var = new m18(kq5.q(new StringBuilder(), n18.b, " TaskRunner"), true);
        zm4 zm4Var = new zm4();
        zm4Var.U = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), m18Var);
        l = new t87(zm4Var);
    }

    public t87(zm4 zm4Var) {
        Logger logger = k;
        logger.getClass();
        this.a = zm4Var;
        this.b = logger;
        this.c = 10000;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new rc(13, this);
    }

    public static final void a(t87 t87Var, o87 o87Var, long j, boolean z) {
        TimeZone timeZone = n18.a;
        s87 s87Var = o87Var.c;
        s87Var.getClass();
        if (s87Var.d != o87Var) {
            ev2.r("Check failed.");
            return;
        }
        boolean z2 = s87Var.f;
        s87Var.f = false;
        s87Var.d = null;
        t87Var.h.remove(s87Var);
        if (j != -1 && !z2 && !s87Var.c) {
            s87Var.e(o87Var, j, true);
        }
        if (s87Var.e.isEmpty()) {
            return;
        }
        t87Var.i.add(s87Var);
        if (z) {
            return;
        }
        t87Var.e();
    }

    public final o87 b() {
        long j;
        o87 o87Var;
        boolean z;
        TimeZone timeZone = n18.a;
        while (true) {
            ArrayList arrayList = this.i;
            if (arrayList.isEmpty()) {
                return null;
            }
            long jNanoTime = System.nanoTime();
            int size = arrayList.size();
            long jMin = Long.MAX_VALUE;
            int i = 0;
            o87 o87Var2 = null;
            while (true) {
                if (i >= size) {
                    j = jNanoTime;
                    o87Var = null;
                    z = false;
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                o87 o87Var3 = (o87) ((s87) obj).e.get(0);
                j = jNanoTime;
                o87Var = null;
                long jMax = Math.max(0L, o87Var3.d - j);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (o87Var2 != null) {
                        z = true;
                        break;
                    }
                    o87Var2 = o87Var3;
                }
                jNanoTime = j;
            }
            ArrayList arrayList2 = this.h;
            if (o87Var2 != null) {
                TimeZone timeZone2 = n18.a;
                o87Var2.d = -1L;
                s87 s87Var = o87Var2.c;
                s87Var.getClass();
                s87Var.e.remove(o87Var2);
                arrayList.remove(s87Var);
                s87Var.d = o87Var2;
                arrayList2.add(s87Var);
                if (z || (!this.d && !arrayList.isEmpty())) {
                    e();
                }
                return o87Var2;
            }
            if (this.d) {
                if (jMin >= this.e - j) {
                    return o87Var;
                }
                notify();
                return o87Var;
            }
            this.d = true;
            this.e = j + jMin;
            try {
                try {
                    TimeZone timeZone3 = n18.a;
                    if (jMin > 0) {
                        long j2 = jMin / 1000000;
                        long j3 = jMin - (1000000 * j2);
                        if (j2 > 0 || jMin > 0) {
                            wait(j2, (int) j3);
                        }
                    }
                } catch (InterruptedException unused) {
                    TimeZone timeZone4 = n18.a;
                    for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
                        ((s87) arrayList2.get(size2)).b();
                    }
                    for (int size3 = arrayList.size() - 1; -1 < size3; size3--) {
                        s87 s87Var2 = (s87) arrayList.get(size3);
                        s87Var2.b();
                        if (s87Var2.e.isEmpty()) {
                            arrayList.remove(size3);
                        }
                    }
                }
                this.d = false;
            } catch (Throwable th) {
                this.d = false;
                throw th;
            }
        }
    }

    public final void c(s87 s87Var) {
        s87Var.getClass();
        TimeZone timeZone = n18.a;
        if (s87Var.d == null) {
            boolean zIsEmpty = s87Var.e.isEmpty();
            ArrayList arrayList = this.i;
            if (zIsEmpty) {
                arrayList.remove(s87Var);
            } else {
                byte[] bArr = l18.a;
                arrayList.getClass();
                if (!arrayList.contains(s87Var)) {
                    arrayList.add(s87Var);
                }
            }
        }
        if (this.d) {
            notify();
        } else {
            e();
        }
    }

    public final s87 d() {
        int i;
        synchronized (this) {
            i = this.c;
            this.c = i + 1;
        }
        return new s87(this, kq5.n("Q", i));
    }

    public final void e() {
        TimeZone timeZone = n18.a;
        int i = this.f;
        if (i > this.g) {
            return;
        }
        this.f = i + 1;
        rc rcVar = this.j;
        rcVar.getClass();
        ((ThreadPoolExecutor) this.a.U).execute(rcVar);
    }
}
