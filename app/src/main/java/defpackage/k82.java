package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k82 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ oy4 Z;
    public final /* synthetic */ oy4 a0;
    public final /* synthetic */ Context b0;
    public final /* synthetic */ qx0 c0;
    public final /* synthetic */ ed0 d0;
    public final /* synthetic */ gi5 e0;
    public final /* synthetic */ fi5 f0;
    public final /* synthetic */ fi5 g0;
    public final /* synthetic */ fi5 h0;
    public final /* synthetic */ fi5 i0;
    public final /* synthetic */ fi5 j0;
    public final /* synthetic */ fi5 k0;
    public final /* synthetic */ fi5 l0;
    public final /* synthetic */ fi5 m0;
    public final /* synthetic */ fi5 n0;
    public final /* synthetic */ fi5 o0;
    public final /* synthetic */ fi5 p0;
    public final /* synthetic */ fi5 q0;
    public final /* synthetic */ fi5 r0;
    public final /* synthetic */ fi5 s0;
    public final /* synthetic */ fi5 t0;
    public final /* synthetic */ fi5 u0;
    public final /* synthetic */ fi5 v0;
    public final /* synthetic */ fi5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k82(oy4 oy4Var, oy4 oy4Var2, Context context, qx0 qx0Var, ed0 ed0Var, gi5 gi5Var, fi5 fi5Var, fi5 fi5Var2, fi5 fi5Var3, fi5 fi5Var4, fi5 fi5Var5, fi5 fi5Var6, fi5 fi5Var7, fi5 fi5Var8, fi5 fi5Var9, fi5 fi5Var10, fi5 fi5Var11, fi5 fi5Var12, fi5 fi5Var13, fi5 fi5Var14, fi5 fi5Var15, fi5 fi5Var16, fi5 fi5Var17, fi5 fi5Var18, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = oy4Var;
        this.a0 = oy4Var2;
        this.b0 = context;
        this.c0 = qx0Var;
        this.d0 = ed0Var;
        this.e0 = gi5Var;
        this.f0 = fi5Var;
        this.g0 = fi5Var2;
        this.h0 = fi5Var3;
        this.i0 = fi5Var4;
        this.j0 = fi5Var5;
        this.k0 = fi5Var6;
        this.l0 = fi5Var7;
        this.m0 = fi5Var8;
        this.n0 = fi5Var9;
        this.o0 = fi5Var10;
        this.p0 = fi5Var11;
        this.q0 = fi5Var12;
        this.r0 = fi5Var13;
        this.s0 = fi5Var14;
        this.t0 = fi5Var15;
        this.u0 = fi5Var16;
        this.v0 = fi5Var17;
        this.w0 = fi5Var18;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((k82) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new k82(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        if (i != 0) {
            if (i == 1) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        Integer num = new Integer(5);
        oy4 oy4Var = this.Z;
        oy4Var.setValue(num);
        Integer num2 = new Integer(3);
        oy4 oy4Var2 = this.a0;
        oy4Var2.setValue(num2);
        int iIntValue = ((Number) oy4Var.getValue()).intValue();
        Context context = this.b0;
        int iH = xq7.h(72.0f, context) * iIntValue;
        int iH2 = xq7.h(72.0f, context) * ((Number) oy4Var2.getValue()).intValue();
        g06 g06Var = this.c0.s;
        j82 j82Var = new j82(this.d0, iH, iH2, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, null);
        this.Y = 1;
        Object objA = g06Var.U.a(new s23(o45.U, j82Var), this);
        hr1 hr1Var = hr1.U;
        if (objA != hr1Var) {
            objA = mm7Var;
        }
        if (objA != hr1Var) {
            objA = mm7Var;
        }
        return objA == hr1Var ? hr1Var : mm7Var;
    }
}
