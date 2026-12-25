package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cx8 extends n29 {
    private static final cx8 zzb;
    private c39 zzd = t69.Y;

    static {
        cx8 cx8Var = new cx8();
        zzb = cx8Var;
        n29.f(cx8.class, cx8Var);
    }

    public static zw8 o() {
        return (zw8) zzb.k();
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
    public static void p(cx8 cx8Var, ArrayList arrayList) {
        c39 c39Var = cx8Var.zzd;
        if (!((jy8) c39Var).U) {
            int size = c39Var.size();
            cx8Var.zzd = c39Var.a(size + size);
        }
        List list = cx8Var.zzd;
        int size2 = arrayList.size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size2);
        } else if (list instanceof t69) {
            t69 t69Var = (t69) list;
            int i = t69Var.W + size2;
            int length = t69Var.V.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = kq5.e(length, 3, 2, 1, 10);
                    }
                    t69Var.V = Arrays.copyOf(t69Var.V, length);
                } else {
                    t69Var.V = new Object[Math.max(i, 10)];
                }
            }
        }
        int size3 = list.size();
        int size4 = arrayList.size();
        for (int i2 = 0; i2 < size4; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String strM = j33.m(list.size() - size3, "Element at index ", " is null.");
                int size5 = list.size();
                while (true) {
                    size5--;
                    if (size5 < size3) {
                        b66.d(strM);
                        return;
                    }
                    list.remove(size5);
                }
            } else {
                list.add(obj);
            }
        }
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", ww8.class});
        }
        if (i2 == 3) {
            return new cx8();
        }
        if (i2 == 4) {
            return new zw8(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
