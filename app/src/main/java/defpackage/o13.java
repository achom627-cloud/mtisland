package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o13 {
    public float a;
    public float b;
    public float c;
    public float d;
    public final lj e;
    public qy3 f;
    public qy3 g;

    public o13(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = new lj(new ch2(f), hv9.c, null, 12);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, mm7] */
    public final Object a(qy3 qy3Var, sp1 sp1Var) {
        m13 m13Var;
        float f;
        lj ljVar = this.e;
        if (sp1Var instanceof m13) {
            m13Var = (m13) sp1Var;
            int i = m13Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                m13Var.a0 = i - Integer.MIN_VALUE;
            } else {
                m13Var = new m13(this, sp1Var);
            }
        } else {
            m13Var = new m13(this, sp1Var);
        }
        Object obj = m13Var.Y;
        int i2 = m13Var.a0;
        try {
            if (i2 == 0) {
                fy9.e(obj);
                if (qy3Var instanceof us5) {
                    f = this.b;
                } else if (qy3Var instanceof ol3) {
                    f = this.c;
                } else {
                    f = qy3Var instanceof c43 ? this.d : this.a;
                }
                this.g = qy3Var;
                if (!ch2.b(((ch2) ljVar.e.getValue()).U, f)) {
                    qy3 qy3Var2 = this.f;
                    m13Var.X = qy3Var;
                    m13Var.a0 = 1;
                    Object objA = aq2.a(ljVar, f, qy3Var2, qy3Var, m13Var);
                    hr1 hr1Var = hr1.U;
                    if (objA == hr1Var) {
                        return hr1Var;
                    }
                }
            } else {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qy3Var = m13Var.X;
                fy9.e(obj);
            }
            this.f = qy3Var;
            this = mm7.a;
            return this;
        } catch (Throwable th) {
            this.f = qy3Var;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(sp1 sp1Var) {
        n13 n13Var;
        float f;
        if (sp1Var instanceof n13) {
            n13Var = (n13) sp1Var;
            int i = n13Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                n13Var.Z = i - Integer.MIN_VALUE;
            } else {
                n13Var = new n13(this, sp1Var);
            }
        } else {
            n13Var = new n13(this, sp1Var);
        }
        Object obj = n13Var.X;
        int i2 = n13Var.Z;
        try {
            if (i2 == 0) {
                fy9.e(obj);
                qy3 qy3Var = this.g;
                if (qy3Var instanceof us5) {
                    f = this.b;
                } else if (qy3Var instanceof ol3) {
                    f = this.c;
                } else {
                    f = qy3Var instanceof c43 ? this.d : this.a;
                }
                lj ljVar = this.e;
                if (!ch2.b(((ch2) ljVar.e.getValue()).U, f)) {
                    ch2 ch2Var = new ch2(f);
                    n13Var.Z = 1;
                    Object objH = ljVar.h(n13Var, ch2Var);
                    hr1 hr1Var = hr1.U;
                    if (objH == hr1Var) {
                        return hr1Var;
                    }
                }
                return mm7.a;
            }
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
            this.f = this.g;
            return mm7.a;
        } catch (Throwable th) {
            this.f = this.g;
            throw th;
        }
    }
}
