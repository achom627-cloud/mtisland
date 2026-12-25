package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b43 extends ku4 implements q43, ViewTreeObserver.OnGlobalFocusChangeListener {
    public ViewTreeObserver i0;
    public final a43 j0;
    public final a43 k0;

    /* JADX WARN: Type inference failed for: r0v0, types: [a43] */
    /* JADX WARN: Type inference failed for: r0v1, types: [a43] */
    public b43() {
        final int i = 0;
        this.j0 = new z83(this) { // from class: a43
            public final /* synthetic */ b43 V;

            {
                this.V = this;
            }

            @Override // defpackage.z83
            public final Object n(Object obj) {
                int i2 = i;
                mm7 mm7Var = mm7.a;
                b43 b43Var = this.V;
                sl0 sl0Var = (sl0) obj;
                switch (i2) {
                    case 0:
                        View viewA = i0a.a(b43Var);
                        if (!viewA.isFocused() && !viewA.hasFocus()) {
                            l43 focusOwner = ((uc) x99.i(b43Var)).getFocusOwner();
                            View viewD = z99.d(b43Var);
                            Integer numC = h43.c(sl0Var.a);
                            int[] iArr = new int[2];
                            viewD.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            viewA.getLocationOnScreen(iArr2);
                            b53 b53VarA = l0a.a(((n43) focusOwner).c);
                            Rect rect = null;
                            x16 x16VarB = b53VarA != null ? l0a.b(b53VarA) : null;
                            if (x16VarB != null) {
                                int i3 = (int) x16VarB.a;
                                int i4 = iArr[0];
                                int i5 = iArr2[0];
                                int i6 = (int) x16VarB.b;
                                int i7 = iArr[1];
                                int i8 = iArr2[1];
                                rect = new Rect((i3 + i4) - i5, (i6 + i7) - i8, (((int) x16VarB.c) + i4) - i5, (((int) x16VarB.d) + i7) - i8);
                            }
                            if (!h43.b(viewA, numC, rect)) {
                                sl0Var.b = true;
                            }
                        }
                        break;
                    default:
                        i0a.a(b43Var);
                        break;
                }
                return mm7Var;
            }
        };
        final int i2 = 1;
        this.k0 = new z83(this) { // from class: a43
            public final /* synthetic */ b43 V;

            {
                this.V = this;
            }

            @Override // defpackage.z83
            public final Object n(Object obj) {
                int i3 = i2;
                mm7 mm7Var = mm7.a;
                b43 b43Var = this.V;
                sl0 sl0Var = (sl0) obj;
                switch (i3) {
                    case 0:
                        View viewA = i0a.a(b43Var);
                        if (!viewA.isFocused() && !viewA.hasFocus()) {
                            l43 focusOwner = ((uc) x99.i(b43Var)).getFocusOwner();
                            View viewD = z99.d(b43Var);
                            Integer numC = h43.c(sl0Var.a);
                            int[] iArr = new int[2];
                            viewD.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            viewA.getLocationOnScreen(iArr2);
                            b53 b53VarA = l0a.a(((n43) focusOwner).c);
                            Rect rect = null;
                            x16 x16VarB = b53VarA != null ? l0a.b(b53VarA) : null;
                            if (x16VarB != null) {
                                int i4 = (int) x16VarB.a;
                                int i5 = iArr[0];
                                int i6 = iArr2[0];
                                int i7 = (int) x16VarB.b;
                                int i8 = iArr[1];
                                int i9 = iArr2[1];
                                rect = new Rect((i4 + i5) - i6, (i7 + i8) - i9, (((int) x16VarB.c) + i5) - i6, (((int) x16VarB.d) + i8) - i9);
                            }
                            if (!h43.b(viewA, numC, rect)) {
                                sl0Var.b = true;
                            }
                        }
                        break;
                    default:
                        i0a.a(b43Var);
                        break;
                }
                return mm7Var;
            }
        };
    }

    @Override // defpackage.ku4
    public final void P0() {
        ViewTreeObserver viewTreeObserver = z99.d(this).getViewTreeObserver();
        this.i0 = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // defpackage.ku4
    public final void Q0() {
        ViewTreeObserver viewTreeObserver = this.i0;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.i0 = null;
        z99.d(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    public final b53 X0() {
        boolean z;
        if (!this.U.h0) {
            vv3.b("visitLocalDescendants called on an unattached node");
        }
        ku4 ku4Var = this.U;
        if ((ku4Var.X & 1024) != 0) {
            boolean z2 = false;
            for (ku4 ku4Var2 = ku4Var.Z; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                if ((ku4Var2.W & 1024) != 0) {
                    ku4 ku4VarB = ku4Var2;
                    ty4 ty4Var = null;
                    while (ku4VarB != null) {
                        if (ku4VarB instanceof b53) {
                            b53 b53Var = (b53) ku4VarB;
                            if (z2) {
                                return b53Var;
                            }
                            z = false;
                            z2 = true;
                        } else {
                            z = true;
                        }
                        if (z && (ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                            int i = 0;
                            for (ku4 ku4Var3 = ((qb2) ku4VarB).j0; ku4Var3 != null; ku4Var3 = ku4Var3.Z) {
                                if ((ku4Var3.W & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        ku4VarB = ku4Var3;
                                    } else {
                                        if (ty4Var == null) {
                                            ty4Var = new ty4(new ku4[16]);
                                        }
                                        if (ku4VarB != null) {
                                            ty4Var.c(ku4VarB);
                                            ku4VarB = null;
                                        }
                                        ty4Var.c(ku4Var3);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        ku4VarB = x99.b(ty4Var);
                    }
                }
            }
        }
        ev2.r("Could not find focus target of embedded view wrapper");
        return null;
    }

    @Override // defpackage.q43
    public final void Z(o43 o43Var) {
        o43Var.c(false);
        o43Var.a(this.j0);
        o43Var.e(this.k0);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        boolean z;
        if (x99.h(this).h0 == null) {
            return;
        }
        View viewA = i0a.a(this);
        l43 focusOwner = ((uc) x99.i(this)).getFocusOwner();
        of5 of5VarI = x99.i(this);
        boolean z2 = true;
        if (view != null && !view.equals(of5VarI)) {
            ViewParent parent = view.getParent();
            while (true) {
                if (parent == null) {
                    z = false;
                    break;
                } else {
                    if (parent == viewA.getParent()) {
                        z = true;
                        break;
                    }
                    parent = parent.getParent();
                }
            }
        } else {
            z = false;
            break;
        }
        if (view2 != null && !view2.equals(of5VarI)) {
            ViewParent parent2 = view2.getParent();
            while (true) {
                if (parent2 == null) {
                    z2 = false;
                    break;
                } else if (parent2 == viewA.getParent()) {
                    break;
                } else {
                    parent2 = parent2.getParent();
                }
            }
        } else {
            z2 = false;
            break;
        }
        if (z && z2) {
            return;
        }
        if (z2) {
            b53 b53VarX0 = X0();
            if (b53VarX0.c1().a()) {
                return;
            }
            k0a.g(b53VarX0);
            return;
        }
        if (z && X0().c1().b()) {
            ((n43) focusOwner).b(8, false, false);
        }
    }
}
