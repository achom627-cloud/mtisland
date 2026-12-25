package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v64 {
    public final t9 a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public t9 h;
    public final /* synthetic */ int j;
    public boolean b = true;
    public final HashMap i = new HashMap();

    public v64(t9 t9Var, int i) {
        this.j = i;
        this.a = t9Var;
    }

    public final void a(p9 p9Var, int i, z35 z35Var) {
        float f = i;
        long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(f)) << 32;
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f)) & 4294967295L;
        while (true) {
            long jD = jFloatToRawIntBits | jFloatToRawIntBits2;
            do {
                switch (this.j) {
                    case 0:
                        nf5 nf5Var = z35Var.N0;
                        if (nf5Var != null) {
                            vg3 vg3Var = (vg3) nf5Var;
                            float[] fArrB = vg3Var.b();
                            if (!vg3Var.m0) {
                                jD = mn4.b(jD, fArrB);
                            }
                        }
                        jD = h6a.d(jD, z35Var.z0);
                        break;
                    default:
                        ch4 ch4VarD1 = z35Var.d1();
                        ch4VarD1.getClass();
                        long j = ch4VarD1.p0;
                        jD = p95.h((((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32), jD);
                        break;
                }
                z35Var = z35Var.q0;
                z35Var.getClass();
                if (z35Var.equals(this.a.r())) {
                    int iRound = Math.round(p9Var instanceof dl3 ? Float.intBitsToFloat((int) (jD & 4294967295L)) : Float.intBitsToFloat((int) (jD >> 32)));
                    HashMap map = this.i;
                    if (map.containsKey(p9Var)) {
                        int iIntValue = ((Number) xl4.c(p9Var, map)).intValue();
                        dl3 dl3Var = s9.a;
                        iRound = ((Number) p9Var.a.k(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
                    }
                    map.put(p9Var, Integer.valueOf(iRound));
                    return;
                }
            } while (!b(z35Var).containsKey(p9Var));
            float fC = c(z35Var, p9Var);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fC);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fC);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        }
    }

    public final Map b(z35 z35Var) {
        switch (this.j) {
            case 0:
                return z35Var.M0().a();
            default:
                ch4 ch4VarD1 = z35Var.d1();
                ch4VarD1.getClass();
                return ch4VarD1.M0().a();
        }
    }

    public final int c(z35 z35Var, p9 p9Var) {
        switch (this.j) {
            case 0:
                return z35Var.i0(p9Var);
            default:
                ch4 ch4VarD1 = z35Var.d1();
                ch4VarD1.getClass();
                return ch4VarD1.i0(p9Var);
        }
    }

    public final boolean d() {
        return this.c || this.e || this.f || this.g;
    }

    public final boolean e() {
        h();
        return this.h != null;
    }

    public final void f() {
        this.b = true;
        t9 t9Var = this.a;
        t9 t9VarS = t9Var.s();
        if (t9VarS == null) {
            return;
        }
        if (this.c) {
            t9VarS.b0();
        } else if (this.e || this.d) {
            t9VarS.requestLayout();
        }
        if (this.f) {
            t9Var.b0();
        }
        if (this.g) {
            t9Var.requestLayout();
        }
        t9VarS.a().f();
    }

    public final void g() {
        HashMap map = this.i;
        map.clear();
        x xVar = new x(4, this);
        t9 t9Var = this.a;
        t9Var.j(xVar);
        map.putAll(b(t9Var.r()));
        this.b = false;
    }

    public final void h() {
        v64 v64VarA;
        v64 v64VarA2;
        boolean zD = d();
        t9 t9Var = this.a;
        if (!zD) {
            t9 t9VarS = t9Var.s();
            if (t9VarS == null) {
                return;
            }
            t9Var = t9VarS.a().h;
            if (t9Var == null || !t9Var.a().d()) {
                t9 t9Var2 = this.h;
                if (t9Var2 == null || t9Var2.a().d()) {
                    return;
                }
                t9 t9VarS2 = t9Var2.s();
                if (t9VarS2 != null && (v64VarA2 = t9VarS2.a()) != null) {
                    v64VarA2.h();
                }
                t9 t9VarS3 = t9Var2.s();
                t9Var = (t9VarS3 == null || (v64VarA = t9VarS3.a()) == null) ? null : v64VarA.h;
            }
        }
        this.h = t9Var;
    }
}
