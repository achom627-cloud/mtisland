package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.google.android.material.focus.FocusRingDrawable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w43 extends Drawable.ConstantState {
    public Drawable.ConstantState a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public int i;
    public float j;
    public int k;
    public float l;
    public int m;
    public float n;
    public int o;
    public float p;
    public int q;
    public float r;
    public int s;
    public no6 t;
    public int u;
    public int v;
    public final Rect w;
    public int[] x;

    public w43(w43 w43Var) {
        this.b = 0;
        this.c = false;
        this.d = Integer.MIN_VALUE;
        this.e = false;
        this.f = Integer.MIN_VALUE;
        this.g = Integer.MIN_VALUE;
        this.h = Integer.MIN_VALUE;
        this.i = Integer.MIN_VALUE;
        this.j = Float.NaN;
        this.k = Integer.MIN_VALUE;
        this.l = Float.NaN;
        this.m = Integer.MIN_VALUE;
        this.n = Float.NaN;
        this.o = Integer.MIN_VALUE;
        this.p = Float.NaN;
        this.q = Integer.MIN_VALUE;
        this.r = Float.NaN;
        this.s = Integer.MIN_VALUE;
        this.t = null;
        this.u = Integer.MIN_VALUE;
        this.v = Integer.MIN_VALUE;
        this.w = null;
        this.x = FocusRingDrawable.k0;
        if (w43Var != null) {
            this.a = w43Var.a;
            this.b = w43Var.b;
            this.c = w43Var.c;
            this.d = w43Var.d;
            this.e = w43Var.e;
            this.f = w43Var.f;
            this.g = w43Var.g;
            this.h = w43Var.h;
            this.i = w43Var.i;
            this.j = w43Var.j;
            this.k = w43Var.k;
            this.l = w43Var.l;
            this.m = w43Var.m;
            this.n = w43Var.n;
            this.o = w43Var.o;
            this.p = w43Var.p;
            this.q = w43Var.q;
            this.r = w43Var.r;
            this.s = w43Var.s;
            this.u = w43Var.u;
            this.v = w43Var.v;
            no6 no6Var = w43Var.t;
            if (no6Var instanceof po6) {
                this.t = ((po6) no6Var).i().a();
            } else if (no6Var instanceof vz6) {
                vz6 vz6Var = (vz6) no6Var;
                sf sfVar = new sf();
                int i = vz6Var.a;
                sfVar.b = i;
                sfVar.c = vz6Var.b;
                int[][] iArr = vz6Var.c;
                int[][] iArr2 = new int[iArr.length][];
                sfVar.d = iArr2;
                po6[] po6VarArr = vz6Var.d;
                sfVar.e = new po6[po6VarArr.length];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                System.arraycopy(po6VarArr, 0, (po6[]) sfVar.e, 0, sfVar.b);
                this.t = sfVar.b != 0 ? new vz6(sfVar) : null;
            } else {
                this.t = no6Var;
            }
            if (w43Var.w != null) {
                this.w = new Rect(w43Var.w);
            }
            int[] iArr3 = w43Var.x;
            this.x = Arrays.copyOf(iArr3, iArr3.length);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        Drawable.ConstantState constantState = this.a;
        return this.b | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new FocusRingDrawable(this, (Resources) null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new FocusRingDrawable(this, resources);
    }
}
