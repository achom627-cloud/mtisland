package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class se2 implements AutoCloseable {
    public static final p26 l0 = new p26("[a-z0-9_-]{1,120}");
    public final aj5 U;
    public final long V;
    public final aj5 W;
    public final aj5 X;
    public final aj5 Y;
    public final LinkedHashMap Z;
    public final lc0 a0;
    public final Object b0;
    public long c0;
    public int d0;
    public i06 e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final re2 k0;

    public se2(long j, tz2 tz2Var, aj5 aj5Var) {
        this.U = aj5Var;
        this.V = j;
        if (j <= 0) {
            ev2.o("maxSize <= 0");
            throw null;
        }
        this.W = aj5Var.e("journal");
        this.X = aj5Var.e("journal.tmp");
        this.Y = aj5Var.e("journal.bkp");
        this.Z = new LinkedHashMap(0, 0.75f, true);
        y37 y37VarA = e7a.a();
        da2 da2Var = af2.a;
        o92 o92Var = o92.W;
        yq1 yq1Var = zq1.V;
        this.a0 = l69.a(e69.h(y37VarA, o92Var.u0(1)));
        this.b0 = new Object();
        this.k0 = new re2(tz2Var);
    }

    public static void Q(String str) {
        if (l0.c(str)) {
            return;
        }
        ev2.g(kq5.o("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0111 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x0013, B:12:0x001a, B:14:0x0022, B:16:0x0032, B:24:0x0040, B:27:0x005a, B:29:0x0069, B:31:0x0079, B:33:0x0080, B:28:0x005e, B:37:0x00a0, B:39:0x00a7, B:42:0x00ac, B:44:0x00bd, B:47:0x00c2, B:52:0x00fd, B:54:0x0108, B:58:0x0111, B:48:0x00da, B:50:0x00ef, B:51:0x00fa, B:36:0x0090, B:61:0x0116, B:62:0x011d), top: B:65:0x0003 }] */
    public static final void g(se2 se2Var, j30 j30Var, boolean z) {
        synchronized (se2Var.b0) {
            pe2 pe2Var = (pe2) j30Var.c;
            if (!oz3.d(pe2Var.g, j30Var)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z || pe2Var.f) {
                for (int i = 0; i < 2; i++) {
                    se2Var.k0.y((aj5) pe2Var.d.get(i));
                }
            } else {
                for (int i2 = 0; i2 < 2; i2++) {
                    if (((boolean[]) j30Var.d)[i2] && !se2Var.k0.z((aj5) pe2Var.d.get(i2))) {
                        j30Var.d(false);
                        return;
                    }
                }
                for (int i3 = 0; i3 < 2; i3++) {
                    aj5 aj5Var = (aj5) pe2Var.d.get(i3);
                    aj5 aj5Var2 = (aj5) pe2Var.c.get(i3);
                    boolean z2 = se2Var.k0.z(aj5Var);
                    re2 re2Var = se2Var.k0;
                    if (z2) {
                        re2Var.h(aj5Var, aj5Var2);
                    } else {
                        ry9.e(re2Var, (aj5) pe2Var.c.get(i3));
                    }
                    long j = pe2Var.b[i3];
                    Long l = (Long) se2Var.k0.F(aj5Var2).e;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    pe2Var.b[i3] = jLongValue;
                    se2Var.c0 = (se2Var.c0 - j) + jLongValue;
                }
            }
            pe2Var.g = null;
            if (pe2Var.f) {
                se2Var.G(pe2Var);
                return;
            }
            se2Var.d0++;
            i06 i06Var = se2Var.e0;
            i06Var.getClass();
            if (z || pe2Var.e) {
                pe2Var.e = true;
                i06Var.n0("CLEAN");
                i06Var.writeByte(32);
                i06Var.n0(pe2Var.a);
                for (long j2 : pe2Var.b) {
                    i06Var.writeByte(32);
                    i06Var.h(j2);
                }
                i06Var.writeByte(10);
            } else {
                se2Var.Z.remove(pe2Var.a);
                i06Var.n0("REMOVE");
                i06Var.writeByte(32);
                i06Var.n0(pe2Var.a);
                i06Var.writeByte(10);
            }
            i06Var.flush();
            if (se2Var.c0 > se2Var.V) {
                se2Var.v();
            } else if (se2Var.d0 >= 2000) {
                se2Var.v();
            }
        }
    }

    public final void E() throws Throwable {
        k06 k06VarH = f79.h(this.k0.T(this.W));
        try {
            String strW = k06VarH.W(Long.MAX_VALUE);
            String strW2 = k06VarH.W(Long.MAX_VALUE);
            String strW3 = k06VarH.W(Long.MAX_VALUE);
            String strW4 = k06VarH.W(Long.MAX_VALUE);
            String strW5 = k06VarH.W(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strW) || !"1".equals(strW2) || !oz3.d(String.valueOf(3), strW3) || !oz3.d(String.valueOf(2), strW4) || strW5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strW + ", " + strW2 + ", " + strW3 + ", " + strW4 + ", " + strW5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    F(k06VarH.W(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.d0 = i - this.Z.size();
                    if (k06VarH.J()) {
                        this.e0 = y();
                    } else {
                        R();
                    }
                    try {
                        k06VarH.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                k06VarH.close();
            } catch (Throwable th3) {
                fv9.a(th, th3);
            }
        }
        if (th != null) {
            throw th;
        }
    }

    public final void F(String str) throws IOException {
        String strSubstring;
        int iD = r27.D(str, ' ', 0, 6);
        if (iD == -1) {
            e83.i("unexpected journal line: ".concat(str));
            return;
        }
        int i = iD + 1;
        int iD2 = r27.D(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.Z;
        if (iD2 == -1) {
            strSubstring = str.substring(i);
            if (iD == 6 && y27.t(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iD2);
        }
        Object pe2Var = linkedHashMap.get(strSubstring);
        if (pe2Var == null) {
            pe2Var = new pe2(this, strSubstring);
            linkedHashMap.put(strSubstring, pe2Var);
        }
        pe2 pe2Var2 = (pe2) pe2Var;
        if (iD2 == -1 || iD != 5 || !y27.t(str, "CLEAN", false)) {
            if (iD2 == -1 && iD == 5 && y27.t(str, "DIRTY", false)) {
                pe2Var2.g = new j30(this, pe2Var2);
                return;
            } else {
                if (iD2 == -1 && iD == 4 && y27.t(str, "READ", false)) {
                    return;
                }
                e83.i("unexpected journal line: ".concat(str));
                return;
            }
        }
        List listQ = r27.Q(str.substring(iD2 + 1), new char[]{' '});
        pe2Var2.e = true;
        pe2Var2.g = null;
        if (listQ.size() != 2) {
            b66.k(listQ, "unexpected journal line: ");
            return;
        }
        try {
            int size = listQ.size();
            for (int i2 = 0; i2 < size; i2++) {
                pe2Var2.b[i2] = Long.parseLong((String) listQ.get(i2));
            }
        } catch (NumberFormatException unused) {
            b66.k(listQ, "unexpected journal line: ");
        }
    }

    public final void G(pe2 pe2Var) {
        i06 i06Var;
        int i = pe2Var.h;
        String str = pe2Var.a;
        if (i > 0 && (i06Var = this.e0) != null) {
            i06Var.n0("DIRTY");
            i06Var.writeByte(32);
            i06Var.n0(str);
            i06Var.writeByte(10);
            i06Var.flush();
        }
        if (pe2Var.h > 0 || pe2Var.g != null) {
            pe2Var.f = true;
            return;
        }
        for (int i2 = 0; i2 < 2; i2++) {
            this.k0.y((aj5) pe2Var.c.get(i2));
            long j = this.c0;
            long[] jArr = pe2Var.b;
            this.c0 = j - jArr[i2];
            jArr[i2] = 0;
        }
        this.d0++;
        i06 i06Var2 = this.e0;
        if (i06Var2 != null) {
            i06Var2.n0("REMOVE");
            i06Var2.writeByte(32);
            i06Var2.n0(str);
            i06Var2.writeByte(10);
            i06Var2.flush();
        }
        this.Z.remove(str);
        if (this.d0 >= 2000) {
            v();
        }
    }

    public final void I() {
        while (this.c0 > this.V) {
            for (pe2 pe2Var : this.Z.values()) {
                if (!pe2Var.f) {
                    G(pe2Var);
                }
            }
            return;
        }
        this.i0 = false;
    }

    public final void R() {
        synchronized (this.b0) {
            try {
                i06 i06Var = this.e0;
                if (i06Var != null) {
                    i06Var.close();
                }
                ft6 ft6VarR = this.k0.R(this.X, false);
                ft6VarR.getClass();
                i06 i06Var2 = new i06(ft6VarR);
                try {
                    i06Var2.n0("libcore.io.DiskLruCache");
                    i06Var2.writeByte(10);
                    i06Var2.n0("1");
                    i06Var2.writeByte(10);
                    i06Var2.h(3L);
                    i06Var2.writeByte(10);
                    i06Var2.h(2L);
                    i06Var2.writeByte(10);
                    i06Var2.writeByte(10);
                    for (pe2 pe2Var : this.Z.values()) {
                        if (pe2Var.g != null) {
                            i06Var2.n0("DIRTY");
                            i06Var2.writeByte(32);
                            i06Var2.n0(pe2Var.a);
                            i06Var2.writeByte(10);
                        } else {
                            i06Var2.n0("CLEAN");
                            i06Var2.writeByte(32);
                            i06Var2.n0(pe2Var.a);
                            for (long j : pe2Var.b) {
                                i06Var2.writeByte(32);
                                i06Var2.h(j);
                            }
                            i06Var2.writeByte(10);
                        }
                    }
                    try {
                        i06Var2.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        i06Var2.close();
                    } catch (Throwable th3) {
                        fv9.a(th, th3);
                    }
                }
                if (th != null) {
                    throw th;
                }
                boolean z = this.k0.z(this.W);
                re2 re2Var = this.k0;
                if (z) {
                    re2Var.h(this.W, this.Y);
                    this.k0.h(this.X, this.W);
                    this.k0.y(this.Y);
                } else {
                    re2Var.h(this.X, this.W);
                }
                this.e0 = y();
                this.d0 = 0;
                this.f0 = false;
                this.j0 = false;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.b0) {
            try {
                if (this.g0 && !this.h0) {
                    for (pe2 pe2Var : (pe2[]) this.Z.values().toArray(new pe2[0])) {
                        j30 j30Var = pe2Var.g;
                        if (j30Var != null) {
                            pe2 pe2Var2 = (pe2) j30Var.c;
                            if (oz3.d(pe2Var2.g, j30Var)) {
                                pe2Var2.f = true;
                            }
                        }
                    }
                    I();
                    l69.c(this.a0, null);
                    i06 i06Var = this.e0;
                    i06Var.getClass();
                    i06Var.close();
                    this.e0 = null;
                    this.h0 = true;
                    return;
                }
                this.h0 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final j30 h(String str) {
        synchronized (this.b0) {
            if (this.h0) {
                throw new IllegalStateException("cache is closed");
            }
            Q(str);
            r();
            pe2 pe2Var = (pe2) this.Z.get(str);
            if ((pe2Var != null ? pe2Var.g : null) != null) {
                return null;
            }
            if (pe2Var != null && pe2Var.h != 0) {
                return null;
            }
            if (!this.i0 && !this.j0) {
                i06 i06Var = this.e0;
                i06Var.getClass();
                i06Var.n0("DIRTY");
                i06Var.writeByte(32);
                i06Var.n0(str);
                i06Var.writeByte(10);
                i06Var.flush();
                if (this.f0) {
                    return null;
                }
                if (pe2Var == null) {
                    pe2Var = new pe2(this, str);
                    this.Z.put(str, pe2Var);
                }
                j30 j30Var = new j30(this, pe2Var);
                pe2Var.g = j30Var;
                return j30Var;
            }
            v();
            return null;
        }
    }

    public final qe2 m(String str) {
        qe2 qe2VarA;
        synchronized (this.b0) {
            if (this.h0) {
                throw new IllegalStateException("cache is closed");
            }
            Q(str);
            r();
            pe2 pe2Var = (pe2) this.Z.get(str);
            if (pe2Var != null && (qe2VarA = pe2Var.a()) != null) {
                boolean z = true;
                this.d0++;
                i06 i06Var = this.e0;
                i06Var.getClass();
                i06Var.n0("READ");
                i06Var.writeByte(32);
                i06Var.n0(str);
                i06Var.writeByte(10);
                i06Var.flush();
                if (this.d0 < 2000) {
                    z = false;
                }
                if (z) {
                    v();
                }
                return qe2VarA;
            }
            return null;
        }
    }

    public final void r() {
        synchronized (this.b0) {
            try {
                if (this.g0) {
                    return;
                }
                this.k0.y(this.X);
                if (this.k0.z(this.Y)) {
                    boolean z = this.k0.z(this.W);
                    re2 re2Var = this.k0;
                    aj5 aj5Var = this.Y;
                    if (z) {
                        re2Var.y(aj5Var);
                    } else {
                        re2Var.h(aj5Var, this.W);
                    }
                }
                if (this.k0.z(this.W)) {
                    try {
                        E();
                        z();
                        this.g0 = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            close();
                            ry9.f(this.k0, this.U);
                            this.h0 = false;
                            R();
                            this.g0 = true;
                        } catch (Throwable th) {
                            this.h0 = false;
                            throw th;
                        }
                    }
                }
                R();
                this.g0 = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void v() {
        t7a.e(this.a0, null, null, new i7(this, (rp1) null, 9), 3);
    }

    public final i06 y() {
        re2 re2Var = this.k0;
        re2Var.getClass();
        aj5 aj5Var = this.W;
        aj5Var.getClass();
        return new i06(new jy2(re2Var.W.g(aj5Var), new ip1(5, this)));
    }

    public final void z() {
        Iterator it = this.Z.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            pe2 pe2Var = (pe2) it.next();
            int i = 0;
            if (pe2Var.g == null) {
                while (i < 2) {
                    j += pe2Var.b[i];
                    i++;
                }
            } else {
                pe2Var.g = null;
                while (i < 2) {
                    aj5 aj5Var = (aj5) pe2Var.c.get(i);
                    re2 re2Var = this.k0;
                    re2Var.y(aj5Var);
                    re2Var.y((aj5) pe2Var.d.get(i));
                    i++;
                }
                it.remove();
            }
        }
        this.c0 = j;
    }
}
