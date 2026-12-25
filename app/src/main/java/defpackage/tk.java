package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tk extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tk(int i, Object obj) {
        super(1);
        this.V = i;
        this.W = obj;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.V;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.W;
        switch (i) {
            case 0:
                sl5 sl5Var = (sl5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    sl5Var.i((tl5) arrayList.get(i2), 0, 0, 0.0f);
                }
                return mm7Var;
            case 1:
                gm gmVar = (gm) obj;
                float f = gmVar.b;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                if (f > 1.0f) {
                    f = 1.0f;
                }
                float f2 = gmVar.c;
                if (f2 < -0.5f) {
                    f2 = -0.5f;
                }
                if (f2 > 0.5f) {
                    f2 = 0.5f;
                }
                float f3 = gmVar.d;
                float f4 = f3 >= -0.5f ? f3 : -0.5f;
                float f5 = f4 <= 0.5f ? f4 : 0.5f;
                float f6 = gmVar.a;
                float f7 = f6 >= 0.0f ? f6 : 0.0f;
                return new ef1(ef1.a(hw4.a(f, f2, f5, f7 <= 1.0f ? f7 : 1.0f, kg1.x), (ig1) obj2));
            case 2:
                lj2 lj2Var = (lj2) obj;
                tg3 tg3Var = (tg3) obj2;
                zf zfVar = tg3Var.l;
                if (tg3Var.n && tg3Var.A && zfVar != null) {
                    ic1 ic1VarJ = lj2Var.J();
                    long jY = ic1VarJ.y();
                    ic1VarJ.q().m();
                    try {
                        ((i36) ic1VarJ.V).E(zfVar, 1);
                        tg3Var.c(lj2Var);
                    } finally {
                        uq1.r(ic1VarJ, jY);
                    }
                } else {
                    tg3Var.c(lj2Var);
                }
                return mm7Var;
            case 3:
                ((le4) obj2).cancel(false);
                return mm7Var;
            case 4:
                c64 c64Var = (c64) obj;
                c64Var.getClass();
                ((oy4) obj2).setValue(new p95(c64Var.T(0L)));
                return mm7Var;
            default:
                a46 a46Var = (a46) obj;
                a46Var.getClass();
                return Boolean.valueOf(a46Var.a.a != ((a46) obj2).a.a);
        }
    }
}
