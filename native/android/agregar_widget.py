"""Copia el widget de Memo al proyecto Android que genera Capacitor y lo registra en el manifiesto."""
import pathlib, shutil
src = pathlib.Path(__file__).parent / "app" / "src" / "main"
dst = pathlib.Path("android/app/src/main")
for f in src.rglob("*"):
    if f.is_file():
        t = dst / f.relative_to(src)
        t.parent.mkdir(parents=True, exist_ok=True)
        shutil.copy(f, t)
        print("copiado", t)
m = dst / "AndroidManifest.xml"
x = m.read_text(encoding="utf-8")
if "MemoWidget" not in x:
    rec = """
        <receiver android:name=".MemoWidget" android:exported="false" android:label="Memo">
            <intent-filter>
                <action android:name="android.appwidget.action.APPWIDGET_UPDATE" />
            </intent-filter>
            <meta-data android:name="android.appwidget.provider" android:resource="@xml/memo_widget_info" />
        </receiver>
    </application>"""
    i = x.rindex("</application>")
    x = x[:i] + rec.lstrip("\n") + x[i + len("</application>"):]
    m.write_text(x, encoding="utf-8")
print("manifiesto listo")
