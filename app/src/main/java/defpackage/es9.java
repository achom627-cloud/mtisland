package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class es9 {
    public static final v2 a = new v2("NO_VALUE", 2);

    public static final dq6 a(int i, int i2, f90 f90Var) {
        if (i < 0) {
            ev2.g(kq5.n("replay cannot be negative, but was ", i));
            return null;
        }
        if (i2 < 0) {
            ev2.g(kq5.n("extraBufferCapacity cannot be negative, but was ", i2));
            return null;
        }
        if (i <= 0 && i2 <= 0 && f90Var != f90.U) {
            e83.v(f90Var, "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ");
            return null;
        }
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
        }
        return new dq6(i, i3, f90Var);
    }

    public static /* synthetic */ dq6 b(int i, int i2, f90 f90Var) {
        int i3 = (i2 & 1) != 0 ? 0 : 1;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            f90Var = f90.U;
        }
        return a(i3, i, f90Var);
    }

    public static final void c(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(cv5 cv5Var, x83 x83Var, rp1 rp1Var) {
        av5 av5Var;
        if (rp1Var instanceof av5) {
            av5Var = (av5) rp1Var;
            int i = av5Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                av5Var.Z = i - Integer.MIN_VALUE;
            } else {
                av5Var = new av5(rp1Var);
            }
        } else {
            av5Var = new av5(rp1Var);
        }
        Object obj = av5Var.Y;
        int i2 = av5Var.Z;
        try {
            if (i2 == 0) {
                fy9.e(obj);
                xq1 xq1Var = av5Var.V;
                xq1Var.getClass();
                if (xq1Var.Q(m7a.d0) != cv5Var) {
                    ev2.r("awaitClose() can only be invoked from the producer context");
                    return null;
                }
                av5Var.X = x83Var;
                av5Var.Z = 1;
                wl0 wl0Var = new wl0(1, o6a.c(av5Var));
                wl0Var.x();
                cv5Var.Z.D(new ng(2, wl0Var));
                Object objV = wl0Var.v();
                hr1 hr1Var = hr1.U;
                if (objV == hr1Var) {
                    return hr1Var;
                }
            } else {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x83Var = av5Var.X;
                fy9.e(obj);
            }
            x83Var.c();
            return mm7.a;
        } catch (Throwable th) {
            x83Var.c();
            throw th;
        }
    }

    public static final t13 e(aq6 aq6Var, xq1 xq1Var, int i, f90 f90Var) {
        return ((i == 0 || i == -3) && f90Var == f90.U) ? aq6Var : new w81(i, f90Var, xq1Var, aq6Var);
    }

    public static Set f() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }
}
