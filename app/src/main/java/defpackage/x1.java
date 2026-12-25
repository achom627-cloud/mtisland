package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x1 {
    public Object a;
    public Object b;

    public x1(int i) {
        switch (i) {
            case 4:
                this.a = f4a.b(1);
                this.b = new ei1();
                break;
            default:
                this.b = new int[2];
                break;
        }
    }

    public void d() {
        so soVar = (so) this.a;
        if (soVar != null) {
            try {
                ((vo) this.b).e0.unregisterReceiver(soVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter e();

    public abstract int[] f(int i);

    public abstract int g();

    public MenuItem h(MenuItem menuItem) {
        if (!(menuItem instanceof g47)) {
            return menuItem;
        }
        g47 g47Var = (g47) menuItem;
        if (((rs6) this.b) == null) {
            this.b = new rs6(0);
        }
        MenuItem menuItem2 = (MenuItem) ((rs6) this.b).get(g47Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        dq4 dq4Var = new dq4((Context) this.a, g47Var);
        ((rs6) this.b).put(g47Var, dq4Var);
        return dq4Var;
    }

    public int[] i(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.b;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public String j() {
        String str = (String) this.a;
        if (str != null) {
            return str;
        }
        oz3.i("text");
        throw null;
    }

    public boolean k() {
        return ((gy) this.a).b && ((fy) this.b).b;
    }

    public abstract void m();

    public abstract void p();

    public abstract int[] q(int i);

    public void r() {
        d();
        IntentFilter intentFilterE = e();
        if (intentFilterE.countActions() == 0) {
            return;
        }
        if (((so) this.a) == null) {
            this.a = new so(0, this);
        }
        ((vo) this.b).e0.registerReceiver((so) this.a, intentFilterE);
    }

    public x1(x29 x29Var) {
        this.a = new gy(0, this);
        this.b = new fy(this, x29Var);
    }

    public x1(Context context) {
        this.a = context;
    }

    public x1(vo voVar) {
        this.b = voVar;
    }

    public void n(dy dyVar) {
    }

    public void l() {
    }

    public void o() {
    }
}
