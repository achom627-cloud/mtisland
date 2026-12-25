package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zg5 {
    public sf U;
    public boolean V;
    public o40 W;
    public float X = 1.0f;
    public d64 Y = d64.U;

    public static /* synthetic */ void h(zg5 zg5Var, lj2 lj2Var, long j, o40 o40Var, int i) {
        if ((i & 4) != 0) {
            o40Var = null;
        }
        zg5Var.g(lj2Var, j, 1.0f, o40Var);
    }

    public boolean d(float f) {
        return false;
    }

    public boolean e(o40 o40Var) {
        return false;
    }

    public final void g(lj2 lj2Var, long j, float f, o40 o40Var) {
        if (this.X != f) {
            if (!d(f)) {
                sf sfVarB = this.U;
                if (f == 1.0f) {
                    if (sfVarB != null) {
                        sfVarB.f(f);
                    }
                    this.V = false;
                } else {
                    if (sfVarB == null) {
                        sfVarB = j2a.b();
                        this.U = sfVarB;
                    }
                    sfVarB.f(f);
                    this.V = true;
                }
            }
            this.X = f;
        }
        if (!oz3.d(this.W, o40Var)) {
            if (!e(o40Var)) {
                sf sfVarB2 = this.U;
                if (o40Var == null) {
                    if (sfVarB2 != null) {
                        sfVarB2.i(null);
                    }
                    this.V = false;
                } else {
                    if (sfVarB2 == null) {
                        sfVarB2 = j2a.b();
                        this.U = sfVarB2;
                    }
                    sfVarB2.i(o40Var);
                    this.V = true;
                }
            }
            this.W = o40Var;
        }
        d64 layoutDirection = lj2Var.getLayoutDirection();
        if (this.Y != layoutDirection) {
            f(layoutDirection);
            this.Y = layoutDirection;
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - Float.intBitsToFloat(i);
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) - Float.intBitsToFloat(i2);
        ((i36) lj2Var.J().V).O(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f > 0.0f) {
            try {
                if (Float.intBitsToFloat(i) > 0.0f && Float.intBitsToFloat(i2) > 0.0f) {
                    if (this.V) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i);
                        x16 x16VarC = nv9.c(0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32));
                        am0 am0VarQ = lj2Var.J().q();
                        sf sfVarB3 = this.U;
                        if (sfVarB3 == null) {
                            sfVarB3 = j2a.b();
                            this.U = sfVarB3;
                        }
                        try {
                            am0VarQ.p(x16VarC, sfVarB3);
                            j(lj2Var);
                            am0VarQ.j();
                        } catch (Throwable th) {
                            am0VarQ.j();
                            throw th;
                        }
                    } else {
                        j(lj2Var);
                    }
                }
            } catch (Throwable th2) {
                ((i36) lj2Var.J().V).O(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
                throw th2;
            }
        }
        ((i36) lj2Var.J().V).O(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
    }

    public abstract long i();

    public abstract void j(lj2 lj2Var);

    public void f(d64 d64Var) {
    }
}
