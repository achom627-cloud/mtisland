package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w80 {
    public final g77 A;
    public final g77 B;
    public final g77 C;
    public final g77 D;
    public final g77 E;
    public final g77 F;
    public final g77 G;
    public final g77 H;
    public final g77 I;
    public final g77 J;
    public final g77 K;
    public final g77 L;
    public final g77 M;
    public final g77 N;
    public final g77 O;
    public final g77 P;
    public final g77 Q;
    public final g77 R;
    public final g77 S;
    public final g77 T;
    public final g77 U;
    public final g77 V;
    public final g77 W;
    public final g77 X;
    public final g77 Y;
    public final Set Z;
    public final Context a;
    public final Object a0;
    public final gr1 b;
    public final s62 c;
    public final t13 d;
    public final tz6 e;
    public final tz6 f;
    public final dq6 g;
    public final t81 h;
    public final dq6 i;
    public final e06 j;
    public final dq6 k;
    public final e06 l;
    public final dq6 m;
    public final e06 n;
    public volatile Map o;
    public final g77 p;
    public final g77 q;
    public final g77 r;
    public final g77 s;
    public final g77 t;
    public final g77 u;
    public final g77 v;
    public final g77 w;
    public final g77 x;
    public final g77 y;
    public final g77 z;

    public w80(Context context, gr1 gr1Var, s62 s62Var, be6 be6Var) {
        this.a = context;
        this.b = gr1Var;
        this.c = s62Var;
        i07 i07Var = xq7.a;
        rp1 rp1Var = null;
        this.d = pz9.i(pz9.d(new d36(context, null)));
        this.e = ws9.a(Boolean.TRUE);
        this.f = ws9.a(Boolean.FALSE);
        f90 f90Var = f90.V;
        final int i = 0;
        int i2 = 4;
        dq6 dq6VarA = es9.a(0, 4, f90Var);
        this.g = dq6VarA;
        int i3 = 20;
        this.h = new t81(new o(pz9.a(dq6VarA), rp1Var, i3), gr2.U, -2, f90.U);
        final int i4 = 1;
        dq6 dq6VarA2 = es9.a(0, 1, f90Var);
        this.i = dq6VarA2;
        this.j = pz9.a(dq6VarA2);
        dq6 dq6VarA3 = es9.a(0, 1, f90Var);
        this.k = dq6VarA3;
        this.l = pz9.a(dq6VarA3);
        dq6 dq6VarA4 = es9.a(0, 1, f90Var);
        this.m = dq6VarA4;
        this.n = pz9.a(dq6VarA4);
        ft2 ft2Var = rv2.D0;
        int i5 = 10;
        int iD = xl4.d(ye1.r(ft2Var, 10));
        int i6 = 16;
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD < 16 ? 16 : iD);
        i0 i0Var = new i0(i, ft2Var);
        while (i0Var.hasNext()) {
            Object next = i0Var.next();
            linkedHashMap.put(next, new nv2((rv2) next));
        }
        this.o = linkedHashMap;
        g77 g77Var = new g77(new q80(this, i5));
        this.p = g77Var;
        final int i7 = 2;
        g77 g77Var2 = new g77(new q80(this, i7));
        this.q = g77Var2;
        g77 g77Var3 = new g77(new q80(this, 14));
        this.r = g77Var3;
        this.s = new g77(new q80(this, 22));
        this.t = new g77(new q80(this, 23));
        this.u = new g77(new q80(this, 24));
        this.v = new g77(new q80(this, 25));
        this.w = new g77(new q80(this, 26));
        this.x = new g77(new q80(this, 27));
        this.y = new g77(new q80(this, 28));
        this.z = new g77(new q80(this, 21));
        this.A = new g77(new r80(this, 2));
        this.B = new g77(new r80(this, 8));
        this.C = new g77(new r80(this, 18));
        this.D = new g77(new r80(this, 27));
        this.E = new g77(new x83(this) { // from class: t80
            public final /* synthetic */ w80 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i8 = i;
                w80 w80Var = this.V;
                switch (i8) {
                    case 0:
                        return new v20(w80Var.a, new r80(w80Var, 12));
                    case 1:
                        return new l86(w80Var.a, new r80(w80Var, 0));
                    default:
                        return new k86(w80Var.a, new r80(w80Var, 7));
                }
            }
        });
        this.F = new g77(new x83(this) { // from class: t80
            public final /* synthetic */ w80 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i8 = i4;
                w80 w80Var = this.V;
                switch (i8) {
                    case 0:
                        return new v20(w80Var.a, new r80(w80Var, 12));
                    case 1:
                        return new l86(w80Var.a, new r80(w80Var, 0));
                    default:
                        return new k86(w80Var.a, new r80(w80Var, 7));
                }
            }
        });
        this.G = new g77(new x83(this) { // from class: t80
            public final /* synthetic */ w80 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i8 = i7;
                w80 w80Var = this.V;
                switch (i8) {
                    case 0:
                        return new v20(w80Var.a, new r80(w80Var, 12));
                    case 1:
                        return new l86(w80Var.a, new r80(w80Var, 0));
                    default:
                        return new k86(w80Var.a, new r80(w80Var, 7));
                }
            }
        });
        this.H = new g77(new q80(this, i));
        this.I = new g77(new q80(this, i4));
        int i8 = 3;
        this.J = new g77(new q80(this, i8));
        this.K = new g77(new q80(this, i2));
        this.L = new g77(new q80(this, 5));
        this.M = new g77(new q80(this, 6));
        this.N = new g77(new q80(this, 7));
        this.O = new g77(new q80(this, 8));
        this.P = new g77(new q80(this, 9));
        this.Q = new g77(new q80(this, 11));
        this.R = new g77(new q80(this, 12));
        this.S = new g77(new q80(this, 13));
        this.T = new g77(new q80(this, 15));
        this.U = new g77(new q80(this, i6));
        this.V = new g77(new q80(this, 17));
        this.W = new g77(new q80(this, 18));
        this.X = new g77(new q80(this, 19));
        this.Y = new g77(new q80(this, i3));
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.getClass();
        this.Z = setNewSetFromMap;
        this.a0 = new Object();
        tz6 tz6Var = this.f;
        KeyguardManager keyguardManager = (KeyguardManager) this.a.getSystemService(KeyguardManager.class);
        Boolean boolValueOf = Boolean.valueOf(keyguardManager != null ? keyguardManager.isKeyguardLocked() : false);
        tz6Var.getClass();
        tz6Var.l(null, boolValueOf);
        xq7.W(this.a, (ed6) g77Var3.getValue());
        xq7.W(this.a, (qb3) g77Var.getValue());
        xq7.W(this.a, (tv2) g77Var2.getValue());
        pz9.p(new g23(pz9.i(new xv0(this.c.a.v(), 10)), new u80(this, rp1Var, i), i8), this.b);
        pz9.p(new g23(pz9.t(pz9.i(new x72(this.e, be6Var.i, new v80(i8, i, rp1Var), i7)), new r8(rp1Var, this, i7)), new u80(this, rp1Var, i4), i8), this.b);
    }

    public static final void a(w80 w80Var, zs1 zs1Var, boolean z) {
        synchronized (w80Var.a0) {
            Set set = w80Var.Z;
            try {
                if (z) {
                    if (set.add(zs1Var)) {
                        od7 od7Var = zs1Var instanceof od7 ? (od7) zs1Var : null;
                        if (od7Var != null) {
                            od7Var.b = w80Var.a.getResources().getConfiguration().uiMode & 48;
                        }
                        xq7.W(w80Var.a, zs1Var);
                    }
                } else if (set.remove(zs1Var)) {
                    xq7.Y(w80Var.a, zs1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(gr0 gr0Var) {
        if (((Boolean) this.e.getValue()).booleanValue()) {
            this.g.r(gr0Var);
        }
    }

    public final nv2 c(rv2 rv2Var) {
        nv2 nv2Var = (nv2) this.o.get(rv2Var);
        return nv2Var == null ? new nv2(rv2Var) : nv2Var;
    }
}
