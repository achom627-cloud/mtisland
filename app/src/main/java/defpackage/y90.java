package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y90 extends f66 implements n93 {
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ f26 Y;
    public final /* synthetic */ lq5 Z;
    public final /* synthetic */ float a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y90(f26 f26Var, lq5 lq5Var, float f, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = f26Var;
        this.Z = lq5Var;
        this.a0 = f;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((y90) v((rp1) obj2, (k67) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        y90 y90Var = new y90(this.Y, this.Z, this.a0, rp1Var);
        y90Var.X = obj;
        return y90Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:30:0x004a A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:12:0x0028). Please report as a decompilation issue!!! */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        hr1 hr1Var;
        boolean zHasNext;
        lq5 lq5Var;
        Object next;
        k67 k67Var = (k67) this.X;
        int i = this.W;
        if (i == 0) {
            fy9.e(obj);
            this.X = k67Var;
            this.W = 1;
            obj = k67Var.c(eq5.U, this);
            hr1Var = hr1.U;
            if (obj == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        Iterator it = ((dq5) obj).a.iterator();
        do {
            zHasNext = it.hasNext();
            lq5Var = this.Z;
            if (zHasNext) {
                next = null;
                break;
            }
            next = it.next();
        } while (!hg9.c(((lq5) next).a, lq5Var.a));
        lq5 lq5Var2 = (lq5) next;
        mm7 mm7Var = mm7.a;
        if (lq5Var2 != null || !lq5Var2.d) {
            this.Y.U = true;
            return mm7Var;
        }
        if (p95.d(p95.g(lq5Var2.c, lq5Var.c)) > this.a0) {
            return mm7Var;
        }
        this.X = k67Var;
        this.W = 1;
        obj = k67Var.c(eq5.U, this);
        hr1Var = hr1.U;
        if (obj == hr1Var) {
            return hr1Var;
        }
        Iterator it2 = ((dq5) obj).a.iterator();
        do {
            zHasNext = it2.hasNext();
            lq5Var = this.Z;
            if (zHasNext) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!hg9.c(((lq5) next).a, lq5Var.a));
        lq5 lq5Var3 = (lq5) next;
        mm7 mm7Var2 = mm7.a;
        if (lq5Var3 != null) {
        }
        this.Y.U = true;
        return mm7Var2;
    }
}
