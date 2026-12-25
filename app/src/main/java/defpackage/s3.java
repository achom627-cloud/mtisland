package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s3 {
    public final xb a;
    public final Set b;
    public cv7 c;
    public final qy4 d;

    public s3(xb xbVar, Set set, gr1 gr1Var, wv5 wv5Var) {
        rp1 rp1Var;
        xbVar.getClass();
        gr1Var.getClass();
        this.a = xbVar;
        this.b = set;
        int i = 0;
        p3 p3Var = new p3(i, wv5Var, this);
        gr1Var.getClass();
        qy4 qy4Var = new qy4();
        qy4Var.X = gr1Var;
        qy4Var.Y = p3Var;
        Object obj = new Object();
        qy4Var.W = obj;
        synchronized (obj) {
            rp1Var = null;
            qy4Var.Z = t7a.e(gr1Var, null, null, new aq7(qy4Var, rp1Var, 2), 3);
        }
        this.d = qy4Var;
        t7a.e(gr1Var, null, null, new r3(this, rp1Var, i), 3);
    }

    public final fz4 a() {
        qy4 qy4Var = this.d;
        synchronized (qy4Var.W) {
            try {
                if (qy4Var.V) {
                    return null;
                }
                int i = qy4Var.U + 1;
                qy4Var.U = i;
                if (i == 1) {
                    dz6 dz6Var = (dz6) qy4Var.Z;
                    if (dz6Var != null) {
                        dz6Var.m(null);
                    }
                    qy4Var.Z = null;
                }
                return new fz4(qy4Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object b(sp1 sp1Var) {
        Object objL = pz9.l(this.a.t, new q3(2, 1, null), sp1Var);
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        if (objL != hr1Var) {
            objL = mm7Var;
        }
        return objL == hr1Var ? objL : mm7Var;
    }

    public final void c() {
        this.d.b();
        this.a.a();
    }

    public final mm7 d(cv7 cv7Var, fz4 fz4Var) {
        mm7 mm7Var = mm7.a;
        cv7 cv7Var2 = this.c;
        this.c = cv7Var;
        rp1 rp1Var = null;
        if (cv7Var2 != null) {
            cv7Var2.a(null);
        }
        tz6 tz6Var = this.a.t;
        synchronized (cv7Var.e) {
            if (cv7Var.f) {
                fz4Var.b();
            } else {
                cv7Var.k = t7a.e(cv7Var.c, null, null, new xi5(tz6Var, cv7Var, rp1Var, 23), 3);
                cv7Var.l = fz4Var;
            }
        }
        return mm7Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActiveCamera(cameraId=");
        sb.append((Object) ii0.b(this.a.a));
        sb.append(")@");
        int iHashCode = hashCode();
        n58.b(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        sb.append(string);
        return sb.toString();
    }
}
