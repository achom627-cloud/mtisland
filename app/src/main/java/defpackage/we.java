package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class we implements rg3 {
    public final uc a;
    public final Object b = new Object();
    public boolean c;
    public final ue d;

    public we(uc ucVar) {
        this.a = ucVar;
        ue ueVar = new ue();
        this.d = ueVar;
        if (ucVar.isAttachedToWindow()) {
            Context context = ucVar.getContext();
            if (!this.c) {
                context.getApplicationContext().registerComponentCallbacks(ueVar);
                this.c = true;
            }
        }
        ucVar.addOnAttachStateChangeListener(new ve(0, this));
    }

    @Override // defpackage.rg3
    public final void a(tg3 tg3Var) {
        synchronized (this.b) {
            if (!tg3Var.s) {
                tg3Var.s = true;
                tg3Var.b();
            }
        }
    }

    @Override // defpackage.rg3
    public final tg3 b() {
        tg3 tg3Var;
        synchronized (this.b) {
            this.a.getUniqueDrawingId();
            tg3Var = new tg3(new xg3());
        }
        return tg3Var;
    }
}
