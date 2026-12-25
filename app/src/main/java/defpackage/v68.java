package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v68 {
    public static final v68 c = new v68(0);
    public final c88 a = new c88();
    public boolean b;

    public v68(int i) {
        a();
        a();
    }

    public static void d(vp vpVar, s88 s88Var, int i, Object obj) throws ae1 {
        if (s88Var == s88.Z) {
            vpVar.t(i, 3);
            ((f78) ((h68) obj)).g(vpVar);
            vpVar.t(i, 4);
            return;
        }
        vpVar.t(i, s88Var.V);
        t88 t88Var = t88.U;
        switch (s88Var.ordinal()) {
            case 0:
                vpVar.O(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                vpVar.J(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                vpVar.M(((Long) obj).longValue());
                break;
            case 3:
                vpVar.M(((Long) obj).longValue());
                break;
            case 4:
                vpVar.H(((Integer) obj).intValue());
                break;
            case 5:
                vpVar.O(((Long) obj).longValue());
                break;
            case 6:
                vpVar.J(((Integer) obj).intValue());
                break;
            case 7:
                vpVar.G(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof l68)) {
                    vpVar.S((String) obj);
                } else {
                    l68 l68Var = (l68) obj;
                    vpVar.I(l68Var.b());
                    l68Var.h(vpVar);
                }
                break;
            case 9:
                ((f78) ((h68) obj)).g(vpVar);
                break;
            case 10:
                h68 h68Var = (h68) obj;
                vpVar.I(((f78) h68Var).b(null));
                ((f78) h68Var).g(vpVar);
                break;
            case 11:
                if (!(obj instanceof l68)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    vpVar.I(length);
                    vpVar.Q(length, bArr);
                } else {
                    l68 l68Var2 = (l68) obj;
                    vpVar.I(l68Var2.b());
                    l68Var2.h(vpVar);
                }
                break;
            case 12:
                vpVar.I(((Integer) obj).intValue());
                break;
            case 13:
                vpVar.H(((Integer) obj).intValue());
                break;
            case 14:
                vpVar.J(((Integer) obj).intValue());
                break;
            case 15:
                vpVar.O(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                vpVar.I((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                vpVar.M((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public static int e(s88 s88Var, int i, Object obj) {
        int iNumberOfLeadingZeros;
        int iA;
        int iA2;
        int iA3;
        int iA4 = hi0.a(i << 3, 9, 352) >>> 6;
        if (s88Var == s88.Z) {
            iA4 += iA4;
        }
        t88 t88Var = t88.U;
        Object obj2 = null;
        int iB = 4;
        switch (s88Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iB = 8;
                return iA4 + iB;
            case 1:
                ((Float) obj).getClass();
                return iA4 + iB;
            case 2:
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                iA3 = 640 - (iNumberOfLeadingZeros * 9);
                iB = iA3 >>> 6;
                return iA4 + iB;
            case 3:
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                iA3 = 640 - (iNumberOfLeadingZeros * 9);
                iB = iA3 >>> 6;
                return iA4 + iB;
            case 4:
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros(((Integer) obj).intValue());
                iA3 = 640 - (iNumberOfLeadingZeros * 9);
                iB = iA3 >>> 6;
                return iA4 + iB;
            case 5:
                ((Long) obj).getClass();
                iB = 8;
                return iA4 + iB;
            case 6:
                ((Integer) obj).getClass();
                return iA4 + iB;
            case 7:
                ((Boolean) obj).getClass();
                iB = 1;
                return iA4 + iB;
            case 8:
                if (obj instanceof l68) {
                    iA = ((l68) obj).b();
                    iA2 = hi0.a(iA, 9, 352);
                } else {
                    iA = r88.a((String) obj);
                    iA2 = hi0.a(iA, 9, 352);
                }
                iB = (iA2 >>> 6) + iA;
                return iA4 + iB;
            case 9:
                iB = ((f78) ((h68) obj)).b(null);
                return iA4 + iB;
            case 10:
                if (obj instanceof j78) {
                    obj2.getClass();
                    throw null;
                }
                iA = ((f78) ((h68) obj)).b(null);
                iA2 = hi0.a(iA, 9, 352);
                iB = (iA2 >>> 6) + iA;
                return iA4 + iB;
            case 11:
                if (obj instanceof l68) {
                    iA = ((l68) obj).b();
                    iA2 = hi0.a(iA, 9, 352);
                } else {
                    iA = ((byte[]) obj).length;
                    iA2 = hi0.a(iA, 9, 352);
                }
                iB = (iA2 >>> 6) + iA;
                return iA4 + iB;
            case 12:
                iB = (352 - (Integer.numberOfLeadingZeros(((Integer) obj).intValue()) * 9)) >>> 6;
                return iA4 + iB;
            case 13:
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros(((Integer) obj).intValue());
                iA3 = 640 - (iNumberOfLeadingZeros * 9);
                iB = iA3 >>> 6;
                return iA4 + iB;
            case 14:
                ((Integer) obj).getClass();
                return iA4 + iB;
            case 15:
                ((Long) obj).getClass();
                iB = 8;
                return iA4 + iB;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iA3 = hi0.a((iIntValue >> 31) ^ (iIntValue + iIntValue), 9, 352);
                iB = iA3 >>> 6;
                return iA4 + iB;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iNumberOfLeadingZeros = Long.numberOfLeadingZeros((jLongValue >> 63) ^ (jLongValue + jLongValue));
                iA3 = 640 - (iNumberOfLeadingZeros * 9);
                iB = iA3 >>> 6;
                return iA4 + iB;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        c88 c88Var = this.a;
        c88Var.c();
        if (c88Var.V > 0) {
            c88Var.a();
            throw null;
        }
        if (!c88Var.W) {
            c88Var.c();
            Object[] objArr = c88Var.U;
            if (objArr != null && c88Var.V > 0) {
                throw uq1.g(objArr[0]);
            }
            c88Var.W = true;
        }
        this.b = true;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final v68 clone() {
        v68 v68Var = new v68();
        c88 c88Var = this.a;
        c88Var.c();
        if (c88Var.V <= 0) {
            return v68Var;
        }
        c88Var.a();
        throw null;
    }

    public final Iterator c() {
        c88 c88Var = this.a;
        return c88Var.isEmpty() ? Collections.emptyIterator() : ((ts) c88Var.entrySet()).iterator();
    }

    public final boolean equals(Object obj) {
        Object value;
        if (this == obj) {
            return true;
        }
        if (obj instanceof v68) {
            c88 c88Var = ((v68) obj).a;
            c88 c88Var2 = this.a;
            c88Var2.c();
            int i = c88Var2.V;
            c88Var.c();
            if (i == c88Var.V && c88Var2.keySet().equals(c88Var.keySet())) {
                Iterator it = ((ts) c88Var2.entrySet()).iterator();
                do {
                    b88 b88Var = (b88) it;
                    if (!b88Var.hasNext()) {
                        return true;
                    }
                    Map.Entry entry = (Map.Entry) b88Var.next();
                    Object key = entry.getKey();
                    value = entry.getValue();
                    c88Var.get(key);
                } while (value == null);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public v68() {
    }
}
