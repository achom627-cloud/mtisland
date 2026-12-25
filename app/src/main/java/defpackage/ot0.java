package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ot0 implements PointerInputEventHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ oy4 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public ot0(dt7 dt7Var, oy4 oy4Var, x83 x83Var) {
        this.a = 2;
        this.c = dt7Var;
        this.b = oy4Var;
        this.d = x83Var;
    }

    public static final void a(pq5 pq5Var, oy4 oy4Var, long j) {
        xy6 xy6Var = vf1.a;
        ((n93) oy4Var.getValue()).k(Float.valueOf(xu9.b(Float.intBitsToFloat((int) (j >> 32)) / ((int) (((l67) pq5Var).s0 >> 32)), 0.0f, 1.0f)), Float.valueOf(1.0f - xu9.b(Float.intBitsToFloat((int) (j & 4294967295L)) / ((int) (4294967295L & ((l67) pq5Var).s0)), 0.0f, 1.0f)));
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        int i = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                return w0a.b(pq5Var, new p20(this.b, (oy4) obj2, (gi5) obj, null, 1), rp1Var);
            case 1:
                return w0a.b(pq5Var, new uf1(this.b, (oy4) obj2, pq5Var, (oy4) obj, (rp1) null), rp1Var);
            default:
                Object objX0 = ((l67) pq5Var).X0(new p20((dt7) obj2, this.b, (x83) obj, null, 2), rp1Var);
                return objX0 == hr1.U ? objX0 : mm7.a;
        }
    }

    public /* synthetic */ ot0(oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, int i) {
        this.a = i;
        this.b = oy4Var;
        this.c = oy4Var2;
        this.d = oy4Var3;
    }
}
