package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ct6 {
    public static final /* synthetic */ AtomicReference a = new AtomicReference(null);

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final w06 a(Context context) {
        w06 w06Var;
        w06 w06Var2;
        AtomicReference atomicReference = a;
        Object obj = atomicReference.get();
        w06 w06Var3 = obj instanceof w06 ? (w06) obj : null;
        if (w06Var3 != null) {
            return w06Var3;
        }
        w06 w06VarA = null;
        while (true) {
            Object obj2 = atomicReference.get();
            if (obj2 instanceof w06) {
                w06Var = (w06) obj2;
                w06Var2 = w06VarA;
            } else {
                if (w06VarA == null) {
                    Context applicationContext = context.getApplicationContext();
                    bt6 bt6Var = obj2 instanceof bt6 ? (bt6) obj2 : null;
                    if (bt6Var != null) {
                        w06VarA = bt6Var.a(applicationContext);
                    } else {
                        bt6 bt6Var2 = applicationContext instanceof bt6 ? (bt6) applicationContext : null;
                        w06VarA = bt6Var2 != null ? bt6Var2.a(applicationContext) : et6.a.a(applicationContext);
                    }
                }
                w06Var = w06VarA;
                w06Var2 = w06Var;
            }
            while (!atomicReference.compareAndSet(obj2, w06Var)) {
                if (atomicReference.get() != obj2) {
                    w06VarA = w06Var2;
                }
            }
            return w06Var;
        }
    }
}
