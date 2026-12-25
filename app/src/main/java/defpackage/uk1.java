package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import com.pryshedko.mtisland.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uk1 {
    public final View a;
    public boolean b;
    public dl1 c;
    public fc4 d;
    public ab6 e;
    public ju7 f;
    public final nt3 g;
    public final n56 h;
    public final Configuration i;
    public final oy4 j;
    public final wd1 k;
    public final gi l;
    public final fw3 m;
    public final qc1 n;
    public final i53 o;
    public final oy4 p;
    public final ni3 q;
    public final ji r;
    public final w64 s;
    public final ab4 t;
    public final dm0 u;
    public int v;
    public final o8 w;
    public gh x;
    public final tk1 y;

    public uk1(uk1 uk1Var, View view, dl1 dl1Var, fc4 fc4Var, ab6 ab6Var, ju7 ju7Var) {
        nt3 nt3Var;
        Configuration configuration;
        oy4 oy4VarK;
        wd1 wd1Var;
        gi giVar;
        fw3 fw3Var;
        qc1 ecVar;
        i53 cn2Var;
        oy4 ji5Var;
        ji jiVar;
        dm0 dm0Var;
        w64 w64Var;
        n56 n56Var;
        View view2;
        boolean zD = oz3.d((uk1Var == null || (view2 = uk1Var.a) == null) ? null : view2.getContext(), view.getContext());
        this.a = view;
        this.c = dl1Var;
        this.d = fc4Var;
        this.e = ab6Var;
        this.f = ju7Var;
        if (zD) {
            uk1Var.getClass();
            nt3Var = uk1Var.g;
        } else {
            nt3Var = new nt3();
        }
        this.g = nt3Var;
        this.h = (uk1Var == null || (n56Var = uk1Var.h) == null) ? new n56() : n56Var;
        if (zD) {
            uk1Var.getClass();
            configuration = uk1Var.i;
        } else {
            configuration = new Configuration(view.getContext().getResources().getConfiguration());
        }
        this.i = configuration;
        if (zD) {
            uk1Var.getClass();
            oy4VarK = uk1Var.j;
        } else {
            oy4VarK = a5a.k(new Configuration(configuration));
        }
        this.j = oy4VarK;
        int i = 10;
        if (zD) {
            uk1Var.getClass();
            wd1Var = uk1Var.k;
        } else {
            Context context = view.getContext();
            wd1Var = new wd1(i);
            Object systemService = context.getSystemService("accessibility");
            systemService.getClass();
        }
        this.k = wd1Var;
        if (zD) {
            uk1Var.getClass();
            giVar = uk1Var.l;
        } else {
            giVar = new gi(view.getContext());
        }
        this.l = giVar;
        if (zD) {
            uk1Var.getClass();
            fw3Var = uk1Var.m;
        } else {
            fw3Var = new fw3(4, view.getContext());
        }
        this.m = fw3Var;
        if (zD) {
            uk1Var.getClass();
            ecVar = uk1Var.n;
        } else {
            ecVar = new ec(fw3Var);
        }
        this.n = ecVar;
        if (zD) {
            uk1Var.getClass();
            cn2Var = uk1Var.o;
        } else {
            view.getContext();
            cn2Var = new cn2(i);
        }
        this.o = cn2Var;
        if (zD) {
            uk1Var.getClass();
            ji5Var = uk1Var.p;
        } else {
            Context context2 = view.getContext();
            ji5Var = new ji5(new o53(new qe(context2), new re(o63.a.a(context2))), hu4.a0);
        }
        this.p = ji5Var;
        this.q = view == (uk1Var != null ? uk1Var.a : null) ? uk1Var.q : new yl5(view);
        if (zD) {
            uk1Var.getClass();
            jiVar = uk1Var.r;
        } else {
            jiVar = new ji(ViewConfiguration.get(view.getContext()));
        }
        this.r = jiVar;
        this.s = (uk1Var == null || (w64Var = uk1Var.s) == null) ? new w64() : w64Var;
        this.t = new ab4();
        this.u = (uk1Var == null || (dm0Var = uk1Var.u) == null) ? new dm0() : dm0Var;
        this.w = new o8(22, this);
        this.y = new tk1(this);
    }

    public final void a(uc ucVar, ij1 ij1Var, ra3 ra3Var, int i) {
        ra3Var.c0(123858079);
        int i2 = 4;
        int i3 = (ra3Var.h(ucVar) ? 4 : 2) | i | (ra3Var.h(ij1Var) ? 32 : 16) | (ra3Var.h(this) ? 256 : 128);
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            Object tag = ucVar.getTag(R.id.inspection_slot_table_set);
            Set set = null;
            Set set2 = (!(tag instanceof Set) || ((tag instanceof h34) && !(tag instanceof m34))) ? null : (Set) tag;
            if (set2 == null) {
                Object parent = ucVar.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                if ((tag2 instanceof Set) && (!(tag2 instanceof h34) || (tag2 instanceof m34))) {
                    set = (Set) tag2;
                }
            } else {
                set = set2;
            }
            if (set != null) {
                set.add(ra3Var.x());
                ra3Var.q = true;
                ra3Var.C = true;
                ra3Var.c.c();
                ra3Var.H.c();
                mv6 mv6Var = ra3Var.I;
                jv6 jv6Var = mv6Var.a;
                mv6Var.e = jv6Var.d0;
                mv6Var.f = jv6Var.e0;
            }
            boolean zF = ra3Var.f(ucVar.getView());
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zF || objO == lo8Var) {
                objO = new uu7(ucVar.getView());
                ra3Var.k0(objO);
            }
            uu7 uu7Var = (uu7) objO;
            gx5 gx5VarA = df4.a.a(d());
            dx5 dx5Var = hf4.a;
            g();
            ab6 ab6Var = this.e;
            ab6Var.getClass();
            gx5 gx5VarA2 = dx5Var.a(ab6Var);
            gx5 gx5VarA3 = id.d.a(this.g);
            gx5 gx5VarA4 = id.e.a(this.h);
            i07 i07Var = ol1.v;
            boolean zH = ra3Var.h(this);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new x(29, this);
                ra3Var.k0(objO2);
            }
            gx5 gx5VarC = i07Var.c((z83) objO2);
            gx5 gx5VarA5 = id.b.a(ucVar.getContext());
            gx5 gx5VarA6 = xw3.a.a(set);
            gx5 gx5VarA7 = id.a.a(ucVar.getConfiguration());
            i07 i07Var2 = ma6.a;
            boolean zH2 = ra3Var.h(ucVar);
            Object objO3 = ra3Var.O();
            if (zH2 || objO3 == lo8Var) {
                objO3 = new fc(ucVar, 3);
                ra3Var.k0(objO3);
            }
            gx5 gx5VarC2 = i07Var2.c((z83) objO3);
            gx5 gx5VarA8 = id.f.a(ucVar.getView());
            ql1 ql1Var = ol1.x;
            boolean zH3 = ra3Var.h(ucVar);
            Object objO4 = ra3Var.O();
            if (zH3 || objO4 == lo8Var) {
                objO4 = new fc(ucVar, i2);
                ra3Var.k0(objO4);
            }
            e39.b(new gx5[]{gx5VarA, gx5VarA2, gx5VarA3, gx5VarA4, gx5VarC, gx5VarA5, gx5VarA6, gx5VarA7, gx5VarC2, gx5VarA8, ql1Var.c((z83) objO4), ol1.t.a(ucVar.getViewConfiguration()), jl3.a.a(uu7Var)}, i29.c(1317454175, new sk1(ucVar, this, ij1Var), ra3Var), ra3Var, 56);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new sk1(this, ucVar, ij1Var, i);
        }
    }

    public final void b() {
        int i = this.v - 1;
        this.v = i;
        if (i < 0) {
            Log.e("ComposeViewContext", "View count has dropped below 0");
            this.v = 0;
        }
        if (this.v == 0) {
            View view = this.a;
            Context context = view.getContext();
            tk1 tk1Var = this.y;
            context.unregisterComponentCallbacks(tk1Var);
            ab4 ab4Var = this.t;
            if (ab4Var.b == null) {
                ab4Var.a = null;
            }
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(tk1Var);
        }
    }

    public final dl1 c() {
        g();
        dl1 dl1Var = this.c;
        dl1Var.getClass();
        return dl1Var;
    }

    public final fc4 d() {
        g();
        fc4 fc4Var = this.d;
        fc4Var.getClass();
        return fc4Var;
    }

    public final void e() {
        int i = this.v + 1;
        this.v = i;
        if (i == 1) {
            View view = this.a;
            Context context = view.getContext();
            tk1 tk1Var = this.y;
            context.registerComponentCallbacks(tk1Var);
            f(view.getResources().getConfiguration());
            boolean zHasWindowFocus = view.hasWindowFocus();
            ab4 ab4Var = this.t;
            ab4Var.c.setValue(Boolean.valueOf(zHasWindowFocus));
            ji5 ji5Var = ab4Var.b;
            o8 o8Var = this.w;
            if (ji5Var == null) {
                ab4Var.a = o8Var;
            }
            if (ji5Var != null) {
                ji5Var.setValue(o8Var.c());
            }
            view.getViewTreeObserver().addOnWindowFocusChangeListener(tk1Var);
        }
    }

    public final void f(Configuration configuration) {
        int iUpdateFrom = this.i.updateFrom(configuration);
        if (iUpdateFrom != 0) {
            Iterator it = this.g.a.entrySet().iterator();
            while (it.hasNext()) {
                lt3 lt3Var = (lt3) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (lt3Var == null || Configuration.needNewResources(iUpdateFrom, lt3Var.b)) {
                    it.remove();
                }
            }
            this.j.setValue(new Configuration(configuration));
            n56 n56Var = this.h;
            synchronized (n56Var) {
                n56Var.a.c();
            }
            if ((268435456 & iUpdateFrom) != 0) {
                oy4 oy4Var = this.p;
                Context context = this.a.getContext();
                oy4Var.setValue(new o53(new qe(context), new re(o63.a.a(context))));
            }
            if ((805248384 & iUpdateFrom) != 0) {
                ab4 ab4Var = this.t;
                o8 o8Var = this.w;
                ji5 ji5Var = ab4Var.b;
                if (ji5Var != null) {
                    ji5Var.setValue(o8Var.c());
                }
            }
        }
    }

    public final void g() {
        if (this.b) {
            return;
        }
        this.b = true;
        dl1 dl1Var = this.c;
        View view = this.a;
        if (dl1Var == null) {
            dl1 dl1VarA = sz7.a(view);
            if (dl1VarA == null) {
                Object parent = view.getParent();
                while (dl1VarA == null && (parent instanceof View)) {
                    View view2 = (View) parent;
                    dl1VarA = sz7.a(view2);
                    parent = s09.b(view2);
                }
            }
            if (dl1VarA == null) {
                dl1VarA = sz7.b(view);
            }
            this.c = dl1VarA;
        }
        if (this.d == null) {
            fc4 fc4VarB = b19.b(view);
            if (fc4VarB == null) {
                ev2.r("Composed into a View which doesn't propagate ViewTreeLifecycleOwner!");
                return;
            }
            this.d = fc4VarB;
        }
        if (this.e == null) {
            ab6 ab6VarF = d19.f(view);
            if (ab6VarF == null) {
                ev2.r("Composed into a View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return;
            }
            this.e = ab6VarF;
        }
        if (this.f == null) {
            this.f = g19.a(view);
        }
    }
}
