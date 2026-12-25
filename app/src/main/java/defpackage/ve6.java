package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ve6 extends ku4 implements m64, qk6 {
    public ze6 i0;
    public boolean j0;

    @Override // defpackage.m64
    public final int I(ah4 ah4Var, nn4 nn4Var, int i) {
        if (!this.j0) {
            i = Integer.MAX_VALUE;
        }
        return nn4Var.e0(i);
    }

    @Override // defpackage.m64
    public final int X(ah4 ah4Var, nn4 nn4Var, int i) {
        if (this.j0) {
            i = Integer.MAX_VALUE;
        }
        return nn4Var.X(i);
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        x58.a(j, this.j0 ? vd5.U : vd5.V);
        tl5 tl5VarE = nn4Var.e(in1.a(j, 0, this.j0 ? in1.h(j) : Integer.MAX_VALUE, 0, this.j0 ? Integer.MAX_VALUE : in1.g(j), 5));
        int i = tl5VarE.U;
        int iH = in1.h(j);
        if (i > iH) {
            i = iH;
        }
        int i2 = tl5VarE.V;
        int iG = in1.g(j);
        if (i2 > iG) {
            i2 = iG;
        }
        int i3 = tl5VarE.V - i2;
        int i4 = tl5VarE.U - i;
        if (!this.j0) {
            i3 = i4;
        }
        ze6 ze6Var = this.i0;
        gi5 gi5Var = ze6Var.f;
        gi5 gi5Var2 = ze6Var.a;
        gi5Var.i(i3);
        dw6 dw6VarD = x4a.d();
        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
        dw6 dw6VarE = x4a.e(dw6VarD);
        try {
            if (gi5Var2.a() > i3) {
                gi5Var2.i(i3);
            }
            x4a.g(dw6VarD, dw6VarE, z83VarE);
            this.i0.b.i(this.j0 ? i2 : i);
            this.i0.c.i(this.j0 ? tl5VarE.V : tl5VarE.U);
            this.i0.d.setValue(Boolean.FALSE);
            return vn4Var.p0(i, i2, lr2.U, new i00(this, i3, tl5VarE, 5));
        } catch (Throwable th) {
            x4a.g(dw6VarD, dw6VarE, z83VarE);
            throw th;
        }
    }

    @Override // defpackage.m64
    public final int g(ah4 ah4Var, nn4 nn4Var, int i) {
        if (this.j0) {
            i = Integer.MAX_VALUE;
        }
        return nn4Var.c0(i);
    }

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
        xk6.n(zk6Var);
        final int i = 0;
        final int i2 = 1;
        le6 le6Var = new le6(new x83(this) { // from class: ue6
            public final /* synthetic */ ve6 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int iA;
                int i3 = i;
                ve6 ve6Var = this.V;
                switch (i3) {
                    case 0:
                        iA = ve6Var.i0.a.a();
                        break;
                    default:
                        iA = ve6Var.i0.f.a();
                        break;
                }
                return Float.valueOf(iA);
            }
        }, new x83(this) { // from class: ue6
            public final /* synthetic */ ve6 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int iA;
                int i3 = i2;
                ve6 ve6Var = this.V;
                switch (i3) {
                    case 0:
                        iA = ve6Var.i0.a.a();
                        break;
                    default:
                        iA = ve6Var.i0.f.a();
                        break;
                }
                return Float.valueOf(iA);
            }
        });
        if (this.j0) {
            yk6 yk6Var = wk6.w;
            o34 o34Var = xk6.a[13];
            yk6Var.getClass();
            zk6Var.b(yk6Var, le6Var);
            return;
        }
        yk6 yk6Var2 = wk6.v;
        o34 o34Var2 = xk6.a[12];
        yk6Var2.getClass();
        zk6Var.b(yk6Var2, le6Var);
    }

    @Override // defpackage.m64
    public final int r(ah4 ah4Var, nn4 nn4Var, int i) {
        if (!this.j0) {
            i = Integer.MAX_VALUE;
        }
        return nn4Var.g(i);
    }
}
