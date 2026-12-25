package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class md6 extends e67 implements n93 {
    public g15 Y;
    public long Z;
    public float a0;
    public int b0;
    public /* synthetic */ Object c0;
    public final /* synthetic */ g26 d0;
    public final /* synthetic */ i26 e0;
    public final /* synthetic */ fi5 f0;
    public final /* synthetic */ g26 g0;
    public final /* synthetic */ j26 h0;
    public final /* synthetic */ q05 i0;
    public final /* synthetic */ oy4 j0;
    public final /* synthetic */ f26 k0;
    public final /* synthetic */ j26 l0;
    public final /* synthetic */ gr1 m0;
    public final /* synthetic */ n67 n0;
    public final /* synthetic */ lj o0;
    public final /* synthetic */ lj p0;
    public final /* synthetic */ float q0;
    public final /* synthetic */ f26 r0;
    public final /* synthetic */ lj s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md6(g26 g26Var, i26 i26Var, fi5 fi5Var, g26 g26Var2, j26 j26Var, q05 q05Var, oy4 oy4Var, f26 f26Var, j26 j26Var2, gr1 gr1Var, n67 n67Var, lj ljVar, lj ljVar2, float f, f26 f26Var2, lj ljVar3, rp1 rp1Var) {
        super(2, rp1Var);
        this.d0 = g26Var;
        this.e0 = i26Var;
        this.f0 = fi5Var;
        this.g0 = g26Var2;
        this.h0 = j26Var;
        this.i0 = q05Var;
        this.j0 = oy4Var;
        this.k0 = f26Var;
        this.l0 = j26Var2;
        this.m0 = gr1Var;
        this.n0 = n67Var;
        this.o0 = ljVar;
        this.p0 = ljVar2;
        this.q0 = f;
        this.r0 = f26Var2;
        this.s0 = ljVar3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((md6) v((rp1) obj2, (o15) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        md6 md6Var = new md6(this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, rp1Var);
        md6Var.c0 = obj;
        return md6Var;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01f3 A[PHI: r7
      0x01f3: PHI (r7v8 hr1) = (r7v1 hr1), (r7v4 hr1), (r7v9 hr1) binds: [B:70:0x01f1, B:54:0x0151, B:58:0x0180] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01f4 A[PHI: r26
      0x01f4: PHI (r26v4 mm7) = (r26v0 mm7), (r7v0 mm7), (r26v5 mm7) binds: [B:70:0x01f1, B:44:0x0107, B:58:0x0180] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        hr1 hr1Var;
        long jUptimeMillis;
        f26 f26Var;
        j26 j26Var;
        float f;
        f26 f26Var2;
        g15 g15Var;
        float f2;
        uz4 uz4VarG;
        o15 o15Var = (o15) this.c0;
        int i = this.b0;
        mm7 mm7Var = mm7.a;
        g26 g26Var = this.d0;
        hr1 hr1Var2 = hr1.U;
        if (i == 0) {
            fy9.e(obj);
            boolean z = o15Var instanceof n15;
            lj ljVar = this.o0;
            lj ljVar2 = this.s0;
            gr1 gr1Var = this.m0;
            f26 f26Var3 = this.r0;
            j26 j26Var2 = this.h0;
            j26 j26Var3 = this.l0;
            f26 f26Var4 = this.k0;
            if (!z) {
                mm7Var = mm7Var;
                hr1Var = hr1Var2;
                boolean z2 = !f26Var4.U && ((Number) ljVar.e()).floatValue() > 0.001f;
                String str = (String) j26Var2.U;
                g26Var.U = Float.NaN;
                t04 t04Var = (t04) j26Var3.U;
                if (t04Var != null) {
                    t04Var.m(null);
                }
                nk3.z(f26Var3, gr1Var, ljVar2, false);
                t7a.e(gr1Var, null, null, new en(z2, this.i0, str, this.j0, this.o0, (rp1) null), 3);
                Float f3 = new Float(0.0f);
                lj7 lj7Var = mn1.A;
                this.c0 = null;
                this.Y = null;
                this.b0 = 3;
                if (lj.c(this.p0, f3, lj7Var, null, null, this, 12) == hr1Var) {
                    return hr1Var;
                }
                return mm7Var;
            }
            g15 g15Var2 = ((n15) o15Var).a;
            jUptimeMillis = SystemClock.uptimeMillis();
            boolean zIsNaN = Float.isNaN(g26Var.U);
            g26 g26Var2 = this.g0;
            i26 i26Var = this.e0;
            if (zIsNaN) {
                f = 1.0f;
                g26Var.U = g15Var2.d;
                i26Var.U = jUptimeMillis;
                this.f0.k(g15Var2.a == 0 ? 1.0f : 0.0f);
                g26Var2.U = g15Var2.c;
                q05 q05Var = this.i0;
                j26Var2.U = (q05Var == null || (uz4VarG = q05Var.b.g()) == null) ? null : uz4VarG.Z;
                this.j0.setValue(Boolean.FALSE);
                f26Var4.U = false;
                t04 t04Var2 = (t04) j26Var3.U;
                if (t04Var2 != null) {
                    t04Var2.m(null);
                }
                lj ljVar3 = this.o0;
                gr1 gr1Var2 = this.m0;
                f26Var = f26Var4;
                j26Var = j26Var3;
                gf gfVar = new gf(f26Var, ljVar3, f26Var3, gr1Var2, this.s0, null, 15);
                f26Var2 = f26Var3;
                j26Var.U = t7a.e(gr1Var2, null, null, gfVar, 3);
            } else {
                f26Var = f26Var4;
                j26Var = j26Var3;
                f = 1.0f;
                f26Var2 = f26Var3;
            }
            float f4 = g15Var2.b;
            if ((f4 > 0.0f || Math.abs(g15Var2.c - g26Var2.U) > f) && !f26Var.U) {
                f26Var.U = true;
                t04 t04Var3 = (t04) j26Var.U;
                if (t04Var3 != null) {
                    t04Var3.m(null);
                }
            }
            if (f26Var.U) {
                nk3.z(f26Var2, gr1Var, ljVar2, f4 >= 0.1f);
                float f5 = 1000.0f * f4;
                long j = jUptimeMillis - i26Var.U;
                if (j < 16) {
                    j = 16;
                }
                float f6 = f5 / j;
                float fC = kq5.c(f6, 1.5f, 3.5f, 0.0f, f);
                n67 n67Var = this.n0;
                n67Var.a = fC;
                n67Var.b = jUptimeMillis;
                Float f7 = new Float(f4);
                this.c0 = null;
                this.Y = g15Var2;
                this.Z = jUptimeMillis;
                this.a0 = f6;
                this.b0 = 1;
                hr1Var = hr1Var2;
                if (ljVar.h(this, f7) != hr1Var) {
                    g15Var = g15Var2;
                    f2 = f6;
                }
                return hr1Var;
            }
            return mm7Var;
        }
        if (i != 1) {
            if (i == 2) {
                fy9.e(obj);
                return mm7Var;
            }
            if (i != 3) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
            return mm7Var;
        }
        f2 = this.a0;
        long j2 = this.Z;
        g15Var = this.Y;
        fy9.e(obj);
        g26Var = g26Var;
        mm7Var = mm7Var;
        hr1Var = hr1Var2;
        jUptimeMillis = j2;
        float f8 = (g15Var.d - g26Var.U) * 0.3f;
        float f9 = this.q0;
        Float f10 = new Float(xu9.b(f8, -f9, f9));
        this.c0 = null;
        this.Y = null;
        this.Z = jUptimeMillis;
        this.a0 = f2;
        this.b0 = 2;
        if (this.p0.h(this, f10) == hr1Var) {
            return hr1Var;
        }
        return mm7Var;
    }
}
