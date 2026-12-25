package defpackage;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.content.res.Configuration;
import android.view.ContextThemeWrapper;
import com.pryshedko.mtisland.R;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fx7 {
    public final Context a;
    public final AppWidgetHost b;
    public final AppWidgetManager c;
    public final LinkedHashMap d = new LinkedHashMap();

    public fx7(gr1 gr1Var, Context context, h72 h72Var, AppWidgetHost appWidgetHost, AppWidgetManager appWidgetManager) {
        this.a = context;
        this.b = appWidgetHost;
        this.c = appWidgetManager;
        lz6 lz6Var = new lz6(10000L, Long.MAX_VALUE);
        pz9.p(new g23(new xv0(pz9.s(new xv0(h72Var.a.v(), 12), gr1Var, lz6Var, null), 18), new un6(this, null, 11), 3), gr1Var);
    }

    public final AppWidgetHostView a(int i, int i2) {
        Context contextCreateConfigurationContext;
        AppWidgetProviderInfo appWidgetInfo = this.c.getAppWidgetInfo(i);
        Context context = this.a;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.WidgetHostTheme);
        if (i2 == 1) {
            Configuration configuration = new Configuration(contextThemeWrapper.getResources().getConfiguration());
            configuration.uiMode = (configuration.uiMode & (-49)) | 16;
            contextCreateConfigurationContext = contextThemeWrapper.createConfigurationContext(configuration);
        } else if (i2 != 2) {
            Configuration configuration2 = new Configuration(contextThemeWrapper.getResources().getConfiguration());
            configuration2.uiMode = (configuration2.uiMode & (-49)) | (context.getResources().getConfiguration().uiMode & 48);
            contextCreateConfigurationContext = contextThemeWrapper.createConfigurationContext(configuration2);
        } else {
            Configuration configuration3 = new Configuration(contextThemeWrapper.getResources().getConfiguration());
            configuration3.uiMode = (configuration3.uiMode & (-49)) | 32;
            contextCreateConfigurationContext = contextThemeWrapper.createConfigurationContext(configuration3);
        }
        AppWidgetHostView appWidgetHostViewCreateView = this.b.createView(contextCreateConfigurationContext, i, appWidgetInfo);
        appWidgetHostViewCreateView.setClipToPadding(false);
        appWidgetHostViewCreateView.setPadding(0, 0, 0, 0);
        return appWidgetHostViewCreateView;
    }
}
