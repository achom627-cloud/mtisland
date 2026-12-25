package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ez2 {
    public static final /* synthetic */ int c = 0;
    public final ov6 a = ov6.f();
    public boolean b;

    static {
        new ez2(0);
    }

    public ez2(int i) {
        a();
        a();
    }

    public static void b(re1 re1Var, yz7 yz7Var, int i, Object obj) {
        if (yz7Var == yz7.X) {
            re1Var.B(i, 3);
            ((o0) obj).b(re1Var);
            re1Var.B(i, 4);
        }
        re1Var.B(i, yz7Var.V);
        switch (yz7Var.ordinal()) {
            case 0:
                re1Var.u(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                re1Var.s(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                re1Var.F(((Long) obj).longValue());
                break;
            case 3:
                re1Var.F(((Long) obj).longValue());
                break;
            case 4:
                re1Var.w(((Integer) obj).intValue());
                break;
            case 5:
                re1Var.u(((Long) obj).longValue());
                break;
            case 6:
                re1Var.s(((Integer) obj).intValue());
                break;
            case 7:
                re1Var.m(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof gc0)) {
                    re1Var.A((String) obj);
                } else {
                    re1Var.q((gc0) obj);
                }
                break;
            case 9:
                ((o0) obj).b(re1Var);
                break;
            case 10:
                o0 o0Var = (o0) obj;
                re1Var.D(((ib3) o0Var).a(null));
                o0Var.b(re1Var);
                break;
            case 11:
                if (!(obj instanceof gc0)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    re1Var.D(length);
                    re1Var.n(bArr, 0, length);
                } else {
                    re1Var.q((gc0) obj);
                }
                break;
            case 12:
                re1Var.D(((Integer) obj).intValue());
                break;
            case 13:
                re1Var.w(((Integer) obj).intValue());
                break;
            case 14:
                re1Var.s(((Integer) obj).intValue());
                break;
            case 15:
                re1Var.u(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                re1Var.D((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                re1Var.F((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        ov6 ov6Var = this.a;
        int size = ov6Var.U.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryC = ov6Var.c(i);
            if (entryC.getValue() instanceof ib3) {
                ib3 ib3Var = (ib3) entryC.getValue();
                ib3Var.getClass();
                xw5 xw5Var = xw5.c;
                xw5Var.getClass();
                xw5Var.a(ib3Var.getClass()).b(ib3Var);
                ib3Var.h();
            }
        }
        if (!ov6Var.W) {
            if (ov6Var.U.size() > 0) {
                ov6Var.c(0).getKey().getClass();
                e83.s();
                return;
            } else {
                Iterator it = ov6Var.d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    e83.s();
                    return;
                }
            }
        }
        if (!ov6Var.W) {
            ov6Var.V = ov6Var.V.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(ov6Var.V);
            ov6Var.Y = ov6Var.Y.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(ov6Var.Y);
            ov6Var.W = true;
        }
        this.b = true;
    }

    public final Object clone() {
        ez2 ez2Var = new ez2();
        ov6 ov6Var = this.a;
        if (ov6Var.U.size() > 0) {
            Map.Entry entryC = ov6Var.c(0);
            if (entryC.getKey() != null) {
                e83.s();
                return null;
            }
            entryC.getValue();
            throw null;
        }
        Iterator it = ov6Var.d().iterator();
        if (!it.hasNext()) {
            return ez2Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            e83.s();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ez2) {
            return this.a.equals(((ez2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public ez2() {
    }
}
