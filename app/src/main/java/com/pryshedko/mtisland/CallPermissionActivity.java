package com.pryshedko.mtisland;

import android.os.Bundle;
import defpackage.a0;
import defpackage.ab3;
import defpackage.gu7;
import defpackage.ij1;
import defpackage.kl0;
import defpackage.p99;
import defpackage.u3;
import defpackage.un;
import defpackage.v22;
import defpackage.vi1;
import defpackage.vn;
import defpackage.xq7;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class CallPermissionActivity extends vn implements ab3 {
    public static final /* synthetic */ int z0 = 0;
    public volatile u3 v0;
    public final Object w0 = new Object();
    public boolean x0 = false;
    public v22 y0;

    public CallPermissionActivity() {
        k(new un(this, 2));
    }

    @Override // defpackage.ab3
    public final Object d() {
        return w().d();
    }

    @Override // defpackage.ui1, defpackage.yi3
    public final gu7 e() {
        return p99.a(this, super.e());
    }

    @Override // defpackage.vn, defpackage.ui1, android.app.Activity
    public final void onCreate(Bundle bundle) {
        x(bundle);
        xq7.o(this);
        getWindow().setFlags(512, 512);
        vi1.a(this, new ij1(-1133468390, true, new a0(6, this)));
    }

    @Override // defpackage.vn, android.app.Activity
    public final void onDestroy() throws Exception {
        super.onDestroy();
        kl0 kl0Var = w().Y;
        if (kl0Var != null) {
            kl0Var.b = null;
        }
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

    public final void x(Bundle bundle) {
        super.onCreate(bundle);
        w().b();
    }
}
