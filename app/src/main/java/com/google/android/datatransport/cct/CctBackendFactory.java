package com.google.android.datatransport.cct;

import android.content.Context;
import defpackage.a61;
import defpackage.gw;
import defpackage.ki7;
import defpackage.yr1;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class CctBackendFactory {
    public ki7 create(yr1 yr1Var) {
        Context context = ((gw) yr1Var).a;
        gw gwVar = (gw) yr1Var;
        return new a61(context, gwVar.b, gwVar.c);
    }
}
