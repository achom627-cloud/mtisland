package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n92 implements nn4 {
    public final /* synthetic */ int U;
    public final nn4 V;
    public final Enum W;
    public final Enum X;

    public /* synthetic */ n92(nn4 nn4Var, Enum r2, Enum r3, int i) {
        this.U = i;
        this.V = nn4Var;
        this.W = r2;
        this.X = r3;
    }

    @Override // defpackage.nn4
    public final int X(int i) {
        switch (this.U) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.V.X(i);
    }

    @Override // defpackage.nn4
    public final int c0(int i) {
        switch (this.U) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.V.c0(i);
    }

    @Override // defpackage.nn4
    public final tl5 e(long j) {
        int i = this.U;
        Enum r1 = this.W;
        Enum r2 = this.X;
        nn4 nn4Var = this.V;
        switch (i) {
            case 0:
                kz3 kz3Var = (kz3) r2;
                gz3 gz3Var = (gz3) r1;
                gz3 gz3Var2 = gz3.V;
                if (kz3Var == kz3.U) {
                    return new h03(gz3Var == gz3Var2 ? nn4Var.c0(in1.g(j)) : nn4Var.X(in1.g(j)), in1.c(j) ? in1.g(j) : 32767, 0);
                }
                return new h03(in1.d(j) ? in1.h(j) : 32767, gz3Var == gz3Var2 ? nn4Var.g(in1.h(j)) : nn4Var.e0(in1.h(j)), 0);
            case 1:
                bo4 bo4Var = (bo4) r2;
                ao4 ao4Var = (ao4) r1;
                ao4 ao4Var2 = ao4.V;
                if (bo4Var == bo4.U) {
                    return new h03(ao4Var == ao4Var2 ? nn4Var.c0(in1.g(j)) : nn4Var.X(in1.g(j)), in1.c(j) ? in1.g(j) : 32767, 1);
                }
                return new h03(in1.d(j) ? in1.h(j) : 32767, ao4Var == ao4Var2 ? nn4Var.g(in1.h(j)) : nn4Var.e0(in1.h(j)), 1);
            default:
                d45 d45Var = (d45) r2;
                c45 c45Var = (c45) r1;
                c45 c45Var2 = c45.V;
                if (d45Var == d45.U) {
                    return new h03(c45Var == c45Var2 ? nn4Var.c0(in1.g(j)) : nn4Var.X(in1.g(j)), in1.c(j) ? in1.g(j) : 32767, 2);
                }
                return new h03(in1.d(j) ? in1.h(j) : 32767, c45Var == c45Var2 ? nn4Var.g(in1.h(j)) : nn4Var.e0(in1.h(j)), 2);
        }
    }

    @Override // defpackage.nn4
    public final int e0(int i) {
        switch (this.U) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.V.e0(i);
    }

    @Override // defpackage.nn4
    public final int g(int i) {
        switch (this.U) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.V.g(i);
    }

    @Override // defpackage.nn4
    public final Object l() {
        switch (this.U) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.V.l();
    }
}
