package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i16 implements pt6 {
    public final View b;

    public i16(View view) {
        this.b = view;
    }

    public static he2 a(int i, int i2, int i3) {
        if (i == -2) {
            return ge2.a;
        }
        int i4 = i - i3;
        if (i4 > 0) {
            pb9.a(i4);
            return new fe2(i4);
        }
        int i5 = i2 - i3;
        if (i5 <= 0) {
            return null;
        }
        pb9.a(i5);
        return new fe2(i5);
    }

    public final gt6 b() {
        View view = this.b;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        he2 he2VarA = a(layoutParams != null ? layoutParams.width : -1, view.getWidth(), view.getPaddingRight() + view.getPaddingLeft());
        if (he2VarA == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        he2 he2VarA2 = a(layoutParams2 != null ? layoutParams2.height : -1, view.getHeight(), view.getPaddingBottom() + view.getPaddingTop());
        if (he2VarA2 == null) {
            return null;
        }
        return new gt6(he2VarA, he2VarA2);
    }

    @Override // defpackage.pt6
    public final Object d(rp1 rp1Var) {
        gt6 gt6VarB = b();
        if (gt6VarB != null) {
            return gt6VarB;
        }
        wl0 wl0Var = new wl0(1, o6a.c(rp1Var));
        wl0Var.x();
        ViewTreeObserver viewTreeObserver = this.b.getViewTreeObserver();
        pu7 pu7Var = new pu7(this, viewTreeObserver, wl0Var);
        viewTreeObserver.addOnPreDrawListener(pu7Var);
        wl0Var.z(new q20(2, this, viewTreeObserver, pu7Var));
        return wl0Var.v();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i16) && oz3.d(this.b, ((i16) obj).b);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "RealViewSizeResolver(view=" + this.b + ", subtractPadding=true)";
    }
}
