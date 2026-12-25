package defpackage;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ef8 extends ub8 {
    public final vk8 a;
    public final rf8 b;

    public ef8(bf8 bf8Var, Context context, ff8 ff8Var) {
        rf8 rf8Var = new rf8();
        context.getClass();
        rf8Var.a = context;
        rf8Var.c = ff8Var;
        this.b = rf8Var;
        Intent intent = bf8Var.U;
        vk8 vk8Var = new vk8(bf8Var, intent.getPackage() != null ? intent.getPackage() : intent.getComponent().getPackageName(), rf8Var);
        this.a = vk8Var;
        vk8Var.k = Math.max(60000L, vk8.q);
    }

    @Override // defpackage.tb8
    public final vk8 a() {
        return this.a;
    }
}
