package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g37 extends qu4 {
    public final gh2 b;

    public g37(gh2 gh2Var) {
        this.b = gh2Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new h37(st9.a, this.b);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g37)) {
            return false;
        }
        g37 g37Var = (g37) obj;
        fg fgVar = st9.a;
        return fgVar.equals(fgVar) && oz3.d(this.b, g37Var.b);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        h37 h37Var = (h37) ku4Var;
        fg fgVar = h37Var.j0;
        fg fgVar2 = st9.a;
        if (!oz3.d(fgVar, fgVar2)) {
            h37Var.j0 = fgVar2;
            if (h37Var.k0) {
                h37Var.Z0();
            }
        }
        h37Var.i0 = this.b;
    }

    public final int hashCode() {
        int iG = kq5.g(1022 * 31, 31, false);
        gh2 gh2Var = this.b;
        return iG + (gh2Var != null ? gh2Var.hashCode() : 0);
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + st9.a + ", overrideDescendants=false, touchBoundsExpansion=" + this.b + ")";
    }
}
