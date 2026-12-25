package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tb9 extends n29 {
    private static final tb9 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private yc9 zzh;
    private int zzi;

    static {
        tb9 tb9Var = new tb9();
        zzb = tb9Var;
        n29.f(tb9.class, tb9Var);
    }

    public static /* synthetic */ void o(tb9 tb9Var, ig9 ig9Var) {
        tb9Var.zzf = ig9Var;
        tb9Var.zze = 7;
    }

    public static /* synthetic */ void p(tb9 tb9Var, fj9 fj9Var) {
        tb9Var.zzf = fj9Var;
        tb9Var.zze = 6;
    }

    public static /* synthetic */ void q(tb9 tb9Var, int i) {
        tb9Var.zzg = i - 1;
        tb9Var.zzd |= 1;
    }

    public static mb9 r() {
        return (mb9) zzb.k();
    }

    public static tb9 s(byte[] bArr) throws d49 {
        n29 n29Var = zzb;
        int length = bArr.length;
        f19 f19Var = f19.a;
        int i = my8.a;
        f19 f19Var2 = f19.a;
        if (length != 0) {
            n29 n29Var2 = (n29) n29Var.j(4);
            try {
                e79 e79VarA = p69.b.a(n29Var2.getClass());
                qs qsVar = new qs();
                f19Var2.getClass();
                e79VarA.i(n29Var2, bArr, 0, length, qsVar);
                e79VarA.a(n29Var2);
                n29Var = n29Var2;
            } catch (d49 e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof d49) {
                    throw ((d49) e2.getCause());
                }
                throw new d49(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                b66.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (t89 e3) {
                b66.q(e3.getMessage());
                return null;
            }
        }
        if (n29Var == null || n29.i(n29Var, true)) {
            return (tb9) n29Var;
        }
        b66.q(new t89().getMessage());
        return null;
    }

    public static void u(tb9 tb9Var, pd9 pd9Var) {
        tb9Var.zzi = pd9Var.U;
        tb9Var.zzd |= 4;
    }

    public static /* synthetic */ void v(tb9 tb9Var, yc9 yc9Var) {
        tb9Var.zzh = yc9Var;
        tb9Var.zzd |= 2;
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", xx8.c, "zzh", nf9.class, "zzi", xx8.e, fj9.class, ig9.class});
        }
        if (i2 == 3) {
            return new tb9();
        }
        if (i2 == 4) {
            return new mb9(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final ig9 t() {
        return this.zze == 7 ? (ig9) this.zzf : ig9.o();
    }
}
