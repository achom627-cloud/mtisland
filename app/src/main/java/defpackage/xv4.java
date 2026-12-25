package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xv4 implements dc2 {
    public sc7 U;
    public final /* synthetic */ yv4 V;

    public xv4(yv4 yv4Var) {
        this.V = yv4Var;
    }

    public final sc7 a(long j, long j2) {
        long jH;
        yv4 yv4Var = this.V;
        hd7 hd7Var = yv4Var.l;
        long jA = kd7.d(j2) ? zv4.a(yv4Var.l.a.b, j2) : j2;
        if (!kd7.a(jA, yv4Var.l.a.b)) {
            yv4Var.f(hd7.a(yv4Var.l, 0L, jA, null, null, 0L, 0L, null, null, 0, 16777213));
        }
        if (yv4Var.f > 1) {
            d64 d64Var = yv4Var.n;
            d64Var.getClass();
            jH = yv4Var.h(j, d64Var);
        } else {
            jH = j;
        }
        d64 d64Var2 = yv4Var.n;
        d64Var2.getClass();
        vv4 vv4VarB = yv4Var.b(jH, d64Var2);
        d64 d64Var3 = yv4Var.n;
        d64Var3.getClass();
        sc7 sc7VarG = yv4Var.g(d64Var3, jH, vv4VarB);
        this.U = sc7VarG;
        yv4Var.f(hd7Var);
        return sc7VarG;
    }

    @Override // defpackage.dc2
    public final float b() {
        dc2 dc2Var = this.V.k;
        dc2Var.getClass();
        return dc2Var.b();
    }

    @Override // defpackage.dc2
    public final float k0(long j) {
        if (!kd7.d(j)) {
            return b() * P(j);
        }
        yv4 yv4Var = this.V;
        if (kd7.d(yv4Var.l.a.b)) {
            ev2.r("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is Em\nDeclare the composable's style.fontSize with Sp units instead.");
            return 0.0f;
        }
        if (kd7.a(yv4Var.l.a.b, kd7.c)) {
            ev2.r("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is not set. Please specify a font size.");
            return 0.0f;
        }
        return kd7.c(j) * k0(yv4Var.l.a.b);
    }

    @Override // defpackage.dc2
    public final float o() {
        dc2 dc2Var = this.V.k;
        dc2Var.getClass();
        return dc2Var.o();
    }
}
