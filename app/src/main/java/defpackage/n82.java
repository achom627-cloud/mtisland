package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n82 extends ll5 {
    public final List V;
    public final xq1 W;
    public Object X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n82(Object obj, List list, Object obj2, xq1 xq1Var) {
        super(obj);
        obj.getClass();
        list.getClass();
        obj2.getClass();
        this.V = list;
        this.W = xq1Var;
        this.X = obj2;
    }

    @Override // defpackage.ll5
    public final Object a(Object obj, sp1 sp1Var) {
        this.Y = 0;
        obj.getClass();
        this.X = obj;
        return c(sp1Var);
    }

    @Override // defpackage.ll5
    public final Object b() {
        return this.X;
    }

    @Override // defpackage.ll5
    public final Object c(rp1 rp1Var) {
        int i = this.Y;
        if (i < 0) {
            return this.X;
        }
        if (i < this.V.size()) {
            return e(rp1Var);
        }
        this.Y = -1;
        return this.X;
    }

    @Override // defpackage.ll5
    public final Object d(rp1 rp1Var, Object obj) {
        obj.getClass();
        this.X = obj;
        return c(rp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(rp1 rp1Var) {
        m82 m82Var;
        Object objH;
        hr1 hr1Var;
        if (rp1Var instanceof m82) {
            m82Var = (m82) rp1Var;
            int i = m82Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                m82Var.Z = i - Integer.MIN_VALUE;
            } else {
                m82Var = new m82(this, rp1Var);
            }
        } else {
            m82Var = new m82(this, rp1Var);
        }
        Object obj = m82Var.X;
        int i2 = m82Var.Z;
        if (i2 != 0 && i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        do {
            int i3 = this.Y;
            if (i3 != -1) {
                List list = this.V;
                if (i3 >= list.size()) {
                    this.Y = -1;
                } else {
                    o93 o93Var = (o93) list.get(i3);
                    this.Y = i3 + 1;
                    Object obj2 = this.X;
                    m82Var.Z = 1;
                    objH = o93Var.h(this, obj2, m82Var);
                    hr1Var = hr1.U;
                }
            }
            return this.X;
        } while (objH != hr1Var);
        return hr1Var;
    }

    @Override // defpackage.gr1
    public final xq1 g() {
        return this.W;
    }
}
