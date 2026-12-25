package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ag0 implements jx2, pp7 {
    public final /* synthetic */ int U;
    public final zx4 V;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ag0(int i) {
        this(zx4.e());
        this.U = i;
        switch (i) {
            case 1:
                zx4 zx4VarE = zx4.e();
                this.V = zx4VarE;
                fw fwVar = m87.z;
                Class cls = (Class) zx4VarE.c(fwVar, null);
                if (cls != null && !cls.equals(ml0.class)) {
                    e83.w("Invalid target class configuration for ", this, ": ", cls);
                    throw null;
                }
                zx4VarE.r(fwVar, ml0.class);
                fw fwVar2 = m87.y;
                if (zx4VarE.c(fwVar2, null) == null) {
                    zx4VarE.r(fwVar2, ml0.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            case 2:
                return;
            default:
                this.V = zx4.e();
                return;
        }
    }

    public bg0 a() {
        return new bg0(td5.d(this.V));
    }

    public void b(zl1 zl1Var) {
        zl1Var.getClass();
        for (fw fwVar : zl1Var.f()) {
            fwVar.getClass();
            this.V.q(fwVar, zl1Var.b(fwVar), zl1Var.h(fwVar));
        }
    }

    @Override // defpackage.jx2
    public zx4 d() {
        switch (this.U) {
            case 0:
                throw null;
            default:
                return this.V;
        }
    }

    @Override // defpackage.pp7
    public qp7 l() {
        return new vr3(td5.d(this.V));
    }

    public ag0(zx4 zx4Var) {
        this.U = 2;
        this.V = zx4Var;
        fw fwVar = m87.z;
        Class cls = (Class) zx4Var.c(fwVar, null);
        if (cls != null && !cls.equals(rr3.class)) {
            e83.w("Invalid target class configuration for ", this, ": ", cls);
            throw null;
        }
        zx4Var.r(qp7.N, sp7.W);
        zx4Var.r(fwVar, rr3.class);
        fw fwVar2 = m87.y;
        if (zx4Var.c(fwVar2, null) == null) {
            zx4Var.r(fwVar2, rr3.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
    }
}
