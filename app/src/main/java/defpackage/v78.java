package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v78 implements z78 {
    public final h68 a;
    public final boolean b;

    public v78(h68 h68Var) {
        this.b = h68Var instanceof b78;
        this.a = h68Var;
    }

    @Override // defpackage.z78
    public final boolean a(f78 f78Var, f78 f78Var2) {
        if (!f78Var.zzc.equals(f78Var2.zzc)) {
            return false;
        }
        if (this.b) {
            return ((b78) f78Var).zzb.equals(((b78) f78Var2).zzb);
        }
        return true;
    }

    @Override // defpackage.z78
    public final int b(f78 f78Var) {
        int iHashCode = f78Var.zzc.hashCode();
        if (!this.b) {
            return iHashCode;
        }
        return ((b78) f78Var).zzb.a.hashCode() + (iHashCode * 53);
    }

    @Override // defpackage.z78
    public final boolean c(Object obj) {
        c88 c88Var = ((b78) obj).zzb.a;
        c88Var.c();
        if (c88Var.V <= 0) {
            return true;
        }
        c88Var.a();
        throw null;
    }

    @Override // defpackage.z78
    public final void d(Object obj, Object obj2) {
        kx9.d(obj, obj2);
        if (this.b) {
            kx9.c(obj, obj2);
        }
    }

    @Override // defpackage.z78
    public final void e(Object obj, vz vzVar, u68 u68Var) {
        boolean zX0;
        f88 f88VarA = cn2.A(obj);
        b78 b78Var = (b78) obj;
        v68 v68Var = b78Var.zzb;
        if (v68Var.b) {
            b78Var.zzb = v68Var.clone();
        }
        while (vzVar.w0() != Integer.MAX_VALUE) {
            try {
                int i = vzVar.b;
                h68 h68Var = this.a;
                if (i == 11) {
                    l68 l68VarY0 = null;
                    int iU = 0;
                    while (vzVar.w0() != Integer.MAX_VALUE) {
                        int i2 = vzVar.b;
                        if (i2 == 16) {
                            vzVar.q0(0);
                            iU = ((s68) vzVar.e).u();
                            u68Var.getClass();
                            if (u68Var.a.get(new t68(h68Var, iU)) != null) {
                                throw new ClassCastException();
                            }
                        } else if (i2 == 26) {
                            l68VarY0 = vzVar.y0();
                        } else if (i2 == 12 || !vzVar.x0()) {
                            break;
                        }
                    }
                    if (vzVar.b != 12) {
                        throw new l78("Protocol message end-group tag did not match expected tag.");
                    }
                    if (l68VarY0 != null) {
                        f88VarA.c((iU << 3) | 2, l68VarY0);
                    }
                    zX0 = true;
                } else if ((i & 7) == 2) {
                    int i3 = i >>> 3;
                    u68Var.getClass();
                    if (u68Var.a.get(new t68(h68Var, i3)) != null) {
                        throw new ClassCastException();
                    }
                    zX0 = cn2.z(0, vzVar, f88VarA);
                } else {
                    zX0 = vzVar.x0();
                }
                if (!zX0) {
                    break;
                }
            } catch (Throwable th) {
                ((f78) obj).zzc = f88VarA;
                throw th;
            }
        }
        ((f78) obj).zzc = f88VarA;
    }

    @Override // defpackage.z78
    public final void f(Object obj) {
        f88 f88Var = ((f78) obj).zzc;
        if (f88Var.e) {
            f88Var.e = false;
        }
        ((b78) obj).zzb.a();
    }

    @Override // defpackage.z78
    public final int g(f78 f78Var) {
        f88 f88Var = f78Var.zzc;
        int i = f88Var.d;
        if (i == -1) {
            int iA = 0;
            for (int i2 = 0; i2 < f88Var.a; i2++) {
                int i3 = f88Var.b[i2] >>> 3;
                l68 l68Var = (l68) f88Var.c[i2];
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
                int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
                int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i3) * 9;
                int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(24) * 9;
                int iB = l68Var.b();
                int i4 = (352 - iNumberOfLeadingZeros) >>> 6;
                iA += ((352 - iNumberOfLeadingZeros4) >>> 6) + (hi0.a(iB, 9, 352) >>> 6) + iB + ((352 - iNumberOfLeadingZeros2) >>> 6) + ((352 - iNumberOfLeadingZeros3) >>> 6) + i4 + i4;
            }
            f88Var.d = iA;
            i = iA;
        }
        if (this.b) {
            c88 c88Var = ((b78) f78Var).zzb.a;
            c88Var.c();
            if (c88Var.V > 0) {
                c88Var.a();
                throw null;
            }
        }
        return i;
    }

    @Override // defpackage.z78
    public final void h(Object obj, th7 th7Var) {
        Iterator itC = ((b78) obj).zzb.c();
        if (itC.hasNext()) {
            ((Map.Entry) itC.next()).getKey().getClass();
            e83.s();
            return;
        }
        f88 f88Var = ((f78) obj).zzc;
        for (int i = 0; i < f88Var.a; i++) {
            int i2 = f88Var.b[i] >>> 3;
            Object obj2 = f88Var.c[i];
            boolean z = obj2 instanceof l68;
            vp vpVar = (vp) th7Var.V;
            if (z) {
                l68 l68Var = (l68) obj2;
                vpVar.I(11);
                vpVar.w(2, i2);
                vpVar.I(26);
                vpVar.I(l68Var.b());
                l68Var.h(vpVar);
                vpVar.I(12);
            } else {
                h68 h68Var = (h68) obj2;
                vpVar.I(11);
                vpVar.w(2, i2);
                vpVar.I(26);
                vpVar.I(((f78) h68Var).b(null));
                ((f78) h68Var).g(vpVar);
                vpVar.I(12);
            }
        }
    }

    @Override // defpackage.z78
    public final Object zza() {
        h68 h68Var = this.a;
        return h68Var instanceof f78 ? (f78) ((f78) h68Var).h(4, null) : ((y68) ((f78) h68Var).h(5, null)).e();
    }
}
