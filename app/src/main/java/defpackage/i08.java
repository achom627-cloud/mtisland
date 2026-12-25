package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i08 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final f08 a(c0 c0Var, uk1 uk1Var, ij1 ij1Var) {
        uc ucVar;
        f08 f08Var;
        Object[] objArr = 0;
        if (pe3.a.compareAndSet(false, true)) {
            o90 o90VarA = d58.a(1, null, null, 6);
            t7a.e(l69.a((xq1) di.g0.getValue()), null, null, new cz1((Object) o90VarA, (rp1) (objArr == true ? 1 : 0), 13), 3);
            ip1 ip1Var = new ip1(16, o90VarA);
            synchronized (iw6.c) {
                iw6.i = df1.V(iw6.i, ip1Var);
            }
            iw6.a();
        }
        if (c0Var.getChildCount() > 0) {
            View childAt = c0Var.getChildAt(0);
            ucVar = childAt instanceof uc ? (uc) childAt : null;
            if (ucVar != null) {
                ucVar.setComposeViewContext(uk1Var);
            }
            if (ucVar == null) {
                ucVar = new uc(c0Var.getContext(), uk1Var);
                c0Var.addView(ucVar.getView(), a);
            }
            ucVar.setComposeViewContext(uk1Var);
            if (c0Var.getComposeViewContext$ui() != null) {
                uk1Var.e();
                ucVar.setComposeViewContextIncrementedDuringInit$ui(true);
            }
            Object tag = ucVar.getTag(R.id.wrapped_composition_tag);
            f08Var = tag instanceof f08 ? (f08) tag : null;
            if (f08Var == null) {
                f08Var = new f08(ucVar, new il1(uk1Var.c(), new il7(ucVar.getRoot())));
                ucVar.setTag(R.id.wrapped_composition_tag, f08Var);
            }
            f08Var.b(ij1Var);
            ucVar.setFrameEndScheduler$ui(new h08(uk1Var.c()));
            return f08Var;
        }
        c0Var.removeAllViews();
        ucVar = null;
        if (ucVar == null) {
            ucVar = new uc(c0Var.getContext(), uk1Var);
            c0Var.addView(ucVar.getView(), a);
        }
        ucVar.setComposeViewContext(uk1Var);
        if (c0Var.getComposeViewContext$ui() != null) {
            uk1Var.e();
            ucVar.setComposeViewContextIncrementedDuringInit$ui(true);
        }
        Object tag2 = ucVar.getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof f08) {
        }
        if (f08Var == null) {
            f08Var = new f08(ucVar, new il1(uk1Var.c(), new il7(ucVar.getRoot())));
            ucVar.setTag(R.id.wrapped_composition_tag, f08Var);
        }
        f08Var.b(ij1Var);
        ucVar.setFrameEndScheduler$ui(new h08(uk1Var.c()));
        return f08Var;
    }
}
