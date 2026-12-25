package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class om8 extends wa8 {
    public final cn8 b;
    public long c;
    public final /* synthetic */ dk8 d;

    public om8(dk8 dk8Var, cn8 cn8Var) {
        this.d = dk8Var;
        this.b = cn8Var;
    }

    @Override // defpackage.ue8
    public final void a(long j) {
        dk8 dk8Var = this.d;
        if (dk8Var.i0.f != null) {
            return;
        }
        synchronized (dk8Var.c0) {
            try {
                if (dk8Var.i0.f == null) {
                    cn8 cn8Var = this.b;
                    if (!cn8Var.b) {
                        long j2 = this.c + j;
                        this.c = j2;
                        long j3 = dk8Var.n0;
                        if (j2 <= j3) {
                            return;
                        }
                        if (j2 > dk8Var.e0) {
                            cn8Var.c = true;
                        } else {
                            long jAddAndGet = dk8Var.d0.a.addAndGet(j2 - j3);
                            dk8Var.n0 = this.c;
                            if (jAddAndGet > dk8Var.f0) {
                                cn8Var.c = true;
                            }
                        }
                        hm8 hm8VarB = cn8Var.c ? dk8Var.b(cn8Var) : null;
                        if (hm8VarB != null) {
                            hm8VarB.run();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
