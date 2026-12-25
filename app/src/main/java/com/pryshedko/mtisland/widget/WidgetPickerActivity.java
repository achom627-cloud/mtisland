package com.pryshedko.mtisland.widget;

import android.content.Intent;
import android.os.Bundle;
import defpackage.ab3;
import defpackage.aw4;
import defpackage.gu7;
import defpackage.ij1;
import defpackage.kf1;
import defpackage.kl0;
import defpackage.m26;
import defpackage.nx7;
import defpackage.p99;
import defpackage.rx7;
import defpackage.u3;
import defpackage.un;
import defpackage.vi1;
import defpackage.vn;
import defpackage.xq7;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class WidgetPickerActivity extends vn implements ab3 {
    public static final /* synthetic */ int A0 = 0;
    public volatile u3 v0;
    public final Object w0 = new Object();
    public boolean x0 = false;
    public final int y0;
    public final kf1 z0;

    public WidgetPickerActivity() {
        k(new un(this, 3));
        this.y0 = 134;
        this.z0 = new kf1(m26.a(rx7.class), new nx7(this, 1), new nx7(this, 0), new nx7(this, 2));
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
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != this.y0 || intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        if (i2 != -1) {
            x().g.deleteAppWidgetId(intExtra);
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("WIDGET_ID", intExtra);
        setResult(-1, intent2);
        finish();
    }

    @Override // defpackage.vn, defpackage.ui1, android.app.Activity
    public final void onCreate(Bundle bundle) {
        try {
            getWindow().getDecorView();
            y(bundle);
            xq7.o(this);
            getWindow().setFlags(512, 512);
        } catch (Throwable unused) {
        }
        vi1.a(this, new ij1(1219185340, true, new aw4(25, this)));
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

    public final rx7 x() {
        return (rx7) this.z0.getValue();
    }

    public final void y(Bundle bundle) {
        super.onCreate(bundle);
        w().b();
    }
}
