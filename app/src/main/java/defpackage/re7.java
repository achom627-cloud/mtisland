package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class re7 {
    public final int a;
    public final ku4 b;
    public final z83 c;
    public re7 d;
    public long e;
    public long f;
    public long g = Long.MIN_VALUE;
    public final /* synthetic */ se7 h;

    public re7(se7 se7Var, int i, ku4 ku4Var, z83 z83Var) {
        this.h = se7Var;
        this.a = i;
        this.b = ku4Var;
        this.c = z83Var;
    }

    public final void a(long j, long j2, long j3, long j4, float[] fArr) {
        a36 a36Var;
        a36 a36Var2;
        long j5 = this.h.f;
        ku4 ku4Var = this.b;
        z35 z35VarF = x99.f(ku4Var, 2);
        u64 u64VarH = x99.h(ku4Var);
        boolean zJ = u64VarH.J();
        gb gbVar = u64VarH.z0;
        if (zJ) {
            if (((z35) gbVar.e) != z35VarF) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
                long j6 = z35VarF.W;
                z35 z35Var = (z35) gbVar.e;
                z35Var.getClass();
                long jE = h6a.e(z35Var.L(z35VarF, jFloatToRawIntBits));
                a36Var = new a36(jE, (4294967295L & ((long) (((int) (jE & 4294967295L)) + ((int) (j6 & 4294967295L))))) | (((long) (((int) (jE >> 32)) + ((int) (j6 >> 32)))) << 32), j3, j4, j5, fArr, ku4Var);
            } else {
                a36Var = new a36(j, j2, j3, j4, j5, fArr, ku4Var);
            }
            a36Var2 = a36Var;
        } else {
            a36Var2 = null;
        }
        if (a36Var2 == null) {
            return;
        }
        this.c.n(a36Var2);
    }

    public final void b() {
        se7 se7Var = this.h;
        lx4 lx4Var = se7Var.a;
        int i = this.a;
        re7 re7Var = (re7) lx4Var.g(i);
        if (re7Var != null) {
            if (re7Var == this) {
                re7 re7Var2 = this.d;
                this.d = null;
                if (re7Var2 != null) {
                    int iD = lx4Var.d(i);
                    Object[] objArr = lx4Var.c;
                    Object obj = objArr[iD];
                    lx4Var.b[iD] = i;
                    objArr[iD] = re7Var2;
                    return;
                }
                u64 u64VarH = x99.h(this.b.U);
                if (u64VarH.I()) {
                    z16 rectManager = ((uc) x64.a(u64VarH)).getRectManager();
                    rectManager.getClass();
                    if (u64VarH.a0 != -4) {
                        cf cfVar = rectManager.c;
                        int iE = rectManager.e(u64VarH);
                        long[] jArr = (long[]) cfVar.W;
                        int i2 = iE + 2;
                        jArr[i2] = jArr[i2] & 8070450532247928831L;
                        return;
                    }
                    return;
                }
                return;
            }
            int iD2 = lx4Var.d(i);
            Object[] objArr2 = lx4Var.c;
            Object obj2 = objArr2[iD2];
            lx4Var.b[iD2] = i;
            objArr2[iD2] = re7Var;
            while (true) {
                re7 re7Var3 = re7Var.d;
                if (re7Var3 == null) {
                    break;
                }
                if (re7Var3 == this) {
                    re7Var.d = this.d;
                    this.d = null;
                    return;
                }
                re7Var = re7Var3;
            }
        }
        re7 re7Var4 = se7Var.b;
        if (re7Var4 == this) {
            se7Var.b = re7Var4.d;
            this.d = null;
            return;
        }
        re7 re7Var5 = re7Var4 != null ? re7Var4.d : null;
        while (true) {
            re7 re7Var6 = re7Var4;
            re7Var4 = re7Var5;
            if (re7Var4 == null) {
                return;
            }
            if (re7Var4 == this) {
                if (re7Var6 != null) {
                    re7Var6.d = re7Var4.d;
                }
                this.d = null;
                return;
            }
            re7Var5 = re7Var4.d;
        }
    }
}
