package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y60 implements v03 {
    public final /* synthetic */ yt7 a;
    public final /* synthetic */ sq6 b;
    public final /* synthetic */ dc2 c;
    public final /* synthetic */ xv6 d;
    public final /* synthetic */ x83 e;

    public y60(yt7 yt7Var, sq6 sq6Var, dc2 dc2Var, xv6 xv6Var, x83 x83Var) {
        this.a = yt7Var;
        this.b = sq6Var;
        this.c = dc2Var;
        this.d = xv6Var;
        this.e = x83Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.v03
    public final Object a(xe6 xe6Var, float f, rp1 rp1Var) {
        x60 x60Var;
        sq6 sq6Var = this.b;
        gb gbVar = sq6Var.e;
        if (rp1Var instanceof x60) {
            x60Var = (x60) rp1Var;
            int i = x60Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                x60Var.Z = i - Integer.MIN_VALUE;
            } else {
                x60Var = new x60(this, (sp1) rp1Var);
            }
        } else {
            x60Var = new x60(this, (sp1) rp1Var);
        }
        Object objA = x60Var.X;
        int i2 = x60Var.Z;
        x83 x83Var = this.e;
        try {
            if (i2 == 0) {
                fy9.e(objA);
                float fA = this.a.a();
                float fB = xu9.b(f, -fA, fA);
                if (fB > 0.0f) {
                    c92 c92VarG = gbVar.g();
                    tq6 tq6Var = tq6.U;
                    if (c92VarG.c(tq6Var)) {
                        float fMax = Math.max(0.0f, gbVar.g().f(tq6Var) - gbVar.m());
                        dc2 dc2Var = this.c;
                        float fC = dc2Var.C(125.0f);
                        if (fMax < fC) {
                            float f2 = fMax / fC;
                            fB *= f2 * f2;
                            float fC2 = dc2Var.C(125.0f);
                            if (f >= fC2) {
                                fB = Math.max(fB, fC2);
                            }
                        }
                    }
                }
                xv6 xv6Var = this.d;
                x60Var.Z = 1;
                objA = xv6Var.a(xe6Var, fB, x60Var);
                hr1 hr1Var = hr1.U;
                if (objA == hr1Var) {
                    return hr1Var;
                }
            } else {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(objA);
            }
            float fFloatValue = ((Number) objA).floatValue();
            if (!sq6Var.e()) {
                x83Var.c();
            }
            return new Float(fFloatValue);
        } catch (Throwable th) {
            if (!sq6Var.e()) {
                x83Var.c();
            }
            throw th;
        }
    }
}
