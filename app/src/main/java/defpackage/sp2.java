package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sp2 implements PointerInputEventHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ oy4 b;
    public final /* synthetic */ oy4 c;
    public final /* synthetic */ oy4 d;
    public final /* synthetic */ oy4 e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sp2(Object obj, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, int i) {
        this.a = i;
        this.f = obj;
        this.b = oy4Var;
        this.c = oy4Var2;
        this.d = oy4Var3;
        this.e = oy4Var4;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        int i = this.a;
        Object obj = this.f;
        switch (i) {
            case 0:
                l67 l67Var = (l67) pq5Var;
                float fB = l67Var.b() * 56.0f;
                float fB2 = l67Var.b() * 700.0f;
                float fB3 = l67Var.b() * 4.0f;
                float fB4 = l67Var.b() * 12.0f;
                float fB5 = l67Var.b() * 36.0f;
                return w0a.b(l67Var, new rp2((yp2) obj, fB2, fB, l67Var.b() * 2.0f, x99.h(l67Var).u0.d(), fB * 0.75f, fB4, fB3, fB5, this.b, this.c, this.d, this.e, null), rp1Var);
            default:
                final dt7 dt7Var = (dt7) obj;
                final oy4 oy4Var = this.b;
                final oy4 oy4Var2 = this.c;
                final int i2 = 0;
                z83 z83Var = new z83() { // from class: id3
                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        int i3 = i2;
                        mm7 mm7Var = mm7.a;
                        oy4 oy4Var3 = oy4Var2;
                        oy4 oy4Var4 = oy4Var;
                        dt7 dt7Var2 = dt7Var;
                        switch (i3) {
                            case 0:
                                x1a.f(dt7Var2, oy4Var4, oy4Var3, j21.W);
                                break;
                            default:
                                x1a.f(dt7Var2, oy4Var4, oy4Var3, j21.U);
                                break;
                        }
                        return mm7Var;
                    }
                };
                oy4 oy4Var3 = this.d;
                jd3 jd3Var = new jd3(dt7Var, oy4Var3, 0);
                xa2 xa2Var = new xa2(this.e, oy4Var3, dt7Var, oy4Var, oy4Var2, null);
                final dt7 dt7Var2 = (dt7) obj;
                final int i3 = 1;
                final oy4 oy4Var4 = this.c;
                z83 z83Var2 = new z83() { // from class: id3
                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        int i4 = i3;
                        mm7 mm7Var = mm7.a;
                        oy4 oy4Var5 = oy4Var4;
                        oy4 oy4Var6 = oy4Var;
                        dt7 dt7Var3 = dt7Var2;
                        switch (i4) {
                            case 0:
                                x1a.f(dt7Var3, oy4Var6, oy4Var5, j21.W);
                                break;
                            default:
                                x1a.f(dt7Var3, oy4Var6, oy4Var5, j21.U);
                                break;
                        }
                        return mm7Var;
                    }
                };
                xi2 xi2Var = i87.a;
                Object objD = l69.d(new vj(pq5Var, z83Var, jd3Var, xa2Var, z83Var2, (rp1) null, 8), rp1Var);
                return objD == hr1.U ? objD : mm7.a;
        }
    }
}
