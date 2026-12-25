package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class is5 extends ib3 {
    private static final is5 DEFAULT_INSTANCE;
    private static volatile qi5 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private wy3 strings_ = zw5.X;

    static {
        is5 is5Var = new is5();
        DEFAULT_INSTANCE = is5Var;
        ib3.j(is5.class, is5Var);
    }

    public static void l(is5 is5Var, Iterable iterable) {
        wy3 wy3Var = is5Var.strings_;
        if (!((zw5) wy3Var).U) {
            zw5 zw5Var = (zw5) wy3Var;
            int i = zw5Var.W;
            is5Var.strings_ = zw5Var.e(i == 0 ? 10 : i * 2);
        }
        RandomAccess randomAccess = is5Var.strings_;
        Charset charset = yy3.a;
        if (iterable instanceof xa4) {
            List listG = ((xa4) iterable).g();
            if (randomAccess != null) {
                e83.s();
                return;
            }
            ((zw5) randomAccess).getClass();
            Iterator it = listG.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof gc0) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                gc0.e(bArr, 0, bArr.length);
                throw null;
            }
            return;
        }
        if (iterable instanceof ju5) {
            ((zw5) randomAccess).addAll((Collection) iterable);
            return;
        }
        if ((randomAccess instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) randomAccess).ensureCapacity(((Collection) iterable).size() + ((zw5) randomAccess).W);
        }
        zw5 zw5Var2 = (zw5) randomAccess;
        int i2 = zw5Var2.W;
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (zw5Var2.W - i2) + " is null.";
                for (int i3 = zw5Var2.W - 1; i3 >= i2; i3--) {
                    zw5Var2.remove(i3);
                }
                b66.d(str);
                return;
            }
            zw5Var2.add(obj);
        }
    }

    public static is5 m() {
        return DEFAULT_INSTANCE;
    }

    public static hs5 o() {
        return (hs5) ((eb3) DEFAULT_INSTANCE.c(5));
    }

    @Override // defpackage.ib3
    public final Object c(int i) {
        qi5 gb3Var;
        switch (uq1.D(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new uz5(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new is5();
            case 4:
                return new hs5(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                qi5 qi5Var = PARSER;
                if (qi5Var != null) {
                    return qi5Var;
                }
                synchronized (is5.class) {
                    try {
                        gb3Var = PARSER;
                        if (gb3Var == null) {
                            gb3Var = new gb3();
                            PARSER = gb3Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return gb3Var;
            default:
                b66.b();
                return null;
        }
    }

    public final wy3 n() {
        return this.strings_;
    }
}
