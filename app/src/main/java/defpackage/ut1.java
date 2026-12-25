package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ut1 implements PointerInputEventHandler {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ oy4 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ float g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ oy4 i;
    public final /* synthetic */ oy4 j;
    public final /* synthetic */ oy4 k;

    public ut1(boolean z, float f, float f2, oy4 oy4Var, boolean z2, boolean z3, float f3, boolean z4, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4) {
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = oy4Var;
        this.e = z2;
        this.f = z3;
        this.g = f3;
        this.h = z4;
        this.i = oy4Var2;
        this.j = oy4Var3;
        this.k = oy4Var4;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    public static final Object a(k67 k67Var, long j, u00 u00Var) {
        st1 st1Var;
        hr1 hr1Var;
        Object next;
        if (u00Var instanceof st1) {
            st1Var = (st1) u00Var;
            int i = st1Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                st1Var.a0 = i - Integer.MIN_VALUE;
            } else {
                st1Var = new st1(u00Var);
            }
        } else {
            st1Var = new st1(u00Var);
        }
        Object objC = st1Var.Z;
        int i2 = st1Var.a0;
        if (i2 == 0) {
            fy9.e(objC);
            st1Var.X = k67Var;
            st1Var.Y = j;
            st1Var.a0 = 1;
            objC = k67Var.c(eq5.V, st1Var);
            hr1Var = hr1.U;
            if (objC == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j2 = st1Var.Y;
            k67 k67Var2 = st1Var.X;
            fy9.e(objC);
            k67Var = k67Var2;
            j = j2;
        }
        Iterator it = ((dq5) objC).a.iterator();
        do {
            if (it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!hg9.c(((lq5) next).a, j));
        lq5 lq5Var = (lq5) next;
        if (lq5Var != null || !lq5Var.d) {
            return mm7.a;
        }
        st1Var.X = k67Var;
        st1Var.Y = j;
        st1Var.a0 = 1;
        objC = k67Var.c(eq5.V, st1Var);
        hr1Var = hr1.U;
        if (objC == hr1Var) {
            return hr1Var;
        }
        Iterator it2 = ((dq5) objC).a.iterator();
        do {
            if (it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!hg9.c(((lq5) next).a, j));
        lq5 lq5Var2 = (lq5) next;
        if (lq5Var2 != null) {
        }
        return mm7.a;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        l67 l67Var = (l67) pq5Var;
        l67Var.getClass();
        long jC = (long) (x99.h(l67Var).u0.c() * 0.8f);
        l67 l67Var2 = (l67) pq5Var;
        return w0a.b(pq5Var, new rt1(jC, this.a, (long) (x99.h(l67Var2).u0.b() * 0.6f), this.b, this.c, this.d, this.e, x99.h(l67Var2).u0.d(), this.f, this.g, this.h, this.i, this.j, this.k, null), rp1Var);
    }
}
