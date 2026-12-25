package defpackage;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w4a {
    public static kt3 a;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(xe6 xe6Var, float f, bm bmVar, q82 q82Var, z83 z83Var, sp1 sp1Var) {
        zv6 zv6Var;
        float f2;
        g26 g26Var;
        if (sp1Var instanceof zv6) {
            zv6Var = (zv6) sp1Var;
            int i = zv6Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                zv6Var.b0 = i - Integer.MIN_VALUE;
            } else {
                zv6Var = new zv6(sp1Var);
            }
        } else {
            zv6Var = new zv6(sp1Var);
        }
        Object obj = zv6Var.a0;
        int i2 = zv6Var.b0;
        if (i2 == 0) {
            fy9.e(obj);
            g26 g26Var2 = new g26();
            boolean z = ((Number) bmVar.b()).floatValue() == 0.0f;
            yv6 yv6Var = new yv6(f, g26Var2, xe6Var, z83Var, 0);
            zv6Var.Y = bmVar;
            zv6Var.Z = g26Var2;
            zv6Var.X = f;
            zv6Var.b0 = 1;
            Object objD = p7a.d(bmVar, q82Var, !z, yv6Var, zv6Var);
            hr1 hr1Var = hr1.U;
            if (objD == hr1Var) {
                return hr1Var;
            }
            f2 = f;
            g26Var = g26Var2;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f2 = zv6Var.X;
            g26Var = zv6Var.Z;
            bmVar = zv6Var.Y;
            fy9.e(obj);
        }
        return new ul(new Float(f2 - g26Var.U), bmVar);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final Object b(xe6 xe6Var, float f, float f2, bm bmVar, yl ylVar, z83 z83Var, sp1 sp1Var) {
        aw6 aw6Var;
        float fFloatValue;
        bm bmVar2;
        g26 g26Var;
        float f3 = f;
        if (sp1Var instanceof aw6) {
            aw6Var = (aw6) sp1Var;
            int i = aw6Var.c0;
            if ((i & Integer.MIN_VALUE) != 0) {
                aw6Var.c0 = i - Integer.MIN_VALUE;
            } else {
                aw6Var = new aw6(sp1Var);
            }
        } else {
            aw6Var = new aw6(sp1Var);
        }
        aw6 aw6Var2 = aw6Var;
        Object obj = aw6Var2.b0;
        int i2 = aw6Var2.c0;
        if (i2 == 0) {
            fy9.e(obj);
            g26 g26Var2 = new g26();
            fFloatValue = ((Number) bmVar.b()).floatValue();
            Float f4 = new Float(f3);
            boolean z = ((Number) bmVar.b()).floatValue() == 0.0f;
            yv6 yv6Var = new yv6(f2, g26Var2, xe6Var, z83Var, 1);
            aw6Var2.Z = bmVar;
            aw6Var2.a0 = g26Var2;
            aw6Var2.X = f3;
            aw6Var2.Y = fFloatValue;
            aw6Var2.c0 = 1;
            Object objE = p7a.e(bmVar, f4, ylVar, !z, yv6Var, aw6Var2);
            hr1 hr1Var = hr1.U;
            if (objE == hr1Var) {
                return hr1Var;
            }
            bmVar2 = bmVar;
            g26Var = g26Var2;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            float f5 = aw6Var2.Y;
            float f6 = aw6Var2.X;
            g26Var = aw6Var2.a0;
            bmVar2 = aw6Var2.Z;
            fy9.e(obj);
            fFloatValue = f5;
            f3 = f6;
        }
        return new ul(new Float(f3 - g26Var.U), v2a.f(bmVar2, 0.0f, d(((Number) bmVar2.b()).floatValue(), fFloatValue), 29));
    }

    public static final void c(wl wlVar, xe6 xe6Var, z83 z83Var, float f) {
        float fA;
        try {
            fA = xe6Var.a(f);
        } catch (CancellationException unused) {
            wlVar.a();
            fA = 0.0f;
        }
        z83Var.n(Float.valueOf(fA));
        if (Math.abs(f - fA) > 0.5f) {
            wlVar.a();
        }
    }

    public static final float d(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return (f2 <= 0.0f ? f >= f2 : f <= f2) ? f : f2;
    }

    public static final kt3 e() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.AvTimer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(12.0f, 17.0f));
        arrayList.add(new tj5(-1.0f, 0.0f));
        arrayList.add(new pj5(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
        arrayList.add(new pj5(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new lj5(7.0f, 12.0f));
        arrayList2.add(new tj5(-1.0f, 0.0f));
        arrayList2.add(new pj5(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
        arrayList2.add(new pj5(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
        jt3.a(jt3Var, arrayList2, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new lj5(17.0f, 12.0f));
        arrayList3.add(new tj5(-1.0f, 0.0f));
        arrayList3.add(new pj5(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
        arrayList3.add(new pj5(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
        jt3.a(jt3Var, arrayList3, 0, ex6Var3);
        ex6 ex6Var4 = new ex6(j);
        bj5 bj5VarI = j33.i(12.0f, 3.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(2.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-0.92f);
        bj5VarI.e(3.31f, 0.48f, 5.87f, 3.25f, 6.0f, 6.66f);
        bj5VarI.e(0.14f, 3.85f, -3.03f, 7.2f, -6.88f, 7.26f);
        bj5VarI.d(8.19f, 19.06f, 5.0f, 15.91f, 5.0f, 12.0f);
        bj5VarI.e(0.0f, -1.68f, 0.59f, -3.22f, 1.58f, -4.42f);
        bj5VarI.i(4.71f, 4.72f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.h(7.26f, 5.46f);
        bj5VarI.e(-0.38f, -0.38f, -1.0f, -0.39f, -1.4f, -0.02f);
        bj5VarI.d(4.1f, 7.07f, 3.0f, 9.4f, 3.0f, 12.0f);
        bj5VarI.e(0.0f, 5.04f, 4.14f, 9.12f, 9.21f, 9.0f);
        bj5VarI.e(4.7f, -0.11f, 8.63f, -4.01f, 8.78f, -8.71f);
        bj5VarI.d(21.16f, 7.19f, 17.07f, 3.0f, 12.0f, 3.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var4);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final er3 f(gr3 gr3Var, er3 er3Var) {
        gr3Var.getClass();
        er3Var.getClass();
        return gr3Var == gr3.W ? er3.U : er3Var;
    }
}
