package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m73 {
    public static final rs6 b = new rs6(0);
    public final /* synthetic */ r73 a;

    public m73(r73 r73Var) {
        this.a = r73Var;
    }

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        rs6 rs6Var = b;
        rs6 rs6Var2 = (rs6) rs6Var.get(classLoader);
        if (rs6Var2 == null) {
            rs6Var2 = new rs6(0);
            rs6Var.put(classLoader, rs6Var2);
        }
        Class cls = (Class) rs6Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        rs6Var2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new ii1(kq5.o("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new ii1(kq5.o("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final e73 a(String str) {
        try {
            return (e73) c(this.a.t.W.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new ii1(kq5.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new ii1(kq5.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new ii1(kq5.o("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new ii1(kq5.o("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
