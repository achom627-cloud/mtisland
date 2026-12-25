package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c09 {
    public static /* synthetic */ boolean a(Unsafe unsafe, h09 h09Var, long j, xz8 xz8Var, xz8 xz8Var2) {
        while (!unsafe.compareAndSwapObject(h09Var, j, xz8Var, xz8Var2)) {
            if (unsafe.getObject(h09Var, j) != xz8Var) {
                return false;
            }
        }
        return true;
    }
}
