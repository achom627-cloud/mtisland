package defpackage;

import android.content.Context;
import android.os.UserHandle;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sg8 {
    public static volatile Method a;

    private sg8() {
    }

    public static Context a(Context context, UserHandle userHandle) {
        if (a == null) {
            synchronized (sg8.class) {
                try {
                    if (a == null) {
                        a = Context.class.getMethod("createContextAsUser", UserHandle.class, Integer.TYPE);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (Context) a.invoke(context, userHandle, 0);
    }
}
