package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e11 implements jx2, pp7 {
    public final /* synthetic */ int U;
    public final zx4 V;

    public e11(zx4 zx4Var, int i) {
        this.U = i;
        switch (i) {
            case 2:
                this.V = zx4Var;
                fw fwVar = m87.z;
                Class cls = (Class) zx4Var.c(fwVar, null);
                if (cls != null && !cls.equals(zs5.class)) {
                    e83.w("Invalid target class configuration for ", this, ": ", cls);
                    throw null;
                }
                zx4Var.r(qp7.N, sp7.V);
                zx4Var.r(fwVar, zs5.class);
                fw fwVar2 = m87.y;
                if (zx4Var.c(fwVar2, null) == null) {
                    zx4Var.r(fwVar2, zs5.class.getCanonicalName() + "-" + UUID.randomUUID());
                }
                fw fwVar3 = os3.q;
                if (((Integer) zx4Var.c(fwVar3, -1)).intValue() == -1) {
                    zx4Var.r(fwVar3, 2);
                    return;
                }
                return;
            case 3:
                this.V = zx4Var;
                fw fwVar4 = m87.z;
                Class cls2 = (Class) zx4Var.c(fwVar4, null);
                if (cls2 != null && !cls2.equals(y17.class)) {
                    e83.w("Invalid target class configuration for ", this, ": ", cls2);
                    throw null;
                }
                zx4Var.r(qp7.N, sp7.Y);
                zx4Var.r(fwVar4, y17.class);
                fw fwVar5 = m87.y;
                if (zx4Var.c(fwVar5, null) == null) {
                    zx4Var.r(fwVar5, y17.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            default:
                this.V = zx4Var;
                fw fwVar6 = m87.z;
                Class cls3 = (Class) zx4Var.c(fwVar6, null);
                if (cls3 != null && !cls3.equals(es3.class)) {
                    e83.w("Invalid target class configuration for ", this, ": ", cls3);
                    throw null;
                }
                zx4Var.r(qp7.N, sp7.U);
                zx4Var.r(fwVar6, es3.class);
                fw fwVar7 = m87.y;
                if (zx4Var.c(fwVar7, null) == null) {
                    zx4Var.r(fwVar7, es3.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }

    @Override // defpackage.jx2
    public final zx4 d() {
        int i = this.U;
        zx4 zx4Var = this.V;
        switch (i) {
            case 0:
                throw null;
            case 1:
            case 2:
            default:
                return zx4Var;
        }
    }

    @Override // defpackage.pp7
    public qp7 l() {
        int i = this.U;
        zx4 zx4Var = this.V;
        switch (i) {
            case 1:
                return new fs3(td5.d(zx4Var));
            case 2:
                return new kt5(td5.d(zx4Var));
            default:
                return new z17(td5.d(zx4Var));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e11(int i) {
        this(zx4.e(), 2);
        this.U = i;
        switch (i) {
            case 1:
                this(zx4.e(), 1);
                break;
            case 2:
                break;
            default:
                this.V = zx4.e();
                break;
        }
    }
}
