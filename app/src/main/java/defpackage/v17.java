package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v17 extends p46 {
    public final xq1 b;
    public final Long c;
    public final x83 d;

    public v17(xq1 xq1Var, Long l, x83 x83Var) {
        xq1Var.getClass();
        this.b = xq1Var;
        this.c = l;
        this.d = x83Var;
    }

    @Override // defpackage.p46
    public final long a() {
        Long l = this.c;
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    @Override // defpackage.p46
    public final qp4 b() {
        return null;
    }

    @Override // defpackage.p46
    public final boolean c() {
        return false;
    }

    @Override // defpackage.p46
    public final void d(i06 i06Var) throws IOException {
        try {
            ob0 ob0Var = (ob0) this.d.c();
            try {
                ((Number) t7a.f(u6a.e(this.b), new xi5(ob0Var, i06Var, (rp1) null, 18))).longValue();
            } catch (Throwable th) {
                ob0Var.a(th);
                throw th;
            }
        } catch (IOException e) {
            throw e;
        } catch (Throwable th2) {
            throw new m17(th2);
        }
    }
}
