package defpackage;

import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x08 extends tz2 {
    public static final aj5 Z;
    public final aj5 W;
    public final tz2 X;
    public final LinkedHashMap Y;

    static {
        String str = aj5.V;
        Z = sv4.l("/", false);
    }

    public x08(aj5 aj5Var, tz2 tz2Var, LinkedHashMap linkedHashMap) {
        tz2Var.getClass();
        this.W = aj5Var;
        this.X = tz2Var;
        this.Y = linkedHashMap;
    }

    @Override // defpackage.tz2
    public final List E(aj5 aj5Var) throws IOException {
        aj5 aj5Var2 = Z;
        aj5Var2.getClass();
        w08 w08Var = (w08) this.Y.get(c.b(aj5Var2, aj5Var, true));
        if (w08Var != null) {
            return df1.m0(w08Var.q);
        }
        b66.k(aj5Var, "not a directory: ");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00cf  */
    @Override // defpackage.tz2
    public final kz2 G(aj5 aj5Var) throws Throwable {
        Long lValueOf;
        Long lValueOf2;
        Long l;
        Long lValueOf3;
        Throwable th;
        Throwable th2;
        aj5Var.getClass();
        aj5 aj5Var2 = Z;
        aj5Var2.getClass();
        w08 w08VarM = (w08) this.Y.get(c.b(aj5Var2, aj5Var, true));
        if (w08VarM == null) {
            return null;
        }
        long j = w08VarM.h;
        if (j != -1) {
            d34 d34VarI = this.X.I(this.W);
            try {
                k06 k06Var = new k06(d34VarI.h(j));
                try {
                    w08VarM = u59.m(k06Var, w08VarM);
                    w08VarM.getClass();
                    try {
                        k06Var.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        k06Var.close();
                    } catch (Throwable th5) {
                        fv9.a(th4, th5);
                    }
                    th2 = th4;
                    w08VarM = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                try {
                    d34VarI.close();
                    th = null;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                if (d34VarI != null) {
                    try {
                        d34VarI.close();
                    } catch (Throwable th8) {
                        fv9.a(th7, th8);
                    }
                }
                th = th7;
                w08VarM = null;
            }
            if (th != null) {
                throw th;
            }
        }
        boolean z = w08VarM.b;
        boolean z2 = !z;
        Long lValueOf4 = z ? null : Long.valueOf(w08VarM.f);
        Long l2 = w08VarM.m;
        if (l2 != null) {
            lValueOf = Long.valueOf((l2.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num = w08VarM.p;
            lValueOf = num != null ? Long.valueOf(((long) num.intValue()) * 1000) : null;
        }
        Long l3 = w08VarM.k;
        if (l3 != null) {
            lValueOf2 = Long.valueOf((l3.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num2 = w08VarM.n;
            if (num2 != null) {
                lValueOf2 = Long.valueOf(((long) num2.intValue()) * 1000);
            } else {
                int i = w08VarM.j;
                if (i != -1) {
                    int i2 = w08VarM.i;
                    if (i == -1) {
                        lValueOf2 = null;
                    } else {
                        int i3 = (i >> 11) & 31;
                        int i4 = (i >> 5) & 63;
                        int i5 = (i & 31) << 1;
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        gregorianCalendar.set(14, 0);
                        gregorianCalendar.set(((i2 >> 9) & 127) + 1980, ((i2 >> 5) & 15) - 1, i2 & 31, i3, i4, i5);
                        lValueOf2 = Long.valueOf(gregorianCalendar.getTime().getTime());
                    }
                } else {
                    lValueOf2 = null;
                }
            }
        }
        Long l4 = w08VarM.l;
        if (l4 == null) {
            Integer num3 = w08VarM.o;
            if (num3 != null) {
                lValueOf3 = Long.valueOf(((long) num3.intValue()) * 1000);
            } else {
                l = null;
            }
            return new kz2(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
        }
        lValueOf3 = Long.valueOf((l4.longValue() / 10000) - 11644473600000L);
        l = lValueOf3;
        return new kz2(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
    }

    @Override // defpackage.tz2
    public final d34 I(aj5 aj5Var) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // defpackage.tz2
    public final d34 Q(aj5 aj5Var) throws IOException {
        aj5Var.getClass();
        throw new IOException("zip entries are not writable");
    }

    @Override // defpackage.tz2
    public final ft6 R(aj5 aj5Var, boolean z) throws IOException {
        aj5Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.tz2
    public final ix6 T(aj5 aj5Var) throws Throwable {
        Throwable th;
        k06 k06Var;
        aj5Var.getClass();
        aj5 aj5Var2 = Z;
        aj5Var2.getClass();
        w08 w08Var = (w08) this.Y.get(c.b(aj5Var2, aj5Var, true));
        if (w08Var == null) {
            ev2.n(aj5Var, "no such file: ");
            return null;
        }
        long j = w08Var.f;
        d34 d34VarI = this.X.I(this.W);
        try {
            k06Var = new k06(d34VarI.h(w08Var.h));
            try {
                d34VarI.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (d34VarI != null) {
                try {
                    d34VarI.close();
                } catch (Throwable th4) {
                    fv9.a(th3, th4);
                }
            }
            th = th3;
            k06Var = null;
        }
        if (th != null) {
            throw th;
        }
        k06Var.getClass();
        u59.m(k06Var, null);
        if (w08Var.g == 0) {
            return new tc4(k06Var, j, false);
        }
        return new tc4(new mv3(new k06(new tc4(k06Var, w08Var.e, false)), new Inflater(true)), j, true);
    }

    @Override // defpackage.tz2
    public final ft6 g(aj5 aj5Var) throws IOException {
        aj5Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.tz2
    public final void h(aj5 aj5Var, aj5 aj5Var2) throws IOException {
        aj5Var.getClass();
        aj5Var2.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.tz2
    public final void r(aj5 aj5Var) throws IOException {
        aj5Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.tz2
    public final void v(aj5 aj5Var) throws IOException {
        aj5Var.getClass();
        throw new IOException("zip file systems are read-only");
    }
}
