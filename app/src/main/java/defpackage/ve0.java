package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ve0 implements AutoCloseable {
    public final lc0 U;
    public final CopyOnWriteArrayList V;

    public ve0(gh5 gh5Var, String str) {
        lc0 lc0VarA = l69.a(e69.h(((he7) gh5Var.W).d, new y37((t04) gh5Var.X)));
        this.U = lc0VarA;
        this.V = new CopyOnWriteArrayList();
        t7a.e(lc0VarA, null, null, new q(gh5Var, str, this, null, 19), 3);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        l69.c(this.U, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object g(long j, sp1 sp1Var) {
        te0 te0Var;
        Object obj;
        if (sp1Var instanceof te0) {
            te0Var = (te0) sp1Var;
            int i = te0Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                te0Var.a0 = i - Integer.MIN_VALUE;
            } else {
                te0Var = new te0(this, sp1Var);
            }
        } else {
            te0Var = new te0(this, sp1Var);
        }
        Object obj2 = te0Var.Y;
        int i2 = te0Var.a0;
        Object[] objArr = 0;
        CopyOnWriteArrayList copyOnWriteArrayList = this.V;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj2);
            ei1 ei1Var = new ei1();
            copyOnWriteArrayList.add(ei1Var);
            ue0 ue0Var = new ue0(ei1Var, rp1Var, objArr == true ? 1 : 0);
            te0Var.X = ei1Var;
            te0Var.a0 = 1;
            Object objH = i70.h(j, ue0Var, te0Var);
            hr1 hr1Var = hr1.U;
            if (objH == hr1Var) {
                return hr1Var;
            }
            obj2 = objH;
            obj = ei1Var;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = te0Var.X;
            fy9.e(obj2);
        }
        boolean z = obj2 != null;
        copyOnWriteArrayList.remove(obj);
        return Boolean.valueOf(z);
    }
}
