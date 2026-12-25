package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c18 implements wo7 {
    public final a18 a;
    public final float b;
    public final float c;
    public final g77 d;
    public final g77 e;
    public boolean f;
    public bp7 g;
    public ei1 h;

    public c18(a18 a18Var) {
        this.a = a18Var;
        this.b = a18Var.i();
        this.c = a18Var.c();
        final int i = 0;
        this.d = new g77(new x83(this) { // from class: b18
            public final /* synthetic */ c18 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i2 = i;
                c18 c18Var = this.V;
                switch (i2) {
                    case 0:
                        return new e18(c18Var.b, c18Var.c);
                    default:
                        return new ox4((e18) c18Var.d.getValue());
                }
            }
        });
        final int i2 = 1;
        this.e = new g77(new x83(this) { // from class: b18
            public final /* synthetic */ c18 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                c18 c18Var = this.V;
                switch (i3) {
                    case 0:
                        return new e18(c18Var.b, c18Var.c);
                    default:
                        return new ox4((e18) c18Var.d.getValue());
                }
            }
        });
    }

    public final le4 a(e18 e18Var, boolean z, boolean z2) {
        e18Var.getClass();
        ei1 ei1Var = new ei1();
        ei1 ei1Var2 = this.h;
        if (ei1Var2 != null) {
            if (z) {
                uq1.v("Cancelled due to another zoom value being set.", ei1Var2);
            } else {
                c69.d(ei1Var, ei1Var2);
            }
        }
        this.h = ei1Var;
        boolean zC = saa.c();
        g77 g77Var = this.e;
        if (zC) {
            ((ox4) g77Var.getValue()).f(e18Var);
        } else {
            ((ox4) g77Var.getValue()).g(e18Var);
        }
        bp7 bp7Var = this.g;
        if (bp7Var != null) {
            a18 a18Var = this.a;
            c69.d(z2 ? a18Var.k(bp7Var) : a18Var.j(bp7Var), ei1Var);
        } else {
            uq1.v("Camera is not active.", ei1Var);
        }
        ie0 ie0Var = new ie0();
        ie0Var.c = new j56();
        le0 le0Var = new le0(ie0Var);
        ie0Var.b = le0Var;
        ie0Var.a = tq1.class;
        try {
            ei1Var.b0(new ip1(1, ie0Var));
            ie0Var.a = "Job.asListenableFuture";
        } catch (Exception e) {
            le0Var.c(e);
        }
        return d89.g(le0Var);
    }

    @Override // defpackage.wo7
    public final void b(bp7 bp7Var) {
        boolean z;
        this.g = bp7Var;
        e18 e18Var = (e18) ((ox4) this.e.getValue()).c();
        if (e18Var == null) {
            e18Var = (e18) this.d.getValue();
        }
        if (this.f) {
            z = true;
        } else {
            e18Var.getClass();
            z = false;
        }
        a(e18Var, false, z);
        this.f = true;
    }

    @Override // defpackage.wo7
    public final void reset() {
        a((e18) this.d.getValue(), true, true);
    }
}
