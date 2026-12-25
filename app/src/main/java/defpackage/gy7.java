package defpackage;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gy7 extends WindowInsetsAnimation.Callback {
    public final r51 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public gy7(r51 r51Var) {
        super(r51Var.U);
        this.d = new HashMap();
        this.a = r51Var;
    }

    public final hy7 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.d;
        hy7 hy7Var = (hy7) map.get(windowInsetsAnimation);
        if (hy7Var != null) {
            return hy7Var;
        }
        hy7 hy7Var2 = new hy7();
        new WindowInsetsAnimation(0, null, 0L);
        hy7Var2.a = new zw7(1, windowInsetsAnimation);
        map.put(windowInsetsAnimation, hy7Var2);
        return hy7Var2;
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.a(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.b(a(windowInsetsAnimation));
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            hy7 hy7VarA = a(windowInsetsAnimation);
            ((WindowInsetsAnimation) hy7VarA.a.V).setFraction(windowInsetsAnimation.getFraction());
            this.c.add(hy7VarA);
        }
        return this.a.c(az7.c(null, windowInsets), this.b).b();
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        e26 e26VarD = this.a.d(a(windowInsetsAnimation), new e26(bounds));
        e26VarD.getClass();
        return new WindowInsetsAnimation.Bounds(((ow3) e26VarD.V).c(), ((ow3) e26VarD.W).c());
    }
}
