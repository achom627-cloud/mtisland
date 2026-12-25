package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sz7 {
    public static final hy4 a;

    static {
        long[] jArr = rb6.a;
        a = new hy4();
    }

    public static final dl1 a(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof dl1) {
            return (dl1) tag;
        }
        return null;
    }

    public static final s16 b(View view) {
        xq1 xq1Var;
        fi fiVar;
        if (!view.isAttachedToWindow()) {
            vv3.b("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        Object objB = s09.b(view);
        while (objB instanceof View) {
            View view2 = (View) objB;
            if (view2.getId() == 16908290) {
                break;
            }
            objB = view2.getParent();
            view = view2;
        }
        dl1 dl1VarA = a(view);
        rp1 rp1Var = null;
        if (dl1VarA != null) {
            if (dl1VarA instanceof s16) {
                return (s16) dl1VarA;
            }
            ev2.r("root viewTreeParentCompositionContext is not a Recomposer");
            return null;
        }
        ((nz7) oz7.a.get()).getClass();
        xq1 xq1Var2 = gr2.U;
        g77 g77Var = di.g0;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            xq1Var = (xq1) di.g0.getValue();
        } else {
            xq1Var = (xq1) di.h0.get();
            if (xq1Var == null) {
                ev2.r("no AndroidUiDispatcher for this thread");
                return null;
            }
        }
        xq1 xq1VarF = xq1Var.F(xq1Var2);
        fi fiVar2 = (fi) xq1VarF.Q(sv4.Y);
        if (fiVar2 != null) {
            fiVar = new fi(fiVar2);
            j30 j30Var = (j30) fiVar.W;
            synchronized (j30Var.c) {
                j30Var.b = false;
            }
        } else {
            fiVar = null;
        }
        j26 j26Var = new j26();
        xq1 zu4Var = (yu4) xq1VarF.Q(fa6.Y);
        if (zu4Var == null) {
            zu4Var = new zu4(view.getContext().getApplicationContext());
            j26Var.U = zu4Var;
        }
        if (fiVar != null) {
            xq1Var2 = fiVar;
        }
        xq1 xq1VarF2 = xq1VarF.F(xq1Var2).F(zu4Var);
        s16 s16Var = new s16(xq1VarF2);
        synchronized (s16Var.c) {
            s16Var.t = true;
        }
        lc0 lc0VarA = l69.a(xq1VarF2);
        fc4 fc4VarB = b19.b(view);
        ic4 ic4VarI = fc4VarB != null ? fc4VarB.i() : null;
        if (ic4VarI == null) {
            vv3.c("ViewTreeLifecycleOwner not found from " + view);
            ev2.q();
            return null;
        }
        view.addOnAttachStateChangeListener(new pz7(view, s16Var));
        ic4VarI.a(new rz7(lc0VarA, fiVar, s16Var, j26Var));
        view.setTag(R.id.androidx_compose_ui_view_composition_context, s16Var);
        me3 me3Var = me3.U;
        Handler handler = view.getHandler();
        int i = fi3.a;
        view.addOnAttachStateChangeListener(new ve(3, t7a.e(me3Var, new ei3(handler, "windowRecomposer cleanup", false).Z, null, new xi5(s16Var, view, rp1Var, 26), 2)));
        return s16Var;
    }
}
