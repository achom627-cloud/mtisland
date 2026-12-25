package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class um1 implements l96, cz4 {
    public final l96 U;
    public final cz4 V;
    public xq1 W;
    public Throwable X;
    public final tm1 Y;

    public um1(l96 l96Var) {
        ez4 ez4Var = new ez4();
        l96Var.getClass();
        this.U = l96Var;
        this.V = ez4Var;
        this.Y = new tm1(this);
    }

    @Override // defpackage.l96
    public final boolean M() {
        return this.U.M();
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        tm1 tm1Var = this.Y;
        if (tm1Var != null) {
            tm1Var.f(-1);
        }
        this.U.close();
    }

    @Override // defpackage.cz4
    public final void g(Object obj) {
        this.V.g(null);
    }

    @Override // defpackage.cz4
    public final Object h(rp1 rp1Var) {
        return this.V.h(rp1Var);
    }

    public final void m(StringBuilder sb) {
        int i;
        if (this.W == null && this.X == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
        } else {
            sb.append("\t\tStatus: Acquired connection");
            sb.append('\n');
            xq1 xq1Var = this.W;
            if (xq1Var != null) {
                sb.append("\t\tCoroutine: " + xq1Var);
                sb.append('\n');
            }
            Throwable th = this.X;
            if (th != null) {
                sb.append("\t\tAcquired:");
                sb.append('\n');
                Iterator it = df1.A(r27.K(fv9.d(th)), 1).iterator();
                while (it.hasNext()) {
                    sb.append("\t\t" + ((String) it.next()));
                    sb.append('\n');
                }
            }
        }
        if (this.Y != null) {
            StringBuilder sb2 = new StringBuilder("\t\tPrepared Statement Cache Size: ");
            tm1 tm1Var = this.Y;
            synchronized (tm1Var.c) {
                i = tm1Var.d;
            }
            sb2.append(i);
            sb.append(sb2.toString());
            sb.append('\n');
        }
    }

    @Override // defpackage.l96
    public final s96 r0(String str) {
        str.getClass();
        tm1 tm1Var = this.Y;
        if (tm1Var == null) {
            return this.U.r0(str);
        }
        Object objC = tm1Var.c(str);
        objC.getClass();
        return new sm1((s96) objC);
    }

    public final String toString() {
        return this.U.toString();
    }
}
