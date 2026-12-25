package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yt4 implements y15 {
    public final /* synthetic */ fb U;

    public yt4(fb fbVar) {
        this.U = fbVar;
    }

    @Override // defpackage.y15
    public final long S(int i, long j, long j2) {
        if (i != 1) {
            return 0L;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & j2));
        fb fbVar = this.U;
        float fE = fbVar.e(fIntBitsToFloat);
        fi5 fi5Var = fbVar.j;
        float fI = Float.isNaN(fi5Var.i()) ? 0.0f : fi5Var.i();
        fi5Var.k(fE);
        return a(fE - fI);
    }

    public final long a(float f) {
        return (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y15
    public final Object j0(long j, rp1 rp1Var) {
        xt4 xt4Var;
        if (rp1Var instanceof xt4) {
            xt4Var = (xt4) rp1Var;
            int i = xt4Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xt4Var.a0 = i - Integer.MIN_VALUE;
            } else {
                xt4Var = new xt4(this, (sp1) rp1Var);
            }
        } else {
            xt4Var = new xt4(this, (sp1) rp1Var);
        }
        Object obj = xt4Var.Y;
        int i2 = xt4Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            float fC = ns7.c(j);
            fb fbVar = this.U;
            float f = fbVar.f();
            if (fC >= 0.0f || f <= fbVar.d().c()) {
                j = 0;
            } else {
                xt4Var.X = j;
                xt4Var.a0 = 1;
                Object objI = fbVar.i(fC, xt4Var);
                hr1 hr1Var = hr1.U;
                if (objI == hr1Var) {
                    return hr1Var;
                }
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = xt4Var.X;
            fy9.e(obj);
        }
        return new ns7(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y15
    public final Object l0(long j, long j2, rp1 rp1Var) {
        wt4 wt4Var;
        if (rp1Var instanceof wt4) {
            wt4Var = (wt4) rp1Var;
            int i = wt4Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wt4Var.a0 = i - Integer.MIN_VALUE;
            } else {
                wt4Var = new wt4(this, (sp1) rp1Var);
            }
        } else {
            wt4Var = new wt4(this, (sp1) rp1Var);
        }
        Object obj = wt4Var.Y;
        int i2 = wt4Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            float fC = ns7.c(j2);
            wt4Var.X = j2;
            wt4Var.a0 = 1;
            Object objI = this.U.i(fC, wt4Var);
            hr1 hr1Var = hr1.U;
            if (objI == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = wt4Var.X;
            fy9.e(obj);
        }
        return new ns7(j2);
    }

    @Override // defpackage.y15
    public final long u0(int i, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f || i != 1) {
            return 0L;
        }
        fb fbVar = this.U;
        float fE = fbVar.e(fIntBitsToFloat);
        fi5 fi5Var = fbVar.j;
        float fI = Float.isNaN(fi5Var.i()) ? 0.0f : fi5Var.i();
        fi5Var.k(fE);
        return a(fE - fI);
    }
}
