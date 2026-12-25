package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wq5 implements p34 {
    public final pb1 a;
    public final m74 b;

    public wq5(pb1 pb1Var) {
        pb1Var.getClass();
        this.a = pb1Var;
        this.b = u8a.d(ya4.U, new fa5(5, this));
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        bl1 bl1VarA = v82Var.A(c());
        String strM = null;
        while (true) {
            int i = bl1VarA.i(c());
            if (i == -1) {
                throw new IllegalArgumentException(hi0.k("Polymorphic value has not been read for class ", strM).toString());
            }
            if (i != 0) {
                if (i == 1) {
                    if (strM == null) {
                        throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                    }
                    sg9.d(this, bl1VarA, strM);
                    throw null;
                }
                StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                if (strM == null) {
                    strM = "unknown class";
                }
                sb.append(strM);
                sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                sb.append(i);
                throw new xl6(sb.toString());
            }
            strM = bl1VarA.m(c(), i);
        }
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return (rl6) this.b.getValue();
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        obj.getClass();
        sg9.e(this, e27Var, obj);
        throw null;
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.a + ')';
    }
}
