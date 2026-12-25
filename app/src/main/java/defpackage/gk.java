package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gk extends t54 implements o93 {
    public final /* synthetic */ Object V;
    public final /* synthetic */ tw6 W;
    public final /* synthetic */ sk X;
    public final /* synthetic */ p93 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk(Object obj, tw6 tw6Var, sk skVar, p93 p93Var) {
        super(3);
        this.V = obj;
        this.W = tw6Var;
        this.X = skVar;
        this.Y = p93Var;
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
    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        nl nlVar = (nl) obj;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? ra3Var.f(nlVar) : ra3Var.h(nlVar) ? 4 : 2;
        }
        if (ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
            tw6 tw6Var = this.W;
            boolean zF = ra3Var.f(tw6Var);
            Object obj4 = this.V;
            boolean zH = zF | ra3Var.h(obj4);
            sk skVar = this.X;
            boolean zH2 = zH | ra3Var.h(skVar);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zH2 || objO == lo8Var) {
                objO = new fk(0, tw6Var, obj4, skVar);
                ra3Var.k0(objO);
            }
            f79.b(nlVar, obj4, (z83) objO, ra3Var);
            hy4 hy4Var = skVar.d;
            nlVar.getClass();
            hy4Var.m(obj4, ((ol) nlVar).b);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new lk(nlVar);
                ra3Var.k0(objO2);
            }
            this.Y.s((lk) objO2, obj4, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
