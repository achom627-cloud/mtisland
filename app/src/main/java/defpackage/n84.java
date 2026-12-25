package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n84 implements vn4 {
    public final j84 U;
    public final n37 V;
    public final k84 W;
    public final lx4 X;

    public n84(j84 j84Var, n37 n37Var) {
        this.U = j84Var;
        this.V = n37Var;
        this.W = (k84) j84Var.b.c();
        kx3.a();
        this.X = new lx4();
    }

    @Override // defpackage.dc2
    public final long A(float f) {
        return this.V.A(f);
    }

    @Override // defpackage.dc2
    public final float A0(int i) {
        return this.V.A0(i);
    }

    @Override // defpackage.dc2
    public final long B(long j) {
        return this.V.B(j);
    }

    @Override // defpackage.dc2
    public final float C(float f) {
        return this.V.C(f);
    }

    @Override // defpackage.dc2
    public final float F0(float f) {
        return this.V.F0(f);
    }

    @Override // defpackage.dc2
    public final int N(long j) {
        return this.V.N(j);
    }

    @Override // defpackage.dc2
    public final float P(long j) {
        return this.V.P(j);
    }

    @Override // defpackage.vn4
    public final un4 U(int i, int i2, Map map, z83 z83Var, z83 z83Var2) {
        return this.V.U(i, i2, map, z83Var, z83Var2);
    }

    @Override // defpackage.dc2
    public final int W(float f) {
        return this.V.W(f);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final List a(int i) {
        lx4 lx4Var = this.X;
        List list = (List) lx4Var.b(i);
        if (list != null) {
            return list;
        }
        k84 k84Var = this.W;
        Object objB = k84Var.b(i);
        List listM = this.V.M(this.U.a(i, objB, k84Var.c(i)), objB);
        lx4Var.i(i, listM);
        return listM;
    }

    @Override // defpackage.dc2
    public final float b() {
        return this.V.b();
    }

    @Override // defpackage.dc2
    public final long g0(long j) {
        return this.V.g0(j);
    }

    @Override // defpackage.fz3
    public final d64 getLayoutDirection() {
        return this.V.getLayoutDirection();
    }

    @Override // defpackage.dc2
    public final float k0(long j) {
        return this.V.k0(j);
    }

    @Override // defpackage.dc2
    public final float o() {
        return this.V.o();
    }

    @Override // defpackage.vn4
    public final un4 p0(int i, int i2, Map map, z83 z83Var) {
        return this.V.p0(i, i2, map, z83Var);
    }

    @Override // defpackage.dc2
    public final long s0(float f) {
        return this.V.s0(f);
    }

    @Override // defpackage.fz3
    public final boolean v() {
        return this.V.v();
    }
}
