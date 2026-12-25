package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pl4 implements p34 {
    public final p34 a;
    public final p34 b;
    public final /* synthetic */ int c;
    public final tl6 d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pl4(p34 p34Var, p34 p34Var2, int i) {
        this(p34Var, p34Var2, (byte) 0);
        this.c = i;
        switch (i) {
            case 1:
                this(p34Var, p34Var2, (byte) 0);
                rl6[] rl6VarArr = new rl6[0];
                if (r27.G("kotlin.Pair")) {
                    ev2.o("Blank serial names are prohibited");
                    throw null;
                }
                qb1 qb1Var = new qb1("kotlin.Pair");
                qb1.a(qb1Var, "first", p34Var.c());
                qb1.a(qb1Var, "second", p34Var2.c());
                this.d = new tl6("kotlin.Pair", c37.b, qb1Var.b.size(), bt.I(rl6VarArr), qb1Var);
                return;
            default:
                this.d = b2a.c("kotlin.collections.Map.Entry", c37.d, new rl6[0], new z94(2, p34Var, p34Var2));
                return;
        }
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        Object ol4Var;
        rl6 rl6VarC = c();
        bl1 bl1VarA = v82Var.A(rl6VarC);
        Object obj = tu9.U;
        Object objU = obj;
        Object objU2 = objU;
        while (true) {
            int i = bl1VarA.i(c());
            if (i == -1) {
                if (objU == obj) {
                    throw new xl6("Element 'key' is missing");
                }
                if (objU2 == obj) {
                    throw new xl6("Element 'value' is missing");
                }
                switch (this.c) {
                    case 0:
                        ol4Var = new ol4(objU, objU2);
                        break;
                    default:
                        ol4Var = new ch5(objU, objU2);
                        break;
                }
                bl1VarA.p(rl6VarC);
                return ol4Var;
            }
            if (i == 0) {
                objU = bl1VarA.u(c(), 0, this.a, null);
            } else {
                if (i != 1) {
                    throw new xl6(kq5.n("Invalid index: ", i));
                }
                objU2 = bl1VarA.u(c(), 1, this.b, null);
            }
        }
    }

    @Override // defpackage.p34
    public final rl6 c() {
        switch (this.c) {
            case 0:
                break;
        }
        return this.d;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        Object key;
        Object value;
        e27 e27VarA = e27Var.a(c());
        rl6 rl6VarC = c();
        p34 p34Var = this.a;
        int i = this.c;
        switch (i) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                key = entry.getKey();
                break;
            default:
                ch5 ch5Var = (ch5) obj;
                ch5Var.getClass();
                key = ch5Var.U;
                break;
        }
        e27VarA.r(rl6VarC, 0, p34Var, key);
        rl6 rl6VarC2 = c();
        p34 p34Var2 = this.b;
        switch (i) {
            case 0:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                value = entry2.getValue();
                break;
            default:
                ch5 ch5Var2 = (ch5) obj;
                ch5Var2.getClass();
                value = ch5Var2.V;
                break;
        }
        e27VarA.r(rl6VarC2, 1, p34Var2, value);
        e27VarA.w(c());
    }

    public pl4(p34 p34Var, p34 p34Var2, byte b) {
        this.a = p34Var;
        this.b = p34Var2;
    }
}
