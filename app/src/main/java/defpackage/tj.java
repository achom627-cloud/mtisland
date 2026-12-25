package defpackage;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tj {
    public static final ds1 a = ds1.R("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa", "rx", "ry");
    public static final ds1 b = ds1.R("k");

    public static void a(nj njVar, ji4 ji4Var) {
        Float fValueOf = Float.valueOf(0.0f);
        List list = (List) njVar.b;
        if (list.isEmpty()) {
            list.add(new l44(ji4Var, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(ji4Var.m)));
        } else if (((l44) list.get(0)).b == null) {
            list.set(0, new l44(ji4Var, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(ji4Var.m)));
        }
    }

    public static boolean b(nj njVar) {
        if (njVar != null) {
            return njVar.g() && ((Float) ((l44) ((List) njVar.b).get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0121  */
    public static sj c(z24 z24Var, ji4 ji4Var) {
        mj mjVar;
        boolean z = z24Var.I() == 3;
        if (z) {
            z24Var.h();
        }
        oj ojVarA = null;
        uj ujVarB = null;
        nj njVarD = null;
        mj mjVar2 = null;
        nj njVarD2 = null;
        nj njVarD3 = null;
        nj njVarD4 = null;
        nj njVarD5 = null;
        nj njVarD6 = null;
        mj mjVarF = null;
        nj njVarD7 = null;
        nj njVarD8 = null;
        while (z24Var.y()) {
            switch (z24Var.R(a)) {
                case 0:
                    z24Var.h();
                    while (z24Var.y()) {
                        if (z24Var.R(b) != 0) {
                            z24Var.T();
                            z24Var.U();
                        } else {
                            ojVarA = pj.a(z24Var, ji4Var);
                        }
                    }
                    z24Var.r();
                    break;
                case 1:
                    ujVarB = pj.b(z24Var, ji4Var);
                    break;
                case 2:
                    mjVar2 = new mj(4, o44.a(z24Var, ji4Var, 1.0f, k6a.b0, false));
                    break;
                case 3:
                    njVarD6 = r2a.d(z24Var, ji4Var, false);
                    a(njVarD6, ji4Var);
                    break;
                case 4:
                    njVarD = r2a.d(z24Var, ji4Var, false);
                    a(njVarD, ji4Var);
                    break;
                case 5:
                    mjVarF = r2a.f(z24Var, ji4Var);
                    break;
                case 6:
                    njVarD7 = r2a.d(z24Var, ji4Var, false);
                    break;
                case 7:
                    njVarD8 = r2a.d(z24Var, ji4Var, false);
                    break;
                case 8:
                    njVarD2 = r2a.d(z24Var, ji4Var, false);
                    break;
                case 9:
                    njVarD3 = r2a.d(z24Var, ji4Var, false);
                    break;
                case 10:
                    njVarD4 = r2a.d(z24Var, ji4Var, false);
                    a(njVarD4, ji4Var);
                    break;
                case 11:
                    njVarD5 = r2a.d(z24Var, ji4Var, false);
                    a(njVarD5, ji4Var);
                    break;
                default:
                    z24Var.T();
                    z24Var.U();
                    break;
            }
        }
        if (z) {
            z24Var.r();
        }
        if (ojVarA == null || (ojVarA.g() && ((PointF) ((l44) ojVarA.a.get(0)).b).equals(0.0f, 0.0f))) {
            ojVarA = null;
        }
        uj ujVar = (ujVarB == null || (!(ujVarB instanceof qj) && ujVarB.g() && ((PointF) ((l44) ujVarB.f().get(0)).b).equals(0.0f, 0.0f))) ? null : ujVarB;
        nj njVar = b(njVarD) ? null : njVarD;
        if (mjVar2 == null) {
            mjVar = null;
        } else {
            if (mjVar2.g()) {
                qb6 qb6Var = (qb6) ((l44) ((List) mjVar2.b).get(0)).b;
                if (qb6Var.a == 1.0f && qb6Var.b == 1.0f) {
                    mjVar = null;
                }
            }
            mjVar = mjVar2;
        }
        return new sj(ojVarA, ujVar, mjVar, njVar, mjVarF, njVarD7, njVarD8, (njVarD2 == null || (njVarD2.g() && ((Float) ((l44) ((List) njVarD2.b).get(0)).b).floatValue() == 0.0f)) ? null : njVarD2, (njVarD3 == null || (njVarD3.g() && ((Float) ((l44) ((List) njVarD3.b).get(0)).b).floatValue() == 0.0f)) ? null : njVarD3, b(njVarD4) ? null : njVarD4, b(njVarD5) ? null : njVarD5, b(njVarD6) ? null : njVarD6);
    }
}
