package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d89 {
    public static final void a(zf zfVar, c89 c89Var) {
        if (c89Var instanceof de5) {
            zf.b(zfVar, ((de5) c89Var).a);
            return;
        }
        if (c89Var instanceof ee5) {
            zf.c(zfVar, ((ee5) c89Var).a);
        } else if (c89Var instanceof ce5) {
            zf.a(zfVar, ((ce5) c89Var).a);
        } else {
            ev2.m();
        }
    }

    public static void b(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ki1 ki1Var = (ki1) obj;
            mu1 mu1Var = new mu1(ki1Var);
            for (Class cls : ki1Var.a) {
                boolean z = ki1Var.c == 0;
                nu1 nu1Var = new nu1(cls, !z);
                if (!map.containsKey(nu1Var)) {
                    map.put(nu1Var, new HashSet());
                }
                Set set = (Set) map.get(nu1Var);
                if (!set.isEmpty() && z) {
                    throw new IllegalArgumentException("Multiple components provide " + cls + ".");
                }
                set.add(mu1Var);
            }
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            for (mu1 mu1Var2 : (Set) it.next()) {
                for (hc2 hc2Var : mu1Var2.a.b) {
                    if (hc2Var.c == 0) {
                        Set<mu1> set2 = (Set) map.get(new nu1(hc2Var.a, hc2Var.b == 2));
                        if (set2 != null) {
                            for (mu1 mu1Var3 : set2) {
                                mu1Var2.b.add(mu1Var3);
                                mu1Var3.c.add(mu1Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet<mu1> hashSet = new HashSet();
        Iterator it2 = map.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        HashSet hashSet2 = new HashSet();
        for (mu1 mu1Var4 : hashSet) {
            if (mu1Var4.c.isEmpty()) {
                hashSet2.add(mu1Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            mu1 mu1Var5 = (mu1) hashSet2.iterator().next();
            hashSet2.remove(mu1Var5);
            i++;
            for (mu1 mu1Var6 : mu1Var5.b) {
                mu1Var6.c.remove(mu1Var5);
                if (mu1Var6.c.isEmpty()) {
                    hashSet2.add(mu1Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (mu1 mu1Var7 : hashSet) {
            if (!mu1Var7.c.isEmpty() && !mu1Var7.b.isEmpty()) {
                arrayList2.add(mu1Var7.a);
            }
        }
        throw new ic2("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }

    public static void c(lj2 lj2Var, c89 c89Var, long j, int i) {
        int i2 = (i & 32) != 0 ? 3 : 0;
        if (c89Var instanceof de5) {
            x16 x16Var = ((de5) c89Var).a;
            float f = x16Var.a;
            lj2Var.f0(j, (((long) Float.floatToRawIntBits(x16Var.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32), (((long) Float.floatToRawIntBits(x16Var.c - x16Var.a)) << 32) | (((long) Float.floatToRawIntBits(x16Var.d - x16Var.b)) & 4294967295L), 1.0f, null, i2);
            return;
        }
        boolean z = c89Var instanceof ee5;
        vz2 vz2Var = vz2.a;
        if (!z) {
            if (c89Var instanceof ce5) {
                lj2Var.n(((ce5) c89Var).a, j, 1.0f, vz2Var, i2);
                return;
            } else {
                ev2.m();
                return;
            }
        }
        ee5 ee5Var = (ee5) c89Var;
        zf zfVar = ee5Var.b;
        if (zfVar != null) {
            lj2Var.n(zfVar, j, 1.0f, vz2Var, i2);
            return;
        }
        p86 p86Var = ee5Var.a;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (p86Var.h >> 32));
        float f2 = p86Var.a;
        lj2Var.q(j, (((long) Float.floatToRawIntBits(p86Var.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32), (((long) Float.floatToRawIntBits(p86Var.b())) << 32) | (((long) Float.floatToRawIntBits(p86Var.a())) & 4294967295L), (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat))) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), vz2Var, 1.0f, i2);
    }

    public static Object d(Future future) {
        bj9.f("Future was expected to be done, " + future, future.isDone());
        return e(future);
    }

    public static Object e(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static st3 f(Object obj) {
        return obj == null ? st3.W : new st3(0, obj);
    }

    public static le4 g(le4 le4Var) {
        le4Var.getClass();
        if (le4Var.isDone()) {
            return le4Var;
        }
        ie0 ie0Var = new ie0();
        ie0Var.c = new j56();
        le0 le0Var = new le0(ie0Var);
        ie0Var.b = le0Var;
        ie0Var.a = uq1.class;
        try {
            h(false, le4Var, ie0Var, faa.c());
            ie0Var.a = "nonCancellationPropagating[" + le4Var + "]";
        } catch (Exception e) {
            le0Var.c(e);
        }
        return le0Var;
    }

    public static void h(boolean z, le4 le4Var, ie0 ie0Var, ke2 ke2Var) {
        le4Var.getClass();
        ie0Var.getClass();
        ke2Var.getClass();
        le4Var.a(new ca3(0, le4Var, new i36(24, ie0Var)), ke2Var);
        if (z) {
            rc rcVar = new rc(6, le4Var);
            ke2 ke2VarC = faa.c();
            j56 j56Var = ie0Var.c;
            if (j56Var != null) {
                j56Var.a(rcVar, ke2VarC);
            }
        }
    }

    public static c61 i(le4 le4Var, qt qtVar, Executor executor) {
        c61 c61Var = new c61(qtVar, le4Var);
        le4Var.a(c61Var, executor);
        return c61Var;
    }

    public static String j(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(k(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(k(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String k(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            StringBuilder sb = new StringBuilder(name.length() + 1 + String.valueOf(hexString).length());
            sb.append(name);
            sb.append('@');
            sb.append(hexString);
            String string = sb.toString();
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(string), (Throwable) e);
            String name2 = e.getClass().getName();
            StringBuilder sb2 = new StringBuilder(string.length() + 8 + name2.length() + 1);
            sb2.append('<');
            sb2.append(string);
            sb2.append(" threw ");
            sb2.append(name2);
            sb2.append('>');
            return sb2.toString();
        }
    }
}
