package defpackage;

import android.view.ViewConfiguration;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mv4 extends j45 {
    public final i36 f;
    public final o90 g;
    public dz6 h;

    public mv4(wf6 wf6Var, i36 i36Var, hj1 hj1Var, dc2 dc2Var) {
        super(wf6Var, hj1Var, dc2Var);
        this.f = i36Var;
        this.g = d58.a(Integer.MAX_VALUE, null, null, 6);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public static final Object c(mv4 mv4Var, wf6 wf6Var, iv4 iv4Var, float f, float f2, sp1 sp1Var) {
        jv4 jv4Var;
        mm7 mm7Var;
        Object obj;
        g26 g26Var;
        float f3;
        wf6 wf6Var2;
        ds1 ds1Var = mv4Var.e;
        if (sp1Var instanceof jv4) {
            jv4Var = (jv4) sp1Var;
            int i = jv4Var.c0;
            if ((i & Integer.MIN_VALUE) != 0) {
                jv4Var.c0 = i - Integer.MIN_VALUE;
            } else {
                jv4Var = new jv4(mv4Var, sp1Var);
            }
        } else {
            jv4Var = new jv4(mv4Var, sp1Var);
        }
        jv4 jv4Var2 = jv4Var;
        Object obj2 = jv4Var2.a0;
        int i2 = jv4Var2.c0;
        mm7 mm7Var2 = mm7.a;
        Object obj3 = hr1.U;
        if (i2 == 0) {
            j26 j26VarJ = kq5.j(obj2);
            j26VarJ.U = iv4Var;
            mm7Var = mm7Var2;
            long j = iv4Var.b;
            long j2 = iv4Var.a;
            ((qs7) ds1Var.V).a(Float.intBitsToFloat((int) (j2 >> 32)), j);
            ((qs7) ds1Var.W).a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
            iv4 iv4VarG = g(mv4Var.g);
            if (iv4VarG != null) {
                long j3 = iv4VarG.b;
                long j4 = iv4VarG.a;
                ((qs7) ds1Var.V).a(Float.intBitsToFloat((int) (j4 >> 32)), j3);
                ((qs7) ds1Var.W).a(Float.intBitsToFloat((int) (j4 & 4294967295L)), j3);
                j26VarJ.U = ((iv4) j26VarJ.U).a(iv4VarG);
            }
            g26 g26Var2 = new g26();
            float fH = wf6Var.h(wf6Var.f(((iv4) j26VarJ.U).a));
            g26Var2.U = fH;
            if (!nz8.a(fH)) {
                j26 j26Var = new j26();
                j26Var.U = v2a.a(0.0f, 0.0f, 30);
                obj = obj3;
                n93 kv4Var = new kv4(g26Var2, j26Var, j26VarJ, f, mv4Var, f2, wf6Var, null);
                jv4Var2.X = wf6Var;
                jv4Var2.Y = g26Var2;
                jv4Var2.Z = f2;
                jv4Var2.c0 = 1;
                if (mv4Var.b(kv4Var, jv4Var2) != obj) {
                    g26Var = g26Var2;
                    f3 = f2;
                    wf6Var2 = wf6Var;
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fy9.e(obj2);
                return mm7Var2;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        f3 = jv4Var2.Z;
        g26Var = jv4Var2.Y;
        wf6Var2 = jv4Var2.X;
        fy9.e(obj2);
        obj = obj3;
        mm7Var = mm7Var2;
        long jD = po8.d(((qs7) ds1Var.V).c(Float.MAX_VALUE), ((qs7) ds1Var.W).c(Float.MAX_VALUE));
        if (jD == 0) {
            float fE = wf6Var2.e(Math.signum(g26Var.U)) * Math.min(Math.abs(g26Var.U) / 100.0f, f3) * 1000.0f;
            if (fE == 0.0f) {
                jD = 0;
            } else {
                jD = wf6Var2.d == vd5.V ? po8.d(fE, 0.0f) : po8.d(0.0f, fE);
            }
        }
        n93 n93Var = mv4Var.b;
        ns7 ns7Var = new ns7(jD);
        jv4Var2.X = null;
        jv4Var2.Y = null;
        jv4Var2.c0 = 2;
        return n93Var.k(ns7Var, jv4Var2) == obj ? obj : mm7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object d(mv4 mv4Var, j26 j26Var, g26 g26Var, wf6 wf6Var, j26 j26Var2, long j, sp1 sp1Var) {
        lv4 lv4Var;
        g26 g26Var2;
        wf6 wf6Var2;
        j26 j26Var3;
        boolean z;
        if (sp1Var instanceof lv4) {
            lv4Var = (lv4) sp1Var;
            int i = lv4Var.d0;
            if ((i & Integer.MIN_VALUE) != 0) {
                lv4Var.d0 = i - Integer.MIN_VALUE;
            } else {
                lv4Var = new lv4(sp1Var);
            }
        } else {
            lv4Var = new lv4(sp1Var);
        }
        Object objH = lv4Var.c0;
        int i2 = lv4Var.d0;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(objH);
            if (j < 0) {
                return Boolean.FALSE;
            }
            yk3 yk3Var = new yk3(mv4Var, rp1Var, 7);
            lv4Var.X = mv4Var;
            lv4Var.Y = j26Var;
            lv4Var.Z = g26Var;
            lv4Var.a0 = wf6Var;
            lv4Var.b0 = j26Var2;
            lv4Var.d0 = 1;
            objH = i70.h(j, yk3Var, lv4Var);
            hr1 hr1Var = hr1.U;
            if (objH == hr1Var) {
                return hr1Var;
            }
            g26Var2 = g26Var;
            wf6Var2 = wf6Var;
            j26Var3 = j26Var2;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j26 j26Var4 = lv4Var.b0;
            wf6 wf6Var3 = lv4Var.a0;
            g26Var2 = lv4Var.Z;
            j26 j26Var5 = lv4Var.Y;
            mv4 mv4Var2 = lv4Var.X;
            fy9.e(objH);
            j26Var3 = j26Var4;
            wf6Var2 = wf6Var3;
            j26Var = j26Var5;
            mv4Var = mv4Var2;
        }
        iv4 iv4Var = (iv4) objH;
        if (iv4Var != null) {
            boolean z2 = ((iv4) j26Var.U).c;
            long j2 = iv4Var.a;
            j26Var.U = new iv4(j2, iv4Var.b, z2);
            g26Var2.U = wf6Var2.j(wf6Var2.f(j2));
            j26Var3.U = v2a.a(0.0f, 0.0f, 30);
            ds1 ds1Var = mv4Var.e;
            long j3 = iv4Var.b;
            long j4 = iv4Var.a;
            ((qs7) ds1Var.V).a(Float.intBitsToFloat((int) (j4 >> 32)), j3);
            ((qs7) ds1Var.W).a(Float.intBitsToFloat((int) (j4 & 4294967295L)), j3);
            z = !nz8.a(g26Var2.U);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static iv4 g(o90 o90Var) {
        iv4 iv4Var = null;
        ml6 ml6VarA = ol6.a(new vt1(new hv4(o90Var, 0), 0 == true ? 1 : 0, 3));
        while (ml6VarA.hasNext()) {
            iv4 iv4VarA = (iv4) ml6VarA.next();
            if (iv4Var != null) {
                iv4VarA = iv4Var.a(iv4VarA);
            }
            iv4Var = iv4VarA;
        }
        return iv4Var;
    }

    public final float e(vf6 vf6Var, float f) {
        wf6 wf6Var = this.a;
        long jI = wf6Var.i(wf6Var.e(f));
        wf6 wf6Var2 = vf6Var.a;
        return wf6Var.h(wf6Var.f(wf6Var2.d(wf6Var2.k, jI, 1)));
    }

    public final boolean f(dq5 dq5Var) {
        long j;
        ViewConfiguration viewConfiguration = (ViewConfiguration) this.f.V;
        float f = -viewConfiguration.getScaledVerticalScrollFactor();
        float f2 = -viewConfiguration.getScaledHorizontalScrollFactor();
        List list = dq5Var.a;
        p95 p95Var = new p95(0L);
        int size = list.size();
        boolean zC = false;
        int i = 0;
        while (true) {
            j = p95Var.a;
            if (i >= size) {
                break;
            }
            p95Var = new p95(p95.h(j, ((lq5) list.get(i)).j));
            i++;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) * f2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) * f)) & 4294967295L);
        wf6 wf6Var = this.a;
        float fJ = wf6Var.j(wf6Var.f(jFloatToRawIntBits));
        if (fJ != 0.0f) {
            lf6 lf6Var = wf6Var.a;
            zC = fJ > 0.0f ? lf6Var.c() : lf6Var.a();
        }
        if (zC) {
            return !(this.g.c(new iv4(jFloatToRawIntBits, ((lq5) df1.F(dq5Var.a)).b, false)) instanceof b91);
        }
        return this.d;
    }
}
