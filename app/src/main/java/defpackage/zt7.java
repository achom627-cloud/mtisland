package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zt7 extends ri {
    public ja6 A0;
    public z83 B0;
    public z83 C0;
    public z83 D0;
    public final View y0;
    public final b25 z0;

    public zt7(Context context, z83 z83Var, pa3 pa3Var, ka6 ka6Var, int i, of5 of5Var) {
        View view = (View) z83Var.n(context);
        b25 b25Var = new b25();
        super(context, pa3Var, i, b25Var, view, of5Var);
        this.y0 = view;
        this.z0 = b25Var;
        setClipChildren(false);
        String strValueOf = String.valueOf(i);
        Object objF = ka6Var != null ? ka6Var.f(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objF instanceof SparseArray ? (SparseArray) objF : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (ka6Var != null) {
            setSavableRegistryEntry(ka6Var.a(strValueOf, new mi(this, 2)));
        }
        g1 g1Var = ok4.b;
        this.B0 = g1Var;
        this.C0 = g1Var;
        this.D0 = g1Var;
    }

    public static void n(zt7 zt7Var) {
        zt7Var.D0.n(zt7Var.y0);
        zt7Var.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(ja6 ja6Var) {
        ja6 ja6Var2 = this.A0;
        if (ja6Var2 != null) {
            ((uu4) ja6Var2).X();
        }
        this.A0 = ja6Var;
    }

    public final b25 getDispatcher() {
        return this.z0;
    }

    public final z83 getReleaseBlock() {
        return this.D0;
    }

    public final z83 getResetBlock() {
        return this.C0;
    }

    public /* bridge */ /* synthetic */ c0 getSubCompositionView() {
        return null;
    }

    public final z83 getUpdateBlock() {
        return this.B0;
    }

    public final void setReleaseBlock(z83 z83Var) {
        this.D0 = z83Var;
        setRelease(new mi(this, 3));
    }

    public final void setResetBlock(z83 z83Var) {
        this.C0 = z83Var;
        setReset(new mi(this, 4));
    }

    public final void setUpdateBlock(z83 z83Var) {
        this.B0 = z83Var;
        setUpdate(new mi(this, 5));
    }

    public View getViewRoot() {
        return this;
    }
}
