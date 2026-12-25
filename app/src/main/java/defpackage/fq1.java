package defpackage;

import android.content.Context;
import android.os.Build;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fq1 implements z83 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ fq1(hb4 hb4Var, boolean z, dy7 dy7Var, rb7 rb7Var, ac7 ac7Var, s95 s95Var) {
        this.W = hb4Var;
        this.V = z;
        this.X = dy7Var;
        this.Y = rb7Var;
        this.Z = ac7Var;
        this.a0 = s95Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        jc7 jc7Var;
        c64 c64Var;
        c64 c64Var2;
        ob6 ob6Var;
        int i = this.U;
        boolean z = this.V;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.a0;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        Object obj5 = this.X;
        Object obj6 = this.W;
        switch (i) {
            case 0:
                hb4 hb4Var = (hb4) obj6;
                ji5 ji5Var = hb4Var.o;
                dy7 dy7Var = (dy7) obj5;
                rb7 rb7Var = (rb7) obj4;
                ac7 ac7Var = (ac7) obj3;
                s95 s95Var = (s95) obj2;
                c64 c64Var3 = (c64) obj;
                hb4Var.h = c64Var3;
                tc7 tc7VarD = hb4Var.d();
                if (tc7VarD != null) {
                    tc7VarD.b = c64Var3;
                }
                if (z) {
                    if (hb4Var.a() == ci3.V) {
                        if (((Boolean) hb4Var.l.getValue()).booleanValue() && ((ab4) dy7Var).b()) {
                            rb7Var.r();
                        } else {
                            rb7Var.o();
                        }
                        hb4Var.m.setValue(Boolean.valueOf(s9a.d(rb7Var, true)));
                        hb4Var.n.setValue(Boolean.valueOf(s9a.d(rb7Var, false)));
                        ji5Var.setValue(Boolean.valueOf(ad7.c(ac7Var.b)));
                    } else if (hb4Var.a() == ci3.W) {
                        ji5Var.setValue(Boolean.valueOf(s9a.d(rb7Var, true)));
                    }
                    u59.i(hb4Var, ac7Var, s95Var);
                    tc7 tc7VarD2 = hb4Var.d();
                    if (tc7VarD2 != null && (jc7Var = hb4Var.e) != null && hb4Var.b() && (c64Var = tc7VarD2.b) != null && c64Var.F() && (c64Var2 = tc7VarD2.c) != null) {
                        sc7 sc7Var = tc7VarD2.a;
                        ng ngVar = new ng(5, c64Var);
                        x16 x16VarC = m1a.c(c64Var);
                        x16 x16VarQ = c64Var.Q(c64Var2, false);
                        if (oz3.d((jc7) jc7Var.a.b.get(), jc7Var)) {
                            jc7Var.b.e(ac7Var, s95Var, sc7Var, ngVar, x16VarC, x16VarQ);
                        }
                    }
                }
                return mm7Var;
            case 1:
                List list = (List) obj6;
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94Var.h(list.size(), null, new j5(15, list), new ij1(2039820996, true, new g75(list, (b75) obj5, (z83) obj4, (Context) obj3, this.V, (x83) obj2, list)));
                return mm7Var;
            default:
                oy4 oy4Var = (oy4) obj6;
                k21 k21Var = ((y31) obj5).a;
                dt7 dt7Var = (dt7) obj4;
                qx0 qx0Var = (qx0) obj3;
                oy4 oy4Var2 = (oy4) obj2;
                Float f = (Float) obj;
                float fFloatValue = f.floatValue();
                if ((fFloatValue <= 0.0f || fFloatValue >= 1.0f) && ((Number) oy4Var.getValue()).floatValue() != fFloatValue) {
                    if (k21Var.d0) {
                        dt7Var.i(et7.c0);
                    }
                    if (z) {
                        ob6Var = fFloatValue <= 0.0f ? ob6.Y : ob6.X;
                    } else {
                        ob6Var = fFloatValue <= 0.0f ? ob6.U : ob6.V;
                    }
                    qx0Var.c(ob6Var);
                } else if (((Number) oy4Var.getValue()).floatValue() != fFloatValue && k21Var.d0 && (fFloatValue >= 0.04f || fFloatValue <= 0.96f)) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        if (ln4.i(((Number) oy4Var.getValue()).floatValue() / 0.02f) != ln4.i(fFloatValue / 0.02f)) {
                            dt7Var.j(fFloatValue);
                        }
                    } else if (ln4.i(((Number) oy4Var.getValue()).floatValue() / 0.05f) != ln4.i(fFloatValue / 0.05f)) {
                        dt7Var.j(fFloatValue);
                    }
                }
                int iOrdinal = k21Var.e.ordinal();
                if (iOrdinal == 0) {
                    qx0Var.s0.c(f);
                } else if (iOrdinal == 1) {
                    qx0Var.t0.c(f);
                } else {
                    if (iOrdinal != 2) {
                        ev2.m();
                        return null;
                    }
                    qx0Var.u0.c(f);
                }
                oy4Var.setValue(f);
                oy4Var2.setValue(f);
                return mm7Var;
        }
    }

    public /* synthetic */ fq1(oy4 oy4Var, y31 y31Var, dt7 dt7Var, boolean z, qx0 qx0Var, oy4 oy4Var2) {
        this.W = oy4Var;
        this.X = y31Var;
        this.Y = dt7Var;
        this.V = z;
        this.Z = qx0Var;
        this.a0 = oy4Var2;
    }

    public /* synthetic */ fq1(List list, b75 b75Var, z83 z83Var, Context context, boolean z, x83 x83Var) {
        this.W = list;
        this.X = b75Var;
        this.Y = z83Var;
        this.Z = context;
        this.V = z;
        this.a0 = x83Var;
    }
}
