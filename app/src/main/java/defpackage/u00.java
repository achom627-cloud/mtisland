package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u00 implements rp1, ir1, Serializable {
    public final rp1 U;

    public u00(rp1 rp1Var) {
        this.U = rp1Var;
    }

    @Override // defpackage.ir1
    public ir1 f() {
        rp1 rp1Var = this.U;
        if (rp1Var instanceof ir1) {
            return (ir1) rp1Var;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // defpackage.rp1
    public final void j(Object obj) {
        ?? r2 = this;
        while (true) {
            u00 u00Var = (u00) r2;
            rp1 rp1Var = u00Var.U;
            rp1Var.getClass();
            try {
                obj = u00Var.x(obj);
                if (obj == hr1.U) {
                    return;
                }
            } catch (Throwable th) {
                obj = new g66(th);
            }
            u00Var.y();
            if (!(rp1Var instanceof u00)) {
                rp1Var.j(obj);
                return;
            }
            r2 = rp1Var;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objW = w();
        if (objW == null) {
            objW = getClass().getName();
        }
        sb.append(objW);
        return sb.toString();
    }

    public rp1 u(rp1 rp1Var) {
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public rp1 v(rp1 rp1Var, Object obj) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement w() {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        l82 l82Var = (l82) getClass().getAnnotation(l82.class);
        String str = null;
        if (l82Var == null || l82Var.v() < 1) {
            return null;
        }
        int i = 0;
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i2 = iIntValue >= 0 ? l82Var.l()[iIntValue] : -1;
        uu4 uu4Var = zb9.b;
        uu4 uu4Var2 = zb9.a;
        if (uu4Var == null) {
            try {
                uu4 uu4Var3 = new uu4(i, Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                zb9.b = uu4Var3;
                uu4Var = uu4Var3;
            } catch (Exception unused2) {
                zb9.b = uu4Var2;
                uu4Var = uu4Var2;
            }
        }
        if (uu4Var != uu4Var2 && (method = (Method) uu4Var.V) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = (Method) uu4Var.W) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) uu4Var.X;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = l82Var.c();
        } else {
            strC = str + '/' + l82Var.c();
        }
        return new StackTraceElement(strC, l82Var.m(), l82Var.f(), i2);
    }

    public abstract Object x(Object obj);

    public void y() {
    }
}
