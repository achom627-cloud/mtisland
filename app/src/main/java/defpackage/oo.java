package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oo {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static lf4 b(Configuration configuration) {
        return lf4.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(lf4 lf4Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(lf4Var.d()));
    }

    public static void d(Configuration configuration, lf4 lf4Var) {
        configuration.setLocales(LocaleList.forLanguageTags(lf4Var.d()));
    }
}
