package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rq extends ContextWrapper {
    public final x83 a;
    public Resources b;
    public int c;
    public LocaleList d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rq(Context context, x83 x83Var) {
        super(context);
        context.getClass();
        this.a = x83Var;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resources = getBaseContext().getResources();
        LocaleList localeList = (LocaleList) this.a.c();
        if (localeList.isEmpty()) {
            resources.getClass();
            return resources;
        }
        Configuration configuration = resources.getConfiguration();
        int iHashCode = configuration.hashCode();
        Resources resources2 = this.b;
        if (resources2 != null && iHashCode == this.c && localeList.equals(this.d)) {
            return resources2;
        }
        Configuration configuration2 = new Configuration(configuration);
        configuration2.setLocales(localeList);
        Resources resources3 = getBaseContext().createConfigurationContext(configuration2).getResources();
        this.b = resources3;
        this.c = iHashCode;
        this.d = localeList;
        resources3.getClass();
        return resources3;
    }
}
