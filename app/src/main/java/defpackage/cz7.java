package defpackage;

import android.graphics.Path;
import android.view.View;
import com.pryshedko.mtisland.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cz7 {
    public static final WeakHashMap w = new WeakHashMap();
    public final xi a;
    public final xi b;
    public final xi c;
    public final xi d;
    public final xi e;
    public final xi f;
    public final xi g;
    public final xi h;
    public final xi i;
    public final ir7 j;
    public final ji5 k;
    public final jm7 l;
    public final ir7 m;
    public final ir7 n;
    public final ir7 o;
    public final ir7 p;
    public final ir7 q;
    public final ir7 r;
    public final ir7 s;
    public final boolean t;
    public int u;
    public final sw3 v;

    public cz7(View view) {
        xi xiVarD = g68.d("captionBar", 4);
        this.a = xiVarD;
        xi xiVarD2 = g68.d("displayCutout", 128);
        this.b = xiVarD2;
        xi xiVarD3 = g68.d("ime", 8);
        this.c = xiVarD3;
        xi xiVarD4 = g68.d("mandatorySystemGestures", 32);
        this.d = xiVarD4;
        xi xiVarD5 = g68.d("navigationBars", 2);
        this.e = xiVarD5;
        xi xiVarD6 = g68.d("statusBars", 1);
        this.f = xiVarD6;
        xi xiVarD7 = g68.d("systemBars", 519);
        this.g = xiVarD7;
        xi xiVarD8 = g68.d("systemGestures", 16);
        this.h = xiVarD8;
        xi xiVarD9 = g68.d("tappableElement", 64);
        this.i = xiVarD9;
        ir7 ir7Var = new ir7(new vw3(0, 0, 0, 0), "waterfall");
        this.j = ir7Var;
        this.k = a5a.k(null);
        jm7 jm7Var = new jm7(new jm7(xiVarD7, xiVarD3), xiVarD2);
        this.l = jm7Var;
        new jm7(jm7Var, new jm7(new jm7(new jm7(xiVarD9, xiVarD4), xiVarD8), ir7Var));
        this.m = g68.e("captionBarIgnoringVisibility", 4);
        this.n = g68.e("navigationBarsIgnoringVisibility", 2);
        this.o = g68.e("statusBarsIgnoringVisibility", 1);
        this.p = g68.e("systemBarsIgnoringVisibility", 519);
        this.q = g68.e("tappableElementIgnoringVisibility", 64);
        this.r = new ir7(new vw3(0, 0, 0, 0), "imeAnimationTarget");
        this.s = new ir7(new vw3(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.t = bool != null ? bool.booleanValue() : false;
        this.v = new sw3(this);
        WeakHashMap weakHashMap = vt7.a;
        az7 az7VarA = rt7.a(view);
        if (az7VarA != null) {
            xy7 xy7Var = az7VarA.a;
            xiVarD.f(xy7Var.u(4));
            xiVarD2.f(xy7Var.u(128));
            xiVarD3.f(xy7Var.u(8));
            xiVarD4.f(xy7Var.u(32));
            xiVarD5.f(xy7Var.u(2));
            xiVarD6.f(xy7Var.u(1));
            xiVarD7.f(xy7Var.u(519));
            xiVarD8.f(xy7Var.u(16));
            xiVarD9.f(xy7Var.u(64));
        }
    }

    public static void b(cz7 cz7Var, az7 az7Var) {
        Path cutoutPath;
        boolean z = false;
        cz7Var.a.g(az7Var, 0);
        cz7Var.c.g(az7Var, 0);
        cz7Var.b.g(az7Var, 0);
        cz7Var.e.g(az7Var, 0);
        cz7Var.f.g(az7Var, 0);
        cz7Var.g.g(az7Var, 0);
        cz7Var.h.g(az7Var, 0);
        cz7Var.i.g(az7Var, 0);
        cz7Var.d.g(az7Var, 0);
        cz7Var.m.f(i59.c(az7Var.a.j(4)));
        cz7Var.n.f(i59.c(az7Var.a.j(2)));
        cz7Var.o.f(i59.c(az7Var.a.j(1)));
        cz7Var.p.f(i59.c(az7Var.a.j(519)));
        cz7Var.q.f(i59.c(az7Var.a.j(64)));
        bf2 bf2VarH = az7Var.a.h();
        cz7Var.j.f(i59.c(bf2VarH != null ? ow3.b(bf2VarH.a.getWaterfallInsets()) : ow3.e));
        cz7Var.k.setValue((bf2VarH == null || (cutoutPath = bf2VarH.a.getCutoutPath()) == null) ? null : new zf(cutoutPath));
        synchronized (iw6.c) {
            iy4 iy4Var = iw6.j.h;
            if (iy4Var != null && iy4Var.h()) {
                z = true;
            }
        }
        if (z) {
            iw6.a();
        }
    }

    public final void a(View view) {
        if (this.u == 0) {
            sw3 sw3Var = this.v;
            sw3Var.W = false;
            sw3Var.X = false;
            sw3Var.Y = null;
            WeakHashMap weakHashMap = vt7.a;
            qt7.b(view, sw3Var);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(sw3Var);
            vt7.d(view, sw3Var);
        }
        this.u++;
    }
}
