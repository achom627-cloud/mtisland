package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ic4 {
    public final boolean a;
    public ic1 b;
    public final th7 c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public sb4 h;
    public final tz6 i;

    public ic4(fc4 fc4Var, boolean z) {
        new AtomicReference(null);
        this.a = z;
        this.b = new ic1(20);
        this.c = new th7(fc4Var);
        this.g = new ArrayList();
        sb4 sb4Var = sb4.V;
        this.h = sb4Var;
        this.i = ws9.a(sb4Var);
    }

    public final void a(ec4 ec4Var) {
        cc4 t92Var;
        hc4 hc4Var;
        fc4 fc4Var;
        rb4 rb4Var;
        ec4Var.getClass();
        c("addObserver");
        sb4 sb4Var = this.h;
        sb4 sb4Var2 = sb4.U;
        if (sb4Var != sb4Var2) {
            sb4Var2 = sb4.V;
        }
        hc4 hc4Var2 = new hc4();
        hc4Var2.a = sb4Var2;
        HashMap map = qc4.a;
        boolean z = ec4Var instanceof cc4;
        boolean z2 = ec4Var instanceof r92;
        int i = 2;
        if (z && z2) {
            t92Var = new t92((r92) ec4Var, (cc4) ec4Var);
        } else if (z2) {
            t92Var = new t92((r92) ec4Var, (cc4) null);
        } else if (z) {
            t92Var = (cc4) ec4Var;
        } else {
            Class<?> cls = ec4Var.getClass();
            if (qc4.b(cls) == 2) {
                Object obj = qc4.b.get(cls);
                obj.getClass();
                List list = (List) obj;
                if (list.size() == 1) {
                    qc4.a((Constructor) list.get(0), ec4Var);
                    throw null;
                }
                int size = list.size();
                ya3[] ya3VarArr = new ya3[size];
                if (size > 0) {
                    qc4.a((Constructor) list.get(0), ec4Var);
                    throw null;
                }
                t92Var = new w16(i, ya3VarArr);
            } else {
                t92Var = new t92(ec4Var);
            }
        }
        hc4Var2.b = t92Var;
        ic1 ic1Var = this.b;
        ic1Var.getClass();
        hy4 hy4Var = (hy4) ic1Var.V;
        iy2 iy2Var = (iy2) hy4Var.g(ec4Var);
        if (iy2Var != null) {
            hc4Var = iy2Var.V;
        } else {
            iy2 iy2Var2 = new iy2(ec4Var, hc4Var2);
            hy4Var.m(ec4Var, iy2Var2);
            iy2 iy2Var3 = (iy2) ic1Var.X;
            if (iy2Var3 == null) {
                ic1Var.W = iy2Var2;
                ic1Var.X = iy2Var2;
            } else {
                iy2Var3.W = iy2Var2;
                iy2Var2.X = iy2Var3;
                ic1Var.X = iy2Var2;
            }
            hc4Var = null;
        }
        if (hc4Var == null && (fc4Var = (fc4) ((WeakReference) this.c.V).get()) != null) {
            boolean z3 = this.d != 0 || this.e;
            sb4 sb4VarB = b(ec4Var);
            this.d++;
            while (hc4Var2.a.compareTo(sb4VarB) < 0) {
                ic1 ic1Var2 = this.b;
                ic1Var2.getClass();
                if (!((hy4) ic1Var2.V).c(ec4Var)) {
                    break;
                }
                sb4 sb4Var3 = hc4Var2.a;
                ArrayList arrayList = this.g;
                arrayList.add(sb4Var3);
                pb4 pb4Var = rb4.Companion;
                sb4 sb4Var4 = hc4Var2.a;
                pb4Var.getClass();
                sb4Var4.getClass();
                int iOrdinal = sb4Var4.ordinal();
                if (iOrdinal == 1) {
                    rb4Var = rb4.ON_CREATE;
                } else if (iOrdinal != 2) {
                    rb4Var = iOrdinal != 3 ? null : rb4.ON_RESUME;
                } else {
                    rb4Var = rb4.ON_START;
                }
                if (rb4Var == null) {
                    e83.x(hc4Var2.a, "no event up from ");
                    return;
                } else {
                    hc4Var2.a(fc4Var, rb4Var);
                    df1.b0(arrayList);
                    sb4VarB = b(ec4Var);
                }
            }
            if (!z3) {
                h();
            }
            this.d--;
        }
    }

    public final sb4 b(ec4 ec4Var) {
        ic1 ic1Var = this.b;
        ic1Var.getClass();
        ec4Var.getClass();
        iy2 iy2Var = (iy2) ((hy4) ic1Var.V).g(ec4Var);
        iy2 iy2Var2 = iy2Var != null ? iy2Var.X : null;
        sb4 sb4Var = iy2Var2 != null ? iy2Var2.V.a : null;
        ArrayList arrayList = this.g;
        sb4 sb4Var2 = arrayList.isEmpty() ? null : (sb4) arrayList.get(arrayList.size() - 1);
        sb4 sb4Var3 = this.h;
        if (sb4Var == null || sb4Var.compareTo(sb4Var3) >= 0) {
            sb4Var = sb4Var3;
        }
        return (sb4Var2 == null || sb4Var2.compareTo(sb4Var) >= 0) ? sb4Var : sb4Var2;
    }

    public final void c(String str) {
        if (this.a) {
            hs.d().b.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            e83.f(kq5.o("Method ", str, " must be called on the main thread"));
        }
    }

    public final void d(rb4 rb4Var) {
        rb4Var.getClass();
        c("handleLifecycleEvent");
        e(rb4Var.a());
    }

    public final void e(sb4 sb4Var) {
        if (this.h == sb4Var) {
            return;
        }
        fc4 fc4Var = (fc4) ((WeakReference) this.c.V).get();
        sb4 sb4Var2 = this.h;
        sb4 sb4Var3 = sb4.V;
        sb4 sb4Var4 = sb4.U;
        if (sb4Var2 == sb4Var3 && sb4Var == sb4Var4) {
            throw new IllegalStateException(("State must be at least '" + sb4.W + "' to be moved to '" + sb4Var + "' in component " + fc4Var).toString());
        }
        if (sb4Var2 == sb4Var4 && sb4Var2 != sb4Var) {
            throw new IllegalStateException(("State is '" + sb4Var4 + "' and cannot be moved to `" + sb4Var + "` in component " + fc4Var).toString());
        }
        this.h = sb4Var;
        if (this.e || this.d != 0) {
            this.f = true;
            return;
        }
        this.e = true;
        h();
        this.e = false;
        if (this.h == sb4Var4) {
            this.b = new ic1(20);
        }
    }

    public final void f(ec4 ec4Var) {
        ec4Var.getClass();
        c("removeObserver");
        ic1 ic1Var = this.b;
        ic1Var.getClass();
        iy2 iy2Var = (iy2) ((hy4) ic1Var.V).k(ec4Var);
        if (iy2Var == null) {
            return;
        }
        iy2 iy2Var2 = iy2Var.X;
        iy2 iy2Var3 = iy2Var.W;
        if (iy2Var2 == null) {
            ic1Var.W = iy2Var3;
        } else {
            iy2Var2.W = iy2Var3;
        }
        iy2 iy2Var4 = iy2Var.W;
        if (iy2Var4 == null) {
            ic1Var.X = iy2Var2;
        } else {
            iy2Var4.X = iy2Var2;
        }
        iy2Var.Y = true;
    }

    public final void g(sb4 sb4Var) {
        sb4Var.getClass();
        c("setCurrentState");
        e(sb4Var);
    }

    public final void h() {
        Object obj = ((WeakReference) this.c.V).get();
        if (obj == null) {
            ev2.r("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        final fc4 fc4Var = (fc4) obj;
        while (true) {
            ic1 ic1Var = this.b;
            final int i = 0;
            if (((hy4) ic1Var.V).e == 0) {
                break;
            }
            iy2 iy2Var = (iy2) ic1Var.W;
            if (iy2Var == null) {
                b66.l("Collection is empty.");
                return;
            }
            sb4 sb4Var = iy2Var.V.a;
            iy2 iy2Var2 = (iy2) ic1Var.X;
            if (iy2Var2 == null) {
                b66.l("Collection is empty.");
                return;
            }
            sb4 sb4Var2 = iy2Var2.V.a;
            if (sb4Var == sb4Var2 && this.h == sb4Var2) {
                break;
            }
            this.f = false;
            sb4 sb4Var3 = this.h;
            if (iy2Var == null) {
                b66.l("Collection is empty.");
                return;
            }
            if (sb4Var3.compareTo(sb4Var) < 0) {
                ic1 ic1Var2 = this.b;
                z83 z83Var = new z83(this) { // from class: gc4
                    public final /* synthetic */ ic4 V;

                    {
                        this.V = this;
                    }

                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        rb4 rb4Var;
                        rb4 rb4Var2;
                        int i2 = i;
                        mm7 mm7Var = mm7.a;
                        fc4 fc4Var2 = fc4Var;
                        ic4 ic4Var = this.V;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (i2) {
                            case 0:
                                entry.getClass();
                                ec4 ec4Var = (ec4) entry.getKey();
                                hc4 hc4Var = (hc4) entry.getValue();
                                while (true) {
                                    sb4 sb4Var4 = hc4Var.a;
                                    sb4 sb4Var5 = ic4Var.h;
                                    ArrayList arrayList = ic4Var.g;
                                    if (sb4Var4.compareTo(sb4Var5) <= 0 || ic4Var.f) {
                                        return mm7Var;
                                    }
                                    ic1 ic1Var3 = ic4Var.b;
                                    ic1Var3.getClass();
                                    ec4Var.getClass();
                                    if (!((hy4) ic1Var3.V).c(ec4Var)) {
                                        return mm7Var;
                                    }
                                    pb4 pb4Var = rb4.Companion;
                                    sb4 sb4Var6 = hc4Var.a;
                                    pb4Var.getClass();
                                    sb4Var6.getClass();
                                    int iOrdinal = sb4Var6.ordinal();
                                    if (iOrdinal == 2) {
                                        rb4Var = rb4.ON_DESTROY;
                                    } else if (iOrdinal != 3) {
                                        rb4Var = iOrdinal != 4 ? null : rb4.ON_PAUSE;
                                    } else {
                                        rb4Var = rb4.ON_STOP;
                                    }
                                    if (rb4Var == null) {
                                        e83.t(hc4Var.a, "no event down from ");
                                        return null;
                                    }
                                    arrayList.add(rb4Var.a());
                                    hc4Var.a(fc4Var2, rb4Var);
                                    df1.b0(arrayList);
                                }
                                break;
                            default:
                                entry.getClass();
                                ec4 ec4Var2 = (ec4) entry.getKey();
                                hc4 hc4Var2 = (hc4) entry.getValue();
                                while (true) {
                                    sb4 sb4Var7 = hc4Var2.a;
                                    sb4 sb4Var8 = ic4Var.h;
                                    ArrayList arrayList2 = ic4Var.g;
                                    if (sb4Var7.compareTo(sb4Var8) >= 0 || ic4Var.f) {
                                        return mm7Var;
                                    }
                                    ic1 ic1Var4 = ic4Var.b;
                                    ic1Var4.getClass();
                                    ec4Var2.getClass();
                                    if (!((hy4) ic1Var4.V).c(ec4Var2)) {
                                        return mm7Var;
                                    }
                                    arrayList2.add(hc4Var2.a);
                                    pb4 pb4Var2 = rb4.Companion;
                                    sb4 sb4Var9 = hc4Var2.a;
                                    pb4Var2.getClass();
                                    sb4Var9.getClass();
                                    int iOrdinal2 = sb4Var9.ordinal();
                                    if (iOrdinal2 == 1) {
                                        rb4Var2 = rb4.ON_CREATE;
                                    } else if (iOrdinal2 != 2) {
                                        rb4Var2 = iOrdinal2 != 3 ? null : rb4.ON_RESUME;
                                    } else {
                                        rb4Var2 = rb4.ON_START;
                                    }
                                    if (rb4Var2 == null) {
                                        e83.t(hc4Var2.a, "no event up from ");
                                        return null;
                                    }
                                    hc4Var2.a(fc4Var2, rb4Var2);
                                    df1.b0(arrayList2);
                                }
                                break;
                        }
                    }
                };
                ic1Var2.getClass();
                for (iy2 iy2Var3 = (iy2) ic1Var2.X; iy2Var3 != null; iy2Var3 = iy2Var3.X) {
                    if (!iy2Var3.Y) {
                        z83Var.n(iy2Var3);
                    }
                }
            }
            iy2 iy2Var4 = (iy2) this.b.X;
            if (!this.f && iy2Var4 != null && this.h.compareTo(iy2Var4.V.a) > 0) {
                ic1 ic1Var3 = this.b;
                final int i2 = 1;
                z83 z83Var2 = new z83(this) { // from class: gc4
                    public final /* synthetic */ ic4 V;

                    {
                        this.V = this;
                    }

                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        rb4 rb4Var;
                        rb4 rb4Var2;
                        int i3 = i2;
                        mm7 mm7Var = mm7.a;
                        fc4 fc4Var2 = fc4Var;
                        ic4 ic4Var = this.V;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (i3) {
                            case 0:
                                entry.getClass();
                                ec4 ec4Var = (ec4) entry.getKey();
                                hc4 hc4Var = (hc4) entry.getValue();
                                while (true) {
                                    sb4 sb4Var4 = hc4Var.a;
                                    sb4 sb4Var5 = ic4Var.h;
                                    ArrayList arrayList = ic4Var.g;
                                    if (sb4Var4.compareTo(sb4Var5) <= 0 || ic4Var.f) {
                                        return mm7Var;
                                    }
                                    ic1 ic1Var4 = ic4Var.b;
                                    ic1Var4.getClass();
                                    ec4Var.getClass();
                                    if (!((hy4) ic1Var4.V).c(ec4Var)) {
                                        return mm7Var;
                                    }
                                    pb4 pb4Var = rb4.Companion;
                                    sb4 sb4Var6 = hc4Var.a;
                                    pb4Var.getClass();
                                    sb4Var6.getClass();
                                    int iOrdinal = sb4Var6.ordinal();
                                    if (iOrdinal == 2) {
                                        rb4Var = rb4.ON_DESTROY;
                                    } else if (iOrdinal != 3) {
                                        rb4Var = iOrdinal != 4 ? null : rb4.ON_PAUSE;
                                    } else {
                                        rb4Var = rb4.ON_STOP;
                                    }
                                    if (rb4Var == null) {
                                        e83.t(hc4Var.a, "no event down from ");
                                        return null;
                                    }
                                    arrayList.add(rb4Var.a());
                                    hc4Var.a(fc4Var2, rb4Var);
                                    df1.b0(arrayList);
                                }
                                break;
                            default:
                                entry.getClass();
                                ec4 ec4Var2 = (ec4) entry.getKey();
                                hc4 hc4Var2 = (hc4) entry.getValue();
                                while (true) {
                                    sb4 sb4Var7 = hc4Var2.a;
                                    sb4 sb4Var8 = ic4Var.h;
                                    ArrayList arrayList2 = ic4Var.g;
                                    if (sb4Var7.compareTo(sb4Var8) >= 0 || ic4Var.f) {
                                        return mm7Var;
                                    }
                                    ic1 ic1Var5 = ic4Var.b;
                                    ic1Var5.getClass();
                                    ec4Var2.getClass();
                                    if (!((hy4) ic1Var5.V).c(ec4Var2)) {
                                        return mm7Var;
                                    }
                                    arrayList2.add(hc4Var2.a);
                                    pb4 pb4Var2 = rb4.Companion;
                                    sb4 sb4Var9 = hc4Var2.a;
                                    pb4Var2.getClass();
                                    sb4Var9.getClass();
                                    int iOrdinal2 = sb4Var9.ordinal();
                                    if (iOrdinal2 == 1) {
                                        rb4Var2 = rb4.ON_CREATE;
                                    } else if (iOrdinal2 != 2) {
                                        rb4Var2 = iOrdinal2 != 3 ? null : rb4.ON_RESUME;
                                    } else {
                                        rb4Var2 = rb4.ON_START;
                                    }
                                    if (rb4Var2 == null) {
                                        e83.t(hc4Var2.a, "no event up from ");
                                        return null;
                                    }
                                    hc4Var2.a(fc4Var2, rb4Var2);
                                    df1.b0(arrayList2);
                                }
                                break;
                        }
                    }
                };
                ic1Var3.getClass();
                for (iy2 iy2Var5 = (iy2) ic1Var3.W; iy2Var5 != null; iy2Var5 = iy2Var5.W) {
                    if (!iy2Var5.Y) {
                        z83Var2.n(iy2Var5);
                    }
                }
            }
        }
        this.f = false;
        this.i.k(this.h);
    }
}
