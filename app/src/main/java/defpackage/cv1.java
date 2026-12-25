package defpackage;

import android.util.Log;
import androidx.camera.camera2.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.camera2.compat.quirk.UseTorchAsFlashQuirk;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cv1 implements hx5 {
    public final av1 a;
    public final bv1 b;
    public final dv1 c;
    public final int d;

    public cv1(av1 av1Var, bv1 bv1Var, dv1 dv1Var, int i) {
        this.a = av1Var;
        this.b = bv1Var;
        this.c = dv1Var;
        this.d = i;
    }

    @Override // defpackage.ix5
    public final Object get() {
        fq7 fq7Var;
        av1 av1Var = this.a;
        dv1 dv1Var = this.c;
        bv1 bv1Var = this.b;
        int i = this.d;
        switch (i) {
            case 0:
                vp7 vp7Var = (vp7) dv1Var.b.get();
                cq7 cq7Var = (cq7) bv1Var.k.get();
                if (dv1Var.c.get() == null) {
                    return new yo7(vp7Var, cq7Var, (bp7) dv1Var.l.get(), dv1Var.j, dv1Var.i, dv1Var.h);
                }
                e83.s();
                return null;
            case 1:
                vo7 vo7Var = dv1Var.a;
                bk0 bk0Var = (bk0) bv1Var.y.get();
                vo7Var.getClass();
                bk0Var.getClass();
                if (cba.f("CXCP", 3)) {
                    Log.d("CXCP", "Prepared UseCaseGraphContext (Deferred)");
                }
                return new vp7(new uo7(vo7Var, 0), bk0Var, vo7Var.b, new uo7(vo7Var, 1));
            case 2:
                dv1Var.a.getClass();
                return null;
            case 3:
                return new lb2(dv1Var.k, (cq7) bv1Var.k.get());
            case 4:
                return new ip7(dv1Var.h, dv1Var.e, (vp7) dv1Var.b.get(), dv1Var.j, (cq7) bv1Var.k.get(), (ol0) av1Var.a.f);
            case 5:
                hx5 hx5Var = dv1Var.f;
                hx5 hx5Var2 = dv1Var.g;
                hx5Var.getClass();
                hx5Var2.getClass();
                if (c11.c) {
                    Object obj = hx5Var2.get();
                    obj.getClass();
                    return (y01) obj;
                }
                Object obj2 = hx5Var.get();
                obj2.getClass();
                return (y01) obj2;
            case 6:
                r01 r01Var = (r01) dv1Var.d.get();
                l03 l03Var = (l03) bv1Var.r.get();
                ch7 ch7Var = (ch7) bv1Var.q.get();
                nt7 nt7Var = (nt7) bv1Var.u.get();
                cq7 cq7Var2 = (cq7) bv1Var.k.get();
                yh1 yh1Var = (yh1) bv1Var.m.get();
                tj0 tj0Var = (tj0) bv1Var.j.get();
                bv1Var.c.a();
                mz3 mz3Var = (mz3) bv1Var.E.get();
                tj0Var.getClass();
                mz3Var.getClass();
                if (tj0Var.a().a(UseTorchAsFlashQuirk.class)) {
                    zm4 zm4Var = new zm4();
                    zm4Var.U = tj0Var;
                    new g77(new gc7(6, zm4Var));
                    fq7Var = zm4Var;
                } else {
                    fq7Var = hu4.Z;
                }
                return new b11(r01Var, l03Var, ch7Var, nt7Var, cq7Var2, yh1Var, fq7Var, (bj0) bv1Var.e.get(), dv1Var.e, (vp7) dv1Var.b.get());
            case 7:
                bj0 bj0Var = (bj0) bv1Var.e.get();
                vp7 vp7Var2 = (vp7) dv1Var.b.get();
                f18 f18Var = (f18) bv1Var.f.get();
                cq7 cq7Var3 = (cq7) bv1Var.k.get();
                bv1Var.a();
                bj0Var.getClass();
                vp7Var2.getClass();
                f18Var.getClass();
                cq7Var3.getClass();
                r01 r01Var2 = new r01();
                ui0 ui0Var = vi0.f;
                vi0 vi0Var = bj0Var.b;
                ui0Var.getClass();
                ui0.c(vi0Var);
                return r01Var2;
            case 8:
                return new np7((vp7) dv1Var.b.get(), bv1Var.a());
            case 9:
                return new c11((bj0) bv1Var.e.get(), dv1Var.f, (cq7) bv1Var.k.get(), (ch7) bv1Var.q.get());
            case 10:
                cq7 cq7Var4 = (cq7) bv1Var.k.get();
                cj0 cj0Var = (cj0) av1Var.a.c;
                xi9.c(cj0Var);
                tj0 tj0Var2 = (tj0) bv1Var.j.get();
                tj0Var2.getClass();
                cz5 cz5VarA = tj0Var2.a();
                return new bq7(cq7Var4, cj0Var, (cz5VarA.a(ConfigureSurfaceToSecondarySessionFailQuirk.class) || cz5VarA.a(PreviewOrientationIncorrectQuirk.class) || cz5VarA.a(TextureViewIsClosedQuirk.class)) ? new gu3() : k6a.Z, (lm6) dv1Var.i.get());
            case 11:
                return dv1Var.a.c;
            default:
                throw new AssertionError(i);
        }
    }
}
