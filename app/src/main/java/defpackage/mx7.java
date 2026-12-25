package defpackage;

import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Intent;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mx7 implements z83 {
    public final /* synthetic */ WidgetPickerActivity U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ Activity W;
    public final /* synthetic */ cl4 X;

    public mx7(WidgetPickerActivity widgetPickerActivity, oy4 oy4Var, Activity activity, cl4 cl4Var) {
        this.U = widgetPickerActivity;
        this.V = oy4Var;
        this.W = activity;
        this.X = cl4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        ex7 ex7Var = (ex7) obj;
        ex7Var.getClass();
        int i = WidgetPickerActivity.A0;
        WidgetPickerActivity widgetPickerActivity = this.U;
        int iAllocateAppWidgetId = widgetPickerActivity.x().g.allocateAppWidgetId();
        AppWidgetManager appWidgetManager = widgetPickerActivity.x().f;
        ComponentName componentName = ex7Var.n;
        boolean zBindAppWidgetIdIfAllowed = appWidgetManager.bindAppWidgetIdIfAllowed(iAllocateAppWidgetId, componentName);
        oy4 oy4Var = this.V;
        if (zBindAppWidgetIdIfAllowed) {
            AppWidgetProviderInfo appWidgetInfo = widgetPickerActivity.x().f.getAppWidgetInfo(iAllocateAppWidgetId);
            if ((appWidgetInfo != null ? appWidgetInfo.configure : null) != null) {
                oy4Var.setValue(Integer.valueOf(iAllocateAppWidgetId));
                if (this.W != null) {
                    widgetPickerActivity.x().g.startAppWidgetConfigureActivityForResult(this.W, iAllocateAppWidgetId, 0, widgetPickerActivity.y0, null);
                }
            } else {
                Intent intent = new Intent();
                intent.putExtra("WIDGET_ID", iAllocateAppWidgetId);
                widgetPickerActivity.setResult(-1, intent);
                widgetPickerActivity.finish();
            }
        } else {
            oy4Var.setValue(Integer.valueOf(iAllocateAppWidgetId));
            Intent intent2 = new Intent("android.appwidget.action.APPWIDGET_BIND");
            intent2.putExtra("appWidgetId", iAllocateAppWidgetId);
            intent2.putExtra("appWidgetProvider", componentName);
            this.X.d(intent2, null);
        }
        return mm7.a;
    }
}
