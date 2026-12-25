package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vh4 extends e67 implements z83 {
    public int Y;
    public final /* synthetic */ zh4 Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ float d0;
    public final /* synthetic */ ii4 e0;
    public final /* synthetic */ ji4 f0;
    public final /* synthetic */ float g0;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ fi4 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh4(zh4 zh4Var, int i, int i2, boolean z, float f, ii4 ii4Var, ji4 ji4Var, float f2, boolean z2, boolean z3, fi4 fi4Var, rp1 rp1Var) {
        super(1, rp1Var);
        this.Z = zh4Var;
        this.a0 = i;
        this.b0 = i2;
        this.c0 = z;
        this.d0 = f;
        this.e0 = ii4Var;
        this.f0 = ji4Var;
        this.g0 = f2;
        this.h0 = z2;
        this.i0 = z3;
        this.j0 = fi4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        return ((vh4) u((rp1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        return new vh4(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        xq1 xq1Var;
        int i = this.Y;
        xq1 xq1Var2 = this.V;
        mm7 mm7Var = mm7.a;
        zh4 zh4Var = this.Z;
        try {
            if (i == 0) {
                fy9.e(obj);
                zh4Var.l(this.a0);
                ji5 ji5Var = zh4Var.U;
                ji5 ji5Var2 = zh4Var.W;
                int i2 = this.b0;
                ji5Var2.setValue(Integer.valueOf(i2));
                zh4Var.X.setValue(Boolean.valueOf(this.c0));
                ji5 ji5Var3 = zh4Var.Z;
                float f = this.d0;
                ji5Var3.setValue(Float.valueOf(f));
                zh4Var.Y.setValue(this.e0);
                ji5 ji5Var4 = zh4Var.c0;
                ji4 ji4Var = this.f0;
                ji5Var4.setValue(ji4Var);
                zh4Var.m(this.g0);
                zh4Var.a0.setValue(Boolean.valueOf(this.h0));
                if (!this.i0) {
                    zh4Var.f0.setValue(Long.MIN_VALUE);
                }
                if (ji4Var == null) {
                    ji5Var.setValue(Boolean.FALSE);
                    return mm7Var;
                }
                if (Float.isInfinite(f)) {
                    zh4Var.m(zh4Var.h());
                    ji5Var.setValue(Boolean.FALSE);
                    zh4Var.l(i2);
                    return mm7Var;
                }
                ji5Var.setValue(Boolean.TRUE);
                int iOrdinal = this.j0.ordinal();
                if (iOrdinal == 0) {
                    xq1Var = gr2.U;
                } else {
                    if (iOrdinal != 1) {
                        throw new ii1();
                    }
                    xq1Var = f45.V;
                }
                xq1Var2.getClass();
                qz qzVar = new qz(this.j0, u6a.e(xq1Var2), this.b0, this.a0, this.Z, null);
                this.Y = 1;
                Object objG = t7a.g(xq1Var, qzVar, this);
                hr1 hr1Var = hr1.U;
                if (objG == hr1Var) {
                    return hr1Var;
                }
            } else {
                if (i != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
            }
            xq1Var2.getClass();
            u6a.c(xq1Var2);
            zh4.c(zh4Var, false);
            return mm7Var;
        } catch (Throwable th) {
            zh4.c(zh4Var, false);
            throw th;
        }
    }
}
