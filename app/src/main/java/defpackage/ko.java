package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.pryshedko.mtisland.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ko implements va5, lq4 {
    public final /* synthetic */ vo U;

    public /* synthetic */ ko(vo voVar) {
        this.U = voVar;
    }

    @Override // defpackage.lq4
    public boolean C(wp4 wp4Var) {
        Window.Callback callback = this.U.f0.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, wp4Var);
        return true;
    }

    @Override // defpackage.va5
    public az7 f(View view, az7 az7Var) {
        boolean z;
        oy7 ly7Var;
        boolean z2;
        boolean z3;
        az7 az7VarB = az7Var;
        xy7 xy7Var = az7VarB.a;
        int i = xy7Var.n().b;
        vo voVar = this.U;
        Context context = voVar.e0;
        int i2 = xy7Var.n().b;
        ActionBarContextView actionBarContextView = voVar.o0;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) voVar.o0.getLayoutParams();
            if (voVar.o0.isShown()) {
                if (voVar.V0 == null) {
                    voVar.V0 = new Rect();
                    voVar.W0 = new Rect();
                }
                Rect rect = voVar.V0;
                Rect rect2 = voVar.W0;
                rect.set(xy7Var.n().a, xy7Var.n().b, xy7Var.n().c, xy7Var.n().d);
                vu7.a(voVar.t0, rect, rect2);
                int i3 = rect.top;
                int i4 = rect.left;
                int i5 = rect.right;
                ViewGroup viewGroup = voVar.t0;
                WeakHashMap weakHashMap = vt7.a;
                az7 az7VarA = rt7.a(viewGroup);
                int i6 = az7VarA == null ? 0 : az7VarA.a.n().a;
                int i7 = az7VarA == null ? 0 : az7VarA.a.n().c;
                if (marginLayoutParams.topMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5) {
                    z3 = false;
                } else {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.leftMargin = i4;
                    marginLayoutParams.rightMargin = i5;
                    z3 = true;
                }
                if (i3 <= 0 || voVar.v0 != null) {
                    View view2 = voVar.v0;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i8 = marginLayoutParams2.height;
                        int i9 = marginLayoutParams.topMargin;
                        if (i8 != i9 || marginLayoutParams2.leftMargin != i6 || marginLayoutParams2.rightMargin != i7) {
                            marginLayoutParams2.height = i9;
                            marginLayoutParams2.leftMargin = i6;
                            marginLayoutParams2.rightMargin = i7;
                            voVar.v0.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    voVar.v0 = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i6;
                    layoutParams.rightMargin = i7;
                    voVar.t0.addView(voVar.v0, -1, layoutParams);
                }
                View view4 = voVar.v0;
                boolean z4 = view4 != null;
                if (z4 && view4.getVisibility() != 0) {
                    View view5 = voVar.v0;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!voVar.A0 && z4) {
                    i2 = 0;
                }
                z = z4;
                z2 = z3;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
                z2 = true;
            } else {
                z = false;
                z2 = false;
            }
            if (z2) {
                voVar.o0.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = voVar.v0;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        if (i != i2) {
            int i10 = xy7Var.n().a;
            int i11 = xy7Var.n().c;
            int i12 = xy7Var.n().d;
            int i13 = Build.VERSION.SDK_INT;
            if (i13 >= 36) {
                ly7Var = new ny7(az7VarB);
            } else if (i13 >= 35) {
                ly7Var = new my7(az7VarB);
            } else {
                ly7Var = i13 >= 34 ? new ly7(az7VarB) : new ky7(az7VarB);
            }
            ly7Var.e(ow3.a(i10, i2, i11, i12));
            az7VarB = ly7Var.b();
        }
        WeakHashMap weakHashMap2 = vt7.a;
        WindowInsets windowInsetsB = az7VarB.b();
        if (windowInsetsB != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsB);
            if (!windowInsetsOnApplyWindowInsets.equals(windowInsetsB)) {
                return az7.c(view, windowInsetsOnApplyWindowInsets);
            }
        }
        return az7VarB;
    }

    @Override // defpackage.lq4
    public void g(wp4 wp4Var, boolean z) {
        this.U.v(wp4Var);
    }
}
