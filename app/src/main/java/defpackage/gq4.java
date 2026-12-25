package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class gq4 {
    public final Context a;
    public final wp4 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public lq4 h;
    public eq4 i;
    public PopupWindow.OnDismissListener j;
    public int f = 8388611;
    public final fq4 k = new fq4(this);

    public gq4(Context context, wp4 wp4Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = wp4Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final eq4 a() {
        eq4 ez6Var;
        if (this.i == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (iMin >= dimensionPixelSize) {
                ez6Var = new u51(context2, this.e, this.d, this.c);
            } else {
                ez6Var = new ez6(context2, this.b, this.e, this.d, this.c);
            }
            ez6Var.l(this.b);
            ez6Var.r(this.k);
            ez6Var.n(this.e);
            ez6Var.d(this.h);
            ez6Var.o(this.g);
            ez6Var.p(this.f);
            this.i = ez6Var;
        }
        return this.i;
    }

    public final boolean b() {
        eq4 eq4Var = this.i;
        return eq4Var != null && eq4Var.a();
    }

    public void c() {
        this.i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        eq4 eq4VarA = a();
        eq4VarA.s(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f, this.e.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            eq4VarA.q(i);
            eq4VarA.t(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            eq4VarA.U = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        eq4VarA.c();
    }
}
