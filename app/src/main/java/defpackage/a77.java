package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a77 implements PointerInputEventHandler {
    public final /* synthetic */ oy4 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ j26 c;
    public final /* synthetic */ float d;
    public final /* synthetic */ j26 e;
    public final /* synthetic */ dt7 f;
    public final /* synthetic */ oy4 g;
    public final /* synthetic */ oy4 h;
    public final /* synthetic */ oy4 i;
    public final /* synthetic */ float j;

    public a77(oy4 oy4Var, boolean z, j26 j26Var, float f, j26 j26Var2, dt7 dt7Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, float f2) {
        this.a = oy4Var;
        this.b = z;
        this.c = j26Var;
        this.d = f;
        this.e = j26Var2;
        this.f = dt7Var;
        this.g = oy4Var2;
        this.h = oy4Var3;
        this.i = oy4Var4;
        this.j = f2;
    }

    public static final Integer a(j26 j26Var, float f) {
        Iterator it = ((List) j26Var.U).iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            x16 x16Var = ((pk1) it.next()).j;
            if (x16Var != null && f >= x16Var.a && f < x16Var.c) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (i >= 0) {
            return numValueOf;
        }
        return null;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        return w0a.b(pq5Var, new z67(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, null), rp1Var);
    }
}
