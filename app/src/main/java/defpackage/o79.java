package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o79 {
    public static final v2 a = new v2("REMOVED_TASK", 2);
    public static final v2 b = new v2("CLOSED_EMPTY", 2);
    public static final /* synthetic */ int c = 0;

    public static final rs1 a(float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, ra3 ra3Var, int i) {
        boolean zC = ((((i & 14) ^ 6) > 4 && ra3Var.c(f)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && ra3Var.c(f2)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && ra3Var.c(f3)) || (i & 384) == 256) | ((((i & 7168) ^ 3072) > 2048 && ra3Var.c(f4)) || (i & 3072) == 2048) | ra3Var.c(f5) | ra3Var.c(f6) | ra3Var.c(f7) | ra3Var.g(z);
        Object objO = ra3Var.O();
        if (zC || objO == wk1.a) {
            rs1 rs1Var = new rs1(f, f2, f3, f4, f5, f6, f7, z);
            ra3Var.k0(rs1Var);
            objO = rs1Var;
        }
        return (rs1) objO;
    }

    public static final rs1 b(rs1 rs1Var, ra3 ra3Var) {
        Object obj;
        boolean zF = ra3Var.f(rs1Var);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            ra3Var.k0(rs1Var);
            obj = rs1Var;
        } else {
            obj = objO;
        }
        return (rs1) obj;
    }

    public static int c(int i) {
        int[] iArr = {1, 2, 3};
        for (int i2 = 0; i2 < 3; i2++) {
            int i3 = iArr[i2];
            int i4 = i3 - 1;
            if (i3 == 0) {
                throw null;
            }
            if (i4 == i) {
                return i3;
            }
        }
        return 1;
    }
}
