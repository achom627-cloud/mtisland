package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lm3 implements hw2 {
    public static final List g = n18.j(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"});
    public static final List h = n18.j(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});
    public final p06 a;
    public final z06 b;
    public final km3 c;
    public volatile rm3 d;
    public final cx5 e;
    public volatile boolean f;

    public lm3(z95 z95Var, p06 p06Var, z06 z06Var, km3 km3Var) {
        km3Var.getClass();
        this.a = p06Var;
        this.b = z06Var;
        this.c = km3Var;
        List list = z95Var.r;
        cx5 cx5Var = cx5.a0;
        this.e = list.contains(cx5Var) ? cx5Var : cx5.Z;
    }

    @Override // defpackage.hw2
    public final ix6 a(w56 w56Var) {
        rm3 rm3Var = this.d;
        rm3Var.getClass();
        return rm3Var.b0;
    }

    @Override // defpackage.hw2
    public final void b(l46 l46Var) throws IOException {
        int i;
        rm3 rm3Var;
        boolean z;
        l46Var.getClass();
        if (this.d != null) {
            return;
        }
        boolean z2 = l46Var.d != null;
        gj3 gj3Var = l46Var.c;
        ArrayList arrayList = new ArrayList(gj3Var.size() + 4);
        arrayList.add(new bj3(bj3.f, l46Var.b));
        ic0 ic0Var = bj3.g;
        op3 op3Var = l46Var.a;
        op3Var.getClass();
        String strB = op3Var.b();
        String strD = op3Var.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new bj3(ic0Var, strB));
        String strB2 = gj3Var.b("Host");
        if (strB2 != null) {
            arrayList.add(new bj3(bj3.i, strB2));
        }
        arrayList.add(new bj3(bj3.h, op3Var.a));
        int size = gj3Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strC = gj3Var.c(i2);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strC.toLowerCase(locale);
            lowerCase.getClass();
            if (!g.contains(lowerCase) || (lowerCase.equals("te") && gj3Var.h(i2).equals("trailers"))) {
                arrayList.add(new bj3(lowerCase, gj3Var.h(i2)));
            }
        }
        km3 km3Var = this.c;
        km3Var.getClass();
        boolean z3 = !z2;
        synchronized (km3Var.q0) {
            synchronized (km3Var) {
                try {
                    if (km3Var.Y > 1073741823) {
                        km3Var.r(pt2.a0);
                    }
                    if (km3Var.Z) {
                        throw new om1();
                    }
                    i = km3Var.Y;
                    km3Var.Y = i + 2;
                    rm3Var = new rm3(i, km3Var, z3, false, null);
                    z = !z2 || km3Var.n0 >= km3Var.o0 || rm3Var.X >= rm3Var.Y;
                    if (rm3Var.j()) {
                        km3Var.V.put(Integer.valueOf(i), rm3Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            km3Var.q0.v(z3, i, arrayList);
        }
        if (z) {
            km3Var.q0.flush();
        }
        this.d = rm3Var;
        boolean z4 = this.f;
        rm3 rm3Var2 = this.d;
        if (z4) {
            rm3Var2.getClass();
            rm3Var2.g(pt2.b0);
            e83.i("Canceled");
            return;
        }
        rm3Var2.getClass();
        qm3 qm3Var = rm3Var2.d0;
        long j = this.b.g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        qm3Var.g(j, timeUnit);
        rm3 rm3Var3 = this.d;
        rm3Var3.getClass();
        rm3Var3.e0.g(this.b.h, timeUnit);
    }

    @Override // defpackage.hw2
    public final void c() {
        rm3 rm3Var = this.d;
        rm3Var.getClass();
        rm3Var.c0.close();
    }

    @Override // defpackage.hw2
    public final void cancel() {
        this.f = true;
        rm3 rm3Var = this.d;
        if (rm3Var != null) {
            rm3Var.g(pt2.b0);
        }
    }

    @Override // defpackage.hw2
    public final boolean d() {
        boolean z;
        rm3 rm3Var = this.d;
        if (rm3Var != null) {
            synchronized (rm3Var) {
                pm3 pm3Var = rm3Var.b0;
                z = pm3Var.V && pm3Var.X.J();
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.hw2
    public final void e() {
        this.c.q0.flush();
    }

    @Override // defpackage.hw2
    public final yw6 f() {
        rm3 rm3Var = this.d;
        rm3Var.getClass();
        return rm3Var;
    }

    @Override // defpackage.hw2
    public final gw2 g() {
        return this.a;
    }

    @Override // defpackage.hw2
    public final long h(w56 w56Var) {
        if (rn3.a(w56Var)) {
            return n18.e(w56Var);
        }
        return 0L;
    }

    @Override // defpackage.hw2
    public final ft6 i(l46 l46Var, long j) {
        l46Var.getClass();
        rm3 rm3Var = this.d;
        rm3Var.getClass();
        return rm3Var.c0;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    @Override // defpackage.hw2
    public final v56 j(boolean z) throws IOException {
        gj3 gj3Var;
        boolean z2;
        rm3 rm3Var = this.d;
        if (rm3Var == null) {
            e83.i("stream wasn't created");
            return null;
        }
        synchronized (rm3Var) {
            while (true) {
                if (!rm3Var.Z.isEmpty() || rm3Var.h() != null) {
                    break;
                }
                if (!z) {
                    rm3Var.V.getClass();
                    om3 om3Var = rm3Var.c0;
                    z2 = om3Var.W || om3Var.U;
                }
                if (z2) {
                    rm3Var.d0.h();
                }
                try {
                    try {
                        rm3Var.wait();
                        if (z2) {
                            rm3Var.d0.l();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    if (z2) {
                        rm3Var.d0.l();
                    }
                    throw th;
                }
            }
            if (rm3Var.Z.isEmpty()) {
                IOException iOException = rm3Var.g0;
                if (iOException != null) {
                    throw iOException;
                }
                pt2 pt2VarH = rm3Var.h();
                pt2VarH.getClass();
                throw new w17(pt2VarH);
            }
            Object objRemoveFirst = rm3Var.Z.removeFirst();
            objRemoveFirst.getClass();
            gj3Var = (gj3) objRemoveFirst;
        }
        cx5 cx5Var = this.e;
        cx5Var.getClass();
        ArrayList arrayList = new ArrayList(20);
        int size = gj3Var.size();
        cf cfVarD = null;
        for (int i = 0; i < size; i++) {
            String strC = gj3Var.c(i);
            String strH = gj3Var.h(i);
            if (strC.equals(":status")) {
                cfVarD = z5a.d("HTTP/1.1 ".concat(strH));
            } else if (!h.contains(strC)) {
                arrayList.add(strC);
                arrayList.add(r27.Z(strH).toString());
            }
        }
        if (cfVarD == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        v56 v56Var = new v56();
        v56Var.b = cx5Var;
        v56Var.c = cfVarD.V;
        v56Var.d = (String) cfVarD.X;
        v56Var.f = new gj3((String[]) arrayList.toArray(new String[0])).e();
        if (z && v56Var.c == 100) {
            return null;
        }
        return v56Var;
    }
}
