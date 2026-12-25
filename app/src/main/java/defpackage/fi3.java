package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fi3 {
    public static final /* synthetic */ int a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object g66Var;
        try {
            g66Var = new ei3(b(Looper.getMainLooper()));
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (g66Var instanceof g66) {
            g66Var = null;
        }
    }

    public static final void a(wl0 wl0Var) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            choreographer2 = Choreographer.getInstance();
            choreographer2.getClass();
            choreographer = choreographer2;
        }
        choreographer2.postFrameCallback(new sl(1, wl0Var));
    }

    public static final Handler b(Looper looper) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        objInvoke.getClass();
        return (Handler) objInvoke;
    }

    public static final Object c(e67 e67Var) {
        Choreographer choreographer2 = choreographer;
        int i = 1;
        if (choreographer2 != null) {
            wl0 wl0Var = new wl0(1, o6a.c(e67Var));
            wl0Var.x();
            choreographer2.postFrameCallback(new sl(i, wl0Var));
            return wl0Var.v();
        }
        wl0 wl0Var2 = new wl0(1, o6a.c(e67Var));
        wl0Var2.x();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            a(wl0Var2);
        } else {
            da2 da2Var = af2.a;
            yj4.a.T(wl0Var2.Y, new rc(7, wl0Var2));
        }
        return wl0Var2.v();
    }
}
