package defpackage;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.appgetsurewidgets.GestureWidgetReceiver;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ad3 extends AppWidgetProvider {
    public final j21 a;
    public final int b;

    public ad3(j21 j21Var, int i) {
        this.a = j21Var;
        this.b = i;
    }

    public static PendingIntent a(Context context, j21 j21Var, int i) {
        Intent intent = new Intent(context, (Class<?>) GestureWidgetReceiver.class);
        intent.setAction("com.pryshedko.mtisland.action.WIDGET_GESTURE");
        intent.putExtra("gesture", j21Var.name());
        PendingIntent broadcast = PendingIntent.getBroadcast(context, j21Var.ordinal() + (i * 10), intent, 201326592);
        broadcast.getClass();
        return broadcast;
    }

    public final void b(Context context, AppWidgetManager appWidgetManager, int i) {
        Bundle appWidgetOptions = appWidgetManager.getAppWidgetOptions(i);
        int iMin = Math.min(appWidgetOptions.getInt("appWidgetMinWidth"), appWidgetOptions.getInt("appWidgetMinHeight"));
        if (iMin < 32) {
            iMin = 32;
        }
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.widget_gesture);
        float f = iMin;
        remoteViews.setViewLayoutWidth(R.id.gesture_button, f, 1);
        remoteViews.setViewLayoutHeight(R.id.gesture_button, f, 1);
        remoteViews.setImageViewResource(R.id.gesture_button, this.b);
        j21 j21Var = this.a;
        remoteViews.setOnClickPendingIntent(R.id.gesture_layout, a(context, j21Var, i));
        remoteViews.setOnClickPendingIntent(R.id.gesture_button, a(context, j21Var, i));
        appWidgetManager.updateAppWidget(i, remoteViews);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i, Bundle bundle) {
        context.getClass();
        appWidgetManager.getClass();
        bundle.getClass();
        super.onAppWidgetOptionsChanged(context, appWidgetManager, i, bundle);
        b(context, appWidgetManager, i);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        context.getClass();
        appWidgetManager.getClass();
        iArr.getClass();
        for (int i : iArr) {
            b(context, appWidgetManager, i);
        }
    }
}
