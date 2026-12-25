package com.pryshedko.mtisland;

import android.content.Intent;
import android.os.Bundle;
import defpackage.ab3;
import defpackage.fn;
import defpackage.g55;
import defpackage.gu7;
import defpackage.ij1;
import defpackage.kf1;
import defpackage.kl0;
import defpackage.lv9;
import defpackage.m26;
import defpackage.p99;
import defpackage.pn;
import defpackage.t7a;
import defpackage.tz6;
import defpackage.u3;
import defpackage.uj4;
import defpackage.un;
import defpackage.vi1;
import defpackage.vn;
import defpackage.xj4;
import defpackage.xq7;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class AppActivity extends vn implements ab3 {
    public static final /* synthetic */ int z0 = 0;
    public volatile u3 v0;
    public final Object w0 = new Object();
    public boolean x0 = false;
    public final kf1 y0;

    public AppActivity() {
        int i = 1;
        k(new un(this, i));
        this.y0 = new kf1(m26.a(xj4.class), new pn(this, i), new pn(this, 0), new pn(this, 2));
    }

    @Override // defpackage.ab3
    public final Object d() {
        return w().d();
    }

    @Override // defpackage.ui1, defpackage.yi3
    public final gu7 e() {
        return p99.a(this, super.e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vn, defpackage.ui1, android.app.Activity
    public final void onCreate(Bundle bundle) {
        try {
            getWindow().getDecorView();
            y(bundle);
            xq7.o(this);
            getWindow().setFlags(512, 512);
        } catch (Throwable unused) {
        }
        xj4 xj4VarX = x();
        t7a.e(lv9.b(xj4VarX), null, null, new uj4(xj4VarX, null, 0 == true ? 1 : 0), 3);
        xj4 xj4VarX2 = x();
        if (xj4VarX2.m.compareAndSet(false, true)) {
            xj4VarX2.e.i(true);
        }
        Bundle extras = getIntent().getExtras();
        boolean z = extras != null ? extras.getBoolean("showUnlock", false) : false;
        tz6 tz6Var = g55.a;
        g55.a(getIntent());
        vi1.a(this, new ij1(-1472895698, true, new fn(this, z)));
    }

    @Override // defpackage.vn, android.app.Activity
    public final void onDestroy() throws Exception {
        x().e.m();
        z();
    }

    @Override // defpackage.ui1, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        g55.a(intent);
    }

    public final u3 w() {
        if (this.v0 == null) {
            synchronized (this.w0) {
                try {
                    if (this.v0 == null) {
                        this.v0 = new u3(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.v0;
    }

    public final xj4 x() {
        return (xj4) this.y0.getValue();
    }

    public final void y(Bundle bundle) {
        super.onCreate(bundle);
        w().b();
    }

    public final void z() throws Exception {
        super.onDestroy();
        kl0 kl0Var = w().Y;
        if (kl0Var != null) {
            kl0Var.b = null;
        }
    }
}
