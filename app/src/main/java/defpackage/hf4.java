package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hf4 {
    public static final dx5 a;

    static {
        Object g66Var;
        try {
            ClassLoader classLoader = ab6.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof dx5) {
                        g66Var = (dx5) objInvoke;
                        break;
                    }
                } else if (!(annotations[i] instanceof jc2)) {
                    i++;
                }
                g66Var = null;
                break;
            }
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        dx5 i07Var = (dx5) (g66Var instanceof g66 ? null : g66Var);
        if (i07Var == null) {
            i07Var = new i07(new e04(17));
        }
        a = i07Var;
    }
}
