package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hy2 implements iw2 {
    public final d16 U;
    public final t87 V;
    public long W;
    public final CopyOnWriteArrayList X;
    public final LinkedBlockingDeque Y;

    public hy2(d16 d16Var, t87 t87Var) {
        t87Var.getClass();
        this.U = d16Var;
        this.V = t87Var;
        this.W = Long.MIN_VALUE;
        this.X = new CopyOnWriteArrayList();
        this.Y = new LinkedBlockingDeque();
    }

    public final void a() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.X;
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            b96 b96Var = (b96) it.next();
            b96Var.cancel();
            b96 b96VarA = b96Var.a();
            if (b96VarA != null) {
                this.U.p.addLast(b96VarA);
            }
        }
        copyOnWriteArrayList.clear();
    }

    public final a96 b() {
        b96 cy2Var;
        d16 d16Var = this.U;
        if (d16Var.a(null)) {
            try {
                cy2Var = d16Var.b();
            } catch (Throwable th) {
                cy2Var = new cy2(th);
            }
            if (cy2Var.e()) {
                return new a96(cy2Var, (Throwable) null, 6);
            }
            if (cy2Var instanceof cy2) {
                return ((cy2) cy2Var).a;
            }
            this.X.add(cy2Var);
            this.V.d().d(new gy2(n18.b + " connect " + d16Var.i.h.f(), cy2Var, this), 0L);
        }
        return null;
    }

    @Override // defpackage.iw2
    public final p06 d() throws IOException {
        a96 a96VarB;
        long j;
        a96 a96Var;
        IOException iOException = null;
        while (true) {
            try {
                if (this.X.isEmpty() && !this.U.a(null)) {
                    break;
                }
                if (this.U.k.l0) {
                    throw new IOException("Canceled");
                }
                zm4 zm4Var = this.V.a;
                long jNanoTime = System.nanoTime();
                long j2 = this.W - jNanoTime;
                if (this.X.isEmpty() || j2 <= 0) {
                    a96VarB = b();
                    j = 250000000;
                    this.W = jNanoTime + 250000000;
                } else {
                    j = j2;
                    a96VarB = null;
                }
                if (a96VarB == null) {
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.X;
                    if (copyOnWriteArrayList.isEmpty() || (a96Var = (a96) this.Y.poll(j, timeUnit)) == null) {
                        a96VarB = null;
                    } else {
                        copyOnWriteArrayList.remove(a96Var.a);
                        a96VarB = a96Var;
                    }
                    if (a96VarB == null) {
                    }
                }
                boolean z = false;
                if (a96VarB.b == null && a96VarB.c == null) {
                    a();
                    if (!a96VarB.a.e()) {
                        a96VarB = a96VarB.a.c();
                    }
                    if (a96VarB.b == null && a96VarB.c == null) {
                        z = true;
                    }
                    if (z) {
                        p06 p06VarD = a96VarB.a.d();
                        a();
                        return p06VarD;
                    }
                }
                Throwable th = a96VarB.c;
                if (th != null) {
                    if (!(th instanceof IOException)) {
                        throw th;
                    }
                    if (iOException == null) {
                        iOException = (IOException) th;
                    } else {
                        fv9.a(iOException, th);
                    }
                    if (((IOException) th) instanceof pm2) {
                        break;
                    }
                }
                b96 b96Var = a96VarB.b;
                if (b96Var != null) {
                    this.U.p.addFirst(b96Var);
                }
            } catch (Throwable th2) {
                a();
                throw th2;
            }
        }
        a();
        iOException.getClass();
        throw iOException;
    }

    @Override // defpackage.iw2
    public final d16 h() {
        return this.U;
    }
}
