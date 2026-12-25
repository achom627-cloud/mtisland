package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tb4 implements ec4, fg0 {
    public final fc4 V;
    public final gl0 W;
    public final Object U = new Object();
    public boolean X = false;
    public ra4 Y = null;

    public tb4(fc4 fc4Var, gl0 gl0Var, o86 o86Var) {
        this.V = fc4Var;
        this.W = gl0Var;
        if (fc4Var.i().h.compareTo(sb4.X) >= 0) {
            gl0Var.r();
        } else {
            gl0Var.w();
        }
        fc4Var.i().a(this);
    }

    @Override // defpackage.fg0
    public final mi0 b() {
        return this.W.U.V;
    }

    public final void e(ra4 ra4Var) {
        synchronized (this.U) {
            try {
                ra4 ra4Var2 = this.Y;
                if (ra4Var2 == null) {
                    this.Y = ra4Var;
                } else {
                    boolean z = ra4Var.b;
                    boolean z2 = ra4Var2.b;
                    if (z) {
                        if (!z2) {
                            throw new IllegalStateException("Cannot bind use cases when a SessionConfig is already bound to this LifecycleOwner. Please unbind first");
                        }
                        ArrayList arrayList = new ArrayList((List) this.Y.g);
                        arrayList.addAll((List) ra4Var.g);
                        this.Y = new ra4(arrayList, (List) ra4Var.c);
                    } else {
                        if (z2) {
                            throw new IllegalStateException("Cannot bind the SessionConfig when use cases are bound to this LifecycleOwner already. Please unbind first");
                        }
                        this.Y = ra4Var;
                        gl0 gl0Var = this.W;
                        gl0Var.C((ArrayList) gl0Var.A());
                    }
                }
                synchronized (this.W.e0) {
                }
                gl0 gl0Var2 = this.W;
                List list = (List) ra4Var.c;
                synchronized (gl0Var2.e0) {
                    gl0Var2.b0 = list;
                }
                synchronized (this.W.e0) {
                }
                gl0 gl0Var3 = this.W;
                Range range = (Range) ra4Var.d;
                synchronized (gl0Var3.e0) {
                    gl0Var3.c0 = range;
                }
                mi0 mi0VarB = b();
                mi0VarB.getClass();
                i86 i86VarS = sv4.s(mi0VarB, ra4Var);
                ((ii3) ra4Var.i).execute(new kd(21, i86VarS, ra4Var));
                this.W.e((List) ra4Var.g, i86VarS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final fc4 n() {
        fc4 fc4Var;
        synchronized (this.U) {
            fc4Var = this.V;
        }
        return fc4Var;
    }

    @mb5(rb4.ON_DESTROY)
    public void onDestroy(fc4 fc4Var) {
        synchronized (this.U) {
            gl0 gl0Var = this.W;
            gl0Var.C((ArrayList) gl0Var.A());
        }
    }

    @mb5(rb4.ON_PAUSE)
    public void onPause(fc4 fc4Var) {
        this.W.U.d(false);
    }

    @mb5(rb4.ON_RESUME)
    public void onResume(fc4 fc4Var) {
        this.W.U.d(true);
    }

    @mb5(rb4.ON_START)
    public void onStart(fc4 fc4Var) {
        synchronized (this.U) {
            try {
                if (!this.X) {
                    this.W.r();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @mb5(rb4.ON_STOP)
    public void onStop(fc4 fc4Var) {
        synchronized (this.U) {
            try {
                if (!this.X) {
                    this.W.w();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List p() {
        List listUnmodifiableList;
        synchronized (this.U) {
            listUnmodifiableList = Collections.unmodifiableList(this.W.A());
        }
        return listUnmodifiableList;
    }

    public final void t() {
        synchronized (this.U) {
            try {
                if (this.X) {
                    return;
                }
                onStop(this.V);
                this.X = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u() {
        synchronized (this.U) {
            try {
                List listA = this.W.A();
                this.W.C((ArrayList) listA);
                ArrayList arrayList = (ArrayList) listA;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    to7 to7Var = (to7) obj;
                    if (to7Var.m()) {
                        synchronized (to7Var.c) {
                        }
                    }
                }
                this.Y = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v() {
        synchronized (this.U) {
            try {
                if (this.X) {
                    this.X = false;
                    if (this.V.i().h.compareTo(sb4.X) >= 0) {
                        onStart(this.V);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
