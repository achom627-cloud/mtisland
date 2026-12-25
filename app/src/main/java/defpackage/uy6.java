package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uy6 {
    public static final xk2 m = new xk2(1);
    public static final xk2 n = new xk2(2);
    public static final xk2 o = new xk2(3);
    public static final xk2 p = new xk2(4);
    public static final xk2 q = new xk2(5);
    public static final xk2 r = new xk2(0);
    public final cn4 c;
    public final lz9 d;
    public final float g;
    public vy6 j;
    public float k;
    public boolean l;
    public float a = 0.0f;
    public float b = Float.MAX_VALUE;
    public boolean e = false;
    public long f = 0;
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();

    public uy6(cn4 cn4Var, lz9 lz9Var) {
        this.c = cn4Var;
        this.d = lz9Var;
        if (lz9Var == o || lz9Var == p || lz9Var == q) {
            this.g = 0.1f;
        } else if (lz9Var == r) {
            this.g = 0.00390625f;
        } else if (lz9Var == m || lz9Var == n) {
            this.g = 0.002f;
        } else {
            this.g = 1.0f;
        }
        this.j = null;
        this.k = Float.MAX_VALUE;
        this.l = false;
    }

    public static tl a() {
        ThreadLocal threadLocal = tl.i;
        if (threadLocal.get() == null) {
            threadLocal.set(new tl(new fw3(8)));
        }
        return (tl) threadLocal.get();
    }

    public final void b(float f) {
        this.d.e(this.c, f);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i >= arrayList.size()) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (arrayList.get(size) == null) {
                        arrayList.remove(size);
                    }
                }
                return;
            }
            if (arrayList.get(i) != null) {
                arrayList.get(i).getClass();
                e83.s();
                return;
            }
            i++;
        }
    }
}
