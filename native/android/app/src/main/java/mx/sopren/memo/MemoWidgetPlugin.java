package mx.sopren.memo;

import android.content.Context;
import android.content.Intent;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/** Puente entre la app web y el widget: guarda los datos y entrega la acción del widget. */
@CapacitorPlugin(name = "MemoWidget")
public class MemoWidgetPlugin extends Plugin {
    static String pending = null;

    static void take(Intent intent) {
        if (intent == null) return;
        String a = intent.getStringExtra(MemoWidget.EXTRA);
        if (a != null) {
            pending = a;
            intent.removeExtra(MemoWidget.EXTRA);
        }
    }

    @PluginMethod
    public void set(PluginCall call) {
        String data = call.getString("data", "{}");
        Context c = getContext();
        c.getSharedPreferences(MemoWidget.PREFS, Context.MODE_PRIVATE).edit().putString("data", data).apply();
        MemoWidget.updateAll(c);
        call.resolve();
    }

    @PluginMethod
    public void consumeAction(PluginCall call) {
        JSObject r = new JSObject();
        r.put("action", pending == null ? "" : pending);
        pending = null;
        call.resolve(r);
    }
}
