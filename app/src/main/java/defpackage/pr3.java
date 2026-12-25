package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pr3 {
    public static final vr3 a;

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
    static {
        Object size = new Size(640, 480);
        hu4 hu4Var = hu4.V;
        Size size2 = rt6.b;
        f56 f56Var = new f56();
        f56Var.a = size2;
        f56Var.b = 1;
        Object e56Var = new e56(hu4Var, f56Var);
        ag0 ag0Var = new ag0(2);
        fw fwVar = os3.s;
        zx4 zx4Var = ag0Var.V;
        zx4Var.r(fwVar, size);
        zx4Var.r(qp7.G, 1);
        zx4Var.r(os3.n, 0);
        zx4Var.r(os3.v, e56Var);
        ul2 ul2Var = ul2.d;
        if (!ul2Var.equals(ul2Var)) {
            b66.o("ImageAnalysis currently only supports SDR");
        } else {
            zx4Var.r(ks3.m, ul2Var);
            a = new vr3(td5.d(zx4Var));
        }
    }
}
