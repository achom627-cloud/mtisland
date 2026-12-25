package defpackage;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s03 implements PointerInputEventHandler {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ oy4 b;
    public final /* synthetic */ oy4 c;
    public final /* synthetic */ oy4 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public s03(oy4 oy4Var, oy4 oy4Var2, fi5 fi5Var, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5) {
        this.b = oy4Var;
        this.c = oy4Var2;
        this.g = fi5Var;
        this.d = oy4Var3;
        this.e = oy4Var4;
        this.f = oy4Var5;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        int i = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (i) {
            case 0:
                l67 l67Var = (l67) pq5Var;
                float fB = l67Var.b() * 10.0f;
                float fB2 = l67Var.b() * 14.0f;
                oy4 oy4Var = (oy4) obj3;
                oy4 oy4Var2 = (oy4) obj2;
                return w0a.b(l67Var, new r03(l67Var, this.b, this.c, (fi5) obj, this.d, oy4Var, oy4Var2, fB, fB2, null), rp1Var);
            default:
                return w0a.b(pq5Var, new v45((dt7) obj3, (Context) obj2, (cl4) obj, this.b, this.c, this.d, null), rp1Var);
        }
    }

    public s03(dt7 dt7Var, Context context, cl4 cl4Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3) {
        this.e = dt7Var;
        this.f = context;
        this.g = cl4Var;
        this.b = oy4Var;
        this.c = oy4Var2;
        this.d = oy4Var3;
    }
}
