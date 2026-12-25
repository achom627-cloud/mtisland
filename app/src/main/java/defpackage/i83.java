package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i83 extends x1 implements ge5 {
    public final /* synthetic */ l83 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i83(l83 l83Var) {
        super(4);
        this.c = l83Var;
    }

    @Override // defpackage.ge5
    public final void a(Object obj) {
        Object obj2;
        k83 k83Var;
        k83 k83Var2 = k83.X;
        ((ei1) this.b).e0(new me5(obj));
        l83 l83Var = this.c;
        ou ouVar = l83Var.f;
        do {
            obj2 = ouVar.a;
            k83 k83Var3 = (k83) obj2;
            int iOrdinal = k83Var3.ordinal();
            if (iOrdinal == 0) {
                k83Var = k83.V;
            } else {
                if (iOrdinal != 2) {
                    throw new IllegalStateException("Unexpected frame state for " + l83Var + "! State is " + k83Var3 + ' ');
                }
                k83Var = k83Var2;
            }
        } while (!ouVar.a(obj2, k83Var));
        Iterator it = l83Var.h.iterator();
        it.getClass();
        if (it.hasNext()) {
            throw uq1.h(it);
        }
        if (k83Var == k83Var2) {
            Iterator it2 = l83Var.h.iterator();
            it2.getClass();
            if (it2.hasNext()) {
                throw uq1.h(it2);
            }
        }
    }
}
