package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class qt8 {
    public static /* synthetic */ boolean a(Unsafe unsafe, kt8 kt8Var, long j, Object obj, Object obj2) {
        while (!nt8.a(unsafe, kt8Var, j, obj, obj2)) {
            if (unsafe.getObject(kt8Var, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
